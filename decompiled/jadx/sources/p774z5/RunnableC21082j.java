package p774z5;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.C1284a;
import androidx.work.C1285b;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p347g6.InterfaceC13869a;
import p362h6.C14170p;
import p362h6.InterfaceC14156b;
import p362h6.InterfaceC14171q;
import p362h6.InterfaceC14174t;
import p387i6.C14498g;
import p387i6.C14507p;
import p387i6.C14508q;
import p387i6.RunnableC14506o;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20540h;
import p748y5.AbstractC20542j;
import p748y5.C20550r;

/* JADX INFO: renamed from: z5.j */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC21082j implements Runnable {

    /* JADX INFO: renamed from: t */
    public static final String f102454t = AbstractC20542j.m96938f("WorkerWrapper");

    /* JADX INFO: renamed from: a */
    public Context f102455a;

    /* JADX INFO: renamed from: b */
    public String f102456b;

    /* JADX INFO: renamed from: c */
    public List<InterfaceC21077e> f102457c;

    /* JADX INFO: renamed from: d */
    public WorkerParameters.C1283a f102458d;

    /* JADX INFO: renamed from: e */
    public C14170p f102459e;

    /* JADX INFO: renamed from: f */
    public ListenableWorker f102460f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15243a f102461g;

    /* JADX INFO: renamed from: i */
    public C1284a f102463i;

    /* JADX INFO: renamed from: j */
    public InterfaceC13869a f102464j;

    /* JADX INFO: renamed from: k */
    public WorkDatabase f102465k;

    /* JADX INFO: renamed from: l */
    public InterfaceC14171q f102466l;

    /* JADX INFO: renamed from: m */
    public InterfaceC14156b f102467m;

    /* JADX INFO: renamed from: n */
    public InterfaceC14174t f102468n;

    /* JADX INFO: renamed from: o */
    public List<String> f102469o;

    /* JADX INFO: renamed from: p */
    public String f102470p;

    /* JADX INFO: renamed from: s */
    public volatile boolean f102473s;

    /* JADX INFO: renamed from: h */
    public ListenableWorker.AbstractC1281a f102462h = ListenableWorker.AbstractC1281a.m6799a();

    /* JADX INFO: renamed from: q */
    public C14777d<Boolean> f102471q = C14777d.m76606t();

    /* JADX INFO: renamed from: r */
    public InterfaceFutureC16850n<ListenableWorker.AbstractC1281a> f102472r = null;

    /* JADX INFO: renamed from: z5.j$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC16850n f102474a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C14777d f102475b;

        public a(InterfaceFutureC16850n interfaceFutureC16850n, C14777d c14777d) {
            this.f102474a = interfaceFutureC16850n;
            this.f102475b = c14777d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f102474a.get();
                AbstractC20542j.m96936c().mo96939a(RunnableC21082j.f102454t, String.format("Starting work for %s", RunnableC21082j.this.f102459e.f78225c), new Throwable[0]);
                RunnableC21082j runnableC21082j = RunnableC21082j.this;
                runnableC21082j.f102472r = runnableC21082j.f102460f.startWork();
                this.f102475b.mo76598r(RunnableC21082j.this.f102472r);
            } catch (Throwable th2) {
                this.f102475b.mo76597q(th2);
            }
        }
    }

    /* JADX INFO: renamed from: z5.j$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14777d f102477a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f102478b;

        public b(C14777d c14777d, String str) {
            this.f102477a = c14777d;
            this.f102478b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            try {
                try {
                    ListenableWorker.AbstractC1281a abstractC1281a = (ListenableWorker.AbstractC1281a) this.f102477a.get();
                    if (abstractC1281a == null) {
                        AbstractC20542j.m96936c().mo96940b(RunnableC21082j.f102454t, String.format("%s returned a null result. Treating it as a failure.", RunnableC21082j.this.f102459e.f78225c), new Throwable[0]);
                    } else {
                        AbstractC20542j.m96936c().mo96939a(RunnableC21082j.f102454t, String.format("%s returned a %s result.", RunnableC21082j.this.f102459e.f78225c, abstractC1281a), new Throwable[0]);
                        RunnableC21082j.this.f102462h = abstractC1281a;
                    }
                    RunnableC21082j.this.m98485f();
                } catch (InterruptedException e10) {
                    e = e10;
                    AbstractC20542j.m96936c().mo96940b(RunnableC21082j.f102454t, String.format("%s failed because it threw an exception/error", this.f102478b), e);
                    RunnableC21082j.this.m98485f();
                } catch (CancellationException e11) {
                    AbstractC20542j.m96936c().mo96941d(RunnableC21082j.f102454t, String.format("%s was cancelled", this.f102478b), e11);
                    RunnableC21082j.this.m98485f();
                } catch (ExecutionException e12) {
                    e = e12;
                    AbstractC20542j.m96936c().mo96940b(RunnableC21082j.f102454t, String.format("%s failed because it threw an exception/error", this.f102478b), e);
                    RunnableC21082j.this.m98485f();
                }
            } catch (Throwable th2) {
                RunnableC21082j.this.m98485f();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: z5.j$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public Context f102480a;

        /* JADX INFO: renamed from: b */
        public ListenableWorker f102481b;

        /* JADX INFO: renamed from: c */
        public InterfaceC13869a f102482c;

        /* JADX INFO: renamed from: d */
        public InterfaceC15243a f102483d;

        /* JADX INFO: renamed from: e */
        public C1284a f102484e;

        /* JADX INFO: renamed from: f */
        public WorkDatabase f102485f;

        /* JADX INFO: renamed from: g */
        public String f102486g;

        /* JADX INFO: renamed from: h */
        public List<InterfaceC21077e> f102487h;

        /* JADX INFO: renamed from: i */
        public WorkerParameters.C1283a f102488i = new WorkerParameters.C1283a();

        public c(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, InterfaceC13869a interfaceC13869a, WorkDatabase workDatabase, String str) {
            this.f102480a = context.getApplicationContext();
            this.f102483d = interfaceC15243a;
            this.f102482c = interfaceC13869a;
            this.f102484e = c1284a;
            this.f102485f = workDatabase;
            this.f102486g = str;
        }

        /* JADX INFO: renamed from: a */
        public RunnableC21082j m98495a() {
            return new RunnableC21082j(this);
        }

        /* JADX INFO: renamed from: b */
        public c m98496b(WorkerParameters.C1283a c1283a) {
            if (c1283a != null) {
                this.f102488i = c1283a;
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m98497c(List<InterfaceC21077e> list) {
            this.f102487h = list;
            return this;
        }
    }

    public RunnableC21082j(c cVar) {
        this.f102455a = cVar.f102480a;
        this.f102461g = cVar.f102483d;
        this.f102464j = cVar.f102482c;
        this.f102456b = cVar.f102486g;
        this.f102457c = cVar.f102487h;
        this.f102458d = cVar.f102488i;
        this.f102460f = cVar.f102481b;
        this.f102463i = cVar.f102484e;
        WorkDatabase workDatabase = cVar.f102485f;
        this.f102465k = workDatabase;
        this.f102466l = workDatabase.mo6857n();
        this.f102467m = this.f102465k.mo6852f();
        this.f102468n = this.f102465k.mo6858o();
    }

    /* JADX INFO: renamed from: a */
    public final String m98480a(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f102456b);
        sb2.append(", tags={ ");
        boolean z10 = true;
        for (String str : list) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n<Boolean> m98481b() {
        return this.f102471q;
    }

    /* JADX INFO: renamed from: c */
    public final void m98482c(ListenableWorker.AbstractC1281a abstractC1281a) {
        if (abstractC1281a instanceof ListenableWorker.AbstractC1281a.c) {
            AbstractC20542j.m96936c().mo96941d(f102454t, String.format("Worker result SUCCESS for %s", this.f102470p), new Throwable[0]);
            if (this.f102459e.m74564d()) {
                m98487h();
                return;
            } else {
                m98492m();
                return;
            }
        }
        if (abstractC1281a instanceof ListenableWorker.AbstractC1281a.b) {
            AbstractC20542j.m96936c().mo96941d(f102454t, String.format("Worker result RETRY for %s", this.f102470p), new Throwable[0]);
            m98486g();
            return;
        }
        AbstractC20542j.m96936c().mo96941d(f102454t, String.format("Worker result FAILURE for %s", this.f102470p), new Throwable[0]);
        if (this.f102459e.m74564d()) {
            m98487h();
        } else {
            m98491l();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m98483d() {
        boolean zIsDone;
        this.f102473s = true;
        m98493n();
        InterfaceFutureC16850n<ListenableWorker.AbstractC1281a> interfaceFutureC16850n = this.f102472r;
        if (interfaceFutureC16850n != null) {
            zIsDone = interfaceFutureC16850n.isDone();
            this.f102472r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f102460f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.stop();
        } else {
            AbstractC20542j.m96936c().mo96939a(f102454t, String.format("WorkSpec %s is already done. Not interrupting.", this.f102459e), new Throwable[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m98484e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f102466l.mo74573g(str2) != C20550r.a.CANCELLED) {
                this.f102466l.mo74568b(C20550r.a.FAILED, str2);
            }
            linkedList.addAll(this.f102467m.mo74542b(str2));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m98485f() {
        if (!m98493n()) {
            this.f102465k.beginTransaction();
            try {
                C20550r.a aVarMo74573g = this.f102466l.mo74573g(this.f102456b);
                this.f102465k.mo6856m().mo74557a(this.f102456b);
                if (aVarMo74573g == null) {
                    m98488i(false);
                } else if (aVarMo74573g == C20550r.a.RUNNING) {
                    m98482c(this.f102462h);
                } else if (!aVarMo74573g.m96952a()) {
                    m98486g();
                }
                this.f102465k.setTransactionSuccessful();
                this.f102465k.endTransaction();
            } catch (Throwable th2) {
                this.f102465k.endTransaction();
                throw th2;
            }
        }
        List<InterfaceC21077e> list = this.f102457c;
        if (list != null) {
            Iterator<InterfaceC21077e> it = list.iterator();
            while (it.hasNext()) {
                it.next().mo705a(this.f102456b);
            }
            C21078f.m98441b(this.f102463i, this.f102465k, this.f102457c);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m98486g() {
        this.f102465k.beginTransaction();
        try {
            this.f102466l.mo74568b(C20550r.a.ENQUEUED, this.f102456b);
            this.f102466l.mo74587u(this.f102456b, System.currentTimeMillis());
            this.f102466l.mo74579m(this.f102456b, -1L);
            this.f102465k.setTransactionSuccessful();
        } finally {
            this.f102465k.endTransaction();
            m98488i(true);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m98487h() {
        this.f102465k.beginTransaction();
        try {
            this.f102466l.mo74587u(this.f102456b, System.currentTimeMillis());
            this.f102466l.mo74568b(C20550r.a.ENQUEUED, this.f102456b);
            this.f102466l.mo74585s(this.f102456b);
            this.f102466l.mo74579m(this.f102456b, -1L);
            this.f102465k.setTransactionSuccessful();
        } finally {
            this.f102465k.endTransaction();
            m98488i(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m98488i(boolean z10) {
        ListenableWorker listenableWorker;
        this.f102465k.beginTransaction();
        try {
            if (!this.f102465k.mo6857n().mo74584r()) {
                C14498g.m75839a(this.f102455a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f102466l.mo74568b(C20550r.a.ENQUEUED, this.f102456b);
                this.f102466l.mo74579m(this.f102456b, -1L);
            }
            if (this.f102459e != null && (listenableWorker = this.f102460f) != null && listenableWorker.isRunInForeground()) {
                this.f102464j.mo73605b(this.f102456b);
            }
            this.f102465k.setTransactionSuccessful();
            this.f102465k.endTransaction();
            this.f102471q.mo76596p(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            this.f102465k.endTransaction();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m98489j() {
        C20550r.a aVarMo74573g = this.f102466l.mo74573g(this.f102456b);
        if (aVarMo74573g == C20550r.a.RUNNING) {
            AbstractC20542j.m96936c().mo96939a(f102454t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f102456b), new Throwable[0]);
            m98488i(true);
        } else {
            AbstractC20542j.m96936c().mo96939a(f102454t, String.format("Status for %s is %s; not doing any work", this.f102456b, aVarMo74573g), new Throwable[0]);
            m98488i(false);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m98490k() {
        C1285b c1285bMo6794b;
        if (m98493n()) {
            return;
        }
        this.f102465k.beginTransaction();
        try {
            C14170p c14170pMo74574h = this.f102466l.mo74574h(this.f102456b);
            this.f102459e = c14170pMo74574h;
            if (c14170pMo74574h == null) {
                AbstractC20542j.m96936c().mo96940b(f102454t, String.format("Didn't find WorkSpec for id %s", this.f102456b), new Throwable[0]);
                m98488i(false);
                this.f102465k.setTransactionSuccessful();
                this.f102465k.endTransaction();
                return;
            }
            if (c14170pMo74574h.f78224b != C20550r.a.ENQUEUED) {
                m98489j();
                this.f102465k.setTransactionSuccessful();
                AbstractC20542j.m96936c().mo96939a(f102454t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f102459e.f78225c), new Throwable[0]);
                this.f102465k.endTransaction();
                return;
            }
            if (c14170pMo74574h.m74564d() || this.f102459e.m74563c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C14170p c14170p = this.f102459e;
                if (c14170p.f78236n != 0 && jCurrentTimeMillis < c14170p.m74561a()) {
                    AbstractC20542j.m96936c().mo96939a(f102454t, String.format("Delaying execution for %s because it is being executed before schedule.", this.f102459e.f78225c), new Throwable[0]);
                    m98488i(true);
                    this.f102465k.setTransactionSuccessful();
                    this.f102465k.endTransaction();
                    return;
                }
            }
            this.f102465k.setTransactionSuccessful();
            this.f102465k.endTransaction();
            if (this.f102459e.m74564d()) {
                c1285bMo6794b = this.f102459e.f78227e;
            } else {
                AbstractC20540h abstractC20540hM96935b = this.f102463i.m6823f().m96935b(this.f102459e.f78226d);
                if (abstractC20540hM96935b == null) {
                    AbstractC20542j.m96936c().mo96940b(f102454t, String.format("Could not create Input Merger %s", this.f102459e.f78226d), new Throwable[0]);
                    m98491l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f102459e.f78227e);
                    arrayList.addAll(this.f102466l.mo74576j(this.f102456b));
                    c1285bMo6794b = abstractC20540hM96935b.mo6794b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f102456b), c1285bMo6794b, this.f102469o, this.f102458d, this.f102459e.f78233k, this.f102463i.m6822e(), this.f102461g, this.f102463i.m6830m(), new C14508q(this.f102465k, this.f102461g), new C14507p(this.f102465k, this.f102464j, this.f102461g));
            if (this.f102460f == null) {
                this.f102460f = this.f102463i.m6830m().m96967b(this.f102455a, this.f102459e.f78225c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f102460f;
            if (listenableWorker == null) {
                AbstractC20542j.m96936c().mo96940b(f102454t, String.format("Could not create Worker %s", this.f102459e.f78225c), new Throwable[0]);
                m98491l();
                return;
            }
            if (listenableWorker.isUsed()) {
                AbstractC20542j.m96936c().mo96940b(f102454t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f102459e.f78225c), new Throwable[0]);
                m98491l();
                return;
            }
            this.f102460f.setUsed();
            if (!m98494o()) {
                m98489j();
                return;
            }
            if (m98493n()) {
                return;
            }
            C14777d c14777dM76606t = C14777d.m76606t();
            RunnableC14506o runnableC14506o = new RunnableC14506o(this.f102455a, this.f102459e, this.f102460f, workerParameters.m6807b(), this.f102461g);
            this.f102461g.mo78889a().execute(runnableC14506o);
            InterfaceFutureC16850n<Void> interfaceFutureC16850nM75850a = runnableC14506o.m75850a();
            interfaceFutureC16850nM75850a.mo245e(new a(interfaceFutureC16850nM75850a, c14777dM76606t), this.f102461g.mo78889a());
            c14777dM76606t.mo245e(new b(c14777dM76606t, this.f102470p), this.f102461g.mo78891c());
        } catch (Throwable th2) {
            this.f102465k.endTransaction();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m98491l() {
        this.f102465k.beginTransaction();
        try {
            m98484e(this.f102456b);
            this.f102466l.mo74582p(this.f102456b, ((ListenableWorker.AbstractC1281a.a) this.f102462h).m6803e());
            this.f102465k.setTransactionSuccessful();
        } finally {
            this.f102465k.endTransaction();
            m98488i(false);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m98492m() {
        this.f102465k.beginTransaction();
        try {
            this.f102466l.mo74568b(C20550r.a.SUCCEEDED, this.f102456b);
            this.f102466l.mo74582p(this.f102456b, ((ListenableWorker.AbstractC1281a.c) this.f102462h).m6804e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f102467m.mo74542b(this.f102456b)) {
                if (this.f102466l.mo74573g(str) == C20550r.a.BLOCKED && this.f102467m.mo74543c(str)) {
                    AbstractC20542j.m96936c().mo96941d(f102454t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f102466l.mo74568b(C20550r.a.ENQUEUED, str);
                    this.f102466l.mo74587u(str, jCurrentTimeMillis);
                }
            }
            this.f102465k.setTransactionSuccessful();
        } finally {
            this.f102465k.endTransaction();
            m98488i(false);
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m98493n() {
        if (!this.f102473s) {
            return false;
        }
        AbstractC20542j.m96936c().mo96939a(f102454t, String.format("Work interrupted for %s", this.f102470p), new Throwable[0]);
        C20550r.a aVarMo74573g = this.f102466l.mo74573g(this.f102456b);
        if (aVarMo74573g == null) {
            m98488i(false);
        } else {
            m98488i(!aVarMo74573g.m96952a());
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m98494o() {
        boolean z10;
        this.f102465k.beginTransaction();
        try {
            if (this.f102466l.mo74573g(this.f102456b) == C20550r.a.ENQUEUED) {
                this.f102466l.mo74568b(C20550r.a.RUNNING, this.f102456b);
                this.f102466l.mo74586t(this.f102456b);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f102465k.setTransactionSuccessful();
            return z10;
        } finally {
            this.f102465k.endTransaction();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List<String> listMo74589a = this.f102468n.mo74589a(this.f102456b);
        this.f102469o = listMo74589a;
        this.f102470p = m98480a(listMo74589a);
        m98490k();
    }
}
