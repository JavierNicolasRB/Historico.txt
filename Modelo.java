package es.studium.Historico;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Modelo
{
	public String formatear(String texto)
	{
		LocalDateTime ahora = LocalDateTime.now();
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		String cadenaFormateada = "[" + ahora.format(formato) + "] " + texto;
		return  cadenaFormateada;
	}

	public void guardar(String textoFormateado) 
	{
		try {
			
		
		//Destino de los datos
		FileWriter fw = new FileWriter("historico.txt" , true);
		// Buffer de escritura
		BufferedWriter bw = new BufferedWriter(fw);
		//Objeto para la escritura
		PrintWriter salida = new PrintWriter(bw);	
		salida.println(textoFormateado);
		//Cerrar en orden inverso
		salida.close();
		bw.close();
		fw.close();
		}
		catch (IOException e) {
			System.err.println("Error al escribir en el fichero");
		}
		
	}
}