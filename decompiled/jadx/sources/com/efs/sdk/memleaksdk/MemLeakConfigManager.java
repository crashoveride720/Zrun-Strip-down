package com.efs.sdk.memleaksdk;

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
public class MemLeakConfigManager {
    private static final int A_DAY = 86400000;
    private static final int MAX_MEMLEAK_TRACE_RATE = 100;
    private boolean mCheckIn;
    private Context mContext;
    private EfsReporter mEfsReporter;
    private int mLastRate;
    private final String TAG = "MemLeakConfigManager";
    private int mCurrentRate = 100;
    private final int DEF_CLOSE_RATE = 0;

    public MemLeakConfigManager(Context context, EfsReporter efsReporter) {
        this.mCheckIn = false;
        this.mContext = context.getApplicationContext();
        this.mEfsReporter = efsReporter;
        initRate();
        this.mCheckIn = enableMemleakTracer();
        resetRate();
    }

    private boolean checkIn(boolean z10, Long l10, boolean z11, int i10) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = jCurrentTimeMillis - l10.longValue();
        boolean z12 = true;
        if (z11 && jLongValue < 86400000 && !z10) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. check in allready.");
            }
            return true;
        }
        if (jLongValue < 86400000 && !z10) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. un repeat check in 24 hour!");
            }
            return false;
        }
        if (!random(i10)) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. random not check in!");
            }
            z12 = false;
        } else if (MemLeakManager.isDebug) {
            Log.d("MemLeakConfigManager", "check in page rate. random check in");
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
            editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z12);
            editorEdit2.apply();
        }
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
            editorEdit.apply();
        }
        return z12;
    }

    private boolean enableMemleakTracer() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        long j10 = sharedPreferences != null ? sharedPreferences.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
        boolean z10 = sharedPreferences != null ? sharedPreferences.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
        int i10 = this.mCurrentRate;
        if (i10 != 0) {
            return checkIn(i10 != this.mLastRate, Long.valueOf(j10), z10, this.mCurrentRate);
        }
        if (z10 && sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
            editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
            editorEdit2.commit();
        }
        if (j10 != 0 && sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
            editorEdit.commit();
        }
        return false;
    }

    private int getCurrentConfigRate() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        int i10 = sharedPreferences != null ? sharedPreferences.getInt("apm_memleakperf_sampling_rate", -1) : -1;
        this.mEfsReporter.getAllSdkConfig(new String[]{"apm_memleakperf_sampling_rate"}, new IConfigCallback() { // from class: com.efs.sdk.memleaksdk.MemLeakConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit;
                try {
                    SharedPreferences sharedPreferences2 = MemLeakConfigManager.this.mContext.getSharedPreferences("efs_memleak", 0);
                    if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_memleakperf_sampling_rate");
                    if (obj != null) {
                        editorEdit.putInt("apm_memleakperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    editorEdit.apply();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        return i10;
    }

    private void initRate() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences != null) {
            this.mLastRate = sharedPreferences.getInt("apm_memleakperf_sampling_rate_last", 0);
        }
        int currentConfigRate = getCurrentConfigRate();
        if (currentConfigRate != -1) {
            this.mCurrentRate = currentConfigRate;
        }
    }

    private boolean random(int i10) {
        if (i10 == 0) {
            return false;
        }
        return i10 == 100 || new Random().nextInt(100) <= i10;
    }

    private void resetRate() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putInt("apm_memleakperf_sampling_rate_last", this.mCurrentRate);
        editorEdit.apply();
    }

    public boolean enableTracer() {
        return this.mCheckIn;
    }
}
