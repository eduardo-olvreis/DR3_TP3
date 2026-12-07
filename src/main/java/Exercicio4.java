import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio4 {

    public static void main(String[] args) throws Exception {
        String categoria = "teste";
        int limite = 5;
        String url = "https://apichallenges.com/sim/entities?categoria=" + categoria + "&limite=" + limite;

        HttpURLConnection conexao = (HttpURLConnection) URI.create(url).toURL().openConnection();
        conexao.setRequestMethod("GET");

        System.out.println("URL: " + url);
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexao));

        conexao.disconnect();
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
