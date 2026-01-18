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
            childColumns = ["idUsuario"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Beneficio::class,
            parentColumns = ["beneficioId"],
            childColumns = ["idBeneficio"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("idUsuario"),
        Index("idBeneficio")
    ]
)
data class Canje(
    @PrimaryKey(autoGenerate = true) val idCanje: Int = 0,
    val idUsuario: Int,
    val idBeneficio: Int,
    val timestamp: String
)
