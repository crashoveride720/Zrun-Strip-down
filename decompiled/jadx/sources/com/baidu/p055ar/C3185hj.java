package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.hj */
/* JADX INFO: loaded from: classes.dex */
public class C3185hj {

    /* JADX INFO: renamed from: gm */
    private int f15080gm;
    private String mErrorMessage;

    /* JADX INFO: renamed from: pb */
    private boolean f15081pb;

    /* JADX INFO: renamed from: wf */
    private C3184hi f15082wf;

    /* JADX INFO: renamed from: E */
    public void m13942E(boolean z10) {
        this.f15081pb = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m13943a(C3184hi c3184hi) {
        this.f15082wf = c3184hi;
    }

    /* JADX INFO: renamed from: bd */
    public void m13944bd(String str) {
        this.mErrorMessage = str;
    }

    /* JADX INFO: renamed from: fb */
    public String m13945fb() {
        return this.mErrorMessage;
    }

    /* JADX INFO: renamed from: fc */
    public C3184hi m13946fc() {
        return this.f15082wf;
    }

    public int getErrorCode() {
        return this.f15080gm;
    }

    public boolean isSuccess() {
        return this.f15081pb;
    }
}
