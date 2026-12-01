package p028b6;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.C1291a;
import p362h6.C14161g;
import p362h6.InterfaceC14162h;
import p387i6.C14497f;
import p748y5.AbstractC20542j;
import p774z5.C21081i;

/* JADX INFO: renamed from: b6.a */
/* JADX INFO: loaded from: classes.dex */
public class C1519a {

    /* JADX INFO: renamed from: a */
    public static final String f7002a = AbstractC20542j.m96938f("Alarms");

    /* JADX INFO: renamed from: a */
    public static void m7985a(Context context, C21081i c21081i, String str) {
        InterfaceC14162h interfaceC14162hMo6854k = c21081i.m98470o().mo6854k();
        C14161g c14161gMo74549a = interfaceC14162hMo6854k.mo74549a(str);
        if (c14161gMo74549a != null) {
            m7986b(context, str, c14161gMo74549a.f78201b);
            AbstractC20542j.m96936c().mo96939a(f7002a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            interfaceC14162hMo6854k.mo74552d(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7986b(Context context, String str, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, C1291a.m6876b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f7002a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: c */
    public static void m7987c(Context context, C21081i c21081i, String str, long j10) {
        WorkDatabase workDatabaseM98470o = c21081i.m98470o();
        InterfaceC14162h interfaceC14162hMo6854k = workDatabaseM98470o.mo6854k();
        C14161g c14161gMo74549a = interfaceC14162hMo6854k.mo74549a(str);
        if (c14161gMo74549a != null) {
            m7986b(context, str, c14161gMo74549a.f78201b);
            m7988d(context, str, c14161gMo74549a.f78201b, j10);
        } else {
            int iM75835b = new C14497f(workDatabaseM98470o).m75835b();
            interfaceC14162hMo6854k.mo74551c(new C14161g(str, iM75835b));
            m7988d(context, str, iM75835b, j10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m7988d(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, C1291a.m6876b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
