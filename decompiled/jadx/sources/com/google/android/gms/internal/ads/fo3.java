package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
public final class fo3 extends AbstractC13442m implements InterfaceC16571p {

    /* JADX INFO: renamed from: h */
    public int f47674h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ lo3 f47675i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo3(lo3 lo3Var, InterfaceC2014e interfaceC2014e) {
        super(2, interfaceC2014e);
        this.f47675i = lo3Var;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
        return new fo3(this.f47675i, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((fo3) create((InterfaceC20877n0) obj, (InterfaceC2014e) obj2)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.f47674h;
        C20234p.m95621b(obj);
        if (i10 == 0) {
            lo3 lo3Var = this.f47675i;
            this.f47674h = 1;
            if (lo3Var.m52376u(this) == objM10689f) {
                return objM10689f;
            }
        }
        return C20221e0.f100007a;
    }
}
