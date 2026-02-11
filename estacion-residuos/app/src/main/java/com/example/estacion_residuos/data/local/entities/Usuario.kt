package com.example.estacion_residuos.data.local.entities
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class Usuario(
    @PrimaryKey(autoGenerate = false) val userId: Int,
    val username: String,
    @ColumnInfo(defaultValue = "0")
    val puntos: Int = 0,
    val fechaUltimoEscaneo: Long = System.currentTimeMillis()
)