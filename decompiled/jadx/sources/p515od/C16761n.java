package p515od;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: od.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C16761n extends C16746b {

    /* JADX INFO: renamed from: e */
    public final C16766s f87035e;

    public C16761n(int i10, String str, String str2, C16746b c16746b, C16766s c16766s) {
        super(i10, str, str2, c16746b);
        this.f87035e = c16766s;
    }

    @Override // p515od.C16746b
    /* JADX INFO: renamed from: e */
    public final JSONObject mo83870e() throws JSONException {
        JSONObject jSONObjectMo83870e = super.mo83870e();
        C16766s c16766sM83916f = m83916f();
        if (c16766sM83916f == null) {
            jSONObjectMo83870e.put("Response Info", "null");
            return jSONObjectMo83870e;
        }
        jSONObjectMo83870e.put("Response Info", c16766sM83916f.m83933d());
        return jSONObjectMo83870e;
    }

    /* JADX INFO: renamed from: f */
    public C16766s m83916f() {
        return this.f87035e;
    }

    @Override // p515od.C16746b
    public String toString() {
        try {
            return mo83870e().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
