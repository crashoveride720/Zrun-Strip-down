package com.efs.sdk.net.p246a.p247a;

import java.io.ByteArrayOutputStream;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.efs.sdk.net.a.a.h */
/* JADX INFO: loaded from: classes3.dex */
public final class C8479h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8477f f41278a;

    /* JADX INFO: renamed from: b */
    public ByteArrayOutputStream f41279b;

    /* JADX INFO: renamed from: c */
    public C8472a f41280c;

    /* JADX INFO: renamed from: d */
    private final String f41281d;

    public C8479h(InterfaceC8477f interfaceC8477f, String str) {
        this.f41278a = interfaceC8477f;
        this.f41281d = str;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44779a() {
        return this.f41279b != null;
    }

    /* JADX INFO: renamed from: b */
    public final void m44780b() {
        if (m44779a()) {
            return;
        }
        C18248r0.m88772a("No body found; has createBodySink been called?");
    }
}
