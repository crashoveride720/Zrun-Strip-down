package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class ty5 {

    /* JADX INFO: renamed from: a */
    public final int f57462a;

    /* JADX INFO: renamed from: b */
    public final iy5 f57463b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f57464c;

    public ty5(CopyOnWriteArrayList copyOnWriteArrayList, int i10, iy5 iy5Var) {
        this.f57464c = copyOnWriteArrayList;
        this.f57462a = 0;
        this.f57463b = iy5Var;
    }

    /* JADX INFO: renamed from: a */
    public final ty5 m56365a(int i10, iy5 iy5Var) {
        return new ty5(this.f57464c, 0, iy5Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m56366b(Handler handler, uy5 uy5Var) {
        this.f57464c.add(new ly5(handler, uy5Var));
    }

    /* JADX INFO: renamed from: c */
    public final void m56367c(uy5 uy5Var) {
        CopyOnWriteArrayList<ly5> copyOnWriteArrayList = this.f57464c;
        for (ly5 ly5Var : copyOnWriteArrayList) {
            if (ly5Var.f52338b == uy5Var) {
                copyOnWriteArrayList.remove(ly5Var);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m56368d(final zx5 zx5Var, final ey5 ey5Var, final int i10) {
        m56373i(new ev1() { // from class: com.google.android.gms.internal.ads.sy5
            @Override // com.google.android.gms.internal.ads.ev1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48188a(Object obj) {
                ((uy5) obj).mo46487w(0, this.f56704a.f57463b, zx5Var, ey5Var, i10);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m56369e(final zx5 zx5Var, final ey5 ey5Var) {
        m56373i(new ev1() { // from class: com.google.android.gms.internal.ads.my5
            @Override // com.google.android.gms.internal.ads.ev1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48188a(Object obj) {
                ((uy5) obj).mo46461e(0, this.f52927a.f57463b, zx5Var, ey5Var);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m56370f(final zx5 zx5Var, final ey5 ey5Var) {
        m56373i(new ev1() { // from class: com.google.android.gms.internal.ads.ny5
            @Override // com.google.android.gms.internal.ads.ev1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48188a(Object obj) {
                ((uy5) obj).mo46467h(0, this.f53584a.f57463b, zx5Var, ey5Var);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m56371g(final zx5 zx5Var, final ey5 ey5Var, final IOException iOException, final boolean z10) {
        m56373i(new ev1() { // from class: com.google.android.gms.internal.ads.oy5
            @Override // com.google.android.gms.internal.ads.ev1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48188a(Object obj) {
                ((uy5) obj).mo46452Z(0, this.f54118a.f57463b, zx5Var, ey5Var, iOException, z10);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final void m56372h(final ey5 ey5Var) {
        m56373i(new ev1() { // from class: com.google.android.gms.internal.ads.qy5
            @Override // com.google.android.gms.internal.ads.ev1
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo48188a(Object obj) {
                ((uy5) obj).mo46488x(0, this.f55256a.f57463b, ey5Var);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final void m56373i(final ev1 ev1Var) {
        for (ly5 ly5Var : this.f57464c) {
            final uy5 uy5Var = ly5Var.f52338b;
            m93.m52684E(ly5Var.f52337a, new Runnable() { // from class: com.google.android.gms.internal.ads.ry5
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    ev1Var.mo48188a(uy5Var);
                }
            });
        }
    }

    public ty5() {
        this(new CopyOnWriteArrayList(), 0, null);
    }
}
