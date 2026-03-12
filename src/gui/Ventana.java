package gui;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import data.ModeloDatos;
import model.Operario;
import procesos.Procesos;

public class Ventana extends JFrame implements ActionListener {
	
	private JTextField txtNombre;
	private JTextField txtDocumento;
	private JTextField txtSueldo;
	private JTextField txtAntiguedad;
	private JLabel lblResSueldoN;
	private JLabel lblAumentoFin;
	private JButton btnRegistrar;
	private JButton btnCancelar;
	private JButton btnConsultar;
	private JButton btnLista;
	private JButton btnActualizar;
	private JButton btnEliminar;
	private JTextArea txtListaOperarios;
	private JScrollPane scrollPane;
	private JTextArea textArea;
	

	Operario o;
	Procesos procesos;
	ModeloDatos modeloDatos;

	
	public Ventana() {
		procesos = new Procesos ();
		modeloDatos = new ModeloDatos();
		setTitle("Salario Operario");
		setSize(659, 572);
		setLayout(null);
		setLocationRelativeTo(null);
		iniciarComponentes();
		procesos = new Procesos();
	}
	
	private void iniciarComponentes() {
		JLabel lblTitulo = new JLabel("REGISTRO DE OPERADORES");
		lblTitulo.setFont(new Font("Verdana", Font.BOLD, 20));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 20, 600, 40);
		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(50, 100, 60, 20);
		txtNombre = new JTextField();
		txtNombre.setBounds(110, 100, 220, 22);
		JLabel lblDocumento = new JLabel("Documento:");
		lblDocumento.setBounds(350, 100, 80, 20);
		txtDocumento = new JTextField();
		txtDocumento.setBounds(430, 100, 130, 22);
		JLabel lblSueldo = new JLabel("Sueldo:");
		lblSueldo.setBounds(50, 140, 60, 20);
		txtSueldo = new JTextField();
		txtSueldo.setBounds(110, 140, 100, 22);
		JLabel lblAntiguedad = new JLabel("Antiguedad:");
		lblAntiguedad.setBounds(250, 140, 80, 20);
		txtAntiguedad = new JTextField();
		txtAntiguedad.setBounds(330, 140, 100, 22);
		JLabel lblSueldoNuevo = new JLabel("Sueldo Nuevo:");
		lblSueldoNuevo.setBounds(50, 180, 100, 20);
		lblResSueldoN = new JLabel("100000");
		lblResSueldoN.setForeground(Color.BLUE);
		lblResSueldoN.setBounds(150, 180, 80, 20);
		JLabel lblAumentoFinal = new JLabel("% Aumento:");
		lblAumentoFinal.setBounds(250, 180, 100, 20);
		lblAumentoFin = new JLabel("10%");
		lblAumentoFin.setForeground(Color.BLUE);
		lblAumentoFin.setBounds(350, 180, 60, 20);
		btnRegistrar = new JButton("Registrar");
		btnRegistrar.setBounds(230, 250, 110, 25);
		btnRegistrar.addActionListener(this);
		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(360, 250, 110, 25);
		btnCancelar.addActionListener(this);
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(100, 250, 110, 25);
		btnConsultar.addActionListener(this);
		btnLista = new JButton("Lista");
		btnLista.addActionListener(this);
		btnLista.setBounds(480, 250, 110, 25);
		btnActualizar = new JButton("Actualizar");
		btnActualizar.setBounds(100, 290, 110, 25);
		btnActualizar.addActionListener(this);
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setBounds(230, 290, 110, 25);
		btnEliminar.addActionListener(this);
		txtListaOperarios = new JTextArea();
		txtListaOperarios.setEditable(false);
		JScrollPane scroll = new JScrollPane(txtListaOperarios);
		scroll.setBounds(50, 320, 520, 150);
		
		add(lblTitulo);
		add(lblNombre);
		add(txtNombre);
		add(lblDocumento);
		add(txtDocumento);
		add(lblSueldo);
		add(txtSueldo);
		add(lblAntiguedad);
		add(txtAntiguedad);
		add(btnRegistrar);
		add(btnCancelar);
		add(lblSueldoNuevo);
		add(lblResSueldoN);
		add(lblAumentoFinal);
		add(lblAumentoFin);
		add(btnConsultar);
		add(btnLista);
		add(btnActualizar);
		add(btnEliminar);
		add(scroll);
	}
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent o) {
		if (o.getSource()==btnRegistrar) {
			System.out.println("Registrar Operario");
			registrarOperario();
		}else if(o.getSource()== btnCancelar){
			limpiar();	
	  }else if (o.getSource()==btnConsultar){
		  	consultar();
	  }else if(o.getSource()==btnLista){
		  consultarLista();
		  
	  }else if(o.getSource()==btnActualizar){
		  actualizar();
		  
	  }else if(o.getSource()==btnEliminar){
		  eliminar();
	  }
	}



	public void registrarOperario() {
	 Operario miOperario = new Operario ();
	 miOperario.setNombre(txtNombre.getText());
	 miOperario.setIdentificacion(txtDocumento.getText());
	 miOperario.setAniosAntiguedad(Integer.parseInt(txtAntiguedad.getText()));
	 miOperario.setSueldoActual(Double.parseDouble(txtSueldo.getText()));
	
	 procesos.calcularSueldoNuevo(miOperario);
	 
	 if(modeloDatos.registrarOperario(miOperario)!="ok") {
		 JOptionPane.showMessageDialog(null, "Ya existe ese usuario", "ERROR", JOptionPane.INFORMATION_MESSAGE);
		
	 }else {
		 JOptionPane.showMessageDialog(null, "Usuario creado con exito", "EXITO", JOptionPane.INFORMATION_MESSAGE);
		 lblAumentoFin.setText(String.valueOf(miOperario.getAumento()));
		 lblResSueldoN.setText(String.valueOf(miOperario.getSueldoNuevo()));
	 }
	}
	
	private void consultar() {
	 String id = txtDocumento.getText();
	 if( modeloDatos.consultarOperario(id) == null) {
		 JOptionPane.showMessageDialog(null, "No existe un operario con ese id", "ERROR", JOptionPane.INFORMATION_MESSAGE);
	 }else {
		 txtNombre.setText(modeloDatos.consultarOperario(id).getNombre());
		 txtDocumento.setText(modeloDatos.consultarOperario(id).getIdentificacion());
		 txtSueldo.setText(String.valueOf(modeloDatos.consultarOperario(id).getSueldoActual()));
		 txtAntiguedad.setText(String.valueOf(modeloDatos.consultarOperario(id).getAniosAntiguedad()));
		 lblResSueldoN.setText(String.valueOf(modeloDatos.consultarOperario(id).getSueldoNuevo()));
		 lblAumentoFin.setText(String.valueOf(modeloDatos.consultarOperario(id).getAumento()));
	 }
	
		
	}
	

	
	private void consultarLista() {
		txtListaOperarios.setText(modeloDatos.imprimirListaOperario());
	}
		

	private void actualizar() {
		Operario miOperario = new Operario();
		 miOperario.setNombre(txtNombre.getText());
		 miOperario.setIdentificacion(txtDocumento.getText());
		 miOperario.setAniosAntiguedad(Integer.parseInt(txtAntiguedad.getText()));
		 miOperario.setSueldoActual(Double.parseDouble(txtSueldo.getText()));
		 procesos.calcularSueldoNuevo(miOperario);
		 lblResSueldoN.setText( "" + miOperario.getSueldoNuevo());
		 modeloDatos.actualizarOperario(txtDocumento.getText(), miOperario);
		 lblAumentoFin.setText(String.valueOf(miOperario.getAumento()));
		 
		 
	}
	

	private void eliminar() {
		if(modeloDatos.eliminarOperario(txtDocumento.getText())) {
			JOptionPane.showMessageDialog(null, "Operario eliminado con exito", "EXITO", JOptionPane.INFORMATION_MESSAGE);
		}else {
			JOptionPane.showMessageDialog(null, "Operario no encontrado a eliminar", "ERROR", JOptionPane.INFORMATION_MESSAGE);
		}
	
	}



	private void limpiar() {
		txtNombre.setText("");
		txtDocumento.setText("");
		txtSueldo.setText("");
		txtAntiguedad.setText("");
		lblResSueldoN.setText("");
		lblAumentoFin.setText("");
	}

	
	
	

}
