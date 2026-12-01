package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.baidu.tts.tools.Utility;
import java.util.Date;

/* JADX INFO: renamed from: com.baidu.tts.g2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8024g2 extends Thread {

    /* JADX INFO: renamed from: a */
    public Context f38837a;

    /* JADX INFO: renamed from: b */
    public String f38838b;

    public C8024g2(Context context, String str) {
        this.f38837a = context;
        this.f38838b = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Context context = this.f38837a;
        String str = this.f38838b;
        synchronized (C8017f2.class) {
            if (Utility.isNetworkConnected(context)) {
                long lastUploadStatTime = Utility.getLastUploadStatTime(context);
                long j10 = SharedPreferencesUtils.getLong(context, "statistics_time", 0L);
                long j11 = SharedPreferencesUtils.getLong(context, "statistics_expires", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lastUploadStatTime < 86400000) {
                    Date date = new Date(lastUploadStatTime);
                    Date date2 = new Date(jCurrentTimeMillis);
                    LoggerProxy.m42870d("StatHelper", "lastTime " + lastUploadStatTime + ", curTime " + System.currentTimeMillis());
                    LoggerProxy.m42870d("StatHelper", "lastDate " + date + "\ncurDate " + date2 + " staExpires: " + j11);
                } else if (jCurrentTimeMillis - j10 > j11) {
                    LoggerProxy.m42870d("StatHelper", "updated " + C8017f2.m42921a(context, str));
                }
            }
        }
        this.f38837a = null;
    }
}
