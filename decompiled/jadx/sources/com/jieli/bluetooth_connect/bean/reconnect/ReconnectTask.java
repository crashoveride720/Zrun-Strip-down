package com.jieli.bluetooth_connect.bean.reconnect;

import com.jieli.bluetooth_connect.interfaces.callback.OnHistoryRecordCallback;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ReconnectTask {
    private String address;
    private OnHistoryRecordCallback callback;
    private int connectWay;
    private long startTime;
    private long taskTimeout = 30000;

    public ReconnectTask(String str) {
        this.address = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.address, ((ReconnectTask) obj).address);
    }

    public String getAddress() {
        return this.address;
    }

    public OnHistoryRecordCallback getCallback() {
        return this.callback;
    }

    public int getConnectWay() {
        return this.connectWay;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getTaskTimeout() {
        return this.taskTimeout;
    }

    public int hashCode() {
        return Objects.hash(this.address);
    }

    public ReconnectTask setAddress(String str) {
        this.address = str;
        return this;
    }

    public ReconnectTask setCallback(OnHistoryRecordCallback onHistoryRecordCallback) {
        this.callback = onHistoryRecordCallback;
        return this;
    }

    public ReconnectTask setConnectWay(int i10) {
        this.connectWay = i10;
        return this;
    }

    public ReconnectTask setStartTime(long j10) {
        this.startTime = j10;
        return this;
    }

    public ReconnectTask setTaskTimeout(long j10) {
        this.taskTimeout = j10;
        return this;
    }

    public String toString() {
        return "ReconnectTask{address='" + this.address + "', connectWay=" + BluetoothUtil.printConnectWay(this.connectWay) + ", taskTimeout=" + this.taskTimeout + ", callback=" + this.callback + ", startTime=" + this.startTime + '}';
    }
}
