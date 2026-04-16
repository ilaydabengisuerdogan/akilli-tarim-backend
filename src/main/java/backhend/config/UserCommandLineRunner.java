package backhend.config;

import backhend.entity.User;
import backhend.enums.Role;
import backhend.service.AuthService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UserCommandLineRunner implements CommandLineRunner {

    private final AuthService authService;

    public UserCommandLineRunner(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (args.length > 0) {
            for (String arg : args) {
                if (arg.startsWith("--create-user=")) {
                    // Format: --create-user=fullName,email,password,role
                    String data = arg.substring("--create-user=".length());
                    String[] parts = data.split(",");
                    if (parts.length == 4) {
                        try {
                            User user = new User();
                            user.setFullName(parts[0]);
                            user.setEmail(parts[1]);
                            user.setPassword(parts[2]);
                            user.setRole(Role.valueOf(parts[3].toUpperCase()));
                            
                            authService.register(user);
                            System.out.println(">>> Kullanıcı başarıyla oluşturuldu: " + parts[1]);
                        } catch (Exception e) {
                            System.err.println(">>> Kullanıcı oluşturma hatası: " + e.getMessage());
                        }
                    } else {
                        System.err.println(">>> Hatalı format! Kullanım: --create-user=Ad,Email,Sifre,ROLE");
                    }
                }
            }
        }
    }
}
