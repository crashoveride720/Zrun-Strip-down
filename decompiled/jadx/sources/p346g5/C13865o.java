package p346g5;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p378hp.C14415l;
import p378hp.InterfaceC14411h;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20224g;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20786i;
import p765yn.C20802q;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: g5.o */
/* JADX INFO: loaded from: classes.dex */
public final class C13865o {

    /* JADX INFO: renamed from: a */
    public final int f77116a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<InterfaceC15633b> f77117b;

    /* JADX INFO: renamed from: c */
    public final int f77118c;

    /* JADX INFO: renamed from: d */
    public final ReentrantLock f77119d;

    /* JADX INFO: renamed from: e */
    public int f77120e;

    /* JADX INFO: renamed from: f */
    public boolean f77121f;

    /* JADX INFO: renamed from: g */
    public final C13860j[] f77122g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC14411h f77123h;

    /* JADX INFO: renamed from: i */
    public final C20786i<C13860j> f77124i;

    /* JADX INFO: renamed from: g5.o$a */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.Pool", m71961f = "ConnectionPoolImpl.kt", m71962l = {253}, m71963m = "acquire")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f77125h;

        /* JADX INFO: renamed from: j */
        public int f77127j;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77125h = obj;
            this.f77127j |= Integer.MIN_VALUE;
            return C13865o.this.m73584a(this);
        }
    }

    /* JADX INFO: renamed from: g5.o$b */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.Pool", m71961f = "ConnectionPoolImpl.kt", m71962l = {231}, m71963m = "acquireWithTimeout-KLykuaI")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f77128h;

        /* JADX INFO: renamed from: i */
        public Object f77129i;

        /* JADX INFO: renamed from: j */
        public Object f77130j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f77131k;

        /* JADX INFO: renamed from: m */
        public int f77133m;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77131k = obj;
            this.f77133m |= Integer.MIN_VALUE;
            return C13865o.this.m73585b(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: g5.o$c */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.Pool$acquireWithTimeout$2", m71961f = "ConnectionPoolImpl.kt", m71962l = {231}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f77134h;

        /* JADX INFO: renamed from: i */
        public int f77135i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C15510j0<C13860j> f77136j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C13865o f77137k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C15510j0<C13860j> c15510j0, C13865o c13865o, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77136j = c15510j0;
            this.f77137k = c13865o;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(this.f77136j, this.f77137k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C15510j0<C13860j> c15510j0;
            T t10;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f77135i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C15510j0<C13860j> c15510j1 = this.f77136j;
                C13865o c13865o = this.f77137k;
                this.f77134h = c15510j1;
                this.f77135i = 1;
                Object objM73584a = c13865o.m73584a(this);
                if (objM73584a == objM10689f) {
                    return objM10689f;
                }
                c15510j0 = c15510j1;
                t10 = objM73584a;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c15510j0 = (C15510j0) this.f77134h;
                C20234p.m95621b(obj);
                t10 = obj;
            }
            c15510j0.f83335a = t10;
            return C20221e0.f100007a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13865o(int i10, InterfaceC16556a<? extends InterfaceC15633b> interfaceC16556a, int i11) {
        interfaceC16556a.getClass();
        this.f77116a = i10;
        this.f77117b = interfaceC16556a;
        this.f77118c = i11;
        this.f77119d = new ReentrantLock();
        this.f77122g = new C13860j[i10];
        this.f77123h = C14415l.m75314b(i10, 0, 2, null);
        this.f77124i = new C20786i<>(i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m73584a(InterfaceC2014e<? super C13860j> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f77127j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f77127j = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f77125h;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f77127j;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            InterfaceC14411h interfaceC14411h = this.f77123h;
            aVar.f77127j = 1;
            if (interfaceC14411h.m75293b(aVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        try {
            ReentrantLock reentrantLock = this.f77119d;
            reentrantLock.lock();
            try {
                if (this.f77121f) {
                    C15632a.m80247b(21, "Connection pool is closed");
                    throw new C20224g();
                }
                if (this.f77124i.isEmpty()) {
                    m73589f();
                }
                C13860j c13860jRemoveLast = this.f77124i.removeLast();
                reentrantLock.unlock();
                return c13860jRemoveLast;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            this.f77123h.release();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x006e A[Catch: all -> 0x0072, TryCatch #1 {all -> 0x0072, blocks: (B:28:0x006a, B:30:0x006e, B:34:0x0076, B:38:0x007d), top: B:45:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076 A[Catch: all -> 0x0072, TryCatch #1 {all -> 0x0072, blocks: (B:28:0x006a, B:30:0x006e, B:34:0x0076, B:38:0x007d), top: B:45:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007d A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:28:0x006a, B:30:0x006e, B:34:0x0076, B:38:0x007d), top: B:45:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0059 -> B:24:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m73585b(long r8, no.InterfaceC16556a<p739xn.C20221e0> r10, bo.InterfaceC2014e<? super p346g5.C13860j> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p346g5.C13865o.b
            if (r0 == 0) goto L13
            r0 = r11
            g5.o$b r0 = (p346g5.C13865o.b) r0
            int r1 = r0.f77133m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77133m = r1
            goto L18
        L13:
            g5.o$b r0 = new g5.o$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f77131k
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f77133m
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            long r8 = r0.f77128h
            java.lang.Object r10 = r0.f77130j
            kotlin.jvm.internal.j0 r10 = (kotlin.jvm.internal.C15510j0) r10
            java.lang.Object r2 = r0.f77129i
            no.a r2 = (no.InterfaceC16556a) r2
            p739xn.C20234p.m95621b(r11)     // Catch: java.lang.Throwable -> L34
            goto L5b
        L34:
            r11 = move-exception
            goto L65
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r8)
            r8 = 0
            return r8
        L3d:
            p739xn.C20234p.m95621b(r11)
        L40:
            kotlin.jvm.internal.j0 r11 = new kotlin.jvm.internal.j0
            r11.<init>()
            g5.o$c r2 = new g5.o$c     // Catch: java.lang.Throwable -> L60
            r2.<init>(r11, r7, r4)     // Catch: java.lang.Throwable -> L60
            r0.f77129i = r10     // Catch: java.lang.Throwable -> L60
            r0.f77130j = r11     // Catch: java.lang.Throwable -> L60
            r0.f77128h = r8     // Catch: java.lang.Throwable -> L60
            r0.f77133m = r3     // Catch: java.lang.Throwable -> L60
            java.lang.Object r2 = p766yo.C20841f3.m97834d(r8, r2, r0)     // Catch: java.lang.Throwable -> L60
            if (r2 != r1) goto L59
            return r1
        L59:
            r2 = r10
            r10 = r11
        L5b:
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r4
            goto L6a
        L60:
            r2 = move-exception
            r6 = r2
            r2 = r10
            r10 = r11
            r11 = r6
        L65:
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r0
            r0 = r6
        L6a:
            boolean r5 = r0 instanceof p766yo.C20831d3     // Catch: java.lang.Throwable -> L72
            if (r5 == 0) goto L74
            r10.invoke()     // Catch: java.lang.Throwable -> L72
            goto L7b
        L72:
            r8 = move-exception
            goto L7e
        L74:
            if (r0 != 0) goto L7d
            T r11 = r11.f83335a     // Catch: java.lang.Throwable -> L72
            if (r11 == 0) goto L7b
            return r11
        L7b:
            r0 = r2
            goto L40
        L7d:
            throw r0     // Catch: java.lang.Throwable -> L72
        L7e:
            T r9 = r11.f83335a
            g5.j r9 = (p346g5.C13860j) r9
            if (r9 == 0) goto L87
            r7.m73588e(r9)
        L87:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p346g5.C13865o.m73585b(long, no.a, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final void m73586c() {
        ReentrantLock reentrantLock = this.f77119d;
        reentrantLock.lock();
        try {
            this.f77121f = true;
            for (C13860j c13860j : this.f77122g) {
                if (c13860j != null) {
                    c13860j.close();
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m73587d(StringBuilder sb2) {
        sb2.getClass();
        ReentrantLock reentrantLock = this.f77119d;
        reentrantLock.lock();
        try {
            List listM97716c = C20802q.m97716c();
            int size = this.f77124i.size();
            for (int i10 = 0; i10 < size; i10++) {
                listM97716c.add(this.f77124i.get(i10));
            }
            List listM97714a = C20802q.m97714a(listM97716c);
            sb2.append('\t' + super.toString() + " (");
            sb2.append("capacity=" + this.f77116a + ", ");
            sb2.append("permits=" + this.f77123h.m75292a() + ", ");
            sb2.append("queue=(size=" + listM97714a.size() + ")[" + C20771a0.m97542h0(listM97714a, null, null, null, 0, null, null, 63, null) + ']');
            sb2.append(")");
            sb2.append('\n');
            C13860j[] c13860jArr = this.f77122g;
            int length = c13860jArr.length;
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                C13860j c13860j = c13860jArr[i12];
                i11++;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("\t\t[");
                sb3.append(i11);
                sb3.append("] - ");
                sb3.append(c13860j != null ? c13860j.toString() : null);
                sb2.append(sb3.toString());
                sb2.append('\n');
                if (c13860j != null) {
                    c13860j.m73558g(sb2);
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m73588e(C13860j c13860j) {
        c13860j.getClass();
        ReentrantLock reentrantLock = this.f77119d;
        reentrantLock.lock();
        try {
            this.f77124i.addLast(c13860j);
            C20221e0 c20221e0 = C20221e0.f100007a;
            reentrantLock.unlock();
            this.f77123h.release();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m73589f() {
        if (this.f77120e >= this.f77116a) {
            return;
        }
        C13860j c13860j = new C13860j(this.f77117b.invoke(), null, this.f77118c, 2, null);
        C13860j[] c13860jArr = this.f77122g;
        int i10 = this.f77120e;
        this.f77120e = i10 + 1;
        c13860jArr[i10] = c13860j;
        this.f77124i.addLast(c13860j);
    }
}
