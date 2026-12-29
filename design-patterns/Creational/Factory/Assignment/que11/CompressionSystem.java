package Creational.Factory.Assignment.que11;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Compressor{
    void compress(String fileName);
}

class ZIPCompressor implements Compressor{
    public void compress(String fileName){
        System.out.println("ZIP Compressor");
    }
}

class RARCompressor implements Compressor{
    public void compress(String fileName){
        System.out.println("RAR Compressor");
    }
}

class GZIPCompressor implements Compressor{
    public void compress(String fileName){
        System.out.println("GZIP Compressor");
    }
}

class CompressorRegistry{
    static void registerAll(){
        CompressorDispatcher.register("zip",ZIPCompressor::new);
        CompressorDispatcher.register("rar",RARCompressor::new);
        CompressorDispatcher.register("gzip",GZIPCompressor::new);
    }
}

class CompressorDispatcher{
    private static final Map<String, Supplier<Compressor>> compressorRegistry = new HashMap<>();
    private static boolean initialized = false;

    private String extractExtension(String filePath) {
        if (filePath == null || !filePath.contains(".")) {
            throw new IllegalArgumentException(
                    "Cannot determine extension from path: '" + filePath + "'"
            );
        }
        return filePath.substring(filePath.lastIndexOf('.') + 1).toLowerCase();
    }

    protected static void register(String name, Supplier<Compressor> supplier){
        compressorRegistry.put(name.toLowerCase(), supplier);
    }
    public CompressorDispatcher(){
        if (!initialized) {
            CompressorRegistry.registerAll();
            initialized = true;
        }
    }
    public Compressor getCompressor(String type){
        Supplier<Compressor> supplier = compressorRegistry.get(type.toLowerCase());
        if (supplier == null) {
            throw new RuntimeException("Unknown compressor type: " + type);
        }
        return supplier.get();
    }

    public void detectAndCompress(String filename) {
        String ext = extractExtension(filename);
        Compressor c = getCompressor(ext);
        c.compress(filename);
    }
}

public class CompressionSystem {
    public static void main(String[] args) {
        CompressorDispatcher c1 = new CompressorDispatcher();
        String[] files = {"report.zip", "backup.rar", "logs.gzip", "data.tar"};
        for (String file : files) {
            try{
                c1.detectAndCompress(file);
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}
