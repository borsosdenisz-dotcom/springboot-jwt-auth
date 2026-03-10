# Autentificare JWT cu Spring Boot

O aplicație web full-stack construită cu Spring Boot care implementează autentificare și autorizare bazată pe JWT, cu un frontend simplu în HTML/CSS/JS.

## Funcționalități

- Înregistrare și autentificare utilizatori
- Generare și validare token JWT
- Endpoint-uri securizate cu control al accesului bazat pe roluri
- Frontend static cu pagini de login, înregistrare și profil

## Structura Proiectului

```
src/
├── main/
│   ├── java/org/example/
│   │   ├── config/
│   │   │   └── SecurityConfig.java       # Configurare Spring Security
│   │   ├── controller/
│   │   │   ├── AuthController.java       # Endpoint-uri înregistrare & login
│   │   │   ├── SecureController.java     # Endpoint-uri protejate
│   │   │   └── UserController.java       # Gestionare utilizatori
│   │   ├── demo.config/
│   │   │   └── WebConfig.java            # Configurare Web MVC
│   │   ├── model/                        # Clase entitate
│   │   ├── repository/
│   │   │   └── UserRepository.java       # Repository JPA
│   │   ├── security/                     # Utilitare & filtre JWT
│   │   └── Main.java                     # Punctul de intrare în aplicație
│   └── resources/
│       └── static/
│           ├── css/style.css
│           ├── html/
│           │   ├── login.html
│           │   ├── register.html
│           │   └── profile.html
│           └── js/auth.js
└── test/
```

## Tehnologii Utilizate

- **Java** + **Spring Boot**
- **Spring Security** cu JWT
- **JPA / Hibernate**
- **Maven**
- **HTML / CSS / JavaScript** (frontend)

## Cum Pornești Aplicația

### Cerințe

- Java 17+
- Maven 3.x

### Rulare

```bash
mvn spring-boot:run
```

Aplicația va porni la adresa `http://localhost:8080`.

## Endpoint-uri API

| Metodă | Endpoint | Descriere | Autentificare necesară |
|--------|----------|-----------|------------------------|
| POST | `/auth/register` | Înregistrare utilizator nou | Nu |
| POST | `/auth/login` | Login și primire token JWT | Nu |
| GET | `/secure/**` | Resurse protejate | Da |
| GET | `/user/**` | Endpoint-uri utilizator | Da |

## Flux de Autentificare

1. Înregistrează-te prin `/auth/register`
2. Autentifică-te prin `/auth/login` — vei primi un token JWT
3. Include token-ul în header-ul `Authorization: Bearer <token>` pentru rutele protejate