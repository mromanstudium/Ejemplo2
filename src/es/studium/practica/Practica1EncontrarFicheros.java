package es.studium.practica;

import java.awt.Button;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Practica1EncontrarFicheros implements ActionListener, WindowListener, MouseListener {
	Frame ventana = new Frame("Mis ficheros");
	TextArea txaFicheros = new TextArea(8, 35);
	TextField txfIntroExtension = new TextField(30);
	Button btnBuscar = new Button("Buscar");
	Panel pnl1 = new Panel();
	Panel pnl2 = new Panel();
	Panel pnl3 = new Panel();
	Dialog dlgFeedback = new Dialog(ventana, "Error", true);
	Label lblMensaje = new Label("Error, introduzca una extensión de archivo.");
	ArrayList <String> rutas = new ArrayList<>();

	public Practica1EncontrarFicheros() {
		ventana.setLayout(new FlowLayout());
		ventana.setTitle("Mis Ficheros");
		ventana.setSize(300, 300);
		ventana.setResizable(false);
		ventana.setLocationRelativeTo(null);
		ventana.add(pnl1);
		pnl1.add(txaFicheros);
		txaFicheros.setEditable(false);
		ventana.add(pnl2);
		pnl2.add(txfIntroExtension);
		ventana.add(pnl3);
		pnl3.add(btnBuscar);
		
		txaFicheros.addMouseListener(this);

		dlgFeedback.setLayout(new FlowLayout());
		dlgFeedback.setTitle("Mensaje");
		dlgFeedback.setSize(300, 90);
		dlgFeedback.setResizable(false);
		dlgFeedback.setLocationRelativeTo(null);
		dlgFeedback.add(lblMensaje);

		ventana.addWindowListener(this);
		dlgFeedback.addWindowListener(this);
		btnBuscar.addActionListener(this);

		ventana.setVisible(true);
	}

	public static void main(String[] args) {
		new Practica1EncontrarFicheros();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		buscarObtenerArchivo();
	}

	@Override
	public void windowOpened(WindowEvent e) {
	}

	@Override
	public void windowClosing(WindowEvent windowEvent) {
		if (windowEvent.getSource().equals(ventana)) {
			System.exit(0);
		} else {
			dlgFeedback.dispose();
		}
	}

	@Override
	public void windowClosed(WindowEvent e) {
	}

	@Override
	public void windowIconified(WindowEvent e) {
	}

	@Override
	public void windowDeiconified(WindowEvent e) {
	}

	@Override
	public void windowActivated(WindowEvent e) {
	}

	@Override
	public void windowDeactivated(WindowEvent e) {
	}

	@Override
	public void mouseClicked(MouseEvent mouseEvent) {
		
		
	}

	@Override
	public void mousePressed(MouseEvent e) {}

	@Override
	public void mouseReleased(MouseEvent e) {
		String obtenerFichero = "";
		obtenerFichero = txaFicheros.getSelectedText();
		if(obtenerFichero != null && !obtenerFichero.isEmpty()) {
			abrirExe(obtenerFichero);
		}
	}

	@Override
	public void mouseEntered(MouseEvent e) {}

	@Override
	public void mouseExited(MouseEvent e) {}
	
	public void buscarObtenerArchivo() {
		String extension = txfIntroExtension.getText();
		String contenido;
		if (!extension.isBlank()) {
			try {
				txaFicheros.setText("");
				Process pb = new ProcessBuilder("cmd", "/c", "dir C:\\*." + extension + "/s /b").start();
				BufferedReader datos = new BufferedReader(new InputStreamReader(pb.getInputStream()));
				while ((contenido = datos.readLine()) != null) {
					txaFicheros.append(contenido + "\n");
					if(contenido.contains(".exe")) {
						rutas.add(contenido);
					}
				}
				if(!txaFicheros.getText().isBlank()) {
					lblMensaje.setText("Archivos extraídos con éxito.");
					dlgFeedback.setVisible(true);
				}else {
					lblMensaje.setText("Archivos no encontrados o extensión inexistente.");
					dlgFeedback.setVisible(true);
				}
				
			} catch (IOException e) {
				lblMensaje.setText("Error en la lectura");
				dlgFeedback.setVisible(true);
			}
		} else  {
			dlgFeedback.setVisible(true);
		}

	}
	public void abrirExe(String datos) {
		try {
			if(datos.contains(".exe")) {
				for(int i = 0; i < rutas.size(); i++) {
					if(rutas.get(i).contains(datos)) {
						datos = rutas.get(i);
					}
				}
				@SuppressWarnings("unused")
				Process abrirExcel = new ProcessBuilder(datos).start();
			}
		} catch (IOException e) {
			lblMensaje.setText("Archivo no encontrado seleccione de nuevo.");
			dlgFeedback.setVisible(true);
		}
	}
}
