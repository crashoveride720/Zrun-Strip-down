package p425k0;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.room.C1207l0;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p469m0.AbstractC15843e;
import p469m0.AbstractC15845g;
import p469m0.C15842d;
import p614rp.C18248r0;
import p630t1.C18590d;
import p630t1.C18595i;
import p742y.C20286d0;
import p742y.C20303h1;

/* JADX INFO: renamed from: k0.z */
/* JADX INFO: loaded from: classes.dex */
public class C15173z {

    /* JADX INFO: renamed from: c */
    public Thread f81939c;

    /* JADX INFO: renamed from: g */
    public EGLConfig f81943g;

    /* JADX INFO: renamed from: i */
    public Surface f81945i;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f81937a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final Map<Surface, AbstractC15845g> f81938b = new HashMap();

    /* JADX INFO: renamed from: d */
    public EGLDisplay f81940d = EGL14.EGL_NO_DISPLAY;

    /* JADX INFO: renamed from: e */
    public EGLContext f81941e = EGL14.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: f */
    public int[] f81942f = C15842d.f84091a;

    /* JADX INFO: renamed from: h */
    public EGLSurface f81944h = EGL14.EGL_NO_SURFACE;

    /* JADX INFO: renamed from: j */
    public Map<C15842d.e, C15842d.f> f81946j = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: k */
    public C15842d.f f81947k = null;

    /* JADX INFO: renamed from: l */
    public C15842d.e f81948l = C15842d.e.UNKNOWN;

    /* JADX INFO: renamed from: m */
    public int f81949m = -1;

    /* JADX INFO: renamed from: a */
    public final void m78302a(int i10) {
        GLES20.glActiveTexture(33984);
        C15842d.m81010g("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        C15842d.m81010g("glBindTexture");
    }

    /* JADX INFO: renamed from: b */
    public final void m78303b(C20286d0 c20286d0, AbstractC15843e.a aVar) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f81940d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            C18248r0.m88772a("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.f81940d, iArr, 0, iArr, 1)) {
            this.f81940d = EGL14.EGL_NO_DISPLAY;
            C18248r0.m88772a("Unable to initialize EGL14");
            return;
        }
        if (aVar != null) {
            aVar.mo80990c(iArr[0] + "." + iArr[1]);
        }
        int i10 = c20286d0.m95757d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f81940d, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, c20286d0.m95757d() ? 2 : 8, 12325, 0, 12326, 0, 12352, c20286d0.m95757d() ? 64 : 4, 12610, c20286d0.m95757d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            C18248r0.m88772a("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.f81940d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, c20286d0.m95757d() ? 3 : 2, 12344}, 0);
        C15842d.m81009f("eglCreateContext");
        this.f81943g = eGLConfig;
        this.f81941e = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext(this.f81940d, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC15845g m78304c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.f81940d;
            EGLConfig eGLConfig = this.f81943g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceM81020q = C15842d.m81020q(eGLDisplay, eGLConfig, surface, this.f81942f);
            Size sizeM81027x = C15842d.m81027x(this.f81940d, eGLSurfaceM81020q);
            return AbstractC15845g.m81044d(eGLSurfaceM81020q, sizeM81027x.getWidth(), sizeM81027x.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            C20303h1.m95796m("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78305d() {
        EGLDisplay eGLDisplay = this.f81940d;
        EGLConfig eGLConfig = this.f81943g;
        Objects.requireNonNull(eGLConfig);
        this.f81944h = C15842d.m81017n(eGLDisplay, eGLConfig, 1, 1);
    }

    /* JADX INFO: renamed from: e */
    public final C18590d<String, String> m78306e(C20286d0 c20286d0) {
        C15842d.m81012i(this.f81937a, false);
        try {
            m78303b(c20286d0, null);
            m78305d();
            m78310i(this.f81944h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.f81940d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new C18590d<>(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            C20303h1.m95796m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new C18590d<>("", "");
        } finally {
            m78313l();
        }
    }

    /* JADX INFO: renamed from: f */
    public AbstractC15845g m78307f(Surface surface) {
        C18595i.m90010j(this.f81938b.containsKey(surface), "The surface is not registered.");
        AbstractC15845g abstractC15845g = this.f81938b.get(surface);
        Objects.requireNonNull(abstractC15845g);
        return abstractC15845g;
    }

    /* JADX INFO: renamed from: g */
    public int m78308g() {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        return this.f81949m;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC15843e mo78309h(C20286d0 c20286d0, Map<C15842d.e, InterfaceC15128c0> map) throws Throwable {
        C15842d.m81012i(this.f81937a, false);
        AbstractC15843e.a aVarM81040a = AbstractC15843e.m81040a();
        try {
            if (c20286d0.m95757d()) {
                C18590d<String, String> c18590dM78306e = m78306e(c20286d0);
                String str = (String) C18595i.m90007g(c18590dM78306e.f94413a);
                String str2 = (String) C18595i.m90007g(c18590dM78306e.f94414b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    C20303h1.m95795l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    c20286d0 = C20286d0.f100103d;
                }
                this.f81942f = C15842d.m81014k(str2, c20286d0);
                aVarM81040a.mo80991d(str);
                aVarM81040a.mo80989b(str2);
            }
            m78303b(c20286d0, aVarM81040a);
            m78305d();
            m78310i(this.f81944h);
            aVarM81040a.mo80992e(C15842d.m81026w());
            this.f81946j = C15842d.m81018o(c20286d0, map);
            int iM81019p = C15842d.m81019p();
            this.f81949m = iM81019p;
            m78320s(iM81019p);
            this.f81939c = Thread.currentThread();
            this.f81937a.set(true);
            return aVarM81040a.mo80988a();
        } catch (IllegalArgumentException e10) {
            e = e10;
            m78313l();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            m78313l();
            throw e;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m78310i(EGLSurface eGLSurface) {
        C18595i.m90007g(this.f81940d);
        C18595i.m90007g(this.f81941e);
        if (EGL14.eglMakeCurrent(this.f81940d, eGLSurface, eGLSurface, this.f81941e)) {
            return;
        }
        C18248r0.m88772a("eglMakeCurrent failed");
    }

    /* JADX INFO: renamed from: j */
    public void m78311j(Surface surface) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        if (this.f81938b.containsKey(surface)) {
            return;
        }
        this.f81938b.put(surface, C15842d.f84102l);
    }

    /* JADX INFO: renamed from: k */
    public void mo78312k() {
        if (this.f81937a.getAndSet(false)) {
            C15842d.m81011h(this.f81939c);
            m78313l();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m78313l() {
        Iterator<C15842d.f> it = this.f81946j.values().iterator();
        while (it.hasNext()) {
            it.next().m81033b();
        }
        this.f81946j = Collections.EMPTY_MAP;
        this.f81947k = null;
        if (!Objects.equals(this.f81940d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.f81940d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (AbstractC15845g abstractC15845g : this.f81938b.values()) {
                if (!Objects.equals(abstractC15845g.mo81001a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.f81940d, abstractC15845g.mo81001a())) {
                    C15842d.m81008e("eglDestroySurface");
                }
            }
            this.f81938b.clear();
            if (!Objects.equals(this.f81944h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f81940d, this.f81944h);
                this.f81944h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.f81941e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.f81940d, this.f81941e);
                this.f81941e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.f81940d);
            this.f81940d = EGL14.EGL_NO_DISPLAY;
        }
        this.f81943g = null;
        this.f81949m = -1;
        this.f81948l = C15842d.e.UNKNOWN;
        this.f81945i = null;
        this.f81939c = null;
    }

    /* JADX INFO: renamed from: m */
    public void m78314m(Surface surface, boolean z10) {
        if (this.f81945i == surface) {
            this.f81945i = null;
            m78310i(this.f81944h);
        }
        Map<Surface, AbstractC15845g> map = this.f81938b;
        AbstractC15845g abstractC15845gRemove = z10 ? map.remove(surface) : map.put(surface, C15842d.f84102l);
        if (abstractC15845gRemove == null || abstractC15845gRemove == C15842d.f84102l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.f81940d, abstractC15845gRemove.mo81001a());
        } catch (RuntimeException e10) {
            C20303h1.m95796m("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m78315n(long j10, float[] fArr, Surface surface) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        AbstractC15845g abstractC15845gM78307f = m78307f(surface);
        if (abstractC15845gM78307f == C15842d.f84102l) {
            abstractC15845gM78307f = m78304c(surface);
            if (abstractC15845gM78307f == null) {
                return;
            } else {
                this.f81938b.put(surface, abstractC15845gM78307f);
            }
        }
        if (surface != this.f81945i) {
            m78310i(abstractC15845gM78307f.mo81001a());
            this.f81945i = surface;
            GLES20.glViewport(0, 0, abstractC15845gM78307f.mo81003c(), abstractC15845gM78307f.mo81002b());
            GLES20.glScissor(0, 0, abstractC15845gM78307f.mo81003c(), abstractC15845gM78307f.mo81002b());
        }
        C15842d.f fVar = (C15842d.f) C18595i.m90007g(this.f81947k);
        if (fVar instanceof C15842d.g) {
            ((C15842d.g) fVar).m81039h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        C15842d.m81010g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.f81940d, abstractC15845gM78307f.mo81001a(), j10);
        if (EGL14.eglSwapBuffers(this.f81940d, abstractC15845gM78307f.mo81001a())) {
            return;
        }
        C20303h1.m95795l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m78314m(surface, false);
    }

    /* JADX INFO: renamed from: o */
    public void m78316o(C15842d.e eVar) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        if (this.f81948l != eVar) {
            this.f81948l = eVar;
            m78320s(this.f81949m);
        }
    }

    /* JADX INFO: renamed from: p */
    public Bitmap m78317p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        m78318q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.m3083j(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: q */
    public final void m78318q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        C18595i.m90002b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        C18595i.m90002b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iM81024u = C15842d.m81024u();
        GLES20.glActiveTexture(33985);
        C15842d.m81010g("glActiveTexture");
        GLES20.glBindTexture(3553, iM81024u);
        C15842d.m81010g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        C15842d.m81010g("glTexImage2D");
        GLES20.glTexParameteri(3553, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iM81023t = C15842d.m81023t();
        GLES20.glBindFramebuffer(36160, iM81023t);
        C15842d.m81010g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iM81024u, 0);
        C15842d.m81010g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        C15842d.m81010g("glActiveTexture");
        GLES20.glBindTexture(36197, this.f81949m);
        C15842d.m81010g("glBindTexture");
        this.f81945i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        C15842d.f fVar = (C15842d.f) C18595i.m90007g(this.f81947k);
        if (fVar instanceof C15842d.g) {
            ((C15842d.g) fVar).m81039h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        C15842d.m81010g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        C15842d.m81010g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        C15842d.m81022s(iM81024u);
        C15842d.m81021r(iM81023t);
        m78302a(this.f81949m);
    }

    /* JADX INFO: renamed from: r */
    public void m78319r(Surface surface) {
        C15842d.m81012i(this.f81937a, true);
        C15842d.m81011h(this.f81939c);
        m78314m(surface, true);
    }

    /* JADX INFO: renamed from: s */
    public void m78320s(int i10) {
        C15842d.f fVar = this.f81946j.get(this.f81948l);
        if (fVar == null) {
            C1207l0.m6522a("Unable to configure program for input format: ", this.f81948l);
            return;
        }
        if (this.f81947k != fVar) {
            this.f81947k = fVar;
            fVar.mo81036f();
            Log.d("OpenGlRenderer", "Using program for input format " + this.f81948l + ": " + this.f81947k);
        }
        m78302a(i10);
    }
}
