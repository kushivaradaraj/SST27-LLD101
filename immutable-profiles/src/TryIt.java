import com.example.profiles.*;

public class TryIt {
    public static void main(String[] args) {
        ProfileService svc = new ProfileService();
        UserProfile p = svc.createMinimal("u1", "a@b.com");
        System.out.println("Immutable profile email = " + p.getEmail());
        UserProfile q = svc.createWithDisplayName("u2", "user@example.com", "Cool User");
        System.out.println("Profile q displayName = " + q.getDisplayName());
    }
}
