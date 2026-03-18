package calculadoraswing;

import javax.swing.*;


public class CalculadoraSwing extends JFrame {

	private static final long serialVersionUID = 3380577686218387252L;
	JLabel lblValor1, lblValor2, lblResultado, lblErro;
	JTextField txtNum1, txtNum2, txtResultado;
	
	JButton btnSomar, btnSubtrair, btnMultiplicar, btnDividir;
	
	public CalculadoraSwing() {
		setTitle("Calculadora");
		
	    setSize(500, 400);
	    setLocationRelativeTo(null);
	    
	    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    setLayout(null);
	    
	    int txtLargura = 80;
	    
	    lblValor1 = new JLabel("Número 1");
	    lblValor1.setBounds(40, 55, 100, 25);
	    add(lblValor1);
	     
	    lblValor2 = new JLabel("Número 2");
	    lblValor2.setBounds(txtLargura + 50, 55, 100, 25);
	    add(lblValor2);
	    
	    lblResultado = new JLabel("Resultado: ");
	    lblResultado.setBounds(txtLargura * 2 + 60, 55, 100, 25);
	    add(lblResultado);
	    
	    lblErro = new JLabel("");
	    lblErro.setBounds(40, 170, 300, 25);
	    add(lblErro);
	    
	    txtNum1 = new JTextField();
	    txtNum1.setBounds(40, 80, txtLargura, 20);
	    add(txtNum1);
	    
	    txtNum2 = new JTextField();
	    txtNum2.setBounds(txtLargura + 50, 80, txtLargura, 20);
	    add(txtNum2);
	    
	    txtResultado = new JTextField("");
	    txtResultado.setBounds(txtLargura * 2 + 60, 80, txtLargura, 18);
	    add(txtResultado);
	    txtResultado.setEditable(false);
	    
	    btnSomar = new JButton("+");
	    btnSomar.setBounds(40, 120, 80, 20);
	    add(btnSomar);
	    
	    btnSubtrair = new JButton("-");
	    btnSubtrair.setBounds(130, 120, 80, 20);
	    add(btnSubtrair);
	    
	    btnMultiplicar = new JButton("x");
	    btnMultiplicar.setBounds(220, 120, 80, 20);
	    add(btnMultiplicar);
	    
	    btnDividir = new JButton("÷");
	    btnDividir.setBounds(310, 120, 80, 20);
	    add(btnDividir);
	    
	    CalculadoraController controller = new CalculadoraController(
	           txtNum1,
	           txtNum2,
	           txtResultado,
	           lblErro);

	    btnSomar.addActionListener(controller.acaoSomar());
	    btnMultiplicar.addActionListener(controller.acaoMultiplicar());
	    btnDividir.addActionListener(controller.acaoDividir());
	    btnSubtrair.addActionListener(controller.acaoSubtrair());
	}
	
	
	public static void main(String[] args) {
		CalculadoraSwing tela = new CalculadoraSwing();
		tela.setVisible(true);
	}

}
