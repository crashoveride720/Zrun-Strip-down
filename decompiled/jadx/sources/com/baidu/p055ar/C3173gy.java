package com.baidu.p055ar;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.gy */
/* JADX INFO: loaded from: classes.dex */
public class C3173gy {
    private long mTimestamp = 0;

    /* JADX INFO: renamed from: oA */
    private ArrayList<AbstractC3058dc> f15056oA;

    /* JADX INFO: renamed from: b */
    public void m13904b(AbstractC3058dc abstractC3058dc) {
        if (this.f15056oA == null) {
            this.f15056oA = new ArrayList<>();
        }
        this.f15056oA.add(abstractC3058dc);
    }

    /* JADX INFO: renamed from: eR */
    public ArrayList<AbstractC3058dc> m13905eR() {
        return this.f15056oA;
    }
}
