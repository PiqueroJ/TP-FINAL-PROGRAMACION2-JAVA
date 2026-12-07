package com.Piquero.trabajofinalprog2.utilidades;

import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.repository.EmpleadoRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
public class DatosIniciales implements ApplicationRunner {

    private final EmpleadoRepository empleadoRepository;
    private final PasswordEncoder passwordEncoder;

    public DatosIniciales(EmpleadoRepository empleadoRepository, PasswordEncoder passwordEncoder) {
        this.empleadoRepository = empleadoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!empleadoRepository.existsByUsername("admin")) {
            Empleado admin = new Empleado();
            admin.setNombre("Administrador");
            admin.setApellido("Sistema");
            admin.setCuil("20000000000");
            admin.setEmail("admin@herramientas.local");
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRol(Rol.ADMINISTRADOR);
            empleadoRepository.save(admin);
        }
    }
}
