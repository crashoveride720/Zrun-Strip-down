package com.jieli.bluetooth_connect.bean.ble;

import com.jieli.bluetooth_connect.bean.base.ConnectParam;
import com.jieli.bluetooth_connect.util.BluetoothUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BleConnectParam extends ConnectParam {
    private final List<BleCharacteristic> bleCharacteristicList;

    @Deprecated
    private boolean isAutoConnectBle;
    private boolean isNeedChangeBleMtu;
    private boolean isUseBleBondWay;
    private int preferredPhy;
    private boolean reconnect;
    private int requestMtu;
    private int retryCount;
    private long retryDelay;
    private int retryLimit;
    private int transport;

    public BleConnectParam(long j10) {
        super(0, j10);
        this.reconnect = false;
        this.isAutoConnectBle = false;
        this.isUseBleBondWay = false;
        this.isNeedChangeBleMtu = false;
        this.requestMtu = 20;
        this.preferredPhy = 1;
        this.transport = 2;
        this.retryLimit = 1;
        this.retryDelay = 2000L;
        this.bleCharacteristicList = new ArrayList();
    }

    public void addBleCharacteristic(BleCharacteristic bleCharacteristic) {
        if (this.bleCharacteristicList.contains(bleCharacteristic)) {
            return;
        }
        this.bleCharacteristicList.add(bleCharacteristic);
    }

    public boolean canRetry() {
        int i10 = this.retryCount + 1;
        this.retryCount = i10;
        return i10 <= this.retryLimit;
    }

    public BleConnectParam cloneObj() {
        BleConnectParam retryDelay = new BleConnectParam().setReconnect(this.reconnect).setAutoConnectBle(this.isAutoConnectBle).setUseBleBondWay(this.isUseBleBondWay).setNeedChangeBleMtu(this.isNeedChangeBleMtu).setRequestMtu(this.requestMtu).setPreferredPhy(this.preferredPhy).setTransport(this.transport).setRetryLimit(this.retryLimit).setRetryDelay(this.retryDelay);
        retryDelay.setTimeout(getTimeout());
        retryDelay.getBleCharacteristicList().addAll(this.bleCharacteristicList);
        return retryDelay;
    }

    public List<BleCharacteristic> getBleCharacteristicList(int i10) {
        ArrayList arrayList = new ArrayList();
        for (BleCharacteristic bleCharacteristic : new ArrayList(this.bleCharacteristicList)) {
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

    public int getTransport() {
        return this.transport;
    }

    @Deprecated
    public boolean isAutoConnectBle() {
        return this.isAutoConnectBle;
    }

    public boolean isConnectGattOverBrEdr() {
        return this.transport == 1;
    }

    public boolean isNeedChangeBleMtu() {
        return this.isNeedChangeBleMtu;
    }

    public boolean isReconnect() {
        return this.reconnect;
    }

    public boolean isUseBleBondWay() {
        return this.isUseBleBondWay;
    }

    public void resetRetryCount() {
        this.retryCount = 0;
    }

    @Deprecated
    public BleConnectParam setAutoConnectBle(boolean z10) {
        this.isAutoConnectBle = z10;
        return this;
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

    public BleConnectParam setUseBleBondWay(boolean z10) {
        this.isUseBleBondWay = z10;
        return this;
    }

    @Override // com.jieli.bluetooth_connect.bean.base.ConnectParam
    public String toString() {
        return "BleConnectParam{timeout=" + this.timeout + ", reconnect=" + this.reconnect + ", isAutoConnectBle=" + this.isAutoConnectBle + ", isUseBleBondWay=" + this.isUseBleBondWay + ", isNeedChangeBleMtu=" + this.isNeedChangeBleMtu + ", requestMtu=" + this.requestMtu + ",\nbleCharacteristicList=" + this.bleCharacteristicList + ",\npreferredPhy=" + BluetoothUtil.printPhy(this.preferredPhy) + ", transport=" + BluetoothUtil.printTransport(this.transport) + ", retryLimit=" + this.retryLimit + ", retryDelay=" + this.retryDelay + ", retryCount=" + this.retryCount + '}';
    }

    public BleConnectParam() {
        this(40000L);
    }

    public List<BleCharacteristic> getBleCharacteristicList() {
        return this.bleCharacteristicList;
    }
}
