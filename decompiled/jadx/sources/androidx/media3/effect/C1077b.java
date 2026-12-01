package androidx.media3.effect;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.media3.common.C1072a;
import androidx.media3.effect.C1077b;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.C17586t;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18632r;
import p631t2.InterfaceC18631q0;
import p718x2.C19845e;
import p718x2.C19874l;
import p718x2.InterfaceC19881m2;

/* JADX INFO: renamed from: androidx.media3.effect.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1077b extends AbstractC1091p {

    /* JADX INFO: renamed from: d */
    public final Queue<a> f4833d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17584s f4834e;

    /* JADX INFO: renamed from: f */
    public final boolean f4835f;

    /* JADX INFO: renamed from: g */
    public InterfaceC19881m2 f4836g;

    /* JADX INFO: renamed from: h */
    public C17586t f4837h;

    /* JADX INFO: renamed from: i */
    public int f4838i;

    /* JADX INFO: renamed from: j */
    public boolean f4839j;

    /* JADX INFO: renamed from: k */
    public boolean f4840k;

    /* JADX INFO: renamed from: androidx.media3.effect.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Bitmap f4841a;

        /* JADX INFO: renamed from: b */
        public final C17582r f4842b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18631q0 f4843c;

        public a(Bitmap bitmap, C17582r c17582r, InterfaceC18631q0 interfaceC18631q0) {
            this.f4841a = bitmap;
            this.f4842b = c17582r;
            this.f4843c = interfaceC18631q0;
        }
    }

    public C1077b(InterfaceC17584s interfaceC17584s, C1093r c1093r, boolean z10) {
        super(c1093r);
        this.f4834e = interfaceC17584s;
        this.f4833d = new LinkedBlockingQueue();
        this.f4835f = z10;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m5587r(C1077b c1077b) throws C18632r.a {
        C17586t c17586t = c1077b.f4837h;
        if (c17586t != null) {
            c17586t.m85840a();
        }
        c1077b.f4833d.clear();
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m5588s(C1077b c1077b) throws C17581q0 {
        c1077b.f4838i++;
        c1077b.m5598v();
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m5589t(C1077b c1077b, Bitmap bitmap, C17582r c17582r, InterfaceC18631q0 interfaceC18631q0) throws C17581q0 {
        c1077b.m5599w(bitmap, c17582r, interfaceC18631q0);
        c1077b.f4839j = false;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m5590u(C1077b c1077b) {
        if (!c1077b.f4833d.isEmpty()) {
            c1077b.f4839j = true;
        } else {
            ((InterfaceC19881m2) C18598a.m90016e(c1077b.f4836g)).mo5578g();
            C19874l.m94509e("BitmapTextureManager", "SignalEOS", Long.MIN_VALUE);
        }
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: d */
    public void mo5591d() throws C17581q0 {
        this.f4833d.clear();
        this.f4840k = false;
        this.f4839j = false;
        this.f4838i = 0;
        C17586t c17586t = this.f4837h;
        if (c17586t != null) {
            try {
                c17586t.m85840a();
                this.f4837h = null;
            } catch (C18632r.a e10) {
                throw C17581q0.m85838a(e10);
            }
        }
        super.mo5591d();
    }

    @Override // androidx.media3.effect.InterfaceC1084i.b
    /* JADX INFO: renamed from: e */
    public void mo5592e() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.h
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C17581q0 {
                C1077b.m5588s(this.f98688a);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: g */
    public int mo5593g() {
        return 0;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: h */
    public void mo5594h(final Bitmap bitmap, final C17582r c17582r, final InterfaceC18631q0 interfaceC18631q0) {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.g
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C17581q0 {
                C1077b.m5589t(this.f98680a, bitmap, c17582r, interfaceC18631q0);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: k */
    public void mo5595k() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.i
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C18632r.a {
                C1077b.m5587r(this.f98696a);
            }
        });
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: p */
    public void mo5596p(InterfaceC1084i interfaceC1084i) {
        C18598a.m90018g(interfaceC1084i instanceof InterfaceC19881m2);
        this.f4838i = 0;
        this.f4836g = (InterfaceC19881m2) interfaceC1084i;
    }

    @Override // androidx.media3.effect.AbstractC1091p
    /* JADX INFO: renamed from: q */
    public void mo5597q() {
        this.f5010a.m5764j(new C1093r.b() { // from class: x2.f
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                C1077b.m5590u(this.f98674a);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final void m5598v() throws C17581q0 {
        if (this.f4833d.isEmpty() || this.f4838i == 0) {
            return;
        }
        a aVarElement = this.f4833d.element();
        C17582r c17582r = aVarElement.f4842b;
        InterfaceC18631q0 interfaceC18631q0 = aVarElement.f4843c;
        C18598a.m90018g(aVarElement.f4843c.hasNext());
        long next = aVarElement.f4842b.f89705b + interfaceC18631q0.next();
        if (!this.f4840k) {
            this.f4840k = true;
            m5600x(c17582r, aVarElement.f4841a);
        }
        this.f4838i--;
        ((InterfaceC19881m2) C18598a.m90016e(this.f4836g)).mo5581j(this.f4834e, (C17586t) C18598a.m90016e(this.f4837h), next);
        C19874l.m94510f("VideoFrameProcessor", "QueueBitmap", next, "%dx%d", Integer.valueOf(c17582r.f89704a.f4711v), Integer.valueOf(c17582r.f89704a.f4712w));
        if (aVarElement.f4843c.hasNext()) {
            return;
        }
        this.f4840k = false;
        this.f4833d.remove().f4841a.recycle();
        if (this.f4833d.isEmpty() && this.f4839j) {
            ((InterfaceC19881m2) C18598a.m90016e(this.f4836g)).mo5578g();
            C19874l.m94509e("BitmapTextureManager", "SignalEOS", Long.MIN_VALUE);
            this.f4839j = false;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m5599w(Bitmap bitmap, C17582r c17582r, InterfaceC18631q0 interfaceC18631q0) throws C17581q0 {
        C18598a.m90013b(interfaceC18631q0.hasNext(), "Bitmap queued but no timestamps provided.");
        this.f4833d.add(new a(bitmap, c17582r, interfaceC18631q0));
        m5598v();
    }

    /* JADX INFO: renamed from: x */
    public final void m5600x(C17582r c17582r, Bitmap bitmap) throws C17581q0 {
        try {
            C17586t c17586t = this.f4837h;
            if (c17586t != null) {
                c17586t.m85840a();
            }
            int iM90309s = C18632r.m90309s(bitmap);
            C1072a c1072a = c17582r.f89704a;
            this.f4837h = new C17586t(iM90309s, -1, -1, c1072a.f4711v, c1072a.f4712w);
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                ((InterfaceC19881m2) C18598a.m90016e(this.f4836g)).mo94517e(C19845e.m94497a(C18598a.m90016e(bitmap.getGainmap())));
            }
            if (this.f4835f) {
                ((InterfaceC19881m2) C18598a.m90016e(this.f4836g)).mo94515a();
            }
        } catch (C18632r.a e10) {
            throw C17581q0.m85838a(e10);
        }
    }
}
