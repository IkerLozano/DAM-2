package org.iesch.ad.Repaso_Ej5;

import org.iesch.ad.Repaso_Ej5.Repositorios.CategoriaRepo;
import org.iesch.ad.Repaso_Ej5.Repositorios.LibroRepo;
import org.iesch.ad.Repaso_Ej5.Servicio.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class RepasoEj5Application implements CommandLineRunner {


	@Autowired
	LibroRepo libroRepo;

	@Autowired
	CategoriaRepo categoriaRepo;

	@Autowired
	Servicio service;


	public static void main(String[] args) {
		SpringApplication.run(RepasoEj5Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("yudbfsb");

		Scanner in = new Scanner(System.in);
		while (true) {
			System.out.println("\nBIBLIOTECA: 1 Crear categoría | 2 Crear libro | 3 Listar | 4 Cambiar categoría | 5 Borrar libro | 6 Borrar categoría | 0 Salir");
			String opcion = in.nextLine().trim();
			if (opcion.equals("0")) return;
			try {
				switch (opcion) {
					case "1" -> { System.out.print("Nombre: "); service.crearCategoria(in.nextLine()); }
					case "2" -> {
						System.out.print("Título: "); String titulo = in.nextLine();
						System.out.print("Autor: "); String autor = in.nextLine();
						System.out.print("Id de categoría: "); service.crearLibro(titulo, autor, Long.parseLong(in.nextLine()));
					}
					case "3" -> {
						System.out.print("Id de categoría (vacío = todos): "); String id = in.nextLine().trim();
						if (id.isEmpty()) service.listarCategorias().forEach(c -> System.out.printf("Categoría %d: %s%n", c.getId(), c.getNombre()));
						service.listarLibros(id.isEmpty() ? null : Long.parseLong(id)).forEach(l -> System.out.printf(
								"Libro %d: %s — %s [categoría %d: %s]%n", l.getId(), l.getTitulo(), l.getAutor(),
								l.getCategoria().getId(), l.getCategoria().getNombre()));
					}
					case "4" -> { System.out.print("Id libro: "); Long libro = Long.parseLong(in.nextLine()); System.out.print("Id nueva categoría: "); service.cambiarCategoria(libro, Long.parseLong(in.nextLine())); }
					case "5" -> { System.out.print("Id libro: "); service.borrarLibro(Long.parseLong(in.nextLine())); }
					case "6" -> { System.out.print("Id categoría: "); service.borrarCategoria(Long.parseLong(in.nextLine())); }
					default -> System.out.println("Opción no válida.");
				}
			} catch (IllegalArgumentException | IllegalStateException e) {
				System.out.println("No se pudo completar la operación: " + e.getMessage());
			}
		}

	}
}
