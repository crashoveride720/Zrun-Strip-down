package p042c4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p631t2.C18615i0;

/* JADX INFO: renamed from: c4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2112f extends AbstractC2108b {

    /* JADX INFO: renamed from: a */
    public final List<c> f9739a;

    /* JADX INFO: renamed from: c4.f$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f9740a;

        /* JADX INFO: renamed from: b */
        public final long f9741b;

        public b(int i10, long j10) {
            this.f9740a = i10;
            this.f9741b = j10;
        }
    }

    /* JADX INFO: renamed from: c4.f$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f9742a;

        /* JADX INFO: renamed from: b */
        public final boolean f9743b;

        /* JADX INFO: renamed from: c */
        public final boolean f9744c;

        /* JADX INFO: renamed from: d */
        public final boolean f9745d;

        /* JADX INFO: renamed from: e */
        public final long f9746e;

        /* JADX INFO: renamed from: f */
        public final List<b> f9747f;

        /* JADX INFO: renamed from: g */
        public final boolean f9748g;

        /* JADX INFO: renamed from: h */
        public final long f9749h;

        /* JADX INFO: renamed from: i */
        public final int f9750i;

        /* JADX INFO: renamed from: j */
        public final int f9751j;

        /* JADX INFO: renamed from: k */
        public final int f9752k;

        public c(long j10, boolean z10, boolean z11, boolean z12, List<b> list, long j11, boolean z13, long j12, int i10, int i11, int i12) {
            this.f9742a = j10;
            this.f9743b = z10;
            this.f9744c = z11;
            this.f9745d = z12;
            this.f9747f = Collections.unmodifiableList(list);
            this.f9746e = j11;
            this.f9748g = z13;
            this.f9749h = j12;
            this.f9750i = i10;
            this.f9751j = i11;
            this.f9752k = i12;
        }

        /* JADX INFO: renamed from: b */
        public static c m9075b(C18615i0 c18615i0) {
            ArrayList arrayList;
            boolean z10;
            boolean z11;
            long j10;
            boolean z12;
            long j11;
            int i10;
            int i11;
            int iM90096L;
            boolean z13;
            long jM90098N;
            long jM90098N2 = c18615i0.m90098N();
            boolean z14 = true;
            if ((c18615i0.m90096L() & 128) == 0) {
                z14 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z14) {
                arrayList = arrayList2;
                z10 = false;
                z11 = false;
                j10 = -9223372036854775807L;
                z12 = false;
                j11 = -9223372036854775807L;
                i10 = 0;
                i11 = 0;
                iM90096L = 0;
            } else {
                int iM90096L2 = c18615i0.m90096L();
                boolean z15 = (iM90096L2 & 128) != 0;
                boolean z16 = (iM90096L2 & 64) != 0 ? z14 : false;
                boolean z17 = (iM90096L2 & 32) != 0 ? z14 : false;
                long jM90098N3 = z16 ? c18615i0.m90098N() : -9223372036854775807L;
                if (!z16) {
                    int iM90096L3 = c18615i0.m90096L();
                    ArrayList arrayList3 = new ArrayList(iM90096L3);
                    int i12 = 0;
                    while (i12 < iM90096L3) {
                        arrayList3.add(new b(c18615i0.m90096L(), c18615i0.m90098N()));
                        i12++;
                        iM90096L3 = iM90096L3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z17) {
                    long jM90096L = c18615i0.m90096L();
                    boolean z18 = (128 & jM90096L) != 0;
                    jM90098N = ((((jM90096L & 1) << 32) | c18615i0.m90098N()) * 1000) / 90;
                    z13 = z18;
                } else {
                    z13 = false;
                    jM90098N = -9223372036854775807L;
                }
                int iM90104T = c18615i0.m90104T();
                int iM90096L4 = c18615i0.m90096L();
                boolean z19 = z15;
                z12 = z13;
                z10 = z19;
                iM90096L = c18615i0.m90096L();
                long j12 = jM90098N3;
                i10 = iM90104T;
                i11 = iM90096L4;
                long j13 = jM90098N;
                arrayList = arrayList2;
                z11 = z16;
                j10 = j12;
                j11 = j13;
            }
            return new c(jM90098N2, z14, z10, z11, arrayList, j10, z12, j11, i10, i11, iM90096L);
        }
    }

    public C2112f(List<c> list) {
        this.f9739a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: b */
    public static C2112f m9073b(C18615i0 c18615i0) {
        int iM90096L = c18615i0.m90096L();
        ArrayList arrayList = new ArrayList(iM90096L);
        for (int i10 = 0; i10 < iM90096L; i10++) {
            arrayList.add(c.m9075b(c18615i0));
        }
        return new C2112f(arrayList);
    }
}
