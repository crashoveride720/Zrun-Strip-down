package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.request.target.AbstractC8238k;
import com.bumptech.glide.request.target.C8235h;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p302e9.AbstractC13310a;
import p302e9.C13311b;
import p302e9.C13316g;
import p302e9.C13318i;
import p302e9.C13320k;
import p302e9.C13321l;
import p302e9.InterfaceC13314e;
import p302e9.InterfaceC13315f;
import p302e9.InterfaceC13317h;
import p302e9.InterfaceFutureC13313d;
import p350g9.C13924a;
import p365h9.C14190e;
import p365h9.C14196k;
import p365h9.C14197l;
import p490n6.C16412h0;
import p510o8.AbstractC16711j;
import p614rp.C18229i;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.bumptech.glide.j */
/* JADX INFO: loaded from: classes3.dex */
public class C8208j<TranscodeType> extends AbstractC13310a<C8208j<TranscodeType>> implements Cloneable {

    /* JADX INFO: renamed from: O */
    public static final C13318i f39806O = new C13318i().m71613g(AbstractC16711j.f86785c).m71606b0(EnumC8205g.LOW).m71620j0(true);

    /* JADX INFO: renamed from: A */
    public final Context f39807A;

    /* JADX INFO: renamed from: B */
    public final ComponentCallbacks2C8209k f39808B;

    /* JADX INFO: renamed from: C */
    public final Class<TranscodeType> f39809C;

    /* JADX INFO: renamed from: D */
    public final ComponentCallbacks2C8200b f39810D;

    /* JADX INFO: renamed from: E */
    public final C8202d f39811E;

    /* JADX INFO: renamed from: F */
    public AbstractC8210l<?, ? super TranscodeType> f39812F;

    /* JADX INFO: renamed from: G */
    public Object f39813G;

    /* JADX INFO: renamed from: H */
    public List<InterfaceC13317h<TranscodeType>> f39814H;

    /* JADX INFO: renamed from: I */
    public C8208j<TranscodeType> f39815I;

    /* JADX INFO: renamed from: J */
    public C8208j<TranscodeType> f39816J;

    /* JADX INFO: renamed from: K */
    public Float f39817K;

    /* JADX INFO: renamed from: L */
    public boolean f39818L = true;

    /* JADX INFO: renamed from: M */
    public boolean f39819M;

    /* JADX INFO: renamed from: N */
    public boolean f39820N;

    /* JADX INFO: renamed from: com.bumptech.glide.j$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39821a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f39822b;

        static {
            int[] iArr = new int[EnumC8205g.values().length];
            f39822b = iArr;
            try {
                iArr[EnumC8205g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39822b[EnumC8205g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39822b[EnumC8205g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39822b[EnumC8205g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f39821a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f39821a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f39821a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f39821a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f39821a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f39821a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f39821a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f39821a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public C8208j(ComponentCallbacks2C8200b componentCallbacks2C8200b, ComponentCallbacks2C8209k componentCallbacks2C8209k, Class<TranscodeType> cls, Context context) {
        this.f39810D = componentCallbacks2C8200b;
        this.f39808B = componentCallbacks2C8209k;
        this.f39809C = cls;
        this.f39807A = context;
        this.f39812F = componentCallbacks2C8209k.m43642k(cls);
        this.f39811E = componentCallbacks2C8200b.m43557j();
        m43631z0(componentCallbacks2C8209k.m43640i());
        mo43621a(componentCallbacks2C8209k.m43641j());
    }

    /* JADX INFO: renamed from: A0 */
    public <Y extends Target<TranscodeType>> Y m43603A0(Y y10) {
        return (Y) m43605C0(y10, null, C14190e.m74637b());
    }

    /* JADX INFO: renamed from: B0 */
    public final <Y extends Target<TranscodeType>> Y m43604B0(Y y10, InterfaceC13317h<TranscodeType> interfaceC13317h, AbstractC13310a<?> abstractC13310a, Executor executor) {
        C14196k.m74656d(y10);
        if (!this.f39819M) {
            C16412h0.m82600a("You must call #load() before calling #into()");
            return null;
        }
        InterfaceC13314e interfaceC13314eM43626u0 = m43626u0(y10, interfaceC13317h, abstractC13310a, executor);
        InterfaceC13314e request = y10.getRequest();
        if (interfaceC13314eM43626u0.mo71647d(request) && !m43607E0(abstractC13310a, request)) {
            if (!((InterfaceC13314e) C14196k.m74656d(request)).isRunning()) {
                request.begin();
            }
            return y10;
        }
        this.f39808B.m43638g(y10);
        y10.setRequest(interfaceC13314eM43626u0);
        this.f39808B.m43654w(y10, interfaceC13314eM43626u0);
        return y10;
    }

    /* JADX INFO: renamed from: C0 */
    public <Y extends Target<TranscodeType>> Y m43605C0(Y y10, InterfaceC13317h<TranscodeType> interfaceC13317h, Executor executor) {
        return (Y) m43604B0(y10, interfaceC13317h, this, executor);
    }

    /* JADX INFO: renamed from: D0 */
    public AbstractC8238k<ImageView, TranscodeType> m43606D0(ImageView imageView) {
        AbstractC13310a abstractC13310aM71597S;
        C14197l.m74659b();
        C14196k.m74656d(imageView);
        if (!m71594P() && m71592N() && imageView.getScaleType() != null) {
            switch (a.f39821a[imageView.getScaleType().ordinal()]) {
                case 1:
                    abstractC13310aM71597S = clone().m71597S();
                    break;
                case 2:
                    abstractC13310aM71597S = clone().m71598T();
                    break;
                case 3:
                case 4:
                case 5:
                    abstractC13310aM71597S = clone().m71599U();
                    break;
                case 6:
                    abstractC13310aM71597S = clone().m71598T();
                    break;
                default:
                    abstractC13310aM71597S = this;
                    break;
            }
        } else {
            abstractC13310aM71597S = this;
        }
        return (AbstractC8238k) m43604B0(this.f39811E.m43566a(imageView, this.f39809C), null, abstractC13310aM71597S, C14190e.m74637b());
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m43607E0(AbstractC13310a<?> abstractC13310a, InterfaceC13314e interfaceC13314e) {
        return !abstractC13310a.m71588I() && interfaceC13314e.mo71651h();
    }

    /* JADX INFO: renamed from: F0 */
    public C8208j<TranscodeType> m43608F0(InterfaceC13317h<TranscodeType> interfaceC13317h) {
        if (m71586G()) {
            return clone().m43608F0(interfaceC13317h);
        }
        this.f39814H = null;
        return m43623r0(interfaceC13317h);
    }

    /* JADX INFO: renamed from: G0 */
    public C8208j<TranscodeType> m43609G0(Uri uri) {
        return m43614M0(uri, m43613L0(uri));
    }

    /* JADX INFO: renamed from: H0 */
    public C8208j<TranscodeType> m43610H0(Integer num) {
        return m43625t0(m43613L0(num));
    }

    /* JADX INFO: renamed from: I0 */
    public C8208j<TranscodeType> m43611I0(Object obj) {
        return m43613L0(obj);
    }

    /* JADX INFO: renamed from: K0 */
    public C8208j<TranscodeType> m43612K0(String str) {
        return m43613L0(str);
    }

    /* JADX INFO: renamed from: L0 */
    public final C8208j<TranscodeType> m43613L0(Object obj) {
        if (m71586G()) {
            return clone().m43613L0(obj);
        }
        this.f39813G = obj;
        this.f39819M = true;
        return m71612f0();
    }

    /* JADX INFO: renamed from: M0 */
    public final C8208j<TranscodeType> m43614M0(Uri uri, C8208j<TranscodeType> c8208j) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? c8208j : m43625t0(c8208j);
    }

    /* JADX INFO: renamed from: N0 */
    public final InterfaceC13314e m43615N0(Object obj, Target<TranscodeType> target, InterfaceC13317h<TranscodeType> interfaceC13317h, AbstractC13310a<?> abstractC13310a, InterfaceC13315f interfaceC13315f, AbstractC8210l<?, ? super TranscodeType> abstractC8210l, EnumC8205g enumC8205g, int i10, int i11, Executor executor) {
        Context context = this.f39807A;
        C8202d c8202d = this.f39811E;
        return C13320k.m71673x(context, c8202d, obj, this.f39813G, this.f39809C, abstractC13310a, i10, i11, enumC8205g, target, interfaceC13317h, this.f39814H, interfaceC13315f, c8202d.m43571f(), abstractC8210l.m43658b(), executor);
    }

    /* JADX INFO: renamed from: O0 */
    public Target<TranscodeType> m43616O0() {
        return m43617P0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: P0 */
    public Target<TranscodeType> m43617P0(int i10, int i11) {
        return m43603A0(C8235h.m43732b(this.f39808B, i10, i11));
    }

    /* JADX INFO: renamed from: Q0 */
    public InterfaceFutureC13313d<TranscodeType> m43618Q0() {
        return m43619R0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: R0 */
    public InterfaceFutureC13313d<TranscodeType> m43619R0(int i10, int i11) {
        C13316g c13316g = new C13316g(i10, i11);
        return (InterfaceFutureC13313d) m43605C0(c13316g, c13316g, C14190e.m74636a());
    }

    /* JADX INFO: renamed from: S0 */
    public C8208j<TranscodeType> m43620S0(AbstractC8210l<?, ? super TranscodeType> abstractC8210l) {
        if (m71586G()) {
            return clone().m43620S0(abstractC8210l);
        }
        this.f39812F = (AbstractC8210l) C14196k.m74656d(abstractC8210l);
        this.f39818L = false;
        return m71612f0();
    }

    @Override // p302e9.AbstractC13310a
    public boolean equals(Object obj) {
        if (obj instanceof C8208j) {
            C8208j c8208j = (C8208j) obj;
            if (super.equals(c8208j) && Objects.equals(this.f39809C, c8208j.f39809C) && this.f39812F.equals(c8208j.f39812F) && Objects.equals(this.f39813G, c8208j.f39813G) && Objects.equals(this.f39814H, c8208j.f39814H) && Objects.equals(this.f39815I, c8208j.f39815I) && Objects.equals(this.f39816J, c8208j.f39816J) && Objects.equals(this.f39817K, c8208j.f39817K) && this.f39818L == c8208j.f39818L && this.f39819M == c8208j.f39819M) {
                return true;
            }
        }
        return false;
    }

    @Override // p302e9.AbstractC13310a
    public int hashCode() {
        return C14197l.m74675r(this.f39819M, C14197l.m74675r(this.f39818L, C14197l.m74674q(this.f39817K, C14197l.m74674q(this.f39816J, C14197l.m74674q(this.f39815I, C14197l.m74674q(this.f39814H, C14197l.m74674q(this.f39813G, C14197l.m74674q(this.f39812F, C14197l.m74674q(this.f39809C, super.hashCode())))))))));
    }

    /* JADX INFO: renamed from: r0 */
    public C8208j<TranscodeType> m43623r0(InterfaceC13317h<TranscodeType> interfaceC13317h) {
        if (m71586G()) {
            return clone().m43623r0(interfaceC13317h);
        }
        if (interfaceC13317h != null) {
            if (this.f39814H == null) {
                this.f39814H = new ArrayList();
            }
            this.f39814H.add(interfaceC13317h);
        }
        return m71612f0();
    }

    @Override // p302e9.AbstractC13310a
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public C8208j<TranscodeType> mo43621a(AbstractC13310a<?> abstractC13310a) {
        C14196k.m74656d(abstractC13310a);
        return (C8208j) super.mo43621a(abstractC13310a);
    }

    /* JADX INFO: renamed from: t0 */
    public final C8208j<TranscodeType> m43625t0(C8208j<TranscodeType> c8208j) {
        return c8208j.m71622k0(this.f39807A.getTheme()).m71616h0(C13924a.m73699a(this.f39807A));
    }

    /* JADX INFO: renamed from: u0 */
    public final InterfaceC13314e m43626u0(Target<TranscodeType> target, InterfaceC13317h<TranscodeType> interfaceC13317h, AbstractC13310a<?> abstractC13310a, Executor executor) {
        return m43627v0(new Object(), target, interfaceC13317h, null, this.f39812F, abstractC13310a.m71642y(), abstractC13310a.m71639v(), abstractC13310a.m71638u(), abstractC13310a, executor);
    }

    /* JADX INFO: renamed from: v0 */
    public final InterfaceC13314e m43627v0(Object obj, Target<TranscodeType> target, InterfaceC13317h<TranscodeType> interfaceC13317h, InterfaceC13315f interfaceC13315f, AbstractC8210l<?, ? super TranscodeType> abstractC8210l, EnumC8205g enumC8205g, int i10, int i11, AbstractC13310a<?> abstractC13310a, Executor executor) {
        C13311b c13311b;
        InterfaceC13315f interfaceC13315f2;
        if (this.f39816J != null) {
            c13311b = new C13311b(obj, interfaceC13315f);
            interfaceC13315f2 = c13311b;
        } else {
            c13311b = null;
            interfaceC13315f2 = interfaceC13315f;
        }
        InterfaceC13314e interfaceC13314eM43628w0 = m43628w0(obj, target, interfaceC13317h, interfaceC13315f2, abstractC8210l, enumC8205g, i10, i11, abstractC13310a, executor);
        if (c13311b == null) {
            return interfaceC13314eM43628w0;
        }
        int iM71639v = this.f39816J.m71639v();
        int iM71638u = this.f39816J.m71638u();
        if (C14197l.m74679v(i10, i11) && !this.f39816J.m71595Q()) {
            iM71639v = abstractC13310a.m71639v();
            iM71638u = abstractC13310a.m71638u();
        }
        C8208j<TranscodeType> c8208j = this.f39816J;
        C13311b c13311b2 = c13311b;
        c13311b2.m71657n(interfaceC13314eM43628w0, c8208j.m43627v0(obj, target, interfaceC13317h, c13311b2, c8208j.f39812F, c8208j.m71642y(), iM71639v, iM71638u, this.f39816J, executor));
        return c13311b2;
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
    /* JADX INFO: renamed from: w0 */
    public final InterfaceC13314e m43628w0(Object obj, Target<TranscodeType> target, InterfaceC13317h<TranscodeType> interfaceC13317h, InterfaceC13315f interfaceC13315f, AbstractC8210l<?, ? super TranscodeType> abstractC8210l, EnumC8205g enumC8205g, int i10, int i11, AbstractC13310a<?> abstractC13310a, Executor executor) {
        C8208j<TranscodeType> c8208j = this.f39815I;
        if (c8208j == null) {
            if (this.f39817K == null) {
                return m43615N0(obj, target, interfaceC13317h, abstractC13310a, interfaceC13315f, abstractC8210l, enumC8205g, i10, i11, executor);
            }
            C13321l c13321l = new C13321l(obj, interfaceC13315f);
            c13321l.m71695m(m43615N0(obj, target, interfaceC13317h, abstractC13310a, c13321l, abstractC8210l, enumC8205g, i10, i11, executor), m43615N0(obj, target, interfaceC13317h, abstractC13310a.clone().m71618i0(this.f39817K.floatValue()), c13321l, abstractC8210l, m43630y0(enumC8205g), i10, i11, executor));
            return c13321l;
        }
        if (this.f39820N) {
            C18248r0.m88772a("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            return null;
        }
        AbstractC8210l<?, ? super TranscodeType> abstractC8210l2 = c8208j.f39818L ? abstractC8210l : c8208j.f39812F;
        EnumC8205g enumC8205gM71642y = c8208j.m71589J() ? this.f39815I.m71642y() : m43630y0(enumC8205g);
        int iM71639v = this.f39815I.m71639v();
        int iM71638u = this.f39815I.m71638u();
        if (C14197l.m74679v(i10, i11) && !this.f39815I.m71595Q()) {
            iM71639v = abstractC13310a.m71639v();
            iM71638u = abstractC13310a.m71638u();
        }
        C13321l c13321l2 = new C13321l(obj, interfaceC13315f);
        InterfaceC13314e interfaceC13314eM43615N0 = m43615N0(obj, target, interfaceC13317h, abstractC13310a, c13321l2, abstractC8210l, enumC8205g, i10, i11, executor);
        this.f39820N = true;
        C8208j c8208j2 = (C8208j<TranscodeType>) this.f39815I;
        InterfaceC13314e interfaceC13314eM43627v0 = c8208j2.m43627v0(obj, target, interfaceC13317h, c13321l2, abstractC8210l2, enumC8205gM71642y, iM71639v, iM71638u, c8208j2, executor);
        this.f39820N = false;
        c13321l2.m71695m(interfaceC13314eM43615N0, interfaceC13314eM43627v0);
        return c13321l2;
    }

    @Override // p302e9.AbstractC13310a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public C8208j<TranscodeType> clone() {
        C8208j<TranscodeType> c8208j = (C8208j) super.clone();
        c8208j.f39812F = c8208j.f39812F.clone();
        if (c8208j.f39814H != null) {
            c8208j.f39814H = new ArrayList(c8208j.f39814H);
        }
        C8208j<TranscodeType> c8208j2 = c8208j.f39815I;
        if (c8208j2 != null) {
            c8208j.f39815I = c8208j2.clone();
        }
        C8208j<TranscodeType> c8208j3 = c8208j.f39816J;
        if (c8208j3 != null) {
            c8208j.f39816J = c8208j3.clone();
        }
        return c8208j;
    }

    /* JADX INFO: renamed from: y0 */
    public final EnumC8205g m43630y0(EnumC8205g enumC8205g) {
        int i10 = a.f39822b[enumC8205g.ordinal()];
        if (i10 == 1) {
            return EnumC8205g.NORMAL;
        }
        if (i10 == 2) {
            return EnumC8205g.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC8205g.IMMEDIATE;
        }
        C18229i.m88596a("unknown priority: ", m71642y());
        return null;
    }

    @SuppressLint({"CheckResult"})
    /* JADX INFO: renamed from: z0 */
    public final void m43631z0(List<InterfaceC13317h<Object>> list) {
        Iterator<InterfaceC13317h<Object>> it = list.iterator();
        while (it.hasNext()) {
            m43623r0((InterfaceC13317h) it.next());
        }
    }
}
