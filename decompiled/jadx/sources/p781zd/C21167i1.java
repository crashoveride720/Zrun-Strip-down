package p781zd;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.internal.ads.b40;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.i1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21167i1 {

    /* JADX INFO: renamed from: d */
    public boolean f102826d;

    /* JADX INFO: renamed from: e */
    public Context f102827e;

    /* JADX INFO: renamed from: c */
    public boolean f102825c = false;

    /* JADX INFO: renamed from: b */
    public final Map f102824b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final BroadcastReceiver f102823a = new C21163h1(this);

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: a */
    public final synchronized void m98877a(Context context) {
        try {
            if (this.f102825c) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            this.f102827e = applicationContext;
            if (applicationContext == null) {
                this.f102827e = context;
            }
            b40.m46816a(this.f102827e);
            this.f102826d = ((Boolean) C19327a0.m93451c().m58502d(b40.f43746X4)).booleanValue();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
                this.f102827e.registerReceiver(this.f102823a, intentFilter);
            } else {
                this.f102827e.registerReceiver(this.f102823a, intentFilter, 4);
            }
            this.f102825c = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: b */
    public final synchronized void m98878b(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (this.f102826d) {
            this.f102824b.put(broadcastReceiver, intentFilter);
            return;
        }
        b40.m46816a(context);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43618Pc)).booleanValue() || Build.VERSION.SDK_INT < 33) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, 4);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m98879c(Context context, BroadcastReceiver broadcastReceiver) {
        if (this.f102826d) {
            this.f102824b.remove(broadcastReceiver);
        } else {
            context.unregisterReceiver(broadcastReceiver);
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final synchronized void m98880d(Context context, Intent intent) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : this.f102824b.entrySet()) {
                if (((IntentFilter) entry.getValue()).hasAction(intent.getAction())) {
                    arrayList.add((BroadcastReceiver) entry.getKey());
                }
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((BroadcastReceiver) arrayList.get(i10)).onReceive(context, intent);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
