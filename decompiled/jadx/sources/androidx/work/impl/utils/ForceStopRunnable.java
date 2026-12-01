package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.C1284a;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import p044c6.C2134e;
import p362h6.C14170p;
import p362h6.InterfaceC14168n;
import p362h6.InterfaceC14171q;
import p387i6.C14495d;
import p387i6.C14501j;
import p566q1.C17531a;
import p748y5.AbstractC20542j;
import p748y5.C20550r;
import p774z5.C21078f;
import p774z5.C21080h;
import p774z5.C21081i;

/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: d */
    public static final String f6123d = AbstractC20542j.m96938f("ForceStopRunnable");

    /* JADX INFO: renamed from: e */
    public static final long f6124e = 315360000000L;

    /* JADX INFO: renamed from: a */
    public final Context f6125a;

    /* JADX INFO: renamed from: b */
    public final C21081i f6126b;

    /* JADX INFO: renamed from: c */
    public int f6127c = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public static final String f6128a = AbstractC20542j.m96938f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC20542j.m96936c().mo96942g(f6128a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.m6923g(context);
        }
    }

    public ForceStopRunnable(Context context, C21081i c21081i) {
        this.f6125a = context.getApplicationContext();
        this.f6126b = c21081i;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m6921c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: d */
    public static PendingIntent m6922d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, m6921c(context), i10);
    }

    @SuppressLint({"ClassVerificationFailure"})
    /* JADX INFO: renamed from: g */
    public static void m6923g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM6922d = m6922d(context, C17531a.m85563b() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f6124e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM6922d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m6924a() {
        boolean zM9115i = C2134e.m9115i(this.f6125a, this.f6126b);
        WorkDatabase workDatabaseM98470o = this.f6126b.m98470o();
        InterfaceC14171q interfaceC14171qMo6857n = workDatabaseM98470o.mo6857n();
        InterfaceC14168n interfaceC14168nMo6856m = workDatabaseM98470o.mo6856m();
        workDatabaseM98470o.beginTransaction();
        try {
            List<C14170p> listMo74583q = interfaceC14171qMo6857n.mo74583q();
            boolean z10 = (listMo74583q == null || listMo74583q.isEmpty()) ? false : true;
            if (z10) {
                for (C14170p c14170p : listMo74583q) {
                    interfaceC14171qMo6857n.mo74568b(C20550r.a.ENQUEUED, c14170p.f78223a);
                    interfaceC14171qMo6857n.mo74579m(c14170p.f78223a, -1L);
                }
            }
            interfaceC14168nMo6856m.mo74558b();
            workDatabaseM98470o.setTransactionSuccessful();
            workDatabaseM98470o.endTransaction();
            return z10 || zM9115i;
        } catch (Throwable th2) {
            workDatabaseM98470o.endTransaction();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m6925b() {
        boolean zM6924a = m6924a();
        if (m6928h()) {
            AbstractC20542j.m96936c().mo96939a(f6123d, "Rescheduling Workers.", new Throwable[0]);
            this.f6126b.m98474s();
            this.f6126b.m98467l().m75842c(false);
        } else if (m6926e()) {
            AbstractC20542j.m96936c().mo96939a(f6123d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f6126b.m98474s();
        } else if (zM6924a) {
            AbstractC20542j.m96936c().mo96939a(f6123d, "Found unfinished work, scheduling it.", new Throwable[0]);
            C21078f.m98441b(this.f6126b.m98466i(), this.f6126b.m98470o(), this.f6126b.m98469n());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    /* JADX INFO: renamed from: e */
    public boolean m6926e() {
        try {
            PendingIntent pendingIntentM6922d = m6922d(this.f6125a, C17531a.m85563b() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentM6922d != null) {
                    pendingIntentM6922d.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f6125a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i10 = 0; i10 < historicalProcessExitReasons.size(); i10++) {
                        if (C14495d.m75832a(historicalProcessExitReasons.get(i10)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM6922d == null) {
                m6923g(this.f6125a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            e = e10;
            AbstractC20542j.m96936c().mo96943h(f6123d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e11) {
            e = e11;
            AbstractC20542j.m96936c().mo96943h(f6123d, "Ignoring exception", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m6927f() {
        C1284a c1284aM98466i = this.f6126b.m98466i();
        if (TextUtils.isEmpty(c1284aM98466i.m6820c())) {
            AbstractC20542j.m96936c().mo96939a(f6123d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zM75845b = C14501j.m75845b(this.f6125a, c1284aM98466i);
        AbstractC20542j.m96936c().mo96939a(f6123d, String.format("Is default app process = %s", Boolean.valueOf(zM75845b)), new Throwable[0]);
        return zM75845b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6928h() {
        return this.f6126b.m98467l().m75841a();
    }

    /* JADX INFO: renamed from: i */
    public void m6929i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (m6927f()) {
                while (true) {
                    C21080h.m98458e(this.f6125a);
                    AbstractC20542j.m96936c().mo96939a(f6123d, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        m6925b();
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e10) {
                        i10 = this.f6127c + 1;
                        this.f6127c = i10;
                        if (i10 >= 3) {
                            AbstractC20542j.m96936c().mo96940b(f6123d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            this.f6126b.m98466i().m6821d();
                            throw illegalStateException;
                        }
                        AbstractC20542j.m96936c().mo96939a(f6123d, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e10);
                        m6929i(((long) this.f6127c) * 300);
                    }
                    AbstractC20542j.m96936c().mo96939a(f6123d, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e10);
                    m6929i(((long) this.f6127c) * 300);
                }
            }
            this.f6126b.m98473r();
        } catch (Throwable th2) {
            this.f6126b.m98473r();
            throw th2;
        }
    }
}
