package p038c0;

import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: renamed from: c0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C2077k {

    /* JADX INFO: renamed from: a */
    public final long f9552a;

    /* JADX INFO: renamed from: b */
    public final long f9553b;

    public C2077k(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }

    /* JADX INFO: renamed from: a */
    public long m8924a() {
        return this.f9553b;
    }

    /* JADX INFO: renamed from: b */
    public long m8925b() {
        return this.f9552a;
    }

    public String toString() {
        return this.f9552a + WatchConstant.FAT_FS_ROOT + this.f9553b;
    }

    public C2077k(long j10, long j11) {
        this.f9552a = j10;
        this.f9553b = j11;
    }
}
