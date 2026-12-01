package p774z5;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.C1284a;
import androidx.work.R$bool;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import p007a6.C0141b;
import p044c6.C2134e;
import p387i6.AbstractRunnableC14492a;
import p387i6.C14499h;
import p387i6.RunnableC14503l;
import p387i6.RunnableC14504m;
import p431k6.C15244b;
import p431k6.InterfaceC15243a;
import p490n6.C16412h0;
import p614rp.C18248r0;
import p748y5.AbstractC20542j;
import p748y5.AbstractC20551s;
import p748y5.AbstractC20552t;
import p748y5.InterfaceC20545m;

/* JADX INFO: renamed from: z5.i */
/* JADX INFO: loaded from: classes.dex */
public class C21081i extends AbstractC20551s {

    /* JADX INFO: renamed from: j */
    public static final String f102441j = AbstractC20542j.m96938f("WorkManagerImpl");

    /* JADX INFO: renamed from: k */
    public static C21081i f102442k = null;

    /* JADX INFO: renamed from: l */
    public static C21081i f102443l = null;

    /* JADX INFO: renamed from: m */
    public static final Object f102444m = new Object();

    /* JADX INFO: renamed from: a */
    public Context f102445a;

    /* JADX INFO: renamed from: b */
    public C1284a f102446b;

    /* JADX INFO: renamed from: c */
    public WorkDatabase f102447c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15243a f102448d;

    /* JADX INFO: renamed from: e */
    public List<InterfaceC21077e> f102449e;

    /* JADX INFO: renamed from: f */
    public C21076d f102450f;

    /* JADX INFO: renamed from: g */
    public C14499h f102451g;

    /* JADX INFO: renamed from: h */
    public boolean f102452h;

    /* JADX INFO: renamed from: i */
    public BroadcastReceiver.PendingResult f102453i;

    public C21081i(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        AbstractC20542j.m96937e(new AbstractC20542j.a(c1284a.m6827j()));
        List<InterfaceC21077e> listM98464g = m98464g(applicationContext, c1284a, interfaceC15243a);
        m98472q(context, c1284a, interfaceC15243a, workDatabase, listM98464g, new C21076d(context, c1284a, interfaceC15243a, workDatabase, listM98464g));
    }

    /* JADX INFO: renamed from: e */
    public static void m98460e(Context context, C1284a c1284a) {
        synchronized (f102444m) {
            try {
                C21081i c21081i = f102442k;
                if (c21081i != null && f102443l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c21081i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f102443l == null) {
                        f102443l = new C21081i(applicationContext, c1284a, new C15244b(c1284a.m6829l()));
                    }
                    f102442k = f102443l;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public static C21081i m98461j() {
        synchronized (f102444m) {
            try {
                C21081i c21081i = f102442k;
                if (c21081i != null) {
                    return c21081i;
                }
                return f102443l;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static C21081i m98462k(Context context) {
        C21081i c21081iM98461j;
        synchronized (f102444m) {
            try {
                c21081iM98461j = m98461j();
                if (c21081iM98461j == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof C1284a.c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    m98460e(applicationContext, ((C1284a.c) applicationContext).m6832a());
                    c21081iM98461j = m98462k(applicationContext);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c21081iM98461j;
    }

    @Override // p748y5.AbstractC20551s
    /* JADX INFO: renamed from: a */
    public InterfaceC20545m mo96955a(String str) {
        AbstractRunnableC14492a abstractRunnableC14492aM75819d = AbstractRunnableC14492a.m75819d(str, this);
        this.f102448d.mo78890b(abstractRunnableC14492aM75819d);
        return abstractRunnableC14492aM75819d.m75821e();
    }

    @Override // p748y5.AbstractC20551s
    /* JADX INFO: renamed from: b */
    public InterfaceC20545m mo96956b(List<? extends AbstractC20552t> list) {
        if (!list.isEmpty()) {
            return new C21079g(this, list).m98444a();
        }
        C16412h0.m82600a("enqueue needs at least one WorkRequest.");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC20545m m98463f(UUID uuid) {
        AbstractRunnableC14492a abstractRunnableC14492aM75817b = AbstractRunnableC14492a.m75817b(uuid, this);
        this.f102448d.mo78890b(abstractRunnableC14492aM75817b);
        return abstractRunnableC14492aM75817b.m75821e();
    }

    /* JADX INFO: renamed from: g */
    public List<InterfaceC21077e> m98464g(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a) {
        return Arrays.asList(C21078f.m98440a(context, this), new C0141b(context, c1284a, interfaceC15243a, this));
    }

    /* JADX INFO: renamed from: h */
    public Context m98465h() {
        return this.f102445a;
    }

    /* JADX INFO: renamed from: i */
    public C1284a m98466i() {
        return this.f102446b;
    }

    /* JADX INFO: renamed from: l */
    public C14499h m98467l() {
        return this.f102451g;
    }

    /* JADX INFO: renamed from: m */
    public C21076d m98468m() {
        return this.f102450f;
    }

    /* JADX INFO: renamed from: n */
    public List<InterfaceC21077e> m98469n() {
        return this.f102449e;
    }

    /* JADX INFO: renamed from: o */
    public WorkDatabase m98470o() {
        return this.f102447c;
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC15243a m98471p() {
        return this.f102448d;
    }

    /* JADX INFO: renamed from: q */
    public final void m98472q(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, WorkDatabase workDatabase, List<InterfaceC21077e> list, C21076d c21076d) {
        Context applicationContext = context.getApplicationContext();
        this.f102445a = applicationContext;
        this.f102446b = c1284a;
        this.f102448d = interfaceC15243a;
        this.f102447c = workDatabase;
        this.f102449e = list;
        this.f102450f = c21076d;
        this.f102451g = new C14499h(workDatabase);
        this.f102452h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            C18248r0.m88772a("Cannot initialize WorkManager in direct boot mode");
        } else {
            this.f102448d.mo78890b(new ForceStopRunnable(applicationContext, this));
        }
    }

    /* JADX INFO: renamed from: r */
    public void m98473r() {
        synchronized (f102444m) {
            try {
                this.f102452h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f102453i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f102453i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m98474s() {
        C2134e.m9110b(m98465h());
        m98470o().mo6857n().mo74578l();
        C21078f.m98441b(m98466i(), m98470o(), m98469n());
    }

    /* JADX INFO: renamed from: t */
    public void m98475t(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f102444m) {
            try {
                this.f102453i = pendingResult;
                if (this.f102452h) {
                    pendingResult.finish();
                    this.f102453i = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m98476u(String str) {
        m98477v(str, null);
    }

    /* JADX INFO: renamed from: v */
    public void m98477v(String str, WorkerParameters.C1283a c1283a) {
        this.f102448d.mo78890b(new RunnableC14503l(this, str, c1283a));
    }

    /* JADX INFO: renamed from: w */
    public void m98478w(String str) {
        this.f102448d.mo78890b(new RunnableC14504m(this, str, true));
    }

    /* JADX INFO: renamed from: x */
    public void m98479x(String str) {
        this.f102448d.mo78890b(new RunnableC14504m(this, str, false));
    }

    public C21081i(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, boolean z10) {
        this(context, c1284a, interfaceC15243a, WorkDatabase.m6848e(context.getApplicationContext(), interfaceC15243a.mo78891c(), z10));
    }

    public C21081i(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a) {
        this(context, c1284a, interfaceC15243a, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }
}
