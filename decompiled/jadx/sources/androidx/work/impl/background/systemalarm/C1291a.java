package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.Map;
import p028b6.C1519a;
import p362h6.C14170p;
import p748y5.AbstractC20542j;
import p774z5.InterfaceC21074b;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.a */
/* JADX INFO: loaded from: classes.dex */
public class C1291a implements InterfaceC21074b {

    /* JADX INFO: renamed from: d */
    public static final String f6055d = AbstractC20542j.m96938f("CommandHandler");

    /* JADX INFO: renamed from: a */
    public final Context f6056a;

    /* JADX INFO: renamed from: b */
    public final Map<String, InterfaceC21074b> f6057b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Object f6058c = new Object();

    public C1291a(Context context) {
        this.f6056a = context;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m6875a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static Intent m6876b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m6877c(Context context, String str, boolean z10) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public static Intent m6878e(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Intent m6879f(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m6880m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        synchronized (this.f6058c) {
            try {
                InterfaceC21074b interfaceC21074bRemove = this.f6057b.remove(str);
                if (interfaceC21074bRemove != null) {
                    interfaceC21074bRemove.mo708d(str, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6881g(Intent intent, int i10, C1294d c1294d) {
        AbstractC20542j.m96936c().mo96939a(f6055d, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new C1292b(this.f6056a, i10, c1294d).m6889a();
    }

    /* JADX INFO: renamed from: h */
    public final void m6882h(Intent intent, int i10, C1294d c1294d) {
        Bundle extras = intent.getExtras();
        synchronized (this.f6058c) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
                String str = f6055d;
                abstractC20542jM96936c.mo96939a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f6057b.containsKey(string)) {
                    AbstractC20542j.m96936c().mo96939a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    C1293c c1293c = new C1293c(this.f6056a, i10, string, c1294d);
                    this.f6057b.put(string, c1293c);
                    c1293c.m6892f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6883i(Intent intent, int i10) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z10 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        AbstractC20542j.m96936c().mo96939a(f6055d, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        mo708d(string, z10);
    }

    /* JADX INFO: renamed from: j */
    public final void m6884j(Intent intent, int i10, C1294d c1294d) {
        AbstractC20542j.m96936c().mo96939a(f6055d, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i10)), new Throwable[0]);
        c1294d.m6899g().m98474s();
    }

    /* JADX INFO: renamed from: k */
    public final void m6885k(Intent intent, int i10, C1294d c1294d) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
        String str = f6055d;
        abstractC20542jM96936c.mo96939a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase workDatabaseM98470o = c1294d.m6899g().m98470o();
        workDatabaseM98470o.beginTransaction();
        try {
            C14170p c14170pMo74574h = workDatabaseM98470o.mo6857n().mo74574h(string);
            if (c14170pMo74574h == null) {
                AbstractC20542j.m96936c().mo96943h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (c14170pMo74574h.f78224b.m96952a()) {
                AbstractC20542j.m96936c().mo96943h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long jM74561a = c14170pMo74574h.m74561a();
            if (c14170pMo74574h.m74562b()) {
                AbstractC20542j.m96936c().mo96939a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(jM74561a)), new Throwable[0]);
                C1519a.m7987c(this.f6056a, c1294d.m6899g(), string, jM74561a);
                c1294d.m6903k(new C1294d.b(c1294d, m6875a(this.f6056a), i10));
            } else {
                AbstractC20542j.m96936c().mo96939a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(jM74561a)), new Throwable[0]);
                C1519a.m7987c(this.f6056a, c1294d.m6899g(), string, jM74561a);
            }
            workDatabaseM98470o.setTransactionSuccessful();
        } finally {
            workDatabaseM98470o.endTransaction();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6886l(Intent intent, C1294d c1294d) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        AbstractC20542j.m96936c().mo96939a(f6055d, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        c1294d.m6899g().m98479x(string);
        C1519a.m7985a(this.f6056a, c1294d.m6899g(), string);
        c1294d.mo708d(string, false);
    }

    /* JADX INFO: renamed from: n */
    public boolean m6887n() {
        boolean z10;
        synchronized (this.f6058c) {
            z10 = !this.f6057b.isEmpty();
        }
        return z10;
    }

    /* JADX INFO: renamed from: o */
    public void m6888o(Intent intent, int i10, C1294d c1294d) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            m6881g(intent, i10, c1294d);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            m6884j(intent, i10, c1294d);
            return;
        }
        if (!m6880m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            AbstractC20542j.m96936c().mo96940b(f6055d, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            m6885k(intent, i10, c1294d);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            m6882h(intent, i10, c1294d);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            m6886l(intent, c1294d);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            m6883i(intent, i10);
        } else {
            AbstractC20542j.m96936c().mo96943h(f6055d, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
