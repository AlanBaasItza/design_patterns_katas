public class SubscriptionService {

    public boolean hasActiveSubscription(String email) {
        System.out.println("Verificando suscripción para: " + email);
        // Simulación de validación de suscripción
        return email.endsWith("@premium.com");
    }
}