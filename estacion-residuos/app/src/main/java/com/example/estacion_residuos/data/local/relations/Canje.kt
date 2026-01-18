package com.example.estacion_residuos.data.local.relations

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation
import androidx.room.ForeignKey
import androidx.room.Index
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.data.local.entities.Usuario

//Esta es la tabla intermedia
@Entity(
    tableName = "canjes",
    foreignKeys = [
        ForeignKey(
            entity = Usuario::class,
            parentColumns = ["userId"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Beneficio::class,
            parentColumns = ["beneficioId"],
            childColumns = ["beneficioId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("userId"),
        Index("beneficioId")
    ]
)
data class Canje(
    @PrimaryKey(autoGenerate = true) val canjeId: Int = 0,
    val userId: Int,
    val beneficioId: Int,
    val timestamp: String
)
