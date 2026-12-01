package p302e9;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p057b.p065d.C3573d;
import com.bumptech.glide.EnumC8205g;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;
import p302e9.AbstractC13310a;
import p350g9.C13926c;
import p365h9.C14187b;
import p365h9.C14196k;
import p365h9.C14197l;
import p477m8.C15925g;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;
import p490n6.C16412h0;
import p510o8.AbstractC16711j;
import p614rp.C18248r0;
import p677v8.AbstractC19258n;
import p677v8.C19249e0;
import p677v8.C19255k;
import p677v8.C19256l;
import p677v8.C19261q;
import p677v8.C19263s;
import p724x8.C20104j;
import p777z8.C21105c;
import p777z8.C21108f;
import p777z8.C21111i;

/* JADX INFO: renamed from: e9.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13310a<T extends AbstractC13310a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int f74964a;

    /* JADX INFO: renamed from: e */
    public Drawable f74968e;

    /* JADX INFO: renamed from: f */
    public int f74969f;

    /* JADX INFO: renamed from: g */
    public Drawable f74970g;

    /* JADX INFO: renamed from: h */
    public int f74971h;

    /* JADX INFO: renamed from: m */
    public boolean f74976m;

    /* JADX INFO: renamed from: o */
    public Drawable f74978o;

    /* JADX INFO: renamed from: p */
    public int f74979p;

    /* JADX INFO: renamed from: t */
    public boolean f74983t;

    /* JADX INFO: renamed from: u */
    public Resources.Theme f74984u;

    /* JADX INFO: renamed from: v */
    public boolean f74985v;

    /* JADX INFO: renamed from: w */
    public boolean f74986w;

    /* JADX INFO: renamed from: x */
    public boolean f74987x;

    /* JADX INFO: renamed from: z */
    public boolean f74989z;

    /* JADX INFO: renamed from: b */
    public float f74965b = 1.0f;

    /* JADX INFO: renamed from: c */
    public AbstractC16711j f74966c = AbstractC16711j.f86787e;

    /* JADX INFO: renamed from: d */
    public EnumC8205g f74967d = EnumC8205g.NORMAL;

    /* JADX INFO: renamed from: i */
    public boolean f74972i = true;

    /* JADX INFO: renamed from: j */
    public int f74973j = -1;

    /* JADX INFO: renamed from: k */
    public int f74974k = -1;

    /* JADX INFO: renamed from: l */
    public InterfaceC15924f f74975l = C13926c.m73704a();

    /* JADX INFO: renamed from: n */
    public boolean f74977n = true;

    /* JADX INFO: renamed from: q */
    public C15927i f74980q = new C15927i();

    /* JADX INFO: renamed from: r */
    public Map<Class<?>, InterfaceC15931m<?>> f74981r = new C14187b();

    /* JADX INFO: renamed from: s */
    public Class<?> f74982s = Object.class;

    /* JADX INFO: renamed from: y */
    public boolean f74988y = true;

    /* JADX INFO: renamed from: M */
    public static boolean m71579M(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: A */
    public final InterfaceC15924f m71580A() {
        return this.f74975l;
    }

    /* JADX INFO: renamed from: B */
    public final float m71581B() {
        return this.f74965b;
    }

    /* JADX INFO: renamed from: C */
    public final Resources.Theme m71582C() {
        return this.f74984u;
    }

    /* JADX INFO: renamed from: D */
    public final Map<Class<?>, InterfaceC15931m<?>> m71583D() {
        return this.f74981r;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m71584E() {
        return this.f74989z;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m71585F() {
        return this.f74986w;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m71586G() {
        return this.f74985v;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m71587H(AbstractC13310a<?> abstractC13310a) {
        return Float.compare(abstractC13310a.f74965b, this.f74965b) == 0 && this.f74969f == abstractC13310a.f74969f && C14197l.m74662e(this.f74968e, abstractC13310a.f74968e) && this.f74971h == abstractC13310a.f74971h && C14197l.m74662e(this.f74970g, abstractC13310a.f74970g) && this.f74979p == abstractC13310a.f74979p && C14197l.m74662e(this.f74978o, abstractC13310a.f74978o) && this.f74972i == abstractC13310a.f74972i && this.f74973j == abstractC13310a.f74973j && this.f74974k == abstractC13310a.f74974k && this.f74976m == abstractC13310a.f74976m && this.f74977n == abstractC13310a.f74977n && this.f74986w == abstractC13310a.f74986w && this.f74987x == abstractC13310a.f74987x && this.f74966c.equals(abstractC13310a.f74966c) && this.f74967d == abstractC13310a.f74967d && this.f74980q.equals(abstractC13310a.f74980q) && this.f74981r.equals(abstractC13310a.f74981r) && this.f74982s.equals(abstractC13310a.f74982s) && C14197l.m74662e(this.f74975l, abstractC13310a.f74975l) && C14197l.m74662e(this.f74984u, abstractC13310a.f74984u);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m71588I() {
        return this.f74972i;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m71589J() {
        return m71591L(8);
    }

    /* JADX INFO: renamed from: K */
    public boolean m71590K() {
        return this.f74988y;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m71591L(int i10) {
        return m71579M(this.f74964a, i10);
    }

    /* JADX INFO: renamed from: N */
    public final boolean m71592N() {
        return this.f74977n;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m71593O() {
        return this.f74976m;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m71594P() {
        return m71591L(2048);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m71595Q() {
        return C14197l.m74679v(this.f74974k, this.f74973j);
    }

    /* JADX INFO: renamed from: R */
    public T m71596R() {
        this.f74983t = true;
        return (T) m71610e0();
    }

    /* JADX INFO: renamed from: S */
    public T m71597S() {
        return (T) m71601X(AbstractC19258n.f97262e, new C19255k());
    }

    /* JADX INFO: renamed from: T */
    public T m71598T() {
        return (T) m71600V(AbstractC19258n.f97261d, new C19256l());
    }

    /* JADX INFO: renamed from: U */
    public T m71599U() {
        return (T) m71600V(AbstractC19258n.f97260c, new C19263s());
    }

    /* JADX INFO: renamed from: V */
    public final T m71600V(AbstractC19258n abstractC19258n, InterfaceC15931m<Bitmap> interfaceC15931m) {
        return (T) m71609d0(abstractC19258n, interfaceC15931m, false);
    }

    /* JADX INFO: renamed from: X */
    public final T m71601X(AbstractC19258n abstractC19258n, InterfaceC15931m<Bitmap> interfaceC15931m) {
        if (this.f74985v) {
            return (T) clone().m71601X(abstractC19258n, interfaceC15931m);
        }
        m71619j(abstractC19258n);
        return (T) m71628n0(interfaceC15931m, false);
    }

    /* JADX INFO: renamed from: Y */
    public T m71602Y(int i10, int i11) {
        if (this.f74985v) {
            return (T) clone().m71602Y(i10, i11);
        }
        this.f74974k = i10;
        this.f74973j = i11;
        this.f74964a |= 512;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: Z */
    public T m71603Z(int i10) {
        if (this.f74985v) {
            return (T) clone().m71603Z(i10);
        }
        this.f74971h = i10;
        int i11 = this.f74964a | 128;
        this.f74970g = null;
        this.f74964a = i11 & (-65);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: a */
    public T mo43621a(AbstractC13310a<?> abstractC13310a) {
        if (this.f74985v) {
            return (T) clone().mo43621a(abstractC13310a);
        }
        if (m71579M(abstractC13310a.f74964a, 2)) {
            this.f74965b = abstractC13310a.f74965b;
        }
        if (m71579M(abstractC13310a.f74964a, RouteGuideParams.EnlargeMapHideType.HIDE_FRONT)) {
            this.f74986w = abstractC13310a.f74986w;
        }
        if (m71579M(abstractC13310a.f74964a, 1048576)) {
            this.f74989z = abstractC13310a.f74989z;
        }
        if (m71579M(abstractC13310a.f74964a, 4)) {
            this.f74966c = abstractC13310a.f74966c;
        }
        if (m71579M(abstractC13310a.f74964a, 8)) {
            this.f74967d = abstractC13310a.f74967d;
        }
        if (m71579M(abstractC13310a.f74964a, 16)) {
            this.f74968e = abstractC13310a.f74968e;
            this.f74969f = 0;
            this.f74964a &= -33;
        }
        if (m71579M(abstractC13310a.f74964a, 32)) {
            this.f74969f = abstractC13310a.f74969f;
            this.f74968e = null;
            this.f74964a &= -17;
        }
        if (m71579M(abstractC13310a.f74964a, 64)) {
            this.f74970g = abstractC13310a.f74970g;
            this.f74971h = 0;
            this.f74964a &= ErrorCode.ERR_ENC_FAILURE;
        }
        if (m71579M(abstractC13310a.f74964a, 128)) {
            this.f74971h = abstractC13310a.f74971h;
            this.f74970g = null;
            this.f74964a &= -65;
        }
        if (m71579M(abstractC13310a.f74964a, 256)) {
            this.f74972i = abstractC13310a.f74972i;
        }
        if (m71579M(abstractC13310a.f74964a, 512)) {
            this.f74974k = abstractC13310a.f74974k;
            this.f74973j = abstractC13310a.f74973j;
        }
        if (m71579M(abstractC13310a.f74964a, 1024)) {
            this.f74975l = abstractC13310a.f74975l;
        }
        if (m71579M(abstractC13310a.f74964a, 4096)) {
            this.f74982s = abstractC13310a.f74982s;
        }
        if (m71579M(abstractC13310a.f74964a, 8192)) {
            this.f74978o = abstractC13310a.f74978o;
            this.f74979p = 0;
            this.f74964a &= -16385;
        }
        if (m71579M(abstractC13310a.f74964a, 16384)) {
            this.f74979p = abstractC13310a.f74979p;
            this.f74978o = null;
            this.f74964a &= -8193;
        }
        if (m71579M(abstractC13310a.f74964a, 32768)) {
            this.f74984u = abstractC13310a.f74984u;
        }
        if (m71579M(abstractC13310a.f74964a, 65536)) {
            this.f74977n = abstractC13310a.f74977n;
        }
        if (m71579M(abstractC13310a.f74964a, 131072)) {
            this.f74976m = abstractC13310a.f74976m;
        }
        if (m71579M(abstractC13310a.f74964a, 2048)) {
            this.f74981r.putAll(abstractC13310a.f74981r);
            this.f74988y = abstractC13310a.f74988y;
        }
        if (m71579M(abstractC13310a.f74964a, 524288)) {
            this.f74987x = abstractC13310a.f74987x;
        }
        if (!this.f74977n) {
            this.f74981r.clear();
            int i10 = this.f74964a;
            this.f74976m = false;
            this.f74964a = i10 & (-133121);
            this.f74988y = true;
        }
        this.f74964a |= abstractC13310a.f74964a;
        this.f74980q.m81375b(abstractC13310a.f74980q);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: a0 */
    public T m71604a0(Drawable drawable) {
        if (this.f74985v) {
            return (T) clone().m71604a0(drawable);
        }
        this.f74970g = drawable;
        int i10 = this.f74964a | 64;
        this.f74971h = 0;
        this.f74964a = i10 & ErrorCode.ERR_ENC_FAILURE;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: b */
    public T m71605b() {
        if (!this.f74983t || this.f74985v) {
            this.f74985v = true;
            return (T) m71596R();
        }
        C18248r0.m88772a("You cannot auto lock an already locked options object, try clone() first");
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public T m71606b0(EnumC8205g enumC8205g) {
        if (this.f74985v) {
            return (T) clone().m71606b0(enumC8205g);
        }
        this.f74967d = (EnumC8205g) C14196k.m74656d(enumC8205g);
        this.f74964a |= 8;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: c */
    public T m71607c() {
        return (T) m71630o0(AbstractC19258n.f97262e, new C19255k());
    }

    /* JADX INFO: renamed from: c0 */
    public T m71608c0(C15926h<?> c15926h) {
        if (this.f74985v) {
            return (T) clone().m71608c0(c15926h);
        }
        this.f74980q.m81376c(c15926h);
        return (T) m71612f0();
    }

    @Override // 
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t10 = (T) super.clone();
            C15927i c15927i = new C15927i();
            t10.f74980q = c15927i;
            c15927i.m81375b(this.f74980q);
            C14187b c14187b = new C14187b();
            t10.f74981r = c14187b;
            c14187b.putAll(this.f74981r);
            t10.f74983t = false;
            t10.f74985v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            C3573d.m15456a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final T m71609d0(AbstractC19258n abstractC19258n, InterfaceC15931m<Bitmap> interfaceC15931m, boolean z10) {
        T t10 = z10 ? (T) m71630o0(abstractC19258n, interfaceC15931m) : (T) m71601X(abstractC19258n, interfaceC15931m);
        t10.f74988y = true;
        return t10;
    }

    /* JADX INFO: renamed from: e0 */
    public final T m71610e0() {
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC13310a) {
            return m71587H((AbstractC13310a) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public T m71611f(Class<?> cls) {
        if (this.f74985v) {
            return (T) clone().m71611f(cls);
        }
        this.f74982s = (Class) C14196k.m74656d(cls);
        this.f74964a |= 4096;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: f0 */
    public final T m71612f0() {
        if (!this.f74983t) {
            return (T) m71610e0();
        }
        C18248r0.m88772a("You cannot modify locked T, consider clone()");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public T m71613g(AbstractC16711j abstractC16711j) {
        if (this.f74985v) {
            return (T) clone().m71613g(abstractC16711j);
        }
        this.f74966c = (AbstractC16711j) C14196k.m74656d(abstractC16711j);
        this.f74964a |= 4;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: g0 */
    public <Y> T m71614g0(C15926h<Y> c15926h, Y y10) {
        if (this.f74985v) {
            return (T) clone().m71614g0(c15926h, y10);
        }
        C14196k.m74656d(c15926h);
        C14196k.m74656d(y10);
        this.f74980q.m81377d(c15926h, y10);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: h */
    public T m71615h() {
        return (T) m71614g0(C21111i.f102612b, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: h0 */
    public T m71616h0(InterfaceC15924f interfaceC15924f) {
        if (this.f74985v) {
            return (T) clone().m71616h0(interfaceC15924f);
        }
        this.f74975l = (InterfaceC15924f) C14196k.m74656d(interfaceC15924f);
        this.f74964a |= 1024;
        return (T) m71612f0();
    }

    public int hashCode() {
        return C14197l.m74674q(this.f74984u, C14197l.m74674q(this.f74975l, C14197l.m74674q(this.f74982s, C14197l.m74674q(this.f74981r, C14197l.m74674q(this.f74980q, C14197l.m74674q(this.f74967d, C14197l.m74674q(this.f74966c, C14197l.m74675r(this.f74987x, C14197l.m74675r(this.f74986w, C14197l.m74675r(this.f74977n, C14197l.m74675r(this.f74976m, C14197l.m74673p(this.f74974k, C14197l.m74673p(this.f74973j, C14197l.m74675r(this.f74972i, C14197l.m74674q(this.f74978o, C14197l.m74673p(this.f74979p, C14197l.m74674q(this.f74970g, C14197l.m74673p(this.f74971h, C14197l.m74674q(this.f74968e, C14197l.m74673p(this.f74969f, C14197l.m74670m(this.f74965b)))))))))))))))))))));
    }

    /* JADX INFO: renamed from: i */
    public T m71617i() {
        if (this.f74985v) {
            return (T) clone().m71617i();
        }
        this.f74981r.clear();
        int i10 = this.f74964a;
        this.f74976m = false;
        this.f74977n = false;
        this.f74964a = (i10 & (-133121)) | 65536;
        this.f74988y = true;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: i0 */
    public T m71618i0(float f10) {
        if (this.f74985v) {
            return (T) clone().m71618i0(f10);
        }
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f) {
            C16412h0.m82600a("sizeMultiplier must be between 0 and 1");
            return null;
        }
        this.f74965b = f10;
        this.f74964a |= 2;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: j */
    public T m71619j(AbstractC19258n abstractC19258n) {
        return (T) m71614g0(AbstractC19258n.f97265h, C14196k.m74656d(abstractC19258n));
    }

    /* JADX INFO: renamed from: j0 */
    public T m71620j0(boolean z10) {
        if (this.f74985v) {
            return (T) clone().m71620j0(true);
        }
        this.f74972i = !z10;
        this.f74964a |= 256;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: k */
    public T m71621k(int i10) {
        if (this.f74985v) {
            return (T) clone().m71621k(i10);
        }
        this.f74969f = i10;
        int i11 = this.f74964a | 32;
        this.f74968e = null;
        this.f74964a = i11 & (-17);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: k0 */
    public T m71622k0(Resources.Theme theme) {
        if (this.f74985v) {
            return (T) clone().m71622k0(theme);
        }
        this.f74984u = theme;
        int i10 = this.f74964a;
        if (theme != null) {
            this.f74964a = i10 | 32768;
            return (T) m71614g0(C20104j.f99713b, theme);
        }
        this.f74964a = (-32769) & i10;
        return (T) m71608c0(C20104j.f99713b);
    }

    /* JADX INFO: renamed from: l */
    public T m71623l(Drawable drawable) {
        if (this.f74985v) {
            return (T) clone().m71623l(drawable);
        }
        this.f74968e = drawable;
        int i10 = this.f74964a | 16;
        this.f74969f = 0;
        this.f74964a = i10 & (-33);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: l0 */
    public <Y> T m71624l0(Class<Y> cls, InterfaceC15931m<Y> interfaceC15931m, boolean z10) {
        if (this.f74985v) {
            return (T) clone().m71624l0(cls, interfaceC15931m, z10);
        }
        C14196k.m74656d(cls);
        C14196k.m74656d(interfaceC15931m);
        this.f74981r.put(cls, interfaceC15931m);
        int i10 = this.f74964a;
        this.f74977n = true;
        this.f74964a = 67584 | i10;
        this.f74988y = false;
        if (z10) {
            this.f74964a = i10 | 198656;
            this.f74976m = true;
        }
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: m */
    public T m71625m(long j10) {
        return (T) m71614g0(C19249e0.f97236d, Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: m0 */
    public T m71626m0(InterfaceC15931m<Bitmap> interfaceC15931m) {
        return (T) m71628n0(interfaceC15931m, true);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC16711j m71627n() {
        return this.f74966c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n0 */
    public T m71628n0(InterfaceC15931m<Bitmap> interfaceC15931m, boolean z10) {
        if (this.f74985v) {
            return (T) clone().m71628n0(interfaceC15931m, z10);
        }
        C19261q c19261q = new C19261q(interfaceC15931m, z10);
        m71624l0(Bitmap.class, interfaceC15931m, z10);
        m71624l0(Drawable.class, c19261q, z10);
        m71624l0(BitmapDrawable.class, c19261q.m92996a(), z10);
        m71624l0(C21105c.class, new C21108f(interfaceC15931m), z10);
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: o */
    public final int m71629o() {
        return this.f74969f;
    }

    /* JADX INFO: renamed from: o0 */
    public final T m71630o0(AbstractC19258n abstractC19258n, InterfaceC15931m<Bitmap> interfaceC15931m) {
        if (this.f74985v) {
            return (T) clone().m71630o0(abstractC19258n, interfaceC15931m);
        }
        m71619j(abstractC19258n);
        return (T) m71626m0(interfaceC15931m);
    }

    /* JADX INFO: renamed from: p */
    public final Drawable m71631p() {
        return this.f74968e;
    }

    /* JADX INFO: renamed from: p0 */
    public T m71632p0(InterfaceC15931m<Bitmap>... interfaceC15931mArr) {
        if (interfaceC15931mArr.length > 1) {
            return (T) m71628n0(new C15925g(interfaceC15931mArr), true);
        }
        return interfaceC15931mArr.length == 1 ? (T) m71626m0(interfaceC15931mArr[0]) : (T) m71612f0();
    }

    /* JADX INFO: renamed from: q */
    public final Drawable m71633q() {
        return this.f74978o;
    }

    /* JADX INFO: renamed from: q0 */
    public T m71634q0(boolean z10) {
        if (this.f74985v) {
            return (T) clone().m71634q0(z10);
        }
        this.f74989z = z10;
        this.f74964a |= 1048576;
        return (T) m71612f0();
    }

    /* JADX INFO: renamed from: r */
    public final int m71635r() {
        return this.f74979p;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m71636s() {
        return this.f74987x;
    }

    /* JADX INFO: renamed from: t */
    public final C15927i m71637t() {
        return this.f74980q;
    }

    /* JADX INFO: renamed from: u */
    public final int m71638u() {
        return this.f74973j;
    }

    /* JADX INFO: renamed from: v */
    public final int m71639v() {
        return this.f74974k;
    }

    /* JADX INFO: renamed from: w */
    public final Drawable m71640w() {
        return this.f74970g;
    }

    /* JADX INFO: renamed from: x */
    public final int m71641x() {
        return this.f74971h;
    }

    /* JADX INFO: renamed from: y */
    public final EnumC8205g m71642y() {
        return this.f74967d;
    }

    /* JADX INFO: renamed from: z */
    public final Class<?> m71643z() {
        return this.f74982s;
    }
}
