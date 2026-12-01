package p519oh;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: oh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C16860a {

    /* JADX INFO: renamed from: a */
    public final C16861b[] f87262a;

    /* JADX INFO: renamed from: b */
    public int f87263b;

    /* JADX INFO: renamed from: c */
    public final int f87264c;

    /* JADX INFO: renamed from: d */
    public final int f87265d;

    public C16860a(int i10, int i11) {
        C16861b[] c16861bArr = new C16861b[i10];
        this.f87262a = c16861bArr;
        int length = c16861bArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f87262a[i12] = new C16861b(((i11 + 4) * 17) + 1);
        }
        this.f87265d = i11 * 17;
        this.f87264c = i10;
        this.f87263b = -1;
    }

    /* JADX INFO: renamed from: a */
    public C16861b m84220a() {
        return this.f87262a[this.f87263b];
    }

    /* JADX INFO: renamed from: b */
    public byte[][] m84221b(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f87264c * i11, this.f87265d * i10);
        int i12 = this.f87264c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f87262a[i13 / i11].m84224b(i10);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public void m84222c() {
        this.f87263b++;
    }
}
