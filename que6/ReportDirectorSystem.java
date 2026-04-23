package Creational.Builder.Assignment.que6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


class Report{
    private final String header;
    private final String body;
    private final List<String> charts;
    private final String footer;
    private final String summary;

    Report(ReportBuilder builder){
        this.header = builder.header;
        this.body = builder.body;
        this.charts = builder.charts;
        this.footer = builder.footer;
        this.summary = builder.summary;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("===================================\n");
        if (header  != null)       sb.append("  Header  : ").append(header).append("\n");
        if (summary != null)       sb.append("  Summary : ").append(summary).append("\n");
        if (body    != null)       sb.append("  Body    : ").append(body).append("\n");
        if (!charts.isEmpty())     sb.append("  Charts  : ").append(charts).append("\n");
        if (footer  != null)       sb.append("  Footer  : ").append(footer).append("\n");
        sb.append("===================================");
        return sb.toString();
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
    private final ReportBuilder builder;
    public DirectorReport(ReportBuilder builder){
        this.builder = builder;
    }
    public Report buildReport(){
        return new ReportBuilder().
                setHeader(builder.header).
                setBody(builder.body).
                setCharts(builder.charts.toArray(new String[0])).
                setFooter(builder.footer).
                setSummary(builder.summary).
                build();
    }
}

class SummaryDirectorReport{
    private final ReportBuilder builder;
    public SummaryDirectorReport(ReportBuilder builder){ this.builder = builder;}
    public Report buildReport(){
        return new ReportBuilder().
                setHeader(builder.header).
                setBody(builder.body).
                setSummary(builder.summary).
                build();
    }
}

public class ReportDirectorSystem {
    public static void main(String[] args) {
        ReportBuilder builder = new ReportBuilder()
                .setHeader("Q4 Financial Report")
                .setBody("Revenue increased by 20% this quarter.")
                .setCharts("Revenue Chart", "Expense Chart")
                .setFooter("End of Report")
                .setSummary("Overall growth is positive.");

        DirectorReport report = new DirectorReport(builder);
        System.out.println(report.buildReport());

        SummaryDirectorReport report1 = new SummaryDirectorReport(builder);
        System.out.println(report1.buildReport());
    }
}
