package calculadoraswing;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraController {
	
	 private JTextField txtNum1;
	 private JTextField txtNum2;
	 private JTextField txtResultado;
	 private JLabel lblErro;
	 private Float num1;
	 private Float num2;
	 
	 
	 public CalculadoraController(JTextField txtNum1, JTextField txtNum2, JTextField txtResultado, JLabel lblErro) {
		this.txtNum1 = txtNum1;
		this.txtNum2 = txtNum2;
		this.txtResultado = txtResultado;
		this.lblErro = lblErro;
	}	 
	 
	 public String[] getValores() {
		 String valor1 = txtNum1.getText();
		 String valor2 = txtNum2.getText();
		 String[] valores = {valor1, valor2};
		 return valores;
	 }
	 
	 public void validarValores(String valor1, String valor2) throws Exception {
		 if(valor1.isEmpty() || valor2.isEmpty()) {
			 throw new Exception("Você não deve deixar os campos de input vazios.");
		 }
	 }

	 public void armazenarValores(String valor1, String valor2) {
		 num1 = Float.parseFloat(valor1);
		 num2 = Float.parseFloat(valor2);
	 }
	 
	 public ActionListener acaoSomar() {
	     return new ActionListener() {
		 public void actionPerformed(ActionEvent e) {
			 	String[] valores = getValores();
			 	
			 	try {
					validarValores(valores[0], valores[1]);
				} catch (Exception error) {
				  lblErro.setText(error.getLocalizedMessage());
				  txtResultado.setText("");
				  return;
				}
			 	
			 	try {
			 		armazenarValores(valores[0], valores[1]);	
			 	} catch(Exception error) {
			 		lblErro.setText("Você deve digitar apenas valores numéricos.");
			 		txtResultado.setText("");
			 		return;
			 	}
			 	
			 	lblErro.setText("");
			 	
				float soma = num1 + num2;
				txtResultado.setText(Float.toString(soma));
		  }
		 
	     };
	 }
	 
	 public ActionListener acaoSubtrair() {
		 return new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
				 String[] valores = getValores();
				 	
				 	try {
						validarValores(valores[0], valores[1]);
					} catch (Exception error) {
					  lblErro.setText(error.getLocalizedMessage());
					  txtResultado.setText("");
					  return;
					}
				 	
				 	try {
				 		armazenarValores(valores[0], valores[1]);	
				 	} catch(Exception error) {
				 		lblErro.setText("Você deve digitar apenas valores numéricos.");
				 		txtResultado.setText("");
				 		return;
				 	}
				 	
				 	lblErro.setText("");
				 
				float subtracao = num1 - num2;
				
				txtResultado.setText(Float.toString(subtracao));
			 }
		 };
	 }
	 
	 public ActionListener acaoMultiplicar() {
		 return new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
				 String[] valores = getValores();
				 	
				 	try {
						validarValores(valores[0], valores[1]);
					} catch (Exception error) {
					  lblErro.setText(error.getLocalizedMessage());
					  txtResultado.setText("");
					  return;
					}
				 	
				 	try {
				 		armazenarValores(valores[0], valores[1]);	
				 	} catch(Exception error) {
				 		lblErro.setText("Você deve digitar apenas valores numéricos.");
				 		txtResultado.setText("");
				 		return;
				 	}
				 	
				 	lblErro.setText("");
				 
				 float multiplicacao = num1 * num2;
				 
				 txtResultado.setText(Float.toString(multiplicacao));
			 }
		 };
	 }
	 
	 public ActionListener acaoDividir() {
		 return new ActionListener() {
			 public void actionPerformed(ActionEvent e) {
				 String[] valores = getValores();
				 	
				 	try {
						validarValores(valores[0], valores[1]);
					} catch (Exception error) {
					  lblErro.setText(error.getLocalizedMessage());
					  return;
					}
				 	
				 	try {
				 		armazenarValores(valores[0], valores[1]);	
				 	} catch(Exception error) {
				 		lblErro.setText("Você deve digitar apenas valores numéricos.");
				 		return;
				 	}
				 	
				 	if(num2 == 0) {
				 		lblErro.setText("Você não pode realizar divisão por zero.");
				 		txtResultado.setText("");
				 		return;
				 	}
				 	
				lblErro.setText("");
				float divisao = num1 / num2;
				
				txtResultado.setText(Float.toString(divisao));
			 }
		 };
	 }
	 

	 
}