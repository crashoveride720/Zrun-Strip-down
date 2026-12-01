package p469m0;

import android.opengl.EGLSurface;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: m0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C15841c extends AbstractC15845g {

    /* JADX INFO: renamed from: a */
    public final EGLSurface f84088a;

    /* JADX INFO: renamed from: b */
    public final int f84089b;

    /* JADX INFO: renamed from: c */
    public final int f84090c;

    public C15841c(EGLSurface eGLSurface, int i10, int i11) {
        if (eGLSurface == null) {
            C3582i.m15514a("Null eglSurface");
            throw null;
        }
        this.f84088a = eGLSurface;
        this.f84089b = i10;
        this.f84090c = i11;
    }

    @Override // p469m0.AbstractC15845g
    /* JADX INFO: renamed from: a */
    public EGLSurface mo81001a() {
        return this.f84088a;
    }

    @Override // p469m0.AbstractC15845g
    /* JADX INFO: renamed from: b */
    public int mo81002b() {
        return this.f84090c;
    }

    @Override // p469m0.AbstractC15845g
    /* JADX INFO: renamed from: c */
    public int mo81003c() {
        return this.f84089b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15845g) {
            AbstractC15845g abstractC15845g = (AbstractC15845g) obj;
            if (this.f84088a.equals(abstractC15845g.mo81001a()) && this.f84089b == abstractC15845g.mo81003c() && this.f84090c == abstractC15845g.mo81002b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f84088a.hashCode() ^ 1000003) * 1000003) ^ this.f84089b) * 1000003) ^ this.f84090c;
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.f84088a + ", width=" + this.f84089b + ", height=" + this.f84090c + "}";
    }
}
