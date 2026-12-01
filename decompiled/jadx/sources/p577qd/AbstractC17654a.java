package p577qd;

import ae.C0182b;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.internal.ads.C9507ty;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.c60;
import p515od.AbstractC16752e;
import p515od.AbstractC16760m;
import p515od.C16754g;
import p515od.C16766s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: qd.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC17654a {

    /* JADX INFO: renamed from: qd.a$a */
    public static abstract class a extends AbstractC16752e<AbstractC17654a> {
    }

    /* JADX INFO: renamed from: b */
    public static void m86203b(final Context context, final String str, final C16754g c16754g, final a aVar) {
        C8690k.m45798j(context, "Context cannot be null.");
        C8690k.m45798j(str, "adUnitId cannot be null.");
        C8690k.m45798j(c16754g, "AdRequest cannot be null.");
        C8690k.m45793e("#008 Must be called on the main UI thread.");
        b40.m46816a(context);
        if (((Boolean) c60.f45145d.m53280e()).booleanValue()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43788Zc)).booleanValue()) {
                C0182b.f758b.execute(new Runnable() { // from class: qd.b
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AbstractC17654a.a aVar2 = aVar;
                        C16754g c16754g2 = c16754g;
                        Context context2 = context;
                        try {
                            new C9507ty(context2, str, c16754g2.m83884a(), aVar2).m56356a();
                        } catch (IllegalStateException e10) {
                            al0.m46323c(context2).mo46331b(e10, "AppOpenAd.load");
                        }
                    }
                });
                return;
            }
        }
        new C9507ty(context, str, c16754g.m83884a(), aVar).m56356a();
    }

    /* JADX INFO: renamed from: a */
    public abstract C16766s mo50479a();

    /* JADX INFO: renamed from: c */
    public abstract void mo50480c(AbstractC16760m abstractC16760m);

    /* JADX INFO: renamed from: d */
    public abstract void mo50481d(Activity activity);
}
