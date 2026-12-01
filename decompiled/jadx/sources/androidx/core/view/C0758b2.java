package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.baidu.p055ar.C3091e0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import p447l1.C15613h;
import p614rp.C18237m;
import p630t1.C18589c;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.core.view.b2 */
/* JADX INFO: loaded from: classes.dex */
public class C0758b2 {

    /* JADX INFO: renamed from: b */
    public static final C0758b2 f3712b;

    /* JADX INFO: renamed from: a */
    public final k f3713a;

    /* JADX INFO: renamed from: androidx.core.view.b2$k */
    public static class k {

        /* JADX INFO: renamed from: b */
        public static final C0758b2 f3739b = new a().m3883a().m3861a().m3862b().m3863c();

        /* JADX INFO: renamed from: a */
        public final C0758b2 f3740a;

        public k(C0758b2 c0758b2) {
            this.f3740a = c0758b2;
        }

        /* JADX INFO: renamed from: a */
        public C0758b2 mo3917a() {
            return this.f3740a;
        }

        /* JADX INFO: renamed from: b */
        public C0758b2 mo3912b() {
            return this.f3740a;
        }

        /* JADX INFO: renamed from: c */
        public C0758b2 mo3913c() {
            return this.f3740a;
        }

        /* JADX INFO: renamed from: d */
        public void mo3900d(View view) {
        }

        /* JADX INFO: renamed from: e */
        public void mo3901e(C0758b2 c0758b2) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return mo3905o() == kVar.mo3905o() && mo3915n() == kVar.mo3915n() && C18589c.m89993a(mo3903k(), kVar.mo3903k()) && C18589c.m89993a(mo3914i(), kVar.mo3914i()) && C18589c.m89993a(mo3918f(), kVar.mo3918f());
        }

        /* JADX INFO: renamed from: f */
        public C0822r mo3918f() {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public C15613h mo3902g(int i10) {
            return C15613h.f83543e;
        }

        /* JADX INFO: renamed from: h */
        public C15613h mo3919h() {
            return mo3903k();
        }

        public int hashCode() {
            return C18589c.m89994b(Boolean.valueOf(mo3905o()), Boolean.valueOf(mo3915n()), mo3903k(), mo3914i(), mo3918f());
        }

        /* JADX INFO: renamed from: i */
        public C15613h mo3914i() {
            return C15613h.f83543e;
        }

        /* JADX INFO: renamed from: j */
        public C15613h mo3920j() {
            return mo3903k();
        }

        /* JADX INFO: renamed from: k */
        public C15613h mo3903k() {
            return C15613h.f83543e;
        }

        /* JADX INFO: renamed from: l */
        public C15613h mo3921l() {
            return mo3903k();
        }

        /* JADX INFO: renamed from: m */
        public C0758b2 mo3904m(int i10, int i11, int i12, int i13) {
            return f3739b;
        }

        /* JADX INFO: renamed from: n */
        public boolean mo3915n() {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public boolean mo3905o() {
            return false;
        }

        /* JADX INFO: renamed from: p */
        public boolean mo3906p(int i10) {
            return true;
        }

        /* JADX INFO: renamed from: q */
        public void mo3907q(C15613h[] c15613hArr) {
        }

        /* JADX INFO: renamed from: r */
        public void mo3908r(C15613h c15613h) {
        }

        /* JADX INFO: renamed from: s */
        public void mo3909s(C0758b2 c0758b2) {
        }

        /* JADX INFO: renamed from: t */
        public void mo3916t(C15613h c15613h) {
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$l */
    public static final class l {
        /* JADX INFO: renamed from: a */
        public static int m3922a() {
            return 128;
        }

        /* JADX INFO: renamed from: b */
        public static int m3923b() {
            return 8;
        }

        /* JADX INFO: renamed from: c */
        public static int m3924c(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            C3091e0.m13616a("type needs to be >= FIRST and <= LAST, type=", i10);
            return 0;
        }

        /* JADX INFO: renamed from: d */
        public static int m3925d() {
            return 32;
        }

        /* JADX INFO: renamed from: e */
        public static int m3926e() {
            return 2;
        }

        /* JADX INFO: renamed from: f */
        public static int m3927f() {
            return 1;
        }

        /* JADX INFO: renamed from: g */
        public static int m3928g() {
            return 7;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$m */
    public static final class m {
        /* JADX INFO: renamed from: a */
        public static int m3929a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f3712b = j.f3738q;
        } else {
            f3712b = k.f3739b;
        }
    }

    public C0758b2(C0758b2 c0758b2) {
        if (c0758b2 == null) {
            this.f3713a = new k(this);
            return;
        }
        k kVar = c0758b2.f3713a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30 && (kVar instanceof j)) {
            this.f3713a = new j(this, (j) kVar);
        } else if (i10 >= 29 && (kVar instanceof i)) {
            this.f3713a = new i(this, (i) kVar);
        } else if (i10 >= 28 && (kVar instanceof h)) {
            this.f3713a = new h(this, (h) kVar);
        } else if (kVar instanceof g) {
            this.f3713a = new g(this, (g) kVar);
        } else if (kVar instanceof f) {
            this.f3713a = new f(this, (f) kVar);
        } else {
            this.f3713a = new k(this);
        }
        kVar.mo3901e(this);
    }

    /* JADX INFO: renamed from: o */
    public static C15613h m3858o(C15613h c15613h, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, c15613h.f83544a - i10);
        int iMax2 = Math.max(0, c15613h.f83545b - i11);
        int iMax3 = Math.max(0, c15613h.f83546c - i12);
        int iMax4 = Math.max(0, c15613h.f83547d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? c15613h : C15613h.m80136b(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: x */
    public static C0758b2 m3859x(WindowInsets windowInsets) {
        return m3860y(windowInsets, null);
    }

    /* JADX INFO: renamed from: y */
    public static C0758b2 m3860y(WindowInsets windowInsets, View view) {
        C0758b2 c0758b2 = new C0758b2((WindowInsets) C18595i.m90007g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c0758b2.m3880u(C0762c1.m3966H(view));
            c0758b2.m3864d(view.getRootView());
        }
        return c0758b2;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public C0758b2 m3861a() {
        return this.f3713a.mo3917a();
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public C0758b2 m3862b() {
        return this.f3713a.mo3912b();
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public C0758b2 m3863c() {
        return this.f3713a.mo3913c();
    }

    /* JADX INFO: renamed from: d */
    public void m3864d(View view) {
        this.f3713a.mo3900d(view);
    }

    /* JADX INFO: renamed from: e */
    public C0822r m3865e() {
        return this.f3713a.mo3918f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0758b2) {
            return C18589c.m89993a(this.f3713a, ((C0758b2) obj).f3713a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C15613h m3866f(int i10) {
        return this.f3713a.mo3902g(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: g */
    public C15613h m3867g() {
        return this.f3713a.mo3914i();
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public C15613h m3868h() {
        return this.f3713a.mo3920j();
    }

    public int hashCode() {
        k kVar = this.f3713a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public int m3869i() {
        return this.f3713a.mo3903k().f83547d;
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public int m3870j() {
        return this.f3713a.mo3903k().f83544a;
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public int m3871k() {
        return this.f3713a.mo3903k().f83546c;
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public int m3872l() {
        return this.f3713a.mo3903k().f83545b;
    }

    @Deprecated
    /* JADX INFO: renamed from: m */
    public boolean m3873m() {
        return !this.f3713a.mo3903k().equals(C15613h.f83543e);
    }

    /* JADX INFO: renamed from: n */
    public C0758b2 m3874n(int i10, int i11, int i12, int i13) {
        return this.f3713a.mo3904m(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: p */
    public boolean m3875p() {
        return this.f3713a.mo3915n();
    }

    /* JADX INFO: renamed from: q */
    public boolean m3876q(int i10) {
        return this.f3713a.mo3906p(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: r */
    public C0758b2 m3877r(int i10, int i11, int i12, int i13) {
        return new a(this).m3886d(C15613h.m80136b(i10, i11, i12, i13)).m3883a();
    }

    /* JADX INFO: renamed from: s */
    public void m3878s(C15613h[] c15613hArr) {
        this.f3713a.mo3907q(c15613hArr);
    }

    /* JADX INFO: renamed from: t */
    public void m3879t(C15613h c15613h) {
        this.f3713a.mo3908r(c15613h);
    }

    /* JADX INFO: renamed from: u */
    public void m3880u(C0758b2 c0758b2) {
        this.f3713a.mo3909s(c0758b2);
    }

    /* JADX INFO: renamed from: v */
    public void m3881v(C15613h c15613h) {
        this.f3713a.mo3916t(c15613h);
    }

    /* JADX INFO: renamed from: w */
    public WindowInsets m3882w() {
        k kVar = this.f3713a;
        if (kVar instanceof f) {
            return ((f) kVar).f3729c;
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$d */
    public static class d extends c {
        public d() {
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: c */
        public void mo3894c(int i10, C15613h c15613h) {
            this.f3721c.setInsets(m.m3929a(i10), c15613h.m80139e());
        }

        public d(C0758b2 c0758b2) {
            super(c0758b2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$h */
    public static class h extends g {
        public h(C0758b2 c0758b2, WindowInsets windowInsets) {
            super(c0758b2, windowInsets);
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: a */
        public C0758b2 mo3917a() {
            return C0758b2.m3859x(this.f3729c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.C0758b2.f, androidx.core.view.C0758b2.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f3729c, hVar.f3729c) && Objects.equals(this.f3733g, hVar.f3733g);
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: f */
        public C0822r mo3918f() {
            return C0822r.m4278e(this.f3729c.getDisplayCutout());
        }

        @Override // androidx.core.view.C0758b2.k
        public int hashCode() {
            return this.f3729c.hashCode();
        }

        public h(C0758b2 c0758b2, h hVar) {
            super(c0758b2, hVar);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$j */
    public static class j extends i {

        /* JADX INFO: renamed from: q */
        public static final C0758b2 f3738q = C0758b2.m3859x(WindowInsets.CONSUMED);

        public j(C0758b2 c0758b2, WindowInsets windowInsets) {
            super(c0758b2, windowInsets);
        }

        @Override // androidx.core.view.C0758b2.f, androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: d */
        public final void mo3900d(View view) {
        }

        @Override // androidx.core.view.C0758b2.f, androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: g */
        public C15613h mo3902g(int i10) {
            return C15613h.m80138d(this.f3729c.getInsets(m.m3929a(i10)));
        }

        @Override // androidx.core.view.C0758b2.f, androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: p */
        public boolean mo3906p(int i10) {
            return this.f3729c.isVisible(m.m3929a(i10));
        }

        public j(C0758b2 c0758b2, j jVar) {
            super(c0758b2, jVar);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$b */
    public static class b extends e {

        /* JADX INFO: renamed from: e */
        public static Field f3715e = null;

        /* JADX INFO: renamed from: f */
        public static boolean f3716f = false;

        /* JADX INFO: renamed from: g */
        public static Constructor<WindowInsets> f3717g = null;

        /* JADX INFO: renamed from: h */
        public static boolean f3718h = false;

        /* JADX INFO: renamed from: c */
        public WindowInsets f3719c;

        /* JADX INFO: renamed from: d */
        public C15613h f3720d;

        public b() {
            this.f3719c = m3887i();
        }

        /* JADX INFO: renamed from: i */
        private static WindowInsets m3887i() {
            if (!f3716f) {
                try {
                    f3715e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f3716f = true;
            }
            Field field = f3715e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f3718h) {
                try {
                    f3717g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f3718h = true;
            }
            Constructor<WindowInsets> constructor = f3717g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: b */
        public C0758b2 mo3888b() {
            m3895a();
            C0758b2 c0758b2M3859x = C0758b2.m3859x(this.f3719c);
            c0758b2M3859x.m3878s(this.f3723b);
            c0758b2M3859x.m3881v(this.f3720d);
            return c0758b2M3859x;
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: e */
        public void mo3889e(C15613h c15613h) {
            this.f3720d = c15613h;
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: g */
        public void mo3890g(C15613h c15613h) {
            WindowInsets windowInsets = this.f3719c;
            if (windowInsets != null) {
                this.f3719c = windowInsets.replaceSystemWindowInsets(c15613h.f83544a, c15613h.f83545b, c15613h.f83546c, c15613h.f83547d);
            }
        }

        public b(C0758b2 c0758b2) {
            super(c0758b2);
            this.f3719c = c0758b2.m3882w();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final C0758b2 f3722a;

        /* JADX INFO: renamed from: b */
        public C15613h[] f3723b;

        public e() {
            this(new C0758b2((C0758b2) null));
        }

        /* JADX INFO: renamed from: a */
        public final void m3895a() {
            C15613h[] c15613hArr = this.f3723b;
            if (c15613hArr != null) {
                C15613h c15613hM3866f = c15613hArr[l.m3924c(1)];
                C15613h c15613hM3866f2 = this.f3723b[l.m3924c(2)];
                if (c15613hM3866f2 == null) {
                    c15613hM3866f2 = this.f3722a.m3866f(2);
                }
                if (c15613hM3866f == null) {
                    c15613hM3866f = this.f3722a.m3866f(1);
                }
                mo3890g(C15613h.m80135a(c15613hM3866f, c15613hM3866f2));
                C15613h c15613h = this.f3723b[l.m3924c(16)];
                if (c15613h != null) {
                    mo3892f(c15613h);
                }
                C15613h c15613h2 = this.f3723b[l.m3924c(32)];
                if (c15613h2 != null) {
                    mo3891d(c15613h2);
                }
                C15613h c15613h3 = this.f3723b[l.m3924c(64)];
                if (c15613h3 != null) {
                    mo3893h(c15613h3);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public C0758b2 mo3888b() {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo3894c(int i10, C15613h c15613h) {
            if (this.f3723b == null) {
                this.f3723b = new C15613h[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f3723b[l.m3924c(i11)] = c15613h;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void mo3891d(C15613h c15613h) {
        }

        /* JADX INFO: renamed from: e */
        public void mo3889e(C15613h c15613h) {
            throw null;
        }

        /* JADX INFO: renamed from: f */
        public void mo3892f(C15613h c15613h) {
        }

        /* JADX INFO: renamed from: g */
        public void mo3890g(C15613h c15613h) {
            throw null;
        }

        /* JADX INFO: renamed from: h */
        public void mo3893h(C15613h c15613h) {
        }

        public e(C0758b2 c0758b2) {
            this.f3722a = c0758b2;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$f */
    public static class f extends k {

        /* JADX INFO: renamed from: h */
        public static boolean f3724h = false;

        /* JADX INFO: renamed from: i */
        public static Method f3725i;

        /* JADX INFO: renamed from: j */
        public static Class<?> f3726j;

        /* JADX INFO: renamed from: k */
        public static Field f3727k;

        /* JADX INFO: renamed from: l */
        public static Field f3728l;

        /* JADX INFO: renamed from: c */
        public final WindowInsets f3729c;

        /* JADX INFO: renamed from: d */
        public C15613h[] f3730d;

        /* JADX INFO: renamed from: e */
        public C15613h f3731e;

        /* JADX INFO: renamed from: f */
        public C0758b2 f3732f;

        /* JADX INFO: renamed from: g */
        public C15613h f3733g;

        public f(C0758b2 c0758b2, f fVar) {
            this(c0758b2, new WindowInsets(fVar.f3729c));
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: u */
        private C15613h m3896u(int i10, boolean z10) {
            C15613h c15613hM80135a = C15613h.f83543e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    c15613hM80135a = C15613h.m80135a(c15613hM80135a, m3910v(i11, z10));
                }
            }
            return c15613hM80135a;
        }

        /* JADX INFO: renamed from: w */
        private C15613h m3897w() {
            C0758b2 c0758b2 = this.f3732f;
            return c0758b2 != null ? c0758b2.m3867g() : C15613h.f83543e;
        }

        /* JADX INFO: renamed from: x */
        private C15613h m3898x(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                C18237m.m88688a("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
                return null;
            }
            if (!f3724h) {
                m3899z();
            }
            Method method = f3725i;
            if (method != null && f3726j != null && f3727k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3727k.get(f3728l.get(objInvoke));
                    if (rect != null) {
                        return C15613h.m80137c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* JADX INFO: renamed from: z */
        private static void m3899z() {
            try {
                f3725i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3726j = cls;
                f3727k = cls.getDeclaredField("mVisibleInsets");
                f3728l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3727k.setAccessible(true);
                f3728l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f3724h = true;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: d */
        public void mo3900d(View view) {
            C15613h c15613hM3898x = m3898x(view);
            if (c15613hM3898x == null) {
                c15613hM3898x = C15613h.f83543e;
            }
            mo3908r(c15613hM3898x);
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: e */
        public void mo3901e(C0758b2 c0758b2) {
            c0758b2.m3880u(this.f3732f);
            c0758b2.m3879t(this.f3733g);
        }

        @Override // androidx.core.view.C0758b2.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f3733g, ((f) obj).f3733g);
            }
            return false;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: g */
        public C15613h mo3902g(int i10) {
            return m3896u(i10, false);
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: k */
        public final C15613h mo3903k() {
            if (this.f3731e == null) {
                this.f3731e = C15613h.m80136b(this.f3729c.getSystemWindowInsetLeft(), this.f3729c.getSystemWindowInsetTop(), this.f3729c.getSystemWindowInsetRight(), this.f3729c.getSystemWindowInsetBottom());
            }
            return this.f3731e;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: m */
        public C0758b2 mo3904m(int i10, int i11, int i12, int i13) {
            a aVar = new a(C0758b2.m3859x(this.f3729c));
            aVar.m3886d(C0758b2.m3858o(mo3903k(), i10, i11, i12, i13));
            aVar.m3885c(C0758b2.m3858o(mo3914i(), i10, i11, i12, i13));
            return aVar.m3883a();
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: o */
        public boolean mo3905o() {
            return this.f3729c.isRound();
        }

        @Override // androidx.core.view.C0758b2.k
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: p */
        public boolean mo3906p(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !m3911y(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: q */
        public void mo3907q(C15613h[] c15613hArr) {
            this.f3730d = c15613hArr;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: r */
        public void mo3908r(C15613h c15613h) {
            this.f3733g = c15613h;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: s */
        public void mo3909s(C0758b2 c0758b2) {
            this.f3732f = c0758b2;
        }

        /* JADX INFO: renamed from: v */
        public C15613h m3910v(int i10, boolean z10) {
            C15613h c15613hM3867g;
            int i11;
            if (i10 == 1) {
                return z10 ? C15613h.m80136b(0, Math.max(m3897w().f83545b, mo3903k().f83545b), 0, 0) : C15613h.m80136b(0, mo3903k().f83545b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    C15613h c15613hM3897w = m3897w();
                    C15613h c15613hMo3914i = mo3914i();
                    return C15613h.m80136b(Math.max(c15613hM3897w.f83544a, c15613hMo3914i.f83544a), 0, Math.max(c15613hM3897w.f83546c, c15613hMo3914i.f83546c), Math.max(c15613hM3897w.f83547d, c15613hMo3914i.f83547d));
                }
                C15613h c15613hMo3903k = mo3903k();
                C0758b2 c0758b2 = this.f3732f;
                c15613hM3867g = c0758b2 != null ? c0758b2.m3867g() : null;
                int iMin = c15613hMo3903k.f83547d;
                if (c15613hM3867g != null) {
                    iMin = Math.min(iMin, c15613hM3867g.f83547d);
                }
                return C15613h.m80136b(c15613hMo3903k.f83544a, 0, c15613hMo3903k.f83546c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return mo3920j();
                }
                if (i10 == 32) {
                    return mo3919h();
                }
                if (i10 == 64) {
                    return mo3921l();
                }
                if (i10 != 128) {
                    return C15613h.f83543e;
                }
                C0758b2 c0758b3 = this.f3732f;
                C0822r c0822rM3865e = c0758b3 != null ? c0758b3.m3865e() : mo3918f();
                return c0822rM3865e != null ? C15613h.m80136b(c0822rM3865e.m4280b(), c0822rM3865e.m4282d(), c0822rM3865e.m4281c(), c0822rM3865e.m4279a()) : C15613h.f83543e;
            }
            C15613h[] c15613hArr = this.f3730d;
            c15613hM3867g = c15613hArr != null ? c15613hArr[l.m3924c(8)] : null;
            if (c15613hM3867g != null) {
                return c15613hM3867g;
            }
            C15613h c15613hMo3903k2 = mo3903k();
            C15613h c15613hM3897w2 = m3897w();
            int i12 = c15613hMo3903k2.f83547d;
            if (i12 > c15613hM3897w2.f83547d) {
                return C15613h.m80136b(0, 0, 0, i12);
            }
            C15613h c15613h = this.f3733g;
            return (c15613h == null || c15613h.equals(C15613h.f83543e) || (i11 = this.f3733g.f83547d) <= c15613hM3897w2.f83547d) ? C15613h.f83543e : C15613h.m80136b(0, 0, 0, i11);
        }

        /* JADX INFO: renamed from: y */
        public boolean m3911y(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !m3910v(i10, false).equals(C15613h.f83543e);
        }

        public f(C0758b2 c0758b2, WindowInsets windowInsets) {
            super(c0758b2);
            this.f3731e = null;
            this.f3729c = windowInsets;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$g */
    public static class g extends f {

        /* JADX INFO: renamed from: m */
        public C15613h f3734m;

        public g(C0758b2 c0758b2, g gVar) {
            super(c0758b2, gVar);
            this.f3734m = null;
            this.f3734m = gVar.f3734m;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: b */
        public C0758b2 mo3912b() {
            return C0758b2.m3859x(this.f3729c.consumeStableInsets());
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: c */
        public C0758b2 mo3913c() {
            return C0758b2.m3859x(this.f3729c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: i */
        public final C15613h mo3914i() {
            if (this.f3734m == null) {
                this.f3734m = C15613h.m80136b(this.f3729c.getStableInsetLeft(), this.f3729c.getStableInsetTop(), this.f3729c.getStableInsetRight(), this.f3729c.getStableInsetBottom());
            }
            return this.f3734m;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: n */
        public boolean mo3915n() {
            return this.f3729c.isConsumed();
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: t */
        public void mo3916t(C15613h c15613h) {
            this.f3734m = c15613h;
        }

        public g(C0758b2 c0758b2, WindowInsets windowInsets) {
            super(c0758b2, windowInsets);
            this.f3734m = null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$i */
    public static class i extends h {

        /* JADX INFO: renamed from: n */
        public C15613h f3735n;

        /* JADX INFO: renamed from: o */
        public C15613h f3736o;

        /* JADX INFO: renamed from: p */
        public C15613h f3737p;

        public i(C0758b2 c0758b2, WindowInsets windowInsets) {
            super(c0758b2, windowInsets);
            this.f3735n = null;
            this.f3736o = null;
            this.f3737p = null;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: h */
        public C15613h mo3919h() {
            if (this.f3736o == null) {
                this.f3736o = C15613h.m80138d(this.f3729c.getMandatorySystemGestureInsets());
            }
            return this.f3736o;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: j */
        public C15613h mo3920j() {
            if (this.f3735n == null) {
                this.f3735n = C15613h.m80138d(this.f3729c.getSystemGestureInsets());
            }
            return this.f3735n;
        }

        @Override // androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: l */
        public C15613h mo3921l() {
            if (this.f3737p == null) {
                this.f3737p = C15613h.m80138d(this.f3729c.getTappableElementInsets());
            }
            return this.f3737p;
        }

        @Override // androidx.core.view.C0758b2.f, androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: m */
        public C0758b2 mo3904m(int i10, int i11, int i12, int i13) {
            return C0758b2.m3859x(this.f3729c.inset(i10, i11, i12, i13));
        }

        @Override // androidx.core.view.C0758b2.g, androidx.core.view.C0758b2.k
        /* JADX INFO: renamed from: t */
        public void mo3916t(C15613h c15613h) {
        }

        public i(C0758b2 c0758b2, i iVar) {
            super(c0758b2, iVar);
            this.f3735n = null;
            this.f3736o = null;
            this.f3737p = null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$c */
    public static class c extends e {

        /* JADX INFO: renamed from: c */
        public final WindowInsets.Builder f3721c;

        public c(C0758b2 c0758b2) {
            super(c0758b2);
            WindowInsets windowInsetsM3882w = c0758b2.m3882w();
            this.f3721c = windowInsetsM3882w != null ? C0789i2.m4192a(windowInsetsM3882w) : C0793j2.m4211a();
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: b */
        public C0758b2 mo3888b() {
            m3895a();
            C0758b2 c0758b2M3859x = C0758b2.m3859x(this.f3721c.build());
            c0758b2M3859x.m3878s(this.f3723b);
            return c0758b2M3859x;
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: d */
        public void mo3891d(C15613h c15613h) {
            this.f3721c.setMandatorySystemGestureInsets(c15613h.m80139e());
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: e */
        public void mo3889e(C15613h c15613h) {
            this.f3721c.setStableInsets(c15613h.m80139e());
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: f */
        public void mo3892f(C15613h c15613h) {
            this.f3721c.setSystemGestureInsets(c15613h.m80139e());
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: g */
        public void mo3890g(C15613h c15613h) {
            this.f3721c.setSystemWindowInsets(c15613h.m80139e());
        }

        @Override // androidx.core.view.C0758b2.e
        /* JADX INFO: renamed from: h */
        public void mo3893h(C15613h c15613h) {
            this.f3721c.setTappableElementInsets(c15613h.m80139e());
        }

        public c() {
            this.f3721c = C0793j2.m4211a();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b2$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final e f3714a;

        public a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f3714a = new d();
            } else if (i10 >= 29) {
                this.f3714a = new c();
            } else {
                this.f3714a = new b();
            }
        }

        /* JADX INFO: renamed from: a */
        public C0758b2 m3883a() {
            return this.f3714a.mo3888b();
        }

        /* JADX INFO: renamed from: b */
        public a m3884b(int i10, C15613h c15613h) {
            this.f3714a.mo3894c(i10, c15613h);
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: c */
        public a m3885c(C15613h c15613h) {
            this.f3714a.mo3889e(c15613h);
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: d */
        public a m3886d(C15613h c15613h) {
            this.f3714a.mo3890g(c15613h);
            return this;
        }

        public a(C0758b2 c0758b2) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f3714a = new d(c0758b2);
            } else if (i10 >= 29) {
                this.f3714a = new c(c0758b2);
            } else {
                this.f3714a = new b(c0758b2);
            }
        }
    }

    public C0758b2(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f3713a = new j(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f3713a = new i(this, windowInsets);
        } else if (i10 >= 28) {
            this.f3713a = new h(this, windowInsets);
        } else {
            this.f3713a = new g(this, windowInsets);
        }
    }
}
