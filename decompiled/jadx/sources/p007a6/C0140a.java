package p007a6;

import java.util.HashMap;
import java.util.Map;
import p362h6.C14170p;
import p748y5.AbstractC20542j;
import p748y5.InterfaceC20548p;

/* JADX INFO: renamed from: a6.a */
/* JADX INFO: loaded from: classes.dex */
public class C0140a {

    /* JADX INFO: renamed from: d */
    public static final String f565d = AbstractC20542j.m96938f("DelayedWorkTracker");

    /* JADX INFO: renamed from: a */
    public final C0141b f566a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20548p f567b;

    /* JADX INFO: renamed from: c */
    public final Map<String, Runnable> f568c = new HashMap();

    /* JADX INFO: renamed from: a6.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14170p f569a;

        public a(C14170p c14170p) {
            this.f569a = c14170p;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20542j.m96936c().mo96939a(C0140a.f565d, String.format("Scheduling work %s", this.f569a.f78223a), new Throwable[0]);
            C0140a.this.f566a.mo710f(this.f569a);
        }
    }

    public C0140a(C0141b c0141b, InterfaceC20548p interfaceC20548p) {
        this.f566a = c0141b;
        this.f567b = interfaceC20548p;
    }

    /* JADX INFO: renamed from: a */
    public void m703a(C14170p c14170p) {
        Runnable runnableRemove = this.f568c.remove(c14170p.f78223a);
        if (runnableRemove != null) {
            this.f567b.mo96950a(runnableRemove);
        }
        a aVar = new a(c14170p);
        this.f568c.put(c14170p.f78223a, aVar);
        this.f567b.mo96951b(c14170p.m74561a() - System.currentTimeMillis(), aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m704b(String str) {
        Runnable runnableRemove = this.f568c.remove(str);
        if (runnableRemove != null) {
            this.f567b.mo96950a(runnableRemove);
        }
    }
}
