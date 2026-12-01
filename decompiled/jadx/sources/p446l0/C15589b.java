package p446l0;

import com.baidu.p057b.C3582i;
import java.util.List;
import p425k0.C15150n0;

/* JADX INFO: renamed from: l0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15589b extends C15605r.b {

    /* JADX INFO: renamed from: a */
    public final C15150n0 f83459a;

    /* JADX INFO: renamed from: b */
    public final C15150n0 f83460b;

    /* JADX INFO: renamed from: c */
    public final List<AbstractC15591d> f83461c;

    public C15589b(C15150n0 c15150n0, C15150n0 c15150n1, List<AbstractC15591d> list) {
        if (c15150n0 == null) {
            C3582i.m15514a("Null primarySurfaceEdge");
            throw null;
        }
        this.f83459a = c15150n0;
        if (c15150n1 == null) {
            C3582i.m15514a("Null secondarySurfaceEdge");
            throw null;
        }
        this.f83460b = c15150n1;
        if (list != null) {
            this.f83461c = list;
        } else {
            C3582i.m15514a("Null outConfigs");
            throw null;
        }
    }

    @Override // p446l0.C15605r.b
    /* JADX INFO: renamed from: a */
    public List<AbstractC15591d> mo80085a() {
        return this.f83461c;
    }

    @Override // p446l0.C15605r.b
    /* JADX INFO: renamed from: b */
    public C15150n0 mo80086b() {
        return this.f83459a;
    }

    @Override // p446l0.C15605r.b
    /* JADX INFO: renamed from: c */
    public C15150n0 mo80087c() {
        return this.f83460b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15605r.b) {
            C15605r.b bVar = (C15605r.b) obj;
            if (this.f83459a.equals(bVar.mo80086b()) && this.f83460b.equals(bVar.mo80087c()) && this.f83461c.equals(bVar.mo80085a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f83459a.hashCode() ^ 1000003) * 1000003) ^ this.f83460b.hashCode()) * 1000003) ^ this.f83461c.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.f83459a + ", secondarySurfaceEdge=" + this.f83460b + ", outConfigs=" + this.f83461c + "}";
    }
}
