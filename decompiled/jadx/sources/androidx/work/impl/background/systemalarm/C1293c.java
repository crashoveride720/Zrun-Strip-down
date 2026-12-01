package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import java.util.Collections;
import java.util.List;
import p276d6.C13019d;
import p276d6.InterfaceC13018c;
import p362h6.C14170p;
import p387i6.C14505n;
import p387i6.C14509r;
import p748y5.AbstractC20542j;
import p774z5.InterfaceC21074b;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.c */
/* JADX INFO: loaded from: classes.dex */
public class C1293c implements InterfaceC13018c, InterfaceC21074b, C14509r.b {

    /* JADX INFO: renamed from: j */
    public static final String f6064j = AbstractC20542j.m96938f("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a */
    public final Context f6065a;

    /* JADX INFO: renamed from: b */
    public final int f6066b;

    /* JADX INFO: renamed from: c */
    public final String f6067c;

    /* JADX INFO: renamed from: d */
    public final C1294d f6068d;

    /* JADX INFO: renamed from: e */
    public final C13019d f6069e;

    /* JADX INFO: renamed from: h */
    public PowerManager.WakeLock f6072h;

    /* JADX INFO: renamed from: i */
    public boolean f6073i = false;

    /* JADX INFO: renamed from: g */
    public int f6071g = 0;

    /* JADX INFO: renamed from: f */
    public final Object f6070f = new Object();

    public C1293c(Context context, int i10, String str, C1294d c1294d) {
        this.f6065a = context;
        this.f6066b = i10;
        this.f6068d = c1294d;
        this.f6067c = str;
        this.f6069e = new C13019d(context, c1294d.m6898f(), this);
    }

    @Override // p387i6.C14509r.b
    /* JADX INFO: renamed from: a */
    public void mo6890a(String str) {
        AbstractC20542j.m96936c().mo96939a(f6064j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        m6893g();
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: b */
    public void mo706b(List<String> list) {
        m6893g();
    }

    /* JADX INFO: renamed from: c */
    public final void m6891c() {
        synchronized (this.f6070f) {
            try {
                this.f6069e.m70164e();
                this.f6068d.m6900h().m75855c(this.f6067c);
                PowerManager.WakeLock wakeLock = this.f6072h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    AbstractC20542j.m96936c().mo96939a(f6064j, String.format("Releasing wakelock %s for WorkSpec %s", this.f6072h, this.f6067c), new Throwable[0]);
                    this.f6072h.release();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        AbstractC20542j.m96936c().mo96939a(f6064j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        m6891c();
        if (z10) {
            Intent intentM6878e = C1291a.m6878e(this.f6065a, this.f6067c);
            C1294d c1294d = this.f6068d;
            c1294d.m6903k(new C1294d.b(c1294d, intentM6878e, this.f6066b));
        }
        if (this.f6073i) {
            Intent intentM6875a = C1291a.m6875a(this.f6065a);
            C1294d c1294d2 = this.f6068d;
            c1294d2.m6903k(new C1294d.b(c1294d2, intentM6875a, this.f6066b));
        }
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: e */
    public void mo709e(List<String> list) {
        if (list.contains(this.f6067c)) {
            synchronized (this.f6070f) {
                try {
                    if (this.f6071g == 0) {
                        this.f6071g = 1;
                        AbstractC20542j.m96936c().mo96939a(f6064j, String.format("onAllConstraintsMet for %s", this.f6067c), new Throwable[0]);
                        if (this.f6068d.m6897e().m98434j(this.f6067c)) {
                            this.f6068d.m6900h().m75854b(this.f6067c, 600000L, this);
                        } else {
                            m6891c();
                        }
                    } else {
                        AbstractC20542j.m96936c().mo96939a(f6064j, String.format("Already started work for %s", this.f6067c), new Throwable[0]);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m6892f() {
        this.f6072h = C14505n.m75849b(this.f6065a, String.format("%s (%s)", this.f6067c, Integer.valueOf(this.f6066b)));
        AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
        String str = f6064j;
        abstractC20542jM96936c.mo96939a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f6072h, this.f6067c), new Throwable[0]);
        this.f6072h.acquire();
        C14170p c14170pMo74574h = this.f6068d.m6899g().m98470o().mo6857n().mo74574h(this.f6067c);
        if (c14170pMo74574h == null) {
            m6893g();
            return;
        }
        boolean zM74562b = c14170pMo74574h.m74562b();
        this.f6073i = zM74562b;
        if (zM74562b) {
            this.f6069e.m70163d(Collections.singletonList(c14170pMo74574h));
        } else {
            AbstractC20542j.m96936c().mo96939a(str, String.format("No constraints for %s", this.f6067c), new Throwable[0]);
            mo709e(Collections.singletonList(this.f6067c));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6893g() {
        synchronized (this.f6070f) {
            try {
                if (this.f6071g < 2) {
                    this.f6071g = 2;
                    AbstractC20542j abstractC20542jM96936c = AbstractC20542j.m96936c();
                    String str = f6064j;
                    abstractC20542jM96936c.mo96939a(str, String.format("Stopping work for WorkSpec %s", this.f6067c), new Throwable[0]);
                    Intent intentM6879f = C1291a.m6879f(this.f6065a, this.f6067c);
                    C1294d c1294d = this.f6068d;
                    c1294d.m6903k(new C1294d.b(c1294d, intentM6879f, this.f6066b));
                    if (this.f6068d.m6897e().m98431g(this.f6067c)) {
                        AbstractC20542j.m96936c().mo96939a(str, String.format("WorkSpec %s needs to be rescheduled", this.f6067c), new Throwable[0]);
                        Intent intentM6878e = C1291a.m6878e(this.f6065a, this.f6067c);
                        C1294d c1294d2 = this.f6068d;
                        c1294d2.m6903k(new C1294d.b(c1294d2, intentM6878e, this.f6066b));
                    } else {
                        AbstractC20542j.m96936c().mo96939a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f6067c), new Throwable[0]);
                    }
                } else {
                    AbstractC20542j.m96936c().mo96939a(f6064j, String.format("Already stopped work for %s", this.f6067c), new Throwable[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
