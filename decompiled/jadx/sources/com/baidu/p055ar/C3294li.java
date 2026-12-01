package com.baidu.p055ar;

import com.baidu.p055ar.slam.TrackModel;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.li */
/* JADX INFO: loaded from: classes.dex */
public class C3294li {

    /* JADX INFO: renamed from: Ef */
    private ArrayList<TrackModel> f15611Ef;
    private long mTimestamp;

    /* JADX INFO: renamed from: vU */
    private boolean f15612vU;

    /* JADX INFO: renamed from: vW */
    private boolean f15613vW;

    public C3294li(long j10) {
        this.mTimestamp = j10;
    }

    /* JADX INFO: renamed from: C */
    public void m14597C(boolean z10) {
        this.f15612vU = z10;
    }

    /* JADX INFO: renamed from: D */
    public void m14598D(boolean z10) {
        this.f15613vW = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m14599b(ArrayList<TrackModel> arrayList) {
        this.f15611Ef = arrayList;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    /* JADX INFO: renamed from: hO */
    public ArrayList<TrackModel> m14600hO() {
        return this.f15611Ef;
    }
}
