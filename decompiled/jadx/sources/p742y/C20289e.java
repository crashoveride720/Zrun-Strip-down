package p742y;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: y.e */
/* JADX INFO: loaded from: classes.dex */
public final class C20289e extends AbstractC20348v {

    /* JADX INFO: renamed from: a */
    public final AbstractC20348v.b f100113a;

    /* JADX INFO: renamed from: b */
    public final AbstractC20348v.a f100114b;

    public C20289e(AbstractC20348v.b bVar, AbstractC20348v.a aVar) {
        if (bVar == null) {
            C3582i.m15514a("Null type");
            throw null;
        }
        this.f100113a = bVar;
        this.f100114b = aVar;
    }

    @Override // p742y.AbstractC20348v
    /* JADX INFO: renamed from: c */
    public AbstractC20348v.a mo95760c() {
        return this.f100114b;
    }

    @Override // p742y.AbstractC20348v
    /* JADX INFO: renamed from: d */
    public AbstractC20348v.b mo95761d() {
        return this.f100113a;
    }

    public boolean equals(Object obj) {
        AbstractC20348v.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20348v) {
            AbstractC20348v abstractC20348v = (AbstractC20348v) obj;
            if (this.f100113a.equals(abstractC20348v.mo95761d()) && ((aVar = this.f100114b) != null ? aVar.equals(abstractC20348v.mo95760c()) : abstractC20348v.mo95760c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f100113a.hashCode() ^ 1000003) * 1000003;
        AbstractC20348v.a aVar = this.f100114b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f100113a + ", error=" + this.f100114b + "}";
    }
}
