package org.mk.runner;




import org.mk.models.SampleRecord;
import org.mk.service.NetBandwidthService;
import org.mk.service.PingService;
import org.mk.service.SystemMetricsService;
import org.mk.utils.TablePrinter;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MonitorRunner {

    public static void run() {
        Scanner sc = new Scanner(System.in);

        System.out.print("IP Address = ");
        String ip = sc.nextLine();

        System.out.print("Time Gap (sec) = ");
        int gap = sc.nextInt();

        System.out.print("Loops = ");
        int loops = sc.nextInt();

        // Print header once
        TablePrinter.printHeader();

        for (int i = 1; i <= loops; i++) {
            // Gather metrics
            String status = PingService.checkStatus(ip, 1000); // 1 sec timeout
            double cpu = SystemMetricsService.getCpuUsage();
            double mem = SystemMetricsService.getMemoryUsage();
            double[] bw = NetBandwidthService.getBandwidth(gap);

            // Build record
            SampleRecord rec = new SampleRecord(
                    i, ip, status, cpu, mem, bw[0], bw[1], LocalDateTime.now()
            );

            // Print
            TablePrinter.printRecord(rec);

            // Sleep between iterations (except last)
            if (i < loops) {
                try {
                    Thread.sleep(gap * 1000L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        TablePrinter.printFooter();
    }
}

