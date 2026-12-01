package p515od;

import com.google.android.gms.ads.internal.client.zze;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: od.b */
/* JADX INFO: loaded from: classes3.dex */
public class C16746b {

    /* JADX INFO: renamed from: a */
    public final int f86986a;

    /* JADX INFO: renamed from: b */
    public final String f86987b;

    /* JADX INFO: renamed from: c */
    public final String f86988c;

    /* JADX INFO: renamed from: d */
    public final C16746b f86989d;

    public C16746b(int i10, String str, String str2, C16746b c16746b) {
        this.f86986a = i10;
        this.f86987b = str;
        this.f86988c = str2;
        this.f86989d = c16746b;
    }

    /* JADX INFO: renamed from: a */
    public int m83866a() {
        return this.f86986a;
    }

    /* JADX INFO: renamed from: b */
    public String m83867b() {
        return this.f86988c;
    }

    /* JADX INFO: renamed from: c */
    public String m83868c() {
        return this.f86987b;
    }

    /* JADX INFO: renamed from: d */
    public final zze m83869d() {
        zze zzeVar;
        C16746b c16746b = this.f86989d;
        if (c16746b == null) {
            zzeVar = null;
        } else {
            zzeVar = new zze(c16746b.f86986a, c16746b.f86987b, c16746b.f86988c, null, null);
        }
        return new zze(this.f86986a, this.f86987b, this.f86988c, zzeVar, null);
    }

    /* JADX INFO: renamed from: e */
    public JSONObject mo83870e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f86986a);
        jSONObject.put("Message", this.f86987b);
        jSONObject.put("Domain", this.f86988c);
        C16746b c16746b = this.f86989d;
        if (c16746b == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", c16746b.mo83870e());
        return jSONObject;
    }

    public String toString() {
        try {
            return mo83870e().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }

    public C16746b(int i10, String str, String str2) {
        this(i10, str, str2, null);
    }
}
