package com.aura.eventos.data.remote

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path

data class EvidenciaRemoteDto(
    val id: String,
    val eventFolio: String,
    val type: String,
    val photoPath: String? = null,
    val comment: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val accuracyMeters: Float? = null,
    val capturedAt: Long? = null,
    val status: String? = null
)

/** Contrato que expone el backend Java para subir y consultar evidencias. */
interface EvidenceApi {
    @Multipart
    @POST("api/evidencias")
    suspend fun upload(
        @Part photo: MultipartBody.Part,
        @Part("id") id: RequestBody,
        @Part("folio") folio: RequestBody,
        @Part("tipo") tipo: RequestBody,
        @Part("comentario") comentario: RequestBody,
        @Part("latitud") latitud: RequestBody,
        @Part("longitud") longitud: RequestBody,
        @Part("precision") precision: RequestBody,
        @Part("capturadoEn") capturadoEn: RequestBody
    ): Response<Unit>

    @GET("api/evidencias/folio/{folio}")
    suspend fun porFolio(@Path("folio") folio: String): Response<List<EvidenciaRemoteDto>>
}
