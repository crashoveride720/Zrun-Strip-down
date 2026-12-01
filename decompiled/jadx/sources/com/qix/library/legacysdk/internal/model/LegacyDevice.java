package com.qix.library.legacysdk.internal.model;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyDevice {
    private final String mac;
    private final String name;
    private final int rssi;
    private final LegacyShape shape;

    public LegacyDevice(String str, String str2, LegacyShape legacyShape, int i10) {
        this.mac = str;
        this.name = str2;
        this.shape = legacyShape;
        this.rssi = i10;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public int getRssi() {
        return this.rssi;
    }

    public LegacyShape getShape() {
        return this.shape;
    }
}
