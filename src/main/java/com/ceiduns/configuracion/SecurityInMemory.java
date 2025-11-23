package com.ceiduns.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityInMemory {
    
    private final PasswordEncoder passwordEncoder;
    
    public SecurityInMemory(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    
    @Bean
    UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
            User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build(),
            User.builder()
                .username("secretaria")
                .password(passwordEncoder.encode("sec123"))
                .roles("SECRETARIA")
                .build(),
            User.builder()
                .username("profesor")
                .password(passwordEncoder.encode("prof123"))
                .roles("PROFESOR")
                .build(),
            User.builder()
                .username("alumno")
                .password(passwordEncoder.encode("alu123"))
                .roles("ALUMNO")
                .build()
        );
    }
    
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // ==================== RECURSOS PÚBLICOS ====================
                .requestMatchers("/css/**", "/js/**", "/images/**", "/_frag/**").permitAll()
                .requestMatchers("/", "/index", "/login", "/error/**").permitAll()
                
                // ==================== VERIFICADOR PÚBLICO DE CERTIFICADOS ====================
                // El verificador público debe ser accesible para todos (incluso sin autenticarse)
                .requestMatchers("/certificados/verificar").permitAll()
                .requestMatchers(HttpMethod.POST, "/certificados/verificar").permitAll()
                
                // ==================== ENTIDADES DE CONFIGURACIÓN (solo ADMIN puede modificar) ====================
                // Solo ADMIN puede crear/editar/eliminar configuraciones básicas
                .requestMatchers(HttpMethod.POST, "/modalidades/**", "/idiomas/**", "/niveles/**", 
                                "/tarifas/**", "/tipoestudiantes/**", "/tiponotas/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/modalidades/**", "/idiomas/**", "/niveles/**",
                                "/tarifas/**", "/tipoestudiantes/**", "/tiponotas/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/modalidades/**", "/idiomas/**", "/niveles/**",
                                "/tarifas/**", "/tipoestudiantes/**", "/tiponotas/**").hasRole("ADMIN")
                
                // Todos pueden VER las configuraciones (necesario para formularios)
                .requestMatchers(HttpMethod.GET, "/modalidades/**", "/idiomas/**", "/niveles/**",
                                "/tarifas/**", "/tipoestudiantes/**", "/tiponotas/**")
                                .hasAnyRole("ADMIN", "SECRETARIA", "PROFESOR", "ALUMNO")
                
                // ==================== CERTIFICADOS ====================
                // Rutas específicas para verificación de alumnos - CERTIFICADOS
                .requestMatchers("/certificados/verificar-identidad", "/certificados/mis-certificados/**")
                                .hasRole("ALUMNO")
                
                // Solo ADMIN y PROFESOR pueden generar certificados manualmente
                .requestMatchers(HttpMethod.POST, "/certificados/generar/**")
                                .hasAnyRole("ADMIN", "PROFESOR")
                
                // Ver detalle de certificados (ALUMNO solo sus propios certificados)
                .requestMatchers(HttpMethod.GET, "/certificados/detalle/**")
                                .hasAnyRole("ADMIN", "PROFESOR", "ALUMNO")
                
                // Listar certificados (ADMIN y PROFESOR ven todo, ALUMNO redirige a verificación)
                .requestMatchers(HttpMethod.GET, "/certificados", "/certificados/")
                                .hasAnyRole("ADMIN", "PROFESOR", "ALUMNO")
                
                // ==================== NOTAS ====================
                // Rutas específicas para verificación de alumnos - NOTAS
                .requestMatchers("/notas/verificar-identidad", "/notas/mis-notas/**")
                                .hasRole("ALUMNO")

                // Solo ADMIN y PROFESOR pueden crear/editar/eliminar notas
                .requestMatchers(HttpMethod.POST, "/notas/**")
                                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/notas/**")
                                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/notas/**")
                                .hasRole("ADMIN")
                .requestMatchers("/notas/nuevo", "/notas/editar/**", "/notas/eliminar/**", "/notas/guardar")
                                .hasRole("ADMIN")

                // Ver notas (ADMIN y PROFESOR ven todo, ALUMNO solo sus datos)
                .requestMatchers(HttpMethod.GET, "/notas/**")
                                 .hasAnyRole("ADMIN", "PROFESOR", "ALUMNO")
                
                              // ==================== CICLOS PARA PROFESORES ====================
                              // Rutas específicas para verificación de profesores - CICLOS
                              .requestMatchers("/ciclos/verificar-identidad", "/ciclos/mis-ciclos/**", 
                                              "/ciclos/alumnos/**", "/ciclos/agregar-nota")
                                              .hasRole("PROFESOR")

                              // Solo ADMIN y SECRETARIA pueden crear/editar/eliminar ciclos completamente
                              .requestMatchers(HttpMethod.POST, "/ciclos/**")
                                              .hasAnyRole("ADMIN", "SECRETARIA")
                              .requestMatchers(HttpMethod.PUT, "/ciclos/**")
                                              .hasAnyRole("ADMIN", "SECRETARIA")
                              .requestMatchers(HttpMethod.DELETE, "/ciclos/**")
                                              .hasAnyRole("ADMIN", "SECRETARIA")
                              .requestMatchers("/ciclos/nuevo", "/ciclos/editar/**", "/ciclos/eliminar/**", "/ciclos/guardar")
                                              .hasAnyRole("ADMIN", "SECRETARIA")

                              // PROFESOR puede hacer POST solo para agregar notas
                              .requestMatchers(HttpMethod.POST, "/ciclos/agregar-nota")
                                              .hasRole("PROFESOR")

                              // Ver ciclos (ADMIN, SECRETARIA ven todo, PROFESOR solo sus ciclos asignados)
                              .requestMatchers(HttpMethod.GET, "/ciclos/**")
                                              .hasAnyRole("ADMIN", "SECRETARIA", "PROFESOR")
                
                // ==================== ENTIDADES OPERATIVAS (SECRETARIA y ADMIN) ====================
                .requestMatchers("/alumnos/**", "/horarios/**", 
                                "/aulas/**", "/profesores/**").hasAnyRole("ADMIN", "SECRETARIA")
                
             // ==================== MATRÍCULAS Y PAGOS ====================
             // Rutas específicas para verificación de alumnos - PAGOS
             .requestMatchers("/pagos/verificar-identidad", "/pagos/mis-pagos/**")
                             .hasRole("ALUMNO")

             // Rutas específicas para verificación de alumnos - MATRÍCULAS  
             .requestMatchers("/matriculas/verificar-identidad", "/matriculas/mis-matriculas/**")
                             .hasRole("ALUMNO")

             // ALUMNO puede crear sus propias matrículas y pagos
             .requestMatchers(HttpMethod.POST, "/matriculas/**", "/pagos/**")
                             .hasAnyRole("ADMIN", "SECRETARIA", "ALUMNO")
             .requestMatchers(HttpMethod.GET, "/matriculas/nuevo", "/pagos/nuevo", 
                             "/matriculas/nuevo-con-alumno/**", "/pagos/nuevo-con-alumno/**")
                             .hasAnyRole("ADMIN", "SECRETARIA", "ALUMNO")

             // Solo ADMIN y SECRETARIA pueden modificar/eliminar matrículas y pagos
             .requestMatchers(HttpMethod.PUT, "/matriculas/**", "/pagos/**")
                             .hasAnyRole("ADMIN", "SECRETARIA")
             .requestMatchers(HttpMethod.DELETE, "/matriculas/**", "/pagos/**")
                             .hasAnyRole("ADMIN", "SECRETARIA")
             .requestMatchers("/matriculas/editar/**", "/matriculas/eliminar/**",
                             "/pagos/editar/**", "/pagos/eliminar/**")
                             .hasAnyRole("ADMIN", "SECRETARIA")

             // Ver matrículas y pagos (ADMIN y SECRETARIA ven todo, ALUMNO solo sus datos)
             .requestMatchers(HttpMethod.GET, "/matriculas/**", "/pagos/**")
                             .hasAnyRole("ADMIN", "SECRETARIA", "ALUMNO")
                
                // ==================== VISTAS ESPECIALES PARA ALUMNOS ====================
                .requestMatchers("/mis-notas/**", "/mis-pagos/**", "/mi-perfil/**")
                                .hasAnyRole("ADMIN", "ALUMNO")
                
                // ==================== ADMIN TOTAL ====================
                // ADMIN tiene acceso completo a cualquier cosa no especificada arriba
                .requestMatchers("/**").hasRole("ADMIN")
                
                // Denegar todo lo demás
                .anyRequest().denyAll()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
            )
            .csrf(csrf -> csrf.disable());
            
        return http.build();
    }
}