package p042c4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p631t2.C18615i0;
import p631t2.C18627o0;

/* JADX INFO: renamed from: c4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2110d extends AbstractC2108b {

    /* JADX INFO: renamed from: a */
    public final long f9723a;

    /* JADX INFO: renamed from: b */
    public final boolean f9724b;

    /* JADX INFO: renamed from: c */
    public final boolean f9725c;

    /* JADX INFO: renamed from: d */
    public final boolean f9726d;

    /* JADX INFO: renamed from: e */
    public final boolean f9727e;

    /* JADX INFO: renamed from: f */
    public final long f9728f;

    /* JADX INFO: renamed from: g */
    public final long f9729g;

    /* JADX INFO: renamed from: h */
    public final List<b> f9730h;

    /* JADX INFO: renamed from: i */
    public final boolean f9731i;

    /* JADX INFO: renamed from: j */
    public final long f9732j;

    /* JADX INFO: renamed from: k */
    public final int f9733k;

    /* JADX INFO: renamed from: l */
    public final int f9734l;

    /* JADX INFO: renamed from: m */
    public final int f9735m;

    /* JADX INFO: renamed from: c4.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f9736a;

        /* JADX INFO: renamed from: b */
        public final long f9737b;

        /* JADX INFO: renamed from: c */
        public final long f9738c;

        public b(int i10, long j10, long j11) {
            this.f9736a = i10;
            this.f9737b = j10;
            this.f9738c = j11;
        }
    }

    public C2110d(long j10, boolean z10, boolean z11, boolean z12, boolean z13, long j11, long j12, List<b> list, boolean z14, long j13, int i10, int i11, int i12) {
        this.f9723a = j10;
        this.f9724b = z10;
        this.f9725c = z11;
        this.f9726d = z12;
        this.f9727e = z13;
        this.f9728f = j11;
        this.f9729g = j12;
        this.f9730h = Collections.unmodifiableList(list);
        this.f9731i = z14;
        this.f9732j = j13;
        this.f9733k = i10;
        this.f9734l = i11;
        this.f9735m = i12;
    }

    /* JADX INFO: renamed from: b */
    public static C2110d m9072b(C18615i0 c18615i0, long j10, C18627o0 c18627o0) {
        List list;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int iM90096L;
        int iM90096L2;
        boolean z14;
        long jM90098N = c18615i0.m90098N();
        boolean z15 = (c18615i0.m90096L() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM90098N2 = -9223372036854775807L;
        if (z15) {
            list = list2;
            j11 = -9223372036854775807L;
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
            i10 = 0;
            iM90096L = 0;
            iM90096L2 = 0;
        } else {
            int iM90096L3 = c18615i0.m90096L();
            boolean z16 = (iM90096L3 & 128) != 0;
            boolean z17 = (iM90096L3 & 64) != 0;
            boolean z18 = (iM90096L3 & 32) != 0;
            boolean z19 = (iM90096L3 & 16) != 0;
            long jM9077c = (!z17 || z19) ? -9223372036854775807L : C2113g.m9077c(c18615i0, j10);
            if (!z17) {
                int iM90096L4 = c18615i0.m90096L();
                ArrayList arrayList = new ArrayList(iM90096L4);
                int i11 = 0;
                while (i11 < iM90096L4) {
                    int iM90096L5 = c18615i0.m90096L();
                    long jM9077c2 = !z19 ? C2113g.m9077c(c18615i0, j10) : -9223372036854775807L;
                    arrayList.add(new b(iM90096L5, jM9077c2, c18627o0.m90226b(jM9077c2)));
                    i11++;
                    iM90096L4 = iM90096L4;
                }
                list2 = arrayList;
            }
            if (z18) {
                long jM90096L = c18615i0.m90096L();
                boolean z20 = (128 & jM90096L) != 0;
                jM90098N2 = ((((jM90096L & 1) << 32) | c18615i0.m90098N()) * 1000) / 90;
                z14 = z20;
            } else {
                z14 = false;
            }
            int iM90104T = c18615i0.m90104T();
            long j12 = jM9077c;
            j11 = jM90098N2;
            jM90098N2 = j12;
            iM90096L = c18615i0.m90096L();
            iM90096L2 = c18615i0.m90096L();
            i10 = iM90104T;
            z13 = z14;
            z10 = z16;
            z11 = z17;
            list = list2;
            z12 = z19;
        }
        return new C2110d(jM90098N, z15, z10, z11, z12, jM90098N2, c18627o0.m90226b(jM90098N2), list, z13, j11, i10, iM90096L, iM90096L2);
    }

    @Override // p042c4.AbstractC2108b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f9728f + ", programSplicePlaybackPositionUs= " + this.f9729g + " }";
    }
}
