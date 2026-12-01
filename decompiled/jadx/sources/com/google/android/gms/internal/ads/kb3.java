package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.C8648d;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class kb3 implements Runnable {

    /* JADX INFO: renamed from: k */
    public static final Object f51293k = new Object();

    /* JADX INFO: renamed from: l */
    public static final Object f51294l = new Object();

    /* JADX INFO: renamed from: m */
    public static final Object f51295m = new Object();

    /* JADX INFO: renamed from: n */
    public static Boolean f51296n;

    /* JADX INFO: renamed from: a */
    public final Context f51297a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f51298b;

    /* JADX INFO: renamed from: e */
    public int f51301e;

    /* JADX INFO: renamed from: f */
    public final tz1 f51302f;

    /* JADX INFO: renamed from: g */
    public final List f51303g;

    /* JADX INFO: renamed from: h */
    public final iy0 f51304h;

    /* JADX INFO: renamed from: j */
    public final im0 f51306j;

    /* JADX INFO: renamed from: c */
    public final pb3 f51299c = sb3.m55609g0();

    /* JADX INFO: renamed from: d */
    public String f51300d = "";

    /* JADX INFO: renamed from: i */
    public boolean f51305i = false;

    public kb3(Context context, VersionInfoParcel versionInfoParcel, tz1 tz1Var, vb2 vb2Var, im0 im0Var, iy0 iy0Var) {
        this.f51297a = context;
        this.f51298b = versionInfoParcel;
        this.f51302f = tz1Var;
        this.f51306j = im0Var;
        this.f51304h = iy0Var;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44126sa)).booleanValue()) {
            this.f51303g = C21148d2.m98809U();
        } else {
            this.f51303g = m94.m52735r();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51760a() {
        boolean zBooleanValue;
        synchronized (f51293k) {
            try {
                if (f51296n == null) {
                    if (((Boolean) x50.f59551b.m53280e()).booleanValue()) {
                        f51296n = Boolean.valueOf(Math.random() < ((Double) x50.f59550a.m53280e()).doubleValue());
                    } else {
                        f51296n = Boolean.FALSE;
                    }
                }
                zBooleanValue = f51296n.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: b */
    public final void m51761b(final ab3 ab3Var) {
        kq0.f51517a.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.jb3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f50706a.m51762c(ab3Var);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m51762c(ab3 ab3Var) {
        synchronized (f51295m) {
            try {
                if (!this.f51305i) {
                    this.f51305i = true;
                    if (m51760a()) {
                        try {
                            C19070s.m92441g();
                            this.f51300d = C21148d2.m98817c0(this.f51297a);
                        } catch (RemoteException | RuntimeException e10) {
                            C19070s.m92446l().m57511l(e10, "CuiMonitor.gettingAppIdFromManifest");
                        }
                        this.f51301e = C8648d.m45663f().m45664a(this.f51297a);
                        int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f44036na)).intValue();
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43568Md)).booleanValue()) {
                            long j10 = iIntValue;
                            kq0.f51520d.scheduleWithFixedDelay(this, j10, j10, TimeUnit.MILLISECONDS);
                        } else {
                            long j11 = iIntValue;
                            kq0.f51520d.scheduleAtFixedRate(this, j11, j11, TimeUnit.MILLISECONDS);
                        }
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44144ta)).booleanValue()) {
                            this.f51304h.m50971a();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (m51760a() && ab3Var != null) {
            synchronized (f51294l) {
                try {
                    pb3 pb3Var = this.f51299c;
                    if (pb3Var.m54207A() >= ((Integer) C19327a0.m93451c().m58502d(b40.f44054oa)).intValue()) {
                        return;
                    }
                    lb3 lb3VarM53346h0 = nb3.m53346h0();
                    lb3VarM53346h0.m52256V(ab3Var.m46155m());
                    lb3VarM53346h0.m52235A(ab3Var.m46144b());
                    lb3VarM53346h0.m52236B(ab3Var.m46143a());
                    lb3VarM53346h0.m52257X(3);
                    lb3VarM53346h0.m52238D(this.f51298b.afmaVersion);
                    lb3VarM53346h0.m52239E(this.f51300d);
                    lb3VarM53346h0.m52240F(Build.VERSION.RELEASE);
                    lb3VarM53346h0.m52241G(Build.VERSION.SDK_INT);
                    lb3VarM53346h0.m52258Y(ab3Var.m46157o());
                    lb3VarM53346h0.m52243I(ab3Var.m46145c());
                    lb3VarM53346h0.m52244J(this.f51301e);
                    lb3VarM53346h0.m52259Z(ab3Var.m46156n());
                    lb3VarM53346h0.m52245K(ab3Var.m46146d());
                    lb3VarM53346h0.m52246L(ab3Var.m46147e());
                    lb3VarM53346h0.m52247M(ab3Var.m46148f());
                    lb3VarM53346h0.m52248N(this.f51302f.m56379d(ab3Var.m46148f()));
                    lb3VarM53346h0.m52249O(ab3Var.m46149g());
                    lb3VarM53346h0.m52253S(ab3Var.m46150h());
                    lb3VarM53346h0.m52252R(ab3Var.m46153k());
                    lb3VarM53346h0.m52250P(ab3Var.m46151i());
                    lb3VarM53346h0.m52251Q(ab3Var.m46152j());
                    lb3VarM53346h0.m52237C(ab3Var.m46154l());
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44126sa)).booleanValue()) {
                        lb3VarM53346h0.m52242H(this.f51303g);
                    }
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44144ta)).booleanValue()) {
                        iy0 iy0Var = this.f51304h;
                        sc5 sc5VarM50974d = iy0Var.m50974d();
                        String strM50973c = iy0Var.m50973c();
                        if (sc5VarM50974d != null) {
                            lb3VarM53346h0.m52254T(sc5VarM50974d);
                        }
                        if (strM50973c != null) {
                            lb3VarM53346h0.m52255U(strM50973c);
                        }
                    }
                    qb3 qb3VarM55085f0 = rb3.m55085f0();
                    qb3VarM55085f0.m54658A(lb3VarM53346h0);
                    pb3Var.m54208B(qb3VarM55085f0);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrM51687e;
        if (m51760a()) {
            Object obj = f51294l;
            synchronized (obj) {
                try {
                    if (this.f51299c.m54207A() == 0) {
                        return;
                    }
                    try {
                        synchronized (obj) {
                            pb3 pb3Var = this.f51299c;
                            bArrM51687e = ((sb3) pb3Var.m48133v()).m51687e();
                            pb3Var.m54209C();
                        }
                        new ub2(this.f51297a, this.f51298b.afmaVersion, this.f51306j, Binder.getCallingUid(), null).mo48183a(new sb2((String) C19327a0.m93451c().m58502d(b40.f44018ma), 60000, new HashMap(), bArrM51687e, "application/x-protobuf", false));
                    } catch (Exception e10) {
                        if ((e10 instanceof g72) && ((g72) e10).m49651a() == 3) {
                            return;
                        }
                        C19070s.m92446l().m57512m(e10, "CuiMonitor.sendCuiPing");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
