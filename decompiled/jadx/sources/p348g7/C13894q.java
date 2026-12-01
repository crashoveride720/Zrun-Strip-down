package p348g7;

/* JADX INFO: renamed from: g7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13894q {
    /* JADX INFO: renamed from: a */
    public static long m73675a(int i10, int i11) {
        return m73676b((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: renamed from: b */
    public static long m73676b(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: c */
    public static final int m73677c(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: d */
    public static final int m73678d(long j10) {
        return (int) (j10 & 4294967295L);
    }
}
