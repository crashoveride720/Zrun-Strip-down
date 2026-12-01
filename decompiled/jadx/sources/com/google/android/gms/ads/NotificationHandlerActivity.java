package com.google.android.gms.ads;

import ae.C0195o;
import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.uj0;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes3.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            uj0 uj0VarM93605j = C19466x.m93623b().m93605j(this, new ig0());
            if (uj0VarM93605j == null) {
                C0195o.m904c("OfflineUtils is null");
            } else {
                uj0VarM93605j.mo47746B0(getIntent());
            }
        } catch (RemoteException e10) {
            C0195o.m904c("RemoteException calling handleNotificationIntent: ".concat(e10.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
