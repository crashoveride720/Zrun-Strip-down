package p718x2;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import java.util.ArrayList;
import java.util.List;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C19894q implements InterfaceC17584s {

    /* JADX INFO: renamed from: a */
    public final EGLContext f98771a;

    /* JADX INFO: renamed from: b */
    public final List<EGLContext> f98772b;

    public C19894q(EGLContext eGLContext) {
        this.f98771a = eGLContext == null ? EGL14.EGL_NO_CONTEXT : eGLContext;
        this.f98772b = new ArrayList();
    }

    @Override // p567q2.InterfaceC17584s
    /* JADX INFO: renamed from: a */
    public EGLSurface mo5735a(EGLDisplay eGLDisplay, Object obj, int i10, boolean z10) throws C18632r.a {
        return C18632r.m90302l(eGLDisplay, obj, i10, z10);
    }

    @Override // p567q2.InterfaceC17584s
    /* JADX INFO: renamed from: b */
    public C17586t mo5736b(int i10, int i11, int i12) throws C18632r.a {
        return new C17586t(i10, C18632r.m90304n(i10), -1, i11, i12);
    }

    @Override // p567q2.InterfaceC17584s
    /* JADX INFO: renamed from: c */
    public EGLSurface mo5737c(EGLContext eGLContext, EGLDisplay eGLDisplay) throws C18632r.a {
        return C18632r.m90305o(eGLContext, eGLDisplay);
    }

    @Override // p567q2.InterfaceC17584s
    /* JADX INFO: renamed from: d */
    public EGLContext mo5738d(EGLDisplay eGLDisplay, int i10, int[] iArr) throws C18632r.a {
        EGLContext eGLContextM90300j = C18632r.m90300j(this.f98771a, eGLDisplay, i10, iArr);
        this.f98772b.add(eGLContextM90300j);
        return eGLContextM90300j;
    }

    @Override // p567q2.InterfaceC17584s
    /* JADX INFO: renamed from: e */
    public void mo5739e(EGLDisplay eGLDisplay) throws C18632r.a {
        for (int i10 = 0; i10 < this.f98772b.size(); i10++) {
            C18632r.m90271A(eGLDisplay, this.f98772b.get(i10));
        }
    }

    public C19894q() {
        this(null);
    }
}
