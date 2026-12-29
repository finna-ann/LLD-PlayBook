package Creational.Factory.Assignment.que12;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Parser{
    void parse(String filepath);
}

class XMLParser implements Parser {
    @Override
    public void parse(String filepath) {
        System.out.println("XML Parser");
    }
}

class JSONParser implements Parser {
    @Override
    public void parse(String filepath) {
        System.out.println("JSON Parser");
    }
}

abstract class DocumentParser{
    abstract Parser createParser();
}

class XMLDocumentParser extends DocumentParser {

    @Override
    Parser createParser() {
        return new XMLParser();
    }
}
class JSONDocumentParser extends DocumentParser {
    @Override
    Parser createParser() {
        return new JSONParser();
    }
}

class ParserRegistry{
    static void registerAll() {
        ParseDispatcher.register("xml",  XMLDocumentParser::new);
        ParseDispatcher.register("json", JSONDocumentParser::new);
    }
}

class ParseDispatcher{
    private static final Map<String , Supplier<DocumentParser>>registry = new HashMap<>();
    private static boolean initialized = false;

    private String extractExtension(String filePath) {
        if (filePath == null || !filePath.contains(".")) {
            throw new IllegalArgumentException(
                    "Cannot determine extension from path: '" + filePath + "'"
            );
        }
        return filePath.substring(filePath.lastIndexOf('.') + 1).toLowerCase();
    }


    protected static void register(String name, Supplier<DocumentParser> supplier){
        registry.put(name.toLowerCase(), supplier);
    }



    public ParseDispatcher() {
        if (!initialized) {
            ParserRegistry.registerAll();
            initialized = true;
        }
    }



    public void detectExt(String filepath){
        String ext = extractExtension(filepath);
        Supplier<DocumentParser> supplier = registry.get(ext.toLowerCase());
        if (supplier == null){
            throw new IllegalArgumentException(
                    "Cannot determine extension from path: '" + filepath + "'"+
                            "Registered:"+ registry.keySet()
            );
        }
        Parser parser = supplier.get().createParser();
        parser.parse(filepath);
    }
}

public class ParserSystem {
    public static void main(String[] args) {
        ParseDispatcher dispatcher = new ParseDispatcher();
        String[] files = {
                "report.xml",
                "config.json",
                "data.csv",
                "archive.tar"
        };
        for (String filepath : files) {
            try{
           dispatcher.detectExt(filepath);
        }catch(Exception e){
                System.out.println(filepath + ": " + e.getMessage());
            }
        }

    }
}
