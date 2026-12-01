package p007a6;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.C1284a;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p276d6.C13019d;
import p276d6.InterfaceC13018c;
import p362h6.C14170p;
import p387i6.C14501j;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;
import p748y5.C20550r;
import p774z5.C21081i;
import p774z5.InterfaceC21074b;
import p774z5.InterfaceC21077e;

/* JADX INFO: renamed from: a6.b */
/* JADX INFO: loaded from: classes.dex */
public class C0141b implements InterfaceC21077e, InterfaceC13018c, InterfaceC21074b {

    /* JADX INFO: renamed from: i */
    public static final String f571i = AbstractC20542j.m96938f("GreedyScheduler");

    /* JADX INFO: renamed from: a */
    public final Context f572a;

    /* JADX INFO: renamed from: b */
    public final C21081i f573b;

    /* JADX INFO: renamed from: c */
    public final C13019d f574c;

    /* JADX INFO: renamed from: e */
    public C0140a f576e;

    /* JADX INFO: renamed from: f */
    public boolean f577f;

    /* JADX INFO: renamed from: h */
    public Boolean f579h;

    /* JADX INFO: renamed from: d */
    public final Set<C14170p> f575d = new HashSet();

    /* JADX INFO: renamed from: g */
    public final Object f578g = new Object();

    public C0141b(Context context, C1284a c1284a, InterfaceC15243a interfaceC15243a, C21081i c21081i) {
        this.f572a = context;
        this.f573b = c21081i;
        this.f574c = new C13019d(context, interfaceC15243a, this);
        this.f576e = new C0140a(this, c1284a.m6828k());
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: a */
    public void mo705a(String str) {
        if (this.f579h == null) {
            m711g();
        }
        if (!this.f579h.booleanValue()) {
            AbstractC20542j.m96936c().mo96941d(f571i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        m712h();
        AbstractC20542j.m96936c().mo96939a(f571i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        C0140a c0140a = this.f576e;
        if (c0140a != null) {
            c0140a.m704b(str);
        }
        this.f573b.m98479x(str);
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: b */
    public void mo706b(List<String> list) {
        for (String str : list) {
            AbstractC20542j.m96936c().mo96939a(f571i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f573b.m98479x(str);
        }
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: c */
    public boolean mo707c() {
        return false;
    }

    @Override // p774z5.InterfaceC21074b
    /* JADX INFO: renamed from: d */
    public void mo708d(String str, boolean z10) {
        m713i(str);
    }

    @Override // p276d6.InterfaceC13018c
    /* JADX INFO: renamed from: e */
    public void mo709e(List<String> list) {
        for (String str : list) {
            AbstractC20542j.m96936c().mo96939a(f571i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f573b.m98476u(str);
        }
    }

    @Override // p774z5.InterfaceC21077e
    /* JADX INFO: renamed from: f */
    public void mo710f(C14170p... c14170pArr) {
        if (this.f579h == null) {
            m711g();
        }
        if (!this.f579h.booleanValue()) {
            AbstractC20542j.m96936c().mo96941d(f571i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        m712h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C14170p c14170p : c14170pArr) {
            long jM74561a = c14170p.m74561a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c14170p.f78224b == C20550r.a.ENQUEUED) {
                if (jCurrentTimeMillis < jM74561a) {
                    C0140a c0140a = this.f576e;
                    if (c0140a != null) {
                        c0140a.m703a(c14170p);
                    }
                } else if (!c14170p.m74562b()) {
                    AbstractC20542j.m96936c().mo96939a(f571i, String.format("Starting work for %s", c14170p.f78223a), new Throwable[0]);
                    this.f573b.m98476u(c14170p.f78223a);
                } else if (c14170p.f78232j.m96912h()) {
                    AbstractC20542j.m96936c().mo96939a(f571i, String.format("Ignoring WorkSpec %s, Requires device idle.", c14170p), new Throwable[0]);
                } else if (c14170p.f78232j.m96909e()) {
                    AbstractC20542j.m96936c().mo96939a(f571i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", c14170p), new Throwable[0]);
                } else {
                    hashSet.add(c14170p);
                    hashSet2.add(c14170p.f78223a);
                }
            }
        }
        synchronized (this.f578g) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC20542j.m96936c().mo96939a(f571i, String.format("Starting tracking for [%s]", TextUtils.join(SystemInfoUtil.COMMA, hashSet2)), new Throwable[0]);
                    this.f575d.addAll(hashSet);
                    this.f574c.m70163d(this.f575d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m711g() {
        this.f579h = Boolean.valueOf(C14501j.m75845b(this.f572a, this.f573b.m98466i()));
    }

    /* JADX INFO: renamed from: h */
    public final void m712h() {
        if (this.f577f) {
            return;
        }
        this.f573b.m98468m().m98429c(this);
        this.f577f = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m713i(String str) {
        synchronized (this.f578g) {
            try {
                for (C14170p c14170p : this.f575d) {
                    if (c14170p.f78223a.equals(str)) {
                        AbstractC20542j.m96936c().mo96939a(f571i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f575d.remove(c14170p);
                        this.f574c.m70163d(this.f575d);
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
