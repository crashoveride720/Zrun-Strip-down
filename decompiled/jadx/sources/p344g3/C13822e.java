package p344g3;

import java.util.ArrayList;
import java.util.List;
import kg.AbstractC15400v0;
import kg.AbstractC15407z;
import p405j4.C14739e;
import p416jg.InterfaceC14884g;
import p618s2.C18339a;
import p631t2.C18598a;

/* JADX INFO: renamed from: g3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13822e implements InterfaceC13818a {

    /* JADX INFO: renamed from: b */
    public static final AbstractC15400v0<C14739e> f76787b = AbstractC15400v0.m79694d().m79698f(new InterfaceC14884g() { // from class: g3.c
        @Override // p416jg.InterfaceC14884g
        public final Object apply(Object obj) {
            return Long.valueOf(((C14739e) obj).f80354b);
        }
    }).m79695a(AbstractC15400v0.m79694d().mo79372g().m79698f(new InterfaceC14884g() { // from class: g3.d
        @Override // p416jg.InterfaceC14884g
        public final Object apply(Object obj) {
            return Long.valueOf(((C14739e) obj).f80355c);
        }
    }));

    /* JADX INFO: renamed from: a */
    public final List<C14739e> f76788a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: a */
    public AbstractC15407z<C18339a> mo73314a(long j10) {
        if (!this.f76788a.isEmpty()) {
            if (j10 >= this.f76788a.get(0).f80354b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f76788a.size(); i10++) {
                    C14739e c14739e = this.f76788a.get(i10);
                    if (j10 >= c14739e.f80354b && j10 < c14739e.f80356d) {
                        arrayList.add(c14739e);
                    }
                    if (j10 < c14739e.f80354b) {
                        break;
                    }
                }
                AbstractC15407z abstractC15407zM79728M = AbstractC15407z.m79728M(f76787b, arrayList);
                AbstractC15407z.a aVarM79731s = AbstractC15407z.m79731s();
                for (int i11 = 0; i11 < abstractC15407zM79728M.size(); i11++) {
                    aVarM79731s.m79745k(((C14739e) abstractC15407zM79728M.get(i11)).f80353a);
                }
                return aVarM79731s.m79747m();
            }
        }
        return AbstractC15407z.m79719C();
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: b */
    public long mo73315b(long j10) {
        if (this.f76788a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < this.f76788a.get(0).f80354b) {
            return -9223372036854775807L;
        }
        long jMax = this.f76788a.get(0).f80354b;
        for (int i10 = 0; i10 < this.f76788a.size(); i10++) {
            long j11 = this.f76788a.get(i10).f80354b;
            long j12 = this.f76788a.get(i10).f80356d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: c */
    public long mo73316c(long j10) {
        long jMin = -9223372036854775807L;
        for (int i10 = 0; i10 < this.f76788a.size(); i10++) {
            long j11 = this.f76788a.get(i10).f80354b;
            long j12 = this.f76788a.get(i10).f80356d;
            if (j10 < j11) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p344g3.InterfaceC13818a
    public void clear() {
        this.f76788a.clear();
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: d */
    public boolean mo73317d(C14739e c14739e, long j10) {
        C18598a.m90012a(c14739e.f80354b != -9223372036854775807L);
        C18598a.m90012a(c14739e.f80355c != -9223372036854775807L);
        boolean z10 = c14739e.f80354b <= j10 && j10 < c14739e.f80356d;
        for (int size = this.f76788a.size() - 1; size >= 0; size--) {
            if (c14739e.f80354b >= this.f76788a.get(size).f80354b) {
                this.f76788a.add(size + 1, c14739e);
                return z10;
            }
        }
        this.f76788a.add(0, c14739e);
        return z10;
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: e */
    public void mo73318e(long j10) {
        int i10 = 0;
        while (i10 < this.f76788a.size()) {
            long j11 = this.f76788a.get(i10).f80354b;
            if (j10 > j11 && j10 > this.f76788a.get(i10).f80356d) {
                this.f76788a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
