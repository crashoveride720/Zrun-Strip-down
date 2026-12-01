package np;

import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: np.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16593h {

    /* JADX INFO: renamed from: a */
    public final boolean f86330a;

    /* JADX INFO: renamed from: b */
    public final boolean f86331b;

    /* JADX INFO: renamed from: c */
    public final boolean f86332c;

    /* JADX INFO: renamed from: d */
    public final boolean f86333d;

    /* JADX INFO: renamed from: e */
    public final boolean f86334e;

    /* JADX INFO: renamed from: f */
    public final boolean f86335f;

    /* JADX INFO: renamed from: g */
    public final String f86336g;

    /* JADX INFO: renamed from: h */
    public final boolean f86337h;

    /* JADX INFO: renamed from: i */
    public final boolean f86338i;

    /* JADX INFO: renamed from: j */
    public final String f86339j;

    /* JADX INFO: renamed from: k */
    public final boolean f86340k;

    /* JADX INFO: renamed from: l */
    public final boolean f86341l;

    /* JADX INFO: renamed from: m */
    public final boolean f86342m;

    /* JADX INFO: renamed from: n */
    public final boolean f86343n;

    /* JADX INFO: renamed from: o */
    public final boolean f86344o;

    /* JADX INFO: renamed from: p */
    public EnumC16579a f86345p;

    public /* synthetic */ C16593h(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, InterfaceC16582b0 interfaceC16582b0, boolean z20, boolean z21, boolean z22, EnumC16579a enumC16579a, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & 128) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? "type" : str2, (i10 & 1024) != 0 ? false : z18, (i10 & 2048) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : interfaceC16582b0, (i10 & 8192) != 0 ? false : z20, (i10 & 16384) != 0 ? false : z21, (i10 & 32768) != 0 ? false : z22, (i10 & 65536) != 0 ? EnumC16579a.POLYMORPHIC : enumC16579a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83199a() {
        return this.f86344o;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m83200b() {
        return this.f86340k;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m83201c() {
        return this.f86333d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m83202d() {
        return this.f86343n;
    }

    /* JADX INFO: renamed from: e */
    public final String m83203e() {
        return this.f86339j;
    }

    /* JADX INFO: renamed from: f */
    public final EnumC16579a m83204f() {
        return this.f86345p;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m83205g() {
        return this.f86337h;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m83206h() {
        return this.f86342m;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m83207i() {
        return this.f86330a;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m83208j() {
        return this.f86335f;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m83209k() {
        return this.f86331b;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC16582b0 m83210l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m83211m() {
        return this.f86334e;
    }

    /* JADX INFO: renamed from: n */
    public final String m83212n() {
        return this.f86336g;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m83213o() {
        return this.f86341l;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m83214p() {
        return this.f86338i;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m83215q() {
        return this.f86332c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f86330a + ", ignoreUnknownKeys=" + this.f86331b + ", isLenient=" + this.f86332c + ", allowStructuredMapKeys=" + this.f86333d + ", prettyPrint=" + this.f86334e + ", explicitNulls=" + this.f86335f + ", prettyPrintIndent='" + this.f86336g + "', coerceInputValues=" + this.f86337h + ", useArrayPolymorphism=" + this.f86338i + ", classDiscriminator='" + this.f86339j + "', allowSpecialFloatingPointValues=" + this.f86340k + ", useAlternativeNames=" + this.f86341l + ", namingStrategy=null, decodeEnumsCaseInsensitive=" + this.f86342m + ", allowTrailingComma=" + this.f86343n + ", allowComments=" + this.f86344o + ", classDiscriminatorMode=" + this.f86345p + ')';
    }

    public C16593h(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, InterfaceC16582b0 interfaceC16582b0, boolean z20, boolean z21, boolean z22, EnumC16579a enumC16579a) {
        str.getClass();
        str2.getClass();
        enumC16579a.getClass();
        this.f86330a = z10;
        this.f86331b = z11;
        this.f86332c = z12;
        this.f86333d = z13;
        this.f86334e = z14;
        this.f86335f = z15;
        this.f86336g = str;
        this.f86337h = z16;
        this.f86338i = z17;
        this.f86339j = str2;
        this.f86340k = z18;
        this.f86341l = z19;
        this.f86342m = z20;
        this.f86343n = z21;
        this.f86344o = z22;
        this.f86345p = enumC16579a;
    }
}
