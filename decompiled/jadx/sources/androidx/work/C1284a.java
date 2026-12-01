package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p748y5.AbstractC20541i;
import p748y5.AbstractC20553u;
import p748y5.InterfaceC20539g;
import p748y5.InterfaceC20548p;
import p774z5.C21073a;

/* JADX INFO: renamed from: androidx.work.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1284a {

    /* JADX INFO: renamed from: a */
    public final Executor f5998a;

    /* JADX INFO: renamed from: b */
    public final Executor f5999b;

    /* JADX INFO: renamed from: c */
    public final AbstractC20553u f6000c;

    /* JADX INFO: renamed from: d */
    public final AbstractC20541i f6001d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20548p f6002e;

    /* JADX INFO: renamed from: f */
    public final String f6003f;

    /* JADX INFO: renamed from: g */
    public final int f6004g;

    /* JADX INFO: renamed from: h */
    public final int f6005h;

    /* JADX INFO: renamed from: i */
    public final int f6006i;

    /* JADX INFO: renamed from: j */
    public final int f6007j;

    /* JADX INFO: renamed from: k */
    public final boolean f6008k;

    /* JADX INFO: renamed from: androidx.work.a$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f6009a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f6010b;

        public a(boolean z10) {
            this.f6010b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f6010b ? "WM.task-" : "androidx.work-") + this.f6009a.incrementAndGet());
        }
    }

    /* JADX INFO: renamed from: androidx.work.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Executor f6012a;

        /* JADX INFO: renamed from: b */
        public AbstractC20553u f6013b;

        /* JADX INFO: renamed from: c */
        public AbstractC20541i f6014c;

        /* JADX INFO: renamed from: d */
        public Executor f6015d;

        /* JADX INFO: renamed from: e */
        public InterfaceC20548p f6016e;

        /* JADX INFO: renamed from: f */
        public String f6017f;

        /* JADX INFO: renamed from: g */
        public int f6018g = 4;

        /* JADX INFO: renamed from: h */
        public int f6019h = 0;

        /* JADX INFO: renamed from: i */
        public int f6020i = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: j */
        public int f6021j = 20;

        /* JADX INFO: renamed from: a */
        public C1284a m6831a() {
            return new C1284a(this);
        }
    }

    /* JADX INFO: renamed from: androidx.work.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        C1284a m6832a();
    }

    public C1284a(b bVar) {
        Executor executor = bVar.f6012a;
        if (executor == null) {
            this.f5998a = m6818a(false);
        } else {
            this.f5998a = executor;
        }
        Executor executor2 = bVar.f6015d;
        if (executor2 == null) {
            this.f6008k = true;
            this.f5999b = m6818a(true);
        } else {
            this.f6008k = false;
            this.f5999b = executor2;
        }
        AbstractC20553u abstractC20553u = bVar.f6013b;
        if (abstractC20553u == null) {
            this.f6000c = AbstractC20553u.m96965c();
        } else {
            this.f6000c = abstractC20553u;
        }
        AbstractC20541i abstractC20541i = bVar.f6014c;
        if (abstractC20541i == null) {
            this.f6001d = AbstractC20541i.m96933c();
        } else {
            this.f6001d = abstractC20541i;
        }
        InterfaceC20548p interfaceC20548p = bVar.f6016e;
        if (interfaceC20548p == null) {
            this.f6002e = new C21073a();
        } else {
            this.f6002e = interfaceC20548p;
        }
        this.f6004g = bVar.f6018g;
        this.f6005h = bVar.f6019h;
        this.f6006i = bVar.f6020i;
        this.f6007j = bVar.f6021j;
        this.f6003f = bVar.f6017f;
    }

    /* JADX INFO: renamed from: a */
    public final Executor m6818a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), m6819b(z10));
    }

    /* JADX INFO: renamed from: b */
    public final ThreadFactory m6819b(boolean z10) {
        return new a(z10);
    }

    /* JADX INFO: renamed from: c */
    public String m6820c() {
        return this.f6003f;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC20539g m6821d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Executor m6822e() {
        return this.f5998a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC20541i m6823f() {
        return this.f6001d;
    }

    /* JADX INFO: renamed from: g */
    public int m6824g() {
        return this.f6006i;
    }

    /* JADX INFO: renamed from: h */
    public int m6825h() {
        return this.f6007j;
    }

    /* JADX INFO: renamed from: i */
    public int m6826i() {
        return this.f6005h;
    }

    /* JADX INFO: renamed from: j */
    public int m6827j() {
        return this.f6004g;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC20548p m6828k() {
        return this.f6002e;
    }

    /* JADX INFO: renamed from: l */
    public Executor m6829l() {
        return this.f5999b;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC20553u m6830m() {
        return this.f6000c;
    }
}
