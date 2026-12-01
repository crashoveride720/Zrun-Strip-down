package p029b7;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC1035j;
import no.InterfaceC16567l;
import p277d7.C13021b;
import p325f7.C13584b;
import p325f7.InterfaceC13586d;
import p348g7.C13879e;
import p348g7.C13884g0;
import p490n6.C16418l;
import p490n6.C16419m;
import p490n6.C16427u;
import p490n6.InterfaceC16420n;

/* JADX INFO: renamed from: b7.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1530k {

    /* JADX INFO: renamed from: a */
    public static final C16418l.c<InterfaceC13586d.a> f7106a = new C16418l.c<>(InterfaceC13586d.a.f76099b);

    /* JADX INFO: renamed from: b */
    public static final C16418l.c<Bitmap.Config> f7107b = new C16418l.c<>(C13884g0.m73649a());

    /* JADX INFO: renamed from: c */
    public static final C16418l.c<ColorSpace> f7108c = new C16418l.c<>(C13884g0.m73651c());

    /* JADX INFO: renamed from: d */
    public static final C16418l.c<Boolean> f7109d;

    /* JADX INFO: renamed from: e */
    public static final C16418l.c<AbstractC1035j> f7110e;

    /* JADX INFO: renamed from: f */
    public static final C16418l.c<Boolean> f7111f;

    /* JADX INFO: renamed from: g */
    public static final C16418l.c<Boolean> f7112g;

    static {
        Boolean bool = Boolean.TRUE;
        f7109d = new C16418l.c<>(bool);
        f7110e = new C16418l.c<>(null);
        f7111f = new C16418l.c<>(bool);
        f7112g = new C16418l.c<>(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16420n m8097a(int i10, C1525f c1525f) {
        return C16427u.m82656c(C13879e.m73626c(c1525f.m8015c(), i10));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC16420n m8098b(int i10, C1525f c1525f) {
        return C16427u.m82656c(C13879e.m73626c(c1525f.m8015c(), i10));
    }

    /* JADX INFO: renamed from: c */
    public static final C1525f.a m8099c(C1525f.a aVar, int i10) {
        return m8115s(aVar, m8112p(i10));
    }

    /* JADX INFO: renamed from: d */
    public static final C1525f.a m8100d(C1525f.a aVar, final int i10) {
        return aVar.m8043e(new InterfaceC16567l() { // from class: b7.i
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C1530k.m8097a(i10, (C1525f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m8101e(C1525f c1525f) {
        return ((Boolean) C16419m.m82637a(c1525f, f7111f)).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static final C16418l.c<Boolean> m8102f(C16418l.c.a aVar) {
        return f7112g;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m8103g(C1525f c1525f) {
        return ((Boolean) C16419m.m82637a(c1525f, f7112g)).booleanValue();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m8104h(C1536q c1536q) {
        return ((Boolean) C16419m.m82638b(c1536q, f7112g)).booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static final Bitmap.Config m8105i(C1525f c1525f) {
        return (Bitmap.Config) C16419m.m82637a(c1525f, f7107b);
    }

    /* JADX INFO: renamed from: j */
    public static final Bitmap.Config m8106j(C1536q c1536q) {
        return (Bitmap.Config) C16419m.m82638b(c1536q, f7107b);
    }

    /* JADX INFO: renamed from: k */
    public static final C16418l.c<Bitmap.Config> m8107k(C16418l.c.a aVar) {
        return f7107b;
    }

    /* JADX INFO: renamed from: l */
    public static final ColorSpace m8108l(C1536q c1536q) {
        return (ColorSpace) C16419m.m82638b(c1536q, f7108c);
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC1035j m8109m(C1525f c1525f) {
        return (AbstractC1035j) C16419m.m82637a(c1525f, f7110e);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m8110n(C1536q c1536q) {
        return ((Boolean) C16419m.m82638b(c1536q, f7109d)).booleanValue();
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC13586d.a m8111o(C1525f c1525f) {
        return (InterfaceC13586d.a) C16419m.m82637a(c1525f, f7106a);
    }

    /* JADX INFO: renamed from: p */
    public static final InterfaceC13586d.a m8112p(int i10) {
        if (i10 <= 0) {
            return InterfaceC13586d.a.f76099b;
        }
        return new C13584b.a(i10, false, 2, null);
    }

    /* JADX INFO: renamed from: q */
    public static final C1525f.a m8113q(C1525f.a aVar, final int i10) {
        return aVar.m8048j(new InterfaceC16567l() { // from class: b7.j
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C1530k.m8098b(i10, (C1525f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static final C1525f.a m8114r(C1525f.a aVar, ImageView imageView) {
        return aVar.m8054p(new C13021b(imageView));
    }

    /* JADX INFO: renamed from: s */
    public static final C1525f.a m8115s(C1525f.a aVar, InterfaceC13586d.a aVar2) {
        aVar.m8044f().m82635b(f7106a, aVar2);
        return aVar;
    }
}
