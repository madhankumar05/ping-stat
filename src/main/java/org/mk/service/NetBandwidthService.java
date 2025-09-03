package org.mk.service;

import oshi.SystemInfo;
import oshi.hardware.NetworkIF;

public class NetBandwidthService {

    private static final SystemInfo systemInfo = new SystemInfo();

    public static double[] getBandwidth(int gapSec) {
        try {
            NetworkIF[] networkIFs = systemInfo.getHardware().getNetworkIFs().toArray(new NetworkIF[0]);

            long bytesInBefore = 0, bytesOutBefore = 0;
            for (NetworkIF net : networkIFs) {
                net.updateAttributes();
                bytesInBefore += net.getBytesRecv();
                bytesOutBefore += net.getBytesSent();
            }

            // wait for gap
            Thread.sleep(gapSec * 1000L);

            long bytesInAfter = 0, bytesOutAfter = 0;
            for (NetworkIF net : networkIFs) {
                net.updateAttributes();
                bytesInAfter += net.getBytesRecv();
                bytesOutAfter += net.getBytesSent();
            }

            long deltaIn = bytesInAfter - bytesInBefore;
            long deltaOut = bytesOutAfter - bytesOutBefore;

            // Convert to MB/s
            double inMBps = deltaIn / (1024.0 * 1024.0 * gapSec);
            double outMBps = deltaOut / (1024.0 * 1024.0 * gapSec);

            return new double[]{inMBps, outMBps};

        } catch (Exception e) {
            e.printStackTrace();
            return new double[]{0.0, 0.0};
        }
    }
}
