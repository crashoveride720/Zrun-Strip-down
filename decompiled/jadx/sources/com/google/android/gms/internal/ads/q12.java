package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zze;
import com.umeng.ccg.C11902a;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14268f0;
import p387i6.C14495d;
import p657ud.C19070s;
import p680vd.C19327a0;
import p695w5.C19666g;
import p781zd.C21183m1;
import se.C18476o;

/* JADX INFO: loaded from: classes4.dex */
public final class q12 implements ai1, gg1, ue1, sn1 {

    /* JADX INFO: renamed from: a */
    public final e22 f54742a;

    /* JADX INFO: renamed from: b */
    public final p22 f54743b;

    /* JADX INFO: renamed from: c */
    public final Context f54744c;

    public q12(e22 e22Var, p22 p22Var, Context context) {
        this.f54742a = e22Var;
        this.f54743b = p22Var;
        this.f54744c = context;
    }

    /* JADX INFO: renamed from: d */
    private final void m54514d() {
        List historicalProcessExitReasons;
        if (((Boolean) k60.f51182d.m53280e()).booleanValue() || C19070s.m92446l().m57508i(true) || !C18476o.m89661f()) {
            return;
        }
        String str = (String) C19327a0.m93451c().m58502d(b40.f44055ob);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Context context = this.f54744c;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null || (historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 1)) == null || historicalProcessExitReasons.isEmpty()) {
                return;
            }
            int reason = C14495d.m75832a(historicalProcessExitReasons.get(0)).getReason();
            for (String str2 : w64.m57262a(u54.m56421d(',')).m57266e(u54.m56420c()).m57265d().m57267f(str)) {
                try {
                    if (Integer.parseInt(str2) == reason) {
                        p22 p22Var = this.f54743b;
                        Map mapM54080h = p22Var.m54080h();
                        mapM54080h.put(C11902a.f67838w, "aei");
                        mapM54080h.put("aeir", String.valueOf(reason));
                        p22Var.m55953f(mapM54080h);
                        return;
                    }
                } catch (NumberFormatException unused) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 53);
                    sb2.append("Invalid number format in appExitInfoReasonAllowlist: ");
                    sb2.append(str2);
                    C21183m1.m98902k(sb2.toString());
                }
            }
        } catch (NoClassDefFoundError e10) {
            e = e10;
            C19070s.m92446l().m57511l(e, "CsiAdLoadListener.maybeLogAppExitInfo");
        } catch (NoSuchMethodError e11) {
            e = e11;
            C19070s.m92446l().m57511l(e, "CsiAdLoadListener.maybeLogAppExitInfo");
        } catch (RuntimeException e12) {
            e = e12;
            C19070s.m92446l().m57511l(e, "CsiAdLoadListener.maybeLogAppExitInfo");
        }
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: M */
    public final void mo46269M(zzcch zzcchVar) {
        this.f54742a.m48498b(zzcchVar.zza);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44019mb)).booleanValue()) {
            m54514d();
        }
    }

    @Override // com.google.android.gms.internal.ads.ai1
    /* JADX INFO: renamed from: N */
    public final void mo46270N(l53 l53Var) {
        this.f54742a.m48497a(l53Var);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44001lb)).booleanValue()) {
            m54514d();
        }
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: a */
    public final void mo50627a(C14268f0 c14268f0) {
        String str;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43909g8)).booleanValue()) {
            if (c14268f0 == null) {
                e22 e22Var = this.f54742a;
                e22Var.m48499c().put(C11902a.f67838w, "sgs");
                e22Var.m48499c().put("request_id", "-1");
                this.f54743b.m55949b(e22Var.m48499c());
                return;
            }
            zzcch zzcchVar = c14268f0.f78818c;
            if (zzcchVar != null) {
                m54515b(zzcchVar.zzm, t12.f56732d);
            }
            try {
                JSONObject jSONObject = new JSONObject(c14268f0.f78817b);
                e22 e22Var2 = this.f54742a;
                e22Var2.m48499c().put(C11902a.f67838w, "sgs");
                Map mapM48499c = e22Var2.m48499c();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44181vb)).booleanValue()) {
                    try {
                        str = jSONObject.getJSONObject("extras").getBoolean("accept_3p_cookie") ? "1" : "0";
                    } catch (JSONException e10) {
                        int i10 = C21183m1.f102850b;
                        C0195o.m905d("Error retrieving JSONObject from the requestJson, ", e10);
                        str = "na";
                    }
                } else {
                    str = "na";
                }
                mapM48499c.put("tpc", str);
                zzcch zzcchVar2 = c14268f0.f78818c;
                if (zzcchVar2 != null) {
                    this.f54742a.m48498b(zzcchVar2.zza);
                }
                e22 e22Var3 = this.f54742a;
                e22Var3.m48505i();
                this.f54743b.m55949b(e22Var3.m48499c());
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44037nb)).booleanValue()) {
                    m54514d();
                }
            } catch (JSONException unused) {
                e22 e22Var4 = this.f54742a;
                e22Var4.m48499c().put(C11902a.f67838w, "sgf");
                e22Var4.m48499c().put("sgf_reason", "request_invalid");
                this.f54743b.m55949b(e22Var4.m48499c());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m54515b(Bundle bundle, m94 m94Var) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() || bundle == null) {
            return;
        }
        bundle.putLong(s12.PUBLIC_API_CALLBACK.m55406a(), C19070s.m92449o().mo89628b());
        e22 e22Var = this.f54742a;
        e22Var.m48504h();
        if (bundle.containsKey("ls")) {
            e22Var.m48500d("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        }
        int size = m94Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            t12 t12Var = (t12) m94Var.get(i10);
            long j10 = bundle.getLong(t12Var.m55939b().m55406a(), -1L);
            long j11 = bundle.getLong(t12Var.m55940c().m55406a(), -1L);
            if (j10 > 0 && j11 > 0) {
                e22Var.m48500d(t12Var.m55938a(), String.valueOf(j11 - j10));
            }
        }
        m54516c(bundle.getBundle("client_sig_latency_key"));
        m54516c(bundle.getBundle("gms_sig_latency_key"));
    }

    /* JADX INFO: renamed from: c */
    public final void m54516c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j10 = bundle.getLong(str);
            if (j10 >= 0) {
                this.f54742a.m48500d(str, String.valueOf(j10));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gg1
    /* JADX INFO: renamed from: e */
    public final void mo46416e() {
        e22 e22Var = this.f54742a;
        e22Var.m48499c().put(C11902a.f67838w, "loaded");
        m54515b(e22Var.m48501e(), t12.f56733e);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44256ze)).booleanValue()) {
            e22Var.m48499c().put("mafe", true != C19666g.m94096a("MUTE_AUDIO") ? "0" : "1");
        }
        e22Var.m48505i();
        this.f54743b.m55949b(e22Var.m48499c());
    }

    @Override // com.google.android.gms.internal.ads.ue1
    /* JADX INFO: renamed from: q */
    public final void mo47630q(zze zzeVar) {
        e22 e22Var = this.f54742a;
        e22Var.m48499c().put(C11902a.f67838w, "ftl");
        e22Var.m48500d("ftl", String.valueOf(zzeVar.zza));
        e22Var.m48500d("ed", zzeVar.zzc);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44178v8)).booleanValue()) {
            e22Var.m48500d("emsg", zzeVar.zzb);
        }
        e22Var.m48505i();
        this.f54743b.m55949b(e22Var.m48499c());
    }

    @Override // com.google.android.gms.internal.ads.sn1
    /* JADX INFO: renamed from: s */
    public final void mo50630s(String str) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43909g8)).booleanValue()) {
            e22 e22Var = this.f54742a;
            e22Var.m48499c().put(C11902a.f67838w, "sgf");
            e22Var.m48500d("sgf_reason", str);
            e22Var.m48505i();
            this.f54743b.m55949b(e22Var.m48499c());
        }
    }
}
