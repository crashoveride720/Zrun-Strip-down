package com.artillery.wechat.helper;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.concurrent.atomic.AtomicLong;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p020ap.C1314j;
import p020ap.C1315k;
import p020ap.InterfaceC1311g;
import p020ap.InterfaceC1328x;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20841f3;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.x */
/* JADX INFO: loaded from: classes.dex */
public final class C2813x {

    /* JADX INFO: renamed from: a */
    public final AtomicLong f13500a = new AtomicLong(0);

    /* JADX INFO: renamed from: b */
    public InterfaceC1311g f13501b = C1314j.m7104b(-1, null, null, 6, null);

    /* JADX INFO: renamed from: c */
    public long f13502c;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.x$a */
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f13503a;

        /* JADX INFO: renamed from: c */
        public int f13505c;

        public a(InterfaceC2014e interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f13503a = obj;
            this.f13505c |= Integer.MIN_VALUE;
            return C2813x.this.m12502a(0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.x$b */
    public static final class b extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13506a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f13508c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f13509d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC1311g f13510e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, long j11, InterfaceC1311g interfaceC1311g, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13508c = j10;
            this.f13509d = j11;
            this.f13510e = interfaceC1311g;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return C2813x.this.new b(this.f13508c, this.f13509d, this.f13510e, interfaceC2014e);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0029  */
        /* JADX WARN: Code duplicated, block: B:13:0x0037  */
        /* JADX WARN: Code duplicated, block: B:15:0x003c  */
        /* JADX WARN: Code duplicated, block: B:17:0x0046 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:9:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0044 -> B:18:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = co.C2524c.m10689f()
                int r1 = r7.f13506a
                r2 = 1
                if (r1 == 0) goto L1c
                if (r1 != r2) goto L15
                p739xn.C20234p.m95621b(r8)
                ap.k r8 = (p020ap.C1315k) r8
                java.lang.Object r8 = r8.m7116l()
                goto L47
            L15:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L1c:
                p739xn.C20234p.m95621b(r8)
            L1f:
                com.artillery.wechat.helper.x r8 = com.artillery.wechat.helper.C2813x.this
                long r3 = r7.f13508c
                boolean r8 = r8.m12507b(r3)
                if (r8 == 0) goto L4d
                com.artillery.wechat.helper.x r8 = com.artillery.wechat.helper.C2813x.this
                long r3 = r7.f13508c
                long r3 = r8.m12501a(r3)
                long r5 = r7.f13509d
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L3c
                java.lang.Boolean r8 = p314eo.C13431b.m71954a(r2)
                return r8
            L3c:
                ap.g r8 = r7.f13510e
                r7.f13506a = r2
                java.lang.Object r8 = r8.mo7030f(r7)
                if (r8 != r0) goto L47
                return r0
            L47:
                boolean r8 = p020ap.C1315k.m7112h(r8)
                if (r8 == 0) goto L1f
            L4d:
                r8 = 0
                java.lang.Boolean r8 = p314eo.C13431b.m71954a(r8)
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.artillery.wechat.helper.C2813x.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.x$c */
    public static final class c extends AbstractC13442m implements InterfaceC16571p {

        /* JADX INFO: renamed from: a */
        public int f13511a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC1311g f13512b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC1311g interfaceC1311g, InterfaceC2014e interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f13512b = interfaceC1311g;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
            return new c(this.f13512b, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objMo7030f;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f13511a;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC1311g interfaceC1311g = this.f13512b;
                this.f13511a = 1;
                objMo7030f = interfaceC1311g.mo7030f(this);
                if (objMo7030f == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                objMo7030f = ((C1315k) obj).m7116l();
            }
            return C1315k.m7106b(objMo7030f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX INFO: renamed from: a */
    public final Object m12502a(long j10, long j11, InterfaceC2014e interfaceC2014e) throws Throwable {
        a aVar;
        InterfaceC1311g interfaceC1311g;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f13505c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f13505c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        a aVar2 = aVar;
        Object objM97835e = aVar2.f13503a;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar2.f13505c;
        if (i11 == 0) {
            C20234p.m95621b(objM97835e);
            synchronized (C2767a.f13136a.m12000d()) {
                interfaceC1311g = m12507b(j10) ? this.f13501b : null;
            }
            if (interfaceC1311g == null) {
                return C13431b.m71954a(false);
            }
            b bVar = new b(j10, j11, interfaceC1311g, null);
            aVar2.f13505c = 1;
            objM97835e = C20841f3.m97835e(1000L, bVar, aVar2);
            if (objM97835e == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97835e);
        }
        Boolean bool = (Boolean) objM97835e;
        return C13431b.m71954a(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: b */
    public final Object m12506b(long j10, long j11, InterfaceC2014e interfaceC2014e) {
        InterfaceC1311g interfaceC1311g;
        Object objM97835e;
        synchronized (C2767a.f13136a.m12000d()) {
            interfaceC1311g = m12507b(j10) ? this.f13501b : null;
        }
        return (interfaceC1311g != null && (objM97835e = C20841f3.m97835e(j11, new c(interfaceC1311g, null), interfaceC2014e)) == C2524c.m10689f()) ? objM97835e : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12508c() {
        boolean zM7147a;
        synchronized (C2767a.f13136a.m12000d()) {
            this.f13500a.incrementAndGet();
            zM7147a = InterfaceC1328x.a.m7147a(this.f13501b, null, 1, null);
        }
        return zM7147a;
    }

    /* JADX INFO: renamed from: b */
    public final long m12505b() {
        return this.f13500a.get();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12507b(long j10) {
        return this.f13500a.get() == j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m12503a(long j10, boolean z10) {
        synchronized (C2767a.f13136a.m12000d()) {
            try {
                if (m12507b(j10)) {
                    if (z10) {
                        this.f13502c++;
                    }
                    this.f13501b.mo7021a(C20221e0.f100007a);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m12501a(long j10) {
        long j11;
        synchronized (C2767a.f13136a.m12000d()) {
            j11 = m12507b(j10) ? this.f13502c : 0L;
        }
        return j11;
    }

    /* JADX INFO: renamed from: a */
    public final long m12500a() {
        long jIncrementAndGet;
        synchronized (C2767a.f13136a.m12000d()) {
            InterfaceC1328x.a.m7147a(this.f13501b, null, 1, null);
            this.f13501b = C1314j.m7104b(-1, null, null, 6, null);
            this.f13502c = 0L;
            jIncrementAndGet = this.f13500a.incrementAndGet();
        }
        return jIncrementAndGet;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12504a(long j10, InterfaceC16556a interfaceC16556a) {
        boolean z10;
        interfaceC16556a.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            if (this.f13500a.get() != j10) {
                z10 = false;
            } else {
                interfaceC16556a.invoke();
                z10 = true;
            }
        }
        return z10;
    }
}
