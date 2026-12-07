import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio11 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities").toURL().openConnection();
        conexao.setRequestMethod("OPTIONS");

        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Métodos permitidos: " + conexao.getHeaderField("Allow"));

        conexao.disconnect();
    }
}
