package androidx.media3.common;

import android.text.TextUtils;
import androidx.media3.common.C1072a;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kg.AbstractC15407z;
import kg.C15378l0;
import mg.C15985a;
import p416jg.C14885h;
import p416jg.InterfaceC14884g;
import p567q2.C17549a0;
import p567q2.C17562h;
import p567q2.C17564i;
import p567q2.C17589v;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: androidx.media3.common.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1072a {

    /* JADX INFO: renamed from: A */
    public final int f4673A;

    /* JADX INFO: renamed from: B */
    public final float f4674B;

    /* JADX INFO: renamed from: C */
    public final byte[] f4675C;

    /* JADX INFO: renamed from: D */
    public final int f4676D;

    /* JADX INFO: renamed from: E */
    public final C17564i f4677E;

    /* JADX INFO: renamed from: F */
    public final int f4678F;

    /* JADX INFO: renamed from: G */
    public final int f4679G;

    /* JADX INFO: renamed from: H */
    public final int f4680H;

    /* JADX INFO: renamed from: I */
    public final int f4681I;

    /* JADX INFO: renamed from: J */
    public final int f4682J;

    /* JADX INFO: renamed from: K */
    public final int f4683K;

    /* JADX INFO: renamed from: L */
    public final int f4684L;

    /* JADX INFO: renamed from: M */
    public final int f4685M;

    /* JADX INFO: renamed from: N */
    public final int f4686N;

    /* JADX INFO: renamed from: O */
    public final int f4687O;

    /* JADX INFO: renamed from: P */
    public final int f4688P;

    /* JADX INFO: renamed from: Q */
    public int f4689Q;

    /* JADX INFO: renamed from: a */
    public final String f4690a;

    /* JADX INFO: renamed from: b */
    public final String f4691b;

    /* JADX INFO: renamed from: c */
    public final List<C17589v> f4692c;

    /* JADX INFO: renamed from: d */
    public final String f4693d;

    /* JADX INFO: renamed from: e */
    public final int f4694e;

    /* JADX INFO: renamed from: f */
    public final int f4695f;

    /* JADX INFO: renamed from: g */
    public final int f4696g;

    /* JADX INFO: renamed from: h */
    public final int f4697h;

    /* JADX INFO: renamed from: i */
    public final int f4698i;

    /* JADX INFO: renamed from: j */
    public final int f4699j;

    /* JADX INFO: renamed from: k */
    public final String f4700k;

    /* JADX INFO: renamed from: l */
    public final C17593z f4701l;

    /* JADX INFO: renamed from: m */
    public final Object f4702m;

    /* JADX INFO: renamed from: n */
    public final String f4703n;

    /* JADX INFO: renamed from: o */
    public final String f4704o;

    /* JADX INFO: renamed from: p */
    public final int f4705p;

    /* JADX INFO: renamed from: q */
    public final int f4706q;

    /* JADX INFO: renamed from: r */
    public final List<byte[]> f4707r;

    /* JADX INFO: renamed from: s */
    public final DrmInitData f4708s;

    /* JADX INFO: renamed from: t */
    public final long f4709t;

    /* JADX INFO: renamed from: u */
    public final boolean f4710u;

    /* JADX INFO: renamed from: v */
    public final int f4711v;

    /* JADX INFO: renamed from: w */
    public final int f4712w;

    /* JADX INFO: renamed from: x */
    public final int f4713x;

    /* JADX INFO: renamed from: y */
    public final int f4714y;

    /* JADX INFO: renamed from: z */
    public final float f4715z;

    /* JADX INFO: renamed from: R */
    public static final C1072a f4638R = new b().m5454P();

    /* JADX INFO: renamed from: S */
    public static final String f4639S = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: T */
    public static final String f4640T = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: U */
    public static final String f4641U = C18643w0.m90449t0(2);

    /* JADX INFO: renamed from: V */
    public static final String f4642V = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: W */
    public static final String f4643W = C18643w0.m90449t0(4);

    /* JADX INFO: renamed from: X */
    public static final String f4644X = C18643w0.m90449t0(5);

    /* JADX INFO: renamed from: Y */
    public static final String f4645Y = C18643w0.m90449t0(6);

    /* JADX INFO: renamed from: Z */
    public static final String f4646Z = C18643w0.m90449t0(7);

    /* JADX INFO: renamed from: a0 */
    public static final String f4647a0 = C18643w0.m90449t0(8);

    /* JADX INFO: renamed from: b0 */
    public static final String f4648b0 = C18643w0.m90449t0(9);

    /* JADX INFO: renamed from: c0 */
    public static final String f4649c0 = C18643w0.m90449t0(10);

    /* JADX INFO: renamed from: d0 */
    public static final String f4650d0 = C18643w0.m90449t0(11);

    /* JADX INFO: renamed from: e0 */
    public static final String f4651e0 = C18643w0.m90449t0(12);

    /* JADX INFO: renamed from: f0 */
    public static final String f4652f0 = C18643w0.m90449t0(13);

    /* JADX INFO: renamed from: g0 */
    public static final String f4653g0 = C18643w0.m90449t0(14);

    /* JADX INFO: renamed from: h0 */
    public static final String f4654h0 = C18643w0.m90449t0(15);

    /* JADX INFO: renamed from: i0 */
    public static final String f4655i0 = C18643w0.m90449t0(16);

    /* JADX INFO: renamed from: j0 */
    public static final String f4656j0 = C18643w0.m90449t0(17);

    /* JADX INFO: renamed from: k0 */
    public static final String f4657k0 = C18643w0.m90449t0(18);

    /* JADX INFO: renamed from: l0 */
    public static final String f4658l0 = C18643w0.m90449t0(19);

    /* JADX INFO: renamed from: m0 */
    public static final String f4659m0 = C18643w0.m90449t0(20);

    /* JADX INFO: renamed from: n0 */
    public static final String f4660n0 = C18643w0.m90449t0(21);

    /* JADX INFO: renamed from: o0 */
    public static final String f4661o0 = C18643w0.m90449t0(22);

    /* JADX INFO: renamed from: p0 */
    public static final String f4662p0 = C18643w0.m90449t0(23);

    /* JADX INFO: renamed from: q0 */
    public static final String f4663q0 = C18643w0.m90449t0(24);

    /* JADX INFO: renamed from: r0 */
    public static final String f4664r0 = C18643w0.m90449t0(25);

    /* JADX INFO: renamed from: s0 */
    public static final String f4665s0 = C18643w0.m90449t0(26);

    /* JADX INFO: renamed from: t0 */
    public static final String f4666t0 = C18643w0.m90449t0(27);

    /* JADX INFO: renamed from: u0 */
    public static final String f4667u0 = C18643w0.m90449t0(28);

    /* JADX INFO: renamed from: v0 */
    public static final String f4668v0 = C18643w0.m90449t0(29);

    /* JADX INFO: renamed from: w0 */
    public static final String f4669w0 = C18643w0.m90449t0(30);

    /* JADX INFO: renamed from: x0 */
    public static final String f4670x0 = C18643w0.m90449t0(31);

    /* JADX INFO: renamed from: y0 */
    public static final String f4671y0 = C18643w0.m90449t0(32);

    /* JADX INFO: renamed from: z0 */
    public static final String f4672z0 = C18643w0.m90449t0(33);

    /* JADX INFO: renamed from: A0 */
    public static final String f4635A0 = C18643w0.m90449t0(34);

    /* JADX INFO: renamed from: B0 */
    public static final String f4636B0 = C18643w0.m90449t0(35);

    /* JADX INFO: renamed from: C0 */
    public static final String f4637C0 = C18643w0.m90449t0(36);

    public C1072a(b bVar) {
        this.f4690a = bVar.f4731a;
        String strM90377N0 = C18643w0.m90377N0(bVar.f4734d);
        this.f4693d = strM90377N0;
        if (bVar.f4733c.isEmpty() && bVar.f4732b != null) {
            this.f4692c = AbstractC15407z.m79720D(new C17589v(strM90377N0, bVar.f4732b));
            this.f4691b = bVar.f4732b;
        } else if (bVar.f4733c.isEmpty() || bVar.f4732b != null) {
            C18598a.m90018g(m5403g(bVar));
            this.f4692c = bVar.f4733c;
            this.f4691b = bVar.f4732b;
        } else {
            this.f4692c = bVar.f4733c;
            this.f4691b = m5402d(bVar.f4733c, strM90377N0);
        }
        this.f4694e = bVar.f4735e;
        C18598a.m90019h(bVar.f4737g == 0 || (bVar.f4736f & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f4695f = bVar.f4736f;
        this.f4696g = bVar.f4737g;
        int i10 = bVar.f4738h;
        this.f4697h = i10;
        int i11 = bVar.f4739i;
        this.f4698i = i11;
        this.f4699j = i11 != -1 ? i11 : i10;
        this.f4700k = bVar.f4740j;
        this.f4701l = bVar.f4741k;
        this.f4702m = bVar.f4742l;
        this.f4703n = bVar.f4743m;
        this.f4704o = bVar.f4744n;
        this.f4705p = bVar.f4745o;
        this.f4706q = bVar.f4746p;
        this.f4707r = bVar.f4747q == null ? Collections.EMPTY_LIST : bVar.f4747q;
        DrmInitData drmInitData = bVar.f4748r;
        this.f4708s = drmInitData;
        this.f4709t = bVar.f4749s;
        this.f4710u = bVar.f4750t;
        this.f4711v = bVar.f4751u;
        this.f4712w = bVar.f4752v;
        this.f4713x = bVar.f4753w;
        this.f4714y = bVar.f4754x;
        this.f4715z = bVar.f4755y;
        this.f4673A = bVar.f4756z == -1 ? 0 : bVar.f4756z;
        this.f4674B = bVar.f4716A == -1.0f ? 1.0f : bVar.f4716A;
        this.f4675C = bVar.f4717B;
        this.f4676D = bVar.f4718C;
        this.f4677E = bVar.f4719D;
        this.f4678F = bVar.f4720E;
        this.f4679G = bVar.f4721F;
        this.f4680H = bVar.f4722G;
        this.f4681I = bVar.f4723H;
        this.f4682J = bVar.f4724I == -1 ? 0 : bVar.f4724I;
        this.f4683K = bVar.f4725J != -1 ? bVar.f4725J : 0;
        this.f4684L = bVar.f4726K;
        this.f4685M = bVar.f4727L;
        this.f4686N = bVar.f4728M;
        this.f4687O = bVar.f4729N;
        if (bVar.f4730O != 0 || drmInitData == null) {
            this.f4688P = bVar.f4730O;
        } else {
            this.f4688P = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m5401a(C17589v c17589v) {
        return c17589v.f89726a + ": " + c17589v.f89727b;
    }

    /* JADX INFO: renamed from: d */
    public static String m5402d(List<C17589v> list, String str) {
        for (C17589v c17589v : list) {
            if (TextUtils.equals(c17589v.f89726a, str)) {
                return c17589v.f89727b;
            }
        }
        return list.get(0).f89727b;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5403g(b bVar) {
        if (bVar.f4733c.isEmpty() && bVar.f4732b == null) {
            return true;
        }
        for (int i10 = 0; i10 < bVar.f4733c.size(); i10++) {
            if (((C17589v) bVar.f4733c.get(i10)).f89727b.equals(bVar.f4732b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static String m5404h(C1072a c1072a) {
        if (c1072a == null) {
            return "null";
        }
        C14885h c14885hM77260f = C14885h.m77260f(',');
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(c1072a.f4690a);
        sb2.append(", mimeType=");
        sb2.append(c1072a.f4704o);
        if (c1072a.f4703n != null) {
            sb2.append(", container=");
            sb2.append(c1072a.f4703n);
        }
        if (c1072a.f4699j != -1) {
            sb2.append(", bitrate=");
            sb2.append(c1072a.f4699j);
        }
        if (c1072a.f4700k != null) {
            sb2.append(", codecs=");
            sb2.append(c1072a.f4700k);
        }
        if (c1072a.f4708s != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (true) {
                DrmInitData drmInitData = c1072a.f4708s;
                if (i10 >= drmInitData.schemeDataCount) {
                    break;
                }
                UUID uuid = drmInitData.get(i10).uuid;
                if (uuid.equals(C17562h.f89472b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(C17562h.f89473c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(C17562h.f89475e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(C17562h.f89474d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(C17562h.f89471a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i10++;
            }
            sb2.append(", drm=[");
            c14885hM77260f.m77263b(sb2, linkedHashSet);
            sb2.append(']');
        }
        if (c1072a.f4711v != -1 && c1072a.f4712w != -1) {
            sb2.append(", res=");
            sb2.append(c1072a.f4711v);
            sb2.append("x");
            sb2.append(c1072a.f4712w);
        }
        if (c1072a.f4713x != -1 && c1072a.f4714y != -1) {
            sb2.append(", decRes=");
            sb2.append(c1072a.f4713x);
            sb2.append("x");
            sb2.append(c1072a.f4714y);
        }
        if (!C15985a.m81605a(c1072a.f4674B, 1.0d, 0.001d)) {
            sb2.append(", par=");
            sb2.append(C18643w0.m90358E("%.3f", Float.valueOf(c1072a.f4674B)));
        }
        C17564i c17564i = c1072a.f4677E;
        if (c17564i != null && c17564i.m85721j()) {
            sb2.append(", color=");
            sb2.append(c1072a.f4677E.m85722n());
        }
        if (c1072a.f4715z != -1.0f) {
            sb2.append(", fps=");
            sb2.append(c1072a.f4715z);
        }
        if (c1072a.f4678F != -1) {
            sb2.append(", maxSubLayers=");
            sb2.append(c1072a.f4678F);
        }
        if (c1072a.f4679G != -1) {
            sb2.append(", channels=");
            sb2.append(c1072a.f4679G);
        }
        if (c1072a.f4680H != -1) {
            sb2.append(", sample_rate=");
            sb2.append(c1072a.f4680H);
        }
        if (c1072a.f4693d != null) {
            sb2.append(", language=");
            sb2.append(c1072a.f4693d);
        }
        if (!c1072a.f4692c.isEmpty()) {
            sb2.append(", labels=[");
            c14885hM77260f.m77263b(sb2, C15378l0.m79565h(c1072a.f4692c, new InterfaceC14884g() { // from class: q2.q
                @Override // p416jg.InterfaceC14884g
                public final Object apply(Object obj) {
                    return C1072a.m5401a((C17589v) obj);
                }
            }));
            sb2.append("]");
        }
        if (c1072a.f4694e != 0) {
            sb2.append(", selectionFlags=[");
            c14885hM77260f.m77263b(sb2, C18643w0.m90427i0(c1072a.f4694e));
            sb2.append("]");
        }
        if (c1072a.f4695f != 0) {
            sb2.append(", roleFlags=[");
            c14885hM77260f.m77263b(sb2, C18643w0.m90424h0(c1072a.f4695f));
            sb2.append("]");
        }
        if (c1072a.f4702m != null) {
            sb2.append(", customData=");
            sb2.append(c1072a.f4702m);
        }
        if ((c1072a.f4695f & 32768) != 0) {
            sb2.append(", auxiliaryTrackType=");
            sb2.append(C18643w0.m90372L(c1072a.f4696g));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public b m5405b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public C1072a m5406c(int i10) {
        return m5405b().m5462X(i10).m5454P();
    }

    /* JADX INFO: renamed from: e */
    public int m5407e() {
        int i10;
        int i11 = this.f4711v;
        if (i11 == -1 || (i10 = this.f4712w) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj != null && C1072a.class == obj.getClass()) {
            C1072a c1072a = (C1072a) obj;
            int i11 = this.f4689Q;
            if ((i11 == 0 || (i10 = c1072a.f4689Q) == 0 || i11 == i10) && this.f4694e == c1072a.f4694e && this.f4695f == c1072a.f4695f && this.f4696g == c1072a.f4696g && this.f4697h == c1072a.f4697h && this.f4698i == c1072a.f4698i && this.f4705p == c1072a.f4705p && this.f4709t == c1072a.f4709t && this.f4711v == c1072a.f4711v && this.f4712w == c1072a.f4712w && this.f4713x == c1072a.f4713x && this.f4714y == c1072a.f4714y && this.f4673A == c1072a.f4673A && this.f4676D == c1072a.f4676D && this.f4678F == c1072a.f4678F && this.f4679G == c1072a.f4679G && this.f4680H == c1072a.f4680H && this.f4681I == c1072a.f4681I && this.f4682J == c1072a.f4682J && this.f4683K == c1072a.f4683K && this.f4684L == c1072a.f4684L && this.f4686N == c1072a.f4686N && this.f4687O == c1072a.f4687O && this.f4688P == c1072a.f4688P && Float.compare(this.f4715z, c1072a.f4715z) == 0 && Float.compare(this.f4674B, c1072a.f4674B) == 0 && Objects.equals(this.f4690a, c1072a.f4690a) && Objects.equals(this.f4691b, c1072a.f4691b) && this.f4692c.equals(c1072a.f4692c) && Objects.equals(this.f4700k, c1072a.f4700k) && Objects.equals(this.f4703n, c1072a.f4703n) && Objects.equals(this.f4704o, c1072a.f4704o) && Objects.equals(this.f4693d, c1072a.f4693d) && Arrays.equals(this.f4675C, c1072a.f4675C) && Objects.equals(this.f4701l, c1072a.f4701l) && Objects.equals(this.f4677E, c1072a.f4677E) && Objects.equals(this.f4708s, c1072a.f4708s) && m5408f(c1072a) && Objects.equals(this.f4702m, c1072a.f4702m)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5408f(C1072a c1072a) {
        if (this.f4707r.size() != c1072a.f4707r.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f4707r.size(); i10++) {
            if (!Arrays.equals(this.f4707r.get(i10), c1072a.f4707r.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (this.f4689Q == 0) {
            String str = this.f4690a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f4691b;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f4692c.hashCode()) * 31;
            String str3 = this.f4693d;
            int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f4694e) * 31) + this.f4695f) * 31) + this.f4696g) * 31) + this.f4697h) * 31) + this.f4698i) * 31;
            String str4 = this.f4700k;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            C17593z c17593z = this.f4701l;
            int iHashCode5 = (iHashCode4 + (c17593z == null ? 0 : c17593z.hashCode())) * 31;
            Object obj = this.f4702m;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.f4703n;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f4704o;
            this.f4689Q = ((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.f4705p) * 31) + ((int) this.f4709t)) * 31) + this.f4711v) * 31) + this.f4712w) * 31) + this.f4713x) * 31) + this.f4714y) * 31) + Float.floatToIntBits(this.f4715z)) * 31) + this.f4673A) * 31) + Float.floatToIntBits(this.f4674B)) * 31) + this.f4676D) * 31) + this.f4678F) * 31) + this.f4679G) * 31) + this.f4680H) * 31) + this.f4681I) * 31) + this.f4682J) * 31) + this.f4683K) * 31) + this.f4684L) * 31) + this.f4686N) * 31) + this.f4687O) * 31) + this.f4688P;
        }
        return this.f4689Q;
    }

    public String toString() {
        return "Format(" + this.f4690a + ", " + this.f4691b + ", " + this.f4703n + ", " + this.f4704o + ", " + this.f4700k + ", " + this.f4699j + ", " + this.f4693d + ", [" + this.f4711v + ", " + this.f4712w + ", " + this.f4715z + ", " + this.f4677E + "], [" + this.f4679G + ", " + this.f4680H + "])";
    }

    /* JADX INFO: renamed from: androidx.media3.common.a$b */
    public static final class b {

        /* JADX INFO: renamed from: A */
        public float f4716A;

        /* JADX INFO: renamed from: B */
        public byte[] f4717B;

        /* JADX INFO: renamed from: C */
        public int f4718C;

        /* JADX INFO: renamed from: D */
        public C17564i f4719D;

        /* JADX INFO: renamed from: E */
        public int f4720E;

        /* JADX INFO: renamed from: F */
        public int f4721F;

        /* JADX INFO: renamed from: G */
        public int f4722G;

        /* JADX INFO: renamed from: H */
        public int f4723H;

        /* JADX INFO: renamed from: I */
        public int f4724I;

        /* JADX INFO: renamed from: J */
        public int f4725J;

        /* JADX INFO: renamed from: K */
        public int f4726K;

        /* JADX INFO: renamed from: L */
        public int f4727L;

        /* JADX INFO: renamed from: M */
        public int f4728M;

        /* JADX INFO: renamed from: N */
        public int f4729N;

        /* JADX INFO: renamed from: O */
        public int f4730O;

        /* JADX INFO: renamed from: a */
        public String f4731a;

        /* JADX INFO: renamed from: b */
        public String f4732b;

        /* JADX INFO: renamed from: c */
        public List<C17589v> f4733c;

        /* JADX INFO: renamed from: d */
        public String f4734d;

        /* JADX INFO: renamed from: e */
        public int f4735e;

        /* JADX INFO: renamed from: f */
        public int f4736f;

        /* JADX INFO: renamed from: g */
        public int f4737g;

        /* JADX INFO: renamed from: h */
        public int f4738h;

        /* JADX INFO: renamed from: i */
        public int f4739i;

        /* JADX INFO: renamed from: j */
        public String f4740j;

        /* JADX INFO: renamed from: k */
        public C17593z f4741k;

        /* JADX INFO: renamed from: l */
        public Object f4742l;

        /* JADX INFO: renamed from: m */
        public String f4743m;

        /* JADX INFO: renamed from: n */
        public String f4744n;

        /* JADX INFO: renamed from: o */
        public int f4745o;

        /* JADX INFO: renamed from: p */
        public int f4746p;

        /* JADX INFO: renamed from: q */
        public List<byte[]> f4747q;

        /* JADX INFO: renamed from: r */
        public DrmInitData f4748r;

        /* JADX INFO: renamed from: s */
        public long f4749s;

        /* JADX INFO: renamed from: t */
        public boolean f4750t;

        /* JADX INFO: renamed from: u */
        public int f4751u;

        /* JADX INFO: renamed from: v */
        public int f4752v;

        /* JADX INFO: renamed from: w */
        public int f4753w;

        /* JADX INFO: renamed from: x */
        public int f4754x;

        /* JADX INFO: renamed from: y */
        public float f4755y;

        /* JADX INFO: renamed from: z */
        public int f4756z;

        public b(C1072a c1072a) {
            this.f4731a = c1072a.f4690a;
            this.f4732b = c1072a.f4691b;
            this.f4733c = c1072a.f4692c;
            this.f4734d = c1072a.f4693d;
            this.f4735e = c1072a.f4694e;
            this.f4736f = c1072a.f4695f;
            this.f4738h = c1072a.f4697h;
            this.f4739i = c1072a.f4698i;
            this.f4740j = c1072a.f4700k;
            this.f4741k = c1072a.f4701l;
            this.f4742l = c1072a.f4702m;
            this.f4743m = c1072a.f4703n;
            this.f4744n = c1072a.f4704o;
            this.f4745o = c1072a.f4705p;
            this.f4746p = c1072a.f4706q;
            this.f4747q = c1072a.f4707r;
            this.f4748r = c1072a.f4708s;
            this.f4749s = c1072a.f4709t;
            this.f4750t = c1072a.f4710u;
            this.f4751u = c1072a.f4711v;
            this.f4752v = c1072a.f4712w;
            this.f4753w = c1072a.f4713x;
            this.f4754x = c1072a.f4714y;
            this.f4755y = c1072a.f4715z;
            this.f4756z = c1072a.f4673A;
            this.f4716A = c1072a.f4674B;
            this.f4717B = c1072a.f4675C;
            this.f4718C = c1072a.f4676D;
            this.f4719D = c1072a.f4677E;
            this.f4720E = c1072a.f4678F;
            this.f4721F = c1072a.f4679G;
            this.f4722G = c1072a.f4680H;
            this.f4723H = c1072a.f4681I;
            this.f4724I = c1072a.f4682J;
            this.f4725J = c1072a.f4683K;
            this.f4726K = c1072a.f4684L;
            this.f4727L = c1072a.f4685M;
            this.f4728M = c1072a.f4686N;
            this.f4729N = c1072a.f4687O;
            this.f4730O = c1072a.f4688P;
        }

        /* JADX INFO: renamed from: A0 */
        public b m5450A0(int i10) {
            this.f4735e = i10;
            return this;
        }

        /* JADX INFO: renamed from: B0 */
        public b m5451B0(int i10) {
            this.f4718C = i10;
            return this;
        }

        /* JADX INFO: renamed from: C0 */
        public b m5452C0(long j10) {
            this.f4749s = j10;
            return this;
        }

        /* JADX INFO: renamed from: D0 */
        public b m5453D0(int i10) {
            this.f4751u = i10;
            return this;
        }

        /* JADX INFO: renamed from: P */
        public C1072a m5454P() {
            return new C1072a(this);
        }

        /* JADX INFO: renamed from: Q */
        public b m5455Q(int i10) {
            this.f4726K = i10;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public b m5456R(int i10) {
            this.f4737g = i10;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public b m5457S(int i10) {
            this.f4738h = i10;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public b m5458T(int i10) {
            this.f4721F = i10;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public b m5459U(String str) {
            this.f4740j = str;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public b m5460V(C17564i c17564i) {
            this.f4719D = c17564i;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public b m5461W(String str) {
            this.f4743m = C17549a0.m85627p(str);
            return this;
        }

        /* JADX INFO: renamed from: X */
        public b m5462X(int i10) {
            this.f4730O = i10;
            return this;
        }

        /* JADX INFO: renamed from: Y */
        public b m5463Y(int i10) {
            this.f4727L = i10;
            return this;
        }

        /* JADX INFO: renamed from: Z */
        public b m5464Z(Object obj) {
            this.f4742l = obj;
            return this;
        }

        /* JADX INFO: renamed from: a0 */
        public b m5465a0(int i10) {
            this.f4754x = i10;
            return this;
        }

        /* JADX INFO: renamed from: b0 */
        public b m5466b0(int i10) {
            this.f4753w = i10;
            return this;
        }

        /* JADX INFO: renamed from: c0 */
        public b m5467c0(DrmInitData drmInitData) {
            this.f4748r = drmInitData;
            return this;
        }

        /* JADX INFO: renamed from: d0 */
        public b m5468d0(int i10) {
            this.f4724I = i10;
            return this;
        }

        /* JADX INFO: renamed from: e0 */
        public b m5469e0(int i10) {
            this.f4725J = i10;
            return this;
        }

        /* JADX INFO: renamed from: f0 */
        public b m5470f0(float f10) {
            this.f4755y = f10;
            return this;
        }

        /* JADX INFO: renamed from: g0 */
        public b m5471g0(boolean z10) {
            this.f4750t = z10;
            return this;
        }

        /* JADX INFO: renamed from: h0 */
        public b m5472h0(int i10) {
            this.f4752v = i10;
            return this;
        }

        /* JADX INFO: renamed from: i0 */
        public b m5473i0(int i10) {
            this.f4731a = Integer.toString(i10);
            return this;
        }

        /* JADX INFO: renamed from: j0 */
        public b m5474j0(String str) {
            this.f4731a = str;
            return this;
        }

        /* JADX INFO: renamed from: k0 */
        public b m5475k0(List<byte[]> list) {
            this.f4747q = list;
            return this;
        }

        /* JADX INFO: renamed from: l0 */
        public b m5476l0(String str) {
            this.f4732b = str;
            return this;
        }

        /* JADX INFO: renamed from: m0 */
        public b m5477m0(List<C17589v> list) {
            this.f4733c = AbstractC15407z.m79735w(list);
            return this;
        }

        /* JADX INFO: renamed from: n0 */
        public b m5478n0(String str) {
            this.f4734d = str;
            return this;
        }

        /* JADX INFO: renamed from: o0 */
        public b m5479o0(int i10) {
            this.f4745o = i10;
            return this;
        }

        /* JADX INFO: renamed from: p0 */
        public b m5480p0(int i10) {
            this.f4746p = i10;
            return this;
        }

        /* JADX INFO: renamed from: q0 */
        public b m5481q0(int i10) {
            this.f4720E = i10;
            return this;
        }

        /* JADX INFO: renamed from: r0 */
        public b m5482r0(C17593z c17593z) {
            this.f4741k = c17593z;
            return this;
        }

        /* JADX INFO: renamed from: s0 */
        public b m5483s0(int i10) {
            this.f4723H = i10;
            return this;
        }

        /* JADX INFO: renamed from: t0 */
        public b m5484t0(int i10) {
            this.f4739i = i10;
            return this;
        }

        /* JADX INFO: renamed from: u0 */
        public b m5485u0(float f10) {
            this.f4716A = f10;
            return this;
        }

        /* JADX INFO: renamed from: v0 */
        public b m5486v0(byte[] bArr) {
            this.f4717B = bArr;
            return this;
        }

        /* JADX INFO: renamed from: w0 */
        public b m5487w0(int i10) {
            this.f4736f = i10;
            return this;
        }

        /* JADX INFO: renamed from: x0 */
        public b m5488x0(int i10) {
            this.f4756z = i10;
            return this;
        }

        /* JADX INFO: renamed from: y0 */
        public b m5489y0(String str) {
            this.f4744n = C17549a0.m85627p(str);
            return this;
        }

        /* JADX INFO: renamed from: z0 */
        public b m5490z0(int i10) {
            this.f4722G = i10;
            return this;
        }

        public b() {
            this.f4733c = AbstractC15407z.m79719C();
            this.f4738h = -1;
            this.f4739i = -1;
            this.f4745o = -1;
            this.f4746p = -1;
            this.f4749s = Long.MAX_VALUE;
            this.f4751u = -1;
            this.f4752v = -1;
            this.f4753w = -1;
            this.f4754x = -1;
            this.f4755y = -1.0f;
            this.f4716A = 1.0f;
            this.f4718C = -1;
            this.f4720E = -1;
            this.f4721F = -1;
            this.f4722G = -1;
            this.f4723H = -1;
            this.f4726K = -1;
            this.f4727L = 1;
            this.f4728M = -1;
            this.f4729N = -1;
            this.f4730O = 0;
            this.f4737g = 0;
        }
    }
}
