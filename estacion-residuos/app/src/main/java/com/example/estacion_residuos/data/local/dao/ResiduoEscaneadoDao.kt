package com.example.estacion_residuos.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import kotlinx.coroutines.flow.Flow

@Dao
interface ResiduoEscaneadoDao {

    @Query("""
        SELECT * FROM residuos_escaneados
        WHERE user_id = :userId
        ORDER BY fecha DESC
    """)
    fun getEscaneosUsuario(userId: Int): Flow<List<ResiduoEscaneado>>

    @Insert
    fun insert(residuo: ResiduoEscaneado): Long
}