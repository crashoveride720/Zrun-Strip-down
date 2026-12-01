package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p748y5.AbstractC20542j;
import p774z5.C21081i;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f6051a = AbstractC20542j.m96938f("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC20542j.m96936c().mo96939a(f6051a, String.format("Received intent %s", intent), new Throwable[0]);
        try {
            C21081i.m98462k(context).m98475t(goAsync());
        } catch (IllegalStateException e10) {
            AbstractC20542j.m96936c().mo96940b(f6051a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
