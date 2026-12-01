package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: loaded from: classes4.dex */
public final class rn3 extends AbstractC13442m implements InterfaceC16571p {

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f55714h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f55715i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn3(String str, InterfaceC2014e interfaceC2014e) {
        super(2, interfaceC2014e);
        this.f55715i = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
        rn3 rn3Var = new rn3(this.f55715i, interfaceC2014e);
        rn3Var.f55714h = obj;
        return rn3Var;
    }

    @Override // no.InterfaceC16571p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((rn3) create((dn3) obj, (InterfaceC2014e) obj2)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        C20234p.m95621b(obj);
        fn3 fn3VarM48791a = en3.m48791a((cn3) ((dn3) this.f55714h).m52203Q());
        fn3VarM48791a.m49398d(fn3VarM48791a.m49396b(), this.f55715i);
        return fn3VarM48791a.m49395a();
    }
}
