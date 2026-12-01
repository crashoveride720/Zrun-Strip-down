package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.C0669f;
import androidx.camera.core.InterfaceC0667d;
import java.util.concurrent.Executor;
import p022b0.InterfaceC1389l1;
import p742y.C20353w1;

/* JADX INFO: renamed from: androidx.camera.core.f */
/* JADX INFO: loaded from: classes.dex */
public class C0669f implements InterfaceC1389l1 {

    /* JADX INFO: renamed from: d */
    public final InterfaceC1389l1 f2907d;

    /* JADX INFO: renamed from: e */
    public final Surface f2908e;

    /* JADX INFO: renamed from: f */
    public AbstractC0665b.a f2909f;

    /* JADX INFO: renamed from: a */
    public final Object f2904a = new Object();

    /* JADX INFO: renamed from: b */
    public int f2905b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f2906c = false;

    /* JADX INFO: renamed from: g */
    public final AbstractC0665b.a f2910g = new AbstractC0665b.a() { // from class: y.u1
        @Override // androidx.camera.core.AbstractC0665b.a
        /* JADX INFO: renamed from: b */
        public final void mo223b(InterfaceC0667d interfaceC0667d) {
            C0669f.m3111h(this.f100328a, interfaceC0667d);
        }
    };

    public C0669f(InterfaceC1389l1 interfaceC1389l1) {
        this.f2907d = interfaceC1389l1;
        this.f2908e = interfaceC1389l1.getSurface();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m3110b(C0669f c0669f, InterfaceC1389l1.a aVar, InterfaceC1389l1 interfaceC1389l1) {
        c0669f.getClass();
        aVar.mo47a(c0669f);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m3111h(C0669f c0669f, InterfaceC0667d interfaceC0667d) {
        AbstractC0665b.a aVar;
        synchronized (c0669f.f2904a) {
            try {
                int i10 = c0669f.f2905b - 1;
                c0669f.f2905b = i10;
                if (c0669f.f2906c && i10 == 0) {
                    c0669f.close();
                }
                aVar = c0669f.f2909f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.mo223b(interfaceC0667d);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: a */
    public InterfaceC0667d mo51a() {
        InterfaceC0667d interfaceC0667dM3115l;
        synchronized (this.f2904a) {
            interfaceC0667dM3115l = m3115l(this.f2907d.mo51a());
        }
        return interfaceC0667dM3115l;
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: c */
    public int mo52c() {
        int iMo52c;
        synchronized (this.f2904a) {
            iMo52c = this.f2907d.mo52c();
        }
        return iMo52c;
    }

    @Override // p022b0.InterfaceC1389l1
    public void close() {
        synchronized (this.f2904a) {
            try {
                Surface surface = this.f2908e;
                if (surface != null) {
                    surface.release();
                }
                this.f2907d.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: d */
    public void mo53d() {
        synchronized (this.f2904a) {
            this.f2907d.mo53d();
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: e */
    public void mo54e(final InterfaceC1389l1.a aVar, Executor executor) {
        synchronized (this.f2904a) {
            this.f2907d.mo54e(new InterfaceC1389l1.a() { // from class: y.t1
                @Override // p022b0.InterfaceC1389l1.a
                /* JADX INFO: renamed from: a */
                public final void mo47a(InterfaceC1389l1 interfaceC1389l1) {
                    C0669f.m3110b(this.f100320a, aVar, interfaceC1389l1);
                }
            }, executor);
        }
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: f */
    public int mo55f() {
        int iMo55f;
        synchronized (this.f2904a) {
            iMo55f = this.f2907d.mo55f();
        }
        return iMo55f;
    }

    @Override // p022b0.InterfaceC1389l1
    /* JADX INFO: renamed from: g */
    public InterfaceC0667d mo56g() {
        InterfaceC0667d interfaceC0667dM3115l;
        synchronized (this.f2904a) {
            interfaceC0667dM3115l = m3115l(this.f2907d.mo56g());
        }
        return interfaceC0667dM3115l;
    }

    @Override // p022b0.InterfaceC1389l1
    public int getHeight() {
        int height;
        synchronized (this.f2904a) {
            height = this.f2907d.getHeight();
        }
        return height;
    }

    @Override // p022b0.InterfaceC1389l1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2904a) {
            surface = this.f2907d.getSurface();
        }
        return surface;
    }

    @Override // p022b0.InterfaceC1389l1
    public int getWidth() {
        int width;
        synchronized (this.f2904a) {
            width = this.f2907d.getWidth();
        }
        return width;
    }

    /* JADX INFO: renamed from: i */
    public int m3112i() {
        int iMo55f;
        synchronized (this.f2904a) {
            iMo55f = this.f2907d.mo55f() - this.f2905b;
        }
        return iMo55f;
    }

    /* JADX INFO: renamed from: j */
    public void m3113j() {
        synchronized (this.f2904a) {
            try {
                this.f2906c = true;
                this.f2907d.mo53d();
                if (this.f2905b == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m3114k(AbstractC0665b.a aVar) {
        synchronized (this.f2904a) {
            this.f2909f = aVar;
        }
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0667d m3115l(InterfaceC0667d interfaceC0667d) {
        if (interfaceC0667d == null) {
            return null;
        }
        this.f2905b++;
        C20353w1 c20353w1 = new C20353w1(interfaceC0667d);
        c20353w1.m3090c(this.f2910g);
        return c20353w1;
    }
}
