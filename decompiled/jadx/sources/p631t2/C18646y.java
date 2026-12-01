package p631t2;

import com.umeng.analytics.pro.C11759a0;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: t2.y */
/* JADX INFO: loaded from: classes.dex */
public final class C18646y {

    /* JADX INFO: renamed from: a */
    public int f94566a;

    /* JADX INFO: renamed from: b */
    public int f94567b;

    /* JADX INFO: renamed from: c */
    public int f94568c;

    /* JADX INFO: renamed from: d */
    public long[] f94569d;

    /* JADX INFO: renamed from: e */
    public int f94570e;

    public C18646y(int i10) {
        C18598a.m90012a(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f94566a = 0;
        this.f94567b = -1;
        this.f94568c = 0;
        long[] jArr = new long[i10];
        this.f94569d = jArr;
        this.f94570e = jArr.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m90471a(long j10) {
        if (this.f94568c == this.f94569d.length) {
            m90473c();
        }
        int i10 = (this.f94567b + 1) & this.f94570e;
        this.f94567b = i10;
        this.f94569d[i10] = j10;
        this.f94568c++;
    }

    /* JADX INFO: renamed from: b */
    public void m90472b() {
        this.f94566a = 0;
        this.f94567b = -1;
        this.f94568c = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m90473c() {
        long[] jArr = this.f94569d;
        int length = jArr.length << 1;
        if (length < 0) {
            C11759a0.m64510a();
            return;
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i10 = this.f94566a;
        int i11 = length2 - i10;
        System.arraycopy(jArr, i10, jArr2, 0, i11);
        System.arraycopy(this.f94569d, 0, jArr2, i11, i10);
        this.f94566a = 0;
        this.f94567b = this.f94568c - 1;
        this.f94569d = jArr2;
        this.f94570e = jArr2.length - 1;
    }

    /* JADX INFO: renamed from: d */
    public long m90474d() {
        if (this.f94568c != 0) {
            return this.f94569d[this.f94566a];
        }
        C18109a0.m88300a();
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90475e() {
        return this.f94568c == 0;
    }

    /* JADX INFO: renamed from: f */
    public long m90476f() {
        int i10 = this.f94568c;
        if (i10 == 0) {
            C18109a0.m88300a();
            return 0L;
        }
        long[] jArr = this.f94569d;
        int i11 = this.f94566a;
        long j10 = jArr[i11];
        this.f94566a = this.f94570e & (i11 + 1);
        this.f94568c = i10 - 1;
        return j10;
    }

    public C18646y() {
        this(16);
    }
}
