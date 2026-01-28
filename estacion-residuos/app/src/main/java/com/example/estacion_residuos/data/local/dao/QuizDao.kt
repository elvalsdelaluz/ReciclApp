package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.relations.Juego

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
        AND j.respondioCorrecto = 1
    """)
    suspend fun obtenerPuntajeUsuario(userId: Int): Int?
    @Query("""
    SELECT j.respondioCorrecto
    FROM juegos j
    WHERE j.scanId = :scanId
    LIMIT 1
""")
    suspend fun estadoJuegoPorScan(scanId: Long): Boolean?
}
