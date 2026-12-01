package p457le;

import ae.C0182b;
import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.nn0;
import p515od.C16754g;
import p515od.C16766s;
import p515od.InterfaceC16764q;
import p680vd.C19327a0;

/* JADX INFO: renamed from: le.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15720c {
    /* JADX INFO: renamed from: b */
    public static void m80773b(final Context context, final String str, final C16754g c16754g, final AbstractC15721d abstractC15721d) {
        C8690k.m45798j(context, "Context cannot be null.");
        C8690k.m45798j(str, "AdUnitId cannot be null.");
        C8690k.m45798j(c16754g, "AdRequest cannot be null.");
        C8690k.m45798j(abstractC15721d, "LoadCallback cannot be null.");
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        b40.m46816a(context);
        if (((Boolean) c60.f45152k.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: le.f
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC15721d abstractC15721d2 = abstractC15721d;
                        C16754g c16754g2 = c16754g;
                        Context context2 = context;
                        try {
                            new nn0(context2, str).m53523d(c16754g2.m83884a(), abstractC15721d2);
                        } catch (IllegalStateException e10) {
                            al0.m46323c(context2).mo46331b(e10, "RewardedAd.load");
                        }
                    }
                });
                return;
            }
        }
        C0195o.m902a("Loading on UI thread");
        new nn0(context, str).m53523d(c16754g.m83884a(), abstractC15721d);
    }

    /* JADX INFO: renamed from: a */
    public abstract C16766s mo53521a();

    /* JADX INFO: renamed from: c */
    public abstract void mo53522c(Activity activity, InterfaceC16764q interfaceC16764q);
}
