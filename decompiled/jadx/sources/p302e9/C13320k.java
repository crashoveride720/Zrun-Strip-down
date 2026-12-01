package p302e9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C8201c;
import com.bumptech.glide.C8202d;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.request.target.InterfaceC8237j;
import com.bumptech.glide.request.target.Target;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p327f9.InterfaceC13633g;
import p365h9.C14192g;
import p365h9.C14197l;
import p390i9.AbstractC14575c;
import p390i9.C14574b;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;
import p510o8.AbstractC16711j;
import p510o8.C16712k;
import p510o8.C16718q;
import p510o8.InterfaceC16723v;
import p614rp.C18248r0;
import p724x8.C20100f;

/* JADX INFO: renamed from: e9.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C13320k<R> implements InterfaceC13314e, InterfaceC8237j, InterfaceC13319j {

    /* JADX INFO: renamed from: E */
    public static final boolean f75016E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A */
    public int f75017A;

    /* JADX INFO: renamed from: B */
    public int f75018B;

    /* JADX INFO: renamed from: C */
    public boolean f75019C;

    /* JADX INFO: renamed from: D */
    public RuntimeException f75020D;

    /* JADX INFO: renamed from: a */
    public int f75021a;

    /* JADX INFO: renamed from: b */
    public final String f75022b;

    /* JADX INFO: renamed from: c */
    public final AbstractC14575c f75023c;

    /* JADX INFO: renamed from: d */
    public final Object f75024d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13317h<R> f75025e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC13315f f75026f;

    /* JADX INFO: renamed from: g */
    public final Context f75027g;

    /* JADX INFO: renamed from: h */
    public final C8202d f75028h;

    /* JADX INFO: renamed from: i */
    public final Object f75029i;

    /* JADX INFO: renamed from: j */
    public final Class<R> f75030j;

    /* JADX INFO: renamed from: k */
    public final AbstractC13310a<?> f75031k;

    /* JADX INFO: renamed from: l */
    public final int f75032l;

    /* JADX INFO: renamed from: m */
    public final int f75033m;

    /* JADX INFO: renamed from: n */
    public final EnumC8205g f75034n;

    /* JADX INFO: renamed from: o */
    public final Target<R> f75035o;

    /* JADX INFO: renamed from: p */
    public final List<InterfaceC13317h<R>> f75036p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC13633g<? super R> f75037q;

    /* JADX INFO: renamed from: r */
    public final Executor f75038r;

    /* JADX INFO: renamed from: s */
    public InterfaceC16723v<R> f75039s;

    /* JADX INFO: renamed from: t */
    public C16712k.d f75040t;

    /* JADX INFO: renamed from: u */
    public long f75041u;

    /* JADX INFO: renamed from: v */
    public volatile C16712k f75042v;

    /* JADX INFO: renamed from: w */
    public a f75043w;

    /* JADX INFO: renamed from: x */
    public Drawable f75044x;

    /* JADX INFO: renamed from: y */
    public Drawable f75045y;

    /* JADX INFO: renamed from: z */
    public Drawable f75046z;

    /* JADX INFO: renamed from: e9.k$a */
    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public C13320k(Context context, C8202d c8202d, Object obj, Object obj2, Class<R> cls, AbstractC13310a<?> abstractC13310a, int i10, int i11, EnumC8205g enumC8205g, Target<R> target, InterfaceC13317h<R> interfaceC13317h, List<InterfaceC13317h<R>> list, InterfaceC13315f interfaceC13315f, C16712k c16712k, InterfaceC13633g<? super R> interfaceC13633g, Executor executor) {
        this.f75022b = f75016E ? String.valueOf(super.hashCode()) : null;
        this.f75023c = AbstractC14575c.m75887a();
        this.f75024d = obj;
        this.f75027g = context;
        this.f75028h = c8202d;
        this.f75029i = obj2;
        this.f75030j = cls;
        this.f75031k = abstractC13310a;
        this.f75032l = i10;
        this.f75033m = i11;
        this.f75034n = enumC8205g;
        this.f75035o = target;
        this.f75025e = interfaceC13317h;
        this.f75036p = list;
        this.f75026f = interfaceC13315f;
        this.f75042v = c16712k;
        this.f75037q = interfaceC13633g;
        this.f75038r = executor;
        this.f75043w = a.PENDING;
        if (this.f75020D == null && c8202d.m43572g().m43575a(C8201c.c.class)) {
            this.f75020D = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX INFO: renamed from: u */
    public static int m71672u(int i10, float f10) {
        return i10 == Integer.MIN_VALUE ? i10 : Math.round(f10 * i10);
    }

    /* JADX INFO: renamed from: x */
    public static <R> C13320k<R> m71673x(Context context, C8202d c8202d, Object obj, Object obj2, Class<R> cls, AbstractC13310a<?> abstractC13310a, int i10, int i11, EnumC8205g enumC8205g, Target<R> target, InterfaceC13317h<R> interfaceC13317h, List<InterfaceC13317h<R>> list, InterfaceC13315f interfaceC13315f, C16712k c16712k, InterfaceC13633g<? super R> interfaceC13633g, Executor executor) {
        return new C13320k<>(context, c8202d, obj, obj2, cls, abstractC13310a, i10, i11, enumC8205g, target, interfaceC13317h, list, interfaceC13315f, c16712k, interfaceC13633g, executor);
    }

    /* JADX INFO: renamed from: A */
    public final void m71674A() {
        if (m71677k()) {
            Drawable drawableM71682p = this.f75029i == null ? m71682p() : null;
            if (drawableM71682p == null) {
                drawableM71682p = m71681o();
            }
            if (drawableM71682p == null) {
                drawableM71682p = m71683q();
            }
            this.f75035o.onLoadFailed(drawableM71682p);
        }
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: a */
    public boolean mo71644a() {
        boolean z10;
        synchronized (this.f75024d) {
            z10 = this.f75043w == a.COMPLETE;
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13319j
    /* JADX INFO: renamed from: b */
    public void mo71669b(C16718q c16718q) {
        m71689y(c16718q, 5);
    }

    @Override // p302e9.InterfaceC13314e
    public void begin() {
        synchronized (this.f75024d) {
            try {
                m71675i();
                this.f75023c.mo75889c();
                this.f75041u = C14192g.m74640b();
                Object obj = this.f75029i;
                if (obj == null) {
                    if (C14197l.m74679v(this.f75032l, this.f75033m)) {
                        this.f75017A = this.f75032l;
                        this.f75018B = this.f75033m;
                    }
                    m71689y(new C16718q("Received null model"), m71682p() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f75043w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    mo71670c(this.f75039s, EnumC15919a.MEMORY_CACHE, false);
                    return;
                }
                m71680n(obj);
                this.f75021a = C14574b.m75882b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f75043w = aVar3;
                if (C14197l.m74679v(this.f75032l, this.f75033m)) {
                    mo43734e(this.f75032l, this.f75033m);
                } else {
                    this.f75035o.getSize(this);
                }
                a aVar4 = this.f75043w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && m71677k()) {
                    this.f75035o.onLoadStarted(m71683q());
                }
                if (f75016E) {
                    m71686t("finished run method in " + C14192g.m74639a(this.f75041u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p302e9.InterfaceC13319j
    /* JADX INFO: renamed from: c */
    public void mo71670c(InterfaceC16723v<?> interfaceC16723v, EnumC15919a enumC15919a, boolean z10) {
        this.f75023c.mo75889c();
        InterfaceC16723v<?> interfaceC16723v2 = null;
        try {
            synchronized (this.f75024d) {
                try {
                    this.f75040t = null;
                    if (interfaceC16723v == null) {
                        mo71669b(new C16718q("Expected to receive a Resource<R> with an object of " + this.f75030j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC16723v.get();
                    try {
                        if (obj == null || !this.f75030j.isAssignableFrom(obj.getClass())) {
                            this.f75039s = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f75030j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(interfaceC16723v);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            mo71669b(new C16718q(sb2.toString()));
                        } else if (m71678l()) {
                            m71690z(interfaceC16723v, obj, enumC15919a, z10);
                            return;
                        } else {
                            this.f75039s = null;
                            this.f75043w = a.COMPLETE;
                            C14574b.m75886f("GlideRequest", this.f75021a);
                        }
                        this.f75042v.m83673l(interfaceC16723v);
                    } catch (Throwable th2) {
                        interfaceC16723v2 = interfaceC16723v;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (interfaceC16723v2 != null) {
                this.f75042v.m83673l(interfaceC16723v2);
            }
            throw th4;
        }
    }

    @Override // p302e9.InterfaceC13314e
    public void clear() {
        synchronized (this.f75024d) {
            try {
                m71675i();
                this.f75023c.mo75889c();
                a aVar = this.f75043w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                m71679m();
                InterfaceC16723v<R> interfaceC16723v = this.f75039s;
                if (interfaceC16723v != null) {
                    this.f75039s = null;
                } else {
                    interfaceC16723v = null;
                }
                if (m71676j()) {
                    this.f75035o.onLoadCleared(m71683q());
                }
                C14574b.m75886f("GlideRequest", this.f75021a);
                this.f75043w = aVar2;
                if (interfaceC16723v != null) {
                    this.f75042v.m83673l(interfaceC16723v);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: d */
    public boolean mo71647d(InterfaceC13314e interfaceC13314e) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        AbstractC13310a<?> abstractC13310a;
        EnumC8205g enumC8205g;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        AbstractC13310a<?> abstractC13310a2;
        EnumC8205g enumC8205g2;
        int size2;
        if (!(interfaceC13314e instanceof C13320k)) {
            return false;
        }
        synchronized (this.f75024d) {
            try {
                i10 = this.f75032l;
                i11 = this.f75033m;
                obj = this.f75029i;
                cls = this.f75030j;
                abstractC13310a = this.f75031k;
                enumC8205g = this.f75034n;
                List<InterfaceC13317h<R>> list = this.f75036p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C13320k c13320k = (C13320k) interfaceC13314e;
        synchronized (c13320k.f75024d) {
            try {
                i12 = c13320k.f75032l;
                i13 = c13320k.f75033m;
                obj2 = c13320k.f75029i;
                cls2 = c13320k.f75030j;
                abstractC13310a2 = c13320k.f75031k;
                enumC8205g2 = c13320k.f75034n;
                List<InterfaceC13317h<R>> list2 = c13320k.f75036p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return i10 == i12 && i11 == i13 && C14197l.m74661d(obj, obj2) && cls.equals(cls2) && C14197l.m74660c(abstractC13310a, abstractC13310a2) && enumC8205g == enumC8205g2 && size == size2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bumptech.glide.request.target.InterfaceC8237j
    /* JADX INFO: renamed from: e */
    public void mo43734e(int i10, int i11) throws Throwable {
        Object obj;
        C13320k<R> c13320k = this;
        c13320k.f75023c.mo75889c();
        Object obj2 = c13320k.f75024d;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = f75016E;
                    if (z10) {
                        c13320k.m71686t("Got onSizeReady in " + C14192g.m74639a(c13320k.f75041u));
                    }
                    if (c13320k.f75043w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        c13320k.f75043w = aVar;
                        float fM71581B = c13320k.f75031k.m71581B();
                        c13320k.f75017A = m71672u(i10, fM71581B);
                        c13320k.f75018B = m71672u(i11, fM71581B);
                        if (z10) {
                            c13320k.m71686t("finished setup for calling load in " + C14192g.m74639a(c13320k.f75041u));
                        }
                        C16712k c16712k = c13320k.f75042v;
                        C8202d c8202d = c13320k.f75028h;
                        try {
                            Object obj3 = c13320k.f75029i;
                            InterfaceC15924f interfaceC15924fM71580A = c13320k.f75031k.m71580A();
                            try {
                                int i12 = c13320k.f75017A;
                                int i13 = c13320k.f75018B;
                                Class<?> clsM71643z = c13320k.f75031k.m71643z();
                                Class<R> cls = c13320k.f75030j;
                                try {
                                    EnumC8205g enumC8205g = c13320k.f75034n;
                                    AbstractC16711j abstractC16711jM71627n = c13320k.f75031k.m71627n();
                                    Map<Class<?>, InterfaceC15931m<?>> mapM71583D = c13320k.f75031k.m71583D();
                                    boolean zM71593O = c13320k.f75031k.m71593O();
                                    boolean zM71590K = c13320k.f75031k.m71590K();
                                    C15927i c15927iM71637t = c13320k.f75031k.m71637t();
                                    boolean zM71588I = c13320k.f75031k.m71588I();
                                    boolean zM71585F = c13320k.f75031k.m71585F();
                                    boolean zM71584E = c13320k.f75031k.m71584E();
                                    boolean zM71636s = c13320k.f75031k.m71636s();
                                    Executor executor = c13320k.f75038r;
                                    Object obj4 = obj2;
                                    try {
                                        c13320k.f75040t = c16712k.m83669g(c8202d, obj3, interfaceC15924fM71580A, i12, i13, clsM71643z, cls, enumC8205g, abstractC16711jM71627n, mapM71583D, zM71593O, zM71590K, c15927iM71637t, zM71588I, zM71585F, zM71584E, zM71636s, c13320k, executor);
                                        if (c13320k.f75043w != aVar) {
                                            c13320k.f75040t = null;
                                        }
                                        if (z10) {
                                            c13320k.m71686t("finished onSizeReady in " + C14192g.m74639a(c13320k.f75041u));
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj4;
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = c13320k;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = obj2;
            }
        }
    }

    @Override // p302e9.InterfaceC13319j
    /* JADX INFO: renamed from: f */
    public Object mo71671f() {
        this.f75023c.mo75889c();
        return this.f75024d;
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: g */
    public boolean mo71650g() {
        boolean z10;
        synchronized (this.f75024d) {
            z10 = this.f75043w == a.CLEARED;
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: h */
    public boolean mo71651h() {
        boolean z10;
        synchronized (this.f75024d) {
            z10 = this.f75043w == a.COMPLETE;
        }
        return z10;
    }

    /* JADX INFO: renamed from: i */
    public final void m71675i() {
        if (this.f75019C) {
            C18248r0.m88772a("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // p302e9.InterfaceC13314e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f75024d) {
            try {
                a aVar = this.f75043w;
                z10 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m71676j() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        return interfaceC13315f == null || interfaceC13315f.mo71652i(this);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m71677k() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        return interfaceC13315f == null || interfaceC13315f.mo71648e(this);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m71678l() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        return interfaceC13315f == null || interfaceC13315f.mo71649f(this);
    }

    /* JADX INFO: renamed from: m */
    public final void m71679m() {
        m71675i();
        this.f75023c.mo75889c();
        this.f75035o.removeCallback(this);
        C16712k.d dVar = this.f75040t;
        if (dVar != null) {
            dVar.m83679a();
            this.f75040t = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m71680n(Object obj) {
        List<InterfaceC13317h<R>> list = this.f75036p;
        if (list == null) {
            return;
        }
        for (InterfaceC13317h<R> interfaceC13317h : list) {
            if (interfaceC13317h instanceof AbstractC13312c) {
                ((AbstractC13312c) interfaceC13317h).m71658a(obj);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final Drawable m71681o() {
        if (this.f75044x == null) {
            Drawable drawableM71631p = this.f75031k.m71631p();
            this.f75044x = drawableM71631p;
            if (drawableM71631p == null && this.f75031k.m71629o() > 0) {
                this.f75044x = m71685s(this.f75031k.m71629o());
            }
        }
        return this.f75044x;
    }

    /* JADX INFO: renamed from: p */
    public final Drawable m71682p() {
        if (this.f75046z == null) {
            Drawable drawableM71633q = this.f75031k.m71633q();
            this.f75046z = drawableM71633q;
            if (drawableM71633q == null && this.f75031k.m71635r() > 0) {
                this.f75046z = m71685s(this.f75031k.m71635r());
            }
        }
        return this.f75046z;
    }

    @Override // p302e9.InterfaceC13314e
    public void pause() {
        synchronized (this.f75024d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final Drawable m71683q() {
        if (this.f75045y == null) {
            Drawable drawableM71640w = this.f75031k.m71640w();
            this.f75045y = drawableM71640w;
            if (drawableM71640w == null && this.f75031k.m71641x() > 0) {
                this.f75045y = m71685s(this.f75031k.m71641x());
            }
        }
        return this.f75045y;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m71684r() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        return interfaceC13315f == null || !interfaceC13315f.getRoot().mo71644a();
    }

    /* JADX INFO: renamed from: s */
    public final Drawable m71685s(int i10) {
        return C20100f.m95303a(this.f75027g, i10, this.f75031k.m71582C() != null ? this.f75031k.m71582C() : this.f75027g.getTheme());
    }

    /* JADX INFO: renamed from: t */
    public final void m71686t(String str) {
        Log.v("GlideRequest", str + " this: " + this.f75022b);
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.f75024d) {
            obj = this.f75029i;
            cls = this.f75030j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    /* JADX INFO: renamed from: v */
    public final void m71687v() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        if (interfaceC13315f != null) {
            interfaceC13315f.mo71645b(this);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m71688w() {
        InterfaceC13315f interfaceC13315f = this.f75026f;
        if (interfaceC13315f != null) {
            interfaceC13315f.mo71646c(this);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m71689y(C16718q c16718q, int i10) {
        boolean zOnLoadFailed;
        this.f75023c.mo75889c();
        synchronized (this.f75024d) {
            try {
                c16718q.m83718k(this.f75020D);
                int iM43573h = this.f75028h.m43573h();
                if (iM43573h <= i10) {
                    Log.w("Glide", "Load failed for [" + this.f75029i + "] with dimensions [" + this.f75017A + "x" + this.f75018B + "]", c16718q);
                    if (iM43573h <= 4) {
                        c16718q.m83714g("Glide");
                    }
                }
                this.f75040t = null;
                this.f75043w = a.FAILED;
                m71687v();
                boolean z10 = true;
                this.f75019C = true;
                try {
                    List<InterfaceC13317h<R>> list = this.f75036p;
                    if (list != null) {
                        Iterator<InterfaceC13317h<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(c16718q, this.f75029i, this.f75035o, m71684r());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    InterfaceC13317h<R> interfaceC13317h = this.f75025e;
                    if (interfaceC13317h == null || !interfaceC13317h.onLoadFailed(c16718q, this.f75029i, this.f75035o, m71684r())) {
                        z10 = false;
                    }
                    if (!(zOnLoadFailed | z10)) {
                        m71674A();
                    }
                    this.f75019C = false;
                    C14574b.m75886f("GlideRequest", this.f75021a);
                } catch (Throwable th2) {
                    this.f75019C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m71690z(InterfaceC16723v<R> interfaceC16723v, R r10, EnumC15919a enumC15919a, boolean z10) {
        boolean z11;
        boolean z12;
        boolean zM71684r = m71684r();
        this.f75043w = a.COMPLETE;
        this.f75039s = interfaceC16723v;
        if (this.f75028h.m43573h() <= 3) {
            Log.d("Glide", "Finished loading " + r10.getClass().getSimpleName() + " from " + enumC15919a + " for " + this.f75029i + " with size [" + this.f75017A + "x" + this.f75018B + "] in " + C14192g.m74639a(this.f75041u) + " ms");
        }
        m71688w();
        boolean z13 = true;
        this.f75019C = true;
        try {
            List<InterfaceC13317h<R>> list = this.f75036p;
            if (list != null) {
                z11 = false;
                for (InterfaceC13317h<R> interfaceC13317h : list) {
                    R r11 = r10;
                    EnumC15919a enumC15919a2 = enumC15919a;
                    boolean zOnResourceReady = interfaceC13317h.onResourceReady(r11, this.f75029i, this.f75035o, enumC15919a2, zM71684r) | z11;
                    if (interfaceC13317h instanceof AbstractC13312c) {
                        z12 = z10;
                        zOnResourceReady |= ((AbstractC13312c) interfaceC13317h).m71659b(r11, this.f75029i, this.f75035o, enumC15919a2, zM71684r, z12);
                    } else {
                        z12 = z10;
                    }
                    enumC15919a = enumC15919a2;
                    z10 = z12;
                    z11 = zOnResourceReady;
                    r10 = r11;
                }
            } else {
                z11 = false;
            }
            R r12 = r10;
            EnumC15919a enumC15919a3 = enumC15919a;
            InterfaceC13317h<R> interfaceC13317h2 = this.f75025e;
            if (interfaceC13317h2 == null || !interfaceC13317h2.onResourceReady(r12, this.f75029i, this.f75035o, enumC15919a3, zM71684r)) {
                z13 = false;
            }
            if (!(z13 | z11)) {
                this.f75035o.onResourceReady(r12, this.f75037q.mo72698a(enumC15919a3, zM71684r));
            }
            this.f75019C = false;
            C14574b.m75886f("GlideRequest", this.f75021a);
        } catch (Throwable th2) {
            this.f75019C = false;
            throw th2;
        }
    }
}
