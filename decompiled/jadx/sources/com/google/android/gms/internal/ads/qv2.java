package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.IOException;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class qv2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final Context f55201a;

    /* JADX INFO: renamed from: b */
    public final tf4 f55202b;

    /* JADX INFO: renamed from: c */
    public final t53 f55203c;

    /* JADX INFO: renamed from: d */
    public final VersionInfoParcel f55204d;

    public qv2(Context context, tf4 tf4Var, t53 t53Var, VersionInfoParcel versionInfoParcel) {
        this.f55201a = context;
        this.f55202b = tf4Var;
        this.f55203c = t53Var;
        this.f55204d = versionInfoParcel;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0058 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00d3 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f1 A[Catch: IOException -> 0x002d, TryCatch #0 {IOException -> 0x002d, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x0027, B:11:0x0032, B:16:0x0058, B:17:0x007c, B:19:0x008e, B:21:0x00a4, B:23:0x00ad, B:28:0x00d3, B:30:0x00f1, B:31:0x0115, B:33:0x0120, B:26:0x00c1, B:14:0x0046), top: B:37:0x0000 }] */
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rv2 m54862a() {
        no3 no3Var;
        boolean z10;
        boolean zM53968e;
        to3 to3VarM56307i;
        oo3 oo3VarM53964a;
        try {
            Context context = this.f55201a;
            boolean zM56016a = this.f55203c.m56016a();
            no3 no3Var2 = new no3();
            no3 no3Var3 = new no3();
            boolean zM53966c = true;
            if (zM56016a) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44012m4)).booleanValue()) {
                    return new rv2(true);
                }
            }
            if (!zM56016a) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43941i4)).booleanValue()) {
                    no3Var2 = so3.m55756i(context).m55757j(((Long) C19327a0.m93451c().m58502d(b40.f44138t4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                } else if (zM56016a) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43976k4)).booleanValue()) {
                        no3Var2 = so3.m55756i(context).m55757j(((Long) C19327a0.m93451c().m58502d(b40.f44138t4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                    }
                }
            } else if (zM56016a) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43976k4)).booleanValue()) {
                    no3Var2 = so3.m55756i(context).m55757j(((Long) C19327a0.m93451c().m58502d(b40.f44138t4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44084q4)).booleanValue()) {
                if (this.f55204d.clientJarVersion < ((Integer) C19327a0.m93451c().m58502d(b40.f44066p4)).intValue()) {
                    to3.m56307i(context).m56309k();
                }
            }
            if (zM56016a) {
                if (zM56016a) {
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43994l4)).booleanValue()) {
                        to3VarM56307i = to3.m56307i(context);
                        oo3VarM53964a = oo3.m53964a(context);
                        if (this.f55204d.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f44066p4)).intValue()) {
                            no3Var3 = to3VarM56307i.m56308j(((Long) C19327a0.m93451c().m58502d(b40.f44156u4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                            zM53966c = oo3VarM53964a.m53966c();
                        }
                        zM53968e = oo3VarM53964a.m53968e();
                        no3Var = no3Var3;
                        z10 = zM53966c;
                    }
                }
                no3Var = no3Var3;
                z10 = true;
                zM53968e = true;
            } else {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43958j4)).booleanValue()) {
                    to3VarM56307i = to3.m56307i(context);
                    oo3VarM53964a = oo3.m53964a(context);
                    if (this.f55204d.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f44066p4)).intValue()) {
                        no3Var3 = to3VarM56307i.m56308j(((Long) C19327a0.m93451c().m58502d(b40.f44156u4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                        zM53966c = oo3VarM53964a.m53966c();
                    }
                    zM53968e = oo3VarM53964a.m53968e();
                    no3Var = no3Var3;
                    z10 = zM53966c;
                } else {
                    if (zM56016a) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43994l4)).booleanValue()) {
                            to3VarM56307i = to3.m56307i(context);
                            oo3VarM53964a = oo3.m53964a(context);
                            if (this.f55204d.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f44066p4)).intValue()) {
                                no3Var3 = to3VarM56307i.m56308j(((Long) C19327a0.m93451c().m58502d(b40.f44156u4)).longValue(), C19070s.m92446l().m57519t().mo98918R0());
                                zM53966c = oo3VarM53964a.m53966c();
                            }
                            zM53968e = oo3VarM53964a.m53968e();
                            no3Var = no3Var3;
                            z10 = zM53966c;
                        }
                    }
                    no3Var = no3Var3;
                    z10 = true;
                    zM53968e = true;
                }
            }
            return new rv2(no3Var2, no3Var, z10, zM53968e, zM56016a);
        } catch (IOException e10) {
            C19070s.m92446l().m57511l(e10, "PerAppIdSignal");
            return new rv2(this.f55203c.m56016a());
        }
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f55202b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.pv2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54664a.m54862a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 53;
    }
}
