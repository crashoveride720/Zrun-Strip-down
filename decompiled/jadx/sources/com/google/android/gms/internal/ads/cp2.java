package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class cp2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f45439a;

    /* JADX INFO: renamed from: b */
    public final xz1 f45440b;

    /* JADX INFO: renamed from: c */
    public final x42 f45441c;

    /* JADX INFO: renamed from: d */
    public final ep2 f45442d;

    public cp2(tf4 tf4Var, xz1 xz1Var, x42 x42Var, ep2 ep2Var) {
        this.f45439a = tf4Var;
        this.f45440b = xz1Var;
        this.f45441c = x42Var;
        this.f45442d = ep2Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ dp2 m47879a() {
        List<String> listAsList = Arrays.asList(((String) C19327a0.m93451c().m58502d(b40.f43974k2)).split(";"));
        Bundle bundle = new Bundle();
        for (String str : listAsList) {
            try {
                s63 s63VarM58021a = this.f45440b.m58021a(str, new JSONObject());
                s63VarM58021a.m55544s();
                boolean zM57703e = this.f45441c.m57703e();
                Bundle bundle2 = new Bundle();
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44255zd)).booleanValue() || zM57703e) {
                    try {
                        zzbyu zzbyuVarM55528c = s63VarM58021a.m55528c();
                        if (zzbyuVarM55528c != null) {
                            bundle2.putString("sdk_version", zzbyuVarM55528c.toString());
                        }
                    } catch (a63 unused) {
                    }
                }
                try {
                    zzbyu zzbyuVarM55527b = s63VarM58021a.m55527b();
                    if (zzbyuVarM55527b != null) {
                        bundle2.putString("adapter_version", zzbyuVarM55527b.toString());
                    }
                } catch (a63 unused2) {
                }
                bundle.putBundle(str, bundle2);
            } catch (a63 unused3) {
            }
        }
        dp2 dp2Var = new dp2(bundle);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44255zd)).booleanValue()) {
            this.f45442d.m48808c(dp2Var);
        }
        return dp2Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        s30 s30Var = b40.f44255zd;
        if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
            ep2 ep2Var = this.f45442d;
            if (ep2Var.m48809d() != null) {
                dp2 dp2VarM48809d = ep2Var.m48809d();
                dp2VarM48809d.getClass();
                return jf4.m51318a(dp2VarM48809d);
            }
        }
        if (y64.m58147c((String) C19327a0.m93451c().m58502d(b40.f43974k2)) || (!((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && (this.f45442d.m48807b() || !this.f45441c.m57703e()))) {
            return jf4.m51318a(new dp2(new Bundle()));
        }
        this.f45442d.m48806a(true);
        return this.f45439a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.bp2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f44618a.m47879a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 1;
    }
}
