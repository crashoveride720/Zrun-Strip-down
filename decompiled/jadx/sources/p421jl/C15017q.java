package p421jl;

import android.content.Context;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import p789zl.C21275b0;

/* JADX INFO: renamed from: jl.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15017q {
    /* JADX INFO: renamed from: a */
    public static String m77573a(Context context) {
        if (m77576d(context)) {
            return "1694dab318854c772bb1933479f42f17";
        }
        String packageName = context.getPackageName();
        if ("com.zijun.zrun".equals(packageName)) {
            return "6828d843fe51745bcde3b8e498794423";
        }
        C14997m.m77534d("WaEnvConfig", "currentChannel: no PROD channel registered for " + packageName + ", fallback to TEST channel");
        return "1694dab318854c772bb1933479f42f17";
    }

    /* JADX INFO: renamed from: b */
    public static WaEnvironment m77574b(Context context) {
        return m77576d(context) ? WaEnvironment.TEST : WaEnvironment.PRODUCTION;
    }

    /* JADX INFO: renamed from: c */
    public static String m77575c(Context context) {
        return m77576d(context) ? "TEST" : "PRODUCTION";
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77576d(Context context) {
        return C21275b0.f103086a.m99167a("wa_env_test", false);
    }

    /* JADX INFO: renamed from: e */
    public static void m77577e(Context context, boolean z10) {
        C21275b0.f103086a.m99175p("wa_env_test", Boolean.valueOf(z10));
        C14997m.m77533c("WaEnvConfig", "wa env -> ".concat(z10 ? "TEST" : "PRODUCTION"));
    }
}
