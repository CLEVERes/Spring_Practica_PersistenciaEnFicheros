package es.studium;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Principal
{

	public static void main(String[] args)
	{
		ListaDeLaCompra claseLista = new ListaDeLaCompra();
		Scanner teclado = new Scanner(System.in);

		System.out.println(" Escrible el nombre de la lista de la compra: (Ejemplo: Mercadona, Carrefour, etc.)");
		String nombreLista = teclado.nextLine();
		
		File carpetaProyecto = new File(".");
		File[] archivos = carpetaProyecto.listFiles();
		
		boolean encontrado = false;
		for (File archivo : archivos)
		{

				if (archivo.getName().endsWith(".json") && !encontrado && archivo.isFile())
				{
					archivo.renameTo(new File(nombreLista + ".json"));
					encontrado = true;
				}
			
		}
		
		if (!encontrado)
		{
			try
			{
				OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(nombreLista + ".json"),
						StandardCharsets.UTF_8);

				// Escribimos el JSON
				writer.write("[]");

				writer.close();
			}

			catch (IOException ioe)
			{
				ioe.printStackTrace();
				System.out.println("Error al crear La lista de la compra");
			}
		}
		
		claseLista.setNombreLista(nombreLista);
		

		
		List<ArticuloAComprar> arrayArticulos = new ArrayList<>();
		boolean salida = false; 
		
		do //MENU PRINCIPAL
		{
			// 1 agregar articulo
			// 2 eliminar articulo
			// 3 mostrar articulos
			// 4 renombrar lista

			System.out.println("Bienvenido al menu Principal: " + claseLista.getNombreLista());
			System.out.println("Pulse 1 para agregar un articulo a la lista de la compra");
			System.out.println("Pulse 2 para eliminar un articulo de la lista de la compra");
			System.out.println("Pulse 3 para mostrar los articulos de la lista de la compra");
			System.out.println("Pulse 4 para renombrar la lista de la compra");
			System.out.println("Pulse 0 para salir del programa");
			
			int opcionMenu = -1;
			boolean opcionValida = false;

			while (!opcionValida) {
			    try {
			        System.out.println("Introduce una opción:");
			        opcionMenu = Integer.parseInt(teclado.nextLine());

			        opcionValida = true;

			    } catch (NumberFormatException e) {
			        System.out.println("Error: debes introducir un número.\n");
			        System.out.println("Pulse 1 para agregar un articulo a la lista de la compra");
					System.out.println("Pulse 2 para eliminar un articulo de la lista de la compra");
					System.out.println("Pulse 3 para mostrar los articulos de la lista de la compra");
					System.out.println("Pulse 4 para renombrar la lista de la compra");
					System.out.println("Pulse 0 para salir del programa");
			    }
			}

			switch (opcionMenu)
			{

			case 1:
				System.out.println("\nEscriba el nombre o la descripcion del articulo a agregar a la lista de la compra");
				String descripcion = teclado.nextLine();
				System.out.println("Escriba la cantidad de articulos a comprar");
				int cantidad = Integer.parseInt(teclado.nextLine());
				System.out.println(
						"Escriba la unidad de medida del articulo (Si es kg escriba 1, si es litro escriba 2, si es unidad escriba 3)");
				int opcionUnidad = Integer.parseInt(teclado.nextLine());
				while (opcionUnidad < 1 || opcionUnidad > 3)
				{
					System.out.println("Unidad de medida no valida, vuelva a intentarlo");
					opcionUnidad = Integer.parseInt(teclado.nextLine());
				}

				String unidad = "";
				switch (opcionUnidad)
				{
				case 1:
					unidad = "kg";
					break;
				case 2:
					unidad = "litro";
					break;
				case 3:
					unidad = "unidad";
					break;
				}
				claseLista.agregarProductoAComprar(new ArticuloAComprar(descripcion, cantidad, unidad));
				break;

			case 2:
				arrayArticulos = claseLista.getArticulos();
				claseLista.mostrarArticulos(arrayArticulos);
				
				System.out
						.println("Escriba el nombre o la descripcion del articulo a eliminar de la lista de la compra");
				String descripcionArticulo = teclado.nextLine();
				claseLista.eliminarArticulo(descripcionArticulo);
				break;
			case 3:
				arrayArticulos = claseLista.getArticulos();
				claseLista.mostrarArticulos(arrayArticulos);
				break;
			case 4:
				System.out.println("Escriba el nuevo nombre de la lista de la compra");
				String nuevoNombre = teclado.nextLine();
				File rutaActual = new File(claseLista.getNombreLista() + ".json");
				File rutaNueva = new File(nuevoNombre + ".json");
				rutaActual.renameTo(rutaNueva);
				claseLista.setNombreLista(nuevoNombre);

				break;
			case 0:
				salida = true;
				break;
			default:
				System.out.println("Opcion no valida, vuelva a intentarlo\n");
			}

		} while (!salida);

		teclado.close();
	}
}