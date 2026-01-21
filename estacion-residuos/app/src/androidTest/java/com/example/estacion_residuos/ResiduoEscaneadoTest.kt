package com.example.estacion_residuos

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.db.AppDatabase
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.data.models.TipoResiduo
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import java.util.Date


@RunWith(AndroidJUnit4::class)
class ResiduoEscaneadoTest {

    private lateinit var usuarioDao: UsuarioDao
    private lateinit var residuoEscaneadoDao: ResiduoEscaneadoDao
    private lateinit var db: AppDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context = context,
            AppDatabase::class.java
        ).build()
        residuoEscaneadoDao = db.residuoEscaneadoDao()
        usuarioDao = db.usuarioDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    fun insertarUsuario_addResiduoEscaneado() = runBlocking {
        val usuario = Usuario (
            userId = 1,
            username = "usuario_test",
            puntos = 0
        )

        usuarioDao.insertUser(usuario)

        val residuos = listOf(
            ResiduoEscaneado(
                userId = 1,
                residuoApiId = "papel_01",
                tipo = TipoResiduo.CARTON.name,
                puntos = 10,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = 1,
                residuoApiId = "metal_01",
                tipo = TipoResiduo.METAL.name,
                puntos = 15,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = 1,
                residuoApiId = "plastico_01",
                tipo = TipoResiduo.PLASTICO.name,
                puntos = 8,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = 1,
                residuoApiId = "papel_02",
                tipo = TipoResiduo.PAPEL.name,
                puntos = 12,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = 1,
                residuoApiId = "metal_02",
                tipo = TipoResiduo.METAL.name,
                puntos = 20,
                fecha = System.currentTimeMillis()
            )
        )
        residuos.forEach { residuoEscaneadoDao.insert(it) }


        val escaneos = residuoEscaneadoDao.getEscaneosUsuario(usuario.userId).first()

        assertEquals(5, escaneos.size)
        assertEquals("CARTON", escaneos[0].tipo)
    }

}