# Grupo 7

## Miembros
- Muñoz Loza, Mariángeles
- Volpe Giangiordano, Juan
- Chilaca Castro, Sol Angela 

# Para levantar el proyecto
Se hace uso de [Secrets Gradle Plugin for Android](https://github.com/google/secrets-gradle-plugin) por lo tanto es necesario configurar el archivo `secrets.properties` con las siguientes variables de entorno:
El archivo `secrets.properties` debe encontrarse a la misma altura que `local.properties`
```
📁 estacion-residuos
├── 📁 app
├── ... (archivos como gradlew.bat, build.gradle.kts...)
└── **secrets.properties**
📄 .gitignore
📄 Laboratorio - Diseño del proyecto final integrador.pdf
📄 README.md (este archivo)

```
Se debe configurar con las siguientes variables de entorno:
```
BASE_URL_ESTACION_RESIDUOS_BACKEND="https://enlace-de-ejemplo.com/"
BASE_URL_EMAIL_SERVICE="https://enlacedeejemplo.com/"
```


> Aclaración sobre BASE_URL_EMAIL_SERVICE: es un mockup que simula ser un servicio externo de EMAIL que se encarga de realizar de ofrecer al usuario la forma de reclamar los beneficios que se pidan desde la App. 

## Diseño y documentación
- Enlace a la presentación del 3/3: https://docs.google.com/presentation/d/1vhfW9E1WMWYcSAbBMeXDfNLnOw_sCsC6A33rHXSbRPo/edit?usp=sharing)

- Entrega síntesis, problema, historias de usuario y mockup: a la misma altura de este archivo bajo el título "Laboratorio - Diseño del proyecto final"

