import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;


//for configuration of the visuals of the login
public class config {
    public static String[] getConfig(){
        String path = "resources/config.csv";

        try{
            List<String> filedata = Files.readAllLines(Paths.get(path));
            return filedata.toString().split(",");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    config(){


    }
}
