package p020ap;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.efs.sdk.memleaksdk.monitor.internal.C8347a0;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20822c;
import p766yo.C20834e1;
import p766yo.C20882o1;
import p766yo.C20906u1;
import p766yo.C20917x0;
import to.C18912h;

/* JADX INFO: renamed from: ap.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C1329y {

    /* JADX INFO: renamed from: ap.y$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.channels.TickerChannelsKt", m71961f = "TickerChannels.kt", m71962l = {102, 104, 105}, m71963m = "fixedDelayTicker")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f6211h;

        /* JADX INFO: renamed from: i */
        public Object f6212i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f6213j;

        /* JADX INFO: renamed from: k */
        public int f6214k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6213j = obj;
            this.f6214k |= Integer.MIN_VALUE;
            return C1329y.m7150c(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: ap.y$b */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.channels.TickerChannelsKt", m71961f = "TickerChannels.kt", m71962l = {PoiResult.Contents.ADS_DATA_FIELD_NUMBER, PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER, 90, 92}, m71963m = "fixedPeriodTicker")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f6215h;

        /* JADX INFO: renamed from: i */
        public long f6216i;

        /* JADX INFO: renamed from: j */
        public Object f6217j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f6218k;

        /* JADX INFO: renamed from: l */
        public int f6219l;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f6218k = obj;
            this.f6219l |= Integer.MIN_VALUE;
            return C1329y.m7151d(0L, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: ap.y$c */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.channels.TickerChannelsKt$ticker$3", m71961f = "TickerChannels.kt", m71962l = {68, 69}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC1325u<? super C20221e0>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f6220h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f6221i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EnumC1330z f6222j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f6223k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f6224l;

        /* JADX INFO: renamed from: ap.y$c$a */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f6225a;

            static {
                int[] iArr = new int[EnumC1330z.values().length];
                try {
                    iArr[EnumC1330z.FIXED_PERIOD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1330z.FIXED_DELAY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f6225a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(EnumC1330z enumC1330z, long j10, long j11, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f6222j = enumC1330z;
            this.f6223k = j10;
            this.f6224l = j11;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = new c(this.f6222j, this.f6223k, this.f6224l, interfaceC2014e);
            cVar.f6221i = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
        
            if (p020ap.C1329y.m7150c(r4, r6, r8, r10) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
        
            if (p020ap.C1329y.m7151d(r1, r3, r11, r10) == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            return r0;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f6220h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC1325u interfaceC1325u = (InterfaceC1325u) this.f6221i;
                int i11 = a.f6225a[this.f6222j.ordinal()];
                if (i11 == 1) {
                    long j10 = this.f6223k;
                    long j11 = this.f6224l;
                    InterfaceC1328x interfaceC1328xMo7146k = interfaceC1325u.mo7146k();
                    this.f6220h = 1;
                } else {
                    if (i11 != 2) {
                        C16666h.m83504a();
                        return null;
                    }
                    long j12 = this.f6223k;
                    long j13 = this.f6224l;
                    InterfaceC1328x interfaceC1328xMo7146k2 = interfaceC1325u.mo7146k();
                    this.f6220h = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1325u<? super C20221e0> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC1325u, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (p766yo.C20917x0.m98062a(r6, r0) == r1) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007c -> B:14:0x0034). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7150c(long j10, long j11, InterfaceC1328x<? super C20221e0> interfaceC1328x, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        InterfaceC1328x<? super C20221e0> interfaceC1328x2;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f6214k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f6214k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f6213j;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f6214k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            aVar.f6212i = interfaceC1328x;
            aVar.f6211h = j10;
            aVar.f6214k = 1;
            if (C20917x0.m98062a(j11, aVar) != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            j10 = aVar.f6211h;
            interfaceC1328x = (InterfaceC1328x) aVar.f6212i;
            C20234p.m95621b(obj);
        } else if (i11 == 2) {
            j10 = aVar.f6211h;
            interfaceC1328x2 = (InterfaceC1328x) aVar.f6212i;
            C20234p.m95621b(obj);
            aVar.f6212i = interfaceC1328x2;
            aVar.f6211h = j10;
            aVar.f6214k = 3;
        } else {
            if (i11 != 3) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j10 = aVar.f6211h;
            interfaceC1328x2 = (InterfaceC1328x) aVar.f6212i;
            C20234p.m95621b(obj);
        }
        interfaceC1328x = interfaceC1328x2;
        C20221e0 c20221e0 = C20221e0.f100007a;
        aVar.f6212i = interfaceC1328x;
        aVar.f6211h = j10;
        aVar.f6214k = 2;
        if (interfaceC1328x.mo7048t(c20221e0, aVar) != objM10689f) {
            interfaceC1328x2 = interfaceC1328x;
            aVar.f6212i = interfaceC1328x2;
            aVar.f6211h = j10;
            aVar.f6214k = 3;
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e9, code lost:
    
        if (p766yo.C20917x0.m98062a(r4, r1) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0102, code lost:
    
        if (p766yo.C20917x0.m98062a(r4, r1) == r2) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ec -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0102 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m7151d(long j10, long j11, InterfaceC1328x<? super C20221e0> interfaceC1328x, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        b bVar;
        InterfaceC1328x interfaceC1328x2;
        long j12;
        long j13;
        long jM98027d;
        long j14;
        InterfaceC1328x interfaceC1328x3;
        long j15;
        long jM91893e;
        char c10;
        char c11;
        long j16;
        C20221e0 c20221e0;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f6219l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f6219l = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object obj = bVar.f6218k;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f6219l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C20822c.m97783a();
            long jNanoTime = System.nanoTime() + C20882o1.m98027d(j11);
            interfaceC1328x2 = interfaceC1328x;
            bVar.f6217j = interfaceC1328x2;
            j12 = j10;
            bVar.f6215h = j12;
            bVar.f6216i = jNanoTime;
            bVar.f6219l = 1;
            if (C20917x0.m98062a(j11, bVar) != objM10689f) {
                j13 = jNanoTime;
            }
            return objM10689f;
        }
        if (i11 == 1) {
            j13 = bVar.f6216i;
            long j17 = bVar.f6215h;
            InterfaceC1328x interfaceC1328x4 = (InterfaceC1328x) bVar.f6217j;
            C20234p.m95621b(obj);
            interfaceC1328x2 = interfaceC1328x4;
            j12 = j17;
        } else {
            if (i11 == 2) {
                j14 = bVar.f6216i;
                j15 = bVar.f6215h;
                interfaceC1328x3 = (InterfaceC1328x) bVar.f6217j;
                C20234p.m95621b(obj);
                C20822c.m97783a();
                long jNanoTime2 = System.nanoTime();
                jM91893e = C18912h.m91893e(j15 - jNanoTime2, 0L);
                if (jM91893e == 0) {
                    c10 = 3;
                    long jM98026c = C20882o1.m98026c(jM91893e);
                    bVar.f6217j = interfaceC1328x3;
                    bVar.f6215h = j15;
                    bVar.f6216i = j14;
                    c11 = 4;
                    bVar.f6219l = 4;
                } else {
                    c10 = 3;
                    long jM98026c2 = C20882o1.m98026c(jM91893e);
                    bVar.f6217j = interfaceC1328x3;
                    bVar.f6215h = j15;
                    bVar.f6216i = j14;
                    c11 = 4;
                    bVar.f6219l = 4;
                }
                return objM10689f;
            }
            if (i11 == 3) {
                j14 = bVar.f6216i;
                long j18 = bVar.f6215h;
                interfaceC1328x3 = (InterfaceC1328x) bVar.f6217j;
                C20234p.m95621b(obj);
                char c12 = 3;
                long j19 = j18;
                jM98027d = j14;
                j13 = j19;
                interfaceC1328x2 = interfaceC1328x3;
                j16 = j13 + jM98027d;
                c20221e0 = C20221e0.f100007a;
                bVar.f6217j = interfaceC1328x2;
                bVar.f6215h = j16;
                bVar.f6216i = jM98027d;
                bVar.f6219l = 2;
                if (interfaceC1328x2.mo7048t(c20221e0, bVar) != objM10689f) {
                    long j20 = jM98027d;
                    j15 = j16;
                    j14 = j20;
                    interfaceC1328x3 = interfaceC1328x2;
                    C20822c.m97783a();
                    long jNanoTime3 = System.nanoTime();
                    jM91893e = C18912h.m91893e(j15 - jNanoTime3, 0L);
                    if (jM91893e == 0 || j14 == 0) {
                        c10 = 3;
                        long jM98026c3 = C20882o1.m98026c(jM91893e);
                        bVar.f6217j = interfaceC1328x3;
                        bVar.f6215h = j15;
                        bVar.f6216i = j14;
                        c11 = 4;
                        bVar.f6219l = 4;
                    } else {
                        long j21 = j14 - ((jNanoTime3 - j15) % j14);
                        j18 = jNanoTime3 + j21;
                        long jM98026c4 = C20882o1.m98026c(j21);
                        bVar.f6217j = interfaceC1328x3;
                        bVar.f6215h = j18;
                        bVar.f6216i = j14;
                        c12 = 3;
                        bVar.f6219l = 3;
                    }
                }
                return objM10689f;
            }
            if (i11 != 4) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j14 = bVar.f6216i;
            j15 = bVar.f6215h;
            interfaceC1328x3 = (InterfaceC1328x) bVar.f6217j;
            C20234p.m95621b(obj);
            c11 = 4;
            c10 = 3;
        }
        long j22 = j15;
        jM98027d = j14;
        j13 = j22;
        interfaceC1328x2 = interfaceC1328x3;
        j16 = j13 + jM98027d;
        c20221e0 = C20221e0.f100007a;
        bVar.f6217j = interfaceC1328x2;
        bVar.f6215h = j16;
        bVar.f6216i = jM98027d;
        bVar.f6219l = 2;
        if (interfaceC1328x2.mo7048t(c20221e0, bVar) != objM10689f) {
            long j23 = jM98027d;
            j15 = j16;
            j14 = j23;
            interfaceC1328x3 = interfaceC1328x2;
            C20822c.m97783a();
            long jNanoTime4 = System.nanoTime();
            jM91893e = C18912h.m91893e(j15 - jNanoTime4, 0L);
            if (jM91893e == 0) {
                c10 = 3;
                long jM98026c5 = C20882o1.m98026c(jM91893e);
                bVar.f6217j = interfaceC1328x3;
                bVar.f6215h = j15;
                bVar.f6216i = j14;
                c11 = 4;
                bVar.f6219l = 4;
            } else {
                c10 = 3;
                long jM98026c6 = C20882o1.m98026c(jM91893e);
                bVar.f6217j = interfaceC1328x3;
                bVar.f6215h = j15;
                bVar.f6216i = j14;
                c11 = 4;
                bVar.f6219l = 4;
            }
        }
        return objM10689f;
        jM98027d = C20882o1.m98027d(j12);
        j16 = j13 + jM98027d;
        c20221e0 = C20221e0.f100007a;
        bVar.f6217j = interfaceC1328x2;
        bVar.f6215h = j16;
        bVar.f6216i = jM98027d;
        bVar.f6219l = 2;
        if (interfaceC1328x2.mo7048t(c20221e0, bVar) != objM10689f) {
            long j24 = jM98027d;
            j15 = j16;
            j14 = j24;
            interfaceC1328x3 = interfaceC1328x2;
            C20822c.m97783a();
            long jNanoTime5 = System.nanoTime();
            jM91893e = C18912h.m91893e(j15 - jNanoTime5, 0L);
            if (jM91893e == 0) {
                c10 = 3;
                long jM98026c7 = C20882o1.m98026c(jM91893e);
                bVar.f6217j = interfaceC1328x3;
                bVar.f6215h = j15;
                bVar.f6216i = j14;
                c11 = 4;
                bVar.f6219l = 4;
            } else {
                c10 = 3;
                long jM98026c8 = C20882o1.m98026c(jM91893e);
                bVar.f6217j = interfaceC1328x3;
                bVar.f6215h = j15;
                bVar.f6216i = j14;
                c11 = 4;
                bVar.f6219l = 4;
            }
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1327w<C20221e0> m7152e(long j10, long j11, InterfaceC2018i interfaceC2018i, EnumC1330z enumC1330z) {
        if (j10 < 0) {
            C8347a0.m44115a("Expected non-negative delay, but has ", j10, " ms");
            return null;
        }
        if (j11 >= 0) {
            return C1323s.m7141b(C20906u1.f102128a, C20834e1.m97806d().mo6503f1(interfaceC2018i), 0, new c(enumC1330z, j10, j11, null));
        }
        C8347a0.m44115a("Expected non-negative initial delay, but has ", j11, " ms");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ InterfaceC1327w m7153f(long j10, long j11, InterfaceC2018i interfaceC2018i, EnumC1330z enumC1330z, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = j10;
        }
        if ((i10 & 4) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        if ((i10 & 8) != 0) {
            enumC1330z = EnumC1330z.FIXED_PERIOD;
        }
        return m7152e(j10, j11, interfaceC2018i, enumC1330z);
    }
}
