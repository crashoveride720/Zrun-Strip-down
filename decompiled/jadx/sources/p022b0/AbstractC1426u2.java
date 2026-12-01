package p022b0;

import android.util.Size;
import p401j0.C14713d;

/* JADX INFO: renamed from: b0.u2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1426u2 {

    /* JADX INFO: renamed from: b0.u2$a */
    public enum a {
        VGA(0),
        s720p(1),
        PREVIEW(2),
        s1440p(3),
        RECORD(4),
        MAXIMUM(5),
        ULTRA_MAXIMUM(6),
        NOT_SUPPORT(7);


        /* JADX INFO: renamed from: a */
        public final int f6575a;

        a(int i10) {
            this.f6575a = i10;
        }

        /* JADX INFO: renamed from: b */
        public int m7602b() {
            return this.f6575a;
        }
    }

    /* JADX INFO: renamed from: b0.u2$b */
    public enum b {
        PRIV,
        YUV,
        JPEG,
        JPEG_R,
        RAW
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1426u2 m7596a(b bVar, a aVar) {
        return new C1383k(bVar, aVar, 0L);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1426u2 m7597b(b bVar, a aVar, long j10) {
        return new C1383k(bVar, aVar, j10);
    }

    /* JADX INFO: renamed from: e */
    public static b m7598e(int i10) {
        if (i10 == 35) {
            return b.YUV;
        }
        if (i10 == 256) {
            return b.JPEG;
        }
        if (i10 == 4101) {
            return b.JPEG_R;
        }
        return i10 == 32 ? b.RAW : b.PRIV;
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC1426u2 m7599h(int i10, int i11, Size size, AbstractC1430v2 abstractC1430v2) {
        b bVarM7598e = m7598e(i11);
        a aVar = a.NOT_SUPPORT;
        int iM76416b = C14713d.m76416b(size);
        if (i10 == 1) {
            if (iM76416b <= C14713d.m76416b(abstractC1430v2.m7610i(i11))) {
                aVar = a.s720p;
            } else if (iM76416b <= C14713d.m76416b(abstractC1430v2.m7609g(i11))) {
                aVar = a.s1440p;
            }
        } else if (iM76416b <= C14713d.m76416b(abstractC1430v2.mo7394b())) {
            aVar = a.VGA;
        } else if (iM76416b <= C14713d.m76416b(abstractC1430v2.mo7396e())) {
            aVar = a.PREVIEW;
        } else if (iM76416b <= C14713d.m76416b(abstractC1430v2.mo7397f())) {
            aVar = a.RECORD;
        } else if (iM76416b <= C14713d.m76416b(abstractC1430v2.m7608c(i11))) {
            aVar = a.MAXIMUM;
        } else {
            Size sizeM7611k = abstractC1430v2.m7611k(i11);
            if (sizeM7611k != null && iM76416b <= C14713d.m76416b(sizeM7611k)) {
                aVar = a.ULTRA_MAXIMUM;
            }
        }
        return m7596a(bVarM7598e, aVar);
    }

    /* JADX INFO: renamed from: c */
    public abstract a mo7376c();

    /* JADX INFO: renamed from: d */
    public abstract b mo7377d();

    /* JADX INFO: renamed from: f */
    public abstract long mo7378f();

    /* JADX INFO: renamed from: g */
    public final boolean m7600g(AbstractC1426u2 abstractC1426u2) {
        return abstractC1426u2.mo7376c().m7602b() <= mo7376c().m7602b() && abstractC1426u2.mo7377d() == mo7377d();
    }
}
