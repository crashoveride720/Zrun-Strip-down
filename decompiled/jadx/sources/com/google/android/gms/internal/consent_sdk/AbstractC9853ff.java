package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ff */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9853ff extends AbstractC10032oe {

    /* JADX INFO: renamed from: b */
    public static final Logger f61763b = Logger.getLogger(AbstractC9853ff.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f61764c = C9936ji.m59138C();

    /* JADX INFO: renamed from: a */
    public Object f61765a;

    public /* synthetic */ AbstractC9853ff(C9832ef c9832ef) {
    }

    /* JADX INFO: renamed from: b */
    public static int m58999b(InterfaceC9792ch interfaceC9792ch) {
        int iMo58938O0 = interfaceC9792ch.mo58938O0();
        return m59001d(iMo58938O0) + iMo58938O0;
    }

    /* JADX INFO: renamed from: c */
    public static int m59000c(String str) {
        int length;
        try {
            length = C9976li.m59193b(str);
        } catch (C9956ki unused) {
            length = str.getBytes(C9833eg.f61743a).length;
        }
        return m59001d(length) + length;
    }

    /* JADX INFO: renamed from: d */
    public static int m59001d(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: e */
    public static int m59002e(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo58898A(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: B */
    public abstract void mo58899B(int i10) throws IOException;

    /* JADX INFO: renamed from: C */
    public abstract void mo58900C(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: D */
    public abstract void mo58901D(long j10) throws IOException;

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC10032oe
    /* JADX INFO: renamed from: a */
    public abstract void mo58903a(byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: f */
    public final void m59004f(String str, C9956ki c9956ki) throws IOException {
        f61763b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c9956ki);
        byte[] bytes = str.getBytes(C9833eg.f61743a);
        try {
            int length = bytes.length;
            mo58899B(length);
            mo58903a(bytes, 0, length);
        } catch (IndexOutOfBoundsException e10) {
            throw new C9790cf(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo58904h() throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract void mo58905i(byte b10) throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract void mo58906j(int i10, boolean z10) throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract void mo58907k(byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract int mo58878l();

    /* JADX INFO: renamed from: m */
    public abstract void mo58908m(int i10, AbstractC10192we abstractC10192we) throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract void mo58909n(AbstractC10192we abstractC10192we) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract void mo58910o(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract void mo58911p(int i10) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract void mo58912q(int i10, long j10) throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo58913r(long j10) throws IOException;

    /* JADX INFO: renamed from: s */
    public abstract void mo58914s(int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract void mo58915t(int i10) throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract void mo58916u(InterfaceC9792ch interfaceC9792ch) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract void mo58917v(int i10, InterfaceC9792ch interfaceC9792ch) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo58918w(int i10, AbstractC10192we abstractC10192we) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo58919x(int i10, String str) throws IOException;

    /* JADX INFO: renamed from: y */
    public abstract void mo58920y(String str) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo58921z(int i10, int i11) throws IOException;

    public AbstractC9853ff() {
        throw null;
    }
}
