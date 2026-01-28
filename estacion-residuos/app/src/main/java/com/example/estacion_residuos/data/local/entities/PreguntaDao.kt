package com.example.estacion_residuos.data.local.entities

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PreguntaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(preguntas: List<Pregunta>)

    @Query("SELECT COUNT(*) FROM preguntas")
    suspend fun count(): Int

    @Query("""
        SELECT * FROM preguntas 
        WHERE tipoResiduo = :tipo
        ORDER BY RANDOM()
        LIMIT 1
    """)
    suspend fun obtenerPreguntaPorTipo(tipo: String): Pregunta
}
