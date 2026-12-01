package com.baidu.navisdk.skyeye.log;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.log.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6444b {

    /* JADX INFO: renamed from: a */
    public int f29745a = 3;

    /* JADX INFO: renamed from: b */
    public int f29746b = 10;

    /* JADX INFO: renamed from: c */
    public int f29747c = 10;

    /* JADX INFO: renamed from: d */
    private long f29748d = -1;

    /* JADX INFO: renamed from: e */
    private long f29749e = -1;

    /* JADX INFO: renamed from: f */
    private long f29750f = -1;

    /* JADX INFO: renamed from: g */
    public String[] f29751g = null;

    /* JADX INFO: renamed from: h */
    public int f29752h = -1;

    /* JADX INFO: renamed from: i */
    public int f29753i = 2;

    /* JADX INFO: renamed from: j */
    public boolean f29754j = false;

    /* JADX INFO: renamed from: k */
    public int f29755k = 0;

    /* JADX INFO: renamed from: l */
    public int f29756l = 0;

    /* JADX INFO: renamed from: m */
    public String f29757m = null;

    /* JADX INFO: renamed from: n */
    public String f29758n = null;

    /* JADX INFO: renamed from: a */
    public void m31410a(JSONObject jSONObject) {
        this.f29745a = jSONObject.optInt("ntype", 3);
        this.f29746b = jSONObject.optInt("rpsize_wifi", 10);
        this.f29747c = jSONObject.optInt("rpsize_mobile", 10);
        this.f29748d = jSONObject.optInt("start_t", -1);
        this.f29749e = jSONObject.optInt("end_t", -1);
        this.f29750f = jSONObject.optInt("recent_t", -1);
        this.f29752h = jSONObject.optInt("times_max", 3);
        this.f29754j = jSONObject.optInt("need_fatal", 0) == 1;
        this.f29755k = jSONObject.optInt("enter_pages", 0);
        this.f29756l = jSONObject.optInt("exit_pages", 0);
        this.f29757m = jSONObject.optString("other_event", null);
        this.f29758n = jSONObject.optString("fatal_event", null);
        this.f29753i = jSONObject.optInt("log_type", 2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
        int length = jSONArrayOptJSONArray == null ? 0 : jSONArrayOptJSONArray.length();
        if (length > 0) {
            this.f29751g = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                this.f29751g[i10] = jSONArrayOptJSONArray.optString(i10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m31411b() {
        return (this.f29750f > 0 ? Math.max((System.currentTimeMillis() / 1000) - this.f29750f, this.f29748d) : this.f29748d) * 1000;
    }

    public String toString() {
        return "mNetType" + this.f29745a + "mMaxSizeWifi" + this.f29746b + "mMaxSizeMobile" + this.f29747c + "mDefineStartTime" + this.f29748d + "mDefineEndTime" + this.f29749e + "mRecentTime" + this.f29750f + "mDefineFiles" + Arrays.toString(this.f29751g) + "mAutoUploadTimesMax" + this.f29752h + "mAutoUploadNeedFatal" + this.f29754j + "mObserverEnterPages" + this.f29755k + "mObserverExitPages" + this.f29756l + "mObserverOtherEvent" + this.f29757m + "mObserverFatalEvent" + this.f29758n;
    }

    /* JADX INFO: renamed from: a */
    public long m31409a() {
        return this.f29749e * 1000;
    }
}
