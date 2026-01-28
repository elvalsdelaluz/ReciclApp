package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.models.TipoResiduo
import kotlinx.coroutines.flow.Flow

class ResiduoEscaneadoRepository(
    private val residuoEscaneadoDao: ResiduoEscaneadoDao,
) {

    fun obtenerEscaneosUsuario(userId: Int): Flow<List<ResiduoEscaneado>> =
        residuoEscaneadoDao.getEscaneosUsuario(userId)

    fun guardarEscaneo(
        userId: Int,
        residuoApiId: String,
        tipo: TipoResiduo,
        puntos: Int
    ) {
        residuoEscaneadoDao.insert(
            ResiduoEscaneado(
                userId = userId,
                residuoApiId = residuoApiId,
                tipo = tipo,
                puntos = puntos,
                fecha = System.currentTimeMillis()
            )
        )
    }
}