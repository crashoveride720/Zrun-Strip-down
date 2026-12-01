package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p743y0.C20374l;

/* JADX INFO: renamed from: androidx.core.view.b3 */
/* JADX INFO: loaded from: classes.dex */
public final class C0759b3 {

    /* JADX INFO: renamed from: a */
    public final g f3741a;

    /* JADX INFO: renamed from: androidx.core.view.b3$a */
    public static class a extends g {

        /* JADX INFO: renamed from: a */
        public final Window f3742a;

        /* JADX INFO: renamed from: b */
        public final C0823r0 f3743b;

        public a(Window window, C0823r0 c0823r0) {
            this.f3742a = window;
            this.f3743b = c0823r0;
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: a */
        public void mo3935a(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m3937e(i11);
                }
            }
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: d */
        public void mo3936d(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    m3940h(i11);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m3937e(int i10) {
            if (i10 == 1) {
                m3938f(4);
            } else if (i10 == 2) {
                m3938f(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f3743b.m4287a();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m3938f(int i10) {
            View decorView = this.f3742a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: g */
        public void m3939g(int i10) {
            this.f3742a.addFlags(i10);
        }

        /* JADX INFO: renamed from: h */
        public final void m3940h(int i10) {
            if (i10 == 1) {
                m3941i(4);
                m3942j(1024);
            } else if (i10 == 2) {
                m3941i(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f3743b.m4288b();
            }
        }

        /* JADX INFO: renamed from: i */
        public void m3941i(int i10) {
            View decorView = this.f3742a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: j */
        public void m3942j(int i10) {
            this.f3742a.clearFlags(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$b */
    public static class b extends a {
        public b(Window window, C0823r0 c0823r0) {
            super(window, c0823r0);
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: c */
        public void mo3943c(boolean z10) {
            if (!z10) {
                m3941i(8192);
                return;
            }
            m3942j(67108864);
            m3939g(Integer.MIN_VALUE);
            m3938f(8192);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$c */
    public static class c extends b {
        public c(Window window, C0823r0 c0823r0) {
            super(window, c0823r0);
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: b */
        public void mo3944b(boolean z10) {
            if (!z10) {
                m3941i(16);
                return;
            }
            m3942j(134217728);
            m3939g(Integer.MIN_VALUE);
            m3938f(16);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public void mo3935a(int i10) {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public void mo3944b(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo3943c(boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: d */
        public void mo3936d(int i10) {
            throw null;
        }
    }

    public C0759b3(Window window, View view) {
        C0823r0 c0823r0 = new C0823r0(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f3741a = new f(window, this, c0823r0);
        } else if (i10 >= 30) {
            this.f3741a = new d(window, this, c0823r0);
        } else {
            this.f3741a = new c(window, c0823r0);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static C0759b3 m3930e(WindowInsetsController windowInsetsController) {
        return new C0759b3(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m3931a(int i10) {
        this.f3741a.mo3935a(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m3932b(boolean z10) {
        this.f3741a.mo3944b(z10);
    }

    /* JADX INFO: renamed from: c */
    public void m3933c(boolean z10) {
        this.f3741a.mo3943c(z10);
    }

    /* JADX INFO: renamed from: d */
    public void m3934d(int i10) {
        this.f3741a.mo3936d(i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$e */
    public static class e extends d {
        public e(Window window, C0759b3 c0759b3, C0823r0 c0823r0) {
            super(window, c0759b3, c0823r0);
        }

        public e(WindowInsetsController windowInsetsController, C0759b3 c0759b3, C0823r0 c0823r0) {
            super(windowInsetsController, c0759b3, c0823r0);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$f */
    public static class f extends e {
        public f(Window window, C0759b3 c0759b3, C0823r0 c0823r0) {
            super(window, c0759b3, c0823r0);
        }

        public f(WindowInsetsController windowInsetsController, C0759b3 c0759b3, C0823r0 c0823r0) {
            super(windowInsetsController, c0759b3, c0823r0);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b3$d */
    public static class d extends g {

        /* JADX INFO: renamed from: a */
        public final C0759b3 f3744a;

        /* JADX INFO: renamed from: b */
        public final WindowInsetsController f3745b;

        /* JADX INFO: renamed from: c */
        public final C0823r0 f3746c;

        /* JADX INFO: renamed from: d */
        public final C20374l<Object, WindowInsetsController.OnControllableInsetsChangedListener> f3747d;

        /* JADX INFO: renamed from: e */
        public Window f3748e;

        public d(WindowInsetsController windowInsetsController, C0759b3 c0759b3, C0823r0 c0823r0) {
            this.f3747d = new C20374l<>();
            this.f3745b = windowInsetsController;
            this.f3744a = c0759b3;
            this.f3746c = c0823r0;
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: a */
        public void mo3935a(int i10) {
            if ((i10 & 8) != 0) {
                this.f3746c.m4287a();
            }
            this.f3745b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: b */
        public void mo3944b(boolean z10) {
            Window window = this.f3748e;
            if (z10) {
                if (window != null) {
                    m3945e(16);
                }
                this.f3745b.setSystemBarsAppearance(16, 16);
            } else {
                if (window != null) {
                    m3946f(16);
                }
                this.f3745b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: c */
        public void mo3943c(boolean z10) {
            Window window = this.f3748e;
            if (z10) {
                if (window != null) {
                    m3945e(8192);
                }
                this.f3745b.setSystemBarsAppearance(8, 8);
            } else {
                if (window != null) {
                    m3946f(8192);
                }
                this.f3745b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.C0759b3.g
        /* JADX INFO: renamed from: d */
        public void mo3936d(int i10) {
            if ((i10 & 8) != 0) {
                this.f3746c.m4288b();
            }
            this.f3745b.show(i10 & (-9));
        }

        /* JADX INFO: renamed from: e */
        public void m3945e(int i10) {
            View decorView = this.f3748e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: f */
        public void m3946f(int i10) {
            View decorView = this.f3748e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        public d(Window window, C0759b3 c0759b3, C0823r0 c0823r0) {
            this(window.getInsetsController(), c0759b3, c0823r0);
            this.f3748e = window;
        }
    }

    @Deprecated
    public C0759b3(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f3741a = new f(windowInsetsController, this, new C0823r0(windowInsetsController));
        } else {
            this.f3741a = new d(windowInsetsController, this, new C0823r0(windowInsetsController));
        }
    }
}
