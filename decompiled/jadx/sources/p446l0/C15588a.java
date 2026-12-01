package p446l0;

import com.baidu.p057b.C3582i;
import p469m0.AbstractC15844f;

/* JADX INFO: renamed from: l0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15588a extends AbstractC15591d {

    /* JADX INFO: renamed from: a */
    public final AbstractC15844f f83457a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15844f f83458b;

    public C15588a(AbstractC15844f abstractC15844f, AbstractC15844f abstractC15844f2) {
        if (abstractC15844f == null) {
            C3582i.m15514a("Null primaryOutConfig");
            throw null;
        }
        this.f83457a = abstractC15844f;
        if (abstractC15844f2 != null) {
            this.f83458b = abstractC15844f2;
        } else {
            C3582i.m15514a("Null secondaryOutConfig");
            throw null;
        }
    }

    @Override // p446l0.AbstractC15591d
    /* JADX INFO: renamed from: a */
    public AbstractC15844f mo80083a() {
        return this.f83457a;
    }

    @Override // p446l0.AbstractC15591d
    /* JADX INFO: renamed from: b */
    public AbstractC15844f mo80084b() {
        return this.f83458b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15591d) {
            AbstractC15591d abstractC15591d = (AbstractC15591d) obj;
            if (this.f83457a.equals(abstractC15591d.mo80083a()) && this.f83458b.equals(abstractC15591d.mo80084b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f83457a.hashCode() ^ 1000003) * 1000003) ^ this.f83458b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f83457a + ", secondaryOutConfig=" + this.f83458b + "}";
    }
}
