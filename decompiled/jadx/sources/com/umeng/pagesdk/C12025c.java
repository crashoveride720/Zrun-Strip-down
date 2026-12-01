package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.Choreographer;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.pagesdk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12025c {

    /* JADX INFO: renamed from: a */
    float f68703a;

    /* JADX INFO: renamed from: b */
    long f68704b;

    /* JADX INFO: renamed from: c */
    int f68705c;

    /* JADX INFO: renamed from: d */
    int f68706d;

    /* JADX INFO: renamed from: e */
    int f68707e;

    /* JADX INFO: renamed from: g */
    boolean f68709g;

    /* JADX INFO: renamed from: h */
    long f68710h;

    /* JADX INFO: renamed from: i */
    long f68711i;

    /* JADX INFO: renamed from: j */
    String f68712j;

    /* JADX INFO: renamed from: k */
    private Context f68713k;

    /* JADX INFO: renamed from: f */
    Map<String, Double> f68708f = new HashMap();

    /* JADX INFO: renamed from: l */
    private Choreographer.FrameCallback f68714l = new Choreographer.FrameCallback() { // from class: com.umeng.pagesdk.c.1
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            String str = PageManger.TAG;
            C12025c c12025c = C12025c.this;
            if (c12025c.f68709g) {
                if (c12025c.f68710h == 0) {
                    c12025c.f68710h = System.currentTimeMillis();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C12025c c12025c2 = C12025c.this;
                if (jCurrentTimeMillis - c12025c2.f68710h > c12025c2.f68711i) {
                    c12025c2.m66046b();
                    return;
                }
                if (c12025c2.f68704b == 0) {
                    c12025c2.f68704b = j10;
                }
                float f10 = (j10 - c12025c2.f68704b) / 1000000.0f;
                if (f10 > c12025c2.f68703a) {
                    double d10 = (((long) c12025c2.f68705c) * 1000) / ((double) f10);
                    c12025c2.f68705c = 0;
                    c12025c2.f68704b = 0L;
                    if (PageManger.isDebug) {
                        Log.i("PageManger-PageFPSImpl", "doFrame: " + d10 + ", map size is " + C12025c.this.f68708f.size() + ", page is " + C12025c.this.f68712j);
                    }
                    Map<String, Double> map = C12025c.this.f68708f;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(System.currentTimeMillis());
                    map.put(sb2.toString(), Double.valueOf(d10));
                    C12025c c12025c3 = C12025c.this;
                    int i10 = c12025c3.f68706d + 1;
                    c12025c3.f68706d = i10;
                    if (i10 >= c12025c3.f68707e) {
                        c12025c3.m66044c();
                        C12025c c12025c4 = C12025c.this;
                        c12025c4.f68706d = 0;
                        Map<String, Double> map2 = c12025c4.f68708f;
                        if (map2 != null) {
                            map2.clear();
                        }
                    }
                } else {
                    c12025c2.f68705c++;
                }
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    };

    public C12025c(Context context) {
        SharedPreferences sharedPreferences;
        this.f68703a = 1000.0f;
        this.f68707e = 6;
        this.f68711i = 300000L;
        this.f68713k = context;
        if (context == null || (sharedPreferences = context.getSharedPreferences("efs_page", 0)) == null) {
            return;
        }
        this.f68703a = sharedPreferences.getFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, 1000.0f);
        this.f68707e = sharedPreferences.getInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, 6);
        this.f68711i = sharedPreferences.getLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, 300000L);
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "init fps. diff is " + this.f68703a + ", count diff is " + this.f68707e + ", dlealt time is " + this.f68711i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m66044c() {
        C12023a c12023aM66039a;
        Iterator<Map.Entry<String, Double>> it = this.f68708f.entrySet().iterator();
        if (it != null) {
            JSONArray jSONArray = null;
            boolean z10 = false;
            while (it.hasNext()) {
                Map.Entry<String, Double> next = it.next();
                if (next != null) {
                    if (jSONArray == null) {
                        jSONArray = new JSONArray();
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (PageManger.getRefreshRate() > LlmConfig.TEMPERATURE_MIN && next.getValue().doubleValue() < ((double) PageManger.getRefreshRate()) * 1.1d) {
                            jSONObject.put(next.getKey(), next.getValue());
                            if (next.getValue().doubleValue() < 40.0d) {
                                z10 = true;
                            }
                        }
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                    jSONArray.put(jSONObject);
                }
            }
            if (jSONArray != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("pN", this.f68712j);
                    jSONObject2.put("pF", jSONArray);
                    if (z10 && (c12023aM66039a = C12024b.m66036a(this.f68713k).m66039a()) != null) {
                        jSONObject2.put("te", c12023aM66039a.f68693c);
                        jSONObject2.put("le", c12023aM66039a.f68691a);
                    }
                    EfsJSONLog efsJSONLog = new EfsJSONLog("fpsperf");
                    efsJSONLog.put("fps", jSONObject2);
                    EfsReporter reporter = PageManger.getReporter();
                    if (reporter != null) {
                        reporter.send(efsJSONLog);
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66045a() {
        if (this.f68709g) {
            if (PageManger.isDebug) {
                Log.i("PageManger-PageFPSImpl", "state is start!");
                return;
            }
            return;
        }
        this.f68709g = true;
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "start, page is " + this.f68712j);
        }
        Choreographer.getInstance().removeFrameCallback(this.f68714l);
        Choreographer.getInstance().postFrameCallback(this.f68714l);
    }

    /* JADX INFO: renamed from: b */
    public final void m66046b() {
        if (PageManger.isDebug) {
            Log.i("PageManger-PageFPSImpl", "stop, page is " + this.f68712j);
        }
        m66044c();
        this.f68709g = false;
        this.f68710h = 0L;
        this.f68704b = 0L;
        this.f68705c = 0;
        Map<String, Double> map = this.f68708f;
        if (map != null) {
            map.clear();
        }
        this.f68706d = 0;
    }
}
