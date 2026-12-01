package com.jieli.bluetooth_connect.bean.base;

import com.jieli.bluetooth_connect.util.BluetoothUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConnectParam {
    protected final int protocol;
    protected long timeout;

    public ConnectParam(int i10, long j10) {
        this.protocol = i10;
        this.timeout = j10;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public int getType() {
        return this.protocol;
    }

    public ConnectParam setTimeout(long j10) {
        this.timeout = j10;
        return this;
    }

    public String toString() {
        return "ConnectParam{protocol=" + BluetoothUtil.printConnectWay(this.protocol) + ", timeout=" + this.timeout + '}';
    }

    public ConnectParam(int i10) {
        this(i10, 40000L);
    }
}
