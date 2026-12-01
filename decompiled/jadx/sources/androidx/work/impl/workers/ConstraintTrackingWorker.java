package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Collections;
import java.util.List;
import p276d6.C13019d;
import p276d6.InterfaceC13018c;
import p362h6.C14170p;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20542j;
import p774z5.C21081i;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements InterfaceC13018c {

    /* JADX INFO: renamed from: k */
    public static final String f6129k = AbstractC20542j.m96938f("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: f */
    public WorkerParameters f6130f;

    /* JADX INFO: renamed from: g */
    public final Object f6131g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f6132h;

    /* JADX INFO: renamed from: i */
    public C14777d<ListenableWorker.AbstractC1281a> f6133i;

    /* JADX INFO: renamed from: j */
    public ListenableWorker f6134j;

    /* JADX INFO: renamed from: androidx.work.impl.workers.ConstraintTrackingWorker$a */
    public class RunnableC1299a implements Runnable {
        public RunnableC1299a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.m6933f();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.workers.ConstraintTrackingWorker$b */
    public class RunnableC1300b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC16850n f6136a;

        public RunnableC1300b(InterfaceFutureC16850n interfaceFutureC16850n) {
            this.f6136a = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f6131g) {
                try {
                    boolean z10 = ConstraintTrackingWorker.this.f6132h;
                    ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
                    if (z10) {
                        constraintTrackingWorker.m6932d();
                    } else {
                        constraintTrackingWorker.f6133i.mo76598r(this.f6136a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f6130f = workerParameters;
        this.f6131g = new Object();
        this.f6132h = false;
        this.f6133i = C14777d.m76606t();
    }

    /* JADX INFO: renamed from: a */
    public WorkDatabase m6930a() {
        return C21081i.m98462k(getApplicationContext()).m98470o();
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: b */
    public void mo706b(List<String> list) {
        AbstractC20542j.m96936c().mo96939a(f6129k, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f6131g) {
            this.f6132h = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m6931c() {
        this.f6133i.mo76596p(ListenableWorker.AbstractC1281a.m6799a());
    }

    /* JADX INFO: renamed from: d */
    public void m6932d() {
        this.f6133i.mo76596p(ListenableWorker.AbstractC1281a.m6800b());
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: e */
    public void mo709e(List<String> list) {
    }

    /* JADX INFO: renamed from: f */
    public void m6933f() {
        String strM6842i = getInputData().m6842i("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strM6842i)) {
            AbstractC20542j.m96936c().mo96940b(f6129k, "No worker to delegate to.", new Throwable[0]);
            m6931c();
            return;
        }
        ListenableWorker listenableWorkerM96967b = getWorkerFactory().m96967b(getApplicationContext(), strM6842i, this.f6130f);
        this.f6134j = listenableWorkerM96967b;
        if (listenableWorkerM96967b == null) {
            AbstractC20542j.m96936c().mo96939a(f6129k, "No worker to delegate to.", new Throwable[0]);
            m6931c();
            return;
        }
        C14170p c14170pMo74574h = m6930a().mo6857n().mo74574h(getId().toString());
        if (c14170pMo74574h == null) {
            m6931c();
            return;
        }
        C13019d c13019d = new C13019d(getApplicationContext(), getTaskExecutor(), this);
        c13019d.m70163d(Collections.singletonList(c14170pMo74574h));
        if (!c13019d.m70162c(getId().toString())) {
            AbstractC20542j.m96936c().mo96939a(f6129k, String.format("Constraints not met for delegate %s. Requesting retry.", strM6842i), new Throwable[0]);
            m6932d();
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f6129k, String.format("Constraints met for delegate %s", strM6842i), new Throwable[0]);
        try {
            InterfaceFutureC16850n<ListenableWorker.AbstractC1281a> interfaceFutureC16850nStartWork = this.f6134j.startWork();
            interfaceFutureC16850nStartWork.mo245e(new RunnableC1300b(interfaceFutureC16850nStartWork), getBackgroundExecutor());
        } catch (Throwable th2) {
            AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
            String str = f6129k;
            abstractC20542jM96936c.mo96939a(str, String.format("Delegated worker %s threw exception in startWork.", strM6842i), th2);
            synchronized (this.f6131g) {
                try {
                    if (this.f6132h) {
                        AbstractC20542j.m96936c().mo96939a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        m6932d();
                    } else {
                        m6931c();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // androidx.work.ListenableWorker
    public InterfaceC15243a getTaskExecutor() {
        return C21081i.m98462k(getApplicationContext()).m98471p();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f6134j;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f6134j;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f6134j.stop();
    }

    @Override // androidx.work.ListenableWorker
    public InterfaceFutureC16850n<ListenableWorker.AbstractC1281a> startWork() {
        getBackgroundExecutor().execute(new RunnableC1299a());
        return this.f6133i;
    }
}
