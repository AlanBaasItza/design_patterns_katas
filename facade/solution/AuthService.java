public class AuthService {

    public boolean authenticate(String email, String password) {
        System.out.println("Autenticando usuario: " + email);
        // Simulación de autenticación
        return email != null && !email.isEmpty() && password != null && !password.isEmpty();
    }
}