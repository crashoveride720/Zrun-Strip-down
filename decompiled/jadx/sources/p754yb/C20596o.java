package p754yb;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p456ld.C15679a0;
import p456ld.C15681b0;
import p514oc.C16743b;
import p614rp.C18246q0;
import p640tb.C18798j2;

/* JADX INFO: renamed from: yb.o */
/* JADX INFO: loaded from: classes3.dex */
public final class C20596o {

    /* JADX INFO: renamed from: yb.o$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public C20598q f101343a;

        public a(C20598q c20598q) {
            this.f101343a = c20598q;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m97124a(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(4);
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 4);
        return c15681b0.m80424F() == 1716281667;
    }

    /* JADX INFO: renamed from: b */
    public static int m97125b(InterfaceC20590i interfaceC20590i) throws IOException {
        interfaceC20590i.mo97090d();
        C15681b0 c15681b0 = new C15681b0(2);
        interfaceC20590i.mo97096k(c15681b0.m80439d(), 0, 2);
        int iM80428J = c15681b0.m80428J();
        if ((iM80428J >> 2) == 16382) {
            interfaceC20590i.mo97090d();
            return iM80428J;
        }
        interfaceC20590i.mo97090d();
        throw C18798j2.m91184a("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata m97126c(InterfaceC20590i interfaceC20590i, boolean z10) throws Throwable {
        Metadata metadataM97149a = new C20601t().m97149a(interfaceC20590i, z10 ? null : C16743b.f86979b);
        if (metadataM97149a == null || metadataM97149a.length() == 0) {
            return null;
        }
        return metadataM97149a;
    }

    /* JADX INFO: renamed from: d */
    public static Metadata m97127d(InterfaceC20590i interfaceC20590i, boolean z10) throws Throwable {
        interfaceC20590i.mo97090d();
        long jMo9212f = interfaceC20590i.mo9212f();
        Metadata metadataM97126c = m97126c(interfaceC20590i, z10);
        interfaceC20590i.mo97094i((int) (interfaceC20590i.mo9212f() - jMo9212f));
        return metadataM97126c;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m97128e(InterfaceC20590i interfaceC20590i, a aVar) throws IOException {
        interfaceC20590i.mo97090d();
        C15679a0 c15679a0 = new C15679a0(new byte[4]);
        interfaceC20590i.mo97096k(c15679a0.f83766a, 0, 4);
        boolean zM80404g = c15679a0.m80404g();
        int iM80405h = c15679a0.m80405h(7);
        int iM80405h2 = c15679a0.m80405h(24) + 4;
        if (iM80405h == 0) {
            aVar.f101343a = m97131h(interfaceC20590i);
            return zM80404g;
        }
        C20598q c20598q = aVar.f101343a;
        if (c20598q == null) {
            C18246q0.m88765a();
            return false;
        }
        if (iM80405h == 3) {
            aVar.f101343a = c20598q.m97138b(m97130g(interfaceC20590i, iM80405h2));
            return zM80404g;
        }
        if (iM80405h == 4) {
            aVar.f101343a = c20598q.m97139c(m97133j(interfaceC20590i, iM80405h2));
            return zM80404g;
        }
        if (iM80405h != 6) {
            interfaceC20590i.mo97094i(iM80405h2);
            return zM80404g;
        }
        C15681b0 c15681b0 = new C15681b0(iM80405h2);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, iM80405h2);
        c15681b0.m80435Q(4);
        aVar.f101343a = c20598q.m97137a(AbstractC15407z.m79720D(PictureFrame.fromPictureBlock(c15681b0)));
        return zM80404g;
    }

    /* JADX INFO: renamed from: f */
    public static C20598q.a m97129f(C15681b0 c15681b0) {
        c15681b0.m80435Q(1);
        int iM80425G = c15681b0.m80425G();
        long jM80440e = ((long) c15681b0.m80440e()) + ((long) iM80425G);
        int i10 = iM80425G / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jM80458w = c15681b0.m80458w();
            if (jM80458w == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jM80458w;
            jArrCopyOf2[i11] = c15681b0.m80458w();
            c15681b0.m80435Q(2);
        }
        c15681b0.m80435Q((int) (jM80440e - ((long) c15681b0.m80440e())));
        return new C20598q.a(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: g */
    public static C20598q.a m97130g(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        C15681b0 c15681b0 = new C15681b0(i10);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, i10);
        return m97129f(c15681b0);
    }

    /* JADX INFO: renamed from: h */
    public static C20598q m97131h(InterfaceC20590i interfaceC20590i) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC20590i.readFully(bArr, 0, 38);
        return new C20598q(bArr, 4);
    }

    /* JADX INFO: renamed from: i */
    public static void m97132i(InterfaceC20590i interfaceC20590i) throws IOException {
        C15681b0 c15681b0 = new C15681b0(4);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, 4);
        if (c15681b0.m80424F() != 1716281667) {
            throw C18798j2.m91184a("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: j */
    public static List<String> m97133j(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        C15681b0 c15681b0 = new C15681b0(i10);
        interfaceC20590i.readFully(c15681b0.m80439d(), 0, i10);
        c15681b0.m80435Q(4);
        return Arrays.asList(C20583b0.m97080j(c15681b0, false, false).f101287b);
    }
}
