package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p024b2.InterfaceC1467k;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes4.dex */
public final class gn3 implements InterfaceC1467k {

    /* JADX INFO: renamed from: a */
    public static final gn3 f48424a = new gn3();

    /* JADX INFO: renamed from: b */
    public static final dn3 f48425b;

    static {
        dn3 dn3VarM48286i0 = dn3.m48286i0();
        dn3VarM48286i0.getClass();
        f48425b = dn3VarM48286i0;
    }

    @Override // p024b2.InterfaceC1467k
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo7764a() {
        return f48425b;
    }

    @Override // p024b2.InterfaceC1467k
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object mo7765b(Object obj, OutputStream outputStream, InterfaceC2014e interfaceC2014e) throws IOException {
        ((dn3) obj).mo51685c(outputStream);
        return C20221e0.f100007a;
    }

    @Override // p024b2.InterfaceC1467k
    /* JADX INFO: renamed from: c */
    public final Object mo7766c(InputStream inputStream, InterfaceC2014e interfaceC2014e) {
        try {
            dn3 dn3VarM48285h0 = dn3.m48285h0(inputStream);
            dn3VarM48285h0.getClass();
            return dn3VarM48285h0;
        } catch (Exception unused) {
            return f48425b;
        }
    }
}
