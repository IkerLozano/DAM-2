package org.iesch.ad.__EV1_EJ3;


import org.iesch.ad.__EV1_EJ3.Modelo.Videojuego;
import org.iesch.ad.__EV1_EJ3.Repositorios.EstudioRepo;
import org.iesch.ad.__EV1_EJ3.Repositorios.VideojuegoRepo;
import org.iesch.ad.__EV1_EJ3.Servicio.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Application implements CommandLineRunner {


	@Autowired
	EstudioRepo estudioRepo;

	@Autowired
	VideojuegoRepo videojuegoRepo;

	@Autowired
	Servicio service;
	

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {


		Scanner sc = new Scanner(System.in);
		int opcion = -1;

		while (opcion != 0) {
			System.out.println("\n=== PLATAFORMA DE VIDEOJUEGOS (JPA) ===");
			System.out.println("1. Alta de videojuego");
			System.out.println("2. Cambiar videojuego de estudio");
			System.out.println("3. Borrar estudio (sin videojuegos)");
			System.out.println("4. Consulta 1: Videojuegos en rango cercano (+/- 10 EUR) a un precio");
			System.out.println("5. Consulta 2: Multiplataforma > 20 EUR de Japon/EE.UU. tras 11/01/2026");
			System.out.println("6. Consulta 3: Videojuegos multiplataforma que contengan texto en el titulo");
			System.out.println("0. Salir");
			System.out.print("Elige una opcion: ");

			try {
				opcion = Integer.parseInt(sc.nextLine().trim());
				switch (opcion) {
					case 1 -> {
						System.out.print("Titulo: ");
						String titulo = sc.nextLine();
						System.out.print("Genero: ");
						String genero = sc.nextLine();
						System.out.print("Precio: ");
						double precio = Double.parseDouble(sc.nextLine());
						System.out.print("Multiplataforma (true/false): ");
						boolean multi = Boolean.parseBoolean(sc.nextLine());
						System.out.print("ID del estudio: ");
						Long idEstudio = Long.parseLong(sc.nextLine());

						Videojuego creado = service.altaVideojuego(titulo, genero, precio, multi, idEstudio);
						System.out.println("Creado: " + creado);
					}
					case 2 -> {
						System.out.print("ID del videojuego: ");
						Long idJuego = Long.parseLong(sc.nextLine());
						System.out.print("ID del nuevo estudio: ");
						Long idNuevoEstudio = Long.parseLong(sc.nextLine());

						service.cambiarEstudio(idJuego, idNuevoEstudio);
						System.out.println("Estudio actualizado correctamente.");
					}
					case 3 -> {
						System.out.print("ID del estudio a borrar: ");
						Long idEstudio = Long.parseLong(sc.nextLine());

						service.borrarEstudio(idEstudio);
						System.out.println("Estudio eliminado correctamente.");
					}
					case 4 -> {
						System.out.print("Precio de referencia: ");
						double refPrecio = Double.parseDouble(sc.nextLine());
						List<Videojuego> lista = service.buscarEnRangoCercano(refPrecio);
						lista.forEach(System.out::println);
					}
					case 5 -> {
						List<Videojuego> lista = service.buscarDestacadosRecientes();
						lista.forEach(v -> System.out.printf("%s | %s | %.2f EUR%n",
								v.getTitulo(),
								v.getEstudio() != null ? v.getEstudio().getNombre() : "Sin estudio",
								v.getPrecio()));
					}
					case 6 -> {
						System.out.print("Texto a buscar en el titulo: ");
						String texto = sc.nextLine();
						List<Videojuego> lista = service.buscarMultiplataformaPorTitulo(texto);
						lista.forEach(System.out::println);
					}
					case 0 -> System.out.println("Saliendo...");
					default -> System.out.println("Opcion no valida.");
				}
			} catch (Exception e) {
				System.out.println("Error: " + e.getMessage());
			}
		}


	}
}
