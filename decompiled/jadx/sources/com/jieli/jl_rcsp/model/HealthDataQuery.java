package com.jieli.jl_rcsp.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class HealthDataQuery {
    private final int mask;
    private final byte[] param;
    private final int version;

    public HealthDataQuery(int i10, int i11, byte[] bArr) {
        this.version = i10;
        this.mask = i11;
        this.param = bArr;
    }

    public int getMask() {
        return this.mask;
    }

    public byte[] getParam() {
        return this.param;
    }

    public int getVersion() {
        return this.version;
    }

    public String toString() {
        return "HealthDataQuery{version=" + this.version + ", mask=" + this.mask + ", param=" + Arrays.toString(this.param) + '}';
    }
}
