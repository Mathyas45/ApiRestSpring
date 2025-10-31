# 📋 Mejoras Implementadas en Teacher (Guía para Subject)

## ✅ Cambios Realizados

### 1️⃣ **TeacherMapper** (Elimina código repetitivo)
**Ubicación**: `com.mathyas.apirest.mappers.TeacherMapper`

**¿Qué hace?**
- Convierte `Teacher` (entidad) ↔ `TeacherRequest/Response` (DTOs)
- Evita repetir el mapeo manual en cada método del servicio

**Métodos**:
- `toResponse(Teacher)` → convierte entidad a DTO de respuesta
- `toEntity(TeacherRequest)` → convierte request a entidad nueva
- `updateEntity(Teacher, TeacherRequest)` → actualiza entidad existente

**Para Subject**: Crea `SubjectMapper` siguiendo el mismo patrón.

---

### 2️⃣ **Validaciones en TeacherRequest** (Automáticas)
**Ubicación**: `com.mathyas.apirest.dto.Teacher.TeacherRequest`

**Anotaciones usadas**:
- `@NotBlank` → campo obligatorio y no vacío (para Strings)
- `@NotNull` → campo obligatorio (para números, booleanos)
- `@Email` → valida formato de email
- `@Size(min=X, max=Y)` → valida longitud
- `@Min(0)` y `@Max(50)` → valida rango numérico
- `@DecimalMin("0.0")` → valida que sea positivo

**Ventaja**: Spring valida automáticamente cuando usas `@Valid` en el controller.

**Para Subject**: Añade las mismas validaciones en `SubjectRequest`:
- `@NotBlank` en name, code
- `@Size` para limitar caracteres
- `@Min/@Max` para credits, hoursPerWeek, semester

---

### 3️⃣ **GlobalExceptionHandler** (Manejo centralizado de errores)
**Ubicación**: `com.mathyas.apirest.exceptions.GlobalExceptionHandler`

**¿Qué hace?**
- Captura todas las excepciones de la aplicación
- Devuelve respuestas JSON consistentes con statusCode, message y timestamp
- **Elimina la necesidad de try/catch en controladores**

**Excepciones manejadas**:
- `MethodArgumentNotValidException` → errores de validación (`@Valid`) → 400
- `ResourceNotFoundException` → recurso no encontrado → 404
- `ConflictException` → duplicados (email ya existe) → 409
- `BadRequestException` → petición incorrecta → 400
- `Exception` → errores inesperados → 500

**Para Subject**: Ya funciona automáticamente, solo usa las excepciones en el servicio.

---

### 4️⃣ **Excepciones Personalizadas**
**Ubicación**: `com.mathyas.apirest.exceptions.*`

Creadas:
- `ResourceNotFoundException` → cuando no encuentras un teacher/subject por ID
- `ConflictException` → cuando hay duplicados (email, code)
- `BadRequestException` → para validaciones de negocio

**Uso en servicio**:
```java
if(!teacherRepository.findById(id).isPresent()){
    throw new ResourceNotFoundException("Teacher no encontrado");
}

if(teacherRepository.existsByEmail(email)){
    throw new ConflictException("El email ya existe");
}
```

---

### 5️⃣ **TeacherService Refactorizado**
**Cambios**:
✅ Inyección por constructor (en lugar de `@Autowired` en campos)
✅ Usa `TeacherMapper` para eliminar código repetitivo
✅ Usa excepciones específicas (`ResourceNotFoundException`, `ConflictException`)
✅ Logging con SLF4J (`log.info`) en lugar de `System.out.println`
✅ `@Transactional(readOnly=true)` en métodos de lectura

**Para Subject**: Copia la misma estructura.

---

### 6️⃣ **TeacherController Simplificado**
**Cambios**:
✅ Inyección por constructor
✅ Usa `@Valid` para activar validaciones automáticas
✅ **Eliminados todos los try/catch** (GlobalExceptionHandler los maneja)
✅ Devuelve `HttpStatus.CREATED` (201) en create
✅ Código más limpio y fácil de leer

**Para Subject**: Copia la misma estructura.

---

### 7️⃣ **Relación Teacher ↔ Subject** (Ya estaba correcta)
**En Teacher**:
```java
@OneToMany(mappedBy = "teacher", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
private List<Subject> subjects = new ArrayList<>();
```

**En Subject**:
```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "teacher_id", nullable = false)
private Teacher teacher;
```

✅ **Relación correcta**: Un teacher → muchos subjects, un subject → un teacher.

---

## 🎯 Para Implementar lo Mismo en Subject

### Archivos a crear:

1. **SubjectMapper.java**
```java
@Component
public class SubjectMapper {
    public SubjectResponse toResponse(Subject subject) { ... }
    public Subject toEntity(SubjectRequest request) { ... }
    public void updateEntity(Subject subject, SubjectRequest request) { ... }
}
```

2. **SubjectRequest.java** (añadir validaciones)
```java
@Data
public class SubjectRequest {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String name;
    
    @NotBlank(message = "El código es obligatorio")
    @Size(max = 255)
    private String code;
    
    @Size(max = 500)
    private String description;
    
    @NotNull(message = "Los créditos son obligatorios")
    @Min(value = 1, message = "Mínimo 1 crédito")
    @Max(value = 10, message = "Máximo 10 créditos")
    private Integer credits;
    
    @NotNull(message = "Las horas por semana son obligatorias")
    @Min(value = 1)
    @Max(value = 40)
    private Integer hoursPerWeek;
    
    @NotNull(message = "El semestre es obligatorio")
    @Min(value = 1)
    @Max(value = 10)
    private Integer semester;
    
    @NotNull(message = "El ID del teacher es obligatorio")
    private Long teacherId; // Para asignar el profesor
    
    private Boolean status;
}
```

3. **SubjectResponse.java**
```java
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubjectResponse {
    private Long id;
    private String name;
    private String code;
    private String description;
    private Integer credits;
    private Integer hoursPerWeek;
    private Integer semester;
    private Boolean status;
    // Opcional: incluir datos básicos del teacher
    private Long teacherId;
    private String teacherName;
}
```

4. **SubjectService.java** (siguiendo el patrón de TeacherService)
```java
@Service
public class SubjectService {
    private static final Logger log = LoggerFactory.getLogger(SubjectService.class);
    
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;
    private final SubjectMapper subjectMapper;
    
    public SubjectService(SubjectRepository subjectRepository, 
                         TeacherRepository teacherRepository,
                         SubjectMapper subjectMapper) {
        this.subjectRepository = subjectRepository;
        this.teacherRepository = teacherRepository;
        this.subjectMapper = subjectMapper;
    }
    
    @Transactional
    public SubjectResponse create(SubjectRequest request) {
        // Validar que no exista el code
        if(subjectRepository.existsByCode(request.getCode())){
            throw new ConflictException("El código ya existe");
        }
        
        // Buscar el teacher
        Teacher teacher = teacherRepository.findById(request.getTeacherId())
            .orElseThrow(() -> new ResourceNotFoundException("Teacher no encontrado"));
        
        // Crear subject
        Subject subject = subjectMapper.toEntity(request);
        subject.setTeacher(teacher);
        
        Subject saved = subjectRepository.save(subject);
        log.info("Subject creado con ID: {}", saved.getId());
        
        return subjectMapper.toResponse(saved);
    }
    
    // ... resto de métodos siguiendo el mismo patrón
}
```

5. **SubjectController.java**
```java
@RestController
@RequestMapping("/subjects")
public class SubjectController {
    private final SubjectService subjectService;
    
    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }
    
    @PostMapping("/create")
    public ResponseEntity<SubjectResponse> create(@Valid @RequestBody SubjectRequest request) {
        SubjectResponse response = subjectService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    // ... resto de endpoints
}
```

6. **SubjectRepository.java** (añadir métodos necesarios)
```java
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    boolean existsByCode(String code);
    boolean existsByCodeAndIdNot(String code, Long id);
}
```

---

## 📊 Arquitectura del Proyecto

**Tipo**: Arquitectura en Capas (Layered Architecture)

**Capas**:
1. **Controller** → Recibe requests HTTP, valida con `@Valid`, devuelve responses
2. **Service** → Lógica de negocio, transacciones, validaciones de dominio
3. **Repository** → Acceso a datos (JPA), consultas SQL
4. **Model** → Entidades JPA (tablas de BD)
5. **DTO** → Request/Response (datos que entran/salen de la API)
6. **Mapper** → Conversión entre entidades y DTOs
7. **Exception** → Manejo global de errores

**Ventajas**:
- ✅ Separación de responsabilidades clara
- ✅ Fácil de testear (puedes mockear cada capa)
- ✅ Escalable y mantenible
- ✅ Estándar en la industria para Spring Boot

**Para entrevistas di**: 
> "Uso arquitectura en capas (Layered Architecture) con Spring Boot, separando responsabilidades entre Controller (API), Service (lógica de negocio), Repository (acceso a datos) y DTOs para la comunicación. También implemento manejo global de excepciones con @ControllerAdvice y validaciones automáticas con Bean Validation."

---

## 🚀 Próximos Pasos Recomendados

1. ✅ Implementar Subject siguiendo este patrón
2. 📄 Añadir paginación (`Pageable`) en `findAll()`
3. 🧪 Escribir tests unitarios con JUnit y Mockito
4. 📚 Documentar API con Swagger/OpenAPI (springdoc-openapi)
5. 🔍 Añadir búsquedas personalizadas (por nombre, por teacher, etc.)
6. 🎨 Considerar MapStruct para mapeo automático (más avanzado)

---

## ❓ Preguntas Frecuentes

**P: ¿Por qué usar DTOs en lugar de devolver las entidades directamente?**
R: Para evitar exponer toda la estructura de BD, prevenir loops de serialización (relaciones bidireccionales), y tener control sobre qué datos se envían/reciben.

**P: ¿Dónde pongo las validaciones?**
R: 
- **Sintácticas** (formato, longitud) → DTOs con anotaciones (`@NotBlank`, etc.)
- **De negocio** (email duplicado, límites) → Service
- **Consultas** → Repository

**P: ¿Por qué inyección por constructor?**
R: Facilita testing (puedes pasar mocks), hace las dependencias explícitas, y es inmutable (final).

**P: ¿Qué es `@Transactional(readOnly=true)`?**
R: Optimización para operaciones de solo lectura. Le dice a Hibernate que no sincronice cambios.

**P: ¿Por qué `FetchType.LAZY` en las relaciones?**
R: Para evitar traer datos innecesarios. Solo carga la relación cuando la accedes explícitamente (evita N+1 queries).

---

## 🎓 Conceptos Clave para la Entrevista

✅ **Arquitectura en capas** (Controller, Service, Repository, DTO, Mapper)
✅ **Inyección de dependencias por constructor**
✅ **Bean Validation** (`@Valid`, `@NotBlank`, etc.)
✅ **Manejo global de excepciones** (`@RestControllerAdvice`)
✅ **DTOs** para separar la API de las entidades
✅ **Transacciones** (`@Transactional`)
✅ **Logging** (SLF4J en lugar de System.out)
✅ **Códigos HTTP correctos** (201 Created, 404 Not Found, 409 Conflict)
✅ **Relaciones JPA** (OneToMany, ManyToOne, FetchType.LAZY)
✅ **Repository pattern** con Spring Data JPA

---

**¡Ahora tienes una base sólida para implementar Subject y demostrar conocimientos de nivel junior/semisenior en Spring Boot!** 🚀

