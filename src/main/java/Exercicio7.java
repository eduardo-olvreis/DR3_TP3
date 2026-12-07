import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio7 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/10").toURL().openConnection();
        conexao.setRequestMethod("POST");
        conexao.setRequestProperty("Content-Type", "application/json");
        conexao.setDoOutput(true);

        String json = "{\"name\": \"atualizado\"}";
        DataOutputStream saida = new DataOutputStream(conexao.getOutputStream());
        saida.writeBytes(json);
        saida.flush();
        saida.close();

        System.out.println("POST");
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexao));
        conexao.disconnect();

        HttpURLConnection conexaoGet = (HttpURLConnection) URI.create("https://apichallenges.com/sim/entities/10").toURL().openConnection();
        conexaoGet.setRequestMethod("GET");

        System.out.println();
        System.out.println("GET");
        System.out.println("Status: " + conexaoGet.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexaoGet));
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
