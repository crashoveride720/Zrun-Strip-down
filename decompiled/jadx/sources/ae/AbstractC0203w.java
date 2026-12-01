package ae;

import org.json.JSONObject;

/* JADX INFO: renamed from: ae.w */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0203w {
    /* JADX INFO: renamed from: d */
    public static AbstractC0203w m925d(JSONObject jSONObject) {
        return new C0193m(jSONObject.optInt("impression_prerequisite", 0), jSONObject.optInt("click_prerequisite", 0), jSONObject.optBoolean("notification_flow_enabled", false));
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo895a();

    /* JADX INFO: renamed from: b */
    public abstract int mo896b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo897c();
}
