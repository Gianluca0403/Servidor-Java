import java.io.*;
import java.net.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Crio um servidor na porta 8080
        ServerSocket servidor = new ServerSocket(8080);
        System.out.println("Iniciando servidor na porta 8080");

        while (true) {
            // esperando alguém conectar
            Socket socket = servidor.accept();
            System.out.println("Cliente conectado: " + socket.getInetAddress());

            // lê a requisição
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // escreve a resposta
            PrintWriter saida = new PrintWriter(socket.getOutputStream(), true);

            // lê a primeira linha da requisição HTTP
            String linha = entrada.readLine();
            System.out.println("requisição: " + linha);

            // envia resposta HTTP simples
            saida.println("HTTP/1.1 200 OK");
            saida.println("Content-Type: text/html");
            saida.println();
            saida.println("<h1>Meu servidor esta funcionando (: </h1>");

            socket.close();
        }
    }
}
