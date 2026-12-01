package p616s0;

import androidx.lifecycle.LifecycleOwner;
import com.baidu.p057b.C3582i;
import p318f0.C13460f;

/* JADX INFO: renamed from: s0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18313a extends C18315c.a {

    /* JADX INFO: renamed from: a */
    public final LifecycleOwner f93518a;

    /* JADX INFO: renamed from: b */
    public final C13460f.b f93519b;

    public C18313a(LifecycleOwner lifecycleOwner, C13460f.b bVar) {
        if (lifecycleOwner == null) {
            C3582i.m15514a("Null lifecycleOwner");
            throw null;
        }
        this.f93518a = lifecycleOwner;
        if (bVar != null) {
            this.f93519b = bVar;
        } else {
            C3582i.m15514a("Null cameraId");
            throw null;
        }
    }

    @Override // p616s0.C18315c.a
    /* JADX INFO: renamed from: b */
    public C13460f.b mo88892b() {
        return this.f93519b;
    }

    @Override // p616s0.C18315c.a
    /* JADX INFO: renamed from: c */
    public LifecycleOwner mo88893c() {
        return this.f93518a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C18315c.a) {
            C18315c.a aVar = (C18315c.a) obj;
            if (this.f93518a.equals(aVar.mo88893c()) && this.f93519b.equals(aVar.mo88892b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f93518a.hashCode() ^ 1000003) * 1000003) ^ this.f93519b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f93518a + ", cameraId=" + this.f93519b + "}";
    }
}
