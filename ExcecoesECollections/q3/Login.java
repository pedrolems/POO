package q3;

import java.util.Objects;
import java.util.Scanner;

public class Login {
    private String usuario;
    private String senha;

    public Login(String _usuario, String _senha) {
        this.usuario = _usuario;
        this.senha = _senha;
    }

    public void setSenha(String _senha) {
        this.senha = _senha;
    }

    public boolean fazerLogin(String _usuario, String _senha) {
        Scanner s = new Scanner(System.in);
        boolean loginFeito = false;
        System.out.println("Informe seu login abaixo:");
            do {
                try{
                    System.out.println("Informe o seu usuário: ");
                    _usuario = s.nextLine();

                    System.out.println("Informe a sua senha: ");
                    _senha = s.nextLine();

                    if(!Objects.equals(_usuario, usuario)) {
                        throw new Exception("Usuário incorreto!");
                    } else if(!Objects.equals(_senha, senha)) {
                        throw new Exception("Senha incorreta!");
                    } else if(Objects.equals(_usuario, usuario) && Objects.equals(_senha, senha)) {
                        loginFeito = true;
                    }
                } catch(Exception e) {
                    System.out.println("Erro ao tentar fazer login! " + e.getMessage());
                }

        } while(!loginFeito);



        return loginFeito;
    }
}
