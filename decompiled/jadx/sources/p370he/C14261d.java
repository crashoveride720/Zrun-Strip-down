package p370he;

import ae.C0195o;
import android.util.Pair;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ff4;
import java.util.Objects;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: renamed from: he.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C14261d implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC14297r f78804a;

    public C14261d(BinderC14297r binderC14297r) {
        Objects.requireNonNull(binderC14297r);
        this.f78804a = binderC14297r;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        C19070s.m92446l().m57511l(th2, "SignalGeneratorImpl.initializeWebViewForSignalCollection");
        Pair pair = new Pair("sgf_reason", th2.getMessage());
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", EnumC16748c.BANNER.name());
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG);
        BinderC14297r binderC14297r = this.f78804a;
        C14272g1.m75000e(binderC14297r.m75029P6(), null, "sgf", pair, pair2, pair3, pair4, pair5, new Pair("sgi_rn", Integer.toString(binderC14297r.m75043o6().get())));
        int i10 = C21183m1.f102850b;
        C0195o.m905d("Failed to initialize webview for loading SDKCore. ", th2);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44217xb)).booleanValue() || binderC14297r.m75042n6().get()) {
            return;
        }
        if (binderC14297r.m75043o6().getAndIncrement() < ((Integer) C19327a0.m93451c().m58502d(b40.f44235yb)).intValue()) {
            binderC14297r.m75048w();
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Initialized webview successfully for SDKCore.");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44217xb)).booleanValue()) {
            BinderC14297r binderC14297r = this.f78804a;
            C14272g1.m75000e(binderC14297r.m75029P6(), null, "sgs", new Pair("se", "query_g"), new Pair("ad_format", EnumC16748c.BANNER.name()), new Pair("rtype", Integer.toString(6)), new Pair("scar", SpeechSynthesizer.PARAM_OPEN_UPLOG), new Pair("sgi_rn", Integer.toString(binderC14297r.m75043o6().get())));
            binderC14297r.m75042n6().set(true);
        }
    }
}
