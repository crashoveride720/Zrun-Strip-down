package p044c6;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p362h6.C14170p;
import p566q1.C17531a;
import p748y5.AbstractC20542j;
import p748y5.C20534b;
import p748y5.C20535c;
import p748y5.EnumC20533a;
import p748y5.EnumC20543k;

/* JADX INFO: renamed from: c6.d */
/* JADX INFO: loaded from: classes.dex */
public class C2133d {

    /* JADX INFO: renamed from: b */
    public static final String f9757b = AbstractC20542j.m96938f("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    public final ComponentName f9758a;

    /* JADX INFO: renamed from: c6.d$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9759a;

        static {
            int[] iArr = new int[EnumC20543k.values().length];
            f9759a = iArr;
            try {
                iArr[EnumC20543k.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9759a[EnumC20543k.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9759a[EnumC20543k.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9759a[EnumC20543k.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9759a[EnumC20543k.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C2133d(Context context) {
        this.f9758a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX INFO: renamed from: b */
    public static JobInfo.TriggerContentUri m9106b(C20535c.a aVar) {
        return new JobInfo.TriggerContentUri(aVar.m96927a(), aVar.m96928b() ? 1 : 0);
    }

    /* JADX INFO: renamed from: c */
    public static int m9107c(EnumC20543k enumC20543k) {
        int i10 = a.f9759a[enumC20543k.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        AbstractC20542j.m96936c().mo96939a(f9757b, String.format("API version too low. Cannot convert network type value %s", enumC20543k), new Throwable[0]);
        return 1;
    }

    /* JADX INFO: renamed from: d */
    public static void m9108d(JobInfo.Builder builder, EnumC20543k enumC20543k) {
        if (Build.VERSION.SDK_INT < 30 || enumC20543k != EnumC20543k.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m9107c(enumC20543k));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* JADX INFO: renamed from: a */
    public JobInfo m9109a(C14170p c14170p, int i10) {
        C20534b c20534b = c14170p.f78232j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c14170p.f78223a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c14170p.m74564d());
        JobInfo.Builder extras = new JobInfo.Builder(i10, this.f9758a).setRequiresCharging(c20534b.m96911g()).setRequiresDeviceIdle(c20534b.m96912h()).setExtras(persistableBundle);
        m9108d(extras, c20534b.m96906b());
        if (!c20534b.m96912h()) {
            extras.setBackoffCriteria(c14170p.f78235m, c14170p.f78234l == EnumC20533a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c14170p.m74561a() - System.currentTimeMillis(), 0L);
        if (Build.VERSION.SDK_INT <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c14170p.f78239q) {
            extras.setImportantWhileForeground(true);
        }
        if (c20534b.m96909e()) {
            Iterator<C20535c.a> it = c20534b.m96905a().m96925b().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m9106b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(c20534b.m96907c());
            extras.setTriggerContentMaxDelay(c20534b.m96908d());
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(c20534b.m96910f());
        extras.setRequiresStorageNotLow(c20534b.m96913i());
        boolean z10 = c14170p.f78233k > 0;
        if (C17531a.m85563b() && c14170p.f78239q && !z10) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
