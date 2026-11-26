package es.studium;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

public class ListaDeLaCompra
{
	String nombreLista;

	public ListaDeLaCompra()
	{
	}

	public ListaDeLaCompra(String nombreLista)
	{
		this.nombreLista = nombreLista;
	}

	public String getNombreLista()
	{
		return nombreLista;
	}

	public void setNombreLista(String nombreLista)
	{
		this.nombreLista = nombreLista;
	}

	public void agregarProductoAComprar(ArticuloAComprar articulo)
	{

		List<ArticuloAComprar> arrayArticulos = getArticulos();
		// Creamos los objetos de los artículos

		JSONArray carritoDeLaCompra = new JSONArray();
		for (int i = 0; i < arrayArticulos.size(); i++)
		{
			JSONObject articuloJson = new JSONObject();
			articuloJson.put("Descripcion", arrayArticulos.get(i).getDescripcion());
			articuloJson.put("Cantidad", arrayArticulos.get(i).getCantidad());
			articuloJson.put("Unidad", arrayArticulos.get(i).getUnidad());
			carritoDeLaCompra.put(articuloJson);
		}

		JSONObject articuloUsuario = new JSONObject();
		articuloUsuario.put("Descripcion", articulo.getDescripcion());
		articuloUsuario.put("Cantidad", articulo.getCantidad());
		articuloUsuario.put("Unidad", articulo.getUnidad());
		carritoDeLaCompra.put(articuloUsuario);

		try
		{

			OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(nombreLista + ".json"),
					StandardCharsets.UTF_8);

			// Escribimos el JSON
			writer.write(carritoDeLaCompra.toString());

			writer.close();
			carritoDeLaCompra.clear();

			System.out.println("Tu producto ha sido guardado correctamente\n");

		} catch (IOException ioe)
		{
			ioe.printStackTrace();
			System.out.println("Error al guardar JSON");
		}
	}

	public void eliminarArticulo(String descripcionArticulo)
	{
		List<ArticuloAComprar> arrayArticulos = getArticulos();

		for (ArticuloAComprar articulo : arrayArticulos)
		{
			if (articulo.getDescripcion().toLowerCase().equals(descripcionArticulo.toLowerCase()))
			{
				arrayArticulos.remove(articulo);
			}
		}
		
		JSONArray carritoDeLaCompra = new JSONArray();
		for (int i = 0; i < arrayArticulos.size(); i++)
		{
			JSONObject articuloJson = new JSONObject();
			articuloJson.put("Descripcion", arrayArticulos.get(i).getDescripcion());
			articuloJson.put("Cantidad", arrayArticulos.get(i).getCantidad());
			articuloJson.put("Unidad", arrayArticulos.get(i).getUnidad());
			carritoDeLaCompra.put(articuloJson);
		}
		
		try
		{
			OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream(nombreLista + ".json"),
					StandardCharsets.UTF_8);

			// Escribimos el JSON
			writer.write(carritoDeLaCompra.toString());

			writer.close();
			carritoDeLaCompra.clear();

			System.out.println("Tu producto ha sido Eliminado correctamente\n");

		} catch (IOException ioe)
		{
			ioe.printStackTrace();
			System.out.println("Error al guardar JSON");
		}

	}

	public List<ArticuloAComprar> getArticulos()
	{

		List<ArticuloAComprar> arrayArticulos = new ArrayList<>();

		try
		{

			InputStreamReader reader = new InputStreamReader(new FileInputStream(nombreLista + ".json"),
					StandardCharsets.UTF_8);

			// Interpretamos el JSON
			JSONArray articulos = new JSONArray(new JSONTokener(reader));

			// Recorremos el array
			for (int i = 0; i < articulos.length(); i++)
			{

				JSONObject articulo = articulos.getJSONObject(i);

				String descripcion = articulo.getString("Descripcion");

				int cantidad = articulo.getInt("Cantidad");

				String unidad = articulo.getString("Unidad");

				ArticuloAComprar articuloAComprar = new ArticuloAComprar(descripcion, cantidad, unidad);
				arrayArticulos.add(articuloAComprar);

			}

			reader.close();

		} catch (IOException ioe)
		{

			ioe.printStackTrace();
			System.out.println("Error al leer JSON");
		}

		return arrayArticulos;
	}

	public void mostrarArticulos(List<ArticuloAComprar> arrayArticulos)
	{
		System.out.println("\nArticulos de la lista de la compra: " + nombreLista);
		for (int i = 0; i < arrayArticulos.size(); i++)
		{
			System.out.println(i + 1 + ". Descripcion: " + arrayArticulos.get(i).getDescripcion() + " - Cantidad: "
					+ arrayArticulos.get(i).getCantidad() + " - Medida: " + arrayArticulos.get(i).getUnidad());
		}
		System.out.println("\n");
	}

}
