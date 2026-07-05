package br.com.alura.fipe.fipeapi;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.alura.fipe.fipeapi.principal.Principal;

@SpringBootApplication
public class FipeApiApplication implements CommandLineRunner{
	
	public static void main(String[] args) {
		SpringApplication.run(FipeApiApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.consultarFipe();;
		
	}

}
