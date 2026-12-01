package p023b1;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: b1.i */
/* JADX INFO: loaded from: classes.dex */
public class C1455i implements Comparable<C1455i> {

    /* JADX INFO: renamed from: r */
    public static int f6680r = 1;

    /* JADX INFO: renamed from: a */
    public boolean f6681a;

    /* JADX INFO: renamed from: b */
    public String f6682b;

    /* JADX INFO: renamed from: f */
    public float f6686f;

    /* JADX INFO: renamed from: j */
    public a f6690j;

    /* JADX INFO: renamed from: c */
    public int f6683c = -1;

    /* JADX INFO: renamed from: d */
    public int f6684d = -1;

    /* JADX INFO: renamed from: e */
    public int f6685e = 0;

    /* JADX INFO: renamed from: g */
    public boolean f6687g = false;

    /* JADX INFO: renamed from: h */
    public float[] f6688h = new float[9];

    /* JADX INFO: renamed from: i */
    public float[] f6689i = new float[9];

    /* JADX INFO: renamed from: k */
    public C1448b[] f6691k = new C1448b[16];

    /* JADX INFO: renamed from: l */
    public int f6692l = 0;

    /* JADX INFO: renamed from: m */
    public int f6693m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f6694n = false;

    /* JADX INFO: renamed from: o */
    public int f6695o = -1;

    /* JADX INFO: renamed from: p */
    public float f6696p = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: q */
    public HashSet<C1448b> f6697q = null;

    /* JADX INFO: renamed from: b1.i$a */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public C1455i(a aVar, String str) {
        this.f6690j = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static void m7730c() {
        f6680r++;
    }

    /* JADX INFO: renamed from: a */
    public final void m7731a(C1448b c1448b) {
        int i10 = 0;
        while (true) {
            int i11 = this.f6692l;
            C1448b[] c1448bArr = this.f6691k;
            if (i10 >= i11) {
                if (i11 >= c1448bArr.length) {
                    this.f6691k = (C1448b[]) Arrays.copyOf(c1448bArr, c1448bArr.length * 2);
                }
                C1448b[] c1448bArr2 = this.f6691k;
                int i12 = this.f6692l;
                c1448bArr2[i12] = c1448b;
                this.f6692l = i12 + 1;
                return;
            }
            if (c1448bArr[i10] == c1448b) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1455i c1455i) {
        return this.f6683c - c1455i.f6683c;
    }

    /* JADX INFO: renamed from: d */
    public final void m7733d(C1448b c1448b) {
        int i10 = this.f6692l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f6691k[i11] == c1448b) {
                while (i11 < i10 - 1) {
                    C1448b[] c1448bArr = this.f6691k;
                    int i12 = i11 + 1;
                    c1448bArr[i11] = c1448bArr[i12];
                    i11 = i12;
                }
                this.f6692l--;
                return;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7734e() {
        this.f6682b = null;
        this.f6690j = a.UNKNOWN;
        this.f6685e = 0;
        this.f6683c = -1;
        this.f6684d = -1;
        this.f6686f = LlmConfig.TEMPERATURE_MIN;
        this.f6687g = false;
        this.f6694n = false;
        this.f6695o = -1;
        this.f6696p = LlmConfig.TEMPERATURE_MIN;
        int i10 = this.f6692l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f6691k[i11] = null;
        }
        this.f6692l = 0;
        this.f6693m = 0;
        this.f6681a = false;
        Arrays.fill(this.f6689i, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: f */
    public void m7735f(C1450d c1450d, float f10) {
        this.f6686f = f10;
        this.f6687g = true;
        this.f6694n = false;
        this.f6695o = -1;
        this.f6696p = LlmConfig.TEMPERATURE_MIN;
        int i10 = this.f6692l;
        this.f6684d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f6691k[i11].m7657A(c1450d, this, false);
        }
        this.f6692l = 0;
    }

    /* JADX INFO: renamed from: g */
    public void m7736g(a aVar, String str) {
        this.f6690j = aVar;
    }

    /* JADX INFO: renamed from: h */
    public final void m7737h(C1450d c1450d, C1448b c1448b) {
        int i10 = this.f6692l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f6691k[i11].mo7658B(c1450d, c1448b, false);
        }
        this.f6692l = 0;
    }

    public String toString() {
        if (this.f6682b != null) {
            return "" + this.f6682b;
        }
        return "" + this.f6683c;
    }
}
