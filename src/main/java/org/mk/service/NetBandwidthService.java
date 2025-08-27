package org.mk.service;

import oshi.SystemInfo;
import oshi.hardware.NetworkIF;

import java.util.List;

public class NetBandwidthService {

    private static final SystemInfo systemInfo = new SystemInfo();
    private static NetworkIF activeIf;
    private static long lastBytesRecv = 0;
    private static long lastBytesSent = 0;

    static {
        // Pick first interface that has IPv4 address and is UP
        List<NetworkIF> nifs = systemInfo.getHardware().getNetworkIFs(true); // true = update stats
        for (NetworkIF nif : nifs) {
            if (nif.getIPv4addr().length > 0 && nif.getIfOperStatus() == NetworkIF.IfOperStatus.UP) {
                activeIf = nif;
                break;
            }
        }
        if (activeIf != null) {
            activeIf.updateAttributes();
            lastBytesRecv = activeIf.getBytesRecv();
            lastBytesSent = activeIf.getBytesSent();
        }
    }

    /**
     * Returns double[2] = {bandwidthInMBps, bandwidthOutMBps}
     */
    public static double[] getBandwidth(int intervalSec) {
        if (activeIf == null) {
            return new double[]{0.0, 0.0};
        }

        activeIf.updateAttributes();
        long currRecv = activeIf.getBytesRecv();
        long currSent = activeIf.getBytesSent();

        long deltaRecv = currRecv - lastBytesRecv;
        long deltaSent = currSent - lastBytesSent;

        lastBytesRecv = currRecv;
        lastBytesSent = currSent;

        double inMBps = (deltaRecv / (1024.0 * 1024.0)) / intervalSec;
        double outMBps = (deltaSent / (1024.0 * 1024.0)) / intervalSec;

        return new double[]{inMBps, outMBps};
    }
}
