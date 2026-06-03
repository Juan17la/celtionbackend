package com.peciatech.celtionbackend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final TareaRepository tareaRepository;
    private final UserRepository userRepository;

    public DataSeeder(TareaRepository tareaRepository, UserRepository userRepository) {
        this.tareaRepository = tareaRepository;
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        // Seed users
        userRepository.guardar(new UserReqDTO("juan_admin", "juan@peciatech.com", "Juan Diego Admin", "ADMIN"));
        userRepository.guardar(new UserReqDTO("maria_dev", "maria@peciatech.com", "Maria Developer", "DEVELOPER"));
        userRepository.guardar(new UserReqDTO("carlos_tester", "carlos@peciatech.com", "Carlos Tester", "TESTER"));
        userRepository.guardar(new UserReqDTO("ana_pm", "ana@peciatech.com", "Ana Project Manager", "PM"));
        userRepository.guardar(new UserReqDTO("luis_user", "luis@peciatech.com", "Luis User", "USER"));
        userRepository.guardar(new UserReqDTO("sofia_dev", "sofia@peciatech.com", "Sofia Developer", "DEVELOPER"));
        userRepository.guardar(new UserReqDTO("pedro_admin", "pedro@peciatech.com", "Pedro Admin", "ADMIN"));
        userRepository.guardar(new UserReqDTO("laura_tester", "laura@peciatech.com", "Laura Tester", "TESTER"));
        userRepository.guardar(new UserReqDTO("diego_pm", "diego@peciatech.com", "Diego Project Manager", "PM"));
        userRepository.guardar(new UserReqDTO("elena_user", "elena@peciatech.com", "Elena User", "USER"));

        // Seed tasks
        tareaRepository.guardar(new TareaReqDTO("Configurar MongoDB", "Instalar y configurar base de datos MongoDB para el proyecto"));
        tareaRepository.guardar(new TareaReqDTO("Implementar autenticacion", "Desarrollar modulo de login y registro de usuarios"));
        tareaRepository.guardar(new TareaReqDTO("Crear API REST", "Disenar e implementar los endpoints principales del backend"));
        tareaRepository.guardar(new TareaReqDTO("Pruebas unitarias", "Escribir pruebas unitarias para todos los servicios"));
        tareaRepository.guardar(new TareaReqDTO("Documentar API", "Generar documentacion OpenAPI/Swagger de los endpoints"));
        tareaRepository.guardar(new TareaReqDTO("Desplegar en servidor", "Configurar CI/CD y despliegue en servidor de produccion"));
        tareaRepository.guardar(new TareaReqDTO("Optimizar queries", "Revisar y optimizar las consultas a la base de datos"));
        tareaRepository.guardar(new TareaReqDTO("Implementar cache", "Agregar cache Redis para mejorar rendimiento"));
        tareaRepository.guardar(new TareaReqDTO("Revision de seguridad", "Auditar endpoints y corregir vulnerabilidades"));
        tareaRepository.guardar(new TareaReqDTO("Migrar datos legacy", "Migrar datos del sistema anterior al nuevo backend"));

        System.out.println("=== DATA SEEDER ===");
        System.out.println("Usuarios de demo creados: 10");
        System.out.println("Tareas de demo creadas: 10");
        System.out.println("===================");
    }
}
