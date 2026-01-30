import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class App {
    public static void main(String[] args) {
        File f = new File("/Users/dean/IdeaProjects/collections/src/main/resources/data-players");
        try{
            Scanner sc = new Scanner(f);
            Map<String, Integer> results = new HashMap<String, Integer>();

            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] lineAsArray = line.split(";");
                String name = lineAsArray[0];
                Integer points = Integer.parseInt(lineAsArray[1]);

                if(results.containsKey(name)){
                    //Vedkommende skal have flere point
                    Integer current = results.get(name);
                    Integer newScore = current + points;
                    results.put(name,newScore);
                }
                else{
                    //Vedkommende skal oprettes - vi har ikke set navnet før
                    results.put(name,points);
                }
            }
            System.out.println(results);

        }


        catch(FileNotFoundException ex){
            System.out.println("File Not Found");
        }
    }
}
