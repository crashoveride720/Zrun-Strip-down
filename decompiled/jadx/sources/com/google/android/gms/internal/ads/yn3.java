package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: loaded from: classes4.dex */
public final class yn3 extends AbstractC13442m implements InterfaceC16571p {

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f60375h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ an3 f60376i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn3(an3 an3Var, InterfaceC2014e interfaceC2014e) {
        super(2, interfaceC2014e);
        this.f60376i = an3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
        yn3 yn3Var = new yn3(this.f60376i, interfaceC2014e);
        yn3Var.f60375h = obj;
        return yn3Var;
    }

    @Override // no.InterfaceC16571p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((yn3) create((dn3) obj, (InterfaceC2014e) obj2)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        C20234p.m95621b(obj);
        fn3 fn3VarM48791a = en3.m48791a((cn3) ((dn3) this.f60375h).m52203Q());
        hc5 hc5VarM49396b = fn3VarM48791a.m49396b();
        an3 an3Var = this.f60376i;
        String strM46363j0 = an3Var.m46363j0();
        strM46363j0.getClass();
        fn3VarM48791a.m49397c(hc5VarM49396b, strM46363j0, an3Var);
        return fn3VarM48791a.m49395a();
    }
}
