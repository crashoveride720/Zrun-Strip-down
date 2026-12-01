package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.o0 */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC8699o0 extends AbstractBinderC8683g1 {

    /* JADX INFO: renamed from: a */
    public AbstractC8669c f42345a;

    /* JADX INFO: renamed from: b */
    public final int f42346b;

    public BinderC8699o0(AbstractC8669c abstractC8669c, int i10) {
        this.f42345a = abstractC8669c;
        this.f42346b = i10;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8684h
    /* JADX INFO: renamed from: X4 */
    public final void mo45780X4(int i10, IBinder iBinder, zzj zzjVar) {
        AbstractC8669c abstractC8669c = this.f42345a;
        C8690k.m45798j(abstractC8669c, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        C8690k.m45797i(zzjVar);
        abstractC8669c.m45707Q(zzjVar);
        mo45781i2(i10, iBinder, zzjVar.zza);
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8684h
    /* JADX INFO: renamed from: i2 */
    public final void mo45781i2(int i10, IBinder iBinder, Bundle bundle) {
        C8690k.m45798j(this.f42345a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f42345a.m45699I(i10, iBinder, bundle, this.f42346b);
        this.f42345a = null;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8684h
    /* JADX INFO: renamed from: s4 */
    public final void mo45782s4(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
