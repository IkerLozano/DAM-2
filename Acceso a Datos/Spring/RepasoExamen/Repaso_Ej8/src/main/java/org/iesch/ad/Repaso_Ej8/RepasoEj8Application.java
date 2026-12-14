package org.iesch.ad.Repaso_Ej8;

import org.iesch.ad.Repaso_Ej8.Repositorios.DesarolladorRepo;
import org.iesch.ad.Repaso_Ej8.Repositorios.ProyectoRepo;
import org.iesch.ad.Repaso_Ej8.Servicio.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

import java.util.Scanner;

@SpringBootApplication
@PropertySource(value = "classpath:mi.properties", encoding = "UTF-8")
public class RepasoEj8Application implements CommandLineRunner {

	@Value("${nombre}")
	String nombre;

	@Value("${fecha}")
	String fecha;



	@Autowired
	DesarolladorRepo desarolladorRepo;

	@Autowired
	ProyectoRepo proyectoRepo;

	@Autowired
	Servicio service;


	public static void main(String[] args) {
		SpringApplication.run(RepasoEj8Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Scanner in = new Scanner(System.in);

		System.out.println(nombre);
		System.out.println(fecha);

		while (true) {

			System.out.println("\nEMPRESA:");
			System.out.println("1 Crear proyecto");
			System.out.println("2 Crear desarrollador");
			System.out.println("3 Asignar desarrollador a proyecto");
			System.out.println("4 Quitar desarrollador de proyecto");
			System.out.println("5 Listar proyectos y desarrolladores");
			System.out.println("6 Listar desarrolladores y proyectos");
			System.out.println("7 Buscar desarrolladores de un proyecto");
			System.out.println("8 Buscar proyectos de un desarrollador");
			System.out.println("9 Borrar proyecto");
			System.out.println("10 Borrar desarrollador");
			System.out.println("0 Salir");

			String opcion = in.nextLine().trim();

			if (opcion.equals("0")) return;

			try {

				switch (opcion) {

					case "1" -> {
						System.out.print("Nombre: ");
						String nombre = in.nextLine();

						System.out.print("Presupuesto: ");
						Double presupuesto = Double.parseDouble(in.nextLine());

						System.out.print("Estado: ");
						String estado = in.nextLine();

						service.crearProyecto(nombre, presupuesto, estado);
					}

					case "2" -> {
						System.out.print("Nombre: ");
						String nombre = in.nextLine();

						System.out.print("Especialidad: ");
						String especialidad = in.nextLine();

						System.out.print("Salario: ");
						Double salario = Double.parseDouble(in.nextLine());

						service.crearDesarrollador(nombre, especialidad, salario);
					}

					case "3", "4" -> {
						System.out.print("Id proyecto: ");
						Long idProyecto = Long.parseLong(in.nextLine());

						System.out.print("Id desarrollador: ");
						Long idDesarrollador = Long.parseLong(in.nextLine());

						if (opcion.equals("3")) {
							service.asignarDesarrollador(idProyecto, idDesarrollador);
						} else {
							service.quitarDesarrollador(idProyecto, idDesarrollador);
						}
					}

					case "5" -> service.listarProyectos();

					case "6" -> service.listarDesarrolladores();

					case "7" -> {
						System.out.print("Id proyecto: ");
						service.buscarDesarrolladores(Long.parseLong(in.nextLine()));
					}

					case "8" -> {
						System.out.print("Id desarrollador: ");
						service.buscarProyectos(Long.parseLong(in.nextLine()));
					}

					case "9" -> {
						System.out.print("Id proyecto: ");
						service.borrarProyecto(Long.parseLong(in.nextLine()));
					}

					case "10" -> {
						System.out.print("Id desarrollador: ");
						service.borrarDesarrollador(Long.parseLong(in.nextLine()));
					}

					default -> System.out.println("Opción no válida.");
				}

			} catch (IllegalArgumentException | IllegalStateException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}

	}
}
