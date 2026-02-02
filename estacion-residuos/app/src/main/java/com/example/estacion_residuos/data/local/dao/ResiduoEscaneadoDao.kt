package com.example.estacion_residuos.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import com.example.estacion_residuos.data.local.dto.EstadisticaResiduo
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import kotlinx.coroutines.flow.Flow

@Dao
interface ResiduoEscaneadoDao {
    @Query("""
    SELECT * FROM residuos_escaneados
    WHERE user_id = :userId
    """)
    suspend fun getEscaneosUsuarioOnce(userId: Int): List<ResiduoEscaneado>


    @Query("""
        SELECT * FROM residuos_escaneados
        WHERE user_id = :userId
        ORDER BY fecha DESC
    """)
    fun getEscaneosUsuario(userId: Int): Flow<List<ResiduoEscaneado>>

    @Insert
    fun insert(residuo: ResiduoEscaneado): Long

    @Query("""
        SELECT tipo, COUNT(*) as total
        FROM residuos_escaneados
        WHERE user_id = :userId
            AND fecha BETWEEN :fechaInicio AND :fechaFin
        GROUP BY tipo
        ORDER BY total DESC
    """)
    fun getEstadisticaPorPeriodo(userId: Int, fechaInicio: Long, fechaFin: Long): Flow<List<EstadisticaResiduo>>


    @Query("""
        SELECT tipo as origen, 
        SUM(puntos) as totalPuntos
        from residuos_escaneados
        WHERE user_id = :userId
            AND fecha BETWEEN :fechaInicio AND :fechaFin
        GROUP BY tipo
        ORDER BY totalPuntos DESC
    """)
    fun getPuntosPorTipoDeMaterialEnPeriodo(userId: Int, fechaInicio: Long, fechaFin: Long): Flow<List<EstadisticaPuntosPorOrigen>>


    @Query("""
        SELECT tipo as origen,
        SUM(puntos) as totalPuntos
        from residuos_escaneados
        WHERE user_id = :userId
        GROUP BY tipo
    """)
    fun getPuntosPorTipoMaterialHistorico(userId: Int): Flow<List<EstadisticaPuntosPorOrigen>>
}