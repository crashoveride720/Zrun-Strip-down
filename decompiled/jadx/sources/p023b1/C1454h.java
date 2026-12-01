package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: b1.h */
/* JADX INFO: loaded from: classes.dex */
public class C1454h extends C1448b {

    /* JADX INFO: renamed from: g */
    public int f6670g;

    /* JADX INFO: renamed from: h */
    public C1455i[] f6671h;

    /* JADX INFO: renamed from: i */
    public C1455i[] f6672i;

    /* JADX INFO: renamed from: j */
    public int f6673j;

    /* JADX INFO: renamed from: k */
    public b f6674k;

    /* JADX INFO: renamed from: l */
    public C1449c f6675l;

    /* JADX INFO: renamed from: b1.h$a */
    public class a implements Comparator<C1455i> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1455i c1455i, C1455i c1455i2) {
            return c1455i.f6683c - c1455i2.f6683c;
        }
    }

    /* JADX INFO: renamed from: b1.h$b */
    public class b {

        /* JADX INFO: renamed from: a */
        public C1455i f6677a;

        /* JADX INFO: renamed from: b */
        public C1454h f6678b;

        public b(C1454h c1454h) {
            this.f6678b = c1454h;
        }

        /* JADX INFO: renamed from: a */
        public boolean m7725a(C1455i c1455i, float f10) {
            boolean z10 = true;
            if (!this.f6677a.f6681a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = c1455i.f6689i[i10];
                    if (f11 != LlmConfig.TEMPERATURE_MIN) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f6677a.f6689i[i10] = f12;
                    } else {
                        this.f6677a.f6689i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f6677a.f6689i;
                float f13 = fArr[i11] + (c1455i.f6689i[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f6677a.f6689i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                C1454h.this.m7723G(this.f6677a);
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m7726b(C1455i c1455i) {
            this.f6677a = c1455i;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m7727c() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f6677a.f6689i[i10];
                if (f10 > LlmConfig.TEMPERATURE_MIN) {
                    return false;
                }
                if (f10 < LlmConfig.TEMPERATURE_MIN) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m7728d(C1455i c1455i) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = c1455i.f6689i[i10];
                float f11 = this.f6677a.f6689i[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m7729e() {
            Arrays.fill(this.f6677a.f6689i, LlmConfig.TEMPERATURE_MIN);
        }

        public String toString() {
            String str = "[ ";
            if (this.f6677a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.f6677a.f6689i[i10] + " ";
                }
            }
            return str + "] " + this.f6677a;
        }
    }

    public C1454h(C1449c c1449c) {
        super(c1449c);
        this.f6670g = 128;
        this.f6671h = new C1455i[128];
        this.f6672i = new C1455i[128];
        this.f6673j = 0;
        this.f6674k = new b(this);
        this.f6675l = c1449c;
    }

    @Override // p023b1.C1448b
    /* JADX INFO: renamed from: B */
    public void mo7658B(C1450d c1450d, C1448b c1448b, boolean z10) {
        C1455i c1455i = c1448b.f6633a;
        if (c1455i == null) {
            return;
        }
        C1448b.a aVar = c1448b.f6637e;
        int iMo7653g = aVar.mo7653g();
        for (int i10 = 0; i10 < iMo7653g; i10++) {
            C1455i c1455iMo7649c = aVar.mo7649c(i10);
            float fMo7654h = aVar.mo7654h(i10);
            this.f6674k.m7726b(c1455iMo7649c);
            if (this.f6674k.m7725a(c1455i, fMo7654h)) {
                m7722F(c1455iMo7649c);
            }
            this.f6634b += c1448b.f6634b * fMo7654h;
        }
        m7723G(c1455i);
    }

    /* JADX INFO: renamed from: F */
    public final void m7722F(C1455i c1455i) {
        int i10;
        C1455i[] c1455iArr;
        int i11 = this.f6673j + 1;
        C1455i[] c1455iArr2 = this.f6671h;
        if (i11 > c1455iArr2.length) {
            C1455i[] c1455iArr3 = (C1455i[]) Arrays.copyOf(c1455iArr2, c1455iArr2.length * 2);
            this.f6671h = c1455iArr3;
            this.f6672i = (C1455i[]) Arrays.copyOf(c1455iArr3, c1455iArr3.length * 2);
        }
        C1455i[] c1455iArr4 = this.f6671h;
        int i12 = this.f6673j;
        c1455iArr4[i12] = c1455i;
        int i13 = i12 + 1;
        this.f6673j = i13;
        if (i13 > 1 && c1455iArr4[i12].f6683c > c1455i.f6683c) {
            int i14 = 0;
            while (true) {
                i10 = this.f6673j;
                c1455iArr = this.f6672i;
                if (i14 >= i10) {
                    break;
                }
                c1455iArr[i14] = this.f6671h[i14];
                i14++;
            }
            Arrays.sort(c1455iArr, 0, i10, new a());
            for (int i15 = 0; i15 < this.f6673j; i15++) {
                this.f6671h[i15] = this.f6672i[i15];
            }
        }
        c1455i.f6681a = true;
        c1455i.m7731a(this);
    }

    /* JADX INFO: renamed from: G */
    public final void m7723G(C1455i c1455i) {
        int i10 = 0;
        while (i10 < this.f6673j) {
            if (this.f6671h[i10] == c1455i) {
                while (true) {
                    int i11 = this.f6673j;
                    if (i10 >= i11 - 1) {
                        this.f6673j = i11 - 1;
                        c1455i.f6681a = false;
                        return;
                    } else {
                        C1455i[] c1455iArr = this.f6671h;
                        int i12 = i10 + 1;
                        c1455iArr[i10] = c1455iArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // p023b1.C1448b, p023b1.C1450d.a
    /* JADX INFO: renamed from: a */
    public C1455i mo7661a(C1450d c1450d, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f6673j; i11++) {
            C1455i c1455i = this.f6671h[i11];
            if (!zArr[c1455i.f6683c]) {
                this.f6674k.m7726b(c1455i);
                b bVar = this.f6674k;
                if (i10 == -1) {
                    if (bVar.m7727c()) {
                        i10 = i11;
                    }
                } else if (bVar.m7728d(this.f6671h[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f6671h[i10];
    }

    @Override // p023b1.C1448b, p023b1.C1450d.a
    /* JADX INFO: renamed from: c */
    public void mo7663c(C1455i c1455i) {
        this.f6674k.m7726b(c1455i);
        this.f6674k.m7729e();
        c1455i.f6689i[c1455i.f6685e] = 1.0f;
        m7722F(c1455i);
    }

    @Override // p023b1.C1448b, p023b1.C1450d.a
    public void clear() {
        this.f6673j = 0;
        this.f6634b = LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p023b1.C1448b, p023b1.C1450d.a
    public boolean isEmpty() {
        return this.f6673j == 0;
    }

    @Override // p023b1.C1448b
    public String toString() {
        String str = " goal -> (" + this.f6634b + ") : ";
        for (int i10 = 0; i10 < this.f6673j; i10++) {
            this.f6674k.m7726b(this.f6671h[i10]);
            str = str + this.f6674k + " ";
        }
        return str;
    }
}
