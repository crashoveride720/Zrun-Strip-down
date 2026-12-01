package com.baidu.navisdk.framework.vmsr;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4785e {

    /* JADX INFO: renamed from: a */
    float f22593a;

    /* JADX INFO: renamed from: b */
    float[] f22594b;

    /* JADX INFO: renamed from: c */
    float[] f22595c;

    /* JADX INFO: renamed from: d */
    float[] f22596d;

    /* JADX INFO: renamed from: e */
    float[] f22597e;

    /* JADX INFO: renamed from: f */
    float[] f22598f;

    /* JADX INFO: renamed from: g */
    float[] f22599g;

    /* JADX INFO: renamed from: h */
    float[] f22600h;

    /* JADX INFO: renamed from: i */
    float[] f22601i;

    /* JADX INFO: renamed from: j */
    float[] f22602j;

    /* JADX INFO: renamed from: k */
    float[] f22603k;

    /* JADX INFO: renamed from: l */
    float[] f22604l;

    /* JADX INFO: renamed from: m */
    float[] f22605m;

    /* JADX INFO: renamed from: n */
    int[] f22606n;

    /* JADX INFO: renamed from: o */
    int[] f22607o;

    /* JADX INFO: renamed from: p */
    int[] f22608p;

    /* JADX INFO: renamed from: q */
    int[] f22609q;

    public C4785e(C4797q c4797q, C4786f c4786f) {
        this.f22593a = 1.0f - c4786f.f22614e;
        this.f22600h = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22671d);
        this.f22601i = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22672e);
        this.f22602j = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22670c);
        this.f22604l = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22670c);
        this.f22605m = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22672e);
        this.f22603k = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22672e);
        this.f22599g = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22674g);
        this.f22598f = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22673f);
        int i10 = c4797q.f22674g;
        this.f22606n = new int[i10];
        this.f22607o = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = this.f22606n;
            int i12 = c4797q.f22672e;
            iArr[i11] = i11 / i12;
            this.f22607o[i11] = i11 % i12;
        }
        int i13 = c4797q.f22673f;
        this.f22608p = new int[i13];
        this.f22609q = new int[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int[] iArr2 = this.f22608p;
            int i15 = c4797q.f22671d;
            iArr2[i14] = i14 / i15;
            this.f22609q[i14] = i14 % i15;
        }
        float[] fArrM21514a = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22673f);
        this.f22594b = fArrM21514a;
        this.f22595c = fArrM21514a;
        float[] fArrM21514a2 = C4782b.m21514a(LlmConfig.TEMPERATURE_MIN, c4797q.f22670c * c4797q.f22672e);
        this.f22596d = fArrM21514a2;
        this.f22597e = fArrM21514a2;
    }
}
