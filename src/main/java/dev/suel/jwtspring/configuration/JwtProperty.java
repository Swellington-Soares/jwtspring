package dev.suel.jwtspring.configuration;


import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties("jwt")
@Getter
@Setter
public class JwtProperty {
    private String issuer = "sw_issuer";
    private String signKey = "12345678";
    private Long expirationMinutes = 10L;
}
