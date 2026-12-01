package com.google.android.gms.common.internal;

import android.content.Intent;
import p516oe.InterfaceC16795h;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C8714w extends AbstractDialogInterfaceOnClickListenerC8716x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Intent f42358a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC16795h f42359b;

    public C8714w(Intent intent, InterfaceC16795h interfaceC16795h, int i10) {
        this.f42358a = intent;
        this.f42359b = interfaceC16795h;
    }

    @Override // com.google.android.gms.common.internal.AbstractDialogInterfaceOnClickListenerC8716x
    /* JADX INFO: renamed from: a */
    public final void mo45826a() {
        Intent intent = this.f42358a;
        if (intent != null) {
            this.f42359b.startActivityForResult(intent, 2);
        }
    }
}
