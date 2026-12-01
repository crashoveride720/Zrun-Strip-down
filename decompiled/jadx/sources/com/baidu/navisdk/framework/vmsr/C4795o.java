package com.baidu.navisdk.framework.vmsr;

import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.o */
/* JADX INFO: loaded from: classes2.dex */
public class C4795o {

    /* JADX INFO: renamed from: a */
    public C4797q f22660a;

    /* JADX INFO: renamed from: b */
    public C4781a f22661b;

    /* JADX INFO: renamed from: c */
    public C4781a f22662c;

    /* JADX INFO: renamed from: d */
    public C4787g f22663d;

    /* JADX INFO: renamed from: e */
    public float f22664e;

    /* JADX INFO: renamed from: f */
    public float f22665f;

    /* JADX INFO: renamed from: g */
    private C4785e f22666g;

    public C4795o(C4797q c4797q, C4786f c4786f, float[] fArr) throws Exception {
        this.f22660a = c4797q;
        this.f22661b = c4786f.f22610a;
        this.f22662c = c4786f.f22611b;
        this.f22663d = c4786f.f22612c;
        this.f22664e = c4786f.f22614e;
        this.f22665f = LlmConfig.TEMPERATURE_MIN;
        this.f22666g = new C4785e(c4797q, c4786f);
        if (fArr != null) {
            m21648c(fArr);
        } else {
            m21643d();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m21643d() {
        int i10 = this.f22660a.f22673f;
        this.f22666g.f22594b = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f22666g.f22594b[i11] = m21641b();
        }
        int i12 = this.f22660a.f22674g;
        this.f22666g.f22596d = new float[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            this.f22666g.f22596d[i13] = m21642c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21644a(float[] fArr) throws Exception {
        C4785e c4785e;
        int i10;
        C4785e c4785e2;
        if (fArr.length != this.f22660a.f22670c) {
            throw new Exception("Invalid number of labels provided: (labels.count). Expected: (structure.outputs).");
        }
        int length = this.f22666g.f22602j.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            c4785e = this.f22666g;
            if (i12 >= length) {
                break;
            }
            c4785e.f22604l[i12] = this.f22662c.m21508a(c4785e.f22602j[i12]) * this.f22663d.m21579a(Float.valueOf(this.f22666g.f22602j[i12]), Float.valueOf(fArr[i12]));
            i12++;
        }
        float[] fArr2 = c4785e.f22604l;
        float[] fArr3 = c4785e.f22596d;
        float[] fArr4 = c4785e.f22605m;
        C4797q c4797q = this.f22660a;
        C4789i.m21581a(fArr2, 1, fArr3, 1, fArr4, 1, 1, c4797q.f22672e, c4797q.f22670c);
        int length2 = this.f22666g.f22605m.length;
        for (int i13 = 0; i13 < length2; i13++) {
            C4785e c4785e3 = this.f22666g;
            c4785e3.f22603k[i13] = this.f22661b.m21508a(c4785e3.f22601i[i13]) * this.f22666g.f22605m[i13];
        }
        int i14 = 0;
        while (true) {
            i10 = this.f22660a.f22674g;
            c4785e2 = this.f22666g;
            if (i14 >= i10) {
                break;
            }
            int i15 = c4785e2.f22606n[i14];
            int i16 = c4785e2.f22607o[i14];
            float[] fArr5 = c4785e2.f22599g;
            float f10 = c4785e2.f22596d[i14];
            fArr5[i14] = (f10 - ((c4785e2.f22593a * c4785e2.f22604l[i15]) * c4785e2.f22601i[i16])) + (this.f22664e * (f10 - c4785e2.f22597e[i14]));
            i14++;
        }
        C4789i.m21582a(c4785e2.f22596d, c4785e2.f22597e, 1, i10, 1, 1);
        C4785e c4785e4 = this.f22666g;
        C4789i.m21582a(c4785e4.f22599g, c4785e4.f22596d, 1, this.f22660a.f22674g, 1, 1);
        while (true) {
            int i17 = this.f22660a.f22673f;
            C4785e c4785e5 = this.f22666g;
            if (i11 >= i17) {
                C4789i.m21582a(c4785e5.f22594b, c4785e5.f22595c, 1, i17, 1, 1);
                C4785e c4785e6 = this.f22666g;
                C4789i.m21582a(c4785e6.f22598f, c4785e6.f22594b, 1, this.f22660a.f22673f, 1, 1);
                return;
            } else {
                int i18 = c4785e5.f22608p[i11];
                int i19 = c4785e5.f22609q[i11];
                float[] fArr6 = c4785e5.f22598f;
                float f11 = c4785e5.f22594b[i11];
                fArr6[i11] = (f11 - ((c4785e5.f22593a * c4785e5.f22603k[i18 + 1]) * c4785e5.f22600h[i19])) + (this.f22664e * (f11 - c4785e5.f22595c[i11]));
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public float[] m21647b(float[] fArr) throws Exception {
        C4785e c4785e;
        C4785e c4785e2;
        int length = fArr.length;
        C4797q c4797q = this.f22660a;
        if (length != c4797q.f22668a) {
            throw new Exception("Invalid number of inputs provided: (inputs.count). Expected: (structure.inputs).");
        }
        int i10 = 0;
        this.f22666g.f22600h[0] = 1.0f;
        int i11 = c4797q.f22671d;
        int i12 = 1;
        while (true) {
            c4785e = this.f22666g;
            if (i12 >= i11) {
                break;
            }
            c4785e.f22600h[i12] = fArr[i12 - 1];
            i12++;
        }
        float[] fArr2 = c4785e.f22594b;
        float[] fArr3 = c4785e.f22600h;
        float[] fArr4 = c4785e.f22601i;
        C4797q c4797q2 = this.f22660a;
        C4789i.m21581a(fArr2, 1, fArr3, 1, fArr4, 1, c4797q2.f22669b, 1, c4797q2.f22671d);
        int i13 = this.f22660a.f22669b;
        while (true) {
            c4785e2 = this.f22666g;
            if (i13 <= 0) {
                break;
            }
            float[] fArr5 = c4785e2.f22601i;
            fArr5[i13] = this.f22661b.m21509a(Float.valueOf(fArr5[i13 - 1]));
            i13--;
        }
        float[] fArr6 = c4785e2.f22601i;
        fArr6[0] = 1.0f;
        float[] fArr7 = c4785e2.f22596d;
        float[] fArr8 = c4785e2.f22602j;
        C4797q c4797q3 = this.f22660a;
        C4789i.m21581a(fArr7, 1, fArr6, 1, fArr8, 1, c4797q3.f22670c, 1, c4797q3.f22672e);
        int i14 = this.f22660a.f22670c;
        while (true) {
            C4785e c4785e3 = this.f22666g;
            if (i10 >= i14) {
                return c4785e3.f22602j;
            }
            float[] fArr9 = c4785e3.f22602j;
            fArr9[i10] = this.f22662c.m21509a(Float.valueOf(fArr9[i10]));
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21648c(float[] fArr) throws Exception {
        int length = fArr.length;
        C4797q c4797q = this.f22660a;
        int i10 = c4797q.f22673f;
        if (length != c4797q.f22674g + i10) {
            throw new Exception("Invalid number of weights provided: (weights.count). Expected: (structure.numHiddenWeights + structure.numOutputWeights).");
        }
        this.f22666g.f22594b = Arrays.copyOf(fArr, i10);
        this.f22666g.f22596d = Arrays.copyOfRange(fArr, i10, fArr.length);
    }

    /* JADX INFO: renamed from: c */
    private float m21642c() {
        return m21639a(this.f22660a.f22672e);
    }

    public C4795o(C4797q c4797q, C4786f c4786f) throws Exception {
        this(c4797q, c4786f, null);
    }

    /* JADX INFO: renamed from: b */
    private float m21641b() {
        return m21639a(this.f22660a.f22671d);
    }

    /* JADX INFO: renamed from: a */
    public static float[] m21640a(float[] fArr, float[] fArr2) {
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length + fArr2.length);
        System.arraycopy(fArr2, 0, fArrCopyOf, fArr.length, fArr2.length);
        return fArrCopyOf;
    }

    /* JADX INFO: renamed from: a */
    private float m21639a(int i10) {
        int iSqrt = (int) ((1.0d / Math.sqrt(i10)) * 2000000.0d);
        return (new Random().nextInt(iSqrt) - (iSqrt / 2)) / 1000000.0f;
    }

    /* JADX INFO: renamed from: a */
    public float[] m21645a() {
        C4785e c4785e = this.f22666g;
        return m21640a(c4785e.f22594b, c4785e.f22596d);
    }

    /* JADX INFO: renamed from: a */
    public float[] m21646a(C4788h c4788h, float f10, int i10) throws Exception {
        float[][] fArr;
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            int i11 = 0;
            while (true) {
                int length = c4788h.f22616a.length;
                for (int i12 = 0; i12 < length; i12++) {
                    m21647b(c4788h.f22616a[i12]);
                    m21644a(c4788h.f22617b[i12]);
                }
                int length2 = c4788h.f22618c.length;
                float fM21580a = 0.0f;
                int i13 = 0;
                while (true) {
                    fArr = c4788h.f22618c;
                    if (i13 >= length2) {
                        break;
                    }
                    fM21580a += this.f22663d.m21580a(m21647b(fArr[i13]), c4788h.f22619d[i13]);
                    i13++;
                }
                float length3 = fM21580a / fArr.length;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("Vmsr", "error:" + length3);
                }
                this.f22665f = length3;
                if (length3 < f10 || i11 >= i10) {
                    break;
                }
                i11++;
            }
            return m21645a();
        }
        throw new Exception("Training error threshold must be greater than zero.");
    }
}
