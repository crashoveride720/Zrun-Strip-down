package p781zd;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import com.google.android.gms.internal.ads.C9396qz;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.ce2;
import com.google.android.gms.internal.ads.ew0;
import com.google.android.gms.internal.ads.kx0;
import com.google.android.gms.internal.ads.sv0;
import com.google.android.gms.internal.ads.w20;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.g2 */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(26)
public class C21160g2 extends C21156f2 {
    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: b */
    public final ew0 mo98872b(sv0 sv0Var, C9396qz c9396qz, boolean z10, ce2 ce2Var) {
        return new kx0(sv0Var, c9396qz, z10, ce2Var);
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: d */
    public final w20 mo98873d(Context context, TelephonyManager telephonyManager) {
        C19070s.m92441g();
        if (C21148d2.m98818d(context, "android.permission.ACCESS_NETWORK_STATE") && telephonyManager.isDataEnabled()) {
            return w20.ENUM_TRUE;
        }
        return w20.ENUM_FALSE;
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: e */
    public final void mo98874e(Context context, String str, String str2) {
        NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) C19327a0.m93451c().m58502d(b40.f43803aa)).intValue());
        notificationChannel.setShowBadge(false);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: f */
    public final boolean mo98875f(Context context, String str) {
        NotificationChannel notificationChannel = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationChannel("offline_notification_channel");
        return notificationChannel != null && notificationChannel.getImportance() == 0;
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: g */
    public final Intent mo98876g(Activity activity) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        return intent;
    }
}
