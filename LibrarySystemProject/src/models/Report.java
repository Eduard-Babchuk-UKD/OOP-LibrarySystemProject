package models;

import java.util.List;

public class Report {
    private String type;
    private String period;
    private List<String> data;

    public Report(String type, String period, List<String> data) {
        this.type = type;
        this.period = period;
        this.data = data;
    }

    public void generateReport() {
        System.out.println("Report [" + type + "] for period: " + period);
        for (String d : data) {
            System.out.println("- " + d);
        }
    }

    public void exportAsTxt() {
        System.out.println("Exported to TXT file (not really, this is demo).");
    }
}