package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Canje

@Dao
interface CanjeDao {

    @Query("SELECT * FROM canjes")
    fun getAll(): List<Canje>

    @Delete
    fun delete(canje: Canje)

    @Insert
    fun insertAll(vararg canjes: Canje)

}