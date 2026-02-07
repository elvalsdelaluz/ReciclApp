package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.relations.Juego
import com.example.estacion_residuos.data.models.EstadoJuego

@Dao
interface QuizDao {
    // ---------- JUEGO ----------
    @Insert
    suspend fun insertJuego(juego: Juego)

    @Query("""
        SELECT SUM(p.puntos)
        FROM juegos j
        JOIN preguntas p ON j.preguntaId = p.id
        WHERE j.userId = :userId
        AND j.estado = 'CORRECTA'
    """)
    suspend fun obtenerPuntajeUsuario(userId: Int): Int?
    @Query("""
    SELECT j.estado
    FROM juegos j
    WHERE j.scanId = :scanId
    LIMIT 1
""")
    suspend fun estadoJuegoPorScan(scanId: Long): EstadoJuego?
}