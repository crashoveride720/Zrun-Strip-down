package com.jieli.jl_bt_ota.model.ble;

import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class BleConnectParam {
    private final List<BleCharacteristic> bleCharacteristicList;
    private boolean isNeedChangeBleMtu;
    private int preferredPhy;
    private boolean reconnect;
    private int requestMtu;
    private int retryCount;
    private long retryDelay;
    private int retryLimit;
    private final long timeout;
    private int transport;

    public BleConnectParam(long j10) {
        this.timeout = j10;
        this.reconnect = true;
        ArrayList arrayList = new ArrayList();
        this.bleCharacteristicList = arrayList;
        UUID uuid = BluetoothConstant.UUID_SERVICE;
        arrayList.add(new BleCharacteristic(uuid, BluetoothConstant.UUID_WRITE, 4));
        arrayList.add(new BleCharacteristic(uuid, BluetoothConstant.UUID_NOTIFICATION, 16));
        this.isNeedChangeBleMtu = true;
        this.requestMtu = 509;
        this.preferredPhy = 1;
        this.transport = 2;
        this.retryLimit = 1;
        this.retryDelay = 2000L;
    }

    public boolean canRetry() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        return i10 <= this.retryLimit;
    }

    public List<BleCharacteristic> getBleCharacteristicList(int i10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.bleCharacteristicList);
        int size = arrayList2.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList2.get(i11);
            i11++;
            BleCharacteristic bleCharacteristic = (BleCharacteristic) obj;
            if (bleCharacteristic.hasProperty(i10)) {
                arrayList.add(bleCharacteristic);
            }
        }
        return arrayList;
    }

    public List<BleCharacteristic> getBleWriteCharacteristicList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getBleCharacteristicList(4));
        arrayList.addAll(getBleCharacteristicList(8));
        return arrayList;
    }

    public int getPreferredPhy() {
        return this.preferredPhy;
    }

    public int getRequestMtu() {
        return this.requestMtu;
    }

    public long getRetryDelay() {
        return this.retryDelay;
    }

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public int getTransport() {
        return this.transport;
    }

    public boolean isNeedChangeBleMtu() {
        return this.isNeedChangeBleMtu;
    }

    public boolean isReconnect() {
        return this.reconnect;
    }

    public boolean isValid() {
        return this.bleCharacteristicList.size() >= 2 && !getBleWriteCharacteristicList().isEmpty();
    }

    public void resetRetryCount() {
        this.retryCount = 0;
    }

    public BleConnectParam setNeedChangeBleMtu(boolean z10) {
        this.isNeedChangeBleMtu = z10;
        return this;
    }

    public BleConnectParam setPreferredPhy(int i10) {
        this.preferredPhy = i10;
        return this;
    }

    public BleConnectParam setReconnect(boolean z10) {
        this.reconnect = z10;
        return this;
    }

    public BleConnectParam setRequestMtu(int i10) {
        this.requestMtu = i10;
        return this;
    }

    public BleConnectParam setRetryDelay(long j10) {
        this.retryDelay = j10;
        return this;
    }

    public BleConnectParam setRetryLimit(int i10) {
        this.retryLimit = i10;
        return this;
    }

    public BleConnectParam setTransport(int i10) {
        this.transport = i10;
        return this;
    }

    public String toString() {
        return "BleConnectParam{timeout=" + this.timeout + ", reconnect=" + this.reconnect + ", isNeedChangeBleMtu=" + this.isNeedChangeBleMtu + ", requestMtu=" + this.requestMtu + ", bleCharacteristicList=" + this.bleCharacteristicList + ", preferredPhy=" + this.preferredPhy + ", transport=" + this.transport + ", retryLimit=" + this.retryLimit + ", retryDelay=" + this.retryDelay + ", retryCount=" + this.retryCount + '}';
    }

    public List<BleCharacteristic> getBleCharacteristicList() {
        return this.bleCharacteristicList;
    }

    public BleConnectParam() {
        this(40000L);
    }
}
