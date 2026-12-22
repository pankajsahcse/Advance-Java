Spring Boot JWT Authentication -- Notes
A beginner-friendly guide to the JWT authentication project built with
Spring Boot, Spring Security, JPA, and MySQL.
1. What is JWT authentication?
JWT (JSON Web Token) is a token-based authentication approach.
1. A user registers with a username and password.
2. The application hashes the password using BCrypt and saves the hash
   in the database.
3. The user logs in with their username and plain password.
4. Spring Security checks the entered password against the stored
   BCrypt hash.
5. If authentication succeeds, the application generates a JWT.
6. The client sends that token in the Authorization header for
   protected APIs.
7. A JWT filter validates the token and sets the authenticated user in
   Spring Security's SecurityContextHolder.
JWT is signed, not encrypted. Do not put passwords or other secrets
inside the token payload.
2. Project structure
com.jwt
├── JwtAuthenticationApplication.java
├── config
│   └── SecurityConfig.java
├── controller
│   ├── AuthController.java
│   └── TestController.java
├── filter
│   └── JwtAuthenticationFilter.java
├── model
│   └── User.java
├── repository
│   └── UserRepository.java
└── service
    ├── CustomUserDetailsService.java
    └── JwtService.java
3. Implementation steps
Step 1 -- Create the Spring Boot project
Add the required dependencies:
- Spring Web
- Spring Security
- Spring Data JPA
- MySQL Driver
- Validation (if validating request fields)
Add JJWT dependencies (jjwt-api, jjwt-impl, and jjwt-jackson)
using a compatible version, such as the project's 0.13.0.

Configure the database in application.properties. Keep the JWT signing
secret outside source control, preferably in an environment variable.
Use a sufficiently long, valid key for the selected signing algorithm.
Step 2 -- Create the User entity
File: model/User.java

Purpose: represents the user table in the database.

Typical fields:
- id
- username
- password (stores the BCrypt hash, not the original password)
- role (for example, USER or ADMIN)
Important annotations:
- @Entity
- @Table
- @Id
- @GeneratedValue
Step 3 -- Create the UserRepository
File: repository/UserRepository.java
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
    boolean existsByUsername(String username);
}
What to extend? JpaRepository<User, Long>

Why? It provides common database operations such as save(),
findById(), findAll() and deleteById().
Step 4 -- Configure PasswordEncoder
File: config/SecurityConfig.java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
During registration:
user.setPassword(passwordEncoder.encode(user.getPassword()));
During login, Spring Security uses
PasswordEncoder.matches(rawPassword, storedHash) internally through
the authentication provider. BCrypt is one-way hashing; the stored
password is not decoded.
Step 5 -- Create CustomUserDetailsService
File: service/CustomUserDetailsService.java
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
What to implement? UserDetailsService

Important method to override: loadUserByUsername(String username)

Purpose: fetch the user from the database and return Spring Security's
UserDetails.

Note: when using .roles(user.getRole()), store role as USER or
ADMIN; Spring Security adds the ROLE_ prefix.
Step 6 -- Create JwtService
File: service/JwtService.java

Purpose: create and validate JWT tokens.

Main methods:
- generateToken(username) -- creates a signed token.
- extractUsername(token) -- reads the subject/username after token
  parsing and signature verification.
- extractAllClaims(token) -- parses the signed token and returns
  claims.
- isTokenValid(token, username) -- checks the username and
  expiration.
The signing key must be the same key used to sign and verify tokens.
Never expose it in GitHub or public code.
Step 7 -- Create AuthController
File: controller/AuthController.java

Use @RestController and @RequestMapping("/auth").

Main endpoints:

Register -- POST /auth/register
1. Check whether the username already exists.
2. Hash the password using passwordEncoder.encode().
3. Assign a default role such as USER.
4. Save the user using userRepository.save().
Login -- POST /auth/login
1. Receive username and plain password.
2. Call authenticationManager.authenticate(...).
3. If authentication succeeds, generate a JWT using
   jwtService.generateToken(username).
4. Return the token in the response.
Step 8 -- Create JwtAuthenticationFilter
File: filter/JwtAuthenticationFilter.java

What to extend? OncePerRequestFilter

Important method to override:
@Override
protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
) throws ServletException, IOException
Main work:
1. Read the Authorization header.
2. Check that it starts with Bearer.
3. Extract the token after Bearer.
4. Extract the username using JwtService.
5. Load user details using CustomUserDetailsService.
6. Validate the token.
7. If valid, create UsernamePasswordAuthenticationToken.
8. Put the authentication object into SecurityContextHolder.
9. Continue the filter chain.
If there is no Bearer token, continue the filter chain and return. The
security rules later reject access to protected endpoints.
Step 9 -- Configure SecurityConfig
File: config/SecurityConfig.java

This class uses @Configuration and defines beans. It does not need to
extend a class or implement an interface.

Important beans:
- PasswordEncoder
- AuthenticationManager
- SecurityFilterChain
Example security rules:
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http.csrf(csrf -> csrf.disable())
        .formLogin(form -> form.disable())
        .httpBasic(basic -> basic.disable())
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/auth/**").permitAll()
            .anyRequest().authenticated()
        )
        .sessionManagement(session ->
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
        );

    http.addFilterBefore(
        jwtAuthenticationFilter,
        UsernamePasswordAuthenticationFilter.class
    );

    return http.build();
}
Important: @Bean must be present on the securityFilterChain()
method so Spring uses this configuration.

Meaning:
- /auth/** -- public endpoints; no JWT required.
- .anyRequest().authenticated() -- every other endpoint requires
  authentication.
- STATELESS -- the server does not use an HTTP session to remember
  login state.
- addFilterBefore() -- places the JWT filter before
  UsernamePasswordAuthenticationFilter in the Spring Security filter
  chain.
Step 10 -- Create a protected test API
File: controller/TestController.java
@RestController
public class TestController {

    @GetMapping("/test")
    public String test() {
        return "JWT Authentication Successful";
    }
}
Because /test is not included in the public /auth/** path, it
requires a valid JWT.
4. extends vs implements -- quick revision
  Class / Interface            Relationship                          Why?
  JwtAuthenticationFilter    extends OncePerRequestFilter        Reuse filter base class
and override
doFilterInternal()

  CustomUserDetailsService   implements UserDetailsService       Provide
loadUserByUsername()
implementation

  UserRepository             extends JpaRepository<User, Long>   Get built-in database
methods

  SecurityConfig             Neither                               Uses @Configuration
and @Bean methods

  AuthController             Neither                               Uses controller
annotations and
dependency injection

  JwtService                 Neither                               Normal service class
containing JWT methods
User                       Neither                               JPA entity class
5. Important methods to remember
  Method                                                        Purpose
  passwordEncoder.encode(password)                            Hash password during registration

  passwordEncoder.matches(raw, hash)                          Compare entered password with
stored hash

  authenticationManager.authenticate(...)                     Ask Spring Security to authenticate
login credentials

  loadUserByUsername(username)                                Load user details from the database

  generateToken(username)                                     Generate JWT

  extractUsername(token)                                      Extract username from a verified
token

  isTokenValid(token, username)                               Validate token and expiration

  doFilterInternal(...)                                       Run JWT filter logic

  SecurityContextHolder.getContext().setAuthentication(...)   Mark request as authenticated
addFilterBefore(...)                                        Add JWT filter at the required
position
6. How does API protection work?
Postman / Client
      |
      | Authorization: Bearer <token>
      v
JwtAuthenticationFilter
      |
      | Extract and validate token
      v
SecurityContextHolder
      |
      | Authenticated user is set
      v
Spring Security authorization rules
      |
      +---- Public /auth/** ------> allowed without login
      |
      +---- Protected API --------> requires authentication
                                      |
                                      v
                                  Controller
The filter authenticates the request when the token is valid.
SecurityConfig applies the authorization rule. A missing or invalid
token cannot access a protected endpoint and normally results in
401 Unauthorized.
7. Test using Postman
A. Register
- Method: POST
- URL: http://localhost:8080/auth/register
- Body → raw → JSON:
{
  "username": "rahul",
  "password": "123456"
}
Expected: successful registration message. The database should contain a
BCrypt hash, not 123456.
B. Login
- Method: POST
- URL: http://localhost:8080/auth/login
- Body → raw → JSON:
{
  "username": "rahul",
  "password": "123456"
}
Expected: login success and a JWT token in the response.
C. Call protected API
- Method: GET
- URL: http://localhost:8080/test
- Authorization tab → Bearer Token → paste the token returned by
  login.
Expected results:

  Request                   Expected result
  No token                  401 Unauthorized
Invalid / expired token   401 Unauthorized
Valid token               200 OK
8. Final revision
- Registration hashes the password with BCrypt.
- Login authenticates the entered password against the stored hash.
- JWT is generated only after successful login.
- The client sends the JWT with protected API requests.
- JwtAuthenticationFilter checks the token.
- SecurityConfig decides which APIs require authentication.
- SecurityContextHolder stores authentication for the current
  request.
- JWT authentication is stateless; the client must send the token with
  each protected request.
Development note: validate request fields, enforce unique usernames at
the database level, use HTTPS, keep signing keys private, and avoid
logging passwords or tokens. Add role-based authorization separately
if some APIs should be ADMIN-only.