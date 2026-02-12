package com.example.estacion_residuos.repository

import androidx.room.Query
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.entities.Usuario
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class UsuarioRepository (
        private val usuarioDao: UsuarioDao,
    ) {

    suspend fun getUsuarioById(userId: Int): Usuario? = withContext(Dispatchers.IO) {
        usuarioDao.getUsuarioById(userId)
    }

    suspend fun insertar(usuario: Usuario){
            usuarioDao.insertUser(usuario)
    }
    suspend fun insertToRoom(userId: Int, username: String) {
        // 1. Inserta si no existe
        usuarioDao.insertIfNotExists(Usuario(userId = userId,username = username, fechaUltimoEscaneo = System.currentTimeMillis()))
    }

    suspend fun getPuntosById(userId: Int): Int{
        return usuarioDao.getPuntosById(userId)
    }

    suspend fun getUsername(userId: Int): String?{
        return usuarioDao.getUsernameById(userId)
    }

    fun observeUsuario(userId: Int): Flow<Usuario?> =
        usuarioDao.observeUsuario(userId)

    suspend fun addPoints(userId: Int, pointsToAdd: Int): Boolean {
        return usuarioDao.addPoints(userId, pointsToAdd) > 0
    }

    //Guardo el la fecha del ultimo escaneo realizado
    suspend fun updateFechaEscaneo(userId: Int, nuevaFecha: Long){
        return usuarioDao.updateFechaEscaneo(userId, nuevaFecha)
    }


}