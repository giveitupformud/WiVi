package wivi.server.api;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
        String adress = "https://www.wienerlinien.at/ogd_realtime/monitor?stopId=147";
        URL url = new URL(adress);
            HttpURLConnection con = (HttpURLConnection)url.openConnection();
            con.setRequestMethod("GET");
            con.connect();

            int responsecode = con.getResponseCode();
            if(responsecode != 200){
                throw new RuntimeException("HttpResponseCode: " + responsecode);
            }else{
                
                String inline = "";
                Scanner scanner =  new Scanner(url.openStream());

                while(scanner.hasNext()){
                    inline+= scanner.nextLine();
                }
            }


        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
