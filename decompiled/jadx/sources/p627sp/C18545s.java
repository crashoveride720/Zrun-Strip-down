package p627sp;

import android.support.v4.media.session.PlaybackStateCompat;
import ao.C1301a;
import com.baidu.p055ar.C2923a0;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15508i0;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p614rp.AbstractC18245q;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18223f1;
import p614rp.C18238m0;
import p614rp.InterfaceC18235l;
import p687vo.C19601a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20795m0;

/* JADX INFO: renamed from: sp.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C18545s {

    /* JADX INFO: renamed from: sp.s$a */
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a(((C18538l) t10).m89892b(), ((C18538l) t11).m89892b());
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m89904a(C18538l c18538l) {
        c18538l.getClass();
        return true;
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Integer] */
    /* JADX INFO: renamed from: b */
    public static C20221e0 m89905b(InterfaceC18235l interfaceC18235l, C15510j0 c15510j0, C15510j0 c15510j1, C15510j0 c15510j2, int i10, long j10) throws IOException {
        if (i10 == 21589) {
            if (j10 < 1) {
                C2923a0.m12816a("bad zip: extended timestamp extra too short");
                return null;
            }
            byte b10 = interfaceC18235l.readByte();
            boolean z10 = (b10 & 1) == 1;
            boolean z11 = (b10 & 2) == 2;
            boolean z12 = (b10 & 4) == 4;
            long j11 = z10 ? 5L : 1L;
            if (z11) {
                j11 += 4;
            }
            if (z12) {
                j11 += 4;
            }
            if (j10 < j11) {
                C2923a0.m12816a("bad zip: extended timestamp extra too short");
                return null;
            }
            if (z10) {
                c15510j0.f83335a = Integer.valueOf(interfaceC18235l.mo88646j1());
            }
            if (z11) {
                c15510j1.f83335a = Integer.valueOf(interfaceC18235l.mo88646j1());
            }
            if (z12) {
                c15510j2.f83335a = Integer.valueOf(interfaceC18235l.mo88646j1());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Long] */
    /* JADX INFO: renamed from: c */
    public static C20221e0 m89906c(C15510j0 c15510j0, InterfaceC18235l interfaceC18235l, C15510j0 c15510j1, C15510j0 c15510j2, int i10, long j10) throws IOException {
        if (i10 == 1) {
            if (c15510j0.f83335a != 0) {
                C2923a0.m12816a("bad zip: NTFS extra attribute tag 0x0001 repeated");
                return null;
            }
            if (j10 != 24) {
                C2923a0.m12816a("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                return null;
            }
            c15510j0.f83335a = Long.valueOf(interfaceC18235l.mo88650l0());
            c15510j1.f83335a = Long.valueOf(interfaceC18235l.mo88650l0());
            c15510j2.f83335a = Long.valueOf(interfaceC18235l.mo88650l0());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m89907d(C15504g0 c15504g0, long j10, C15508i0 c15508i0, final InterfaceC18235l interfaceC18235l, C15508i0 c15508i1, C15508i0 c15508i2, final C15510j0 c15510j0, final C15510j0 c15510j1, final C15510j0 c15510j2, int i10, long j11) throws IOException {
        if (i10 != 1) {
            if (i10 == 10) {
                if (j11 < 4) {
                    C2923a0.m12816a("bad zip: NTFS extra too short");
                    return null;
                }
                interfaceC18235l.skip(4L);
                m89916m(interfaceC18235l, (int) (j11 - 4), new InterfaceC16571p() { // from class: sp.r
                    @Override // no.InterfaceC16571p
                    public final Object invoke(Object obj, Object obj2) {
                        return C18545s.m89906c(c15510j0, interfaceC18235l, c15510j1, c15510j2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (c15504g0.f83328a) {
                C2923a0.m12816a("bad zip: zip64 extra repeated");
                return null;
            }
            c15504g0.f83328a = true;
            if (j11 < j10) {
                C2923a0.m12816a("bad zip: zip64 extra too short");
                return null;
            }
            long jMo88650l0 = c15508i0.f83334a;
            if (jMo88650l0 == 4294967295L) {
                jMo88650l0 = interfaceC18235l.mo88650l0();
            }
            c15508i0.f83334a = jMo88650l0;
            c15508i1.f83334a = c15508i1.f83334a == 4294967295L ? interfaceC18235l.mo88650l0() : 0L;
            c15508i2.f83334a = c15508i2.f83334a == 4294967295L ? interfaceC18235l.mo88650l0() : 0L;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e */
    public static final Map<C18238m0, C18538l> m89908e(List<C18538l> list) {
        C18238m0 c18238m0M88703e = C18238m0.a.m88703e(C18238m0.f93349b, WatchConstant.FAT_FS_ROOT, false, 1, null);
        Map<C18238m0, C18538l> mapM97647m = C20795m0.m97647m(C20238t.m95628a(c18238m0M88703e, new C18538l(c18238m0M88703e, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (C18538l c18538l : C20771a0.m97555u0(list, new a())) {
            if (mapM97647m.put(c18538l.m89892b(), c18538l) == null) {
                while (true) {
                    C18238m0 c18238m0M88696g = c18538l.m89892b().m88696g();
                    if (c18238m0M88696g == null) {
                        break;
                    }
                    C18538l c18538l2 = mapM97647m.get(c18238m0M88696g);
                    if (c18538l2 != null) {
                        c18538l2.m89893c().add(c18538l.m89892b());
                        break;
                    }
                    C18538l c18538l3 = new C18538l(c18238m0M88696g, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                    mapM97647m.put(c18238m0M88696g, c18538l3);
                    c18538l3.m89893c().add(c18538l.m89892b());
                    c18538l = c18538l3;
                }
            }
        }
        return mapM97647m;
    }

    /* JADX INFO: renamed from: f */
    public static final Long m89909f(int i10, int i11) {
        if (i11 == -1) {
            return null;
        }
        return Long.valueOf(C18546t.m89921a(((i10 >> 9) & 127) + 1980, (i10 >> 5) & 15, i10 & 31, (i11 >> 11) & 31, (i11 >> 5) & 63, (i11 & 31) << 1));
    }

    /* JADX INFO: renamed from: g */
    public static final long m89910g(long j10) {
        return (j10 / ((long) 10000)) - 11644473600000L;
    }

    /* JADX INFO: renamed from: h */
    public static final String m89911h(int i10) {
        StringBuilder sb2 = new StringBuilder("0x");
        String string = Integer.toString(i10, C19601a.m93794a(16));
        string.getClass();
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static final C18223f1 m89912i(C18238m0 c18238m0, AbstractC18249s abstractC18249s, InterfaceC16567l<? super C18538l, Boolean> interfaceC16567l) throws IllegalAccessException, IOException, InvocationTargetException {
        Throwable th2;
        Throwable th3;
        Throwable th4;
        c18238m0.getClass();
        abstractC18249s.getClass();
        interfaceC16567l.getClass();
        AbstractC18245q abstractC18245qMo88543Z = abstractC18249s.mo88543Z(c18238m0);
        try {
            long size = abstractC18245qMo88543Z.size() - ((long) 22);
            if (size < 0) {
                throw new IOException("not a zip: size=" + abstractC18245qMo88543Z.size());
            }
            long jMax = Math.max(size - PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, 0L);
            do {
                InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(size));
                try {
                    if (interfaceC18235lM88561d.mo88646j1() == 101010256) {
                        C18533g c18533gM89915l = m89915l(interfaceC18235lM88561d);
                        String strMo88668y0 = interfaceC18235lM88561d.mo88668y0(c18533gM89915l.m89875b());
                        interfaceC18235lM88561d.close();
                        long j10 = size - ((long) 20);
                        Throwable th5 = null;
                        if (j10 > 0) {
                            InterfaceC18235l interfaceC18235lM88561d2 = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(j10));
                            try {
                                if (interfaceC18235lM88561d2.mo88646j1() == 117853008) {
                                    int iMo88646j1 = interfaceC18235lM88561d2.mo88646j1();
                                    long jMo88650l0 = interfaceC18235lM88561d2.mo88650l0();
                                    if (interfaceC18235lM88561d2.mo88646j1() != 1 || iMo88646j1 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    InterfaceC18235l interfaceC18235lM88561d3 = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(jMo88650l0));
                                    try {
                                        int iMo88646j2 = interfaceC18235lM88561d3.mo88646j1();
                                        if (iMo88646j2 != 101075792) {
                                            throw new IOException("bad zip: expected " + m89911h(101075792) + " but was " + m89911h(iMo88646j2));
                                        }
                                        c18533gM89915l = m89919p(interfaceC18235lM88561d3, c18533gM89915l);
                                        C20221e0 c20221e0 = C20221e0.f100007a;
                                        if (interfaceC18235lM88561d3 != null) {
                                            try {
                                                interfaceC18235lM88561d3.close();
                                            } catch (Throwable th6) {
                                                th4 = th6;
                                            }
                                        }
                                        th4 = null;
                                        if (th4 != null) {
                                            throw th4;
                                        }
                                    } catch (Throwable th7) {
                                        if (interfaceC18235lM88561d3 != null) {
                                            try {
                                                interfaceC18235lM88561d3.close();
                                                C20221e0 c20221e1 = C20221e0.f100007a;
                                            } catch (Throwable th8) {
                                                try {
                                                    C20220e.m95598a(th7, th8);
                                                } catch (Throwable th9) {
                                                    th2 = th9;
                                                    c18533gM89915l = c18533gM89915l;
                                                    if (interfaceC18235lM88561d2 != null) {
                                                        try {
                                                            interfaceC18235lM88561d2.close();
                                                            C20221e0 c20221e2 = C20221e0.f100007a;
                                                        } catch (Throwable th10) {
                                                            C20220e.m95598a(th2, th10);
                                                        }
                                                    }
                                                    th3 = th2;
                                                }
                                            }
                                        }
                                        th4 = th7;
                                        c18533gM89915l = c18533gM89915l;
                                    }
                                }
                                C20221e0 c20221e3 = C20221e0.f100007a;
                                if (interfaceC18235lM88561d2 != null) {
                                    try {
                                        interfaceC18235lM88561d2.close();
                                    } catch (Throwable th11) {
                                        th3 = th11;
                                    }
                                }
                                th3 = null;
                            } catch (Throwable th12) {
                                th2 = th12;
                            }
                            if (th3 != null) {
                                throw th3;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        InterfaceC18235l interfaceC18235lM88561d4 = C18219e0.m88561d(abstractC18245qMo88543Z.m88762F(c18533gM89915l.m89874a()));
                        try {
                            long jM89876c = c18533gM89915l.m89876c();
                            for (long j11 = 0; j11 < jM89876c; j11++) {
                                C18538l c18538lM89914k = m89914k(interfaceC18235lM88561d4);
                                if (c18538lM89914k.m89899i() >= c18533gM89915l.m89874a()) {
                                    throw new IOException("bad zip: local file header offset >= central directory offset");
                                }
                                if (interfaceC16567l.invoke(c18538lM89914k).booleanValue()) {
                                    arrayList.add(c18538lM89914k);
                                }
                            }
                            C20221e0 c20221e4 = C20221e0.f100007a;
                            if (interfaceC18235lM88561d4 != null) {
                                try {
                                    interfaceC18235lM88561d4.close();
                                } catch (Throwable th13) {
                                    th5 = th13;
                                }
                            }
                        } catch (Throwable th14) {
                            if (interfaceC18235lM88561d4 != null) {
                                try {
                                    interfaceC18235lM88561d4.close();
                                    C20221e0 c20221e5 = C20221e0.f100007a;
                                } catch (Throwable th15) {
                                    C20220e.m95598a(th14, th15);
                                }
                            }
                            th5 = th14;
                        }
                        if (th5 != null) {
                            throw th5;
                        }
                        C18223f1 c18223f1 = new C18223f1(c18238m0, abstractC18249s, m89908e(arrayList), strMo88668y0);
                        if (abstractC18245qMo88543Z != null) {
                            try {
                                abstractC18245qMo88543Z.close();
                                C20221e0 c20221e6 = C20221e0.f100007a;
                            } catch (Throwable unused) {
                            }
                        }
                        return c18223f1;
                    }
                    interfaceC18235lM88561d.close();
                    size--;
                } catch (Throwable th16) {
                    interfaceC18235lM88561d.close();
                    throw th16;
                }
            } while (size >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th17) {
            if (abstractC18245qMo88543Z == null) {
                throw th17;
            }
            try {
                abstractC18245qMo88543Z.close();
                C20221e0 c20221e7 = C20221e0.f100007a;
                throw th17;
            } catch (Throwable th18) {
                C20220e.m95598a(th17, th18);
                throw th17;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C18223f1 m89913j(C18238m0 c18238m0, AbstractC18249s abstractC18249s, InterfaceC16567l interfaceC16567l, int i10, Object obj) throws IOException {
        if ((i10 & 4) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: sp.p
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C18545s.m89904a((C18538l) obj2));
                }
            };
        }
        return m89912i(c18238m0, abstractC18249s, interfaceC16567l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public static final C18538l m89914k(final InterfaceC18235l interfaceC18235l) throws IOException {
        interfaceC18235l.getClass();
        int iMo88646j1 = interfaceC18235l.mo88646j1();
        if (iMo88646j1 != 33639248) {
            throw new IOException("bad zip: expected " + m89911h(33639248) + " but was " + m89911h(iMo88646j1));
        }
        interfaceC18235l.skip(4L);
        short sMo88645j0 = interfaceC18235l.mo88645j0();
        int i10 = sMo88645j0 & 65535;
        if ((sMo88645j0 & 1) != 0) {
            C18540n.m89903a("unsupported zip: general purpose bit flag=", m89911h(i10));
            return null;
        }
        int iMo88645j0 = interfaceC18235l.mo88645j0() & 65535;
        int iMo88645j1 = interfaceC18235l.mo88645j0() & 65535;
        int iMo88645j2 = interfaceC18235l.mo88645j0() & 65535;
        long jMo88646j1 = ((long) interfaceC18235l.mo88646j1()) & 4294967295L;
        final C15508i0 c15508i0 = new C15508i0();
        c15508i0.f83334a = ((long) interfaceC18235l.mo88646j1()) & 4294967295L;
        final C15508i0 c15508i1 = new C15508i0();
        c15508i1.f83334a = ((long) interfaceC18235l.mo88646j1()) & 4294967295L;
        int iMo88645j3 = interfaceC18235l.mo88645j0() & 65535;
        int iMo88645j4 = interfaceC18235l.mo88645j0() & 65535;
        int iMo88645j5 = interfaceC18235l.mo88645j0() & 65535;
        interfaceC18235l.skip(8L);
        final C15508i0 c15508i2 = new C15508i0();
        c15508i2.f83334a = ((long) interfaceC18235l.mo88646j1()) & 4294967295L;
        String strMo88668y0 = interfaceC18235l.mo88668y0(iMo88645j3);
        if (C19614g0.m93893Z(strMo88668y0, (char) 0, false, 2, null)) {
            C2923a0.m12816a("bad zip: filename contains 0x00");
            return null;
        }
        long j10 = c15508i1.f83334a == 4294967295L ? 8 : 0L;
        if (c15508i0.f83334a == 4294967295L) {
            j10 += (long) 8;
        }
        if (c15508i2.f83334a == 4294967295L) {
            j10 += (long) 8;
        }
        final long j11 = j10;
        final C15510j0 c15510j0 = new C15510j0();
        final C15510j0 c15510j1 = new C15510j0();
        final C15510j0 c15510j2 = new C15510j0();
        final C15504g0 c15504g0 = new C15504g0();
        m89916m(interfaceC18235l, iMo88645j4, new InterfaceC16571p() { // from class: sp.o
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C18545s.m89907d(c15504g0, j11, c15508i1, interfaceC18235l, c15508i0, c15508i2, c15510j0, c15510j1, c15510j2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j11 <= 0 || c15504g0.f83328a) {
            return new C18538l(C18238m0.a.m88703e(C18238m0.f93349b, WatchConstant.FAT_FS_ROOT, false, 1, null).m88698l(strMo88668y0), C19606c0.m93814G(strMo88668y0, WatchConstant.FAT_FS_ROOT, false, 2, null), interfaceC18235l.mo88668y0(iMo88645j5), jMo88646j1, c15508i0.f83334a, c15508i1.f83334a, iMo88645j0, c15508i2.f83334a, iMo88645j2, iMo88645j1, (Long) c15510j0.f83335a, (Long) c15510j1.f83335a, (Long) c15510j2.f83335a, null, null, null, 57344, null);
        }
        C2923a0.m12816a("bad zip: zip64 extra required but absent");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final C18533g m89915l(InterfaceC18235l interfaceC18235l) throws IOException {
        int iMo88645j0 = interfaceC18235l.mo88645j0() & 65535;
        int iMo88645j1 = interfaceC18235l.mo88645j0() & 65535;
        long jMo88645j0 = interfaceC18235l.mo88645j0() & 65535;
        if (jMo88645j0 == (interfaceC18235l.mo88645j0() & 65535) && iMo88645j0 == 0 && iMo88645j1 == 0) {
            interfaceC18235l.skip(4L);
            return new C18533g(jMo88645j0, 4294967295L & ((long) interfaceC18235l.mo88646j1()), interfaceC18235l.mo88645j0() & 65535);
        }
        C2923a0.m12816a("unsupported zip: spanned");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final void m89916m(InterfaceC18235l interfaceC18235l, int i10, InterfaceC16571p<? super Integer, ? super Long, C20221e0> interfaceC16571p) throws IOException {
        long j10 = i10;
        while (j10 != 0) {
            if (j10 < 4) {
                C2923a0.m12816a("bad zip: truncated header in extra field");
                return;
            }
            int iMo88645j0 = interfaceC18235l.mo88645j0() & 65535;
            long jMo88645j0 = ((long) interfaceC18235l.mo88645j0()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
            long j11 = j10 - ((long) 4);
            if (j11 < jMo88645j0) {
                C2923a0.m12816a("bad zip: truncated value in extra field");
                return;
            }
            interfaceC18235l.mo88659s0(jMo88645j0);
            long size = interfaceC18235l.mo88656q().size();
            interfaceC16571p.invoke(Integer.valueOf(iMo88645j0), Long.valueOf(jMo88645j0));
            long size2 = (interfaceC18235l.mo88656q().size() + jMo88645j0) - size;
            if (size2 < 0) {
                C18539m.m89902a("unsupported zip: too many bytes processed for ", iMo88645j0);
                return;
            } else {
                if (size2 > 0) {
                    interfaceC18235l.mo88656q().skip(size2);
                }
                j10 = j11 - jMo88645j0;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static final C18538l m89917n(InterfaceC18235l interfaceC18235l, C18538l c18538l) throws IOException {
        interfaceC18235l.getClass();
        c18538l.getClass();
        C18538l c18538lM89918o = m89918o(interfaceC18235l, c18538l);
        c18538lM89918o.getClass();
        return c18538lM89918o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public static final C18538l m89918o(final InterfaceC18235l interfaceC18235l, C18538l c18538l) throws IOException {
        int iMo88646j1 = interfaceC18235l.mo88646j1();
        if (iMo88646j1 != 67324752) {
            throw new IOException("bad zip: expected " + m89911h(67324752) + " but was " + m89911h(iMo88646j1));
        }
        interfaceC18235l.skip(2L);
        short sMo88645j0 = interfaceC18235l.mo88645j0();
        int i10 = sMo88645j0 & 65535;
        if ((sMo88645j0 & 1) != 0) {
            C18540n.m89903a("unsupported zip: general purpose bit flag=", m89911h(i10));
            return null;
        }
        interfaceC18235l.skip(18L);
        long jMo88645j0 = ((long) interfaceC18235l.mo88645j0()) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
        int iMo88645j0 = interfaceC18235l.mo88645j0() & 65535;
        interfaceC18235l.skip(jMo88645j0);
        if (c18538l == null) {
            interfaceC18235l.skip(iMo88645j0);
            return null;
        }
        final C15510j0 c15510j0 = new C15510j0();
        final C15510j0 c15510j1 = new C15510j0();
        final C15510j0 c15510j2 = new C15510j0();
        m89916m(interfaceC18235l, iMo88645j0, new InterfaceC16571p() { // from class: sp.q
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C18545s.m89905b(interfaceC18235l, c15510j0, c15510j1, c15510j2, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return c18538l.m89891a((Integer) c15510j0.f83335a, (Integer) c15510j1.f83335a, (Integer) c15510j2.f83335a);
    }

    /* JADX INFO: renamed from: p */
    public static final C18533g m89919p(InterfaceC18235l interfaceC18235l, C18533g c18533g) throws IOException {
        interfaceC18235l.skip(12L);
        int iMo88646j1 = interfaceC18235l.mo88646j1();
        int iMo88646j2 = interfaceC18235l.mo88646j1();
        long jMo88650l0 = interfaceC18235l.mo88650l0();
        if (jMo88650l0 == interfaceC18235l.mo88650l0() && iMo88646j1 == 0 && iMo88646j2 == 0) {
            interfaceC18235l.skip(8L);
            return new C18533g(jMo88650l0, interfaceC18235l.mo88650l0(), c18533g.m89875b());
        }
        C2923a0.m12816a("unsupported zip: spanned");
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final void m89920q(InterfaceC18235l interfaceC18235l) throws IOException {
        interfaceC18235l.getClass();
        m89918o(interfaceC18235l, null);
    }
}
