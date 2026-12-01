package com.baidu.mshield.p102x0.p104d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.p102x0.p107f.C4189a;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.umeng.analytics.pro.C11807bt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4177b {

    /* JADX INFO: renamed from: a */
    public static boolean f20776a;

    /* JADX INFO: renamed from: a */
    public static void m18250a(Context context, String str, long j10, int i10) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j10;
            C4176a c4176a = new C4176a();
            c4176a.f20773a = str;
            c4176a.f20775c = jCurrentTimeMillis;
            c4176a.f20774b = i10;
            C4176a c4176aM18329a = C4189a.m18325a(context).m18329a(str);
            if (c4176aM18329a != null) {
                long j11 = c4176aM18329a.f20775c;
                long jM18416n = new C4198a(context).m18416n();
                if (!f20776a && j11 >= jM18416n) {
                    c4176a.f20775c = j11;
                }
            }
            C4189a.m18325a(context).m18328a(c4176a);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m18252b(Context context) {
        try {
            String strM18391c = new C4198a(context).m18391c("plc33");
            if (!TextUtils.isEmpty(strM18391c)) {
                return new JSONObject(strM18391c).optJSONObject("5").optInt(C11807bt.f67031aO, 60);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
        return 60;
    }

    /* JADX INFO: renamed from: c */
    public static void m18253c(Context context) {
        int iM18385b = new C4198a(context).m18385b();
        if (iM18385b == 0) {
            iM18385b = 24;
        }
        m18250a(context, "com.baidu.mshield.x0.detect.app.fr", ((long) iM18385b) * 3600000, 1);
    }

    /* JADX INFO: renamed from: a */
    public static void m18247a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, 201326592));
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18251a(Context context, boolean z10) {
        f20776a = z10;
        m18249a(context, new C4198a(context));
        m18253c(context);
        f20776a = false;
    }

    /* JADX INFO: renamed from: a */
    public static void m18248a(Context context, long j10) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 201326592);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
            alarmManager.set(1, System.currentTimeMillis() + j10, broadcast);
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18249a(Context context, C4198a c4198a) {
        if (c4198a == null) {
            c4198a = new C4198a(context);
        }
        m18250a(context, "com.baidu.mshield.x0.timer.pp.action", ((long) c4198a.m18415m()) * 60000, 0);
    }
}
