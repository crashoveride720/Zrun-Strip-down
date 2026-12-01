package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.google.android.gms.internal.ads.ig0;
import p658ue.BinderC19072b;
import p680vd.C19466x;
import p680vd.InterfaceC19433r2;

/* JADX INFO: loaded from: classes3.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC19433r2 interfaceC19433r2M93603h = C19466x.m93623b().m93603h(this, new ig0());
        if (interfaceC19433r2M93603h == null) {
            finish();
            return;
        }
        setContentView(R$layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            interfaceC19433r2M93603h.mo54609y2(stringExtra, BinderC19072b.m92462n1(this), BinderC19072b.m92462n1(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
