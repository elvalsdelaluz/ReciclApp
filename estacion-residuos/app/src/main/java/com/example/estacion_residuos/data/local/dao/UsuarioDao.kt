package com.example.estacion_residuos.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.estacion_residuos.data.local.entities.Usuario
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuarioDao {

    @Query("SELECT * FROM usuarios WHERE userId = :userId")
    suspend fun getUsuarioById(userId: Int): Usuario?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertUser(Usuario: Usuario)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfNotExists(usuario: Usuario)

    @Query("SELECT puntos FROM usuarios WHERE userId = :userId")
    suspend fun getPuntosById(userId: Int): Int

    @Query("SELECT username FROM usuarios WHERE userId = :userId")
    suspend fun getUsernameById(userId: Int): String?

    @Insert
    fun insertAll(vararg usuarios: Usuario)

    @Query("SELECT * FROM usuarios WHERE userId = :userId LIMIT 1")
    fun observeUsuario(userId: Int): Flow<Usuario?>

    @Query("""
        UPDATE usuarios 
        SET puntos = puntos + :pointsToAdd 
        WHERE userId = :userId
    """)
    suspend fun addPoints(userId: Int, pointsToAdd: Int): Int

    @Query("UPDATE usuarios SET puntos = puntos - :puntos WHERE userId = :userId")
    suspend fun descontarPuntos(userId: Int, puntos: Int)

    @Query("UPDATE usuarios SET fechaUltimoEscaneo = :nuevaFecha WHERE userId = :userId")
    //Guardo el la fecha del ultimo escaneo realizado
    suspend fun updateFechaEscaneo(userId: Int, nuevaFecha: Long)
}