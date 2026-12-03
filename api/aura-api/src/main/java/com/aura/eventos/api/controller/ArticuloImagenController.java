package com.aura.eventos.api.controller;

import com.aura.eventos.api.model.Articulo;
import com.aura.eventos.api.repository.ArticuloRepository;
import com.aura.eventos.api.storage.FotoStorage;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
public class ArticuloImagenController {

    private final FotoStorage fotoStorage;
    private final ArticuloRepository articuloRepository;

    public ArticuloImagenController(FotoStorage fotoStorage, ArticuloRepository articuloRepository) {
        this.fotoStorage = fotoStorage;
        this.articuloRepository = articuloRepository;
    }

    @PostMapping(value = "/api/admin/articulos/{id}/imagen", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> subirImagen(
            @PathVariable("id") Long id,
            @RequestPart(value = "foto", required = false) MultipartFile foto,
            @RequestPart(value = "photo", required = false) MultipartFile photo
    ) {
        MultipartFile archivo = (foto != null && !foto.isEmpty()) ? foto : photo;
        if (archivo == null || archivo.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "El archivo de foto está vacío"));
        }
        if (archivo.getSize() > 8 * 1024 * 1024) {
            return ResponseEntity.badRequest().body(Map.of("error", "La foto excede el máximo permitido (8 MB)"));
        }

        Articulo art = articuloRepository.findById(id).orElse(null);
        if (art == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Artículo no encontrado"));
        }

        try {
            String imagenUrl = fotoStorage.guardarFoto(id, archivo);
            art.setImagenUrl(imagenUrl);
            articuloRepository.save(art);

            Map<String, Object> body = new LinkedHashMap<>();
            body.put("id", art.getId());
            body.put("categoriaId", art.getCategoria() != null ? art.getCategoria().getId() : 0L);
            body.put("categoria", art.getCategoria() != null ? art.getCategoria().getNombre() : "");
            body.put("seccion", art.getCategoria() != null ? String.valueOf(art.getCategoria().getSeccion()) : "");
            body.put("nombre", art.getNombre());
            body.put("descripcion", art.getDescripcion());
            body.put("precioBase", art.getPrecioBase());
            body.put("stockTotal", art.getStockTotal());
            body.put("disponibles", art.getStockTotal());
            body.put("imagenUrl", imagenUrl);
            body.put("activo", art.getActivo() != null ? art.getActivo() : true);
            body.put("sku", art.getSku());
            body.put("dimensiones", art.getDimensiones());
            body.put("material", art.getMaterial());
            body.put("incluye", art.getIncluye());
            body.put("pesoMax", art.getPesoMax());
            body.put("enMantenimiento", art.getEnMantenimiento() != null ? art.getEnMantenimiento() : false);
            body.put("rentas", 0);
            body.put("mensaje", "Foto subida correctamente");
            return ResponseEntity.ok(body);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error al guardar la foto: " + e.getMessage()));
        }
    }

    @GetMapping(value = "/api/articulos/{id}/imagen", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<Resource> obtenerImagen(@PathVariable("id") Long id) {
        Resource resource = fotoStorage.obtenerFoto(id);
        if (resource == null || !resource.exists()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .cacheControl(CacheControl.maxAge(30, TimeUnit.DAYS).cachePublic())
                .contentType(MediaType.IMAGE_JPEG)
                .body(resource);
    }
}
