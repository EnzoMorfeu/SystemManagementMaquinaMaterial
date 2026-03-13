package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    private JTextField campoID;
    private JPasswordField campoSenha;

    public TelaLogin(){

        setTitle("Login do Sistema");
        setSize(400,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(3,2));

        JLabel idLabel = new JLabel("ID:");
        JLabel senhaLabel = new JLabel("Senha:");

        campoID = new JTextField();
        campoSenha = new JPasswordField();

        JButton botao = new JButton("Confirmar");

        painel.add(idLabel);
        painel.add(campoID);
        painel.add(senhaLabel);
        painel.add(campoSenha);
        painel.add(new JLabel());
        painel.add(botao);

        add(painel);

        botao.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                verificarLogin();

            }
        });

        setVisible(true);
    }

    private void verificarLogin(){

        String id = campoID.getText();
        String senha = new String(campoSenha.getPassword());

        if(id.equals("1234") && senha.equals("1234")){

            new ViewControllADM(); // abre tela principal
            dispose();             // fecha tela de login

        }else{

            JOptionPane.showMessageDialog(this,"ID ou senha incorretos");

        }
    }

    public static void main(String[] args) {

        new TelaLogin();

    }
}