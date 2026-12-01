package com.google.android.gms.ads;

import ae.C0195o;
import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.ig0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes3.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            C19466x.m93623b().m93605j(this, new ig0()).mo47746B0(intent);
        } catch (RemoteException e10) {
            C0195o.m904c("RemoteException calling handleNotificationIntent: ".concat(e10.toString()));
        }
    }
}
