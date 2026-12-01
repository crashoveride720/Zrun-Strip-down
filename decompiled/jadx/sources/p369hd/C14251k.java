package p369hd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p456ld.C15678a;
import p456ld.C15703m0;
import p755yc.C20609b;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: hd.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C14251k implements InterfaceC20613f {

    /* JADX INFO: renamed from: a */
    public final List<C14245e> f78757a;

    /* JADX INFO: renamed from: b */
    public final long[] f78758b;

    /* JADX INFO: renamed from: c */
    public final long[] f78759c;

    public C14251k(List<C14245e> list) {
        this.f78757a = Collections.unmodifiableList(new ArrayList(list));
        this.f78758b = new long[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            C14245e c14245e = list.get(i10);
            int i11 = i10 * 2;
            long[] jArr = this.f78758b;
            jArr[i11] = c14245e.f78728b;
            jArr[i11 + 1] = c14245e.f78729c;
        }
        long[] jArr2 = this.f78758b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f78759c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: a */
    public int mo841a(long j10) {
        int iM80624e = C15703m0.m80624e(this.f78759c, j10, false, false);
        if (iM80624e < this.f78759c.length) {
            return iM80624e;
        }
        return -1;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: b */
    public List<C20609b> mo842b(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < this.f78757a.size(); i10++) {
            long[] jArr = this.f78758b;
            int i11 = i10 * 2;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                C14245e c14245e = this.f78757a.get(i10);
                C20609b c20609b = c14245e.f78727a;
                if (c20609b.f101394e == -3.4028235E38f) {
                    arrayList2.add(c14245e);
                } else {
                    arrayList.add(c20609b);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: hd.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((C14245e) obj).f78728b, ((C14245e) obj2).f78728b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            arrayList.add(((C14245e) arrayList2.get(i12)).f78727a.m97159b().m97167h((-1) - i12, 1).m97160a());
        }
        return arrayList;
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: c */
    public long mo843c(int i10) {
        C15678a.m80389a(i10 >= 0);
        C15678a.m80389a(i10 < this.f78759c.length);
        return this.f78759c[i10];
    }

    @Override // p755yc.InterfaceC20613f
    /* JADX INFO: renamed from: d */
    public int mo844d() {
        return this.f78759c.length;
    }
}
