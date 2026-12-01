package p469m0;

import android.graphics.Rect;
import android.util.Size;
import com.baidu.p057b.C3582i;
import java.util.UUID;

/* JADX INFO: renamed from: m0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C15840b extends AbstractC15844f {

    /* JADX INFO: renamed from: a */
    public final UUID f84080a;

    /* JADX INFO: renamed from: b */
    public final int f84081b;

    /* JADX INFO: renamed from: c */
    public final int f84082c;

    /* JADX INFO: renamed from: d */
    public final Rect f84083d;

    /* JADX INFO: renamed from: e */
    public final Size f84084e;

    /* JADX INFO: renamed from: f */
    public final int f84085f;

    /* JADX INFO: renamed from: g */
    public final boolean f84086g;

    /* JADX INFO: renamed from: h */
    public final boolean f84087h;

    public C15840b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        if (uuid == null) {
            C3582i.m15514a("Null getUuid");
            throw null;
        }
        this.f84080a = uuid;
        this.f84081b = i10;
        this.f84082c = i11;
        if (rect == null) {
            C3582i.m15514a("Null getCropRect");
            throw null;
        }
        this.f84083d = rect;
        if (size == null) {
            C3582i.m15514a("Null getSize");
            throw null;
        }
        this.f84084e = size;
        this.f84085f = i12;
        this.f84086g = z10;
        this.f84087h = z11;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: a */
    public Rect mo80993a() {
        return this.f84083d;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: b */
    public int mo80994b() {
        return this.f84082c;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: c */
    public int mo80995c() {
        return this.f84085f;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: d */
    public Size mo80996d() {
        return this.f84084e;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: e */
    public int mo80997e() {
        return this.f84081b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15844f) {
            AbstractC15844f abstractC15844f = (AbstractC15844f) obj;
            if (this.f84080a.equals(abstractC15844f.mo80998f()) && this.f84081b == abstractC15844f.mo80997e() && this.f84082c == abstractC15844f.mo80994b() && this.f84083d.equals(abstractC15844f.mo80993a()) && this.f84084e.equals(abstractC15844f.mo80996d()) && this.f84085f == abstractC15844f.mo80995c() && this.f84086g == abstractC15844f.mo80999g() && this.f84087h == abstractC15844f.mo81000k()) {
                return true;
            }
        }
        return false;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: f */
    public UUID mo80998f() {
        return this.f84080a;
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: g */
    public boolean mo80999g() {
        return this.f84086g;
    }

    public int hashCode() {
        return ((((((((((((((this.f84080a.hashCode() ^ 1000003) * 1000003) ^ this.f84081b) * 1000003) ^ this.f84082c) * 1000003) ^ this.f84083d.hashCode()) * 1000003) ^ this.f84084e.hashCode()) * 1000003) ^ this.f84085f) * 1000003) ^ (this.f84086g ? 1231 : 1237)) * 1000003) ^ (this.f84087h ? 1231 : 1237);
    }

    @Override // p469m0.AbstractC15844f
    /* JADX INFO: renamed from: k */
    public boolean mo81000k() {
        return this.f84087h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f84080a + ", getTargets=" + this.f84081b + ", getFormat=" + this.f84082c + ", getCropRect=" + this.f84083d + ", getSize=" + this.f84084e + ", getRotationDegrees=" + this.f84085f + ", isMirroring=" + this.f84086g + ", shouldRespectInputCropRect=" + this.f84087h + "}";
    }
}
