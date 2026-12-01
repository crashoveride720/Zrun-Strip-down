package com.efs.sdk.launch;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p249pa.config.ConfigManager;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class LaunchConfigManager {

    /* JADX INFO: renamed from: a */
    private final String f40282a = "LaunchConfigManager";

    /* JADX INFO: renamed from: b */
    private final int f40283b = 0;

    /* JADX INFO: renamed from: c */
    private EfsReporter f40284c;

    /* JADX INFO: renamed from: d */
    private int f40285d;

    /* JADX INFO: renamed from: e */
    private int f40286e;

    /* JADX INFO: renamed from: f */
    private boolean f40287f;

    /* JADX INFO: renamed from: g */
    private Context f40288g;

    public LaunchConfigManager(Context context, EfsReporter efsReporter) {
        boolean z10;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f40285d = 100;
        this.f40287f = false;
        Context applicationContext = context.getApplicationContext();
        this.f40288g = applicationContext;
        this.f40284c = efsReporter;
        SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("efs_launch", 0);
        if (sharedPreferences2 != null) {
            this.f40286e = sharedPreferences2.getInt("apm_startperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences3 = this.f40288g.getSharedPreferences("efs_launch", 0);
        int i10 = sharedPreferences3 != null ? sharedPreferences3.getInt("apm_startperf_sampling_rate", -1) : -1;
        this.f40284c.getAllSdkConfig(new String[]{"apm_startperf_sampling_rate"}, new IConfigCallback() { // from class: com.efs.sdk.launch.LaunchConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences sharedPreferences4;
                SharedPreferences.Editor editorEdit6;
                try {
                    Object obj = map.get("apm_startperf_sampling_rate");
                    if (obj == null || (sharedPreferences4 = LaunchConfigManager.this.f40288g.getSharedPreferences("efs_launch", 0)) == null || (editorEdit6 = sharedPreferences4.edit()) == null) {
                        return;
                    }
                    editorEdit6.putInt("apm_startperf_sampling_rate", Integer.parseInt(obj.toString()));
                    editorEdit6.commit();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i10 != -1) {
            this.f40285d = i10;
        }
        SharedPreferences sharedPreferences4 = this.f40288g.getSharedPreferences("efs_launch", 0);
        long j10 = sharedPreferences4 != null ? sharedPreferences4.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
        boolean z11 = sharedPreferences4 != null ? sharedPreferences4.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
        if (this.f40285d != 0) {
            z10 = true;
            if (!SamplingWhiteListUtil.isHitWL()) {
                boolean z12 = this.f40285d != this.f40286e;
                int i11 = this.f40285d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = jCurrentTimeMillis - j10;
                if (!z11 || j11 >= 86400000 || z12) {
                    if (j11 >= 86400000 || z12) {
                        if (i11 == 0 || (i11 != 100 && new Random().nextInt(100) > i11)) {
                            if (LaunchManager.isDebug) {
                                Log.d("LaunchConfigManager", "random not check in!");
                            }
                            z10 = false;
                        } else if (LaunchManager.isDebug) {
                            Log.d("LaunchConfigManager", "random check in");
                        }
                        SharedPreferences sharedPreferences5 = this.f40288g.getSharedPreferences("efs_launch", 0);
                        if (sharedPreferences5 != null && (editorEdit2 = sharedPreferences5.edit()) != null) {
                            editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z10);
                            editorEdit2.commit();
                        }
                        if (sharedPreferences5 != null && (editorEdit = sharedPreferences5.edit()) != null) {
                            editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                            editorEdit.commit();
                        }
                    } else if (LaunchManager.isDebug) {
                        Log.d("LaunchConfigManager", "un repeat check in 24 hour!");
                    }
                } else if (LaunchManager.isDebug) {
                    Log.d("LaunchConfigManager", " check in allready");
                }
            }
            this.f40287f = z10;
            sharedPreferences = this.f40288g.getSharedPreferences("efs_launch", 0);
            if (sharedPreferences != null || (editorEdit3 = sharedPreferences.edit()) == null) {
            }
            editorEdit3.putInt("apm_startperf_sampling_rate_last", this.f40285d);
            editorEdit3.commit();
            return;
        }
        if (z11 && sharedPreferences4 != null && (editorEdit5 = sharedPreferences4.edit()) != null) {
            editorEdit5.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
            editorEdit5.commit();
        }
        if (j10 != 0 && sharedPreferences4 != null && (editorEdit4 = sharedPreferences4.edit()) != null) {
            editorEdit4.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
            editorEdit4.commit();
        }
        z10 = false;
        this.f40287f = z10;
        sharedPreferences = this.f40288g.getSharedPreferences("efs_launch", 0);
        if (sharedPreferences != null) {
        }
    }

    public boolean enableTracer() {
        return this.f40287f;
    }
}
