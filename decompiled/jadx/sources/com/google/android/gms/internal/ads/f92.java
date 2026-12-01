package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzba;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class f92 extends rl0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ h92 f47436a;

    public f92(h92 h92Var) {
        Objects.requireNonNull(h92Var);
        this.f47436a = h92Var;
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: e4 */
    public final void mo49153e4(zzba zzbaVar) {
        this.f47436a.f49168a.m54792d(zzbaVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: k5 */
    public final void mo49154k5(ParcelFileDescriptor parcelFileDescriptor) {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        h92 h92Var = this.f47436a;
        h92Var.f49168a.m54791c(new z92(autoCloseInputStream, h92Var.f49172e));
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: z4 */
    public final void mo49155z4(ParcelFileDescriptor parcelFileDescriptor, zzcch zzcchVar) {
        this.f47436a.f49168a.m54791c(new z92(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), zzcchVar));
    }
}
