package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C8712v extends AbstractDialogInterfaceOnClickListenerC8716x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f42355a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Activity f42356b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f42357c;

    public C8712v(Intent intent, Activity activity, int i10) {
        this.f42355a = intent;
        this.f42356b = activity;
        this.f42357c = i10;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterfaceOnClickListenerC8716x
    /* JADX INFO: renamed from: a */
    public final void mo45826a() {
        Intent intent = this.f42355a;
        if (intent != null) {
            this.f42356b.startActivityForResult(intent, this.f42357c);
        }
    }
}
