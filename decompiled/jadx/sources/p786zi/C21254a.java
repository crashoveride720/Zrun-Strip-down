package p786zi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p382i1.C14437c;
import p402j1.C14715a;

/* JADX INFO: renamed from: zi.a */
/* JADX INFO: loaded from: classes2.dex */
public class C21254a {
    /* JADX INFO: renamed from: a */
    public static boolean m99093a(Context context, String str) {
        return C14715a.m76420a(context.getApplicationContext(), str) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m99094b(Context context, Intent intent) {
        return context.getApplicationContext().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* JADX INFO: renamed from: c */
    public static void m99095c(Context context) {
        Context applicationContext = context.getApplicationContext();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + applicationContext.getPackageName()));
        if (m99094b(context, intent)) {
            applicationContext.startActivity(intent.addFlags(268435456));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m99096d(Activity activity, String[] strArr, int i10) {
        C14437c.m75378q(activity, strArr, i10);
    }
}
