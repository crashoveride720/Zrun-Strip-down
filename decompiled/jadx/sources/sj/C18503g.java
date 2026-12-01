package sj;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashSet;
import kotlin.jvm.internal.C15526s;
import p583qj.C17709h;
import p583qj.C17710i;
import p583qj.C17712k;
import p614rp.C18229i;
import p687vo.C19614g0;
import p739xn.C20221e0;
import tj.C18894c;
import tj.C18897f;

/* JADX INFO: renamed from: sj.g */
/* JADX INFO: loaded from: classes3.dex */
public class C18503g {

    /* JADX INFO: renamed from: a */
    public final boolean f94220a;

    /* JADX INFO: renamed from: b */
    public final String f94221b;

    /* JADX INFO: renamed from: c */
    public final Runnable f94222c;

    /* JADX INFO: renamed from: d */
    public volatile int f94223d;

    /* JADX INFO: renamed from: e */
    public final HashSet<String> f94224e;

    public C18503g(boolean z10, String str, String str2, Runnable runnable) {
        str.getClass();
        str2.getClass();
        this.f94220a = z10;
        this.f94221b = str;
        this.f94222c = runnable;
        this.f94224e = new HashSet<>();
        for (String str3 : C19614g0.m93879P0(str2, new String[]{SystemInfoUtil.COMMA}, false, 0, 6, null)) {
            if (!C19614g0.m93923o0(str3)) {
                this.f94224e.add(C19614g0.m93920m1(str3).toString());
            }
        }
        if (this.f94224e.contains(this.f94221b)) {
            C18229i.m88596a("TheRouter::Task::The task cannot depend on himself : ", this.f94221b);
            throw null;
        }
        if (!this.f94224e.isEmpty() || C15526s.m79938b(this.f94221b, "TheRouter_Initialization") || C15526s.m79938b(this.f94221b, "TheRouter_Before_Initialization")) {
            return;
        }
        this.f94224e.add("TheRouter_Initialization");
    }

    /* JADX INFO: renamed from: a */
    public static void m89772a(C18503g c18503g) {
        c18503g.getClass();
        Runnable runnable = c18503g.f94222c;
        if (runnable != null) {
            runnable.run();
        }
        c18503g.f94223d = 2;
        C17709h.f90429a.m86346e().m89766l();
    }

    /* JADX INFO: renamed from: b */
    public static void m89773b(C18503g c18503g) {
        c18503g.getClass();
        Runnable runnable = c18503g.f94222c;
        if (runnable != null) {
            runnable.run();
        }
        c18503g.f94223d = 2;
        C17709h.f90429a.m86346e().m89766l();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m89774c() {
        return this.f94220a;
    }

    /* JADX INFO: renamed from: d */
    public final HashSet<String> m89775d() {
        return this.f94224e;
    }

    /* JADX INFO: renamed from: e */
    public final int m89776e() {
        return this.f94223d;
    }

    /* JADX INFO: renamed from: f */
    public final String m89777f() {
        return this.f94221b;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m89778g() {
        return this.f94223d == 2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m89779h() {
        return this.f94223d == 0;
    }

    /* JADX INFO: renamed from: i */
    public void mo89780i() {
        String str;
        if (m89779h()) {
            synchronized (this) {
                try {
                    if (m89779h()) {
                        this.f94223d = 1;
                        String str2 = this.f94221b;
                        String str3 = this.f94220a ? "Async" : "Main";
                        Runnable runnable = this.f94222c;
                        if (runnable instanceof InterfaceRunnableC18500d) {
                            str = " Exec " + ((InterfaceRunnableC18500d) runnable).m89771p1() + ".";
                        } else {
                            str = ".";
                        }
                        String str4 = "Task " + str2 + " on " + str3 + "Thread" + str;
                        C17710i.m86351d("FlowTask", str4, null, 4, null);
                        C18897f.m91847c(new C18894c(str4));
                        if (this.f94220a) {
                            C17712k.m86364f(new Runnable() { // from class: sj.e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C18503g.m89773b(this.f94218a);
                                }
                            });
                        } else {
                            C17712k.m86365g(new Runnable() { // from class: sj.f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C18503g.m89772a(this.f94219a);
                                }
                            });
                        }
                    }
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m89781j(int i10) {
        this.f94223d = i10;
    }
}
