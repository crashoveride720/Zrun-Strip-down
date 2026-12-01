package be;

import ae.C0182b;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import com.google.android.gms.internal.ads.rd0;
import p515od.AbstractC16760m;
import p515od.C16754g;
import p515od.C16766s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: be.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1586a {
    /* JADX INFO: renamed from: b */
    public static void m8273b(final Context context, final String str, final C16754g c16754g, final AbstractC1587b abstractC1587b) {
        C8690k.m45798j(context, "Context cannot be null.");
        C8690k.m45798j(str, "AdUnitId cannot be null.");
        C8690k.m45798j(c16754g, "AdRequest cannot be null.");
        C8690k.m45798j(abstractC1587b, "LoadCallback cannot be null.");
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        b40.m46816a(context);
        if (((Boolean) c60.f45150i.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: be.c
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC1587b abstractC1587b2 = abstractC1587b;
                        C16754g c16754g2 = c16754g;
                        Context context2 = context;
                        try {
                            new rd0(context2, str).m55094f(c16754g2.m83884a(), abstractC1587b2);
                        } catch (IllegalStateException e10) {
                            al0.m46323c(context2).mo46331b(e10, "InterstitialAd.load");
                        }
                    }
                });
                return;
            }
        }
        new rd0(context, str).m55094f(c16754g.m83884a(), abstractC1587b);
    }

    /* JADX INFO: renamed from: a */
    public abstract C16766s mo8274a();

    /* JADX INFO: renamed from: c */
    public abstract void mo8275c(AbstractC16760m abstractC16760m);

    /* JADX INFO: renamed from: d */
    public abstract void mo8276d(boolean z10);

    /* JADX INFO: renamed from: e */
    public abstract void mo8277e(Activity activity);
}
