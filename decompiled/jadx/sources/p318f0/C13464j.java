package p318f0;

import androidx.camera.core.ImageCapture;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;
import p742y.C20303h1;

/* JADX INFO: renamed from: f0.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13464j implements ImageCapture.InterfaceC0661g {

    /* JADX INFO: renamed from: e */
    public static final a f75419e = new a(null);

    /* JADX INFO: renamed from: a */
    public final ImageCapture.InterfaceC0661g f75420a;

    /* JADX INFO: renamed from: b */
    public final Object f75421b;

    /* JADX INFO: renamed from: c */
    public boolean f75422c;

    /* JADX INFO: renamed from: d */
    public ImageCapture.InterfaceC0662h f75423d;

    public C13464j(ImageCapture.InterfaceC0661g interfaceC0661g) {
        this.f75420a = interfaceC0661g;
        this.f75421b = new Object();
    }

    /* JADX INFO: renamed from: b */
    public static void m72062b(C13464j c13464j) {
        c13464j.getClass();
        synchronized (c13464j.f75421b) {
            try {
                if (c13464j.f75423d == null) {
                    C20303h1.m95795l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                c13464j.m72065d();
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final C13464j m72063f(ImageCapture.InterfaceC0661g interfaceC0661g) {
        return f75419e.m72068a(interfaceC0661g);
    }

    @Override // androidx.camera.core.ImageCapture.InterfaceC0661g
    /* JADX INFO: renamed from: a */
    public void mo3073a(long j10, ImageCapture.InterfaceC0662h interfaceC0662h) {
        C20221e0 c20221e0;
        interfaceC0662h.getClass();
        synchronized (this.f75421b) {
            this.f75422c = true;
            this.f75423d = interfaceC0662h;
            C20221e0 c20221e1 = C20221e0.f100007a;
        }
        ImageCapture.InterfaceC0661g interfaceC0661g = this.f75420a;
        if (interfaceC0661g != null) {
            interfaceC0661g.mo3073a(j10, new ImageCapture.InterfaceC0662h() { // from class: f0.i
                @Override // androidx.camera.core.ImageCapture.InterfaceC0662h
                public final void onCompleted() {
                    C13464j.m72062b(this.f75418a);
                }
            });
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 == null) {
            C20303h1.m95786c("ScreenFlashWrapper", "apply: screenFlash is null!");
            m72065d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m72064c() {
        C20221e0 c20221e0;
        synchronized (this.f75421b) {
            try {
                if (this.f75422c) {
                    ImageCapture.InterfaceC0661g interfaceC0661g = this.f75420a;
                    if (interfaceC0661g != null) {
                        interfaceC0661g.clear();
                        c20221e0 = C20221e0.f100007a;
                    } else {
                        c20221e0 = null;
                    }
                    if (c20221e0 == null) {
                        C20303h1.m95786c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    C20303h1.m95795l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f75422c = false;
                C20221e0 c20221e1 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.ImageCapture.InterfaceC0661g
    public void clear() {
        m72064c();
    }

    /* JADX INFO: renamed from: d */
    public final void m72065d() {
        synchronized (this.f75421b) {
            try {
                ImageCapture.InterfaceC0662h interfaceC0662h = this.f75423d;
                if (interfaceC0662h != null) {
                    interfaceC0662h.onCompleted();
                }
                this.f75423d = null;
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m72066e() {
        m72065d();
        m72064c();
    }

    /* JADX INFO: renamed from: g */
    public final ImageCapture.InterfaceC0661g m72067g() {
        return this.f75420a;
    }

    /* JADX INFO: renamed from: f0.j$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13464j m72068a(ImageCapture.InterfaceC0661g interfaceC0661g) {
            return new C13464j(interfaceC0661g, null);
        }

        public a() {
        }
    }

    public /* synthetic */ C13464j(ImageCapture.InterfaceC0661g interfaceC0661g, C15509j c15509j) {
        this(interfaceC0661g);
    }
}
