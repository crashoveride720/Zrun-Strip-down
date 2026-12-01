package androidx.recyclerview.widget;

import p490n6.C16412h0;
import p630t1.C18592f;
import p630t1.InterfaceC18591e;
import p743y0.C20371i;
import p743y0.C20374l;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C1160e0 {

    /* JADX INFO: renamed from: a */
    public final C20374l<RecyclerView.AbstractC1122d0, a> f5263a = new C20374l<>();

    /* JADX INFO: renamed from: b */
    public final C20371i<RecyclerView.AbstractC1122d0> f5264b = new C20371i<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e0$a */
    public static class a {

        /* JADX INFO: renamed from: d */
        public static InterfaceC18591e<a> f5265d = new C18592f(20);

        /* JADX INFO: renamed from: a */
        public int f5266a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC1131m.c f5267b;

        /* JADX INFO: renamed from: c */
        public RecyclerView.AbstractC1131m.c f5268c;

        /* JADX INFO: renamed from: a */
        public static void m6213a() {
            while (f5265d.mo75879b() != null) {
            }
        }

        /* JADX INFO: renamed from: b */
        public static a m6214b() {
            a aVarMo75879b = f5265d.mo75879b();
            return aVarMo75879b == null ? new a() : aVarMo75879b;
        }

        /* JADX INFO: renamed from: c */
        public static void m6215c(a aVar) {
            aVar.f5266a = 0;
            aVar.f5267b = null;
            aVar.f5268c = null;
            f5265d.mo75878a(aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5880a(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2);

        /* JADX INFO: renamed from: b */
        void mo5881b(RecyclerView.AbstractC1122d0 abstractC1122d0);

        /* JADX INFO: renamed from: c */
        void mo5882c(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2);

        /* JADX INFO: renamed from: d */
        void mo5883d(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar, RecyclerView.AbstractC1131m.c cVar2);
    }

    /* JADX INFO: renamed from: a */
    public void m6196a(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar) {
        a aVarM6214b = this.f5263a.get(abstractC1122d0);
        if (aVarM6214b == null) {
            aVarM6214b = a.m6214b();
            this.f5263a.put(abstractC1122d0, aVarM6214b);
        }
        aVarM6214b.f5266a |= 2;
        aVarM6214b.f5267b = cVar;
    }

    /* JADX INFO: renamed from: b */
    public void m6197b(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        a aVarM6214b = this.f5263a.get(abstractC1122d0);
        if (aVarM6214b == null) {
            aVarM6214b = a.m6214b();
            this.f5263a.put(abstractC1122d0, aVarM6214b);
        }
        aVarM6214b.f5266a |= 1;
    }

    /* JADX INFO: renamed from: c */
    public void m6198c(long j10, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        this.f5264b.m96028i(j10, abstractC1122d0);
    }

    /* JADX INFO: renamed from: d */
    public void m6199d(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar) {
        a aVarM6214b = this.f5263a.get(abstractC1122d0);
        if (aVarM6214b == null) {
            aVarM6214b = a.m6214b();
            this.f5263a.put(abstractC1122d0, aVarM6214b);
        }
        aVarM6214b.f5268c = cVar;
        aVarM6214b.f5266a |= 8;
    }

    /* JADX INFO: renamed from: e */
    public void m6200e(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1131m.c cVar) {
        a aVarM6214b = this.f5263a.get(abstractC1122d0);
        if (aVarM6214b == null) {
            aVarM6214b = a.m6214b();
            this.f5263a.put(abstractC1122d0, aVarM6214b);
        }
        aVarM6214b.f5267b = cVar;
        aVarM6214b.f5266a |= 4;
    }

    /* JADX INFO: renamed from: f */
    public void m6201f() {
        this.f5263a.clear();
        this.f5264b.m96021a();
    }

    /* JADX INFO: renamed from: g */
    public RecyclerView.AbstractC1122d0 m6202g(long j10) {
        return this.f5264b.m96024d(j10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m6203h(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        a aVar = this.f5263a.get(abstractC1122d0);
        return (aVar == null || (aVar.f5266a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m6204i(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        a aVar = this.f5263a.get(abstractC1122d0);
        return (aVar == null || (aVar.f5266a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public void m6205j() {
        a.m6213a();
    }

    /* JADX INFO: renamed from: k */
    public void m6206k(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        m6211p(abstractC1122d0);
    }

    /* JADX INFO: renamed from: l */
    public final RecyclerView.AbstractC1131m.c m6207l(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        a aVarM96047l;
        RecyclerView.AbstractC1131m.c cVar;
        int iM96044d = this.f5263a.m96044d(abstractC1122d0);
        if (iM96044d >= 0 && (aVarM96047l = this.f5263a.m96047l(iM96044d)) != null) {
            int i11 = aVarM96047l.f5266a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVarM96047l.f5266a = i12;
                if (i10 == 4) {
                    cVar = aVarM96047l.f5267b;
                } else {
                    if (i10 != 8) {
                        C16412h0.m82600a("Must provide flag PRE or POST");
                        return null;
                    }
                    cVar = aVarM96047l.f5268c;
                }
                if ((i12 & 12) == 0) {
                    this.f5263a.mo74628j(iM96044d);
                    a.m6215c(aVarM96047l);
                }
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public RecyclerView.AbstractC1131m.c m6208m(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        return m6207l(abstractC1122d0, 8);
    }

    /* JADX INFO: renamed from: n */
    public RecyclerView.AbstractC1131m.c m6209n(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        return m6207l(abstractC1122d0, 4);
    }

    /* JADX INFO: renamed from: o */
    public void m6210o(b bVar) {
        for (int size = this.f5263a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC1122d0 abstractC1122d0M96046f = this.f5263a.m96046f(size);
            a aVarMo74628j = this.f5263a.mo74628j(size);
            int i10 = aVarMo74628j.f5266a;
            if ((i10 & 3) == 3) {
                bVar.mo5881b(abstractC1122d0M96046f);
            } else if ((i10 & 1) != 0) {
                RecyclerView.AbstractC1131m.c cVar = aVarMo74628j.f5267b;
                if (cVar == null) {
                    bVar.mo5881b(abstractC1122d0M96046f);
                } else {
                    bVar.mo5882c(abstractC1122d0M96046f, cVar, aVarMo74628j.f5268c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.mo5880a(abstractC1122d0M96046f, aVarMo74628j.f5267b, aVarMo74628j.f5268c);
            } else if ((i10 & 12) == 12) {
                bVar.mo5883d(abstractC1122d0M96046f, aVarMo74628j.f5267b, aVarMo74628j.f5268c);
            } else if ((i10 & 4) != 0) {
                bVar.mo5882c(abstractC1122d0M96046f, aVarMo74628j.f5267b, null);
            } else if ((i10 & 8) != 0) {
                bVar.mo5880a(abstractC1122d0M96046f, aVarMo74628j.f5267b, aVarMo74628j.f5268c);
            }
            a.m6215c(aVarMo74628j);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m6211p(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        a aVar = this.f5263a.get(abstractC1122d0);
        if (aVar == null) {
            return;
        }
        aVar.f5266a &= -2;
    }

    /* JADX INFO: renamed from: q */
    public void m6212q(RecyclerView.AbstractC1122d0 abstractC1122d0) {
        for (int iM96031l = this.f5264b.m96031l() - 1; iM96031l >= 0; iM96031l--) {
            if (abstractC1122d0 == this.f5264b.m96032m(iM96031l)) {
                this.f5264b.m96030k(iM96031l);
                break;
            }
        }
        a aVarRemove = this.f5263a.remove(abstractC1122d0);
        if (aVarRemove != null) {
            a.m6215c(aVarRemove);
        }
    }
}
