package com.example.estacion_residuos.data.local.db.seed

import com.example.estacion_residuos.data.local.entities.Pregunta
import com.example.estacion_residuos.data.models.TipoResiduo

object PreguntasSeed {
    fun getPreguntas(): List<Pregunta> = listOf(

        // PLÁSTICO
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿El plástico tarda más de 100 años en degradarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Todos los plásticos son reciclables?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Las botellas PET pueden reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿El plástico biodegradable se degrada en cualquier ambiente?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Reciclar plástico reduce la contaminación ambiental?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿El plástico puede reciclarse infinitas veces sin perder calidad?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Los envases de plástico deben estar limpios antes de reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Las bolsas de plástico son uno de los residuos más comunes en los océanos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿El plástico tarda solo unos pocos años en degradarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Los microplásticos pueden afectar a los seres vivos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Todos los plásticos tienen el mismo impacto ambiental?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Reducir el uso de plásticos de un solo uso ayuda al medio ambiente?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿El plástico reciclado siempre se convierte en el mismo producto original?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Separar correctamente el plástico facilita su reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PLASTICO.name,
            pregunta = "¿Quemar plástico es una forma segura de eliminar residuos?",
            opcionCorrecta = false,
            puntos = 10
        ),
    // PAPEL
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel reciclado reduce la tala de árboles?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel puede reciclarse infinitas veces?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel sucio con grasa puede reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Reciclar papel ahorra agua y energía?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Las servilletas usadas se pueden reciclar como papel?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El cartón es un tipo de papel reciclable?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel mojado puede reciclarse siempre sin problemas?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Separar el papel de otros residuos mejora su reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel higiénico usado debe ir al contenedor de papel?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El reciclaje de papel reduce la cantidad de residuos en vertederos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Las cajas de cartón deben plegarse antes de reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel encerado se recicla igual que el papel común?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿El papel reciclado puede volver a usarse para fabricar cuadernos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Mezclar papel con residuos orgánicos dificulta su reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.PAPEL.name,
            pregunta = "¿Los recibos térmicos pueden reciclarse junto con el papel común?",
            opcionCorrecta = false,
            puntos = 10
        ),
    // VIDRIO
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio roto puede reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Los espejos y vidrios de ventanas se reciclan igual que las botellas?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio tarda cientos de años en degradarse en la naturaleza?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Las tapas metálicas deben dejarse en las botellas de vidrio al reciclar?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Reciclar vidrio reduce la extracción de materias primas?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio es un material biodegradable?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio reciclado puede usarse para fabricar nuevas botellas?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿La cerámica y la loza deben tirarse al contenedor de vidrio?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El color del vidrio afecta su proceso de reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Reciclar vidrio ayuda a reducir la cantidad de residuos en vertederos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio puede reciclarse infinitas veces?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio pierde calidad al reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Las botellas de vidrio deben limpiarse antes de reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿El vidrio se degrada rápidamente en la naturaleza?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.VIDRIO.name,
            pregunta = "¿Reciclar vidrio ahorra energía?",
            opcionCorrecta = true,
            puntos = 10
        ),
    // METAL
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Las latas de aluminio son reciclables?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿El aluminio puede reciclarse infinitas veces?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Reciclar aluminio ahorra mucha energía?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Las latas deben aplastarse antes de reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Los metales tardan pocos años en degradarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿El acero es un metal reciclable?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Las latas de conserva deben limpiarse antes de reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Los envases metálicos pueden reciclarse junto con otros metales?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Los aerosoles metálicos vacíos pueden reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿El metal reciclado pierde calidad con cada reciclaje?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Los objetos metálicos oxidados no pueden reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Reciclar metales reduce la extracción de minerales?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Las pilas y baterías deben reciclarse junto con los metales comunes?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿El reciclaje de metales ayuda a reducir la contaminación del aire?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.METAL.name,
            pregunta = "¿Las tapas metálicas pueden reciclarse junto con las latas?",
            opcionCorrecta = true,
            puntos = 10
        ),
    // CARTÓN
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Las cajas de cartón son reciclables?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón debe estar limpio para reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón mojado puede reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Reciclar cartón reduce la cantidad de residuos?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón se recicla junto con el vidrio?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón es un material biodegradable?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Las cajas de cartón deben plegarse antes de reciclarse?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón con restos de comida puede reciclarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Reciclar cartón ahorra agua y energía?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón encerado se recicla igual que el cartón común?",
            opcionCorrecta = false,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Separar el cartón de otros residuos mejora su reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Los tubos de cartón del papel higiénico son reciclables?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón reciclado puede usarse para fabricar nuevas cajas?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿Mezclar cartón con residuos orgánicos dificulta su reciclaje?",
            opcionCorrecta = true,
            puntos = 10
        ),
        Pregunta(
            tipoResiduo = TipoResiduo.CARTON.name,
            pregunta = "¿El cartón tarda cientos de años en degradarse?",
            opcionCorrecta = false,
            puntos = 10
        ),
        )
}