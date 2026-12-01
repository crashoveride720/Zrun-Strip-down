package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p370he.C14272g1;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class y72 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60131a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60132b;

    /* JADX INFO: renamed from: c */
    public final bi5 f60133c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60134d;

    public y72(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        this.f60131a = bi5Var;
        this.f60132b = bi5Var2;
        this.f60133c = bi5Var3;
        this.f60134d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static y72 m58154a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4, bi5 bi5Var5) {
        return new y72(bi5Var, bi5Var2, bi5Var3, bi5Var4, bi5Var5);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x004f  */
    /* JADX WARN: Code duplicated, block: B:8:0x006d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0077  */
    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        InterfaceFutureC16850n interfaceFutureC16850nSubmit;
        final C9017gs c9017gs = (C9017gs) this.f60131a.mo45900p();
        final Context contextM56801a = ((uy0) this.f60132b).m56801a();
        t53 t53VarM50317a = ((he1) this.f60133c).m50317a();
        long jLongValue = ((Long) this.f60134d.mo45900p()).longValue();
        tf4 tf4VarM57770b = x83.m57770b();
        int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43490I3)).intValue();
        if (iIntValue != -1) {
            if (Integer.toString(iIntValue).equals(C14272g1.m74997b(C14272g1.m74998c(t53VarM50317a.f56827d)))) {
                if (C19070s.m92449o().mo89628b() - jLongValue < ((Integer) C19327a0.m93451c().m58502d(b40.f43524K3)).intValue()) {
                    interfaceFutureC16850nSubmit = tf4VarM57770b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.t72
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return c9017gs.m49852b().mo47242b(contextM56801a);
                        }
                    });
                } else {
                    interfaceFutureC16850nSubmit = tf4VarM57770b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.r72
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return c9017gs.m49852b().mo47243c(contextM56801a);
                        }
                    });
                }
            } else {
                interfaceFutureC16850nSubmit = tf4VarM57770b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.r72
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return c9017gs.m49852b().mo47243c(contextM56801a);
                    }
                });
            }
        } else {
            if (C19070s.m92449o().mo89628b() - jLongValue < ((Integer) C19327a0.m93451c().m58502d(b40.f43524K3)).intValue()) {
                interfaceFutureC16850nSubmit = tf4VarM57770b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.t72
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return c9017gs.m49852b().mo47242b(contextM56801a);
                    }
                });
            } else {
                interfaceFutureC16850nSubmit = tf4VarM57770b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.r72
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return c9017gs.m49852b().mo47243c(contextM56801a);
                    }
                });
            }
        }
        ai5.m46273b(interfaceFutureC16850nSubmit);
        return interfaceFutureC16850nSubmit;
    }
}
