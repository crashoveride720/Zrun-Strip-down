package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class vj5 {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f58518B = 0;

    /* JADX INFO: renamed from: A */
    public ej5 f58519A;

    /* JADX INFO: renamed from: a */
    public final Context f58520a;

    /* JADX INFO: renamed from: b */
    public zp1 f58521b;

    /* JADX INFO: renamed from: c */
    public z64 f58522c;

    /* JADX INFO: renamed from: d */
    public z64 f58523d;

    /* JADX INFO: renamed from: e */
    public z64 f58524e;

    /* JADX INFO: renamed from: f */
    public z64 f58525f;

    /* JADX INFO: renamed from: g */
    public z64 f58526g;

    /* JADX INFO: renamed from: h */
    public x54 f58527h;

    /* JADX INFO: renamed from: i */
    public Looper f58528i;

    /* JADX INFO: renamed from: j */
    public int f58529j;

    /* JADX INFO: renamed from: k */
    public ja1 f58530k;

    /* JADX INFO: renamed from: l */
    public int f58531l;

    /* JADX INFO: renamed from: m */
    public boolean f58532m;

    /* JADX INFO: renamed from: n */
    public qn5 f58533n;

    /* JADX INFO: renamed from: o */
    public pn5 f58534o;

    /* JADX INFO: renamed from: p */
    public long f58535p;

    /* JADX INFO: renamed from: q */
    public long f58536q;

    /* JADX INFO: renamed from: r */
    public int f58537r;

    /* JADX INFO: renamed from: s */
    public int f58538s;

    /* JADX INFO: renamed from: t */
    public int f58539t;

    /* JADX INFO: renamed from: u */
    public int f58540u;

    /* JADX INFO: renamed from: v */
    public boolean f58541v;

    /* JADX INFO: renamed from: w */
    public boolean f58542w;

    /* JADX INFO: renamed from: x */
    public String f58543x;

    /* JADX INFO: renamed from: y */
    public boolean f58544y;

    /* JADX INFO: renamed from: z */
    public boolean f58545z;

    static {
        String str = m93.f52494a;
        String strM53735a = o54.m53735a(Build.DEVICE);
        if (strM53735a.contains("emulator") || strM53735a.contains("emu64a") || strM53735a.contains("emu64x") || strM53735a.contains("generic")) {
            return;
        }
        strM53735a.contains("vsoc");
    }

    public vj5(final Context context, final nn5 nn5Var) {
        z64 z64Var = new z64() { // from class: com.google.android.gms.internal.ads.tj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return nn5Var;
            }
        };
        z64 z64Var2 = new z64() { // from class: com.google.android.gms.internal.ads.oj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return new ux5(context, new C9627x5());
            }
        };
        z64 z64Var3 = new z64() { // from class: com.google.android.gms.internal.ads.pj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return new C9173l0(context);
            }
        };
        nj5 nj5Var = new z64() { // from class: com.google.android.gms.internal.ads.nj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return new hj5();
            }
        };
        z64 z64Var4 = new z64() { // from class: com.google.android.gms.internal.ads.qj5
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                int i10 = vj5.f58518B;
                return C9065i1.m50553c(context);
            }
        };
        mj5 mj5Var = new x54() { // from class: com.google.android.gms.internal.ads.mj5
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return new aq5((zp1) obj);
            }
        };
        context.getClass();
        this.f58520a = context;
        this.f58522c = z64Var;
        this.f58523d = z64Var2;
        this.f58524e = z64Var3;
        this.f58525f = nj5Var;
        this.f58526g = z64Var4;
        this.f58527h = mj5Var;
        this.f58528i = m93.m52685F();
        this.f58530k = ja1.f50690b;
        this.f58531l = 1;
        this.f58532m = true;
        this.f58533n = qn5.f55075e;
        this.f58534o = pn5.f54564i;
        this.f58519A = new ej5(0.97f, 1.03f, 1000L, 1.0E-7f, m93.m52699T(20L), m93.m52699T(500L), 0.999f, null);
        this.f58521b = zp1.f61197a;
        this.f58535p = 500L;
        this.f58536q = 2000L;
        this.f58537r = 600000;
        this.f58538s = Integer.MAX_VALUE;
        this.f58539t = Integer.MAX_VALUE;
        this.f58540u = 600000;
        this.f58541v = true;
        this.f58543x = "";
        this.f58529j = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
            int i10 = kj5.f51461a;
        }
        this.f58544y = true;
        this.f58545z = true;
    }
}
