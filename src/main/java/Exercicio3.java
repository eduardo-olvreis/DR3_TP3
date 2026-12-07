import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio3 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/13").toURL().openConnection();
        conexao.setRequestMethod("GET");

        int status = conexao.getResponseCode();
        System.out.println("Status: " + status);
        System.out.println("Resposta: " + lerResposta(conexao));

        if (status == 404) {
            System.out.println("Entidade 13 não encontrada.");
        }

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
