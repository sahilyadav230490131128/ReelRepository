package com.example.EEIC.Service;

import com.example.EEIC.Config.JwtConfig;
import com.example.EEIC.Entities.Jwt;
import com.example.EEIC.Entities.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;

@AllArgsConstructor
@Service
public class JwtService {

    private final JwtConfig jwtConfig;

    public Jwt generateAccessToken(User user)
    {
        return generateToken(user, jwtConfig.getAccessTokenExpiration());
    }
    public Jwt generateRefreshToken(User user)
    {
        return generateToken(user, jwtConfig.getRefreshTokenExpiration());
    }
    public Jwt generateToken(User user, long tokenExpiration)
    {

        var claim = Jwts.claims()
                .subject(user.getId().toString())
                .add("name",user.getName())
                .add("email",user.getEmail())
                .add("role",user.getRole())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*tokenExpiration))
                .build();

        return new Jwt(claim, jwtConfig.getSecretKey());
    }
    public Jwt parseToken(String Token)
    {
        try{
            Claims claim = getClaims(Token);
            return new Jwt(claim, jwtConfig.getSecretKey());
        }catch (JwtException ex)
        {
            return null;
        }
    }
//    public boolean validateToken(String token)
//    {
//        try {
//            Claims claims = getClaims(token);
//            return claims.getExpiration().after(new Date());
//        }
//        catch (JwtException ex)
//        {
//            System.out.println(ex.getMessage());
//            return false;
//        }
//    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(jwtConfig.getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getEmailFromToken(String token)
    {
        return getClaims(token).getSubject();
    }
}
