package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class m71 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final c71 f52473a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52474b;

    /* JADX INFO: renamed from: c */
    public final bi5 f52475c;

    /* JADX INFO: renamed from: d */
    public final bi5 f52476d;

    /* JADX INFO: renamed from: e */
    public final bi5 f52477e;

    public m71(c71 c71Var, bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f52473a = c71Var;
        this.f52474b = bi5Var;
        this.f52475c = bi5Var2;
        this.f52476d = bi5Var3;
        this.f52477e = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static m71 m52670a(c71 c71Var, bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new m71(c71Var, bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    /* JADX INFO: renamed from: b */
    public static ym1 m52671b(c71 c71Var, final Context context, final VersionInfoParcel versionInfoParcel, final z43 z43Var, final t53 t53Var) {
        return new ym1(new gg1() { // from class: com.google.android.gms.internal.ads.b71
            @Override // com.google.android.gms.internal.ads.gg1
            /* JADX INFO: renamed from: e */
            public final /* synthetic */ void mo46416e() {
                t53 t53Var2 = t53Var;
                JSONObject jSONObject = z43Var.f60707C;
                C19070s.m92453s().m99018g(context, versionInfoParcel.afmaVersion, jSONObject.toString(), t53Var2.f56830g);
            }
        }, kq0.f51524h);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        return m52671b(this.f52473a, (Context) this.f52474b.mo45900p(), ((lz0) this.f52475c).m52554a(), ((x91) this.f52476d).m57774a(), ((he1) this.f52477e).m50317a());
    }
}
