package p330fc;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import p456ld.C15681b0;
import p754yb.InterfaceC20590i;

/* JADX INFO: renamed from: fc.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C13651n {

    /* JADX INFO: renamed from: a */
    public static final int[] f76330a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: a */
    public static boolean m72860a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f76330a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m72861b(InterfaceC20590i interfaceC20590i) throws IOException {
        return m72862c(interfaceC20590i, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m72862c(InterfaceC20590i interfaceC20590i, boolean z10, boolean z11) throws IOException {
        boolean z12;
        int i10;
        long length = interfaceC20590i.getLength();
        long j10 = -1;
        int i11 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j11 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        if (i11 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j11 = length;
        }
        int i12 = (int) j11;
        C15681b0 c15681b0 = new C15681b0(64);
        int i13 = 0;
        int i14 = 0;
        boolean z13 = false;
        while (true) {
            if (i14 < i12) {
                c15681b0.m80430L(8);
                if (interfaceC20590i.mo97089b(c15681b0.m80439d(), i13, 8, true)) {
                    long jM80424F = c15681b0.m80424F();
                    int iM80449n = c15681b0.m80449n();
                    if (jM80424F == 1) {
                        interfaceC20590i.mo97096k(c15681b0.m80439d(), 8, 8);
                        c15681b0.m80433O(16);
                        i10 = 16;
                        jM80424F = c15681b0.m80458w();
                    } else {
                        if (jM80424F == 0) {
                            long length2 = interfaceC20590i.getLength();
                            if (length2 != j10) {
                                jM80424F = (length2 - interfaceC20590i.mo9212f()) + ((long) 8);
                            }
                        }
                        i10 = 8;
                    }
                    long j12 = i10;
                    if (jM80424F < j12) {
                        return i13;
                    }
                    int i15 = i14 + i10;
                    boolean z14 = i13;
                    if (iM80449n == 1836019574) {
                        i12 += (int) jM80424F;
                        if (i11 != 0 && i12 > length) {
                            i12 = (int) length;
                        }
                        i14 = i15;
                        i13 = z14 ? 1 : 0;
                        j10 = -1;
                    } else {
                        if (iM80449n == 1836019558 || iM80449n == 1836475768) {
                            z12 = true;
                            return z13 && z10 == z12;
                        }
                        int i16 = i11;
                        if ((((long) i15) + jM80424F) - j12 < i12) {
                            int i17 = (int) (jM80424F - j12);
                            i14 = i15 + i17;
                            if (iM80449n == 1718909296) {
                                if (i17 < 8) {
                                    return z14;
                                }
                                c15681b0.m80430L(i17);
                                interfaceC20590i.mo97096k(c15681b0.m80439d(), z14 ? 1 : 0, i17);
                                int i18 = i17 / 4;
                                for (int i19 = 0; i19 < i18; i19++) {
                                    if (i19 != 1) {
                                        if (m72860a(c15681b0.m80449n(), z11)) {
                                            z13 = true;
                                            break;
                                        }
                                    } else {
                                        c15681b0.m80435Q(4);
                                    }
                                }
                                if (!z13) {
                                    return false;
                                }
                            } else if (i17 != 0) {
                                interfaceC20590i.mo97092g(i17);
                            }
                            i11 = i16;
                            j10 = -1;
                            i13 = 0;
                        }
                    }
                }
            }
            z12 = false;
            if (z13) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m72863d(InterfaceC20590i interfaceC20590i, boolean z10) throws IOException {
        return m72862c(interfaceC20590i, false, z10);
    }
}
