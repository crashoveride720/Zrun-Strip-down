package com.baidu.navisdk.util.statistic;

import android.os.Bundle;
import android.os.SystemClock;
import com.baidu.navisdk.jni.nativeif.JNIStatisticsControl;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.util.statistic.g */
/* JADX INFO: loaded from: classes3.dex */
public class C7394g {

    /* JADX INFO: renamed from: d */
    private static final String f35445d = "com.baidu.navisdk.util.statistic.g";

    /* JADX INFO: renamed from: e */
    private static C7394g f35446e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f35447f = false;

    /* JADX INFO: renamed from: a */
    private long f35448a = 0;

    /* JADX INFO: renamed from: b */
    private StringBuffer f35449b = new StringBuffer();

    /* JADX INFO: renamed from: c */
    private Bundle f35450c = null;

    private C7394g() {
        m38981e();
    }

    /* JADX INFO: renamed from: d */
    public static C7394g m38980d() {
        if (f35446e == null) {
            f35446e = new C7394g();
        }
        return f35446e;
    }

    /* JADX INFO: renamed from: e */
    private void m38981e() {
        this.f35448a = 0L;
        this.f35450c = null;
    }

    /* JADX INFO: renamed from: a */
    public void m38983a(String str, String str2) {
        if (f35447f) {
            long jElapsedRealtime = 0;
            if (this.f35448a <= 0) {
                this.f35448a = SystemClock.elapsedRealtime();
            } else {
                jElapsedRealtime = 1 + ((SystemClock.elapsedRealtime() - this.f35448a) / 1000);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("-");
            stringBuffer.append(String.valueOf(jElapsedRealtime));
            if (str2 != null) {
                stringBuffer.append("-");
                stringBuffer.append(str2);
            }
            if (this.f35449b.length() >= 1) {
                this.f35449b.append(SystemInfoUtil.COLON);
            }
            this.f35449b.append(stringBuffer.toString());
            LogUtil.m37974e(f35445d, "add:" + stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public String m38984b() {
        StringBuffer stringBuffer;
        Bundle bundle;
        if (!f35447f || (stringBuffer = this.f35449b) == null || stringBuffer.length() <= 0 || (bundle = this.f35450c) == null || !bundle.containsKey("part_statics")) {
            return null;
        }
        String str = f35445d;
        LogUtil.m37974e(str, "getGuideStatString() PART_STATICS_KEY:" + this.f35450c.getString("part_statics"));
        LogUtil.m37974e(str, "getGuideStatString() ALL_STATICS_KEY:" + this.f35450c.getString("all_statics"));
        return this.f35450c.getString("all_statics");
    }

    /* JADX INFO: renamed from: c */
    public void m38985c() {
        if (this.f35448a <= 0) {
            this.f35448a = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38982a() {
        StringBuffer stringBuffer;
        if (f35447f && (stringBuffer = this.f35449b) != null && stringBuffer.length() > 0) {
            this.f35450c = new Bundle();
            LogUtil.m37974e(f35445d, "end():" + this.f35449b.toString());
            JNIStatisticsControl.sInstance.getStatisticsResult(this.f35449b.toString(), this.f35450c);
            this.f35448a = 0L;
        }
    }
}
