package com.efs.sdk.launch;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.launch.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8337b {

    /* JADX INFO: renamed from: a */
    private static long f40300a;

    /* JADX INFO: renamed from: b */
    private static long f40301b;

    /* JADX INFO: renamed from: c */
    private static long f40302c;

    /* JADX INFO: renamed from: d */
    private static long f40303d;

    /* JADX INFO: renamed from: e */
    private static long f40304e;

    /* JADX INFO: renamed from: f */
    private static boolean f40305f;

    /* JADX INFO: renamed from: g */
    private static boolean f40306g;

    /* JADX INFO: renamed from: h */
    private static boolean f40307h;

    /* JADX INFO: renamed from: i */
    private static long f40308i;

    /* JADX INFO: renamed from: j */
    private static long f40309j;

    /* JADX INFO: renamed from: k */
    private static int f40310k;

    /* JADX INFO: renamed from: l */
    private static List<EfsJSONLog> f40311l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private static Map<String, Long[]> f40312m = new HashMap();

    /* JADX WARN: Code duplicated, block: B:132:0x036d  */
    /* JADX WARN: Code duplicated, block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static void m44097a(Context context, int i10, String str, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, Map<String, Long[]> map) {
        int i11;
        List<EfsJSONLog> list;
        String str2;
        Object objValueOf;
        if (LaunchManager.isInit()) {
            LaunchConfigManager launchConfigManager = LaunchManager.getLaunchConfigManager();
            if ((launchConfigManager == null || !launchConfigManager.enableTracer()) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "launch --->>> config no init or enable is false");
                    return;
                }
                return;
            }
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", Integer.valueOf(i10));
            efsJSONLog.put("w_url", str);
            efsJSONLog.put("l_version", "0.0.7.umeng");
            if (i10 == 0 || i10 == 1) {
                efsJSONLog.put("wl_avgv", Long.valueOf(j10));
                efsJSONLog.put("wd_init", Long.valueOf(j11));
                efsJSONLog.put("wd_inittm", Long.valueOf(j12));
                efsJSONLog.put("wl_init", Long.valueOf(j13));
                efsJSONLog.put("wd_build", Long.valueOf(j12));
                efsJSONLog.put("wd_buildtm", Long.valueOf(j14));
                efsJSONLog.put("wl_build", Long.valueOf(j15));
                efsJSONLog.put("wd_page", Long.valueOf(j14));
                efsJSONLog.put("wd_pagetm", Long.valueOf(j16));
                efsJSONLog.put("wl_page", Long.valueOf(j17));
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Long[]> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Long[] value = entry.getValue();
                        if (key != null && value != null) {
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(value[0]);
                            jSONArray.put(value[1]);
                            jSONObject.put(key, jSONArray);
                        }
                    }
                    efsJSONLog.put("userExtra", jSONObject);
                }
            } else {
                if (i10 == 2) {
                    objValueOf = Long.valueOf(j18);
                } else if (i10 == 3) {
                    objValueOf = Long.valueOf(j19);
                }
                efsJSONLog.put("wl_avgv", objValueOf);
            }
            String strM44103a = C8338c.m44103a(context);
            if (LaunchManager.isDebug) {
                str2 = "LaunchTrace";
                Log.i(str2, "umid is ".concat(String.valueOf(strM44103a)));
            } else {
                str2 = "LaunchTrace";
            }
            if (strM44103a != null && !TextUtils.isEmpty(strM44103a)) {
                if (LaunchManager.isDebug) {
                    Log.i(str2, "send current launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter != null) {
                    reporter.send(efsJSONLog);
                    return;
                }
                return;
            }
            List<EfsJSONLog> list2 = f40311l;
            if (list2 == null || list2.size() >= 3) {
                if (LaunchManager.isDebug) {
                    Log.i(str2, "cache launch size over!");
                    return;
                }
                return;
            } else {
                f40311l.add(efsJSONLog);
                if (LaunchManager.isDebug) {
                    Log.i(str2, "cache launch report --->>> " + efsJSONLog.generateString());
                    return;
                }
                return;
            }
        }
        if (i10 == 0) {
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "no init, local cache cold launch, type is 0 !");
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("w_type", i10);
                jSONObject2.put("w_url", str);
                jSONObject2.put("l_version", "0.0.7.umeng");
                jSONObject2.put("wl_avgv", j10);
                jSONObject2.put("wd_init", j11);
                jSONObject2.put("wd_inittm", j12);
                jSONObject2.put("wl_init", j13);
                jSONObject2.put("wd_build", j12);
                jSONObject2.put("wd_buildtm", j14);
                jSONObject2.put("wl_build", j15);
                jSONObject2.put("wd_page", j14);
                jSONObject2.put("wd_pagetm", j16);
                jSONObject2.put("wl_page", j17);
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (Map.Entry<String, Long[]> entry2 : map.entrySet()) {
                        String key2 = entry2.getKey();
                        Long[] value2 = entry2.getValue();
                        if (key2 != null && value2 != null) {
                            JSONArray jSONArray2 = new JSONArray();
                            jSONArray2.put(value2[0]);
                            jSONArray2.put(value2[1]);
                            jSONObject3.put(key2, jSONArray2);
                        }
                    }
                    jSONObject2.put("userExtra", jSONObject3);
                }
                C8338c.m44104a(context, jSONObject2.toString());
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "no init, cache first launch, content is " + jSONObject2.toString());
                    return;
                }
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "no init, cache launch, type is ".concat(String.valueOf(i10)));
        }
        EfsJSONLog efsJSONLog2 = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
        efsJSONLog2.put("w_type", Integer.valueOf(i10));
        efsJSONLog2.put("w_url", str);
        efsJSONLog2.put("l_version", "0.0.7.umeng");
        if (i10 != 1) {
            if (i10 == 2) {
                efsJSONLog2.put("wl_avgv", Long.valueOf(j18));
            } else {
                i11 = 3;
                if (i10 == 3) {
                    efsJSONLog2.put("wl_avgv", Long.valueOf(j19));
                }
            }
            list = f40311l;
            if (list == null && list.size() < i11) {
                f40311l.add(efsJSONLog2);
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "cache launch report --->>> " + efsJSONLog2.generateString());
                    return;
                }
                return;
            }
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "cache launch size over!");
            }
        }
        efsJSONLog2.put("wl_avgv", Long.valueOf(j10));
        efsJSONLog2.put("wd_init", Long.valueOf(j11));
        efsJSONLog2.put("wd_inittm", Long.valueOf(j12));
        efsJSONLog2.put("wl_init", Long.valueOf(j13));
        efsJSONLog2.put("wd_build", Long.valueOf(j12));
        efsJSONLog2.put("wd_buildtm", Long.valueOf(j14));
        efsJSONLog2.put("wl_build", Long.valueOf(j15));
        efsJSONLog2.put("wd_page", Long.valueOf(j14));
        efsJSONLog2.put("wd_pagetm", Long.valueOf(j16));
        efsJSONLog2.put("wl_page", Long.valueOf(j17));
        if (map != null && !map.isEmpty()) {
            JSONObject jSONObject4 = new JSONObject();
            for (Map.Entry<String, Long[]> entry3 : map.entrySet()) {
                String key3 = entry3.getKey();
                Long[] value3 = entry3.getValue();
                if (key3 != null && value3 != null) {
                    try {
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(value3[0]);
                        jSONArray3.put(value3[1]);
                        jSONObject4.put(key3, jSONArray3);
                    } catch (Throwable unused) {
                    }
                }
            }
            efsJSONLog2.put("userExtra", jSONObject4);
        }
        i11 = 3;
        list = f40311l;
        if (list == null) {
        }
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "cache launch size over!");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m44102b(String str, long j10) {
        Map<String, Long[]> map = f40312m;
        if (map == null || !map.containsKey(str)) {
            if (LaunchManager.isDebug) {
                Log.e("LaunchTrace", "--->>> method name non-existent or over quantity !");
            }
        } else {
            Long[] lArr = f40312m.get(str);
            lArr[1] = Long.valueOf(j10);
            f40312m.put(str, lArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44096a(Activity activity, String str, boolean z10) {
        long jCurrentTimeMillis;
        Context applicationContext;
        String name;
        long jCurrentTimeMillis2;
        Map<String, Long[]> map;
        int i10;
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_CREATE)) {
            if (z10) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onCreate");
                }
                f40303d = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_RE_START)) {
            if (z10 && f40310k == 0) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onRestart");
                }
                f40304e = System.currentTimeMillis();
                f40306g = true;
                return;
            }
            return;
        }
        if (TextUtils.equals(str, LaunchManager.PAGE_ON_START)) {
            if (z10) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onStart");
                }
                f40310k++;
                f40307h = true;
                return;
            }
            return;
        }
        if (!TextUtils.equals(str, LaunchManager.PAGE_ON_RESUME)) {
            if (TextUtils.equals(str, LaunchManager.PAGE_ON_STOP) && z10) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "onStop");
                }
                f40310k--;
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "onResume");
        }
        if (f40305f) {
            f40305f = false;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            long j10 = jCurrentTimeMillis3 - f40302c;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "loadTime is ".concat(String.valueOf(j10)));
            }
            long j11 = jCurrentTimeMillis3 - f40300a;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "======>>>>>> coldTime is ".concat(String.valueOf(j11)));
            }
            int i11 = !C8338c.m44107d(activity.getApplicationContext()) ? 1 : 0;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "type is ".concat(String.valueOf(i11)));
            }
            m44097a(activity.getApplicationContext(), i11, activity.getClass().getName(), j11, f40300a, f40301b, f40308i, f40302c, f40309j, jCurrentTimeMillis3, j10, 0L, 0L, f40312m);
        } else if (f40310k == 1) {
            if (f40306g) {
                f40306g = false;
                jCurrentTimeMillis2 = System.currentTimeMillis() - f40304e;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "======>>>>>> hotTime is ".concat(String.valueOf(jCurrentTimeMillis2)));
                }
                applicationContext = activity.getApplicationContext();
                name = activity.getClass().getName();
                jCurrentTimeMillis = 0;
                map = f40312m;
                i10 = 2;
            } else if (f40307h) {
                jCurrentTimeMillis = System.currentTimeMillis() - f40303d;
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "======>>>>>> warmTime is ".concat(String.valueOf(jCurrentTimeMillis)));
                }
                applicationContext = activity.getApplicationContext();
                name = activity.getClass().getName();
                jCurrentTimeMillis2 = 0;
                map = f40312m;
                i10 = 3;
            }
            m44097a(applicationContext, i10, name, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, jCurrentTimeMillis2, jCurrentTimeMillis, map);
        }
        f40307h = false;
    }

    /* JADX INFO: renamed from: a */
    public static void m44098a(Context context, String str) {
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "begin sendLaunchCache");
        }
        if (str == null || TextUtils.isEmpty(str)) {
            str = C8338c.m44103a(context);
        }
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put(UMCrash.KEY_HEADER_UMID, str);
        if (LaunchManager.getReporter() != null) {
            LaunchManager.getReporter().addPublicParams(map);
        }
        String strM44105b = C8338c.m44105b(context);
        if (strM44105b != null && !TextUtils.isEmpty(strM44105b)) {
            try {
                JSONObject jSONObject = new JSONObject(strM44105b);
                jSONObject.put(UMCrash.KEY_HEADER_UMID, str);
                if (m44101a(jSONObject)) {
                    C8338c.m44106c(context);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        List<EfsJSONLog> list = f40311l;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (EfsJSONLog efsJSONLog : f40311l) {
            if (efsJSONLog != null) {
                if (LaunchManager.isDebug) {
                    Log.i("LaunchTrace", "send cache launch report --->>> " + efsJSONLog.generateString());
                }
                EfsReporter reporter = LaunchManager.getReporter();
                if (reporter != null) {
                    reporter.send(efsJSONLog);
                }
            }
        }
        f40311l.clear();
        f40311l = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m44099a(String str, long j10) {
        Map<String, Long[]> map = f40312m;
        if (map == null || map.containsKey(str) || f40312m.size() >= 10) {
            if (LaunchManager.isDebug) {
                Log.e("LaunchTrace", "--->>> method name already exists or over quantity !");
            }
        } else {
            Long[] lArr = new Long[2];
            lArr[0] = Long.valueOf(j10);
            f40312m.put(str, lArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44100a(String str, boolean z10) {
        if (TextUtils.equals(str, LaunchManager.APP_CONSTRUCT)) {
            return;
        }
        if (!TextUtils.equals(str, LaunchManager.APP_ATTACH_BASE_CONTEXT)) {
            if (!TextUtils.equals(str, LaunchManager.APP_ON_CREATE) || z10) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            f40302c = jCurrentTimeMillis;
            f40309j = jCurrentTimeMillis - f40301b;
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "buildTime is " + f40309j);
                return;
            }
            return;
        }
        if (z10) {
            f40300a = System.currentTimeMillis();
            f40305f = true;
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        f40301b = jCurrentTimeMillis2;
        f40308i = jCurrentTimeMillis2 - f40300a;
        if (LaunchManager.isDebug) {
            Log.i("LaunchTrace", "initTime is " + f40308i);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m44101a(JSONObject jSONObject) {
        try {
            EfsJSONLog efsJSONLog = new EfsJSONLog(Constants.LOG_TYPE_STARTPERF);
            efsJSONLog.put("w_type", jSONObject.opt("w_type"));
            efsJSONLog.put("w_url", jSONObject.opt("w_url"));
            efsJSONLog.put("l_version", jSONObject.opt("l_version"));
            efsJSONLog.put("wl_avgv", jSONObject.opt("wl_avgv"));
            efsJSONLog.put("wd_init", jSONObject.opt("wd_init"));
            efsJSONLog.put("wd_inittm", jSONObject.opt("wd_inittm"));
            efsJSONLog.put("wl_init", jSONObject.opt("wl_init"));
            efsJSONLog.put("wd_build", jSONObject.opt("wd_build"));
            efsJSONLog.put("wd_buildtm", jSONObject.opt("wd_buildtm"));
            efsJSONLog.put("wl_build", jSONObject.opt("wl_build"));
            efsJSONLog.put("wd_page", jSONObject.opt("wd_page"));
            efsJSONLog.put("wd_pagetm", jSONObject.opt("wd_pagetm"));
            efsJSONLog.put("wl_page", jSONObject.opt("wl_page"));
            efsJSONLog.put("userExtra", jSONObject.opt("userExtra"));
            if (LaunchManager.isDebug) {
                Log.i("LaunchTrace", "send cache cold launch report --->>> " + efsJSONLog.generateString());
            }
            EfsReporter reporter = LaunchManager.getReporter();
            if (reporter == null) {
                return false;
            }
            reporter.send(efsJSONLog);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }
}
