package ae;

import org.json.JSONObject;

/* JADX INFO: renamed from: ae.v */
/* JADX INFO: loaded from: classes3.dex */
public final class C0202v {

    /* JADX INFO: renamed from: a */
    public final AbstractC0204x f800a;

    public C0202v(AbstractC0204x abstractC0204x) {
        this.f800a = abstractC0204x;
    }

    /* JADX INFO: renamed from: b */
    public static C0202v m923b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ping_strategy");
        return new C0202v(jSONObjectOptJSONObject == null ? new C0194n(1, 0, 1.0d, false) : new C0194n(jSONObjectOptJSONObject.optInt("max_attempts", 1), jSONObjectOptJSONObject.optInt("initial_backoff_ms", 0), jSONObjectOptJSONObject.optDouble("backoff_multiplier", 1.0d), jSONObjectOptJSONObject.optBoolean("buffer_after_max_attempts", false)));
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0204x m924a() {
        return this.f800a;
    }
}
