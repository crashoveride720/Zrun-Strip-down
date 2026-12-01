package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.ads.internal.client.zzr;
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
public final class he3 extends of3 {
    public he3(ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19328a1 interfaceC19328a1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e) {
        super(clientApi, context, i10, q63Var, zzfpVar, interfaceC19328a1, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: w */
    public final InterfaceFutureC16850n mo50319w(Context context) {
        c13 c13Var;
        he3 he3Var;
        mg0 mg0VarM54614d = this.f53841d.m54614d();
        if (mg0VarM54614d != null && (c13Var = (c13) this.f53838a.mo45555i5(BinderC19072b.m92462n1(context), zzr.zzd(), ((zzfp) this.f53842e.get()).zza, mg0VarM54614d, this.f53840c)) != null) {
            gg4 gg4VarM49718C = gg4.m49718C();
            try {
                m53857b(((zzfp) this.f53842e.get()).zzc);
                zd3 zd3Var = this.f53843f;
                if (zd3Var == null) {
                    he3Var = this;
                } else if (((Boolean) C19327a0.m93451c().m58502d(b40.f43758Y)).booleanValue()) {
                    he3Var = this;
                    try {
                        c13Var.m47525a6(new ke3(zd3Var, this.f53851n, ((Long) C19327a0.m93451c().m58502d(b40.f43829c0)).longValue(), he3Var));
                    } catch (RemoteException e10) {
                        e = e10;
                        C0195o.m908g("Failed to load app open ad.", e);
                        return jf4.m51320c(new ae3(1, "remote exception"));
                    }
                } else {
                    he3Var = this;
                }
                c13Var.mo47537k2(new ge3(new bf3(this, gg4VarM49718C), ((zzfp) he3Var.f53842e.get()).zza));
                c13Var.mo47507E2(((zzfp) he3Var.f53842e.get()).zzc);
                return gg4VarM49718C;
            } catch (RemoteException e11) {
                e = e11;
            }
        }
        return jf4.m51320c(new ae3(1, "Failed to create an app open ad manager."));
    }

    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: x */
    public final long mo50320x() {
        return ((Long) C19327a0.m93451c().m58502d(b40.f43741X)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.of3
    /* JADX INFO: renamed from: y */
    public final /* bridge */ /* synthetic */ InterfaceC19457v2 mo50321y(Object obj) {
        try {
            return ((InterfaceC9208ly) obj).mo51533e();
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m903b("Failed to get response info for the app open ad.", e10);
            return null;
        }
    }

    public he3(String str, ClientApi clientApi, Context context, int i10, q63 q63Var, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1, ScheduledExecutorService scheduledExecutorService, l93 l93Var, ie3 ie3Var, InterfaceC18466e interfaceC18466e, zd3 zd3Var) {
        super(str, clientApi, context, i10, q63Var, zzfpVar, interfaceC19342c1, scheduledExecutorService, l93Var, ie3Var, interfaceC18466e, zd3Var);
    }
}
