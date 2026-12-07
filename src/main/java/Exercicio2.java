import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio2 {

    public static void main(String[] args) throws Exception {
        for (int id = 1; id <= 8; id++) {
            HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/" + id).toURL().openConnection();
            conexao.setRequestMethod("GET");

            System.out.println("Entidade " + id);
            System.out.println("Status: " + conexao.getResponseCode());
            System.out.println("Resposta: " + lerResposta(conexao));
            System.out.println();

            conexao.disconnect();
        }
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
