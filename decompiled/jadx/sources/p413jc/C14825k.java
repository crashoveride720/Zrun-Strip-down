package p413jc;

import com.umeng.analytics.pro.C11759a0;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: jc.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C14825k {

    /* JADX INFO: renamed from: a */
    public int f80775a = 0;

    /* JADX INFO: renamed from: b */
    public int f80776b = -1;

    /* JADX INFO: renamed from: c */
    public int f80777c = 0;

    /* JADX INFO: renamed from: d */
    public int[] f80778d;

    /* JADX INFO: renamed from: e */
    public int f80779e;

    public C14825k() {
        int[] iArr = new int[16];
        this.f80778d = iArr;
        this.f80779e = iArr.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m76919a(int i10) {
        if (this.f80777c == this.f80778d.length) {
            m76921c();
        }
        int i11 = (this.f80776b + 1) & this.f80779e;
        this.f80776b = i11;
        this.f80778d[i11] = i10;
        this.f80777c++;
    }

    /* JADX INFO: renamed from: b */
    public void m76920b() {
        this.f80775a = 0;
        this.f80776b = -1;
        this.f80777c = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m76921c() {
        int[] iArr = this.f80778d;
        int length = iArr.length << 1;
        if (length < 0) {
            C11759a0.m64510a();
            return;
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i10 = this.f80775a;
        int i11 = length2 - i10;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
        System.arraycopy(this.f80778d, 0, iArr2, i11, i10);
        this.f80775a = 0;
        this.f80776b = this.f80777c - 1;
        this.f80778d = iArr2;
        this.f80779e = iArr2.length - 1;
    }

    /* JADX INFO: renamed from: d */
    public boolean m76922d() {
        return this.f80777c == 0;
    }

    /* JADX INFO: renamed from: e */
    public int m76923e() {
        int i10 = this.f80777c;
        if (i10 == 0) {
            C18109a0.m88300a();
            return 0;
        }
        int[] iArr = this.f80778d;
        int i11 = this.f80775a;
        int i12 = iArr[i11];
        this.f80775a = (i11 + 1) & this.f80779e;
        this.f80777c = i10 - 1;
        return i12;
    }
}
