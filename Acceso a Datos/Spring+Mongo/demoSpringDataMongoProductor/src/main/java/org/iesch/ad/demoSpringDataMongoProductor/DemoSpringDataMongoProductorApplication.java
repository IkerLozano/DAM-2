package org.iesch.ad.demoSpringDataMongoProductor;

import org.iesch.ad.demoSpringDataMongoProductor.Repositorio.ProductoRepository;
import org.iesch.ad.demoSpringDataMongoProductor.modelos.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoSpringDataMongoProductorApplication implements CommandLineRunner {


	@Autowired
	ProductoRepository productoRepository;


	public static void main(String[] args) {
		SpringApplication.run(DemoSpringDataMongoProductorApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {


		System.out.println("--- Limpeza ----");

		productoRepository.deleteAll();
		System.out.println("---- CRUD BASICO ----");

		Producto p1 = Producto.builder().sku("TEC-001").nombre("Teclado mecanico").categoria("Perifericos").precio(89.99).stock(15).etiquetas(List.of("gaming")).build();
		Producto p2 = Producto.builder().sku("MON-001").nombre("Monitor 27 4K").categoria("Monitores").precio(450.0).stock(8).etiquetas(List.of("4k", "ips")).build();
		Producto p3 = Producto.builder().sku("RACK-001").nombre("Raton ergonico").categoria("Perifericos").precio(45.99).stock(67).etiquetas(List.of("ergonomico")).build();

		productoRepository.saveAll(List.of(p1, p2, p3));

		//mostrar los prodcutos
		System.out.println("----Sacamos los productos de la bbdd---");
		System.out.println("Nº de prodcutos guardados: " + productoRepository.count());
		productoRepository.findAll().forEach(System.out::println);

		//Demodtracion de la ausencia del Dirty Cheking
		//nos obliga a guardar

		p1.setPrecio(79.99);
		//me lo traigo de bbdd

		Optional<Producto> producto = productoRepository.findById(p1.getId());
		if (producto.isPresent()){
			Producto productoModificar = producto.get();
			System.out.println("No se guarda el cambio"+productoModificar);
			System.out.println("Lo guardo para que se actualizen los cambios");
			productoRepository.save(p1);
			System.out.println("Confirmo el cambio");
			Producto productoTrasUpdate = productoRepository.findById("6b1999bfe2467466cfade979").orElseThrow(() -> new IllegalArgumentException("GITANO!"));
			System.out.println(productoTrasUpdate);
		}



		/*
		INSERT
		Producto producto = Producto.builder().sku("BY1258XC").nombre("Coche").categoria("Juguetes").precio(15.59).stock(12).build();
		productoRepository.save(producto);

		 */


		/*
		SELECT
		List<Producto> productoList = productoRepository.findAll();

		System.out.println(productoList);

		 */


		/*
		ELIMINAR
		Optional<Producto> producto = productoRepository.findById("6b07272b2a6c06c00295ff4a");
		System.out.println(producto);

		productoRepository.deleteById("6b07272b2a6c06c00295ff4a");

		 */

	}
}
