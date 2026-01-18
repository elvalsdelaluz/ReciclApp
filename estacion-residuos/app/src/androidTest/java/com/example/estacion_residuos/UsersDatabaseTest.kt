package com.example.estacion_residuos


import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.db.AppDatabase
import com.example.estacion_residuos.data.local.entities.Usuario
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull


@RunWith(AndroidJUnit4::class)
class UsersDatabaseTest {

    private lateinit var usuarioDao: UsuarioDao
    private lateinit var db: AppDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context = context,
            AppDatabase::class.java
        ).build()
        usuarioDao = db.usuarioDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    // ---------------- TESTS ----------------

    @Test
    fun insertAndGetUsuarioById() {
        val usuario = Usuario(
            userId = 1,
            username = "sol",
            puntos = 120
        )

        usuarioDao.insertUser(usuario)

        val result = usuarioDao.getUsuarioById(1)

        assertNotNull(result)
        assertEquals("sol", result?.username)
        assertEquals(120, result?.puntos)
    }

    @Test
    fun getUsuarioById_returnsNull_whenNotExists() {
        val result = usuarioDao.getUsuarioById(99)

        assertNull(result)
    }

    @Test
    fun getPuntosById_returnsCorrectValue() {
        val usuario = Usuario(
            userId = 2,
            username = "juan",
            puntos = 300
        )

        usuarioDao.insertUser(usuario)

        val puntos = usuarioDao.getPuntosById(2)

        assertEquals(300, puntos)
    }

    @Test
    fun getUsernameById_returnsCorrectUsername() {
        val usuario = Usuario(
            userId = 3,
            username = "ana",
            puntos = 50
        )

        usuarioDao.insertUser(usuario)

        val username = usuarioDao.getUsernameById(3)

        assertEquals("ana", username)
    }

    @Test
    fun insertUser_replacesOnConflict() {
        val usuario1 = Usuario(
            userId = 4,
            username = "original",
            puntos = 100
        )

        val usuario2 = Usuario(
            userId = 4,
            username = "actualizado",
            puntos = 200
        )

        usuarioDao.insertUser(usuario1)
        usuarioDao.insertUser(usuario2)

        val result = usuarioDao.getUsuarioById(4)

        assertEquals("actualizado", result?.username)
        assertEquals(200, result?.puntos)
    }
}