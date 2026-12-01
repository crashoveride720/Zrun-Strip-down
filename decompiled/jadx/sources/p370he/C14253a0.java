package p370he;

import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.bi5;
import com.google.android.gms.internal.ads.ca3;
import com.google.android.gms.internal.ads.ia3;
import com.google.android.gms.internal.ads.jf4;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.p93;
import com.google.android.gms.internal.ads.sh5;
import com.google.android.gms.internal.ads.vd1;
import com.google.android.gms.internal.ads.vn1;
import com.google.android.gms.internal.ads.wd1;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14253a0 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f78772a;

    /* JADX INFO: renamed from: b */
    public final bi5 f78773b;

    /* JADX INFO: renamed from: c */
    public final bi5 f78774c;

    /* JADX INFO: renamed from: d */
    public final bi5 f78775d;

    public C14253a0(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f78772a = bi5Var;
        this.f78773b = bi5Var2;
        this.f78774c = bi5Var3;
        this.f78775d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static C14253a0 m74976a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new C14253a0(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        ia3 ia3Var = (ia3) this.f78772a.mo45900p();
        C14262d0 c14262d0Mo45900p = ((C14265e0) this.f78773b).mo45900p();
        vd1 vd1VarMo45900p = ((wd1) this.f78774c).mo45900p();
        vn1 vn1Var = (vn1) this.f78775d.mo45900p();
        p93 p93VarM58573i = ia3Var.m46128a(ca3.GENERATE_SIGNALS, vd1VarMo45900p.m56933b()).m58567c(c14262d0Mo45900p).m58572h(((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS).m58573i();
        jf4.m51336s(p93VarM58573i, new C14301t(vn1Var), kq0.f51517a);
        return p93VarM58573i;
    }
}
