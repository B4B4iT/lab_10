import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TagCounter extends DefaultHandler {
    private enum states{
        inNode,isBusStop,outNode
    }
    private states e = states.outNode;
    private BusStop newStop;
    private Map<String, Integer> tagUseNum = new HashMap<>();
    List<BusStop> busStops = new ArrayList<>();

    @Override
    public void startElement(String uri,
                             String localName,
                             String qName,
                             Attributes attributes)
            throws SAXException{
        if(!tagUseNum.containsKey(qName)){
            tagUseNum.put(qName,1);
        }
        else{
            tagUseNum.computeIfPresent(qName, (k,v) -> v+1);
        }
        switch (e){
            case outNode -> {
                if(qName.equals("node")){
                    newStop = new BusStop();
                    newStop.valid = false;
                    newStop.lat = Double.parseDouble(attributes.getValue("lat"));
                    newStop.lon = Double.parseDouble(attributes.getValue("lon"));
                    e = states.inNode;
                }
            }
            case inNode -> {
                if(attributes.getValue("v").equals("bus_stop")){
                    newStop.valid = true;
                }
                if(attributes.getValue("k").equals("name")){
                    newStop.name = attributes.getValue("v");
                }
                if(attributes.getValue("k").equals("old_name")){
                    newStop.oldName = attributes.getValue("v");
                }
                if(attributes.getValue("k").equals("wheelchair")){
                    newStop.wheelchair = attributes.getValue("v");
                }
            }
        }
    }

    @Override
    public void endElement(String namespaceURI,
                           String sName, String qName)
            throws SAXException {
        if(qName.equals("node")&& e == states.inNode){
            if(newStop.valid){
                busStops.add(newStop);
            }
            e = states.outNode;
        }
    }

        public void printTagUseNum(){
        tagUseNum.forEach((k, v)->{System.out.println(k+":"+v);});
    }

}
