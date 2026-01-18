package com.example.estacion_residuos.repository

import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.entities.Usuario

class UsuarioRepository (private val usuarioDao: UsuarioDao) {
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
}