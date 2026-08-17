# Mi Diario — Project Inside Out
Aplicación de consola en Java para gestionar "momentos vividos": experiencias personales con una emoción asociada y una fecha. Permite añadir, listar, eliminar, filtrar, modificar y exportar momentos a CSV, además de proteger el acceso con contraseña.
## Índice
- [Descripción](#descripción)
- [Capturas](#capturas)
- [Pre-requisitos](#pre-requisitos)
- [Instalación](#instalación)
- [Historias de usuario](#historias-de-usuario)
- [Tests y cobertura](#tests-y-cobertura)
- [Diagramas UML](#diagramas-uml)
- [Presentación](#presentación)
- [Autora](#autora)
## Descripción
"Mi Diario" permite al usuario registrar momentos vividos con título, descripción, emoción, fecha del momento, fecha de creación y fecha de modificación. Cada momento se puede consultar, filtrar por emoción o fecha, modificar, eliminar y exportar a un archivo CSV. El acceso a la aplicación está protegido por contraseña.
El proyecto sigue una arquitectura MVC (modelos, repositorios, controladores, vistas) y aplica principios SOLID, con una cobertura de tests superior al 70% verificada con JaCoCo.
## Capturas
[![Menú principal](screenshots/02-menu-principal.png)](screenshots/02-menu-principal.png)
## Pre-requisitos
- Java 21
- Maven
## Instalación
1. Clona el repositorio:
```bash
   git clone https://github.com/gmp395/pi-java-inside-out.git
   cd pi-java-inside-out
```
2. Compila el proyecto:
```bash
   mvn clean install
```
3. Ejecuta la aplicación desde VS Code: abre `App.java` (`src/main/java/org/factoriaf5/project_inside_out/App.java`) y pulsa el botón "Run" que aparece sobre el método `main`.
## Historias de usuario
- Añadir un momento vivido
- Ver todos los momentos disponibles
- Eliminar un momento
- Filtrar momentos por emoción o por fecha (exacta o mes)
- Modificar un dato de un momento (título, descripción, emoción o fecha)
- Exportar los momentos a un archivo CSV
- Acceso protegido por contraseña
## Tests y cobertura
El proyecto cuenta con 55 tests (JUnit 5), superando el 70% de cobertura exigido, verificado con JaCoCo.
[![Tests pasando](screenshots/01-tests-passing.png)](screenshots/01-tests-passing.png)
## Diagramas UML
### Diagrama de clases
```mermaid
classDiagram
    class Moment {
        -int id
        -String title
        -String description
        -Emotion emotion
        -LocalDate momentDate
        -LocalDate creationDate
        -LocalDate modificationDate
        +getId() int
        +getTitle() String
        +setTitle(String)
        +getDescription() String
        +setDescription(String)
        +getEmotion() Emotion
        +setEmotion(Emotion)
        +getMomentDate() LocalDate
        +setMomentDate(LocalDate)
    }
    class MomentRepository {
        <<interface>>
        +save(...) Moment
        +findAll() List~Moment~
        +findById(int) Moment
        +deleteById(int) boolean
        +findByEmotion(Emotion) List~Moment~
        +findByDate(LocalDate) List~Moment~
        +findByMonth(YearMonth) List~Moment~
    }
    class MomentRepositoryImpl {
        -Map~Integer, Moment~ moments
    }
    class DiaryController {
        -MomentRepository repository
        -MomentCsvExporter csvExporter
        +addMoment(...) Moment
        +editTitle(int, String) boolean
        +exportToCsv(String) boolean
    }
    class ConsoleView {
        -MomentEditor momentEditor
        +start()
    }
    class MomentEditor {
        +edit()
    }
    class PasswordGate {
        -String CORRECT_PASSWORD
        +authenticate() boolean
    }
    class MomentCsvExporter {
        +export(List~Moment~, String)
    }
    MomentRepositoryImpl ..|> MomentRepository
    DiaryController --> MomentRepository
    DiaryController --> MomentCsvExporter
    ConsoleView --> DiaryController
    ConsoleView --> MomentEditor
    MomentEditor --> DiaryController
```
## Presentación
| | | | |
|---|---|---|---|
| [![Diapositiva 1](presentation/Mi_Diario_01.png)](presentation/Mi_Diario_01.png) | [![Diapositiva 2](presentation/Mi_Diario_02.png)](presentation/Mi_Diario_02.png) | [![Diapositiva 3](presentation/Mi_Diario_03.png)](presentation/Mi_Diario_03.png) | [![Diapositiva 4](presentation/Mi_Diario_04.png)](presentation/Mi_Diario_04.png) |
| [![Diapositiva 5](presentation/Mi_Diario_05.png)](presentation/Mi_Diario_05.png) | [![Diapositiva 6](presentation/Mi_Diario_06.png)](presentation/Mi_Diario_06.png) | [![Diapositiva 7](presentation/Mi_Diario_07.png)](presentation/Mi_Diario_07.png) | [![Diapositiva 8](presentation/Mi_Diario_08.png)](presentation/Mi_Diario_08.png) |
| [![Diapositiva 9](presentation/Mi_Diario_09.png)](presentation/Mi_Diario_09.png) | [![Diapositiva 10](presentation/Mi_Diario_10.png)](presentation/Mi_Diario_10.png) | [![Diapositiva 11](presentation/Mi_Diario_11.png)](presentation/Mi_Diario_11.png) | |
## Autora
**Gema Miguel** — [GitHub](https://github.com/gmp395)
