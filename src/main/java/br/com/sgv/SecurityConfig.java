package br.com.sgv;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * Configuracao de seguranca da aplicacao.
 *
 * <p>Projeto de estudos: login por formulario, senhas com BCrypt
 * e autorizacao por papel (ADMIN para a area de usuarios e para
 * o console do H2, quando ele e habilitado localmente).</p>
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * HTTPS so e exigido quando o SSL esta habilitado
     * (SSL_ENABLED=true). Assim o projeto roda localmente em
     * HTTP para estudo, sem redirecionar para uma porta segura
     * que nao esta configurada.
     */
    @Value("${server.ssl.enabled:false}")
    private boolean sslEnabled;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .authorizeHttpRequests(requests -> requests
                .requestMatchers("/usuarios/**").hasRole("ADMIN")
                // O console do H2 fica desligado por padrao
                // (H2_CONSOLE_ENABLED). Quando ligado localmente,
                // exige usuario ADMIN -- nunca acesso publico.
                .requestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")).hasRole("ADMIN")
                .anyRequest().authenticated()
                )
                .formLogin(form -> form
                .loginProcessingUrl("/efetuarLogin")
                .loginPage("/login").permitAll()
                .usernameParameter("login")
                .passwordParameter("senha")
                )
                .logout(logout -> logout
                .permitAll()
                .logoutUrl("/logout"))
                // O console do H2 usa frames da mesma origem.
                .headers(headers -> headers.frameOptions().sameOrigin())
                // O console do H2 nao envia token CSRF; a excecao
                // vale so para ele, que e ADMIN e vem desligado.
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(AntPathRequestMatcher.antMatcher("/h2-console/**")));

        if (sslEnabled) {
            httpSecurity
                    .requiresChannel()
                    .anyRequest()
                    .requiresSecure();
        }

        return httpSecurity.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring().requestMatchers("/images/**", "/js/**", "/webjars/**");
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

        authProvider.setUserDetailsService(userDetailsService());
        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new CustomUserDetailService();
    }
}
