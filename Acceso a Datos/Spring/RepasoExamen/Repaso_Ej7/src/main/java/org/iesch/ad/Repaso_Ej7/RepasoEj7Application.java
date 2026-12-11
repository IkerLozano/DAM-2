package org.iesch.ad.Repaso_Ej7;

import org.iesch.ad.Repaso_Ej7.Repositorios.DepartamentoRepo;
import org.iesch.ad.Repaso_Ej7.Repositorios.EmpleadosRepo;
import org.iesch.ad.Repaso_Ej7.Servicio.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Scanner;

@SpringBootApplication
public class RepasoEj7Application implements CommandLineRunner {

	@Autowired
	EmpleadosRepo empleadosRepo;

	@Autowired
	DepartamentoRepo departamentoRepo;

	@Autowired
	Servicio service;


	public static void main(String[] args) {
		SpringApplication.run(RepasoEj7Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Scanner in = new Scanner(System.in);

		while (true) {
			System.out.println("\nGESTIÓN DE EMPRESA");
			System.out.println("1 Crear departamento");
			System.out.println("2 Crear empleado");
			System.out.println("3 Listar departamentos y empleados");
			System.out.println("4 Consultar empleados de un departamento");
			System.out.println("5 Consultar departamento de un empleado");
			System.out.println("6 Cambiar empleado de departamento");
			System.out.println("7 Borrar empleado");
			System.out.println("8 Borrar departamento");
			System.out.println("9 Trasladar empleados de departamento");
			System.out.println("0 Salir");

			String opcion = in.nextLine().trim();

			if (opcion.equals("0")) return;

			try {
				switch (opcion) {

					case "1" -> {
						System.out.print("Nombre del departamento: ");
						String nombre = in.nextLine();

						System.out.print("Ubicación: ");
						String ubicacion = in.nextLine();

						System.out.print("Fecha de creación (AAAA-MM-DD): ");
						LocalDate fecha = LocalDate.parse(in.nextLine());

						service.crearDepartamento(nombre, ubicacion, fecha);
					}

					case "2" -> {
						System.out.print("Nombre: ");
						String nombre = in.nextLine();

						System.out.print("Apellidos: ");
						String apellidos = in.nextLine();

						System.out.print("Email: ");
						String email = in.nextLine();

						System.out.print("Salario: ");
						Double salario = Double.parseDouble(in.nextLine());

						System.out.print("Id de departamento: ");
						Long idDepartamento = Long.parseLong(in.nextLine());

						service.crearEmpleado(
								nombre, apellidos, email, salario, idDepartamento
						);
					}

					case "3" -> service.listarDepartamentos().forEach(d -> {
						System.out.printf(
								"\nDepartamento %d: %s (%s)%n",
								d.getId(), d.getNombre(), d.getUbicacion()
						);

						d.getEmpleados().forEach(e ->
								System.out.printf(
										"  Empleado %d: %s %s%n",
										e.getId(), e.getNombre(), e.getApellidos()
								)
						);
					});

					case "4" -> {
						System.out.print("Id de departamento: ");
						Long id = Long.parseLong(in.nextLine());

						service.listarEmpleadosDepartamento(id).forEach(e ->
								System.out.printf(
										"Empleado %d: %s %s - %s%n",
										e.getId(),
										e.getNombre(),
										e.getApellidos(),
										e.getEmail()
								)
						);
					}

					case "5" -> {
						System.out.print("Id de empleado: ");
						service.buscarDepartamentoEmpleado(
								Long.parseLong(in.nextLine())
						);
					}

					case "6" -> {
						System.out.print("Id de empleado: ");
						Long idEmpleado = Long.parseLong(in.nextLine());

						System.out.print("Id del nuevo departamento: ");
						Long idDepartamento = Long.parseLong(in.nextLine());

						service.cambiarDepartamento(idEmpleado, idDepartamento);
					}

					case "7" -> {
						System.out.print("Id de empleado: ");
						service.borrarEmpleado(Long.parseLong(in.nextLine()));
					}

					case "8" -> {
						System.out.print("Id de departamento: ");
						service.borrarDepartamento(Long.parseLong(in.nextLine()));
					}

					case "9" -> {
						System.out.print("Id del departamento de origen: ");
						Long origen = Long.parseLong(in.nextLine());

						System.out.print("Id del departamento de destino: ");
						Long destino = Long.parseLong(in.nextLine());

						service.trasladarEmpleados(origen, destino);
					}

					default -> System.out.println("Opción no válida.");
				}

			} catch (IllegalArgumentException | IllegalStateException e) {
				System.out.println("No se pudo completar la operación: "
						+ e.getMessage());
			}
		}
	}
}
