package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import p387i6.C14498g;
import p748y5.AbstractC20542j;
import p774z5.C21081i;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f6046a = AbstractC20542j.m96938f("ConstrntProxyUpdtRecvr");

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver$a */
    public class RunnableC1290a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Intent f6047a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f6048b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ BroadcastReceiver.PendingResult f6049c;

        public RunnableC1290a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.f6047a = intent;
            this.f6048b = context;
            this.f6049c = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.f6047a.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra2 = this.f6047a.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                boolean booleanExtra3 = this.f6047a.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                boolean booleanExtra4 = this.f6047a.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                AbstractC20542j.m96936c().mo96939a(ConstraintProxyUpdateReceiver.f6046a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                C14498g.m75839a(this.f6048b, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                C14498g.m75839a(this.f6048b, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                C14498g.m75839a(this.f6048b, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                C14498g.m75839a(this.f6048b, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.f6049c.finish();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Intent m6872a(Context context, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intent intent = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
        intent.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z11).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z13);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(action)) {
            C21081i.m98462k(context).m98471p().mo78890b(new RunnableC1290a(intent, context, goAsync()));
        } else {
            AbstractC20542j.m96936c().mo96939a(f6046a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        }
    }
}
