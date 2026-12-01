package p648u3;

import java.util.List;
import p026b4.C1514a;

/* JADX INFO: renamed from: u3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18955c {

    /* JADX INFO: renamed from: a */
    public final long f96350a;

    /* JADX INFO: renamed from: b */
    public final List<a> f96351b;

    /* JADX INFO: renamed from: u3.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f96352a;

        /* JADX INFO: renamed from: b */
        public final String f96353b;

        /* JADX INFO: renamed from: c */
        public final long f96354c;

        /* JADX INFO: renamed from: d */
        public final long f96355d;

        public a(String str, String str2, long j10, long j11) {
            this.f96352a = str;
            this.f96353b = str2;
            this.f96354c = j10;
            this.f96355d = j11;
        }
    }

    public C18955c(long j10, List<a> list) {
        this.f96350a = j10;
        this.f96351b = list;
    }

    /* JADX INFO: renamed from: a */
    public C1514a m92137a(long j10) {
        long j11;
        if (this.f96351b.size() < 2) {
            return null;
        }
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        boolean z10 = false;
        for (int size = this.f96351b.size() - 1; size >= 0; size--) {
            a aVar = this.f96351b.get(size);
            boolean zEquals = "video/mp4".equals(aVar.f96352a) | z10;
            if (size == 0) {
                j12 -= aVar.f96355d;
                j11 = 0;
            } else {
                j11 = j12 - aVar.f96354c;
            }
            long j17 = j11;
            long j18 = j12;
            j12 = j17;
            if (!zEquals || j12 == j18) {
                z10 = zEquals;
            } else {
                j16 = j18 - j12;
                j15 = j12;
                z10 = false;
            }
            if (size == 0) {
                j13 = j12;
                j14 = j18;
            }
        }
        if (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) {
            return null;
        }
        return new C1514a(j13, j14, this.f96350a, j15, j16);
    }
}
