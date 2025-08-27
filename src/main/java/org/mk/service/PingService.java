package org.mk.service;

import java.io.IOException;
import java.net.InetAddress;

    public class PingService {

        /**
         * Checks whether an IP is reachable within timeout (ms).
         */
        public static String checkStatus(String ipAddress, int timeout) {
            try {
                InetAddress inet = InetAddress.getByName(ipAddress);
                boolean reachable = inet.isReachable(timeout);
                return reachable ? "UP" : "DOWN";
            } catch (IOException e) {
                return "DOWN";
            }
        }
    }


