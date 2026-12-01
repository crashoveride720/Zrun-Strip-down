package p405j4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15400v0;
import kg.AbstractC15407z;
import kg.C15369i0;
import p416jg.InterfaceC14884g;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: j4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C14741g implements InterfaceC14745k {

    /* JADX INFO: renamed from: c */
    public static final AbstractC15400v0<C14739e> f80357c = AbstractC15400v0.m79694d().m79698f(new InterfaceC14884g() { // from class: j4.f
        @Override // p416jg.InterfaceC14884g
        public final Object apply(Object obj) {
            return Long.valueOf(C14741g.m76463g(((C14739e) obj).f80354b));
        }
    });

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<AbstractC15407z<C18339a>> f80358a;

    /* JADX INFO: renamed from: b */
    public final long[] f80359b;

    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    public C14741g(List<C14739e> list) {
        if (list.size() == 1) {
            C14739e c14739e = (C14739e) C15369i0.m79515h(list);
            long jM76463g = m76463g(c14739e.f80354b);
            long j10 = c14739e.f80355c;
            AbstractC15407z<C18339a> abstractC15407z = c14739e.f80353a;
            if (j10 == -9223372036854775807L) {
                this.f80358a = AbstractC15407z.m79720D(abstractC15407z);
                this.f80359b = new long[]{jM76463g};
                return;
            } else {
                this.f80358a = AbstractC15407z.m79721E(abstractC15407z, AbstractC15407z.m79719C());
                this.f80359b = new long[]{jM76463g, c14739e.f80355c + jM76463g};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f80359b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC15407z abstractC15407zM79728M = AbstractC15407z.m79728M(f80357c, list);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC15407zM79728M.size(); i11++) {
            C14739e c14739e2 = (C14739e) abstractC15407zM79728M.get(i11);
            long jM76463g2 = m76463g(c14739e2.f80354b);
            long j11 = c14739e2.f80355c + jM76463g2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j12 = this.f80359b[i12];
                if (j12 < jM76463g2) {
                    this.f80359b[i10] = jM76463g2;
                    arrayList.add(c14739e2.f80353a);
                    i10++;
                } else if (j12 == jM76463g2 && ((AbstractC15407z) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, c14739e2.f80353a);
                } else {
                    C18642w.m90344i("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f80359b[i12] = jM76463g2;
                    arrayList.set(i12, c14739e2.f80353a);
                }
            } else {
                this.f80359b[i10] = jM76463g2;
                arrayList.add(c14739e2.f80353a);
                i10++;
            }
            if (c14739e2.f80355c != -9223372036854775807L) {
                this.f80359b[i10] = j11;
                arrayList.add(AbstractC15407z.m79719C());
                i10++;
            }
        }
        this.f80358a = AbstractC15407z.m79735w(arrayList);
    }

    /* JADX INFO: renamed from: g */
    public static long m76463g(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: a */
    public int mo76464a(long j10) {
        int iM90411d = C18643w0.m90411d(this.f80359b, j10, false, false);
        if (iM90411d < this.f80358a.size()) {
            return iM90411d;
        }
        return -1;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: c */
    public long mo76466c(int i10) {
        C18598a.m90012a(i10 < this.f80358a.size());
        return this.f80359b[i10];
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: d */
    public int mo76467d() {
        return this.f80358a.size();
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC15407z<C18339a> mo76465b(long j10) {
        int iM90420g = C18643w0.m90420g(this.f80359b, j10, true, false);
        return iM90420g == -1 ? AbstractC15407z.m79719C() : this.f80358a.get(iM90420g);
    }
}
