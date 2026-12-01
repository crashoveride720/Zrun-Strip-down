package p387i6;

import android.content.ComponentName;
import android.content.Context;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: i6.g */
/* JADX INFO: loaded from: classes.dex */
public class C14498g {

    /* JADX INFO: renamed from: a */
    public static final String f79651a = AbstractC20542j.m96938f("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    public static void m75839a(Context context, Class<?> cls, boolean z10) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            AbstractC20542j.m96936c().mo96939a(f79651a, String.format("%s %s", cls.getName(), z10 ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e10) {
            AbstractC20542j.m96936c().mo96939a(f79651a, String.format("%s could not be %s", cls.getName(), z10 ? "enabled" : "disabled"), e10);
        }
    }
}
