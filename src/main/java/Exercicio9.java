import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio9 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/9").toURL().openConnection();
        conexao.setRequestMethod("DELETE");

        System.out.println("DELETE");
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexao));
        conexao.disconnect();

        HttpURLConnection conexaoGet = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/9").toURL().openConnection();
        conexaoGet.setRequestMethod("GET");

        int status = conexaoGet.getResponseCode();
        System.out.println();
        System.out.println("GET");
        System.out.println("Status: " + status);
        System.out.println("Resposta: " + lerResposta(conexaoGet));

        if (status == 404) {
            System.out.println("Entidade 9 não existe mais.");
        }

        conexaoGet.disconnect();
    }

    private static String lerResposta(HttpURLConnection conexao) throws Exception {
        InputStream stream;
        if (conexao.getResponseCode() >= 400) {
            stream = conexao.getErrorStream();
        } else {
            stream = conexao.getInputStream();
        }
        if (stream == null) {
            return "";
        }
        BufferedReader leitor = new BufferedReader(new InputStreamReader(stream));
        StringBuilder resposta = new StringBuilder();
        String linha;
        while ((linha = leitor.readLine()) != null) {
            resposta.append(linha);
        }
        leitor.close();
        return resposta.toString();
    }
}
