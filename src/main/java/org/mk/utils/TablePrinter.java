package org.mk.utils;



import org.mk.models.SampleRecord;

import java.time.format.DateTimeFormatter;

public class TablePrinter {

    private static final String BORDER = "+----+-------------+--------+-----------+--------------+---------------+---------------------+-------------------+";
    private static final String HEADER = "| ID | IP Address  | Status | CPU Usage | Memory Usage | Bandwidth In  | Bandwidth Out       | Time              |";

    public static void printHeader() {
        System.out.println(BORDER);
        System.out.println(HEADER);
        System.out.println(BORDER);
    }

    public static void printRecord(SampleRecord rec) {
        String time = rec.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        System.out.printf("| %2d | %-11s | %-6s | %8.1f %% | %11.1f %% | %11.2f MB/s | %15.2f MB/s | %-17s |\n",
                rec.getId(),
                rec.getIpAddress(),
                rec.getStatus(),
                rec.getCpuUsage(),
                rec.getMemoryUsage(),
                rec.getBandwidthIn(),
                rec.getBandwidthOut(),
                time
        );
    }

    public static void printFooter() {
        System.out.println(BORDER);
    }
}
