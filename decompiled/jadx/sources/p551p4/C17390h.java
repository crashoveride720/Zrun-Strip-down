package p551p4;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p405j4.InterfaceC14745k;
import p618s2.C18339a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: p4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C17390h implements InterfaceC14745k {

    /* JADX INFO: renamed from: a */
    public final C17385c f88853a;

    /* JADX INFO: renamed from: b */
    public final long[] f88854b;

    /* JADX INFO: renamed from: c */
    public final Map<String, C17389g> f88855c;

    /* JADX INFO: renamed from: d */
    public final Map<String, C17387e> f88856d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f88857e;

    public C17390h(C17385c c17385c, Map<String, C17389g> map, Map<String, C17387e> map2, Map<String, String> map3) {
        this.f88853a = c17385c;
        this.f88856d = map2;
        this.f88857e = map3;
        this.f88855c = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f88854b = c17385c.m84999j();
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: a */
    public int mo76464a(long j10) {
        int iM90411d = C18643w0.m90411d(this.f88854b, j10, false, false);
        if (iM90411d < this.f88854b.length) {
            return iM90411d;
        }
        return -1;
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: b */
    public List<C18339a> mo76465b(long j10) {
        return this.f88853a.m84997h(j10, this.f88855c, this.f88856d, this.f88857e);
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: c */
    public long mo76466c(int i10) {
        return this.f88854b[i10];
    }

    @Override // p405j4.InterfaceC14745k
    /* JADX INFO: renamed from: d */
    public int mo76467d() {
        return this.f88854b.length;
    }
}
