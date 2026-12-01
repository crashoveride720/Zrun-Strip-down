package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p249pa.config.ConfigManager;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class PageConfigManger {
    public static final String APM_FPSPERF_COLLECT_INTERVAL = "apm_pageperf_collect_interval";
    public static final String APM_FPSPERF_COLLECT_INTERVAL_TOGETHER = "apm_pageperf_collect_interval_together";
    public static final String APM_FPSPERF_COLLECT_MAX_PERIOD_SEC = "apm_pageperf_collect_max_period_sec";

    /* JADX INFO: renamed from: b */
    private Context f68678b;

    /* JADX INFO: renamed from: c */
    private EfsReporter f68679c;

    /* JADX INFO: renamed from: d */
    private int f68680d;

    /* JADX INFO: renamed from: f */
    private int f68682f;

    /* JADX INFO: renamed from: g */
    private boolean f68683g;

    /* JADX INFO: renamed from: a */
    private final String f68677a = "PageConfigManager";

    /* JADX INFO: renamed from: e */
    private final int f68681e = 0;

    public PageConfigManger(Context context, EfsReporter efsReporter) {
        boolean z10;
        boolean z11;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f68680d = 100;
        this.f68683g = false;
        Context applicationContext = context.getApplicationContext();
        this.f68678b = applicationContext;
        this.f68679c = efsReporter;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("efs_page", 0);
        if (sharedPreferences != null) {
            this.f68682f = sharedPreferences.getInt("apm_pageperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.f68678b.getSharedPreferences("efs_page", 0);
        int i10 = sharedPreferences2 != null ? sharedPreferences2.getInt("apm_pageperf_sampling_rate", -1) : -1;
        this.f68679c.getAllSdkConfig(new String[]{"apm_pageperf_sampling_rate", APM_FPSPERF_COLLECT_INTERVAL, APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, APM_FPSPERF_COLLECT_MAX_PERIOD_SEC}, new IConfigCallback() { // from class: com.umeng.pagesdk.PageConfigManger.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit6;
                try {
                    SharedPreferences sharedPreferences3 = PageConfigManger.this.f68678b.getSharedPreferences("efs_page", 0);
                    if (sharedPreferences3 == null || (editorEdit6 = sharedPreferences3.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_pageperf_sampling_rate");
                    if (obj != null) {
                        editorEdit6.putInt("apm_pageperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    Object obj2 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL);
                    if (obj2 != null) {
                        editorEdit6.putFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, Float.parseFloat(obj2.toString()) * 1000.0f);
                    }
                    Object obj3 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER);
                    if (obj3 != null) {
                        editorEdit6.putInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, Integer.parseInt(obj3.toString()));
                    }
                    Object obj4 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC);
                    if (obj4 != null) {
                        editorEdit6.putLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, Long.parseLong(obj4.toString()) * 1000);
                    }
                    editorEdit6.commit();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i10 != -1) {
            this.f68680d = i10;
        }
        if (SamplingWhiteListUtil.isHitWL()) {
            z11 = true;
        } else {
            SharedPreferences sharedPreferences3 = this.f68678b.getSharedPreferences("efs_page", 0);
            long j10 = sharedPreferences3 != null ? sharedPreferences3.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z12 = sharedPreferences3 != null ? sharedPreferences3.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i11 = this.f68680d;
            if (i11 == 0) {
                if (z12 && sharedPreferences3 != null && (editorEdit4 = sharedPreferences3.edit()) != null) {
                    editorEdit4.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
                    editorEdit4.commit();
                }
                if (j10 != 0 && sharedPreferences3 != null && (editorEdit3 = sharedPreferences3.edit()) != null) {
                    editorEdit3.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
                    editorEdit3.commit();
                }
            } else {
                boolean z13 = i11 != this.f68682f;
                int i12 = this.f68680d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = jCurrentTimeMillis - j10;
                if (z12 && j11 < 86400000 && !z13) {
                    if (PageManger.isDebug) {
                        Log.d("PageConfigManager", "check in page rate. check in allready.");
                    }
                    z11 = true;
                } else if (j11 >= 86400000 || z13) {
                    if (i12 == 0 || (i12 != 100 && new Random().nextInt(100) > i12)) {
                        if (PageManger.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random not check in!");
                        }
                        z10 = false;
                    } else {
                        if (PageManger.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random check in");
                        }
                        z10 = true;
                    }
                    SharedPreferences sharedPreferences4 = this.f68678b.getSharedPreferences("efs_page", 0);
                    if (sharedPreferences4 != null && (editorEdit2 = sharedPreferences4.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z10);
                        editorEdit2.commit();
                    }
                    if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.commit();
                    }
                    z11 = z10;
                } else if (PageManger.isDebug) {
                    Log.d("PageConfigManager", "check in page rate. un repeat check in 24 hour!");
                }
            }
            z11 = false;
        }
        this.f68683g = z11;
        SharedPreferences sharedPreferences5 = this.f68678b.getSharedPreferences("efs_page", 0);
        if (sharedPreferences5 == null || (editorEdit5 = sharedPreferences5.edit()) == null) {
            return;
        }
        editorEdit5.putInt("apm_pageperf_sampling_rate_last", this.f68680d);
        editorEdit5.commit();
    }

    public boolean enableTracer() {
        return this.f68683g;
    }
}
