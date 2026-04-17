package Creational.Factory.que6;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

interface Exporter{
    public void export();
}

abstract class ReportGenerator{
    abstract Exporter createExport();
    public void generateReport(){
        Exporter ex = createExport();
        ex.export();
    }
}

class PDFExporter implements Exporter{
    public void export(){
        System.out.println("Export from PDF");
    }
}

class ExcelExporter implements Exporter{
    public void export(){
        System.out.println("Export from Excel");
    }
}

class ExporterCache{
    public static final Map<String,Exporter> cache = new HashMap<String,Exporter>();
    public static Exporter getExporter(String type, Supplier<Exporter>supplier){
        return cache.computeIfAbsent(type.toLowerCase(), key -> supplier.get());
    }
}

class PDFGenerator extends ReportGenerator{
    public Exporter createExport(){
        return ExporterCache.getExporter("pdf",PDFExporter::new);
    }
}

class ExcelGenerator extends ReportGenerator{
    public Exporter createExport(){
        return ExporterCache.getExporter("excel",ExcelExporter::new);
    }
}

/// doubt at application level
class TypeFactory{
    public  static ReportGenerator getExporter(String type){
        switch (type.toLowerCase()){
            case "pdf": return new PDFGenerator();
            case "excel": return new ExcelGenerator();
            default: throw new RuntimeException("Unsupported type: " + type);
        }
    }
}



public class ReportSystem {
    public static void main(String[] args) {
        ReportGenerator r1 = TypeFactory.getExporter("pdf");
        r1.generateReport();
    }
}
