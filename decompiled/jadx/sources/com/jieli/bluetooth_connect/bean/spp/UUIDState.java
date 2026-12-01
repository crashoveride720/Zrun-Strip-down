package com.jieli.bluetooth_connect.bean.spp;

import com.jieli.bluetooth_connect.tool.spp.ReceiveSppDataThread;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class UUIDState {
    private ReceiveSppDataThread recvThread;
    private int state = 0;
    private final UUID uuid;

    public UUIDState(UUID uuid) {
        this.uuid = uuid;
    }

    public ReceiveSppDataThread getRecvThread() {
        return this.recvThread;
    }

    public int getState() {
        return this.state;
    }

    public UUID getUuid() {
        return this.uuid;
    }

    public UUIDState setRecvThread(ReceiveSppDataThread receiveSppDataThread) {
        this.recvThread = receiveSppDataThread;
        return this;
    }

    public UUIDState setState(int i10) {
        this.state = i10;
        return this;
    }

    public String toString() {
        return "UUIDState{uuid=" + this.uuid + ", state=" + this.state + ", recvThread=" + this.recvThread + '}';
    }
}
