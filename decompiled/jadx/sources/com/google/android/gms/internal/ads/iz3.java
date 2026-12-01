package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.umeng.analytics.pro.C11807bt;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class iz3 implements gy3 {

    /* JADX INFO: renamed from: a */
    public final gs3 f50148a;

    /* JADX INFO: renamed from: b */
    public final k14 f50149b;

    /* JADX INFO: renamed from: c */
    public final q04 f50150c;

    /* JADX INFO: renamed from: d */
    public final ExecutorService f50151d;

    /* JADX INFO: renamed from: e */
    public final Executor f50152e;

    /* JADX INFO: renamed from: f */
    public final r14 f50153f;

    /* JADX INFO: renamed from: g */
    public final a34 f50154g;

    /* JADX INFO: renamed from: h */
    public final Object f50155h = new Object();

    /* JADX INFO: renamed from: i */
    public final String f50156i;

    /* JADX INFO: renamed from: j */
    public final long f50157j;

    /* JADX INFO: renamed from: k */
    public final long f50158k;

    /* JADX INFO: renamed from: l */
    public final boolean f50159l;

    /* JADX INFO: renamed from: m */
    public final boolean f50160m;

    /* JADX INFO: renamed from: n */
    public final boolean f50161n;

    /* JADX INFO: renamed from: o */
    public hz3 f50162o;

    public iz3(gs3 gs3Var, gi5 gi5Var, k14 k14Var, q04 q04Var, r14 r14Var, a34 a34Var, np3 np3Var, ExecutorService executorService) {
        this.f50148a = gs3Var;
        this.f50149b = k14Var;
        this.f50150c = q04Var;
        this.f50151d = executorService;
        this.f50153f = r14Var;
        this.f50154g = a34Var;
        this.f50156i = np3Var.m53544B0();
        this.f50157j = np3Var.m53552J0();
        this.f50158k = np3Var.m53551I0();
        this.f50159l = np3Var.m53584z0();
        this.f50160m = np3Var.m53543A0();
        boolean zM53563U0 = np3Var.m53563U0();
        this.f50161n = zM53563U0;
        this.f50152e = zM53563U0 ? ag4.m46227b(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo50101a(final Context context) {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.xy3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f59969a.m50996i(context);
            }
        }, this.f50151d);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo50102b(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return jf4.m51321d(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.yy3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f60608b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f60609c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Activity f60610d;

            {
                this.f60609c = view;
                this.f60610d = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f60607a.m50997j(this.f60608b, null, this.f60609c, this.f60610d);
            }
        }, this.f50151d);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo50103c(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return jf4.m51321d(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.az3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f43142b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f43143c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ View f43144d;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f43141a.m50998l(this.f43142b, this.f43143c, this.f43144d, null);
            }
        }, this.f50152e);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: d */
    public final void mo50104d(final InputEvent inputEvent) {
        if (!this.f50161n) {
            m51005t(inputEvent);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
        }
        this.f50152e.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.bz3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44820a.m50999m(inputEvent);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: e */
    public final int mo50105e() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m50993f(Map map) {
        String strM53593i0;
        Long lValueOf;
        String strM57101h1;
        y24 y24VarM46005a;
        String str;
        String strM47696g;
        String str2;
        Throwable cause;
        map.put(C11807bt.f67027aK, this.f50156i);
        InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) map.get("gs");
        InterfaceFutureC16850n interfaceFutureC16850n2 = (InterfaceFutureC16850n) map.get("ai");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jM57105j1 = -1;
        String str3 = null;
        if (interfaceFutureC16850n != null) {
            y24 y24VarM46005a2 = this.f50154g.m46005a(20107);
            try {
                try {
                    y24VarM46005a2.m58087a();
                    C9572vp c9572vp = (C9572vp) interfaceFutureC16850n.get(this.f50158k, timeUnit);
                    if (c9572vp != null) {
                        if (c9572vp.m57109l1()) {
                            C9275nq c9275nqM57111m1 = c9572vp.m57111m1();
                            strM47696g = c9275nqM57111m1.m53594j0() ? c9275nqM57111m1.m53595k0().m47696g(StandardCharsets.ISO_8859_1) : null;
                            try {
                                lValueOf = c9275nqM57111m1.m53590f0() ? Long.valueOf(c9275nqM57111m1.m53591g0()) : null;
                                try {
                                    strM53593i0 = c9275nqM57111m1.m53592h0() ? c9275nqM57111m1.m53593i0() : null;
                                    str3 = strM47696g;
                                } catch (ClassCastException e10) {
                                    e = e10;
                                    str2 = "E";
                                    y24VarM46005a2.m58088b(e);
                                    y24VarM46005a2.m58089c();
                                    String str4 = str2;
                                    strM53593i0 = str3;
                                    str3 = strM47696g;
                                    strM57101h1 = str4;
                                    if (strM57101h1.equals("E")) {
                                        y24VarM46005a = this.f50154g.m46005a(20108);
                                        try {
                                            y24VarM46005a.m58087a();
                                            str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                            if (true != y64.m58147c(str)) {
                                                strM57101h1 = str;
                                            }
                                        } catch (ClassCastException e11) {
                                            y24VarM46005a.m58088b(e11);
                                        } catch (TimeoutException unused) {
                                            this.f50154g.m46006b(20112);
                                        } catch (InterruptedException unused2) {
                                            Thread.currentThread().interrupt();
                                        } catch (ExecutionException e12) {
                                            e = e12;
                                            Throwable cause2 = e.getCause();
                                            if (cause2 != null) {
                                                e = cause2;
                                            }
                                            y24VarM46005a.m58088b(e);
                                        } finally {
                                            y24VarM46005a.m58089c();
                                        }
                                    }
                                    map.put("int", strM57101h1);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strM53593i0 != null) {
                                        map.put("attkid", strM53593i0);
                                    }
                                    map.put("gv", Long.valueOf(jM57105j1));
                                } catch (InterruptedException unused3) {
                                    strM53593i0 = null;
                                    str3 = strM47696g;
                                    strM57101h1 = "E";
                                    Thread.currentThread().interrupt();
                                    y24VarM46005a2.m58089c();
                                    if (strM57101h1.equals("E")) {
                                        y24VarM46005a = this.f50154g.m46005a(20108);
                                        y24VarM46005a.m58087a();
                                        str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                        if (true != y64.m58147c(str)) {
                                            strM57101h1 = str;
                                        }
                                    }
                                    map.put("int", strM57101h1);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strM53593i0 != null) {
                                        map.put("attkid", strM53593i0);
                                    }
                                    map.put("gv", Long.valueOf(jM57105j1));
                                } catch (ExecutionException e13) {
                                    e = e13;
                                    str2 = "E";
                                    cause = e.getCause();
                                    if (cause != null) {
                                        e = cause;
                                    }
                                    y24VarM46005a2.m58088b(e);
                                    y24VarM46005a2.m58089c();
                                    String str5 = str2;
                                    strM53593i0 = str3;
                                    str3 = strM47696g;
                                    strM57101h1 = str5;
                                    if (strM57101h1.equals("E")) {
                                        y24VarM46005a = this.f50154g.m46005a(20108);
                                        y24VarM46005a.m58087a();
                                        str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                        if (true != y64.m58147c(str)) {
                                            strM57101h1 = str;
                                        }
                                    }
                                    map.put("int", strM57101h1);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strM53593i0 != null) {
                                        map.put("attkid", strM53593i0);
                                    }
                                    map.put("gv", Long.valueOf(jM57105j1));
                                } catch (TimeoutException unused4) {
                                    strM53593i0 = null;
                                    str3 = strM47696g;
                                    strM57101h1 = "E";
                                    this.f50154g.m46006b(20111);
                                    y24VarM46005a2.m58089c();
                                    if (strM57101h1.equals("E")) {
                                        y24VarM46005a = this.f50154g.m46005a(20108);
                                        y24VarM46005a.m58087a();
                                        str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                        if (true != y64.m58147c(str)) {
                                            strM57101h1 = str;
                                        }
                                    }
                                    map.put("int", strM57101h1);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strM53593i0 != null) {
                                        map.put("attkid", strM53593i0);
                                    }
                                    map.put("gv", Long.valueOf(jM57105j1));
                                }
                            } catch (ClassCastException e14) {
                                e = e14;
                                lValueOf = null;
                            } catch (InterruptedException unused5) {
                                strM53593i0 = null;
                                lValueOf = null;
                            } catch (ExecutionException e15) {
                                e = e15;
                                lValueOf = null;
                            } catch (TimeoutException unused6) {
                                strM53593i0 = null;
                                lValueOf = null;
                            }
                        } else {
                            strM53593i0 = null;
                            lValueOf = null;
                        }
                        try {
                            strM57101h1 = c9572vp.m57101h1().length() > 1 ? c9572vp.m57101h1() : "E";
                            try {
                                if (c9572vp.m57103i1()) {
                                    jM57105j1 = c9572vp.m57105j1();
                                }
                            } catch (ClassCastException e16) {
                                e = e16;
                                String str6 = strM57101h1;
                                strM47696g = str3;
                                str3 = strM53593i0;
                                str2 = str6;
                                y24VarM46005a2.m58088b(e);
                                y24VarM46005a2.m58089c();
                                String str7 = str2;
                                strM53593i0 = str3;
                                str3 = strM47696g;
                                strM57101h1 = str7;
                                if (strM57101h1.equals("E")) {
                                    y24VarM46005a = this.f50154g.m46005a(20108);
                                    y24VarM46005a.m58087a();
                                    str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                    if (true != y64.m58147c(str)) {
                                        strM57101h1 = str;
                                    }
                                }
                                map.put("int", strM57101h1);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strM53593i0 != null) {
                                    map.put("attkid", strM53593i0);
                                }
                                map.put("gv", Long.valueOf(jM57105j1));
                            } catch (InterruptedException unused7) {
                                Thread.currentThread().interrupt();
                            } catch (ExecutionException e17) {
                                e = e17;
                                String str8 = strM57101h1;
                                strM47696g = str3;
                                str3 = strM53593i0;
                                str2 = str8;
                                cause = e.getCause();
                                if (cause != null) {
                                    e = cause;
                                }
                                y24VarM46005a2.m58088b(e);
                                y24VarM46005a2.m58089c();
                                String str9 = str2;
                                strM53593i0 = str3;
                                str3 = strM47696g;
                                strM57101h1 = str9;
                                if (strM57101h1.equals("E")) {
                                    y24VarM46005a = this.f50154g.m46005a(20108);
                                    y24VarM46005a.m58087a();
                                    str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                    if (true != y64.m58147c(str)) {
                                        strM57101h1 = str;
                                    }
                                }
                                map.put("int", strM57101h1);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strM53593i0 != null) {
                                    map.put("attkid", strM53593i0);
                                }
                                map.put("gv", Long.valueOf(jM57105j1));
                            } catch (TimeoutException unused8) {
                                this.f50154g.m46006b(20111);
                            }
                        } catch (ClassCastException e18) {
                            e = e18;
                            strM47696g = str3;
                            str3 = strM53593i0;
                            str2 = "E";
                            y24VarM46005a2.m58088b(e);
                            y24VarM46005a2.m58089c();
                            String str10 = str2;
                            strM53593i0 = str3;
                            str3 = strM47696g;
                            strM57101h1 = str10;
                            if (strM57101h1.equals("E")) {
                                y24VarM46005a = this.f50154g.m46005a(20108);
                                y24VarM46005a.m58087a();
                                str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                if (true != y64.m58147c(str)) {
                                    strM57101h1 = str;
                                }
                            }
                            map.put("int", strM57101h1);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strM53593i0 != null) {
                                map.put("attkid", strM53593i0);
                            }
                            map.put("gv", Long.valueOf(jM57105j1));
                        } catch (InterruptedException unused9) {
                            strM57101h1 = "E";
                            Thread.currentThread().interrupt();
                            y24VarM46005a2.m58089c();
                            if (strM57101h1.equals("E")) {
                                y24VarM46005a = this.f50154g.m46005a(20108);
                                y24VarM46005a.m58087a();
                                str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                if (true != y64.m58147c(str)) {
                                    strM57101h1 = str;
                                }
                            }
                            map.put("int", strM57101h1);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strM53593i0 != null) {
                                map.put("attkid", strM53593i0);
                            }
                            map.put("gv", Long.valueOf(jM57105j1));
                        } catch (ExecutionException e19) {
                            e = e19;
                            strM47696g = str3;
                            str3 = strM53593i0;
                            str2 = "E";
                            cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            y24VarM46005a2.m58088b(e);
                            y24VarM46005a2.m58089c();
                            String str11 = str2;
                            strM53593i0 = str3;
                            str3 = strM47696g;
                            strM57101h1 = str11;
                            if (strM57101h1.equals("E")) {
                                y24VarM46005a = this.f50154g.m46005a(20108);
                                y24VarM46005a.m58087a();
                                str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                if (true != y64.m58147c(str)) {
                                    strM57101h1 = str;
                                }
                            }
                            map.put("int", strM57101h1);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strM53593i0 != null) {
                                map.put("attkid", strM53593i0);
                            }
                            map.put("gv", Long.valueOf(jM57105j1));
                        } catch (TimeoutException unused10) {
                            strM57101h1 = "E";
                            this.f50154g.m46006b(20111);
                            y24VarM46005a2.m58089c();
                            if (strM57101h1.equals("E")) {
                                y24VarM46005a = this.f50154g.m46005a(20108);
                                y24VarM46005a.m58087a();
                                str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
                                if (true != y64.m58147c(str)) {
                                    strM57101h1 = str;
                                }
                            }
                            map.put("int", strM57101h1);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strM53593i0 != null) {
                                map.put("attkid", strM53593i0);
                            }
                            map.put("gv", Long.valueOf(jM57105j1));
                        }
                    } else {
                        strM53593i0 = null;
                        lValueOf = null;
                        strM57101h1 = "E";
                    }
                } catch (Throwable th2) {
                    y24VarM46005a2.m58089c();
                    throw th2;
                }
            } catch (ClassCastException e20) {
                e = e20;
                strM47696g = null;
                lValueOf = null;
            } catch (InterruptedException unused11) {
                strM53593i0 = null;
                lValueOf = null;
            } catch (ExecutionException e21) {
                e = e21;
                strM47696g = null;
                lValueOf = null;
            } catch (TimeoutException unused12) {
                strM53593i0 = null;
                lValueOf = null;
            }
            y24VarM46005a2.m58089c();
        } else {
            strM53593i0 = null;
            lValueOf = null;
            strM57101h1 = "E";
        }
        if (strM57101h1.equals("E") && interfaceFutureC16850n2 != null) {
            y24VarM46005a = this.f50154g.m46005a(20108);
            y24VarM46005a.m58087a();
            str = (String) interfaceFutureC16850n2.get(this.f50157j, timeUnit);
            if (true != y64.m58147c(str)) {
                strM57101h1 = str;
            }
        }
        map.put("int", strM57101h1);
        if (str3 != null) {
            map.put("att", str3);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strM53593i0 != null) {
            map.put("attkid", strM53593i0);
        }
        map.put("gv", Long.valueOf(jM57105j1));
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceFutureC16850n m50994g(es3 es3Var) {
        if (es3Var != null) {
            this.f50148a.mo46559b(es3Var.m48843i0());
        }
        if (this.f50149b.mo51587a(es3Var)) {
            return jf4.m51328k(this.f50150c.mo50562i(), new x54() { // from class: com.google.android.gms.internal.ads.cz3
                @Override // com.google.android.gms.internal.ads.x54
                public final /* synthetic */ Object apply(Object obj) {
                    this.f45627a.m51000n((byte[]) obj);
                    return null;
                }
            }, ag4.m46226a());
        }
        this.f50154g.m46006b(20103);
        throw new hy3(1);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceFutureC16850n m50995h(Throwable th2) {
        return this.f50159l ? m51006u() : jf4.m51320c(th2);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String m50996i(final Context context) throws C9680yl, C8861cm {
        final HashMap map = new HashMap();
        this.f50154g.m46010f(20106, new Runnable() { // from class: com.google.android.gms.internal.ads.ez3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f47245a.m51002q(map, context);
            }
        });
        String strM51008w = m51008w(map);
        map.clear();
        return strM51008w;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String m50997j(final Context context, String str, final View view, final Activity activity) throws C9680yl, C8861cm {
        final HashMap map = new HashMap();
        final String str2 = null;
        this.f50154g.m46010f(20106, new Runnable(map, context, view, activity, str2) { // from class: com.google.android.gms.internal.ads.fz3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Map f47796b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Context f47797c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ View f47798d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f47799e;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f47795a.m51003r(this.f47796b, this.f47797c, this.f47798d, this.f47799e, null);
            }
        });
        String strM51008w = m51008w(map);
        map.clear();
        return strM51008w;
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: k */
    public final String mo50106k() {
        synchronized (this.f50155h) {
            try {
                hz3 hz3Var = this.f50162o;
                if (hz3Var == null) {
                    return "3.960507516.-1";
                }
                return hz3Var.m50501d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String m50998l(final Context context, final String str, final View view, Activity activity) throws C9680yl, C8861cm {
        final HashMap map = new HashMap();
        final Activity activity2 = null;
        this.f50154g.m46010f(20106, new Runnable(map, context, view, activity2, str) { // from class: com.google.android.gms.internal.ads.vy3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Map f58810b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ Context f58811c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ View f58812d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f58813e;

            {
                this.f58813e = str;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f58809a.m51004s(this.f58810b, this.f58811c, this.f58812d, null, this.f58813e);
            }
        });
        String strM51008w = m51008w(map);
        map.clear();
        return strM51008w;
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m50999m(InputEvent inputEvent) {
        try {
            m51005t(inputEvent);
            if (inputEvent instanceof MotionEvent) {
            }
        } finally {
            if (inputEvent instanceof MotionEvent) {
                ((MotionEvent) inputEvent).recycle();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Void m51000n(byte[] bArr) {
        m51007v(lz3.m52559b(), bArr, false);
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Void m51001o(byte[] bArr) {
        m51007v(lz3.m52559b(), bArr, true);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n mo50107p() {
        if (this.f50160m) {
            return m51006u();
        }
        ze4 ze4VarM58686C = ze4.m58686C(this.f50150c.mo50140p());
        ExecutorService executorService = this.f50151d;
        return (ze4) jf4.m51325h((ze4) jf4.m51327j((ze4) jf4.m51324g(ze4VarM58686C, Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.gz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, executorService), new pe4() { // from class: com.google.android.gms.internal.ads.uy3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f58240a.m50994g((es3) obj);
            }
        }, executorService), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.wy3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f59424a.m50995h((Throwable) obj);
            }
        }, ag4.m46226a());
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m51002q(Map map, Context context) {
        map.putAll(this.f50153f.m54915b());
        m50993f(map);
        map.put("f", "q");
        map.put("ctx", context);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m51003r(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.f50153f.m54916c(context, view));
        m50993f(map);
        map.put("f", C11807bt.f67027aK);
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", activity);
        map.put("bds", null);
    }

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ void m51004s(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.f50153f.m54917d());
        m50993f(map);
        map.put("f", C11807bt.f67028aL);
        map.put("ctx", context);
        map.put("view", view);
        map.put("act", null);
        map.put("bds", str);
    }

    /* JADX INFO: renamed from: t */
    public final void m51005t(InputEvent inputEvent) {
        try {
            synchronized (this.f50155h) {
                try {
                    hz3 hz3Var = this.f50162o;
                    if (hz3Var != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        hz3Var.m50500c(map);
                    } else {
                        this.f50154g.m46006b(20105);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (C8861cm | C9680yl e10) {
            this.f50154g.m46008d(20104, e10);
        }
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceFutureC16850n m51006u() {
        return jf4.m51328k(this.f50150c.mo50561G0(), new x54() { // from class: com.google.android.gms.internal.ads.dz3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                this.f46289a.m51001o((byte[]) obj);
                return null;
            }
        }, ag4.m46226a());
    }

    /* JADX INFO: renamed from: v */
    public final void m51007v(InterfaceC8787am interfaceC8787am, byte[] bArr, boolean z10) {
        y24 y24VarM46005a = this.f50154g.m46005a(20102);
        try {
            try {
                y24VarM46005a.m58087a();
                synchronized (this.f50155h) {
                    this.f50162o = hz3.m50498a(interfaceC8787am, bArr, z10);
                }
                y24VarM46005a.m58089c();
            } catch (C8861cm e10) {
                e = e10;
                y24VarM46005a.m58088b(e);
                throw new hy3(2, e);
            } catch (C9680yl e11) {
                e = e11;
                y24VarM46005a.m58088b(e);
                throw new hy3(2, e);
            } catch (Throwable th2) {
                y24VarM46005a.m58088b(th2);
                throw th2;
            }
        } catch (Throwable th3) {
            y24VarM46005a.m58089c();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: w */
    public final String m51008w(Map map) throws C9680yl, C8861cm {
        String strM50499b;
        a34 a34Var = this.f50154g;
        y24 y24VarM46005a = a34Var.m46005a(20110);
        try {
            y24VarM46005a.m58087a();
            synchronized (this.f50155h) {
                try {
                    hz3 hz3Var = this.f50162o;
                    if (hz3Var == null) {
                        a34Var.m46006b(20109);
                        strM50499b = "";
                    } else {
                        strM50499b = hz3Var.m50499b(map);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            y24VarM46005a.m58089c();
            return strM50499b;
        } catch (Throwable th3) {
            try {
                y24VarM46005a.m58088b(th3);
                throw th3;
            } catch (Throwable th4) {
                y24VarM46005a.m58089c();
                throw th4;
            }
        }
    }
}
