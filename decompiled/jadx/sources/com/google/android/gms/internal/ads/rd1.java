package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import com.umeng.ccg.C11902a;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;
import p756yd.InterfaceC20626c0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class rd1 implements InterfaceC20626c0 {

    /* JADX INFO: renamed from: b */
    public final l53 f55554b;

    /* JADX INFO: renamed from: c */
    public final z43 f55555c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC18466e f55556d;

    /* JADX INFO: renamed from: e */
    public final j22 f55557e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f55558f;

    /* JADX INFO: renamed from: g */
    public final nd3 f55559g;

    /* JADX INFO: renamed from: a */
    public final Object f55553a = new Object();

    /* JADX INFO: renamed from: h */
    public final kc3 f55560h = lc3.m52263f0();

    /* JADX INFO: renamed from: i */
    public boolean f55561i = false;

    /* JADX INFO: renamed from: j */
    public boolean f55562j = false;

    public rd1(l53 l53Var, z43 z43Var, InterfaceC18466e interfaceC18466e, j22 j22Var, ScheduledExecutorService scheduledExecutorService, nd3 nd3Var) {
        this.f55554b = l53Var;
        this.f55555c = z43Var;
        this.f55556d = interfaceC18466e;
        this.f55557e = j22Var;
        this.f55558f = scheduledExecutorService;
        this.f55559g = nd3Var;
    }

    /* JADX INFO: renamed from: c */
    private final void m55095c() {
        synchronized (this.f55553a) {
            try {
                String strEncodeToString = Base64.encodeToString(((lc3) this.f55560h.m48133v()).m51687e(), 1);
                s30 s30Var = b40.f43569Me;
                if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                    j22 j22Var = this.f55557e;
                    String str = this.f55554b.f51866b.f51171b.f45117b;
                    if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue()) {
                        i22 i22VarM51083a = j22Var.m51083a();
                        i22VarM51083a.m50570c(C11902a.f67838w, "pclma");
                        i22VarM51083a.m50570c("pclmd", strEncodeToString);
                        i22VarM51083a.m50570c("gqi", str);
                        i22VarM51083a.m50573f();
                    }
                }
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43586Ne)).booleanValue()) {
                    z43 z43Var = this.f55555c;
                    String str2 = z43Var.f60722J0;
                    if (!TextUtils.isEmpty(str2)) {
                        String strM58145a = y64.m58145a(z43Var.f60714F0);
                        this.f55559g.m53395b(String.valueOf(str2.replace("@label@", strM58145a)).concat(y64.m58145a(z43Var.f60716G0)).replace("@pclmd@", strEncodeToString), z43Var.f60788x0, null, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m55096d(int i10) {
        synchronized (this.f55553a) {
            try {
                if (!this.f55562j && this.f55561i) {
                    kc3 kc3Var = this.f55560h;
                    ta3 ta3VarM56450f0 = ua3.m56450f0();
                    ta3VarM56450f0.m56062B(i10);
                    ta3VarM56450f0.m56061A(this.f55556d.mo89628b());
                    kc3Var.m51770A((ua3) ta3VarM56450f0.m48133v());
                    if (i10 == 10) {
                        m55095c();
                        this.f55562j = true;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: H0 */
    public final void mo46410H0() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: K4 */
    public final void mo46411K4() {
        m55096d(8);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Q3 */
    public final void mo46412Q3() {
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: R1 */
    public final void mo46413R1() {
        m55096d(3);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: U3 */
    public final void mo46414U3() {
        m55096d(6);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: Z4 */
    public final void mo46415Z4(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final void m55097a() {
        synchronized (this.f55553a) {
            int i10 = this.f55555c.f60712E0;
            if (i10 > 0 && !this.f55561i) {
                this.f55560h.m51771B(this.f55556d.mo89628b());
                this.f55561i = true;
                this.f55558f.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.qd1
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f54914a.m55098b();
                    }
                }, i10, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m55098b() {
        synchronized (this.f55553a) {
            try {
                if (this.f55562j) {
                    return;
                }
                this.f55562j = true;
                m55095c();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: i4 */
    public final void mo46417i4() {
        m55096d(9);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: n1 */
    public final void mo46418n1() {
        m55096d(4);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v3 */
    public final void mo46419v3() {
        m55096d(10);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: v4 */
    public final void mo46420v4() {
        m55096d(7);
    }

    @Override // p756yd.InterfaceC20626c0
    /* JADX INFO: renamed from: z0 */
    public final void mo46421z0() {
        m55096d(5);
    }
}
