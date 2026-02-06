package controladores;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Inicio {

    public static void main(String[] args) {
    	try (BufferedReader br = new BufferedReader(new FileReader("src/controladores/nombres.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                // Separar los datos por comas
                String[] partes = linea.split(",");
                // Validar que la línea tenga todos los campos
                if (partes.length != 4) {
                    System.out.println("Línea incorrecta: " + linea);
                    continue;
                }
                String nombreApellidos = partes[0].trim();
                String titulacion = partes[1].trim();
                String nivel = partes[2].trim(); // Superior / Medio
                String anioCursado = partes[3].trim();

                // Ejemplo de uso (por ahora solo mostramos)
                System.out.println("Nombre: " + nombreApellidos);
                System.out.println("Titulación: " + titulacion);
                System.out.println("Nivel: " + nivel);
                System.out.println("Año cursado: " + anioCursado);
                System.out.println("--------------------------");

                // Calcular iniciales para el nombre del archivo (ej: primera letra del primer nombre y apellido)
                String[] nombres = nombreApellidos.split(" ");
                String iniciales = "";

                for (String parte : nombres) {
                    if (!parte.isEmpty()) {
                        iniciales += parte.charAt(0);
                    }
                }

                try {
                    // 1. Cargar imagen base
                	BufferedImage imagen = ImageIO.read(new File("src/controladores/CertificadoV1.jpg"));
                    Graphics2D g2d = imagen.createGraphics();
                    Graphics2D g3d = imagen.createGraphics();
                    Graphics2D g4d = imagen.createGraphics();

                    // 2. Activar antialiasing para calidad de texto
                    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g3d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g4d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);


                    // ========== TEXTO CENTRAL (BLANCO, CENTRADO, TNR 40) ==========
                    Font fuente1 = new Font("Times New Roman", Font.PLAIN, 40);
                    g2d.setFont(fuente1);
                    g2d.setColor(Color.WHITE);
                    
                    Font fuente2 = new Font("Times New Roman", Font.BOLD, 27);
                    g3d.setFont(fuente2);
                    Color colorLetraChica = new Color(44, 44, 66);
                    g3d.setColor(colorLetraChica);
                    
                    Font fuente3 = new Font("Times New Roman", Font.PLAIN, 20);
                    g4d.setFont(fuente3);
                    g4d.setColor(colorLetraChica);

                    // Medir ancho del texto para centrarlo
                    FontMetrics fm = g2d.getFontMetrics();
                    int textoWidth = fm.stringWidth(nombreApellidos);
                    int centroX = (imagen.getWidth() - textoWidth) / 2;
                    int centroY = imagen.getHeight() / 3 + 55;

                    g2d.drawString(nombreApellidos, centroX, centroY);  // Corregido: usar nombreApellidos en lugar de texto1
                    g3d.drawString(nivel, 402, 443);
                    g3d.drawString(titulacion, 560, 443);
                    g4d.drawString(anioCursado,660, 489);
                    
                    // Finalizar
                    g2d.dispose();
                    g3d.dispose();
                    g4d.dispose();

                    // Guardar resultado
                    String escritorio = System.getProperty("user.home") + File.separator + "Desktop" + File.separator + "CertificadoCompleto";
                    File archivoSalida = new File(escritorio + File.separator + iniciales + ".jpg");
                    ImageIO.write(imagen, "jpg", archivoSalida);

                    System.out.println("Imagen generada correctamente: CertificadoCompleto" + iniciales + ".jpg");
                } catch (IOException e) {
                    System.err.println("Error al procesar la imagen para " + nombreApellidos + ": " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}