package com.example.estacion_residuos

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.estacion_residuos.data.local.dao.BeneficioDao
import com.example.estacion_residuos.data.local.dao.CanjeDao
import com.example.estacion_residuos.data.local.dao.ResiduoEscaneadoDao
import com.example.estacion_residuos.data.local.dao.UsuarioDao
import com.example.estacion_residuos.data.local.db.AppDatabase
import com.example.estacion_residuos.data.local.entities.Beneficio
import com.example.estacion_residuos.data.local.entities.ResiduoEscaneado
import com.example.estacion_residuos.data.local.entities.Usuario
import com.example.estacion_residuos.data.local.relations.Canje
import com.example.estacion_residuos.data.local.dto.EstadisticaPuntosPorOrigen
import com.example.estacion_residuos.data.models.TipoResiduo
import com.example.estacion_residuos.repository.PuntosStatsRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Before
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Date
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class PuntosStatsTest {
    private lateinit var residuoEscaneadoDao: ResiduoEscaneadoDao
    private lateinit var usuarioDao: UsuarioDao
    private lateinit var db: AppDatabase
    private lateinit var repositoryPuntosStatsRepository: PuntosStatsRepository

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(
            context = context,
            AppDatabase::class.java
        ).build()
        usuarioDao = db.usuarioDao()
        residuoEscaneadoDao = db.residuoEscaneadoDao()
        repositoryPuntosStatsRepository = PuntosStatsRepository(residuoEscaneadoDao)
    }


    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    //--------------- TESTS ----------------
    @Test
    fun usuarioConPuntosEscaneados() = runBlocking{
        val usuario = Usuario(
            userId = 6,
            username = "sol",
            puntos = 0
        )

        usuarioDao.insertUser(usuario)

        val residuos = listOf(
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "papel_01",
                tipo = TipoResiduo.CARTON,
                puntos = 10,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "metal_01",
                tipo = TipoResiduo.METAL,
                puntos = 15,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "plastico_01",
                tipo = TipoResiduo.PLASTICO,
                puntos = 8,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "papel_02",
                tipo = TipoResiduo.PAPEL,
                puntos = 12,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "metal_02",
                tipo = TipoResiduo.METAL,
                puntos = 20,
                fecha = System.currentTimeMillis()
            )
        )
        residuos.forEach { residuoEscaneadoDao.insert(it) }

        val inicioPeriodo = LocalDate.of(2026, 1, 1)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val finPeriodo = LocalDate.of(2026, 1, 31)
            .atTime(23, 59, 59)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val puntos = repositoryPuntosStatsRepository.obtenerEstadisticaPuntosPorOrigenPeriodoMensual(usuario.userId,
            inicioPeriodo, finPeriodo).first()

        assertEquals(4, puntos.size)
        assertEquals("METAL", puntos[0].origen)
        assertEquals(35, puntos[0].totalPuntos)
    }

    @Test
    fun usuarioSinEscaneos() = runBlocking {
        val usuario10 = Usuario(
            userId = 10,
            username = "usuario_9",
            puntos = 0
        )

        usuarioDao.insertUser(usuario10)

        val inicioPeriodo = LocalDate.of(2026, 1, 1)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val finPeriodo = LocalDate.of(2026, 1, 31)
            .atTime(23, 59, 59)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val puntos = repositoryPuntosStatsRepository.obtenerEstadisticaPuntosPorOrigenPeriodoMensual(usuario10.userId,
            inicioPeriodo, finPeriodo).first()

        assertEquals(0, puntos.size)
    }


    @Test
    fun escaneosFueraDeRango() = runBlocking{
        val usuario = Usuario(
            userId = 15,
            username = "usuario_15",
            puntos = 0
        )

        usuarioDao.insertUser(usuario)

        val residuos = listOf(
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "papel_01",
                tipo = TipoResiduo.CARTON,
                puntos = 10,
                fecha = LocalDate.of(2025, 1, 31)
                    .atTime(23, 59, 59)
                    .atZone(ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "metal_01",
                tipo = TipoResiduo.METAL,
                puntos = 15,
                fecha =LocalDate.of(2025, 1, 31)
                    .atTime(23, 59, 59)
                    .atZone(ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "plastico_01",
                tipo = TipoResiduo.PLASTICO,
                puntos = 8,
                fecha = LocalDate.of(2025, 1, 31)
                    .atTime(23, 59, 59)
                    .atZone(ZoneId.systemDefault())
                    .toInstant()
                    .toEpochMilli()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "papel_02",
                tipo = TipoResiduo.PAPEL,
                puntos = 12,
                fecha = System.currentTimeMillis()
            ),
            ResiduoEscaneado(
                userId = usuario.userId,
                residuoApiId = "metal_02",
                tipo = TipoResiduo.METAL,
                puntos = 20,
                fecha = System.currentTimeMillis()
            )
        )
        residuos.forEach { residuoEscaneadoDao.insert(it) }

        //------- Enero 2026
        val inicioPeriodo = LocalDate.of(2026, 1, 1)
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()

        val finPeriodo = LocalDate.of(2026, 1, 31)
            .atTime(23, 59, 59)
            .atZone(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
        val puntos = repositoryPuntosStatsRepository.obtenerEstadisticaPuntosPorOrigenPeriodoMensual(userId = usuario.userId,
            fechaInicio = inicioPeriodo,
            fechaFin = finPeriodo).first()
        assertEquals(2, puntos.size)
        assertEquals("METAL", puntos[0].origen)
        assertEquals(20, puntos[0].totalPuntos)
        assertEquals("PAPEL", puntos[1].origen)


    }
}