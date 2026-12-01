package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class WatchCacheManager {

    /* JADX INFO: renamed from: a */
    public final Map<String, WatchCache> f65380a = new HashMap();

    public static class WatchCache {

        /* JADX INFO: renamed from: a */
        public int f65381a;

        /* JADX INFO: renamed from: b */
        public int f65382b;

        /* JADX INFO: renamed from: c */
        public boolean f65383c;

        /* JADX INFO: renamed from: d */
        public short f65384d;

        public short getCrc16() {
            return this.f65384d;
        }

        public int getWriteLen() {
            return this.f65382b;
        }

        public int getWriteOffset() {
            return this.f65381a;
        }

        public boolean isNeedCheckReadData() {
            return this.f65383c;
        }

        public WatchCache setCrc16(short s10) {
            this.f65384d = s10;
            return this;
        }

        public WatchCache setNeedCheckReadData(boolean z10) {
            this.f65383c = z10;
            return this;
        }

        public WatchCache setWriteLen(int i10) {
            this.f65382b = i10;
            return this;
        }

        public WatchCache setWriteOffset(int i10) {
            this.f65381a = i10;
            return this;
        }
    }

    public void destroy() {
        this.f65380a.clear();
    }

    public WatchCache getWatchCache(String str) {
        return this.f65380a.get(str);
    }

    public WatchCache getWatchCacheByDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return getWatchCache(bluetoothDevice.getAddress());
    }

    public boolean isNeedCheckReadData(BluetoothDevice bluetoothDevice) {
        WatchCache watchCacheByDevice = getWatchCacheByDevice(bluetoothDevice);
        if (watchCacheByDevice == null) {
            return false;
        }
        return watchCacheByDevice.isNeedCheckReadData();
    }

    public void putWatchCache(String str, WatchCache watchCache) {
        this.f65380a.put(str, watchCache);
    }

    public void putWatchCacheByDevice(BluetoothDevice bluetoothDevice, WatchCache watchCache) {
        if (bluetoothDevice == null) {
            return;
        }
        putWatchCache(bluetoothDevice.getAddress(), watchCache);
    }

    public WatchCache removeWatchCache(String str) {
        return this.f65380a.remove(str);
    }

    public WatchCache removeWatchCacheByDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return removeWatchCache(bluetoothDevice.getAddress());
    }
}
