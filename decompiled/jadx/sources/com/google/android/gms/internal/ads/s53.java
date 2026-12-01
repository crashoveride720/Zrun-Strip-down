package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.common.internal.C8690k;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import p680vd.C19408n1;
import p680vd.InterfaceC19384j1;

/* JADX INFO: loaded from: classes4.dex */
public final class s53 {

    /* JADX INFO: renamed from: a */
    public zzm f56226a;

    /* JADX INFO: renamed from: b */
    public zzr f56227b;

    /* JADX INFO: renamed from: c */
    public String f56228c;

    /* JADX INFO: renamed from: d */
    public zzfw f56229d;

    /* JADX INFO: renamed from: e */
    public boolean f56230e;

    /* JADX INFO: renamed from: f */
    public ArrayList f56231f;

    /* JADX INFO: renamed from: g */
    public ArrayList f56232g;

    /* JADX INFO: renamed from: h */
    public zzbmv f56233h;

    /* JADX INFO: renamed from: i */
    public zzx f56234i;

    /* JADX INFO: renamed from: j */
    public AdManagerAdViewOptions f56235j;

    /* JADX INFO: renamed from: k */
    public PublisherAdViewOptions f56236k;

    /* JADX INFO: renamed from: l */
    public InterfaceC19384j1 f56237l;

    /* JADX INFO: renamed from: n */
    public zzbtf f56239n;

    /* JADX INFO: renamed from: r */
    public vm2 f56243r;

    /* JADX INFO: renamed from: t */
    public Bundle f56245t;

    /* JADX INFO: renamed from: w */
    public JSONArray f56248w;

    /* JADX INFO: renamed from: x */
    public C19408n1 f56249x;

    /* JADX INFO: renamed from: m */
    public int f56238m = 1;

    /* JADX INFO: renamed from: o */
    public final f53 f56240o = new f53();

    /* JADX INFO: renamed from: p */
    public boolean f56241p = false;

    /* JADX INFO: renamed from: q */
    public boolean f56242q = false;

    /* JADX INFO: renamed from: s */
    public boolean f56244s = false;

    /* JADX INFO: renamed from: u */
    public final AtomicLong f56246u = new AtomicLong();

    /* JADX INFO: renamed from: v */
    public boolean f56247v = false;

    /* JADX INFO: renamed from: A */
    public final s53 m55450A(zzm zzmVar) {
        this.f56226a = zzmVar;
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ JSONArray m55451B() {
        return this.f56248w;
    }

    /* JADX INFO: renamed from: C */
    public final s53 m55452C(C19408n1 c19408n1) {
        this.f56249x = c19408n1;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ C19408n1 m55453D() {
        return this.f56249x;
    }

    /* JADX INFO: renamed from: E */
    public final zzm m55454E() {
        return this.f56226a;
    }

    /* JADX INFO: renamed from: F */
    public final s53 m55455F(zzr zzrVar) {
        this.f56227b = zzrVar;
        return this;
    }

    /* JADX INFO: renamed from: G */
    public final s53 m55456G(boolean z10) {
        this.f56241p = z10;
        return this;
    }

    /* JADX INFO: renamed from: H */
    public final s53 m55457H(boolean z10) {
        this.f56242q = z10;
        return this;
    }

    /* JADX INFO: renamed from: I */
    public final zzr m55458I() {
        return this.f56227b;
    }

    /* JADX INFO: renamed from: J */
    public final s53 m55459J(String str) {
        this.f56228c = str;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public final String m55460K() {
        return this.f56228c;
    }

    /* JADX INFO: renamed from: L */
    public final s53 m55461L(zzfw zzfwVar) {
        this.f56229d = zzfwVar;
        return this;
    }

    /* JADX INFO: renamed from: M */
    public final f53 m55462M() {
        return this.f56240o;
    }

    /* JADX INFO: renamed from: N */
    public final s53 m55463N(boolean z10) {
        this.f56230e = z10;
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final s53 m55464O(int i10) {
        this.f56238m = i10;
        return this;
    }

    /* JADX INFO: renamed from: P */
    public final s53 m55465P(ArrayList arrayList) {
        this.f56231f = arrayList;
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public final s53 m55466Q(ArrayList arrayList) {
        this.f56232g = arrayList;
        return this;
    }

    /* JADX INFO: renamed from: R */
    public final s53 m55467R(zzbmv zzbmvVar) {
        this.f56233h = zzbmvVar;
        return this;
    }

    /* JADX INFO: renamed from: S */
    public final s53 m55468S(zzx zzxVar) {
        this.f56234i = zzxVar;
        return this;
    }

    /* JADX INFO: renamed from: T */
    public final s53 m55469T(zzbtf zzbtfVar) {
        this.f56239n = zzbtfVar;
        this.f56229d = new zzfw(false, true, false);
        return this;
    }

    /* JADX INFO: renamed from: U */
    public final s53 m55470U(PublisherAdViewOptions publisherAdViewOptions) {
        this.f56236k = publisherAdViewOptions;
        if (publisherAdViewOptions != null) {
            this.f56230e = publisherAdViewOptions.zza();
            this.f56237l = publisherAdViewOptions.zzb();
        }
        return this;
    }

    /* JADX INFO: renamed from: V */
    public final s53 m55471V(AdManagerAdViewOptions adManagerAdViewOptions) {
        this.f56235j = adManagerAdViewOptions;
        if (adManagerAdViewOptions != null) {
            this.f56230e = adManagerAdViewOptions.getManualImpressionsEnabled();
        }
        return this;
    }

    /* JADX INFO: renamed from: W */
    public final s53 m55472W(vm2 vm2Var) {
        this.f56243r = vm2Var;
        return this;
    }

    /* JADX INFO: renamed from: X */
    public final s53 m55473X(boolean z10) {
        this.f56244s = true;
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public final s53 m55474Y(Bundle bundle) {
        this.f56245t = bundle;
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public final long m55475Z() {
        return this.f56246u.get();
    }

    /* JADX INFO: renamed from: a */
    public final s53 m55476a(t53 t53Var) {
        this.f56240o.m49059a(t53Var.f56839p.f48157a);
        this.f56226a = t53Var.f56827d;
        this.f56227b = t53Var.f56829f;
        this.f56249x = t53Var.f56847x;
        this.f56228c = t53Var.f56830g;
        this.f56229d = t53Var.f56824a;
        this.f56231f = t53Var.f56831h;
        this.f56232g = t53Var.f56832i;
        this.f56233h = t53Var.f56833j;
        this.f56234i = t53Var.f56834k;
        m55471V(t53Var.f56836m);
        m55470U(t53Var.f56837n);
        this.f56241p = t53Var.f56840q;
        this.f56242q = t53Var.f56841r;
        this.f56243r = t53Var.f56826c;
        this.f56244s = t53Var.f56842s;
        this.f56245t = t53Var.f56843t;
        this.f56246u.set(t53Var.f56844u.get());
        this.f56247v = t53Var.f56845v;
        this.f56248w = t53Var.f56846w;
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public final s53 m55477a0(long j10) {
        this.f56246u.set(j10);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final t53 m55478b() {
        C8690k.m45798j(this.f56228c, "ad unit must not be null");
        C8690k.m45798j(this.f56227b, "ad size must not be null");
        C8690k.m45798j(this.f56226a, "ad request must not be null");
        return new t53(this, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final s53 m55479b0(boolean z10) {
        this.f56247v = true;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m55480c() {
        return this.f56241p;
    }

    /* JADX INFO: renamed from: c0 */
    public final s53 m55481c0(JSONArray jSONArray) {
        this.f56248w = jSONArray;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m55482d() {
        return this.f56242q;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ zzm m55483e() {
        return this.f56226a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ zzr m55484f() {
        return this.f56227b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String m55485g() {
        return this.f56228c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ zzfw m55486h() {
        return this.f56229d;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean m55487i() {
        return this.f56230e;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ArrayList m55488j() {
        return this.f56231f;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ArrayList m55489k() {
        return this.f56232g;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ zzbmv m55490l() {
        return this.f56233h;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ zzx m55491m() {
        return this.f56234i;
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AdManagerAdViewOptions m55492n() {
        return this.f56235j;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ PublisherAdViewOptions m55493o() {
        return this.f56236k;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ InterfaceC19384j1 m55494p() {
        return this.f56237l;
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int m55495q() {
        return this.f56238m;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ zzbtf m55496r() {
        return this.f56239n;
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ f53 m55497s() {
        return this.f56240o;
    }

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ boolean m55498t() {
        return this.f56241p;
    }

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ boolean m55499u() {
        return this.f56242q;
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ vm2 m55500v() {
        return this.f56243r;
    }

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ boolean m55501w() {
        return this.f56244s;
    }

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Bundle m55502x() {
        return this.f56245t;
    }

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ AtomicLong m55503y() {
        return this.f56246u;
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ boolean m55504z() {
        return this.f56247v;
    }
}
