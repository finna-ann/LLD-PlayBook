package Creational.Builder.Assignment.que6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


class Report{
    private String header;
    private String body;
    private List<String> charts;
    private String footer;
    private String summary;

    Report(ReportBuilder builder){
        this.header = builder.header;
        this.body = builder.body;
        this.charts = builder.charts;
        this.footer = builder.footer;
        this.summary = builder.summary;
    }

    public String toString(){
        return
                """
               ===================================
                 Header       : %s
                 Body         : %s
                 Charts       : %s
                 Footer       : %s
                 Summary      : %s
               ===================================""".formatted(
                        header, body, charts!=null? charts:"None", footer, summary
                );
    }

}

class ReportBuilder{
    String header;
    String body;
    List<String> charts = new ArrayList<>();
    String footer;
    String summary;

    public ReportBuilder setHeader(String header){this.header = header;return this;}
    public ReportBuilder setBody(String body){this.body = body;return this;}
    public ReportBuilder setCharts(String... charts){Collections.addAll(this.charts, charts);return this;}
    public ReportBuilder setFooter(String footer){this.footer = footer;return this;}
    public ReportBuilder setSummary(String summary){this.summary = summary;return this;}

    public Report build(){
        return new Report(this);
    }
}

class DirectorReport{
    private ReportBuilder builder;
    public DirectorReport(ReportBuilder builder){
        this.builder = builder;
    }
    public Report buildReport(){
        return builder.
                setHeader("Header").
                setBody("body").
                setCharts("charts1","charts2").
                setFooter("Footer").
                setSummary("summary").
                build();
    }
}

public class ReportDirectorSystem {
    public static void main(String[] args) {
        DirectorReport report = new DirectorReport(new ReportBuilder());
        System.out.println(report.buildReport());
    }
}
