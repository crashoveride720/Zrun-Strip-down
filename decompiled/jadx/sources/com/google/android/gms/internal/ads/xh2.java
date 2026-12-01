package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.ArrayList;
import p658ue.BinderC19072b;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class xh2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f59740a;

    /* JADX INFO: renamed from: b */
    public final nq1 f59741b;

    /* JADX INFO: renamed from: c */
    public ah0 f59742c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f59743d;

    public xh2(Context context, nq1 nq1Var, VersionInfoParcel versionInfoParcel) {
        this.f59740a = context;
        this.f59741b = nq1Var;
        this.f59743d = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        ArrayList arrayList = l53Var.f51865a.f49108a.f56831h;
        if (!arrayList.contains(Integer.toString(6))) {
            throw new wi2(2, "Unified must be used for RTB.");
        }
        gs1 gs1VarM49868G = gs1.m49868G(this.f59742c);
        if (!arrayList.contains(Integer.toString(gs1VarM49868G.m49915k0()))) {
            throw new wi2(1, "No corresponding native ad listener");
        }
        is1 is1VarMo53602e = this.f59741b.mo53602e(new w91(l53Var, z43Var, hf2Var.f49242a), new rs1(gs1VarM49868G), new mu1(null, null, this.f59742c));
        ((ug2) hf2Var.f49244c).m56591b6(is1VarMo53602e.mo47428g());
        return is1VarMo53602e.mo51061h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            ji0 ji0Var = (ji0) hf2Var.f49243b;
            ji0Var.mo50359o0(z43Var.f60740Z);
            int i10 = this.f59743d.clientJarVersion;
            int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43351A2)).intValue();
            String str = z43Var.f60735U;
            if (i10 < iIntValue) {
                ji0Var.mo50363z5(str, z43Var.f60783v.toString(), l53Var.f51865a.f49108a.f56827d, BinderC19072b.m92462n1(this.f59740a), new wh2(this, hf2Var, null), (sg0) hf2Var.f49244c);
                return;
            }
            String string = z43Var.f60783v.toString();
            t53 t53Var = l53Var.f51865a.f49108a;
            ji0Var.mo50356P3(str, string, t53Var.f56827d, BinderC19072b.m92462n1(this.f59740a), new wh2(this, hf2Var, null), (sg0) hf2Var.f49244c, t53Var.f56833j);
        } catch (RemoteException e10) {
            wz1.m57650a(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m57860c(ah0 ah0Var) {
        this.f59742c = ah0Var;
    }
}
