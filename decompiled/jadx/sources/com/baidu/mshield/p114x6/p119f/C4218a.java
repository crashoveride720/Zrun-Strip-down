package com.baidu.mshield.p114x6.p119f;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p118e.C4210a;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4218a {
    /* JADX INFO: renamed from: a */
    public static void m18604a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, 201326592));
            Intent intent2 = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent2.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 101, intent2, 201326592));
        } catch (Throwable th2) {
            C4134a.m17966a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18605b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 201326592);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
            int iM18461b = new C4204b(context).m18461b();
            C4134a.m17967b("finger alarm interval=" + iM18461b + " Min");
            alarmManager.set(1, System.currentTimeMillis() + (((long) iM18461b) * 60000), broadcast);
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18606c(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, intent, 201326592);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
            C4134a.m17967b("zid alarm interval=" + C4210a.m18574a(context) + " HOUR");
            alarmManager.set(1, System.currentTimeMillis() + (((long) C4210a.m18574a(context)) * 3600000), broadcast);
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
        }
    }
}
