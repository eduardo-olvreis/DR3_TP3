import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio12 {

    public static void main(String[] args) throws Exception {
        System.out.println("a) GET todos os itens");
        HttpURLConnection conexao = (HttpURLConnection) URI.create("https://apichallenges.com/simpleapi/items").toURL().openConnection();
        conexao.setRequestMethod("GET");
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexao));
        conexao.disconnect();

        System.out.println();
        System.out.println("b) Gerar ISBN aleatório");
        conexao = (HttpURLConnection) URI.create("https://apichallenges.com/simpleapi/randomisbn").toURL().openConnection();
        conexao.setRequestMethod("GET");
        String isbn = lerResposta(conexao);
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("ISBN: " + isbn);
        conexao.disconnect();

        System.out.println();
        System.out.println("c) Criar item com POST");
        conexao = (HttpURLConnection) URI.create("https://apichallenges.com/simpleapi/items").toURL().openConnection();
        conexao.setRequestMethod("POST");
        conexao.setRequestProperty("Content-Type", "application/json");
        conexao.setDoOutput(true);
        String json = "{\"type\": \"book\", \"isbn13\": \"" + isbn + "\", \"price\": 5.99, \"numberinstock\": 5}";
        DataOutputStream saida = new DataOutputStream(conexao.getOutputStream());
        saida.writeBytes(json);
        saida.flush();
        saida.close();
        String resposta = lerResposta(conexao);
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + resposta);
        conexao.disconnect();

        String id = resposta.substring(resposta.indexOf("\"id\":") + 5, resposta.indexOf(","));

        System.out.println();
        System.out.println("d) Atualizar item com PUT");
        conexao = (HttpURLConnection) URI.create("https://apichallenges.com/simpleapi/items/" + id).toURL().openConnection();
        conexao.setRequestMethod("PUT");
        conexao.setRequestProperty("Content-Type", "application/json");
        conexao.setDoOutput(true);
        json = "{\"type\": \"book\", \"isbn13\": \"" + isbn + "\", \"price\": 7.99, \"numberinstock\": 10}";
        saida = new DataOutputStream(conexao.getOutputStream());
        saida.writeBytes(json);
        saida.flush();
        saida.close();
        System.out.println("Status: " + conexao.getResponseCode());
        System.out.println("Resposta: " + lerResposta(conexao));
        conexao.disconnect();

        System.out.println();
        System.out.println("e) Remover item com DELETE");
        conexao = (HttpURLConnection) URI.create("https://apichallenges.com/simpleapi/items/" + id).toURL().openConnection();
        conexao.setRequestMethod("DELETE");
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
