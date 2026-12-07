package com.Piquero.trabajofinalprog2.service;

import com.Piquero.trabajofinalprog2.modelos.Empleado;
import com.Piquero.trabajofinalprog2.repository.EmpleadoRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UsuarioDetailsService implements UserDetailsService{
       
             private final EmpleadoRepository empleadoRepository;

       public UsuarioDetailsService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }
       
       @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Empleado empleado = empleadoRepository
                .findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Usuario o contraseña incorrectos"));

        return User.withUsername(empleado.getUsername())
                .password(empleado.getPassword())
                .roles(empleado.getRol().name())
                .build();
    }
}
