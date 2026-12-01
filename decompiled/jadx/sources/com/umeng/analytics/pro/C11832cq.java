package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cq */
/* JADX INFO: loaded from: classes3.dex */
public class C11832cq {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f67245a;

    /* JADX INFO: renamed from: b */
    private final C11862ds f67246b;

    /* JADX INFO: renamed from: c */
    private AbstractC11850dg f67247c;

    public C11832cq(InterfaceC11852di interfaceC11852di) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f67245a = byteArrayOutputStream;
        C11862ds c11862ds = new C11862ds(byteArrayOutputStream);
        this.f67246b = c11862ds;
        this.f67247c = interfaceC11852di.mo64986a(c11862ds);
    }

    /* JADX INFO: renamed from: a */
    public String m64904a(InterfaceC11823ch interfaceC11823ch, String str) throws C11829cn {
        try {
            return new String(m64905a(interfaceC11823ch), str);
        } catch (UnsupportedEncodingException unused) {
            throw new C11829cn("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m64906b(InterfaceC11823ch interfaceC11823ch) throws C11829cn {
        return new String(m64905a(interfaceC11823ch));
    }

    public C11832cq() {
        this(new C11844da.a());
    }

    /* JADX INFO: renamed from: a */
    public byte[] m64905a(InterfaceC11823ch interfaceC11823ch) throws C11829cn {
        this.f67245a.reset();
        interfaceC11823ch.write(this.f67247c);
        return this.f67245a.toByteArray();
    }
}
