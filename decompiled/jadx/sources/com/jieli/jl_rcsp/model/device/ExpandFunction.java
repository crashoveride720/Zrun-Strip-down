package com.jieli.jl_rcsp.model.device;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ExpandFunction {
    public static final int MASK_DYNAMIC_LIMITER = 2;
    public static final int MASK_REVERBERATION = 1;
    private final Map<Integer, byte[]> dataMap = new HashMap();
    private int mask;

    public byte[] getData(int i10) {
        return this.dataMap.get(Integer.valueOf(i10));
    }

    public int getMask() {
        return this.mask;
    }

    public void putData(int i10, byte[] bArr) {
        this.dataMap.put(Integer.valueOf(i10), bArr);
    }

    public void setMask(int i10) {
        this.mask = i10;
    }
}
