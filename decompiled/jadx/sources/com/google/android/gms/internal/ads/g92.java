package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzba;

/* JADX INFO: loaded from: classes4.dex */
public final class g92 extends rl0 {

    /* JADX INFO: renamed from: a */
    public final qq0 f48230a;

    /* JADX INFO: renamed from: b */
    public final zzcch f48231b;

    public g92(qq0 qq0Var, zzcch zzcchVar) {
        this.f48230a = qq0Var;
        this.f48231b = zzcchVar;
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: e4 */
    public final void mo49153e4(zzba zzbaVar) {
        this.f48230a.m54792d(zzbaVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: k5 */
    public final void mo49154k5(ParcelFileDescriptor parcelFileDescriptor) {
        this.f48230a.m54791c(new z92(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f48231b));
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: z4 */
    public final void mo49155z4(ParcelFileDescriptor parcelFileDescriptor, zzcch zzcchVar) {
        this.f48230a.m54791c(new z92(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), zzcchVar));
    }
}
