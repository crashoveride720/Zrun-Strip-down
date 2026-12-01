package com.baidu.p055ar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;

/* JADX INFO: renamed from: com.baidu.ar.lr */
/* JADX INFO: loaded from: classes.dex */
public class C3306lr extends BroadcastReceiver {

    /* JADX INFO: renamed from: Eq */
    private a f15632Eq;

    /* JADX INFO: renamed from: com.baidu.ar.lr$a */
    public interface a {
        /* JADX INFO: renamed from: aa */
        void mo14618aa(int i10);
    }

    /* JADX INFO: renamed from: a */
    public void m14617a(a aVar) {
        this.f15632Eq = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetworkInfo networkInfo;
        a aVar;
        if ("android.net.wifi.WIFI_STATE_CHANGED".equals(intent.getAction())) {
            intent.getIntExtra("wifi_state", 0);
        }
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || (networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo")) == null) {
            return;
        }
        if (NetworkInfo.State.CONNECTED != networkInfo.getState() || !networkInfo.isAvailable()) {
            a aVar2 = this.f15632Eq;
            if (aVar2 != null) {
                aVar2.mo14618aa(2);
                return;
            }
            return;
        }
        if ((networkInfo.getType() == 1 || networkInfo.getType() == 0) && (aVar = this.f15632Eq) != null) {
            aVar.mo14618aa(1);
        }
    }

    public void removeAllCallback() {
        this.f15632Eq = null;
    }
}
