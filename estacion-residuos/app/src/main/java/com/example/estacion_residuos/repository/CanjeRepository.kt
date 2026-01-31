package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.data.local.relations.Canje
import kotlinx.coroutines.flow.Flow
import java.util.Date

class CanjeRepository (
    private val canjeDao: CanjeDao,
    private val usuarioDao: UsuarioDao
){

    fun insert(canje: Canje) = canjeDao.insert(canje)
    fun getCanjesHistorico(userId: Int): Flow<List<CanjeConBeneficio>> = canjeDao.getHistorialCanjes(userId)

    fun getCanjesPorPeriodo(userId: Int, desde: Date, hasta: Date): Flow<List<CanjeConBeneficio>> = canjeDao.getCanjesEntreFechas(userId, desde, hasta)

    suspend fun realizarCanje(userId:Int, beneficio: Beneficio): Result<Unit>{
        if (usuarioDao.getPuntosById(userId) >= beneficio.puntosNecesarios){
            return try {
                usuarioDao.descontarPuntos(userId, beneficio.puntosNecesarios)
                val canje = Canje(
                    userId = userId,
                    beneficioId = beneficio.beneficioId,
                    timestamp = Date()
                )
                insert(canje)
                Result.success(Unit)
            } catch (e: Exception){
                Result.failure(e)
            }
        } else {
            return Result.failure(exception = Exception()) //TODO(exceptions): colocar las excepciones personalizadas
        }
    }
}
