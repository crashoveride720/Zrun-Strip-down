package com.baidu.navisdk.framework.vmsr;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4788h {

    /* JADX INFO: renamed from: a */
    public float[][] f22616a;

    /* JADX INFO: renamed from: b */
    public float[][] f22617b;

    /* JADX INFO: renamed from: c */
    public float[][] f22618c;

    /* JADX INFO: renamed from: d */
    public float[][] f22619d;

    public C4788h(float[][] fArr, float[][] fArr2, float[][] fArr3, float[][] fArr4, C4797q c4797q) throws Exception {
        if (fArr.length != fArr2.length || fArr3.length != fArr4.length) {
            throw new Exception("The number of input sets provided for training/validation must equal the number of answer sets provided.");
        }
        this.f22616a = fArr;
        this.f22617b = fArr2;
        this.f22618c = fArr3;
        this.f22619d = fArr4;
    }
}
