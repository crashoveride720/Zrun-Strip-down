package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class r93 {

    /* JADX INFO: renamed from: a */
    public final Object f55405a;

    /* JADX INFO: renamed from: b */
    public final List f55406b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ aa3 f55407c;

    public /* synthetic */ r93(aa3 aa3Var, Object obj, List list, byte[] bArr) {
        Objects.requireNonNull(aa3Var);
        this.f55407c = aa3Var;
        this.f55405a = obj;
        this.f55406b = list;
    }

    /* JADX INFO: renamed from: a */
    public final z93 m55006a(Callable callable) {
        List list = this.f55406b;
        hf4 hf4VarM51333p = jf4.m51333p(list);
        InterfaceFutureC16850n interfaceFutureC16850nM50329a = hf4VarM51333p.m50329a(new Callable() { // from class: com.google.android.gms.internal.ads.q93
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return null;
            }
        }, kq0.f51524h);
        aa3 aa3Var = this.f55407c;
        return new z93(aa3Var, this.f55405a, null, interfaceFutureC16850nM50329a, list, hf4VarM51333p.m50329a(callable, aa3Var.m46131e()), null);
    }
}
