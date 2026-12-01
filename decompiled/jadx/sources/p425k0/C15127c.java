package p425k0;

import com.baidu.p057b.C3582i;
import java.util.List;
import p469m0.AbstractC15844f;

/* JADX INFO: renamed from: k0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15127c extends C15166v0.b {

    /* JADX INFO: renamed from: a */
    public final C15150n0 f81807a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC15844f> f81808b;

    public C15127c(C15150n0 c15150n0, List<AbstractC15844f> list) {
        if (c15150n0 == null) {
            C3582i.m15514a("Null surfaceEdge");
            throw null;
        }
        this.f81807a = c15150n0;
        if (list != null) {
            this.f81808b = list;
        } else {
            C3582i.m15514a("Null outConfigs");
            throw null;
        }
    }

    @Override // p425k0.C15166v0.b
    /* JADX INFO: renamed from: a */
    public List<AbstractC15844f> mo78214a() {
        return this.f81808b;
    }

    @Override // p425k0.C15166v0.b
    /* JADX INFO: renamed from: b */
    public C15150n0 mo78215b() {
        return this.f81807a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C15166v0.b) {
            C15166v0.b bVar = (C15166v0.b) obj;
            if (this.f81807a.equals(bVar.mo78215b()) && this.f81808b.equals(bVar.mo78214a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f81807a.hashCode() ^ 1000003) * 1000003) ^ this.f81808b.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.f81807a + ", outConfigs=" + this.f81808b + "}";
    }
}
