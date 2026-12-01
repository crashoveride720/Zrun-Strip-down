package p781zd;

import ae.C0192l;
import ae.C0195o;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.internal.ads.a60;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.nq0;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: zd.l1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21179l1 {
    /* JADX INFO: renamed from: a */
    public static void m98898a(Context context) {
        Object obj = C0192l.f778b;
        if (((Boolean) a60.f42599a.m53280e()).booleanValue()) {
            try {
                if (Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) == 0 || C0192l.m879i()) {
                    return;
                }
                InterfaceFutureC16850n interfaceFutureC16850nMo54002b = new C21139b1(context).mo54002b();
                int i10 = C21183m1.f102850b;
                C0195o.m906e("Updating ad debug logging enablement.");
                nq0.m53596a(interfaceFutureC16850nMo54002b, "AdDebugLogUpdater.updateEnablement", kq0.f51524h);
            } catch (Exception e10) {
                C0195o.m908g("Fail to determine debug setting.", e10);
            }
        }
    }
}
