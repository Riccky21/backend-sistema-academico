# 🎓 Sistema Académico – Backend (Grupo 02)

Backend del sistema académico desarrollado como proyecto académico con una arquitectura cliente-servidor.

* **Backend:** Java + Spring Boot (entregado terminado por el docente)
* **Frontend:** Angular (lo desarrolla cada alumno)
* **Base de datos:** MySQL
* **Pruebas de API:** Postman

## 📋 Descripción

El docente entrega el backend terminado (API REST). Cada alumno desarrolla en **Angular** el módulo de **una tabla** (listar, registrar, editar y eliminar), consumiendo los endpoints de este documento y cargando los combos (selectores) de los campos foráneos con los endpoints de `/api/util`.

Los endpoints de estas tablas **no usan token**: no hace falta hacer login ni enviar el header `Authorization`.

## 🛠️ Tecnologías utilizadas

### Backend

* Java 25
* Spring Boot 4.1.1
* Spring Data JPA
* Spring Security (los endpoints de este documento están abiertos con `permitAll`)
* Maven (incluye `mvnw`)
* MySQL

### Frontend (a cargo de los alumnos)

* Angular
* TypeScript
* HTML5 y CSS3

### Herramientas

* Postman
* Git

## ▶️ Ejecución del backend

1. Crear la base de datos ejecutando el script `SQL_Grupo02_Sistema_Academco.sql` en MySQL. Crea la base `grupo02_sistema_academico` con datos de ejemplo.
2. Revisar `src/main/resources/application.properties` y ajustar el usuario y la contraseña de MySQL a tu máquina (por defecto `root` / `mysql`).
3. Levantar el backend:

```bash
./mvnw spring-boot:run
```

En Windows: `mvnw.cmd spring-boot:run`.

El servidor estará disponible en:

```
http://localhost:8091
```

El backend acepta peticiones del frontend solo desde `http://localhost:4200` (CORS). Levanta Angular con `ng serve` en ese puerto.

## 👥 Asignación de tablas

| N° | Código | Alumno | Tabla asignada | Ruta base |
| -- | ------ | ------ | -------------- | --------- |
| 1 | N04442441 | Perez Ponseca Cristian Jesus | `Curso` | `/api/cursos` |
| 2 | N04442017 | Fernandez Quille Josue Gonzalo | `Estudiante` | `/api/estudiantes` |
| 3 | N04434066 | Vargas Arraiza Ricardo Andrés | `Matricula` | `/api/matriculas` |
| 4 | N04444056 | Montalván Neira Guido Stefano | `Seccion` | `/api/secciones` |
| 5 | N04443748 | Rivera Aguilar Brayan Fabricio | `Profesor` | `/api/profesores` |

Cada alumno trabaja **solo su tabla**, pero puede ver el resto de secciones para entender cómo se relacionan.

## 📌 Reglas generales para consumir la API

**URL base:** `http://localhost:8091`

### Operaciones de cada tabla

Las cinco tablas tienen exactamente los mismos endpoints. Reemplaza `{ruta}` por la ruta base de tu tabla (por ejemplo `cursos`).

| Operación | Método | Endpoint | Cuerpo | Respuesta |
| --------- | ------ | -------- | ------ | --------- |
| Listar | `GET` | `/api/{ruta}` | — | `200` y lista de registros |
| Obtener por id | `GET` | `/api/{ruta}/{id}` | — | `200` y el registro, o `404` si no existe |
| **Registrar** | `POST` | `/api/{ruta}` | JSON **sin** el id | `200` y el registro creado (con su id) |
| Actualizar | `PUT` | `/api/{ruta}/{id}` | JSON del registro | `200` y el registro actualizado, o `404` si no existe |
| Eliminar | `DELETE` | `/api/{ruta}/{id}` | — | `200`, o `404` si no existe |

### Cómo enviar los campos foráneos

Los campos foráneos se envían como **objeto con solo su id**, no como número suelto:

```json
"usuario": { "idUsuario": 2 },
"nivel": { "idDataCatalogo": 1 }
```

* Si la clave foránea apunta a un **usuario**, el id se llama `idUsuario`.
* Si apunta a un **catálogo** (nivel, periodo, jornada, carrera, etc.), el id se llama `idDataCatalogo`.
* Si apunta a otra tabla, el id lleva el nombre de esa tabla: `idCurso`, `idProfesor`, `idEstudiante`, `idSeccion`.

### Formatos de datos

| Tipo | Formato | Ejemplo |
| ---- | ------- | ------- |
| Fecha y hora | `yyyy-MM-dd'T'HH:mm:ss` | `"2026-12-01T10:00:00"` |
| Decimal | número JSON con punto | `350.00` |
| Entero | número JSON | `4` |
| Estado | texto; `"1"` = activo | `"1"` |

### Puntos importantes

* En el **PUT** el id va en la **URL** (`/api/cursos/1`). Envía también el JSON completo del registro.
* En el **POST** no envíes el id: lo genera la base de datos.
* Siempre envía el header `Content-Type: application/json` en `POST` y `PUT`.
* Si un campo obligatorio de la base de datos (`NOT NULL`) llega vacío, el backend responde con error `500`.
* Los valores por defecto de la base de datos **no se aplican** si omites el campo: envía siempre `creditos`, `estado`, `fechaMatricula` y `montoPago`.

## 🔗 Endpoints para cargar los combos (campos foráneos)

Todos son `GET`, no necesitan token y se cargan **al abrir el formulario**.

| Endpoint | Qué devuelve | Valor del combo | Texto a mostrar |
| -------- | ------------ | --------------- | --------------- |
| `/api/util/listaUsuarios` | Usuarios | `idUsuario` | `nombreCompleto` |
| `/api/util/listaCursos` | Cursos | `idCurso` | `codigoCurso` y `nombre` |
| `/api/util/listaProfesores` | Profesores | `idProfesor` | `codigoProfesor` y `usuario.nombreCompleto` |
| `/api/util/listaEstudiantes` | Estudiantes | `idEstudiante` | `codigoEstudiante` y `usuario.nombreCompleto` |
| `/api/util/listaSecciones` | Secciones | `idSeccion` | `curso.nombre` y `aula` |
| `/api/util/listaNivelAcademico` | Catálogo: nivel académico | `idDataCatalogo` | `descripcion` |
| `/api/util/listaPeriodoAcademico` | Catálogo: periodo académico | `idDataCatalogo` | `descripcion` |
| `/api/util/listaEstadoDeMatricula` | Catálogo: estado de matrícula | `idDataCatalogo` | `descripcion` |
| `/api/util/listaJornada` | Catálogo: jornada | `idDataCatalogo` | `descripcion` |
| `/api/util/listaAreaDeCurso` | Catálogo: área de curso | `idDataCatalogo` | `descripcion` |
| `/api/util/listaCarrera` | Catálogo: carrera | `idDataCatalogo` | `descripcion` |
| `/api/util/listaTipoDeContrato` | Catálogo: tipo de contrato | `idDataCatalogo` | `descripcion` |

Ejemplo de respuesta de un combo de catálogo (`/api/util/listaNivelAcademico`):

```json
[
  { "idDataCatalogo": 1, "descripcion": "Pregrado", "estado": "1", "catalogo": { "idCatalogo": 1, "descripcion": "Nivel Académico", "estado": "1" } },
  { "idDataCatalogo": 2, "descripcion": "Postgrado", "estado": "1", "catalogo": { "idCatalogo": 1, "descripcion": "Nivel Académico", "estado": "1" } }
]
```

Ejemplo de respuesta de un combo de usuarios (`/api/util/listaUsuarios`):

```json
[
  { "idUsuario": 1, "nombreCompleto": "…", "dni": "…", "correo": "…" }
]
```

> `listaUsuarios` devuelve **todos** los usuarios (sin filtrar por rol).

### Ejemplo en Angular

```typescript
// util.service.ts
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class UtilService {
  private api = 'http://localhost:8091/api/util';
  constructor(private http: HttpClient) {}

  listaNivelAcademico() { return this.http.get<any[]>(`${this.api}/listaNivelAcademico`); }
  listaAreaDeCurso()    { return this.http.get<any[]>(`${this.api}/listaAreaDeCurso`); }
}
```

```html
<!-- el valor del combo es el objeto con su id -->
<select [(ngModel)]="curso.nivel" name="nivel">
  <option *ngFor="let n of niveles" [ngValue]="{ idDataCatalogo: n.idDataCatalogo }">{{ n.descripcion }}</option>
</select>
```

---

## 1️⃣ Alumno 1 – `Curso`

**Alumno:** Perez Ponseca Cristian Jesus (N04442441)
**Ruta base:** `/api/cursos`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idCurso` | número | — | Lo genera la base de datos |
| `nivel` | objeto | ✅ | Clave foránea a catálogo |
| `areaCurso` | objeto | ✅ | Clave foránea a catálogo |
| `codigoCurso` | texto | ✅ | Hasta 20 caracteres, por ejemplo `"CUR-06"` |
| `nombre` | texto | ✅ | Hasta 100 caracteres |
| `creditos` | número | No | Entero. Envíalo siempre (la BD usa 3 por defecto) |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `nivel` | `GET /api/util/listaNivelAcademico` | `idDataCatalogo` | `descripcion` |
| `areaCurso` | `GET /api/util/listaAreaDeCurso` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/cursos`

```json
{
  "nivel": { "idDataCatalogo": 1 },
  "areaCurso": { "idDataCatalogo": 10 },
  "codigoCurso": "CUR-06",
  "nombre": "Desarrollo Web con Angular",
  "creditos": 4,
  "estado": "1"
}
```

### Actualizar – `PUT /api/cursos/{id}`

Mismo JSON en el cuerpo. Ejemplo: `PUT /api/cursos/1`.

---

## 2️⃣ Alumno 2 – `Estudiante`

**Alumno:** Fernandez Quille Josue Gonzalo (N04442017)
**Ruta base:** `/api/estudiantes`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idEstudiante` | número | — | Lo genera la base de datos |
| `usuario` | objeto | ✅ | Clave foránea a usuario |
| `carreraCatalogo` | objeto | ✅ | Clave foránea a catálogo de carreras |
| `codigoEstudiante` | texto | ✅ | Hasta 20 caracteres, por ejemplo `"EST-06"` |
| `carrera` | texto | No | Texto libre, hasta 100 caracteres |
| `estado` | texto | No | `"1"` = activo |

> ⚠️ El combo de carrera se envía en el campo **`carreraCatalogo`** (objeto). El campo **`carrera`** es un texto aparte.

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `usuario` | `GET /api/util/listaUsuarios` | `idUsuario` | `nombreCompleto` |
| `carreraCatalogo` | `GET /api/util/listaCarrera` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/estudiantes`

```json
{
  "usuario": { "idUsuario": 2 },
  "carreraCatalogo": { "idDataCatalogo": 13 },
  "codigoEstudiante": "EST-06",
  "carrera": "Ingeniería de Sistemas",
  "estado": "1"
}
```

### Actualizar – `PUT /api/estudiantes/{id}`

Mismo JSON en el cuerpo. Ejemplo: `PUT /api/estudiantes/1`.

---

## 3️⃣ Alumno 3 – `Matricula`

**Alumno:** Vargas Arraiza Ricardo Andrés (N04434066)
**Ruta base:** `/api/matriculas`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idMatricula` | número | — | Lo genera la base de datos |
| `estudiante` | objeto | ✅ | Clave foránea a estudiante |
| `seccion` | objeto | ✅ | Clave foránea a sección |
| `estadoMatricula` | objeto | ✅ | Clave foránea a catálogo |
| `fechaMatricula` | fecha y hora | No | `yyyy-MM-dd'T'HH:mm:ss`. Si no la envías queda vacía |
| `montoPago` | decimal | No | Máximo `99999999.99` |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `estudiante` | `GET /api/util/listaEstudiantes` | `idEstudiante` | `codigoEstudiante` y `usuario.nombreCompleto` |
| `seccion` | `GET /api/util/listaSecciones` | `idSeccion` | `curso.nombre` y `aula` |
| `estadoMatricula` | `GET /api/util/listaEstadoDeMatricula` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/matriculas`

```json
{
  "estudiante": { "idEstudiante": 1 },
  "seccion": { "idSeccion": 1 },
  "estadoMatricula": { "idDataCatalogo": 5 },
  "fechaMatricula": "2026-12-01T10:00:00",
  "montoPago": 350.00
}
```

### Actualizar – `PUT /api/matriculas/{id}`

Mismo JSON en el cuerpo. Ejemplo: `PUT /api/matriculas/1`.

---

## 4️⃣ Alumno 4 – `Seccion`

**Alumno:** Montalván Neira Guido Stefano (N04444056)
**Ruta base:** `/api/secciones`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idSeccion` | número | — | Lo genera la base de datos |
| `curso` | objeto | ✅ | Clave foránea a curso |
| `profesor` | objeto | ✅ | Clave foránea a profesor |
| `periodo` | objeto | ✅ | Clave foránea a catálogo |
| `jornada` | objeto | ✅ | Clave foránea a catálogo |
| `aula` | texto | No | Hasta 20 caracteres, por ejemplo `"A-101"` |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `curso` | `GET /api/util/listaCursos` | `idCurso` | `codigoCurso` y `nombre` |
| `profesor` | `GET /api/util/listaProfesores` | `idProfesor` | `codigoProfesor` y `usuario.nombreCompleto` |
| `periodo` | `GET /api/util/listaPeriodoAcademico` | `idDataCatalogo` | `descripcion` |
| `jornada` | `GET /api/util/listaJornada` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/secciones`

```json
{
  "curso": { "idCurso": 1 },
  "profesor": { "idProfesor": 1 },
  "periodo": { "idDataCatalogo": 3 },
  "jornada": { "idDataCatalogo": 8 },
  "aula": "A-101",
  "estado": "1"
}
```

### Actualizar – `PUT /api/secciones/{id}`

Mismo JSON en el cuerpo. Ejemplo: `PUT /api/secciones/1`.

---

## 5️⃣ Alumno 5 – `Profesor`

**Alumno:** Rivera Aguilar Brayan Fabricio (N04443748)
**Ruta base:** `/api/profesores`

### Campos

| Campo | Tipo | Obligatorio | Detalle |
| ----- | ---- | ----------- | ------- |
| `idProfesor` | número | — | Lo genera la base de datos |
| `usuario` | objeto | ✅ | Clave foránea a usuario |
| `tipoContrato` | objeto | ✅ | Clave foránea a catálogo |
| `codigoProfesor` | texto | ✅ | Hasta 20 caracteres, por ejemplo `"PRO-06"` |
| `especialidad` | texto | No | Hasta 100 caracteres |
| `estado` | texto | No | `"1"` = activo |

### Combos que debe cargar

| Campo foráneo | Endpoint | Valor | Texto |
| ------------- | -------- | ----- | ----- |
| `usuario` | `GET /api/util/listaUsuarios` | `idUsuario` | `nombreCompleto` |
| `tipoContrato` | `GET /api/util/listaTipoDeContrato` | `idDataCatalogo` | `descripcion` |

### Registrar – `POST /api/profesores`

```json
{
  "usuario": { "idUsuario": 2 },
  "tipoContrato": { "idDataCatalogo": 18 },
  "codigoProfesor": "PRO-06",
  "especialidad": "Desarrollo de Software",
  "estado": "1"
}
```

### Actualizar – `PUT /api/profesores/{id}`

Mismo JSON en el cuerpo. Ejemplo: `PUT /api/profesores/1`.

---

## 🧪 Pruebas con Postman

El proyecto incluye la colección **`Grupo02_Sistema_Academico.postman_collection.json`**.

1. En Postman: **Import** y selecciona el archivo.
2. La colección ya trae la variable `baseUrl` con el valor `http://localhost:8091`. Cámbiala si tu backend usa otro puerto.
3. Con el backend levantado, abre la carpeta de **tu alumno**. Cada carpeta contiene, en este orden:
   * **Combos:** los `GET` de `/api/util` que llenan tus selectores. Guardan automáticamente el primer id de cada lista para usarlo en el registro.
   * **1. Registrar** (`POST`): crea un registro con esos ids y guarda el id creado.
4. Para correr toda una carpeta de una vez: clic derecho sobre ella, **Run folder**.

Cada petición incluye pruebas automáticas (pestaña **Tests**) que verifican el código de respuesta esperado (`200`) y que la lista de cada combo no esté vacía.

> Cada vez que ejecutas **Registrar** se crea un registro nuevo en la base. Para repetir la prueba sin acumular datos, bórralo con `DELETE /api/{ruta}/{id}` o vuelve a ejecutar el script SQL.

### 📎 IDs de referencia (datos de ejemplo del script)

| Dato | Ids |
| ---- | --- |
| Usuarios | `1` a `5` |
| Cursos / Estudiantes / Profesores / Secciones / Matrículas | `1` a `5` en cada tabla |
| Nivel académico | `1` Pregrado, `2` Postgrado |
| Periodo académico | `3` 2026-I, `4` 2026-II |
| Estado de matrícula | `5` Registrada, `6` Aprobada, `7` Retirada |
| Jornada | `8` Mañana, `9` Noche |
| Área de curso | `10` Desarrollo de Software, `11` Datos e Inteligencia de Negocios, `12` Gestión y Procesos |
| Carrera | `13` Ing. Sistemas, `14` Administración, `15` Contabilidad, `16` Derecho, `17` Ing. Civil |
| Tipo de contrato | `18` Tiempo Completo, `19` Tiempo Parcial |

Estos ids sirven para probar rápido, pero en Angular **siempre carga los combos desde `/api/util`**; no escribas ids fijos en el código.

## ❗ Errores comunes

| Síntoma | Causa probable |
| ------- | -------------- |
| `401` | Estás llamando a una ruta que no es de este documento, o con la ruta mal escrita. |
| Error de CORS en el navegador | Angular no está corriendo en `http://localhost:4200`. |
| `500` al registrar | Falta un campo obligatorio, o enviaste un campo foráneo como número suelto en vez de objeto `{ "idXxx": n }`. |
| `404` en el PUT | El id de la URL no existe. |
| El `PUT` no cambia el registro esperado | Revisa que el id esté en la URL (`/api/cursos/1`), no solo en el JSON. |
| En `Estudiante` la carrera no se guarda | Usa `carreraCatalogo` (objeto) para el combo; `carrera` es solo texto. |
| `fechaMatricula` queda vacía | No la enviaste, o el formato no es `yyyy-MM-dd'T'HH:mm:ss`. |
| `404` al obtener por id | El registro no existe. |

## 📄 Licencia

Proyecto desarrollado con fines académicos.
