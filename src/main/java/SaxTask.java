import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.util.Arrays;
import java.util.Collections;

public class SaxTask {
    public static void main(String[] args) throws IllegalArgumentException
    {
        String filename;
        System.out.println(Arrays.toString(args));
        if(args[0].equals("-i")){
            filename = args[1];
        }
        else{
            throw new IllegalArgumentException("Unknown command");
        }
        double baseLat = Double.parseDouble(args[2]);
        double baseLon = Double.parseDouble(args[3]);
        TagCounter h = new TagCounter();
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try {
            SAXParser p = factory.newSAXParser();
            p.parse(new java.io.File(filename), h);
        } catch (Exception e) {e.printStackTrace();}
        h.printTagUseNum();
        h.busStops.sort(new BusStopDistanceComparator(baseLat, baseLon));
        for(BusStop busStop:h.busStops){
            System.out.println(busStop);
        }
    }
}
