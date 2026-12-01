package p345g4;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import p472m3.InterfaceC15886n0;
import p472m3.InterfaceC15891q;
import p631t2.C18615i0;

/* JADX INFO: renamed from: g4.s */
/* JADX INFO: loaded from: classes.dex */
public final class C13845s {

    /* JADX INFO: renamed from: a */
    public static final int[] f76984a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    public static boolean m73528a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f76984a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC15886n0 m73529b(InterfaceC15891q interfaceC15891q) throws IOException {
        return m73530c(interfaceC15891q, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[RETURN] */
    /* JADX INFO: renamed from: c */
    public static InterfaceC15886n0 m73530c(InterfaceC15891q interfaceC15891q, boolean z10, boolean z11) throws IOException {
        InterfaceC15886n0 interfaceC15886n0;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        long length = interfaceC15891q.getLength();
        long j10 = -1;
        long j11 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (length != -1 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j11 = length;
        }
        int i13 = (int) j11;
        C18615i0 c18615i0 = new C18615i0(64);
        int i14 = 0;
        int i15 = 0;
        boolean z12 = false;
        while (true) {
            if (i15 < i13) {
                c18615i0.m90107W(8);
                boolean z13 = true;
                if (interfaceC15891q.mo81218b(c18615i0.m90119f(), i14, 8, true)) {
                    long jM90098N = c18615i0.m90098N();
                    int iM90132u = c18615i0.m90132u();
                    if (jM90098N == 1) {
                        j10 = j10;
                        interfaceC15891q.mo81226k(c18615i0.m90119f(), 8, 8);
                        i11 = 16;
                        c18615i0.m90110Z(16);
                        jM90098N = c18615i0.m90089E();
                        i15 = i15;
                    } else {
                        j10 = j10;
                        if (jM90098N == 0) {
                            long length2 = interfaceC15891q.getLength();
                            if (length2 != j10) {
                                jM90098N = (length2 - interfaceC15891q.mo81221f()) + ((long) 8);
                            }
                        }
                        i11 = 8;
                    }
                    long j12 = jM90098N;
                    long j13 = i11;
                    if (j12 < j13) {
                        return new C13827a(iM90132u, j12, i11);
                    }
                    int i16 = i15 + i11;
                    interfaceC15886n0 = null;
                    if (iM90132u == 1836019574) {
                        i13 += (int) j12;
                        if (length != -1 && i13 > length) {
                            i13 = (int) length;
                        }
                        i15 = i16;
                        i14 = 0;
                    } else if (iM90132u == 1836019558 || iM90132u == 1836475768) {
                        i10 = 1;
                    } else {
                        if (iM90132u == 1835295092) {
                            z12 = true;
                        }
                        long j14 = length;
                        if ((((long) i16) + j12) - j13 >= i13) {
                            i10 = 0;
                        } else {
                            int i17 = (int) (j12 - j13);
                            i15 = i16 + i17;
                            if (iM90132u != 1718909296) {
                                i12 = 0;
                                if (i17 != 0) {
                                    interfaceC15891q.mo81222g(i17);
                                }
                            } else {
                                if (i17 < 8) {
                                    return new C13827a(iM90132u, i17, 8);
                                }
                                c18615i0.m90107W(i17);
                                i12 = 0;
                                interfaceC15891q.mo81226k(c18615i0.m90119f(), 0, i17);
                                int iM90132u2 = c18615i0.m90132u();
                                if (m73528a(iM90132u2, z11)) {
                                    z12 = true;
                                }
                                c18615i0.m90114b0(4);
                                int iM90111a = c18615i0.m90111a() / 4;
                                if (!z12 && iM90111a > 0) {
                                    iArr = new int[iM90111a];
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 >= iM90111a) {
                                            z13 = z12;
                                            break;
                                        }
                                        int iM90132u3 = c18615i0.m90132u();
                                        iArr[i18] = iM90132u3;
                                        if (m73528a(iM90132u3, z11)) {
                                            break;
                                        }
                                        i18++;
                                    }
                                } else {
                                    z13 = z12;
                                    iArr = null;
                                }
                                if (!z13) {
                                    return new C13850x(iM90132u2, iArr);
                                }
                                z12 = z13;
                            }
                            i14 = i12;
                            length = j14;
                        }
                    }
                }
                if (!z12) {
                    return C13841o.f76971a;
                }
                if (z10 != i10) {
                    return i10 != 0 ? C13835i.f76930b : C13835i.f76931c;
                }
                return interfaceC15886n0;
            }
            interfaceC15886n0 = null;
            i10 = i14;
            if (!z12) {
                return C13841o.f76971a;
            }
            if (z10 != i10) {
                if (i10 != 0) {
                }
            }
            return interfaceC15886n0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC15886n0 m73531d(InterfaceC15891q interfaceC15891q, boolean z10) throws IOException {
        return m73530c(interfaceC15891q, false, z10);
    }
}
