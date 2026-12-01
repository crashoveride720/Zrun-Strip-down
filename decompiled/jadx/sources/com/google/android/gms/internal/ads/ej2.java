package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ej2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ fk2 f46971a;

    public /* synthetic */ ej2(fk2 fk2Var, byte[] bArr) {
        Objects.requireNonNull(fk2Var);
        this.f46971a = fk2Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        this.f46971a.m49331f().execute(new Runnable() { // from class: com.google.android.gms.internal.ads.di2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f45968a.f46971a.m49329d(context);
            }
        });
    }
}
