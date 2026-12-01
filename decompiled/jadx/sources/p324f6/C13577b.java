package p324f6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.b */
/* JADX INFO: loaded from: classes.dex */
public class C13577b extends AbstractC13578c<Boolean> {

    /* JADX INFO: renamed from: i */
    public static final String f76053i = AbstractC20542j.m96938f("BatteryNotLowTracker");

    public C13577b(Context context, InterfaceC15243a interfaceC15243a) {
        super(context, interfaceC15243a);
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo72673g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: h */
    public void mo72674h(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f76053i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.BATTERY_OKAY")) {
            m72682d(Boolean.TRUE);
        } else if (action.equals("android.intent.action.BATTERY_LOW")) {
            m72682d(Boolean.FALSE);
        }
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo72672b() {
        Intent intentRegisterReceiver = this.f76059b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(intentRegisterReceiver.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1)) / ((float) intentRegisterReceiver.getIntExtra("scale", -1)) > 0.15f);
        }
        AbstractC20542j.m96936c().mo96940b(f76053i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}
