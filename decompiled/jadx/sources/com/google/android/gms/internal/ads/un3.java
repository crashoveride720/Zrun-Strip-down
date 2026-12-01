package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: loaded from: classes4.dex */
public final class un3 extends AbstractC13442m implements InterfaceC16571p {
    public un3(InterfaceC2014e interfaceC2014e) {
        super(2, interfaceC2014e);
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
        return new un3(interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((un3) create((dn3) obj, (InterfaceC2014e) obj2)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2524c.m10689f();
        C20234p.m95621b(obj);
        dn3 dn3VarM48286i0 = dn3.m48286i0();
        dn3VarM48286i0.getClass();
        return dn3VarM48286i0;
    }
}
