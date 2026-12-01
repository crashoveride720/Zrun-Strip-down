package p781zd;

import ae.C0195o;
import android.util.Log;
import com.google.android.gms.internal.ads.g60;

/* JADX INFO: renamed from: zd.m1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21183m1 extends C0195o {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f102850b = 0;

    /* JADX INFO: renamed from: k */
    public static void m98902k(String str) {
        if (m98904m()) {
            if (str == null || str.length() <= 4000) {
                Log.v("Ads", str);
                return;
            }
            boolean z10 = true;
            for (String str2 : C0195o.f791a.m57267f(str)) {
                if (z10) {
                    Log.v("Ads", str2);
                } else {
                    Log.v("Ads-cont", str2);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m98903l(String str, Throwable th2) {
        if (m98904m()) {
            Log.v("Ads", str, th2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m98904m() {
        return C0195o.m911j(2) && ((Boolean) g60.f48162a.m53280e()).booleanValue();
    }
}
