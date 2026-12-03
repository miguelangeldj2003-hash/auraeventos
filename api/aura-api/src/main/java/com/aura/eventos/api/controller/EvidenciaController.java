package com.aura.eventos.api.controller;

import com.aura.eventos.api.dto.EvidenciaDTOs.EvidenciaDto;
import com.aura.eventos.api.service.EvidenciaService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/evidencias")
public class EvidenciaController {

    private final EvidenciaService evidenciaService;

    public EvidenciaController(EvidenciaService evidenciaService) {
        this.evidenciaService = evidenciaService;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EvidenciaDto> subirEvidencia(
            @RequestParam("id") String id,
            @RequestParam(value = "eventFolio", required = false) String eventFolio,
            @RequestParam(value = "event_folio", required = false) String eventFolioSnake,
            @RequestParam(value = "folio", required = false) String folio,
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "tipo", required = false) String tipo,
            @RequestParam(value = "comment", required = false) String comment,
            @RequestParam(value = "comentario", required = false) String comentario,
            @RequestParam(value = "latitude", required = false) Double latitude,
            @RequestParam(value = "latitud", required = false) Double latitud,
            @RequestParam(value = "longitude", required = false) Double longitude,
            @RequestParam(value = "longitud", required = false) Double longitud,
            @RequestParam(value = "accuracyMeters", required = false) Float accuracyMeters,
            @RequestParam(value = "accuracy_meters", required = false) Float accuracyMetersSnake,
            @RequestParam(value = "precision", required = false) Float precision,
            @RequestParam(value = "capturedAt", required = false) Long capturedAt,
            @RequestParam(value = "captured_at", required = false) Long capturedAtSnake,
            @RequestParam(value = "capturadoEn", required = false) Long capturadoEn,
            @RequestPart(value = "photo", required = false) MultipartFile photo,
            @RequestPart(value = "foto", required = false) MultipartFile foto
    ) {
        String folioFinal = eventFolio != null ? eventFolio : (eventFolioSnake != null ? eventFolioSnake : folio);
        if (folioFinal == null || folioFinal.isBlank()) {
            throw new IllegalArgumentException("Falta el parámetro folio");
        }
        String tipoFinal = type != null ? type : tipo;
        if (tipoFinal == null || tipoFinal.isBlank()) {
            throw new IllegalArgumentException("Falta el parámetro tipo");
        }
        String commentFinal = comment != null ? comment : comentario;
        Double latFinal = latitude != null ? latitude : latitud;
        Double lonFinal = longitude != null ? longitude : longitud;
        Float accFinal = accuracyMeters != null ? accuracyMeters : (accuracyMetersSnake != null ? accuracyMetersSnake : precision);
        Long capFinal = capturedAt != null ? capturedAt : (capturedAtSnake != null ? capturedAtSnake : capturadoEn);
        MultipartFile fileFinal = (photo != null && !photo.isEmpty()) ? photo : foto;

        EvidenciaDto dto = evidenciaService.subirEvidencia(
                id, folioFinal, tipoFinal, commentFinal, latFinal, lonFinal, accFinal, capFinal, fileFinal
        );
        return ResponseEntity.ok(dto);
    }
}
