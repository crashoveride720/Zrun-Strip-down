package p324f6;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;

/* JADX INFO: renamed from: f6.f */
/* JADX INFO: loaded from: classes.dex */
public class C13581f extends AbstractC13578c<Boolean> {

    /* JADX INFO: renamed from: i */
    public static final String f76071i = AbstractC20542j.m96938f("StorageNotLowTracker");

    public C13581f(Context context, InterfaceC15243a interfaceC15243a) {
        super(context, interfaceC15243a);
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: g */
    public IntentFilter mo72673g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // p324f6.AbstractC13578c
    /* JADX INFO: renamed from: h */
    public void mo72674h(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f76071i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            m72682d(Boolean.FALSE);
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            m72682d(Boolean.TRUE);
        }
    }

    @Override // p324f6.AbstractC13579d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean mo72672b() {
        Intent intentRegisterReceiver = this.f76059b.registerReceiver(null, mo72673g());
        if (intentRegisterReceiver == null || intentRegisterReceiver.getAction() == null) {
            return Boolean.TRUE;
        }
        String action = intentRegisterReceiver.getAction();
        action.getClass();
        if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            return Boolean.FALSE;
        }
        if (action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
            return Boolean.TRUE;
        }
        return null;
    }
}
