package com.minimarket.security.config;

import org.springframework.context.annotation.Configuration;

/**
 * Configuración PREPARADA (no activa) para autenticación externa mediante
 * LDAPS o un proveedor IDaaS, documentando cómo se integrarían.
 *
 * Estrategia del proyecto:
 *   - JWT + Spring Security es la estrategia PRINCIPAL y la que está activa.
 *   - LDAPS / IDaaS se dejan documentados como integración EXTERNA futura para
 *     interoperabilidad, inicio de sesión único (SSO), MFA y gestión
 *     centralizada de identidades.
 *
 * No se activa porque no se dispone de un servidor LDAPS ni de credenciales de
 * un proveedor IDaaS reales. El código de ejemplo se deja COMENTADO para que el
 * proyecto compile y funcione con JWT sin depender de servicios externos.
 *
 * --------------------------------------------------------------------------
 * 1) LDAPS (LDAP sobre TLS)
 * --------------------------------------------------------------------------
 * Dependencias necesarias en pom.xml:
 *   spring-boot-starter-data-ldap
 *   spring-security-ldap
 *
 * Propiedades de ejemplo (application.properties):
 *   spring.ldap.urls=ldaps://servidor-ldap.minimarket.cl:636
 *   spring.ldap.base=dc=minimarket,dc=cl
 *   spring.ldap.username=${LDAP_USER}
 *   spring.ldap.password=${LDAP_PASSWORD}
 *
 * Ejemplo de configuración (se activaría en el AuthenticationManagerBuilder):
 *   // auth.ldapAuthentication()
 *   //     .userDnPatterns("uid={0},ou=usuarios")
 *   //     .groupSearchBase("ou=grupos")
 *   //     .contextSource().url("ldaps://servidor-ldap.minimarket.cl:636/dc=minimarket,dc=cl")
 *   //     .and()
 *   //     .passwordCompare().passwordEncoder(passwordEncoder()).passwordAttribute("userPassword");
 *
 * Con ldaps:// el tráfico viaja cifrado con TLS, evitando que las credenciales
 * circulen en texto plano por la red.
 *
 * --------------------------------------------------------------------------
 * 2) IDaaS (Identity as a Service: Auth0, Okta, Azure AD, Keycloak, etc.)
 * --------------------------------------------------------------------------
 * Se integraría como Resource Server validando tokens OAuth2/OIDC emitidos por
 * el proveedor, en lugar de (o además de) emitir nuestros propios JWT.
 *
 * Dependencia:
 *   spring-boot-starter-oauth2-resource-server
 *
 * Propiedades de ejemplo:
 *   spring.security.oauth2.resourceserver.jwt.issuer-uri=https://TU-DOMINIO.us.auth0.com/
 *
 * Y en el SecurityFilterChain:
 *   // http.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
 *
 * Beneficios de IDaaS: SSO entre aplicaciones, MFA gestionado por el proveedor,
 * políticas de seguridad centralizadas y menor responsabilidad de almacenar
 * contraseñas en la base de datos propia.
 */
@Configuration
public class LdapIdaasConfig {
    // Intencionalmente vacía: la configuración real está documentada arriba y
    // se activaría cuando exista un servidor LDAPS o un proveedor IDaaS.
}
