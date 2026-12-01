package p631t2;

import com.baidu.p057b.p059b.C3541g;
import java.util.Arrays;

/* JADX INFO: renamed from: t2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C18644x {

    /* JADX INFO: renamed from: a */
    public int f94564a;

    /* JADX INFO: renamed from: b */
    public long[] f94565b;

    public C18644x(int i10) {
        this.f94565b = new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public void m90462a(long j10) {
        int i10 = this.f94564a;
        long[] jArr = this.f94565b;
        if (i10 == jArr.length) {
            this.f94565b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f94565b;
        int i11 = this.f94564a;
        this.f94564a = i11 + 1;
        jArr2[i11] = j10;
    }

    /* JADX INFO: renamed from: b */
    public void m90463b(long[] jArr) {
        int length = this.f94564a + jArr.length;
        long[] jArr2 = this.f94565b;
        if (length > jArr2.length) {
            this.f94565b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f94565b, this.f94564a, jArr.length);
        this.f94564a = length;
    }

    /* JADX INFO: renamed from: c */
    public long m90464c(int i10) {
        if (i10 >= 0 && i10 < this.f94564a) {
            return this.f94565b[i10];
        }
        C3541g.m15357a("Invalid index ", i10, ", size is ", this.f94564a);
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public int m90465d() {
        return this.f94564a;
    }

    public C18644x() {
        this(32);
    }
}
