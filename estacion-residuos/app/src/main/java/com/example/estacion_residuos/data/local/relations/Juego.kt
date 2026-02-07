package com.example.estacion_residuos.data.local.relations
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.data.models.EstadoJuego

@Entity(
    tableName = "juegos",
    foreignKeys = [
        ForeignKey(
            entity = Pregunta::class,
            parentColumns = ["id"],
            childColumns = ["preguntaId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Usuario::class,
            parentColumns = ["userId"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("preguntaId"),
        Index("userId"),
        Index("scanId")
    ]
)
data class Juego(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: Int,        // Usuario que juega
    val scanId: Long,        // Contexto del juego
    val preguntaId: Long,    // Pregunta jugada
    val estado: EstadoJuego,
    //val respondioCorrecto: Boolean
    val fecha: Long = System.currentTimeMillis()
)
