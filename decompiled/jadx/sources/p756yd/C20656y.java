package p756yd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.gn1;
import com.google.android.gms.internal.ads.j22;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.InterfaceC19326a;
import p781zd.C21148d2;

/* JADX INFO: renamed from: yd.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C20656y {
    /* JADX INFO: renamed from: a */
    public static final void m97256a(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z10, j22 j22Var) {
        if (adOverlayInfoParcel.zzk == 4 && adOverlayInfoParcel.zzc == null) {
            InterfaceC19326a interfaceC19326a = adOverlayInfoParcel.zzb;
            if (interfaceC19326a != null) {
                interfaceC19326a.mo45060B();
            }
            gn1 gn1Var = adOverlayInfoParcel.zzu;
            if (gn1Var != null) {
                gn1Var.mo47612E();
            }
            Activity activityMo50473I0 = adOverlayInfoParcel.zzd.mo50473I0();
            zzc zzcVar = adOverlayInfoParcel.zza;
            Context context2 = (zzcVar == null || !zzcVar.zzj || activityMo50473I0 == null) ? context : activityMo50473I0;
            C19070s.m92439e();
            C20621a.m97205b(context2, zzcVar, adOverlayInfoParcel.zzi, zzcVar != null ? zzcVar.zzi : null, j22Var, adOverlayInfoParcel.zzq);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.zzm.isClientJar);
        intent.putExtra("shouldCallOnOverlayOpened", z10);
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", adOverlayInfoParcel);
        intent.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", bundle);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43969jf)).booleanValue()) {
            C19070s.m92441g();
            C21148d2.m98800D(context, intent, j22Var, adOverlayInfoParcel.zzq);
        } else {
            C19070s.m92441g();
            C21148d2.m98847y(context, intent);
        }
    }
}
