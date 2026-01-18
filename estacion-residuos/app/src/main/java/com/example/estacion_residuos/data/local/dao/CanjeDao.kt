package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.dto.CanjeConBeneficio
import com.example.estacion_residuos.data.local.entities.Beneficio
import kotlinx.coroutines.flow.Flow
import com.example.estacion_residuos.data.local.relations.Canje

@Dao
interface CanjeDao {
    @Query("""
        SELECT 
            b.beneficioId,
            b.descripcion,
            b.puntos_necesarios as puntosNecesarios,
            b.titulo,
            c.timestamp
        FROM canjes c
        JOIN beneficios b ON b.beneficioId = c.idBeneficio
        WHERE c.idUsuario = :userId
        ORDER BY c.timestamp DESC
    """)
    fun getHistorialCanjes(userId: Int): Flow<List<CanjeConBeneficio>>

    @Insert
    fun insert(canje: Canje): Long

    @Insert
    fun insertAll(vararg canjes: Canje)

}