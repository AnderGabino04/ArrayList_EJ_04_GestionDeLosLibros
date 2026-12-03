import java.util.ArrayList;
import java.util.Scanner;

public class GestionLibros {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String> libros = new ArrayList<String>();
		int opcion = -1;

		while (opcion != 0) {
			System.out.println("\n========= GESTIÓN DE LIBROS =========");
			System.out.println("1. Añadir título de libro");
			System.out.println("2. Mostrar todos los libros (sin ordenar)");
			System.out.println("3. Mostrar libros ordenados alfabéticamente");
			System.out.println("4. Contar libros que empiezan por una letra");
			System.out.println("5. Buscar un título de libro");
			System.out.println("6. Modificar un título existente");
			System.out.println("7. Eliminar un libro por su título");
			System.out.println("8. Vaciar catálogo");
			System.out.println("0. Salir");
			System.out.print("Elige una opción: ");

			opcion = Integer.parseInt(sc.nextLine());

			switch (opcion) {
			case 1:
				System.out.print("Introduce el título del libro: ");
				String titulo = sc.nextLine();
				anadirLibro(libros, titulo);
				break;

			case 2:
				mostrarLibros(libros);
				break;

			case 3:
				mostrarLibrosOrdenados(libros);
				break;

			case 4:
				System.out.print("Introduce la letra inicial: ");
				String entrada = sc.nextLine();
				if (entrada.length() > 0) {
					char letra = entrada.toLowerCase().charAt(0);
					contarPorLetra(libros, letra);
				} else {
					System.out.println("No has introducido ninguna letra.");
				}
				break;

			case 5:
				System.out.print("Introduce el título a buscar: ");
				String tituloBuscado = sc.nextLine();
				buscarLibro(libros, tituloBuscado);
				break;

			case 6:
				System.out.print("Introduce el título que quieres cambiar: ");
				String antiguo = sc.nextLine();
				System.out.print("Introduce el nuevo título: ");
				String nuevo = sc.nextLine();
				modificarLibro(libros, antiguo, nuevo);
				break;

			case 7:
				System.out.print("Introduce el título a eliminar: ");
				String tituloEliminar = sc.nextLine();
				eliminarLibro(libros, tituloEliminar);
				break;

			case 8:
				vaciarCatalogo(libros);
				break;

			case 0:
				System.out.println("Saliendo del gestor de libros...");
				break;

			default:
				System.out.println("Opción no válida. Inténtalo de nuevo.");
			}
		}

		sc.close();
	}

	public static void anadirLibro(ArrayList<String> lista, String titulo) {
		lista.add(titulo);
		System.out.println("Libro '" + titulo + "' añadido correctamente.");
	}

	public static void mostrarLibros(ArrayList<String> lista) {
		if (lista.isEmpty()) {
			System.out.println("El catálogo de libros está vacío.");
		} else {
			System.out.println("Tienes " + lista.size() + " libro(s) en el catálogo:");
			for (int i = 0; i < lista.size(); i++) {
				System.out.println("Índice [" + i + "] (Puesto " + (i + 1) + "): " + lista.get(i));
			}
		}
	}

	public static void mostrarLibrosOrdenados(ArrayList<String> lista) {
		if (lista.isEmpty()) {
			System.out.println("El catálogo de libros está vacío.");
		} else {
			ArrayList<String> ordenados = new ArrayList<String>();
			for (int i = 0; i < lista.size(); i++) {
				ordenados.add(lista.get(i));
			}

			for (int i = 0; i < ordenados.size() - 1; i++) {
				for (int j = 0; j < ordenados.size() - 1 - i; j++) {
					if (ordenados.get(j).compareToIgnoreCase(ordenados.get(j + 1)) > 0) {
						String aux = ordenados.get(j);
						ordenados.set(j, ordenados.get(j + 1));
						ordenados.set(j + 1, aux);
					}
				}
			}

			System.out.println("Libros ordenados alfabéticamente:");
			for (int i = 0; i < ordenados.size(); i++) {
				System.out.println((i + 1) + ". " + ordenados.get(i));
			}
		}
	}

	public static void contarPorLetra(ArrayList<String> lista, char letra) {
		int contador = 0;

		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).length() > 0) {
				char inicial = lista.get(i).toLowerCase().charAt(0);
				if (inicial == letra) {
					contador++;
				}
			}
		}

		System.out.println("Libros que empiezan por la letra '" + letra + "': " + contador);
	}

	public static void buscarLibro(ArrayList<String> lista, String tituloBuscado) {
		int posicion = -1;

		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).equalsIgnoreCase(tituloBuscado)) {
				posicion = i;
				break;
			}
		}

		if (posicion != -1) {
			System.out.println("El libro '" + lista.get(posicion) + "' SÍ está en el catálogo (índice " + posicion + ").");
		} else {
			System.out.println("El libro '" + tituloBuscado + "' NO está en el catálogo.");
		}
	}

	public static void modificarLibro(ArrayList<String> lista, String antiguo, String nuevo) {
		boolean modificado = false;

		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).equalsIgnoreCase(antiguo)) {
				lista.set(i, nuevo);
				modificado = true;
				break;
			}
		}

		if (modificado) {
			System.out.println("Título modificado por '" + nuevo + "'.");
		} else {
			System.out.println("No se ha encontrado '" + antiguo + "' para modificarlo.");
		}
	}

	public static void eliminarLibro(ArrayList<String> lista, String eliminar) {
		boolean eliminado = false;

		for (int i = 0; i < lista.size(); i++) {
			if (lista.get(i).equalsIgnoreCase(eliminar)) {
				lista.remove(i);
				eliminado = true;
				break;
			}
		}

		if (eliminado) {
			System.out.println("Libro '" + eliminar + "' eliminado del catálogo.");
		} else {
			System.out.println("No se encontró '" + eliminar + "' en el catálogo.");
		}
	}

	public static void vaciarCatalogo(ArrayList<String> lista) {
		lista.clear();
		System.out.println("Se han borrado todos los libros del catálogo.");
	}
}