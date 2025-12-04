package ma.formations.msa.resttemplateback;

import ma.formations.msa.resttemplateback.domaine.EmpVo;
import ma.formations.msa.resttemplateback.service.modele.IService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ResttemplateBackApplication {

    public static void main(String[] args) {
        SpringApplication.run(ResttemplateBackApplication.class, args);
        System.out.println("✅ Application démarrée avec succès !");
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public CommandLineRunner initDatabase(IService service) {
        return args -> {
            service.deleteAll();

            service.save(EmpVo.builder().firstName("ALAMI").salaire(10000D).fonction("INGENIEUR").build());
            service.save(EmpVo.builder().firstName("AMRANI").salaire(200000D).fonction("DIRECTEUR").build());
            service.save(EmpVo.builder().firstName("JAMALI").salaire(3000D).fonction("TECHNICIEN").build());
            service.save(EmpVo.builder().firstName("KAOUTAR").salaire(20000D).fonction("INGENIEUR").build());
        };
    }
}
