package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class to1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f57115a;

    /* JADX INFO: renamed from: b */
    public final bi5 f57116b;

    /* JADX INFO: renamed from: c */
    public final bi5 f57117c;

    /* JADX INFO: renamed from: d */
    public final bi5 f57118d;

    public to1(mo1 mo1Var, bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f57115a = bi5Var;
        this.f57116b = bi5Var2;
        this.f57117c = bi5Var3;
        this.f57118d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static to1 m56305a(mo1 mo1Var, bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new to1(mo1Var, bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        final Context context = (Context) this.f57115a.mo45900p();
        final VersionInfoParcel versionInfoParcelM52554a = ((lz0) this.f57116b).m52554a();
        final z43 z43VarM57774a = ((x91) this.f57117c).m57774a();
        final t53 t53VarM50317a = ((he1) this.f57118d).m50317a();
        return new ym1(new gg1() { // from class: com.google.android.gms.internal.ads.lo1
            @Override // com.google.android.gms.internal.ads.gg1
            /* JADX INFO: renamed from: e */
            public final /* synthetic */ void mo46416e() {
                t53 t53Var = t53VarM50317a;
                JSONObject jSONObject = z43VarM57774a.f60707C;
                C19070s.m92453s().m99018g(context, versionInfoParcelM52554a.afmaVersion, jSONObject.toString(), t53Var.f56830g);
            }
        }, kq0.f51524h);
    }
}
