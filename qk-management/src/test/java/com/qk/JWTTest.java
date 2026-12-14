package com.qk;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JWTTest {
    @Test
    public void jwtTest(){
        Map<String, Object> claims = new HashMap<>();
        claims.put("id",10);
        claims.put("username","zhangsan");
        String jwt = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, "1234ccadam1234")//设置签名算法和对相应的密钥
                .addClaims(claims)
                .setExpiration(new Date(System.currentTimeMillis() + 12 * 3600 * 1000))
                .compact();
        System.out.println(jwt);
    }
    @Test
    public void testParseJwt(){
        String jwt = "eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MTAsInVzZXJuYW1lIjoiemhhbmdzYW4iLCJleHAiOjE3NzgwMTQ1MzF9.32MXnvSScjvxjcCAR6zP97u9BmwHfcJf9wEyW4CaOzs";
        Claims claims = Jwts.parser().setSigningKey("1234ccadam1234")
                .parseClaimsJws(jwt)
                .getBody();
        Object id = claims.get("id");
        System.out.println(id);
        Object username = claims.get("username");
        System.out.println(username);
        System.out.println(claims);
    }
}
