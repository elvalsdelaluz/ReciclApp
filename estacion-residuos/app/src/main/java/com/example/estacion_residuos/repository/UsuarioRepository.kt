package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.entities.Usuario
import kotlinx.coroutines.flow.Flow

class UsuarioRepository (
        private val usuarioDao: UsuarioDao,
    ) {

    suspend fun getUsuarioById(userId: Int): Usuario?{
            return usuarioDao.getUsuarioById(userId)
    }

    suspend fun insertar(usuario: Usuario){
            usuarioDao.insertUser(usuario)
    }
    suspend fun insertToRoom(userId: Int, username: String) {
        // 1. Inserta si no existe
        usuarioDao.insertIfNotExists(Usuario(userId = userId,username = username))
    }

    suspend fun getPuntosById(userId: Int): Int{
        return usuarioDao.getPuntosById(userId)
    }

     fun getUsername(userId: Int): String?{
        return usuarioDao.getUsernameById(userId)
    }

    fun observeUsuario(userId: Int): Flow<Usuario?> =
        usuarioDao.observeUsuario(userId)

    suspend fun addPoints(userId: Int, pointsToAdd: Int): Boolean {
        return usuarioDao.addPoints(userId, pointsToAdd) > 0
    }
}