package com.ceiduns.servicio;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class FirmaDigitalService {
    
    @Value("${app.certificado.secret-key:MiClaveSecretaParaCertificados2024!}")
    private String secretKey;
    
    private static final String HMAC_ALGORITHM = "HmacSHA256";
    
    public String generarFirmaDigital(String datosCertificado) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALGORITHM);
            SecretKeySpec secretKeySpec = new SecretKeySpec(
                secretKey.getBytes(StandardCharsets.UTF_8), 
                HMAC_ALGORITHM
            );
            mac.init(secretKeySpec);
            
            // Agregar timestamp para mayor seguridad
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            String dataToSign = datosCertificado + "|" + timestamp;
            
            byte[] signature = mac.doFinal(dataToSign.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(signature);
            
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("Error al generar la firma digital", e);
        }
    }
    
    public boolean verificarFirmaDigital(String datosCertificado, String firmaExistente) {
        String firmaCalculada = generarFirmaDigital(datosCertificado);
        return firmaCalculada.equals(firmaExistente);
    }
    
    public String generarCodigoCertificado(Long alumnoId, Long cicloId) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String codigo = "CERT-" + alumnoId + "-" + cicloId + "-" + timestamp.substring(timestamp.length() - 6);
        return codigo;
    }
}