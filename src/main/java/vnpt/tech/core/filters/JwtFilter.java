package vnpt.tech.core.filters;

import io.jsonwebtoken.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.GenericFilterBean;
import vnpt.tech.entities.security.UserPrincipal;
import vnpt.tech.umgr.repositories.UserRepository;
import vnpt.tech.constants.UserConstant;
import vnpt.tech.umgr.services.UserService;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.*;

/**
 * Created by quocvi3t on 11/15/17.
 */
public class JwtFilter extends GenericFilterBean {
    private static Logger log = LoggerFactory.getLogger(JwtFilter.class);

    private UserRepository userRepository;

    private UserService userService;

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest)servletRequest;
        String authorization = request.getHeader(UserConstant.AUTH_HEADER_STRING);
        if(authorization != null && authorization.startsWith(UserConstant.AUTH_TOKEN_PREFIX)) {
            String token = authorization.substring(UserConstant.AUTH_TOKEN_PREFIX.length());

//            thêm phần này vào để ktra Token mà user gửi lên đã bị cũ | để yêu cầu user đăng nhập lại
//            User user = userRepository.findFirstByJwtToken(token);
//            if(user == null || user.getActive()== null || !user.getActive()){
//                throw new BadRequestAlertException("Invalid JWT signature.", "auth", "Invalid JWT signature.");
////                throw new SignatureException("Invalid JWT signature.");
//            }

            if(validateToken(token)) {
                Authentication authentication = getAuthentication(token);
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        }
        filterChain.doFilter(servletRequest,servletResponse);
    }


    private Authentication getAuthentication(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(UserConstant.JWT_SECRET)
                .parseClaimsJws(token)
                .getBody();
//        List<String> scopes = (ArrayList)claims.get(UserConstant.JWT_SCOPE);
        Integer tmpListLong = (Integer) claims.get(UserConstant.JWT_TENANT_ID);
        Integer tmpListUserId = (Integer) claims.get(UserConstant.JWT_USER_ID);
        Long tenantId = tmpListLong.longValue();
        Long userId = tmpListUserId.longValue();
        List<Long> areaIds = convertIntToLong((List<Integer>) claims.get(UserConstant.JWT_AREA_ID));
        Set<GrantedAuthority> authorities = new HashSet<>();
        Set<String> scopes = userService.getAuthorities(userId);
        for(String scope : scopes) {
            authorities.add(new SimpleGrantedAuthority(scope));
        }

        //User principal = new User(claims.getSubject(), "", authorities);
        UserPrincipal principal = new UserPrincipal(claims.getSubject(), "", authorities, tenantId, userId, areaIds);

        return new UsernamePasswordAuthenticationToken(principal, token, authorities);
    }

    private List<Long> convertIntToLong(List<Integer> integers) {
        List<Long> result = new ArrayList<>();
        if (Objects.nonNull(integers) && integers.size() > 0) {
            for (Integer integer : integers) {
                result.add(integer.longValue());
            }
        }
        return result;
    }

    private boolean validateToken(String authToken) {
        try {
            Jwts.parser().setSigningKey(UserConstant.JWT_SECRET).parseClaimsJws(authToken);
            return true;
        } catch (SignatureException e) {
            log.info("Invalid JWT signature. {}", e.getMessage());
            log.trace("Invalid JWT signature trace", e);
        } catch (MalformedJwtException e) {
            log.info("Invalid JWT token. {}", e.getMessage());
            log.trace("Invalid JWT token trace", e);
        } catch (ExpiredJwtException e) {
//            log.info("Expired JWT token.");
//            log.trace("Expired JWT token trace: {}", e);
        } catch (UnsupportedJwtException e) {
            log.info("Unsupported JWT token. {}", e.getMessage());
            log.trace("Unsupported JWT token trace", e);
        } catch (IllegalArgumentException e) {
            log.info("JWT token compact of handler are invalid. {}", e.getMessage());
            log.trace("JWT token compact of handler are invalid trace", e);
        }
        return false;
    }
}
