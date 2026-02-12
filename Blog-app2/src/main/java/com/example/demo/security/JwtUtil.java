package com.example.demo.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {

    // ✅ FIXED 256-bit key (32+ characters)

    private static final String SECRET =
            "THIS_IS_MY_SUPER_STRONG_JWT_SECRET_KEY_32_BYTES_LONG";

    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET.getBytes());

    // ================== GENERATE TOKEN ==================
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // ================== EXTRACT USERNAME ==================
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // ================== VALIDATE TOKEN ==================
    public boolean validtoken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return username.equals(userDetails.getUsername())
                && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        Date exp = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();

        return exp.before(new Date());

    }
}








//package com.example.demo.security;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//import javax.crypto.SecretKey;
//
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//@Component
//public class JwtUtil {
//
//private final String SECRET= "mysecretkey1234456";
//    private final SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
//
//public String genrateToken(String username){
//    Map<String, Object> claims = new HashMap<>();
//
//    return Jwts.builder()
//            .setSubject(username)
//            .setIssuedAt(new Date())
//            .setExpiration(new Date(System.currentTimeMillis() + 1000*60*60))
//          .signWith(SignatureAlgorithm.HS256,SECRET)
//            .compact();
//}
//
//public String extractUsername(String token){
//    return Jwts.parser().setSigningKey(SECRET)
//            .parseClaimsJws(token)
//            .getBody()
//            .getSubject();
//}
//
//public Date extractExpiration(String token){
//    return Jwts.parser()
//            .setSigningKey(key)
//            .parseClaimsJws(token)
//            .getBody()
//            .getExpiration();
//}
//
//public boolean isTokenExpired(String token){
//    return extractExpiration(token).before(new Date());
//}
//
//
//
//public boolean validtoken(String token){
//    try {
//        Jwts.parser().setSigningKey(key).parseClaimsJws(token);
//        return true;
//    }
//
//    catch(Exception e) {
//        return false;
//    }
//
//}
//    public boolean validtoken(String token, UserDetails userDetails) {
//        String username = extractUsername(token);
//        return username.equals(userDetails.getUsername())
//                &&!isTokenExpired(token);
//
//    }
//
//}
