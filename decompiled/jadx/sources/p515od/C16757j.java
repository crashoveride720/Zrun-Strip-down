package p515od;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzv;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: od.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C16757j {

    /* JADX INFO: renamed from: a */
    public final zzv f87027a;

    /* JADX INFO: renamed from: b */
    public final C16746b f87028b;

    public C16757j(zzv zzvVar) {
        this.f87027a = zzvVar;
        zze zzeVar = zzvVar.zzc;
        this.f87028b = zzeVar == null ? null : zzeVar.zza();
    }

    /* JADX INFO: renamed from: e */
    public static C16757j m83903e(zzv zzvVar) {
        if (zzvVar != null) {
            return new C16757j(zzvVar);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m83904a() {
        return this.f87027a.zzf;
    }

    /* JADX INFO: renamed from: b */
    public String m83905b() {
        return this.f87027a.zzh;
    }

    /* JADX INFO: renamed from: c */
    public String m83906c() {
        return this.f87027a.zzg;
    }

    /* JADX INFO: renamed from: d */
    public String m83907d() {
        return this.f87027a.zze;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m83908f() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        zzv zzvVar = this.f87027a;
        jSONObject.put("Adapter", zzvVar.zza);
        jSONObject.put("Latency", zzvVar.zzb);
        String strM83907d = m83907d();
        if (strM83907d == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", strM83907d);
        }
        String strM83904a = m83904a();
        if (strM83904a == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", strM83904a);
        }
        String strM83906c = m83906c();
        if (strM83906c == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", strM83906c);
        }
        String strM83905b = m83905b();
        if (strM83905b == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", strM83905b);
        }
        JSONObject jSONObject2 = new JSONObject();
        Bundle bundle = zzvVar.zzd;
        for (String str : bundle.keySet()) {
            jSONObject2.put(str, bundle.get(str));
        }
        jSONObject.put("Credentials", jSONObject2);
        C16746b c16746b = this.f87028b;
        if (c16746b == null) {
            jSONObject.put("Ad Error", "null");
            return jSONObject;
        }
        jSONObject.put("Ad Error", c16746b.mo83870e());
        return jSONObject;
    }

    public String toString() {
        try {
            return m83908f().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
