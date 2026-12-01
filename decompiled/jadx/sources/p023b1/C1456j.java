package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: b1.j */
/* JADX INFO: loaded from: classes.dex */
public class C1456j implements C1448b.a {

    /* JADX INFO: renamed from: n */
    public static float f6704n = 0.001f;

    /* JADX INFO: renamed from: a */
    public final int f6705a = -1;

    /* JADX INFO: renamed from: b */
    public int f6706b = 16;

    /* JADX INFO: renamed from: c */
    public int f6707c = 16;

    /* JADX INFO: renamed from: d */
    public int[] f6708d = new int[16];

    /* JADX INFO: renamed from: e */
    public int[] f6709e = new int[16];

    /* JADX INFO: renamed from: f */
    public int[] f6710f = new int[16];

    /* JADX INFO: renamed from: g */
    public float[] f6711g = new float[16];

    /* JADX INFO: renamed from: h */
    public int[] f6712h = new int[16];

    /* JADX INFO: renamed from: i */
    public int[] f6713i = new int[16];

    /* JADX INFO: renamed from: j */
    public int f6714j = 0;

    /* JADX INFO: renamed from: k */
    public int f6715k = -1;

    /* JADX INFO: renamed from: l */
    public final C1448b f6716l;

    /* JADX INFO: renamed from: m */
    public final C1449c f6717m;

    public C1456j(C1448b c1448b, C1449c c1449c) {
        this.f6716l = c1448b;
        this.f6717m = c1449c;
        clear();
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: a */
    public boolean mo7647a(C1455i c1455i) {
        return m7743o(c1455i) != -1;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: b */
    public float mo7648b(C1448b c1448b, boolean z10) {
        float fMo7652f = mo7652f(c1448b.f6633a);
        mo7650d(c1448b.f6633a, z10);
        C1456j c1456j = (C1456j) c1448b.f6637e;
        int iMo7653g = c1456j.mo7653g();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iMo7653g) {
            int i12 = c1456j.f6710f[i11];
            if (i12 != -1) {
                mo7655i(this.f6717m.f6642d[i12], c1456j.f6711g[i11] * fMo7652f, z10);
                i10++;
            }
            i11++;
        }
        return fMo7652f;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: c */
    public C1455i mo7649c(int i10) {
        int i11 = this.f6714j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f6715k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f6717m.f6642d[this.f6710f[i12]];
            }
            i12 = this.f6713i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // p023b1.C1448b.a
    public void clear() {
        int i10 = this.f6714j;
        for (int i11 = 0; i11 < i10; i11++) {
            C1455i c1455iMo7649c = mo7649c(i11);
            if (c1455iMo7649c != null) {
                c1455iMo7649c.m7733d(this.f6716l);
            }
        }
        for (int i12 = 0; i12 < this.f6706b; i12++) {
            this.f6710f[i12] = -1;
            this.f6709e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f6707c; i13++) {
            this.f6708d[i13] = -1;
        }
        this.f6714j = 0;
        this.f6715k = -1;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: d */
    public float mo7650d(C1455i c1455i, boolean z10) {
        int iM7743o = m7743o(c1455i);
        if (iM7743o == -1) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        m7745q(c1455i);
        float f10 = this.f6711g[iM7743o];
        if (this.f6715k == iM7743o) {
            this.f6715k = this.f6713i[iM7743o];
        }
        this.f6710f[iM7743o] = -1;
        int[] iArr = this.f6712h;
        int i10 = iArr[iM7743o];
        if (i10 != -1) {
            int[] iArr2 = this.f6713i;
            iArr2[i10] = iArr2[iM7743o];
        }
        int i11 = this.f6713i[iM7743o];
        if (i11 != -1) {
            iArr[i11] = iArr[iM7743o];
        }
        this.f6714j--;
        c1455i.f6693m--;
        if (z10) {
            c1455i.m7733d(this.f6716l);
        }
        return f10;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: e */
    public void mo7651e(C1455i c1455i, float f10) {
        float f11 = f6704n;
        if (f10 > (-f11) && f10 < f11) {
            mo7650d(c1455i, true);
            return;
        }
        if (this.f6714j == 0) {
            m7740l(0, c1455i, f10);
            m7739k(c1455i, 0);
            this.f6715k = 0;
            return;
        }
        int iM7743o = m7743o(c1455i);
        if (iM7743o != -1) {
            this.f6711g[iM7743o] = f10;
            return;
        }
        if (this.f6714j + 1 >= this.f6706b) {
            m7742n();
        }
        int i10 = this.f6714j;
        int i11 = this.f6715k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f6710f[i11];
            int i15 = c1455i.f6683c;
            if (i14 == i15) {
                this.f6711g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f6713i[i11];
            if (i11 == -1) {
                break;
            }
        }
        m7744p(i12, c1455i, f10);
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: f */
    public float mo7652f(C1455i c1455i) {
        int iM7743o = m7743o(c1455i);
        return iM7743o != -1 ? this.f6711g[iM7743o] : LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: g */
    public int mo7653g() {
        return this.f6714j;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: h */
    public float mo7654h(int i10) {
        int i11 = this.f6714j;
        int i12 = this.f6715k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f6711g[i12];
            }
            i12 = this.f6713i[i12];
            if (i12 == -1) {
                return LlmConfig.TEMPERATURE_MIN;
            }
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: i */
    public void mo7655i(C1455i c1455i, float f10, boolean z10) {
        float f11 = f6704n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iM7743o = m7743o(c1455i);
            if (iM7743o == -1) {
                mo7651e(c1455i, f10);
                return;
            }
            float[] fArr = this.f6711g;
            float f12 = fArr[iM7743o] + f10;
            fArr[iM7743o] = f12;
            float f13 = f6704n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iM7743o] = 0.0f;
            mo7650d(c1455i, z10);
        }
    }

    @Override // p023b1.C1448b.a
    public void invert() {
        int i10 = this.f6714j;
        int i11 = this.f6715k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f6711g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f6713i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: j */
    public void mo7656j(float f10) {
        int i10 = this.f6714j;
        int i11 = this.f6715k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f6711g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f6713i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7739k(C1455i c1455i, int i10) {
        int[] iArr;
        int i11 = c1455i.f6683c % this.f6707c;
        int[] iArr2 = this.f6708d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f6709e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f6709e[i10] = -1;
    }

    /* JADX INFO: renamed from: l */
    public final void m7740l(int i10, C1455i c1455i, float f10) {
        this.f6710f[i10] = c1455i.f6683c;
        this.f6711g[i10] = f10;
        this.f6712h[i10] = -1;
        this.f6713i[i10] = -1;
        c1455i.m7731a(this.f6716l);
        c1455i.f6693m++;
        this.f6714j++;
    }

    /* JADX INFO: renamed from: m */
    public final int m7741m() {
        for (int i10 = 0; i10 < this.f6706b; i10++) {
            if (this.f6710f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public final void m7742n() {
        int i10 = this.f6706b * 2;
        this.f6710f = Arrays.copyOf(this.f6710f, i10);
        this.f6711g = Arrays.copyOf(this.f6711g, i10);
        this.f6712h = Arrays.copyOf(this.f6712h, i10);
        this.f6713i = Arrays.copyOf(this.f6713i, i10);
        this.f6709e = Arrays.copyOf(this.f6709e, i10);
        for (int i11 = this.f6706b; i11 < i10; i11++) {
            this.f6710f[i11] = -1;
            this.f6709e[i11] = -1;
        }
        this.f6706b = i10;
    }

    /* JADX INFO: renamed from: o */
    public int m7743o(C1455i c1455i) {
        if (this.f6714j != 0 && c1455i != null) {
            int i10 = c1455i.f6683c;
            int i11 = this.f6708d[i10 % this.f6707c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f6710f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f6709e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f6710f[i11] != i10);
            if (i11 != -1 && this.f6710f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public final void m7744p(int i10, C1455i c1455i, float f10) {
        int iM7741m = m7741m();
        m7740l(iM7741m, c1455i, f10);
        int[] iArr = this.f6712h;
        if (i10 != -1) {
            iArr[iM7741m] = i10;
            int[] iArr2 = this.f6713i;
            iArr2[iM7741m] = iArr2[i10];
            iArr2[i10] = iM7741m;
        } else {
            iArr[iM7741m] = -1;
            int i11 = this.f6714j;
            int[] iArr3 = this.f6713i;
            if (i11 > 0) {
                iArr3[iM7741m] = this.f6715k;
                this.f6715k = iM7741m;
            } else {
                iArr3[iM7741m] = -1;
            }
        }
        int i12 = this.f6713i[iM7741m];
        if (i12 != -1) {
            this.f6712h[i12] = iM7741m;
        }
        m7739k(c1455i, iM7741m);
    }

    /* JADX INFO: renamed from: q */
    public final void m7745q(C1455i c1455i) {
        int[] iArr;
        int i10;
        int i11 = c1455i.f6683c;
        int i12 = i11 % this.f6707c;
        int[] iArr2 = this.f6708d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f6710f[i13] == i11) {
            int[] iArr3 = this.f6709e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f6709e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f6710f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f6710f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    public String toString() {
        String strConcat = hashCode() + " { ";
        int i10 = this.f6714j;
        for (int i11 = 0; i11 < i10; i11++) {
            C1455i c1455iMo7649c = mo7649c(i11);
            if (c1455iMo7649c != null) {
                String str = strConcat + c1455iMo7649c + " = " + mo7654h(i11) + " ";
                int iM7743o = m7743o(c1455iMo7649c);
                String strConcat2 = str.concat("[p: ");
                String strConcat3 = (this.f6712h[iM7743o] != -1 ? strConcat2 + this.f6717m.f6642d[this.f6710f[this.f6712h[iM7743o]]] : strConcat2.concat("none")).concat(", n: ");
                strConcat = (this.f6713i[iM7743o] != -1 ? strConcat3 + this.f6717m.f6642d[this.f6710f[this.f6713i[iM7743o]]] : strConcat3.concat("none")).concat("]");
            }
        }
        return strConcat + " }";
    }
}
