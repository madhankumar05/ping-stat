package org.mk.models;

import java.time.LocalDateTime;


public class SampleRecord {
    private int id;
    private String ipAddress;
    private String status;         // "UP" / "DOWN"
    private double cpuUsage;       // %
    private double memoryUsage;    // %
    private double bandwidthIn;    // MB/s
    private double bandwidthOut;   // MB/s
    private LocalDateTime timestamp;

    // Constructor
    public SampleRecord(int id, String ipAddress, String status,
                        double cpuUsage, double memoryUsage,
                        double bandwidthIn, double bandwidthOut,
                        LocalDateTime timestamp) {
        this.id = id;
        this.ipAddress = ipAddress;
        this.status = status;
        this.cpuUsage = cpuUsage;
        this.memoryUsage = memoryUsage;
        this.bandwidthIn = bandwidthIn;
        this.bandwidthOut = bandwidthOut;
        this.timestamp = timestamp;
    }

    // Getters
    public int getId() { return id; }
    public String getIpAddress() { return ipAddress; }
    public String getStatus() { return status; }
    public double getCpuUsage() { return cpuUsage; }
    public double getMemoryUsage() { return memoryUsage; }
    public double getBandwidthIn() { return bandwidthIn; }
    public double getBandwidthOut() { return bandwidthOut; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // Setters (optional, if you want mutability)
    public void setId(int id) { this.id = id; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
    public void setStatus(String status) { this.status = status; }
    public void setCpuUsage(double cpuUsage) { this.cpuUsage = cpuUsage; }
    public void setMemoryUsage(double memoryUsage) { this.memoryUsage = memoryUsage; }
    public void setBandwidthIn(double bandwidthIn) { this.bandwidthIn = bandwidthIn; }
    public void setBandwidthOut(double bandwidthOut) { this.bandwidthOut = bandwidthOut; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return String.format("SampleRecord{id=%d, ip=%s, status=%s, cpu=%.2f%%, mem=%.2f%%, in=%.2f MB/s, out=%.2f MB/s, time=%s}",
                id, ipAddress, status, cpuUsage, memoryUsage, bandwidthIn, bandwidthOut, timestamp.toString());
    }
}
