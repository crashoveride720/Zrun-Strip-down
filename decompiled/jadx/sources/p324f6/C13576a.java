package p324f6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.a */
/* JADX INFO: loaded from: classes.dex */
public class C13576a extends AbstractC13578c<Boolean> {

    /* JADX INFO: renamed from: i */
    public static final String f76052i = AbstractC20542j.m96938f("BatteryChrgTracker");

    public C13576a(Context context, InterfaceC15243a interfaceC15243a) {
        super(context, interfaceC15243a);
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo72673g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        return intentFilter;
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: h */
    public void mo72674h(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        byte b10 = 0;
        AbstractC20542j.m96936c().mo96939a(f76052i, String.format("Received %s", action), new Throwable[0]);
        switch (action.hashCode()) {
            case -1886648615:
                if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b10 = -1;
                }
                break;
            case -54942926:
                b10 = !action.equals("android.os.action.DISCHARGING") ? (byte) -1 : (byte) 1;
                break;
            case 948344062:
                b10 = !action.equals("android.os.action.CHARGING") ? (byte) -1 : (byte) 2;
                break;
            case 1019184907:
                b10 = !action.equals("android.intent.action.ACTION_POWER_CONNECTED") ? (byte) -1 : (byte) 3;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                m72682d(Boolean.FALSE);
                break;
            case 1:
                m72682d(Boolean.FALSE);
                break;
            case 2:
                m72682d(Boolean.TRUE);
                break;
            case 3:
                m72682d(Boolean.TRUE);
                break;
        }
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo72672b() {
        Intent intentRegisterReceiver = this.f76059b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(m72676j(intentRegisterReceiver));
        }
        AbstractC20542j.m96936c().mo96940b(f76052i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m72676j(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }
}
