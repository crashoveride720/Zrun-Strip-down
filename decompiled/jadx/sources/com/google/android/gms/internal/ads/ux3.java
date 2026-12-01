package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.umeng.analytics.pro.C11807bt;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ux3 implements ml3 {

    /* JADX INFO: renamed from: a */
    public final Context f58230a;

    /* JADX INFO: renamed from: b */
    public final r14 f58231b;

    /* JADX INFO: renamed from: c */
    public final String f58232c;

    /* JADX INFO: renamed from: d */
    public final long f58233d;

    /* JADX INFO: renamed from: e */
    public final long f58234e;

    public ux3(Context context, np3 np3Var, r14 r14Var) {
        this.f58230a = context;
        this.f58232c = np3Var.m53544B0();
        this.f58233d = np3Var.m53551I0();
        this.f58234e = np3Var.m53552J0();
        this.f58231b = r14Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd A[Catch: InterruptedException -> 0x00cd, ClassCastException | ExecutionException | TimeoutException -> 0x00d4, TRY_LEAVE, TryCatch #8 {ClassCastException | ExecutionException | TimeoutException -> 0x00d4, InterruptedException -> 0x00cd, blocks: (B:51:0x00b3, B:53:0x00bd), top: B:80:0x00b3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m56798a(Map map) {
        String strM57101h1;
        String strM53593i0;
        Long lValueOf;
        InterfaceFutureC16850n interfaceFutureC16850n;
        String str;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        map.put(C11807bt.f67027aK, this.f58232c);
        map.put(C11807bt.f67031aO, new Throwable());
        long jM57105j1 = -1;
        String str2 = null;
        try {
            InterfaceFutureC16850n interfaceFutureC16850n2 = (InterfaceFutureC16850n) map.get("gs");
            if (interfaceFutureC16850n2 == null || (Build.VERSION.SDK_INT >= 31 && !interfaceFutureC16850n2.isDone())) {
                strM57101h1 = "E";
                strM53593i0 = null;
                lValueOf = null;
            } else {
                C9572vp c9572vp = (C9572vp) interfaceFutureC16850n2.get(this.f58233d, timeUnit);
                if (c9572vp != null) {
                    if (c9572vp.m57109l1()) {
                        C9275nq c9275nqM57111m1 = c9572vp.m57111m1();
                        String strM47696g = c9275nqM57111m1.m53594j0() ? c9275nqM57111m1.m53595k0().m47696g(StandardCharsets.ISO_8859_1) : null;
                        try {
                            lValueOf = c9275nqM57111m1.m53590f0() ? Long.valueOf(c9275nqM57111m1.m53591g0()) : null;
                            try {
                                strM53593i0 = c9275nqM57111m1.m53592h0() ? c9275nqM57111m1.m53593i0() : null;
                                str2 = strM47696g;
                            } catch (ClassCastException | ExecutionException | TimeoutException unused) {
                                strM53593i0 = null;
                                str2 = strM47696g;
                                strM57101h1 = "E";
                                if (strM57101h1.equals("E")) {
                                    try {
                                        interfaceFutureC16850n = (InterfaceFutureC16850n) map.get("ai");
                                        if (interfaceFutureC16850n != null) {
                                            str = (String) interfaceFutureC16850n.get(this.f58234e, timeUnit);
                                            if (!y64.m58147c(str)) {
                                                strM57101h1 = str;
                                            }
                                        }
                                    } catch (ClassCastException | ExecutionException | TimeoutException unused2) {
                                    } catch (InterruptedException unused3) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                                map.put("int", strM57101h1);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strM53593i0 != null) {
                                    map.put("attkid", strM53593i0);
                                }
                                map.put("gv", Long.valueOf(jM57105j1));
                            } catch (InterruptedException unused4) {
                                strM53593i0 = null;
                                str2 = strM47696g;
                                strM57101h1 = "E";
                                Thread.currentThread().interrupt();
                                if (strM57101h1.equals("E")) {
                                    interfaceFutureC16850n = (InterfaceFutureC16850n) map.get("ai");
                                    if (interfaceFutureC16850n != null) {
                                        str = (String) interfaceFutureC16850n.get(this.f58234e, timeUnit);
                                        if (!y64.m58147c(str)) {
                                            strM57101h1 = str;
                                        }
                                    }
                                }
                                map.put("int", strM57101h1);
                                if (str2 != null) {
                                    map.put("att", str2);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strM53593i0 != null) {
                                    map.put("attkid", strM53593i0);
                                }
                                map.put("gv", Long.valueOf(jM57105j1));
                            }
                        } catch (ClassCastException | ExecutionException | TimeoutException unused5) {
                            strM53593i0 = null;
                            lValueOf = null;
                        } catch (InterruptedException unused6) {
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
                        } catch (ClassCastException | ExecutionException | TimeoutException unused7) {
                        } catch (InterruptedException unused8) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused9) {
                        strM57101h1 = "E";
                    } catch (InterruptedException unused10) {
                        strM57101h1 = "E";
                        Thread.currentThread().interrupt();
                        if (strM57101h1.equals("E")) {
                            interfaceFutureC16850n = (InterfaceFutureC16850n) map.get("ai");
                            if (interfaceFutureC16850n != null) {
                                str = (String) interfaceFutureC16850n.get(this.f58234e, timeUnit);
                                if (!y64.m58147c(str)) {
                                    strM57101h1 = str;
                                }
                            }
                        }
                        map.put("int", strM57101h1);
                        if (str2 != null) {
                            map.put("att", str2);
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
                    strM57101h1 = "E";
                    strM53593i0 = null;
                    lValueOf = null;
                }
            }
        } catch (ClassCastException | ExecutionException | TimeoutException unused11) {
        } catch (InterruptedException unused12) {
            strM57101h1 = "E";
            strM53593i0 = null;
            lValueOf = null;
        }
        if (strM57101h1.equals("E")) {
            interfaceFutureC16850n = (InterfaceFutureC16850n) map.get("ai");
            if (interfaceFutureC16850n != null) {
                str = (String) interfaceFutureC16850n.get(this.f58234e, timeUnit);
                if (!y64.m58147c(str)) {
                    strM57101h1 = str;
                }
            }
        }
        map.put("int", strM57101h1);
        if (str2 != null) {
            map.put("att", str2);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strM53593i0 != null) {
            map.put("attkid", strM53593i0);
        }
        map.put("gv", Long.valueOf(jM57105j1));
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: i */
    public final Map mo48851i() {
        HashMap map = new HashMap();
        map.put(C11807bt.f67031aO, new Throwable());
        return map;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: j */
    public final Map mo48852j() {
        Map mapM54917d = this.f58231b.m54917d();
        m56798a(mapM54917d);
        return mapM54917d;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    /* JADX INFO: renamed from: p */
    public final Map mo48853p() {
        Map mapM54915b = this.f58231b.m54915b();
        m56798a(mapM54915b);
        return mapM54915b;
    }

    @Override // com.google.android.gms.internal.ads.ml3
    public final Map zzc() {
        Map mapM54916c = this.f58231b.m54916c(this.f58230a, null);
        m56798a(mapM54916c);
        return mapM54916c;
    }
}
