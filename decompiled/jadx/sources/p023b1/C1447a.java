package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: b1.a */
/* JADX INFO: loaded from: classes.dex */
public class C1447a implements C1448b.a {

    /* JADX INFO: renamed from: l */
    public static float f6621l = 0.001f;

    /* JADX INFO: renamed from: b */
    public final C1448b f6623b;

    /* JADX INFO: renamed from: c */
    public final C1449c f6624c;

    /* JADX INFO: renamed from: a */
    public int f6622a = 0;

    /* JADX INFO: renamed from: d */
    public int f6625d = 8;

    /* JADX INFO: renamed from: e */
    public C1455i f6626e = null;

    /* JADX INFO: renamed from: f */
    public int[] f6627f = new int[8];

    /* JADX INFO: renamed from: g */
    public int[] f6628g = new int[8];

    /* JADX INFO: renamed from: h */
    public float[] f6629h = new float[8];

    /* JADX INFO: renamed from: i */
    public int f6630i = -1;

    /* JADX INFO: renamed from: j */
    public int f6631j = -1;

    /* JADX INFO: renamed from: k */
    public boolean f6632k = false;

    public C1447a(C1448b c1448b, C1449c c1449c) {
        this.f6623b = c1448b;
        this.f6624c = c1449c;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: a */
    public boolean mo7647a(C1455i c1455i) {
        int i10 = this.f6630i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            if (this.f6627f[i10] == c1455i.f6683c) {
                return true;
            }
            i10 = this.f6628g[i10];
        }
        return false;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: b */
    public float mo7648b(C1448b c1448b, boolean z10) {
        float fMo7652f = mo7652f(c1448b.f6633a);
        mo7650d(c1448b.f6633a, z10);
        C1448b.a aVar = c1448b.f6637e;
        int iMo7653g = aVar.mo7653g();
        for (int i10 = 0; i10 < iMo7653g; i10++) {
            C1455i c1455iMo7649c = aVar.mo7649c(i10);
            mo7655i(c1455iMo7649c, aVar.mo7652f(c1455iMo7649c) * fMo7652f, z10);
        }
        return fMo7652f;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: c */
    public C1455i mo7649c(int i10) {
        int i11 = this.f6630i;
        for (int i12 = 0; i11 != -1 && i12 < this.f6622a; i12++) {
            if (i12 == i10) {
                return this.f6624c.f6642d[this.f6627f[i11]];
            }
            i11 = this.f6628g[i11];
        }
        return null;
    }

    @Override // p023b1.C1448b.a
    public final void clear() {
        int i10 = this.f6630i;
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            C1455i c1455i = this.f6624c.f6642d[this.f6627f[i10]];
            if (c1455i != null) {
                c1455i.m7733d(this.f6623b);
            }
            i10 = this.f6628g[i10];
        }
        this.f6630i = -1;
        this.f6631j = -1;
        this.f6632k = false;
        this.f6622a = 0;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: d */
    public final float mo7650d(C1455i c1455i, boolean z10) {
        if (this.f6626e == c1455i) {
            this.f6626e = null;
        }
        int i10 = this.f6630i;
        if (i10 == -1) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f6622a) {
            if (this.f6627f[i10] == c1455i.f6683c) {
                int i13 = this.f6630i;
                int[] iArr = this.f6628g;
                if (i10 == i13) {
                    this.f6630i = iArr[i10];
                } else {
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    c1455i.m7733d(this.f6623b);
                }
                c1455i.f6693m--;
                this.f6622a--;
                this.f6627f[i10] = -1;
                if (this.f6632k) {
                    this.f6631j = i10;
                }
                return this.f6629h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f6628g[i10];
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: e */
    public final void mo7651e(C1455i c1455i, float f10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            mo7650d(c1455i, true);
            return;
        }
        int i10 = this.f6630i;
        if (i10 == -1) {
            this.f6630i = 0;
            this.f6629h[0] = f10;
            this.f6627f[0] = c1455i.f6683c;
            this.f6628g[0] = -1;
            c1455i.f6693m++;
            c1455i.m7731a(this.f6623b);
            this.f6622a++;
            if (this.f6632k) {
                return;
            }
            int i11 = this.f6631j + 1;
            this.f6631j = i11;
            int[] iArr = this.f6627f;
            if (i11 >= iArr.length) {
                this.f6632k = true;
                this.f6631j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f6622a; i13++) {
            int i14 = this.f6627f[i10];
            int i15 = c1455i.f6683c;
            if (i14 == i15) {
                this.f6629h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f6628g[i10];
        }
        int length = this.f6631j;
        int i16 = length + 1;
        if (this.f6632k) {
            int[] iArr2 = this.f6627f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f6627f;
        if (length >= iArr3.length && this.f6622a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f6627f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f6627f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f6625d * 2;
            this.f6625d = i18;
            this.f6632k = false;
            this.f6631j = length - 1;
            this.f6629h = Arrays.copyOf(this.f6629h, i18);
            this.f6627f = Arrays.copyOf(this.f6627f, this.f6625d);
            this.f6628g = Arrays.copyOf(this.f6628g, this.f6625d);
        }
        this.f6627f[length] = c1455i.f6683c;
        this.f6629h[length] = f10;
        int[] iArr6 = this.f6628g;
        if (i12 != -1) {
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            iArr6[length] = this.f6630i;
            this.f6630i = length;
        }
        c1455i.f6693m++;
        c1455i.m7731a(this.f6623b);
        int i19 = this.f6622a + 1;
        this.f6622a = i19;
        if (!this.f6632k) {
            this.f6631j++;
        }
        int[] iArr7 = this.f6627f;
        if (i19 >= iArr7.length) {
            this.f6632k = true;
        }
        if (this.f6631j >= iArr7.length) {
            this.f6632k = true;
            this.f6631j = iArr7.length - 1;
        }
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: f */
    public final float mo7652f(C1455i c1455i) {
        int i10 = this.f6630i;
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            if (this.f6627f[i10] == c1455i.f6683c) {
                return this.f6629h[i10];
            }
            i10 = this.f6628g[i10];
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: g */
    public int mo7653g() {
        return this.f6622a;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: h */
    public float mo7654h(int i10) {
        int i11 = this.f6630i;
        for (int i12 = 0; i11 != -1 && i12 < this.f6622a; i12++) {
            if (i12 == i10) {
                return this.f6629h[i11];
            }
            i11 = this.f6628g[i11];
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: i */
    public void mo7655i(C1455i c1455i, float f10, boolean z10) {
        float f11 = f6621l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f6630i;
            if (i10 == -1) {
                this.f6630i = 0;
                this.f6629h[0] = f10;
                this.f6627f[0] = c1455i.f6683c;
                this.f6628g[0] = -1;
                c1455i.f6693m++;
                c1455i.m7731a(this.f6623b);
                this.f6622a++;
                if (this.f6632k) {
                    return;
                }
                int i11 = this.f6631j + 1;
                this.f6631j = i11;
                int[] iArr = this.f6627f;
                if (i11 >= iArr.length) {
                    this.f6632k = true;
                    this.f6631j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f6622a; i13++) {
                int i14 = this.f6627f[i10];
                int i15 = c1455i.f6683c;
                if (i14 == i15) {
                    float[] fArr = this.f6629h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f6621l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == LlmConfig.TEMPERATURE_MIN) {
                        int i16 = this.f6630i;
                        int[] iArr2 = this.f6628g;
                        if (i10 == i16) {
                            this.f6630i = iArr2[i10];
                        } else {
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            c1455i.m7733d(this.f6623b);
                        }
                        if (this.f6632k) {
                            this.f6631j = i10;
                        }
                        c1455i.f6693m--;
                        this.f6622a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f6628g[i10];
            }
            int length = this.f6631j;
            int i17 = length + 1;
            if (this.f6632k) {
                int[] iArr3 = this.f6627f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i17;
            }
            int[] iArr4 = this.f6627f;
            if (length >= iArr4.length && this.f6622a < iArr4.length) {
                int i18 = 0;
                while (true) {
                    int[] iArr5 = this.f6627f;
                    if (i18 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i18] == -1) {
                        length = i18;
                        break;
                    }
                    i18++;
                }
            }
            int[] iArr6 = this.f6627f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i19 = this.f6625d * 2;
                this.f6625d = i19;
                this.f6632k = false;
                this.f6631j = length - 1;
                this.f6629h = Arrays.copyOf(this.f6629h, i19);
                this.f6627f = Arrays.copyOf(this.f6627f, this.f6625d);
                this.f6628g = Arrays.copyOf(this.f6628g, this.f6625d);
            }
            this.f6627f[length] = c1455i.f6683c;
            this.f6629h[length] = f10;
            int[] iArr7 = this.f6628g;
            if (i12 != -1) {
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                iArr7[length] = this.f6630i;
                this.f6630i = length;
            }
            c1455i.f6693m++;
            c1455i.m7731a(this.f6623b);
            this.f6622a++;
            if (!this.f6632k) {
                this.f6631j++;
            }
            int i20 = this.f6631j;
            int[] iArr8 = this.f6627f;
            if (i20 >= iArr8.length) {
                this.f6632k = true;
                this.f6631j = iArr8.length - 1;
            }
        }
    }

    @Override // p023b1.C1448b.a
    public void invert() {
        int i10 = this.f6630i;
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            float[] fArr = this.f6629h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f6628g[i10];
        }
    }

    @Override // p023b1.C1448b.a
    /* JADX INFO: renamed from: j */
    public void mo7656j(float f10) {
        int i10 = this.f6630i;
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            float[] fArr = this.f6629h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f6628g[i10];
        }
    }

    public String toString() {
        int i10 = this.f6630i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f6622a; i11++) {
            str = (str.concat(" -> ") + this.f6629h[i10] + " : ") + this.f6624c.f6642d[this.f6627f[i10]];
            i10 = this.f6628g[i10];
        }
        return str;
    }
}
