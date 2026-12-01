package p580qg;

import p490n6.C16412h0;
import p732xg.C20164a;
import p732xg.C20165b;

/* JADX INFO: renamed from: qg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C17668c {

    /* JADX INFO: renamed from: a */
    public final AbstractC17667b f90285a;

    /* JADX INFO: renamed from: b */
    public C20165b f90286b;

    public C17668c(AbstractC17667b abstractC17667b) {
        if (abstractC17667b != null) {
            this.f90285a = abstractC17667b;
        } else {
            C16412h0.m82600a("Binarizer must be non-null.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public C20165b m86229a() throws C17678m {
        if (this.f90286b == null) {
            this.f90286b = this.f90285a.mo86224b();
        }
        return this.f90286b;
    }

    /* JADX INFO: renamed from: b */
    public C20164a m86230b(int i10, C20164a c20164a) throws C17678m {
        return this.f90285a.mo86225c(i10, c20164a);
    }

    /* JADX INFO: renamed from: c */
    public int m86231c() {
        return this.f90285a.m86226d();
    }

    /* JADX INFO: renamed from: d */
    public int m86232d() {
        return this.f90285a.m86228f();
    }

    /* JADX INFO: renamed from: e */
    public boolean m86233e() {
        return this.f90285a.m86227e().mo86244f();
    }

    /* JADX INFO: renamed from: f */
    public C17668c m86234f() {
        return new C17668c(this.f90285a.mo86223a(this.f90285a.m86227e().mo86245g()));
    }

    public String toString() {
        try {
            return m86229a().toString();
        } catch (C17678m unused) {
            return "";
        }
    }
}
