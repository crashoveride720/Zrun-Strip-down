package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Iterator;
import java.util.List;
import p362h6.C14170p;
import p748y5.AbstractC20542j;
import p748y5.C20534b;
import p748y5.EnumC20543k;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintProxy extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f6045a = AbstractC20542j.m96938f("ConstraintProxy");

    public static class BatteryChargingProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class BatteryNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class NetworkStateProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    public static class StorageNotLowProxy extends ConstraintProxy {
        @Override // androidx.work.impl.background.systemalarm.ConstraintProxy, android.content.BroadcastReceiver
        public /* bridge */ /* synthetic */ void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6871a(Context context, List<C14170p> list) {
        Iterator<C14170p> it = list.iterator();
        boolean zM96910f = false;
        boolean zM96911g = false;
        boolean zM96913i = false;
        boolean z10 = false;
        while (it.hasNext()) {
            C20534b c20534b = it.next().f78232j;
            zM96910f |= c20534b.m96910f();
            zM96911g |= c20534b.m96911g();
            zM96913i |= c20534b.m96913i();
            z10 |= c20534b.m96906b() != EnumC20543k.NOT_REQUIRED;
            if (zM96910f && zM96911g && zM96913i && z10) {
                break;
            }
        }
        context.sendBroadcast(ConstraintProxyUpdateReceiver.m6872a(context, zM96910f, zM96911g, zM96913i, z10));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC20542j.m96936c().mo96939a(f6045a, String.format("onReceive : %s", intent), new Throwable[0]);
        context.startService(C1291a.m6875a(context));
    }
}
