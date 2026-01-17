package com.example.estacion_residuos.repository

import android.content.Context
import android.net.Uri
import com.example.estacion_residuos.data.models.ReporteResiduo
import com.example.estacion_residuos.data.remote.RetrofitClient
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
class ReporteResiduoRepository(
    private val context: Context
) {

    suspend fun enviarReporte(reporte: ReporteResiduo): Result<Unit> {
        return try {

            val file = uriToFile(reporte.imageUri)
            val requestFile = file
                .readBytes()
                .toRequestBody("image/jpeg".toMediaType())

            val imagePart = MultipartBody.Part.createFormData(
                "imagen",
                file.name,
                requestFile
            )

            val tipoPart = reporte.categoriaSugerida.name
                .toRequestBody("text/plain".toMediaType())

            val comentarioPart = (reporte.comentario ?: "")
                .toRequestBody("text/plain".toMediaType())

            val timestampPart = reporte.fecha.toString()
                .toRequestBody("text/plain".toMediaType())

            val response = RetrofitClient.residuosApi.enviarReporte(
                imagen = imagePart,
                tipo = tipoPart,
                comentario = comentarioPart,
                timestamp = timestampPart
            )

            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(
                    Exception("Error HTTP ${response.code()}")
                )
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun uriToFile(uri: Uri): File {
        return File(uri.path!!)
    }
}
