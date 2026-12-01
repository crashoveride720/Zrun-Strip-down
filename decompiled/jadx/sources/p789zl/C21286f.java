package p789zl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.PowerManager;
import p467lq.C15836a;

/* JADX INFO: renamed from: zl.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C21286f {

    /* JADX INFO: renamed from: a */
    public static final C21286f f103108a = new C21286f();

    /* JADX INFO: renamed from: a */
    public final boolean m99200a(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        return ((PowerManager) systemService).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    /* JADX INFO: renamed from: b */
    public final void m99201b(Context context) {
        context.getClass();
        if (m99200a(context)) {
            return;
        }
        try {
            Intent data = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + context.getPackageName()));
            data.getClass();
            context.startActivity(data);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("BatteryOptimizationUtil").mo80955c(e10, "requestIgnoreBatteryOptimizations failed", new Object[0]);
        }
    }
}
