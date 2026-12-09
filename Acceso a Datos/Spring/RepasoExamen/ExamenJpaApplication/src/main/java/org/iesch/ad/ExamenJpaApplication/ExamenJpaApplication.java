package org.iesch.ad.ExamenJpaApplication;

import org.iesch.ad.ExamenJpaApplication.Modelo.Departamento;
import org.iesch.ad.ExamenJpaApplication.Repositorios.DepartamentoRepo;
import org.iesch.ad.ExamenJpaApplication.Repositorios.EmpleadoRepo;
import org.iesch.ad.ExamenJpaApplication.Servicio.Servicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ExamenJpaApplication implements CommandLineRunner {


	@Autowired
	EmpleadoRepo empleadoRepo;

	@Autowired
	DepartamentoRepo departamentoRepo;

	@Autowired
	Servicio service;


	public static void main(String[] args) {
		SpringApplication.run(ExamenJpaApplication.class, args);
	}
	
	@Override
    public void run(String... args) {



        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("""
                    
                    --- GESTIÓN DE EMPRESA ---
                    1. Alta de empleado en departamento
                    2. Cambiar empleado de departamento
                    3. Borrar departamento
                    4. Listar empleados con salario superior a X
                    5. Listar empleados por nombre de departamento
                    6. Listar todos los empleados con su departamento 
                    0. Salir
                    """);
            System.out.print("Opción: ");
            String op = in.nextLine().trim();
            if (op.equals("0")) return;

            try {
                switch (op) {
                    case "1" -> {
                        System.out.print("Nombre empleado: "); String nombre = in.nextLine();
                        System.out.print("Puesto: "); String puesto = in.nextLine();
                        System.out.print("Salario: "); Double salario = Double.parseDouble(in.nextLine());
                        System.out.print("ID Departamento: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.altaEmpleado(nombre, puesto, salario, idDepto);
                        System.out.println("Empleado registrado.");
                    }
                    case "2" -> {
                        System.out.print("ID Empleado: "); Long idEmp = Long.parseLong(in.nextLine());
                        System.out.print("Nuevo ID Departamento: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.cambiarDepartamento(idEmp, idDepto);
                        System.out.println("Departamento actualizado.");
                    }
                    case "3" -> {
                        System.out.print("ID Departamento a borrar: "); Long idDepto = Long.parseLong(in.nextLine());
                        service.borrarDepartamento(idDepto);
                        System.out.println("Departamento eliminado.");
                    }
                    case "4" -> {
                        System.out.print("Salario mínimo: "); Double sal = Double.parseDouble(in.nextLine());
                        service.empleadosSalarioMayor(sal).forEach(e ->
                                System.out.printf("%s (%s) - %.2f€%n", e.getNombre(), e.getPuesto(), e.getSalario()));
                    }
                    case "5" -> {
                        System.out.print("Nombre departamento: "); String depto = in.nextLine();
                        service.empleadosPorDepartamento(depto).forEach(e ->
                                System.out.printf("%s - %s%n", e.getNombre(), e.getPuesto()));
                    }
                    case "6" -> service.listarEmpleadosConDepartamento().forEach(e ->
                            System.out.printf("%s -> Depto: %s (%s)%n",
                                    e.getNombre(), e.getDepartamento().getNombre(), e.getDepartamento().getUbicacion()));
                        /*
                                if (e.getDepartamento() != null) {
                                    System.out.println(e.getNombre() + " - " + e.getDepartamento().getNombre());
                                } else {
                                    System.out.println(e.getNombre() + " - Sin departamento");
                                }});

                         */
                    default -> System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Aviso: " + e.getMessage());
            }


        }


    }

}
