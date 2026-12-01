package com.jieli.bluetooth_connect.bean.spp;

import com.jieli.bluetooth_connect.bean.base.ConnectParam;
import com.jieli.bluetooth_connect.constant.BluetoothConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class SppConnectParam extends ConnectParam {
    private final List<UUID> sppUUIDs;

    public SppConnectParam(long j10) {
        super(1, j10);
        this.sppUUIDs = new ArrayList();
    }

    public SppConnectParam addSppUUID(UUID uuid) {
        this.sppUUIDs.add(uuid);
        return this;
    }

    public SppConnectParam cloneObj() {
        SppConnectParam sppConnectParam = new SppConnectParam();
        sppConnectParam.setTimeout(getTimeout());
        sppConnectParam.getSppUUIDs().addAll(this.sppUUIDs);
        return sppConnectParam;
    }

    public UUID getFirstUUID() {
        if (this.sppUUIDs.isEmpty()) {
            this.sppUUIDs.add(BluetoothConstant.UUID_SPP);
        }
        return this.sppUUIDs.get(0);
    }

    public List<UUID> getSppUUIDs() {
        return this.sppUUIDs;
    }

    public SppConnectParam setSppUUID(UUID uuid) {
        this.sppUUIDs.clear();
        addSppUUID(uuid);
        return this;
    }

    @Override // com.jieli.bluetooth_connect.bean.base.ConnectParam
    public String toString() {
        return "SppConnectParam{timeout=" + this.timeout + ", sppUUIDs=" + this.sppUUIDs + '}';
    }

    public SppConnectParam() {
        this(40000L);
    }
}
