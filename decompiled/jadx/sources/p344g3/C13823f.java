package p344g3;

import java.util.ArrayList;
import kg.AbstractC15407z;
import kg.C15369i0;
import p405j4.C14739e;
import p618s2.C18339a;
import p631t2.C18598a;

/* JADX INFO: renamed from: g3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13823f implements InterfaceC13818a {

    /* JADX INFO: renamed from: a */
    public final ArrayList<C14739e> f76789a = new ArrayList<>();

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: a */
    public AbstractC15407z<C18339a> mo73314a(long j10) {
        int iM73322f = m73322f(j10);
        if (iM73322f == 0) {
            return AbstractC15407z.m79719C();
        }
        C14739e c14739e = this.f76789a.get(iM73322f - 1);
        long j11 = c14739e.f80356d;
        return (j11 == -9223372036854775807L || j10 < j11) ? c14739e.f80353a : AbstractC15407z.m79719C();
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: b */
    public long mo73315b(long j10) {
        if (this.f76789a.isEmpty() || j10 < this.f76789a.get(0).f80354b) {
            return -9223372036854775807L;
        }
        int i10 = 1;
        while (true) {
            int size = this.f76789a.size();
            ArrayList<C14739e> arrayList = this.f76789a;
            if (i10 >= size) {
                C14739e c14739e = (C14739e) C15369i0.m79513f(arrayList);
                long j11 = c14739e.f80356d;
                return (j11 == -9223372036854775807L || j10 < j11) ? c14739e.f80354b : j11;
            }
            long j12 = arrayList.get(i10).f80354b;
            if (j10 == j12) {
                return j12;
            }
            if (j10 < j12) {
                C14739e c14739e2 = this.f76789a.get(i10 - 1);
                long j13 = c14739e2.f80356d;
                return (j13 == -9223372036854775807L || j13 > j10) ? c14739e2.f80354b : j13;
            }
            i10++;
        }
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: c */
    public long mo73316c(long j10) {
        if (this.f76789a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < this.f76789a.get(0).f80354b) {
            return this.f76789a.get(0).f80354b;
        }
        int i10 = 1;
        while (true) {
            int size = this.f76789a.size();
            ArrayList<C14739e> arrayList = this.f76789a;
            if (i10 >= size) {
                long j11 = ((C14739e) C15369i0.m79513f(arrayList)).f80356d;
                if (j11 == -9223372036854775807L || j10 >= j11) {
                    return Long.MIN_VALUE;
                }
                return j11;
            }
            C14739e c14739e = arrayList.get(i10);
            if (j10 < c14739e.f80354b) {
                long j12 = this.f76789a.get(i10 - 1).f80356d;
                return (j12 == -9223372036854775807L || j12 <= j10 || j12 >= c14739e.f80354b) ? c14739e.f80354b : j12;
            }
            i10++;
        }
    }

    @Override // p344g3.InterfaceC13818a
    public void clear() {
        this.f76789a.clear();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: d */
    public boolean mo73317d(C14739e c14739e, long j10) {
        boolean z10;
        C18598a.m90012a(c14739e.f80354b != -9223372036854775807L);
        if (c14739e.f80354b <= j10) {
            long j11 = c14739e.f80356d;
            if (j11 == -9223372036854775807L || j10 < j11) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        for (int size = this.f76789a.size() - 1; size >= 0; size--) {
            long j12 = c14739e.f80354b;
            long j13 = this.f76789a.get(size).f80354b;
            ArrayList<C14739e> arrayList = this.f76789a;
            if (j12 >= j13) {
                arrayList.add(size + 1, c14739e);
                return z10;
            }
            if (arrayList.get(size).f80354b <= j10) {
                z10 = false;
            }
        }
        this.f76789a.add(0, c14739e);
        return z10;
    }

    @Override // p344g3.InterfaceC13818a
    /* JADX INFO: renamed from: e */
    public void mo73318e(long j10) {
        int iM73322f = m73322f(j10);
        if (iM73322f == 0) {
            return;
        }
        long j11 = this.f76789a.get(iM73322f - 1).f80356d;
        if (j11 == -9223372036854775807L || j11 >= j10) {
            iM73322f--;
        }
        this.f76789a.subList(0, iM73322f).clear();
    }

    /* JADX INFO: renamed from: f */
    public final int m73322f(long j10) {
        int i10 = 0;
        while (true) {
            int size = this.f76789a.size();
            ArrayList<C14739e> arrayList = this.f76789a;
            if (i10 >= size) {
                return arrayList.size();
            }
            if (j10 < arrayList.get(i10).f80354b) {
                return i10;
            }
            i10++;
        }
    }
}
