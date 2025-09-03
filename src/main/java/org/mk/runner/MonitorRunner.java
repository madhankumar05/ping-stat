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

        System.out.print("Number of Iterations = ");
        int loops = sc.nextInt();

        // Print header once
        TablePrinter.printHeader();

        for (int i = 1; i <= loops; i++) {
            // Wait before measurement (skip wait for first iteration)
            if (i > 1) {
                try {
                    Thread.sleep(1000L); // fixed 1 second delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }

            // Gather metrics
            String status = PingService.checkStatus(ip, 1000); // 1 sec timeout
            double cpu = SystemMetricsService.getCpuUsage();
            double mem = SystemMetricsService.getMemoryUsage();
            double[] bw = NetBandwidthService.getBandwidth(1);

            // Build record
            SampleRecord rec = new SampleRecord(
                    i, ip, status, cpu, mem, bw[0], bw[1], LocalDateTime.now()
            );

            // Print record
            TablePrinter.printRecord(rec);
        }

        TablePrinter.printFooter();
    }
}
