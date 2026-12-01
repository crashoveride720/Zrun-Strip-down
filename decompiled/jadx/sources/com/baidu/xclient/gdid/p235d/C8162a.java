package com.baidu.xclient.gdid.p235d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.p238j.C8173d;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.d.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8162a {

    /* JADX INFO: renamed from: a */
    public static long f39553a = 60000;

    /* JADX INFO: renamed from: b */
    public static long f39554b = 3600000;

    /* JADX INFO: renamed from: c */
    public static long f39555c = 86400000;

    /* JADX INFO: renamed from: a */
    public static void m43146a(Context context, long j10) {
        if (j10 <= 0) {
            return;
        }
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            Intent intent = new Intent(C8163b.f39556a);
            intent.setPackage(C8161d.m43120a().m43123a(context));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, 201326592);
            alarmManager.cancel(broadcast);
            alarmManager.set(1, System.currentTimeMillis() + j10, broadcast);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }
}
