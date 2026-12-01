package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import p577qd.AbstractC17654a;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gy */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC9023gy extends AbstractBinderC9283ny {

    /* JADX INFO: renamed from: a */
    public final AbstractC17654a.a f48881a;

    /* JADX INFO: renamed from: b */
    public final String f48882b;

    public BinderC9023gy(AbstractC17654a.a aVar, String str) {
        this.f48881a = aVar;
        this.f48882b = str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: Z */
    public final void mo49698Z(zze zzeVar) {
        AbstractC17654a.a aVar = this.f48881a;
        if (aVar != null) {
            aVar.mo9348a(zzeVar.zzb());
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: b */
    public final void mo49699b(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: z1 */
    public final void mo49700z1(InterfaceC9208ly interfaceC9208ly) {
        AbstractC17654a.a aVar = this.f48881a;
        if (aVar != null) {
            aVar.mo9349b(new C9060hy(interfaceC9208ly, this.f48882b));
        }
    }
}
