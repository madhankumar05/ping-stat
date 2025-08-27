package org.mk.service;

import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;

public class SystemMetricsService {

    private static final SystemInfo systemInfo = new SystemInfo();
    private static final CentralProcessor processor = systemInfo.getHardware().getProcessor();
    private static final GlobalMemory memory = systemInfo.getHardware().getMemory();

    private static long[] prevTicks = processor.getSystemCpuLoadTicks();

    /**
     * Get system-wide CPU load (percentage).
     */
    public static double getCpuUsage() {
        double load = processor.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        prevTicks = processor.getSystemCpuLoadTicks(); // update
        return load;
    }

    /**
     * Get memory usage (percentage).
     */
    public static double getMemoryUsage() {
        long total = memory.getTotal();
        long available = memory.getAvailable();
        return ((double) (total - available) / total) * 100;
    }
}
