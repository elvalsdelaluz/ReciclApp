package com.example.estacion_residuos


import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.db.AppDatabase
import com.example.estacion_residuos.data.local.db.AppDatabase_Impl
import com.example.estacion_residuos.data.local.db.DatabaseProvider
import com.example.estacion_residuos.data.local.entities.Canje
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue


@RunWith(AndroidJUnit4::class)
class CanjesDatabaseTest {

    private lateinit var canjeDao: CanjeDao
    private lateinit var db: AppDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context = context,
            AppDatabase::class.java
        ).build()
        canjeDao = db.canjeDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    fun insertAndGetAllCanjes() {
        val canje1 = Canje(
            timestamp = "2025-01-10T10:00",
            titulo = "Descuento 10%",
            puntosUsados = 100,
            descripcion = "Descuento en supermercado"
        )

        val canje2 = Canje(
            timestamp = "2025-01-11T11:30",
            titulo = "Café gratis",
            puntosUsados = 50,
            descripcion = null
        )

        canjeDao.insertAll(canje1, canje2)

        val canjes = canjeDao.getAll()

        assertEquals(2, canjes.size)
        assertEquals("Descuento 10%", canjes[0].titulo)
        assertEquals(50, canjes[1].puntosUsados)
    }

    @Test
    fun deleteCanje_removesItFromDb() {
        val canje = Canje(
            timestamp = "2025-01-12T09:00",
            titulo = "Entrada cine",
            puntosUsados = 200,
            descripcion = "Entrada 2D"
        )

        canjeDao.insertAll(canje)

        val insertedCanje = canjeDao.getAll().first()

        canjeDao.delete(insertedCanje)

        val canjes = canjeDao.getAll()
        assertTrue(canjes.isEmpty())
    }


}