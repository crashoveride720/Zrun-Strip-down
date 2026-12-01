package p370he;

import android.util.Pair;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.j60;
import com.google.android.gms.internal.ads.p22;
import ke.AbstractC15331b;
import ke.C15330a;
import p515od.EnumC16748c;
import p657ud.C19070s;

/* JADX INFO: renamed from: he.v0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14306v0 extends AbstractC15331b {

    /* JADX INFO: renamed from: a */
    public final C14304u0 f78941a;

    /* JADX INFO: renamed from: b */
    public final p22 f78942b;

    /* JADX INFO: renamed from: c */
    public final boolean f78943c;

    /* JADX INFO: renamed from: d */
    public final int f78944d;

    /* JADX INFO: renamed from: e */
    public final long f78945e = C19070s.m92449o().mo89628b();

    /* JADX INFO: renamed from: f */
    public final Boolean f78946f;

    public C14306v0(C14304u0 c14304u0, boolean z10, int i10, Boolean bool, p22 p22Var) {
        this.f78941a = c14304u0;
        this.f78943c = z10;
        this.f78944d = i10;
        this.f78946f = bool;
        this.f78942b = p22Var;
    }

    /* JADX INFO: renamed from: c */
    public static long m75067c() {
        return C19070s.m92449o().mo89628b() + ((Long) j60.f50657h.m53280e()).longValue();
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: a */
    public final void mo49056a(String str) {
        Pair pair = new Pair("sgf_reason", str);
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", EnumC16748c.BANNER.name());
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        Pair pair6 = new Pair("lat_ms", Long.toString(m75068d()));
        int i10 = this.f78944d;
        Pair pair7 = new Pair("sgpc_rn", Integer.toString(i10));
        Pair pair8 = new Pair("sgpc_lsu", String.valueOf(this.f78946f));
        boolean z10 = this.f78943c;
        C14272g1.m75000e(this.f78942b, null, "sgpcf", pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, new Pair("tpc", true != z10 ? "0" : "1"));
        this.f78941a.m75056c(z10, new C14308w0(null, str, m75067c(), i10));
    }

    @Override // ke.AbstractC15331b
    /* JADX INFO: renamed from: b */
    public final void mo49057b(C15330a c15330a) {
        Pair pair = new Pair("se", "query_g");
        Pair pair2 = new Pair("ad_format", EnumC16748c.BANNER.name());
        Pair pair3 = new Pair("rtype", Integer.toString(6));
        Pair pair4 = new Pair("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        Pair pair5 = new Pair("lat_ms", Long.toString(m75068d()));
        int i10 = this.f78944d;
        Pair pair6 = new Pair("sgpc_rn", Integer.toString(i10));
        Pair pair7 = new Pair("sgpc_lsu", String.valueOf(this.f78946f));
        boolean z10 = this.f78943c;
        C14272g1.m75000e(this.f78942b, null, "sgpcs", pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("tpc", true != z10 ? "0" : "1"));
        this.f78941a.m75056c(z10, new C14308w0(c15330a, "", m75067c(), i10));
    }

    /* JADX INFO: renamed from: d */
    public final long m75068d() {
        return C19070s.m92449o().mo89628b() - this.f78945e;
    }
}
