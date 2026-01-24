package com.example.estacion_residuos.data.local.entities
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.estacion_residuos.data.models.TipoResiduo

@Entity(tableName = "residuos_escaneados")
data class ResiduoEscaneado(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "user_id")
    val userId: Int,

    @ColumnInfo(name = "residuo_api_id")
    val residuoApiId: String,

    val tipo: TipoResiduo,
    val puntos: Int,
    val fecha: Long
)
