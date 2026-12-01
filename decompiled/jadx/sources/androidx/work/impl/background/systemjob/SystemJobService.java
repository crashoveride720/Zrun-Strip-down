package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p614rp.C18248r0;
import p748y5.AbstractC20542j;
import p774z5.C21081i;
import p774z5.InterfaceC21074b;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC21074b {

    /* JADX INFO: renamed from: c */
    public static final String f6090c = AbstractC20542j.m96938f("SystemJobService");

    /* JADX INFO: renamed from: a */
    public C21081i f6091a;

    /* JADX INFO: renamed from: b */
    public final Map<String, JobParameters> f6092b = new HashMap();

    /* JADX INFO: renamed from: a */
    public static String m6906a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        JobParameters jobParametersRemove;
        AbstractC20542j.m96936c().mo96939a(f6090c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f6092b) {
            jobParametersRemove = this.f6092b.remove(str);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C21081i c21081iM98462k = C21081i.m98462k(getApplicationContext());
            this.f6091a = c21081iM98462k;
            c21081iM98462k.m98468m().m98429c(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                AbstractC20542j.m96936c().mo96943h(f6090c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
            } else {
                C18248r0.m88772a("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C21081i c21081i = this.f6091a;
        if (c21081i != null) {
            c21081i.m98468m().m98433i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f6091a == null) {
            AbstractC20542j.m96936c().mo96939a(f6090c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strM6906a = m6906a(jobParameters);
        if (TextUtils.isEmpty(strM6906a)) {
            AbstractC20542j.m96936c().mo96940b(f6090c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f6092b) {
            try {
                if (this.f6092b.containsKey(strM6906a)) {
                    AbstractC20542j.m96936c().mo96939a(f6090c, String.format("Job is already being executed by SystemJobService: %s", strM6906a), new Throwable[0]);
                    return false;
                }
                AbstractC20542j.m96936c().mo96939a(f6090c, String.format("onStartJob for %s", strM6906a), new Throwable[0]);
                this.f6092b.put(strM6906a, jobParameters);
                WorkerParameters.C1283a c1283a = new WorkerParameters.C1283a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    c1283a.f5996b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    c1283a.f5995a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    c1283a.f5997c = jobParameters.getNetwork();
                }
                this.f6091a.m98477v(strM6906a, c1283a);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f6091a == null) {
            AbstractC20542j.m96936c().mo96939a(f6090c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strM6906a = m6906a(jobParameters);
        if (TextUtils.isEmpty(strM6906a)) {
            AbstractC20542j.m96936c().mo96940b(f6090c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        AbstractC20542j.m96936c().mo96939a(f6090c, String.format("onStopJob for %s", strM6906a), new Throwable[0]);
        synchronized (this.f6092b) {
            this.f6092b.remove(strM6906a);
        }
        this.f6091a.m98479x(strM6906a);
        return !this.f6091a.m98468m().m98430f(strM6906a);
    }
}
