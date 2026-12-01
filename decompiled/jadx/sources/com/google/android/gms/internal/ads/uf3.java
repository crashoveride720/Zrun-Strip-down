package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zzfp;
import java.util.concurrent.ScheduledExecutorService;
import p518og.InterfaceFutureC16850n;
import p658ue.BinderC19072b;
import p680vd.C19327a0;
import p680vd.InterfaceC19328a1;
import p680vd.InterfaceC19342c1;
import p680vd.InterfaceC19457v2;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class uf3 extends of3 {
    public uf3(ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19328a1 interfaceC19328a1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e) {
        super(clientApi, context, i10, q63Var, zzfpVar, interfaceC19328a1, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007e  */
    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: w */
    public final InterfaceFutureC16850n mo50319w(Context context) {
        q43 q43Var;
        uf3 uf3Var;
        mg0 mg0VarM54614d = this.f53841d.m54614d();
        if (mg0VarM54614d != null && (q43Var = (q43) this.f53838a.mo45549W1(BinderC19072b.m92462n1(context), ((zzfp) this.f53842e.get()).zza, mg0VarM54614d, this.f53840c)) != null) {
            gg4 gg4VarM49718C = gg4.m49718C();
            try {
                m53857b(((zzfp) this.f53842e.get()).zzc);
                zd3 zd3Var = this.f53843f;
                if (zd3Var == null) {
                    uf3Var = this;
                } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f43758Y)).booleanValue()) {
                    uf3Var = this;
                    try {
                        q43Var.m54583b6(new ke3(zd3Var, this.f53851n, ((Long) C19327a0.m93451c().m58502d(b40.f43811b0)).longValue(), uf3Var));
                    } catch (RemoteException unused) {
                        C0195o.m907f("Failed to load rewarded ad.");
                        return jf4.m51320c(new ae3(1, "remote exception"));
                    }
                } else {
                    uf3Var = this;
                }
                q43Var.mo47866t1(((zzfp) uf3Var.f53842e.get()).zzc, new tf3(q43Var, new bf3(this, gg4VarM49718C), ((zzfp) uf3Var.f53842e.get()).zza));
                return gg4VarM49718C;
            } catch (RemoteException unused2) {
            }
        }
        return jf4.m51320c(new ae3(1, "Failed to create a rewarded ad."));
    }

    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: x */
    public final long mo50320x() {
        return ((Long) C19327a0.m93451c().m58502d(b40.f43724W)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: y */
    public final /* bridge */ /* synthetic */ InterfaceC19457v2 mo50321y(Object obj) {
        try {
            return ((en0) obj).mo47862K0();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Failed to get response info for the rewarded ad.", e10);
            return null;
        }
    }

    public uf3(String str, ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e, zd3 zd3Var) {
        super(str, clientApi, context, i10, q63Var, zzfpVar, interfaceC19342c1, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e, zd3Var);
    }
}
