package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.entities.Usuario
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UsuarioRepository (
    private val usuarioDao: UsuarioDao,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun getUsuarioById(userId: Int): Usuario?{
        return usuarioDao.getUsuarioById(userId)
    }

    suspend fun insertar(usuario: Usuario){
            usuarioDao.insertUser(usuario)
    }

    suspend fun getPuntosById(userId: Int): Int{
        return usuarioDao.getPuntosById(userId)
    }

    suspend fun getUsername(userId: Int): String?{
        return usuarioDao.getUsernameById(userId)
    }

    suspend fun addPoints(userId: Int, pointsToAdd: Int) {
            usuarioDao.addPoints(userId, pointsToAdd) > 0
    }
}