package p318f0;

import com.baidu.p057b.C3582i;
import p022b0.AbstractC1369g1;

/* JADX INFO: renamed from: f0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13455a extends C13460f.b {

    /* JADX INFO: renamed from: a */
    public final String f75385a;

    /* JADX INFO: renamed from: b */
    public final AbstractC1369g1 f75386b;

    public C13455a(String str, AbstractC1369g1 abstractC1369g1) {
        if (str == null) {
            C3582i.m15514a("Null cameraIdString");
            throw null;
        }
        this.f75385a = str;
        if (abstractC1369g1 != null) {
            this.f75386b = abstractC1369g1;
        } else {
            C3582i.m15514a("Null cameraConfigId");
            throw null;
        }
    }

    @Override // p318f0.C13460f.b
    /* JADX INFO: renamed from: b */
    public AbstractC1369g1 mo72008b() {
        return this.f75386b;
    }

    @Override // p318f0.C13460f.b
    /* JADX INFO: renamed from: c */
    public String mo72009c() {
        return this.f75385a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13460f.b) {
            C13460f.b bVar = (C13460f.b) obj;
            if (this.f75385a.equals(bVar.mo72009c()) && this.f75386b.equals(bVar.mo72008b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f75385a.hashCode() ^ 1000003) * 1000003) ^ this.f75386b.hashCode();
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f75385a + ", cameraConfigId=" + this.f75386b + "}";
    }
}
