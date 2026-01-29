package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Usuario

@Dao
interface UsuarioDao {

    @Query("SELECT * FROM usuarios WHERE userId = :userId")
    fun getUsuarioById(userId: Int): Usuario?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(Usuario: Usuario)

    @Query("SELECT puntos FROM usuarios WHERE userId = :userId")
    fun getPuntosById(userId: Int): Int

    @Query("SELECT username FROM usuarios WHERE userId = :userId")
    fun getUsernameById(userId: Int): String?

    @Insert
    fun insertAll(vararg usuarios: Usuario)
    @Query("""
        UPDATE usuarios 
        SET puntos = puntos + :pointsToAdd 
        WHERE userId = :userId
    """)
    suspend fun addPoints(
        userId: Int,
        pointsToAdd: Int
    ): Int
}