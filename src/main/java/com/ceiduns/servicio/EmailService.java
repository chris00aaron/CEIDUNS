package com.ceiduns.servicio;

import com.ceiduns.entidades.Alumno;
import com.ceiduns.entidades.Certificado;
import com.ceiduns.entidades.Profesor;

import jakarta.mail.internet.MimeMessage;

import com.ceiduns.entidades.Ciclo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    @Autowired
    private AlumnoService alumnoService;
    
    @Autowired
    private ProfesorService profesorService;
    
    public void enviarNotificacion(String destinatario, String asunto, String mensaje) {
        try {
            SimpleMailMessage email = new SimpleMailMessage();
            email.setTo(destinatario);
            email.setSubject(asunto);
            email.setText(mensaje);
            email.setFrom("tu-email@gmail.com"); // Cambia por tu email
            
            mailSender.send(email);
            System.out.println("Email enviado correctamente a: " + destinatario);
            
        } catch (Exception e) {
            System.err.println("Error enviando email a " + destinatario + ": " + e.getMessage());
        }
    }
    
    // ================== NOTIFICACIONES DE NUEVO CICLO ==================
    
    public void notificarNuevoCicloATodos(Ciclo ciclo) {
        String infoCiclo = construirInfoCiclo(ciclo);
        
        // Enviar a todos los alumnos
        notificarNuevoCicloAAlumnos(infoCiclo);
        
        // Enviar a todos los profesores
        notificarNuevoCicloAProfesores(infoCiclo);
        
        // Enviar a administradores
        notificarNuevoCicloAAdmins(infoCiclo);
    }
    
    public void notificarNuevoCicloAAlumnos(String infoCiclo) {
        List<Alumno> alumnos = alumnoService.listarTodos();
        String asunto = "¡Nuevo Ciclo Disponible! - CEIDUNS";
        
        for (Alumno alumno : alumnos) {
            String mensaje = String.format(
                "Estimado/a %s,\n\n" +
                "¡Tenemos un nuevo ciclo disponible para ti!\n\n" +
                "%s\n\n" +
                "📋 Para inscribirte, contacta con la administración o acércate a nuestras oficinas.\n" +
                "📞 También puedes llamarnos para más información.\n\n" +
                "¡No pierdas esta oportunidad de seguir aprendiendo!\n\n" +
                "Saludos cordiales,\n" +
                "Equipo CEIDUNS",
                alumno.getNombres() + " " + alumno.getApellidos(),
                infoCiclo
            );
            
            enviarNotificacion(alumno.getEmail(), asunto, mensaje);
        }
    }
    
    public void notificarNuevoCicloAProfesores(String infoCiclo) {
        List<Profesor> profesores = profesorService.listarTodos();
        String asunto = "Nuevo Ciclo Creado - Información para Profesores";
        
        for (Profesor profesor : profesores) {
            String mensaje = String.format(
                "Estimado/a Prof. %s,\n\n" +
                "Se ha creado un nuevo ciclo en el sistema:\n\n" +
                "%s\n\n" +
                "📝 Revisa si tienes asignaciones en este ciclo.\n" +
                "📚 Prepara los materiales necesarios si corresponde.\n\n" +
                "Saludos cordiales,\n" +
                "Administración CEIDUNS",
                profesor.getNombres() + " " + profesor.getApellidos(),
                infoCiclo
            );
            
            enviarNotificacion(profesor.getCorreo(), asunto, mensaje);
        }
    }
    
    public void notificarNuevoCicloAAdmins(String infoCiclo) {
        // Lista de emails de administradores (puedes mover esto a properties)
        String[] emailsAdmins = {
            "admin@ceiduns.edu.pe",
            "secretaria@ceiduns.edu.pe"
        };
        
        String asunto = "Nuevo Ciclo Registrado en el Sistema";
        String mensaje = String.format(
            "Administrador/a,\n\n" +
            "Se ha registrado exitosamente un nuevo ciclo:\n\n" +
            "%s\n\n" +
            "✅ El ciclo está activo y listo para recibir matriculaciones.\n" +
            "📧 Se han enviado notificaciones a alumnos y profesores.\n\n" +
            "Sistema CEIDUNS",
            infoCiclo
        );
        
        for (String email : emailsAdmins) {
            enviarNotificacion(email, asunto, mensaje);
        }
    }
    
    public void enviarCertificadoGenerado(Certificado certificado) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Datos del alumno y certificado
            String nombreAlumno = certificado.getMatricula().getAlumno().getNombres() + 
                                 " " + certificado.getMatricula().getAlumno().getApellidos();
            String emailAlumno = certificado.getMatricula().getAlumno().getEmail();
            String nombreCiclo = "Ciclo " + certificado.getMatricula().getCiclo().getNumero() + 
                               " - " + certificado.getMatricula().getCiclo().getIdioma().getNombre();

            helper.setTo(emailAlumno);
            helper.setSubject("🎉 ¡Certificado Generado - CEIDUNS!");
            
            String contenido = """
                <div style="max-width: 600px; margin: 0 auto; font-family: Arial, sans-serif;">
                    <div style="background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); 
                               color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0;">
                        <h1 style="margin: 0; font-size: 28px;">🎓 ¡Felicitaciones!</h1>
                        <p style="margin: 10px 0 0 0; font-size: 18px;">Tu certificado ha sido generado</p>
                    </div>
                    
                    <div style="background: white; padding: 30px; border: 1px solid #e0e0e0; 
                               border-radius: 0 0 10px 10px;">
                        <h2 style="color: #333; margin-top: 0;">Estimado/a %s</h2>
                        
                        <p style="color: #555; line-height: 1.6;">
                            Nos complace informarte que has completado exitosamente el <strong>%s</strong> 
                            y tu certificado digital ha sido generado automáticamente.
                        </p>
                        
                        <div style="background: #f8f9fa; padding: 20px; border-radius: 8px; margin: 20px 0;">
                            <h3 style="margin-top: 0; color: #333;">📋 Detalles del Certificado</h3>
                            <table style="width: 100%%; border-collapse: collapse;">
                                <tr>
                                    <td style="padding: 8px 0; color: #666;"><strong>Código:</strong></td>
                                    <td style="padding: 8px 0; color: #333;">%s</td>
                                </tr>
                                <tr>
                                    <td style="padding: 8px 0; color: #666;"><strong>Promedio Final:</strong></td>
                                    <td style="padding: 8px 0; color: #333;">%.2f / 20</td>
                                </tr>
                                <tr>
                                    <td style="padding: 8px 0; color: #666;"><strong>Fecha:</strong></td>
                                    <td style="padding: 8px 0; color: #333;">%s</td>
                                </tr>
                            </table>
                        </div>
                        
                        <div style="background: #e8f5e8; padding: 15px; border-radius: 8px; margin: 20px 0; border-left: 4px solid #4caf50;">
                            <p style="margin: 0; color: #2e7d32;">
                                <strong>🔒 Certificado con Firma Digital</strong><br>
                                Tu certificado cuenta con firma digital HMAC que garantiza su autenticidad e integridad.
                            </p>
                        </div>
                        
                        <p style="color: #555; line-height: 1.6;">
                            Puedes verificar la autenticidad de tu certificado en cualquier momento visitando 
                            nuestro verificador público e ingresando el código del certificado.
                        </p>
                        
                        <div style="text-align: center; margin: 30px 0;">
                            <a href="http://localhost:8084/certificados/verificar" 
                               style="background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); 
                                      color: white; padding: 12px 30px; text-decoration: none; 
                                      border-radius: 25px; font-weight: bold; display: inline-block;">
                                🔍 Verificar Certificado
                            </a>
                        </div>
                        
                        <hr style="border: none; height: 1px; background: #e0e0e0; margin: 30px 0;">
                        
                        <p style="color: #888; font-size: 14px; text-align: center; margin: 0;">
                            Este es un correo automático del Sistema CEIDUNS<br>
                            <strong>Centro de Idiomas - Universidad Nacional del Santa</strong>
                        </p>
                    </div>
                </div>
                """.formatted(
                    nombreAlumno,
                    nombreCiclo,
                    certificado.getCodigoCertificado(),
                    certificado.getPromedioFinal(),
                    certificado.getFechaGeneracion().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                );

            helper.setText(contenido, true);

            mailSender.send(message);
            System.out.println("✅ Email de certificado enviado a: " + emailAlumno);

        } catch (Exception e) {
            System.err.println("❌ Error al enviar email de certificado: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void enviarNotificacionCertificadoAdmin(Certificado certificado) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            // Email del administrador (puedes configurarlo)
            String emailAdmin = "admin@ceiduns.edu.pe"; // O usar @Value para configurarlo
            
            String nombreAlumno = certificado.getMatricula().getAlumno().getNombres() + 
                                 " " + certificado.getMatricula().getAlumno().getApellidos();
            String nombreCiclo = "Ciclo " + certificado.getMatricula().getCiclo().getNumero();

            helper.setTo(emailAdmin);
            helper.setSubject("📜 Nuevo Certificado Generado - CEIDUNS");
            
            String contenido = """
                <div style="max-width: 600px; margin: 0 auto; font-family: Arial, sans-serif;">
                    <div style="background: #2c3e50; color: white; padding: 20px; text-align: center;">
                        <h1 style="margin: 0;">📜 Certificado Generado</h1>
                        <p style="margin: 10px 0 0 0;">Sistema CEIDUNS</p>
                    </div>
                    
                    <div style="background: white; padding: 20px; border: 1px solid #e0e0e0;">
                        <h3>Se ha generado automáticamente un nuevo certificado:</h3>
                        
                        <ul style="color: #555; line-height: 1.8;">
                            <li><strong>Alumno:</strong> %s</li>
                            <li><strong>Email:</strong> %s</li>
                            <li><strong>Ciclo:</strong> %s</li>
                            <li><strong>Código:</strong> %s</li>
                            <li><strong>Promedio:</strong> %.2f</li>
                            <li><strong>Fecha:</strong> %s</li>
                        </ul>
                        
                        <p style="color: #888; font-size: 12px; margin-top: 20px;">
                            Este certificado ha sido firmado digitalmente y puede ser verificado públicamente.
                        </p>
                    </div>
                </div>
                """.formatted(
                    nombreAlumno,
                    certificado.getMatricula().getAlumno().getEmail(),
                    nombreCiclo,
                    certificado.getCodigoCertificado(),
                    certificado.getPromedioFinal(),
                    certificado.getFechaGeneracion().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                );

            helper.setText(contenido, true);
            mailSender.send(message);
            
            System.out.println("✅ Notificación de certificado enviada a admin");

        } catch (Exception e) {
            System.err.println("❌ Error al enviar notificación admin: " + e.getMessage());
        }
    }
    

    
    // ================== MÉTODOS AUXILIARES ==================
    
    private String construirInfoCiclo(Ciclo ciclo) {
        return String.format(
            "📚 Ciclo %s - %s (%s)\n" +
            "👨‍🏫 Profesor: %s\n" +
            "🕒 Horario: %s - %s\n" +
            "📍 Modalidad: %s\n" +
            "👥 Grupo: %s",
            ciclo.getNumero(),
            ciclo.getIdioma().getNombre(),
            ciclo.getNivel().getNombre(),
            ciclo.getProfesor().getNombres() + " " + ciclo.getProfesor().getApellidos(),
            ciclo.getHorario().getTurno(),
            ciclo.getHorario().getDias(),
            ciclo.getModalidad().getNombre(),
            ciclo.getGrupo()
        );
    }
}