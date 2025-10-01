import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.nio.charset.*;
import java.net.InetSocketAddress;


public class Servidor {

    public static void main(String[] args) throws Exception{
        // Escuta em todas as interfaces de rede
        HttpServer servidor = HttpServer.create(new InetSocketAddress("0.0.0.0",8080),0);

        // rotas fixas
        servidor.createContext("/", troca -> enviarResposta(troca,"Olá mundo"));
        servidor.createContext("/sobre", troca -> enviarResposta(troca,"<h1> Esta é a pagina sobre o meu site. </h1>"));
        servidor.createContext("/contato", troca -> enviarResposta(troca,"<h2> Contatos </h2>"));
        servidor.createContext("/ajuda", troca -> enviarResposta(troca,"<h2> Caso precise de ajuda para alguma informação sobre o site.</h2>"));
        servidor.createContext("/servicos", troca -> enviarResposta(troca,"<h2> Informaçoes a respeito dos nossos serviços </h2>"));
        servidor.createContext("/agradecimentos", troca -> enviarResposta(troca,"<h2> Nossos agradecimentos </h2>"));
        servidor.createContext("/index", troca -> {
            String html = """
                    <!DOCTYPE html>
                    <html lang="pt-br">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                    
                    
                        <style>
                    
                            h1{
                                color:black;
                                background-color: orange;
                            }
                    
                            body{
                                background: linear-gradient(135deg, black, rgb(15, 15, 15));
                                text-align: center;
                            }
                    
                            .botao{
                                display: inline-block;
                                margin: 15px;
                                padding: 20px;
                                background-color: orange;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px black;
                            }
                    
                            .botao:hover{
                                background-color: rgb(236, 130, 0);
                            }
                        </style>
                    
                        </head>
                        <body>
                    
                            <h1> Bem-vindo ao portal do Arthur </h1>
                    
                            <a href="/jogos" class="botao"> Jogos </a>
                            <a href="/musicas" class="botao"> Músicas </a>
                            <a href="/series" class="botao"> Séries </a>
                        </body>
                    </html>
                    """;
                   enviarResposta(troca, html);
                });
        servidor.createContext("/jogos", troca -> {
            String html = """
                    <!DOCTYPE html>
                    <html lang="pt-br">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                    
                    
                        <style>
                    
                            h1{
                                color:black;
                                background-color: orange;
                            }
                            
                            .Jo{
                                color: white;
                                margin: 15px;
                                padding: 20px;
                            }
                    
                    
                            body{
                                background: linear-gradient(135deg, black, rgb(15, 15, 15));
                                text-align: center;
                            }
                    
                            .botao{
                                display: inline-block;
                                margin: 15px;
                                padding: 20px;
                                background-color: orange;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px black;
                            }
                    
                            .botao:hover{
                                background-color: rgb(236, 130, 0);
                            }
                        </style>
                    
                        </head>
                        <body>
                    
                            <h1> JOGOS </h1>
                            <ul>
                               <li class="Jo">Fortnite</li>
                               <li class="Jo">Roblox</li>
                               <li class="Jo">Valorant</li>
                               <li class="Jo">Hades</li>
                               <li class="Jo">PUBG: Battlegrounds</li>
                               <li class="Jo">Little Nightmares 3</li>
                               <li class="Jo">Counter-Strike 2</li>
                               <li class="Jo">Rocket League</li>
                            </ul>
                    
                            <a href="/index" class="botao"> Inicio </a>
                            <a href="/musicas" class="botao"> Músicas </a>
                            <a href="/series" class="botao"> Séries </a>
                        </body>
                    </html>
                    """;
            enviarResposta(troca, html);
        });
        servidor.createContext("/musicas", troca -> {
            String html = """
                    <!DOCTYPE html>
                    <html lang="pt-br">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                    
                    
                        <style>
                    
                            h1{
                                color:black;
                                background-color: orange;
                            }
                            
                            .Le{
                                color:white;
                                margin: 15px;
                                padding: 20px;
                            }
                            
                    
                            body{
                                background: linear-gradient(135deg, black, rgb(15, 15, 15));
                                text-align: center;
                            }
                    
                            .botao{
                                display: inline-block;
                                margin: 15px;
                                padding: 20px;
                                background-color: orange;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px black;
                            }
                    
                            .botao:hover{
                                background-color: rgb(236, 130, 0);
                            }
                        </style>
                    
                        </head>
                        <body>
                    
                            <h1> MÚSICAS </h1>
                            <ul>
                               <li class="Le">P Do Pecado (Ao Vivo)</li>
                               <li class="Le">Tubarões (Ao Vivo)</li>
                               <li class="Le">Eu Vou Na Sua Casa</li>
                               <li class="Le">Famosinha</li>
                               <li class="Le">Coração Partido (Ao Vivo)</li>
                               <li class="Le">Oh Garota Eu Quero Você Só Pra Mim</li>
                               <li class="Le">Pela Última Vez</li>
                               <li class="Le">Retrovisor</li>
                            </ul>
                    
                            <a href="/index" class="botao"> Inicio </a>
                            <a href="/jogos" class="botao"> jogos </a>
                            <a href="/series" class="botao"> Séries </a>
                        </body>
                    </html>
                    """;
            enviarResposta(troca, html);
        });
        servidor.createContext("/series", troca -> {
            String html = """
                    <!DOCTYPE html>
                    <html lang="pt-br">
                    <head>
                        <meta charset="UTF-8">
                        <meta name="viewport" content="width=device-width, initial-scale=1.0">
                        <title>Document</title>
                    
                    
                    
                        <style>
                    
                            h1{
                                color:black;
                                background-color: orange;
                            }
                            
                            .Se{
                                color:white;
                                margin: 15px;
                                padding: 20px;
                            }
                    
                            body{
                                background: linear-gradient(135deg, black, rgb(15, 15, 15));
                                text-align: center;
                            }
                    
                            .botao{
                                display: inline-block;
                                margin: 15px;
                                padding: 20px;
                                background-color: orange;
                                color: black;
                                text-decoration: none;
                                border-radius: 30px;
                                box-shadow: 0 4px 10px black;
                            }
                    
                            .botao:hover{
                                background-color: rgb(236, 130, 0);
                            }
                        </style>
                    
                        </head>
                        <body>
                    
                            <h1> SÉRIES </h1>
                            <ul>
                               <li class="Se">Alice in Borderland</li>
                               <li class="Se">Round 6</li>
                               <li class="Se">Sandman</li>
                               <li class="Se">Stranger Things</li>
                               <li class="Se">House of the Dragon</li>
                               <li class="Se">Gen V</li>
                               <li class="Se">Wednesday</li>
                               <li class="Se">The Boys</li>
                            </ul>
                    
                            <a href="/index" class="botao"> Inicio </a>
                            <a href="/jogos" class="botao"> Jogos </a>
                            <a href="/musicas" class="botao"> Músicas </a>
                        </body>
                    </html>
                    """;
            enviarResposta(troca, html);
        });

        // rotas dinâmicas              /boasvindas?nome=Arthur
        servidor.createContext("/boasvindas", troca -> {
            String consulta = troca.getRequestURI().getQuery();
            String nome = consulta.replace("nome=", "");
            String resposta = "Seja bem-vindo" + nome;
            enviarResposta(troca, resposta);
                });


        // Iniciar o servidor
        servidor.start();

        // Manter o servidor ativo
        while(true){
            Thread.sleep(1000);
        }
    }

    public static void enviarResposta(com.sun.net.httpserver.HttpExchange troca, String resposta) throws java.io.IOException{
        byte[] bytes;
        bytes = resposta.getBytes(StandardCharsets.UTF_8);

        // Confirmação de que deu certo e o tamanho da mensagem
        troca.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        troca.sendResponseHeaders(1600,bytes.length);


        // Envio para o cliente do resultado
        try(OutputStream os = troca.getResponseBody()){
            // Escreve a mensagem para o cliente
            os.write(bytes);
        }
    }

}
