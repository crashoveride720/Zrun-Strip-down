package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class gp3 {

    /* JADX INFO: renamed from: a */
    public final tr3 f48446a;

    /* JADX INFO: renamed from: b */
    public final qs3 f48447b;

    /* JADX INFO: renamed from: c */
    public final r14 f48448c;

    /* JADX INFO: renamed from: d */
    public final a34 f48449d;

    /* JADX INFO: renamed from: e */
    public final yq3 f48450e;

    /* JADX INFO: renamed from: f */
    public final long f48451f;

    /* JADX INFO: renamed from: g */
    public final lh5 f48452g;

    /* JADX INFO: renamed from: h */
    public final long f48453h;

    /* JADX INFO: renamed from: i */
    public final long f48454i = System.currentTimeMillis();

    /* JADX INFO: renamed from: j */
    public final boolean f48455j;

    /* JADX INFO: renamed from: k */
    public final long f48456k;

    /* JADX INFO: renamed from: l */
    public final boolean f48457l;

    public gp3(tr3 tr3Var, qs3 qs3Var, r14 r14Var, a34 a34Var, yq3 yq3Var, lh5 lh5Var, np3 np3Var) {
        this.f48446a = tr3Var;
        this.f48447b = qs3Var;
        this.f48448c = r14Var;
        this.f48449d = a34Var;
        this.f48450e = yq3Var;
        this.f48451f = np3Var.m53549G0();
        this.f48452g = lh5Var;
        this.f48453h = np3Var.m53548F0();
        this.f48455j = np3Var.m53558P0();
        this.f48456k = np3Var.m53557O0();
        this.f48457l = np3Var.m53564V0();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m49824a() {
        return this.f48446a.m56327a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final String m49825b(final Context context) {
        boolean z10;
        String string;
        if (this.f48455j) {
            if (System.currentTimeMillis() - this.f48454i <= this.f48456k) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        a34 a34Var = this.f48449d;
        boolean z11 = this.f48457l;
        y24 y24VarM46005a = a34Var.m46005a(3);
        tr3 tr3Var = this.f48446a;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(z11 ? jf4.m51334q(tr3Var.m56328b()) : tr3Var.m56328b(), new pe4() { // from class: com.google.android.gms.internal.ads.fp3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f47677a.m49830g(context, (Void) obj);
            }
        }, ag4.m46226a());
        try {
            try {
                try {
                    y24VarM46005a.m58087a();
                    string = (String) interfaceFutureC16850nM51327j.get(z10 ? this.f48453h : this.f48451f, TimeUnit.MILLISECONDS);
                } catch (ExecutionException e10) {
                    e = e10;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    y24VarM46005a.m58088b(e);
                    string = Integer.toString(3);
                } catch (TimeoutException unused) {
                    if (this.f48457l) {
                        interfaceFutureC16850nM51327j.cancel(false);
                    }
                    if (z10) {
                        string = ((aw3) this.f48452g.m52294p()).mo46657a(true, this.f48454i);
                    } else {
                        this.f48449d.m46006b(56);
                        string = Integer.toString(17);
                    }
                }
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                y24VarM46005a.m58088b(e11);
                string = "";
            } catch (Throwable th2) {
                y24VarM46005a.m58088b(th2);
                throw th2;
            }
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            return string;
        } catch (Throwable th3) {
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            throw th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final String m49826c(final Context context, String str, final View view, final Activity activity) {
        String string;
        y24 y24VarM46005a = this.f48449d.m46005a(4);
        boolean z10 = this.f48457l;
        tr3 tr3Var = this.f48446a;
        final String str2 = null;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(z10 ? jf4.m51334q(tr3Var.m56328b()) : tr3Var.m56328b(), new pe4(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.dp3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f46097b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f46098c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Activity f46099d;

            {
                this.f46098c = view;
                this.f46099d = activity;
            }

            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f46096a.m49831h(this.f46097b, null, this.f46098c, this.f46099d, (Void) obj);
            }
        }, ag4.m46226a());
        try {
            try {
                try {
                    try {
                        y24VarM46005a.m58087a();
                        string = (String) interfaceFutureC16850nM51327j.get(this.f48451f, TimeUnit.MILLISECONDS);
                    } catch (Throwable th2) {
                        y24VarM46005a.m58088b(th2);
                        throw th2;
                    }
                } catch (ExecutionException e10) {
                    Throwable th3 = e10;
                    Throwable cause = th3.getCause();
                    if (cause != null) {
                        th3 = cause;
                    }
                    y24VarM46005a.m58088b(th3);
                    string = Integer.toString(3);
                }
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                y24VarM46005a.m58088b(e11);
                string = "";
            } catch (TimeoutException unused) {
                if (this.f48457l) {
                    interfaceFutureC16850nM51327j.cancel(false);
                }
                this.f48449d.m46006b(57);
                string = Integer.toString(17);
            }
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            return string;
        } catch (Throwable th4) {
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            throw th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final String m49827d(final Context context, final String str, final View view, Activity activity) {
        String string;
        y24 y24VarM46005a = this.f48449d.m46005a(5);
        boolean z10 = this.f48457l;
        tr3 tr3Var = this.f48446a;
        final Activity activity2 = null;
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(z10 ? jf4.m51334q(tr3Var.m56328b()) : tr3Var.m56328b(), new pe4(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.ep3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f47068b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f47069c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ View f47070d;

            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f47067a.m49832i(this.f47068b, this.f47069c, this.f47070d, null, (Void) obj);
            }
        }, ag4.m46226a());
        try {
            try {
                try {
                    try {
                        y24VarM46005a.m58087a();
                        string = (String) interfaceFutureC16850nM51327j.get(this.f48451f, TimeUnit.MILLISECONDS);
                    } catch (Throwable th2) {
                        y24VarM46005a.m58088b(th2);
                        throw th2;
                    }
                } catch (ExecutionException e10) {
                    Throwable th3 = e10;
                    Throwable cause = th3.getCause();
                    if (cause != null) {
                        th3 = cause;
                    }
                    y24VarM46005a.m58088b(th3);
                    string = Integer.toString(3);
                }
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                y24VarM46005a.m58088b(e11);
                string = "";
            } catch (TimeoutException unused) {
                if (this.f48457l) {
                    interfaceFutureC16850nM51327j.cancel(false);
                }
                this.f48449d.m46006b(58);
                string = Integer.toString(17);
            }
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            return string;
        } catch (Throwable th4) {
            y24VarM46005a.m58089c();
            this.f48450e.mo46497p();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m49828e(List list) {
        this.f48448c.m54914a(list);
    }

    /* JADX INFO: renamed from: f */
    public final void m49829f(InputEvent inputEvent) {
        this.f48447b.m54838d(inputEvent);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceFutureC16850n m49830g(Context context, Void r10) {
        return this.f48447b.m54835a(context);
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceFutureC16850n m49831h(Context context, String str, View view, Activity activity, Void r10) {
        return this.f48447b.m54836b(context, null, view, activity);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ InterfaceFutureC16850n m49832i(Context context, String str, View view, Activity activity, Void r10) {
        return this.f48447b.m54837c(context, str, view, null);
    }

    /* JADX INFO: renamed from: j */
    public final int m49833j() {
        return this.f48447b.m54841g();
    }
}
