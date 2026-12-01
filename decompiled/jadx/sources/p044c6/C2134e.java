package p044c6;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.baidu.p055ar.C3119f0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p362h6.C14161g;
import p362h6.C14170p;
import p362h6.InterfaceC14171q;
import p387i6.C14497f;
import p748y5.AbstractC20542j;
import p748y5.C20550r;
import p748y5.EnumC20546n;
import p774z5.C21081i;
import p774z5.InterfaceC21077e;

/* JADX INFO: renamed from: c6.e */
/* JADX INFO: loaded from: classes.dex */
public class C2134e implements InterfaceC21077e {

    /* JADX INFO: renamed from: e */
    public static final String f9760e = AbstractC20542j.m96938f("SystemJobScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f9761a;

    /* JADX INFO: renamed from: b */
    public final JobScheduler f9762b;

    /* JADX INFO: renamed from: c */
    public final C21081i f9763c;

    /* JADX INFO: renamed from: d */
    public final C2133d f9764d;

    public C2134e(Context context, C21081i c21081i) {
        this(context, c21081i, (JobScheduler) context.getSystemService("jobscheduler"), new C2133d(context));
    }

    /* JADX INFO: renamed from: b */
    public static void m9110b(Context context) {
        List<JobInfo> listM9113g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM9113g = m9113g(context, jobScheduler)) == null || listM9113g.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listM9113g.iterator();
        while (it.hasNext()) {
            m9111d(jobScheduler, it.next().getId());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9111d(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            AbstractC20542j.m96936c().mo96940b(f9760e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<Integer> m9112e(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM9113g = m9113g(context, jobScheduler);
        if (listM9113g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM9113g) {
            if (str.equals(m9114h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<JobInfo> m9113g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            AbstractC20542j.m96936c().mo96940b(f9760e, "getAllPendingJobs() is not reliable on this device.", th2);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static String m9114h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m9115i(Context context, C21081i c21081i) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM9113g = m9113g(context, jobScheduler);
        List<String> listMo74550b = c21081i.m98470o().mo6854k().mo74550b();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listM9113g != null ? listM9113g.size() : 0);
        if (listM9113g != null && !listM9113g.isEmpty()) {
            for (JobInfo jobInfo : listM9113g) {
                String strM9114h = m9114h(jobInfo);
                if (TextUtils.isEmpty(strM9114h)) {
                    m9111d(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strM9114h);
                }
            }
        }
        Iterator<String> it = listMo74550b.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains(it.next())) {
                AbstractC20542j.m96936c().mo96939a(f9760e, "Reconciling jobs", new Throwable[0]);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        WorkDatabase workDatabaseM98470o = c21081i.m98470o();
        workDatabaseM98470o.beginTransaction();
        try {
            InterfaceC14171q interfaceC14171qMo6857n = workDatabaseM98470o.mo6857n();
            Iterator<String> it2 = listMo74550b.iterator();
            while (it2.hasNext()) {
                interfaceC14171qMo6857n.mo74579m(it2.next(), -1L);
            }
            workDatabaseM98470o.setTransactionSuccessful();
            return z10;
        } finally {
            workDatabaseM98470o.endTransaction();
        }
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: a */
    public void mo705a(String str) {
        List<Integer> listM9112e = m9112e(this.f9761a, this.f9762b, str);
        if (listM9112e == null || listM9112e.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listM9112e.iterator();
        while (it.hasNext()) {
            m9111d(this.f9762b, it.next().intValue());
        }
        this.f9763c.m98470o().mo6854k().mo74552d(str);
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: c */
    public boolean mo707c() {
        return true;
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: f */
    public void mo710f(C14170p... c14170pArr) {
        WorkDatabase workDatabaseM98470o = this.f9763c.m98470o();
        C14497f c14497f = new C14497f(workDatabaseM98470o);
        for (C14170p c14170p : c14170pArr) {
            workDatabaseM98470o.beginTransaction();
            try {
                C14170p c14170pMo74574h = workDatabaseM98470o.mo6857n().mo74574h(c14170p.f78223a);
                if (c14170pMo74574h == null) {
                    AbstractC20542j.m96936c().mo96943h(f9760e, "Skipping scheduling " + c14170p.f78223a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseM98470o.setTransactionSuccessful();
                } else if (c14170pMo74574h.f78224b != C20550r.a.ENQUEUED) {
                    AbstractC20542j.m96936c().mo96943h(f9760e, "Skipping scheduling " + c14170p.f78223a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseM98470o.setTransactionSuccessful();
                } else {
                    C14161g c14161gMo74549a = workDatabaseM98470o.mo6854k().mo74549a(c14170p.f78223a);
                    int iM75837d = c14161gMo74549a != null ? c14161gMo74549a.f78201b : c14497f.m75837d(this.f9763c.m98466i().m6826i(), this.f9763c.m98466i().m6824g());
                    if (c14161gMo74549a == null) {
                        this.f9763c.m98470o().mo6854k().mo74551c(new C14161g(c14170p.f78223a, iM75837d));
                    }
                    m9116j(c14170p, iM75837d);
                    workDatabaseM98470o.setTransactionSuccessful();
                }
                workDatabaseM98470o.endTransaction();
            } catch (Throwable th2) {
                workDatabaseM98470o.endTransaction();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m9116j(C14170p c14170p, int i10) {
        JobInfo jobInfoM9109a = this.f9764d.m9109a(c14170p, i10);
        AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
        String str = f9760e;
        abstractC20542jM96936c.mo96939a(str, String.format("Scheduling work ID %s Job ID %s", c14170p.f78223a, Integer.valueOf(i10)), new Throwable[0]);
        try {
            if (this.f9762b.schedule(jobInfoM9109a) == 0) {
                AbstractC20542j.m96936c().mo96943h(str, String.format("Unable to schedule work ID %s", c14170p.f78223a), new Throwable[0]);
                if (c14170p.f78239q && c14170p.f78240r == EnumC20546n.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c14170p.f78239q = false;
                    AbstractC20542j.m96936c().mo96939a(str, String.format("Scheduling a non-expedited job (work ID %s)", c14170p.f78223a), new Throwable[0]);
                    m9116j(c14170p, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List<JobInfo> listM9113g = m9113g(this.f9761a, this.f9762b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM9113g != null ? listM9113g.size() : 0), Integer.valueOf(this.f9763c.m98470o().mo6857n().mo74570d().size()), Integer.valueOf(this.f9763c.m98466i().m6825h()));
            AbstractC20542j.m96936c().mo96940b(f9760e, str2, new Throwable[0]);
            C3119f0.m13693a(str2, e10);
        } catch (Throwable th2) {
            AbstractC20542j.m96936c().mo96940b(f9760e, String.format("Unable to schedule %s", c14170p), th2);
        }
    }

    public C2134e(Context context, C21081i c21081i, JobScheduler jobScheduler, C2133d c2133d) {
        this.f9761a = context;
        this.f9763c = c21081i;
        this.f9762b = jobScheduler;
        this.f9764d = c2133d;
    }
}
