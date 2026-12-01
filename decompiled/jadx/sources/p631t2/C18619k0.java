package p631t2;

import p593r2.InterfaceC17987o;

/* JADX INFO: renamed from: t2.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C18619k0 {
    /* JADX INFO: renamed from: a */
    public static long m90176a(InterfaceC17987o interfaceC17987o, long j10) {
        long j11 = 0;
        double dMin = 0.0d;
        while (j11 < j10) {
            long jMo87721b = interfaceC17987o.mo87721b(j11);
            if (jMo87721b == -9223372036854775807L) {
                jMo87721b = Long.MAX_VALUE;
            }
            dMin += (Math.min(jMo87721b, j10) - j11) / ((double) interfaceC17987o.mo87720a(j11));
            j11 = jMo87721b;
        }
        return (long) Math.floor(dMin);
    }

    /* JADX INFO: renamed from: b */
    public static long m90177b(InterfaceC17987o interfaceC17987o, long j10, int i10) {
        C18598a.m90012a(j10 >= 0);
        C18598a.m90012a(i10 > 0);
        long jMo87721b = interfaceC17987o.mo87721b(C18643w0.m90391U0(j10, i10));
        if (jMo87721b == -9223372036854775807L) {
            return -1L;
        }
        return C18643w0.m90356D(jMo87721b, i10);
    }

    /* JADX INFO: renamed from: c */
    public static float m90178c(InterfaceC17987o interfaceC17987o, long j10, int i10) {
        C18598a.m90012a(j10 >= 0);
        C18598a.m90012a(i10 > 0);
        return interfaceC17987o.mo87720a(C18643w0.m90391U0(j10, i10));
    }
}
