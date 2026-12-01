package com.baidu.navisdk.framework.vmsr;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.q */
/* JADX INFO: loaded from: classes2.dex */
public class C4797q {

    /* JADX INFO: renamed from: a */
    public int f22668a;

    /* JADX INFO: renamed from: b */
    public int f22669b;

    /* JADX INFO: renamed from: c */
    public int f22670c;

    /* JADX INFO: renamed from: d */
    int f22671d;

    /* JADX INFO: renamed from: e */
    int f22672e;

    /* JADX INFO: renamed from: f */
    int f22673f;

    /* JADX INFO: renamed from: g */
    int f22674g;

    public C4797q(int i10, int i11, int i12) throws Exception {
        if (i10 < 0 || i11 < 0 || i12 < 0) {
            throw new Exception("Number of input, hidden and output nodes must be positive and nonzero.");
        }
        this.f22668a = i10;
        this.f22669b = i11;
        this.f22670c = i12;
        int i13 = i10 + 1;
        this.f22671d = i13;
        int i14 = i11 + 1;
        this.f22672e = i14;
        this.f22673f = i11 * i13;
        this.f22674g = i12 * i14;
    }
}
