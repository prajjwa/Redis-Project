import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
  public static void main(String[] args){
    // You can use print statements as follows for debugging, they'll be visible when running tests.
    System.out.println("Logs from your program will appear here!");


        int port = 6379;
        try {
        final ServerSocket  serverSocket = new ServerSocket(port);
          // Since the tester restarts your program quite often, setting SO_REUSEADDR
          // ensures that we don't run into 'Address already in use' errors
          serverSocket.setReuseAddress(true);
          // Wait for connection from client
             ExecutorService executorService= Executors.newFixedThreadPool(2);

           while(!serverSocket.isClosed()) {

                executorService.submit(()-> {

                    try {

                        Socket clientSocket = serverSocket.accept();

                        InputStream inputStream = clientSocket.getInputStream();

                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

                        String message;

                        OutputStream outputStream = clientSocket.getOutputStream();

                        PrintWriter out = new PrintWriter(outputStream, true);

                        while ((message = bufferedReader.readLine()) != null) {
                            if (message.equals("PING")) {
                                out.println("+PONG\r");
                            }

                        }

                        clientSocket.close();

                    }
                    catch (IOException e){
                        System.out.println(e.getMessage());
                    }


                });

            }

        } catch (IOException e) {
          System.out.println("IOException: " + e.getMessage());
        }
  }
}
