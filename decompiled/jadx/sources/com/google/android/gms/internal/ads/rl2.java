package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import com.umeng.analytics.pro.C11807bt;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class rl2 extends li0 {

    /* JADX INFO: renamed from: a */
    public final String f55672a;

    /* JADX INFO: renamed from: b */
    public final ji0 f55673b;

    /* JADX INFO: renamed from: c */
    public final qq0 f55674c;

    /* JADX INFO: renamed from: d */
    public final JSONObject f55675d;

    /* JADX INFO: renamed from: e */
    public final long f55676e;

    /* JADX INFO: renamed from: f */
    public boolean f55677f;

    public rl2(String str, ji0 ji0Var, qq0 qq0Var, long j10) {
        JSONObject jSONObject = new JSONObject();
        this.f55675d = jSONObject;
        this.f55677f = false;
        this.f55674c = qq0Var;
        this.f55672a = str;
        this.f55673b = ji0Var;
        this.f55676e = j10;
        try {
            jSONObject.put("adapter_version", ji0Var.mo50350G0().toString());
            jSONObject.put("sdk_version", ji0Var.mo50358e().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a6 */
    public static synchronized void m55146a6(String str, qq0 qq0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", str);
                jSONObject.put("signal_error", "Adapter failed to instantiate");
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44136t2)).booleanValue()) {
                    jSONObject.put("signal_error_code", 1);
                }
                qq0Var.m54791c(jSONObject);
            } catch (JSONException unused) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.mi0
    /* JADX INFO: renamed from: a */
    public final synchronized void mo52839a(zze zzeVar) throws RemoteException {
        m55147b6(zzeVar.zzb, 2);
    }

    /* JADX INFO: renamed from: b6 */
    public final synchronized void m55147b6(String str, int i10) {
        try {
            if (this.f55677f) {
                return;
            }
            try {
                JSONObject jSONObject = this.f55675d;
                jSONObject.put("signal_error", str);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44154u2)).booleanValue()) {
                    jSONObject.put(C11807bt.f67042aZ, C19070s.m92449o().mo89627a() - this.f55676e);
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44136t2)).booleanValue()) {
                    jSONObject.put("signal_error_code", i10);
                }
            } catch (JSONException unused) {
            }
            this.f55674c.m54791c(this.f55675d);
            this.f55677f = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final synchronized void m55148k() {
        if (this.f55677f) {
            return;
        }
        try {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44136t2)).booleanValue()) {
                this.f55675d.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f55674c.m54791c(this.f55675d);
        this.f55677f = true;
    }

    @Override // com.google.android.gms.internal.ads.mi0
    /* JADX INFO: renamed from: n */
    public final synchronized void mo52840n(String str) throws RemoteException {
        m55147b6(str, 2);
    }

    /* JADX INFO: renamed from: p */
    public final synchronized void m55149p() {
        m55147b6("Signal collection timeout.", 3);
    }

    @Override // com.google.android.gms.internal.ads.mi0
    /* JADX INFO: renamed from: s */
    public final synchronized void mo52841s(String str) throws RemoteException {
        if (this.f55677f) {
            return;
        }
        if (str == null) {
            mo52840n("Adapter returned null signals");
            return;
        }
        try {
            JSONObject jSONObject = this.f55675d;
            jSONObject.put("signals", str);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44154u2)).booleanValue()) {
                jSONObject.put(C11807bt.f67042aZ, C19070s.m92449o().mo89627a() - this.f55676e);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44136t2)).booleanValue()) {
                jSONObject.put("signal_error_code", 0);
            }
        } catch (JSONException unused) {
        }
        this.f55674c.m54791c(this.f55675d);
        this.f55677f = true;
    }
}
