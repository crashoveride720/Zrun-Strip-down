package com.umeng.powersdk;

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
public class PowerConfigManager {

    /* JADX INFO: renamed from: b */
    private Context f68720b;

    /* JADX INFO: renamed from: c */
    private EfsReporter f68721c;

    /* JADX INFO: renamed from: d */
    private int f68722d;

    /* JADX INFO: renamed from: f */
    private int f68724f;

    /* JADX INFO: renamed from: g */
    private boolean f68725g;

    /* JADX INFO: renamed from: a */
    private final String f68719a = "PageConfigManager";

    /* JADX INFO: renamed from: e */
    private final int f68723e = 0;

    public PowerConfigManager(Context context, EfsReporter efsReporter) {
        boolean z10;
        boolean z11;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f68722d = 100;
        this.f68725g = false;
        Context applicationContext = context.getApplicationContext();
        this.f68720b = applicationContext;
        this.f68721c = efsReporter;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("efs_power", 0);
        if (sharedPreferences != null) {
            this.f68724f = sharedPreferences.getInt("apm_powerperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.f68720b.getSharedPreferences("efs_power", 0);
        int i10 = sharedPreferences2 != null ? sharedPreferences2.getInt("apm_powerperf_sampling_rate", -1) : -1;
        this.f68721c.getAllSdkConfig(new String[]{"apm_powerperf_sampling_rate", "apm_powerperf_collect_interval", "apm_powerperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.umeng.powersdk.PowerConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit6;
                try {
                    SharedPreferences sharedPreferences3 = PowerConfigManager.this.f68720b.getSharedPreferences("efs_power", 0);
                    if (sharedPreferences3 == null || (editorEdit6 = sharedPreferences3.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_powerperf_sampling_rate");
                    if (obj != null) {
                        editorEdit6.putInt("apm_powerperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    Object obj2 = map.get("apm_powerperf_collect_interval");
                    if (obj2 != null) {
                        editorEdit6.putInt("apm_powerperf_collect_interval", Integer.parseInt(obj2.toString()));
                    }
                    Object obj3 = map.get("apm_powerperf_collect_max_period_sec");
                    if (obj3 != null) {
                        editorEdit6.putInt("apm_powerperf_collect_max_period_sec", Integer.parseInt(obj3.toString()));
                    }
                    editorEdit6.apply();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i10 != -1) {
            this.f68722d = i10;
        }
        if (SamplingWhiteListUtil.isHitWL()) {
            z11 = true;
        } else {
            SharedPreferences sharedPreferences3 = this.f68720b.getSharedPreferences("efs_power", 0);
            long j10 = sharedPreferences3 != null ? sharedPreferences3.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z12 = sharedPreferences3 != null ? sharedPreferences3.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i11 = this.f68722d;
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
                boolean z13 = i11 != this.f68724f;
                int i12 = this.f68722d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = jCurrentTimeMillis - j10;
                if (z12 && j11 < 86400000 && !z13) {
                    if (PowerManager.isDebug) {
                        Log.d("PageConfigManager", "check in page rate. check in allready.");
                    }
                    z11 = true;
                } else if (j11 >= 86400000 || z13) {
                    if (i12 == 0 || (i12 != 100 && new Random().nextInt(100) > i12)) {
                        if (PowerManager.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random not check in!");
                        }
                        z10 = false;
                    } else {
                        if (PowerManager.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random check in");
                        }
                        z10 = true;
                    }
                    SharedPreferences sharedPreferences4 = this.f68720b.getSharedPreferences("efs_power", 0);
                    if (sharedPreferences4 != null && (editorEdit2 = sharedPreferences4.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z10);
                        editorEdit2.apply();
                    }
                    if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.apply();
                    }
                    z11 = z10;
                } else if (PowerManager.isDebug) {
                    Log.d("PageConfigManager", "check in page rate. un repeat check in 24 hour!");
                }
            }
            z11 = false;
        }
        this.f68725g = z11;
        SharedPreferences sharedPreferences5 = this.f68720b.getSharedPreferences("efs_power", 0);
        if (sharedPreferences5 == null || (editorEdit5 = sharedPreferences5.edit()) == null) {
            return;
        }
        editorEdit5.putInt("apm_powerperf_sampling_rate_last", this.f68722d);
        editorEdit5.apply();
    }

    public boolean enableTracer() {
        return this.f68725g;
    }
}
