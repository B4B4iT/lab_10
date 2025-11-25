import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.util.Arrays;

public class JDomTask {
    public static void main(String[] args){
        String filename;
        System.out.println(Arrays.toString(args));
        if(args[0].equals("-i")){
            filename = args[1];
        }
        else{
            throw new IllegalArgumentException("Unknown command");
        }
        TagCounter h = new TagCounter();
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try {
            SAXParser p = factory.newSAXParser();
            p.parse(new java.io.File(filename), h);
        } catch (Exception e) {e.printStackTrace();}
    }
}
