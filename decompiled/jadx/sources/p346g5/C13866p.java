package p346g5;

import android.database.SQLException;
import androidx.room.InterfaceC1223t0;
import androidx.room.InterfaceC1225u0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.util.common.ScreenUtil;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p323f5.C13575d;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20230l;
import p739xn.C20234p;
import p765yn.C20786i;
import p765yn.C20808w;

/* JADX INFO: renamed from: g5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C13866p implements InterfaceC1225u0, InterfaceC13867q {

    /* JADX INFO: renamed from: a */
    public final C13852b f77138a;

    /* JADX INFO: renamed from: b */
    public final C13860j f77139b;

    /* JADX INFO: renamed from: c */
    public final boolean f77140c;

    /* JADX INFO: renamed from: d */
    public final C20786i<c> f77141d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f77142e;

    /* JADX INFO: renamed from: g5.p$a */
    public final class a implements InterfaceC15635d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15635d f77143a;

        /* JADX INFO: renamed from: b */
        public final long f77144b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13866p f77145c;

        public a(C13866p c13866p, InterfaceC15635d interfaceC15635d) {
            interfaceC15635d.getClass();
            this.f77145c = c13866p;
            this.f77143a = interfaceC15635d;
            this.f77144b = C13575d.m72671b();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.mo73563G(i10, str);
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return null;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.mo73565a1(i10);
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return null;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.mo73566b(i10, d10);
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.close();
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return 0;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.getColumnCount();
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return 0;
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return null;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.getColumnName(i10);
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return null;
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return 0.0d;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.getDouble(i10);
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return 0.0d;
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return 0L;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.getLong(i10);
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return 0L;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.mo73567i(i10, j10);
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return false;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.isNull(i10);
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return false;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
                return false;
            }
            if (this.f77144b == C13575d.m72671b()) {
                return this.f77143a.mo73568r1();
            }
            C15632a.m80247b(21, "Attempted to use statement on a different thread");
            C19620j0.m93943a();
            return false;
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.reset();
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.mo73569s(i10);
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            if (this.f77145c.f77142e) {
                C15632a.m80247b(21, "Statement is recycled");
                C19620j0.m93943a();
            } else if (this.f77144b == C13575d.m72671b()) {
                this.f77143a.mo73570u();
            } else {
                C15632a.m80247b(21, "Attempted to use statement on a different thread");
                C19620j0.m93943a();
            }
        }
    }

    /* JADX INFO: renamed from: g5.p$b */
    public final class b<T> implements InterfaceC1223t0<T>, InterfaceC13867q {
        public b() {
        }

        @Override // p346g5.InterfaceC13867q
        /* JADX INFO: renamed from: c */
        public InterfaceC15633b mo73577c() {
            return C13866p.this.mo73577c();
        }

        @Override // androidx.room.InterfaceC1224u
        /* JADX INFO: renamed from: d */
        public <R> Object mo6611d(String str, InterfaceC16567l<? super InterfaceC15635d, ? extends R> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) {
            return C13866p.this.mo6611d(str, interfaceC16567l, interfaceC2014e);
        }
    }

    /* JADX INFO: renamed from: g5.p$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f77147a;

        /* JADX INFO: renamed from: b */
        public boolean f77148b;

        public c(int i10, boolean z10) {
            this.f77147a = i10;
            this.f77148b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final int m73601a() {
            return this.f77147a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m73602b() {
            return this.f77148b;
        }
    }

    /* JADX INFO: renamed from: g5.p$d */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77149a;

        static {
            int[] iArr = new int[InterfaceC1225u0.a.values().length];
            try {
                iArr[InterfaceC1225u0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC1225u0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC1225u0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77149a = iArr;
        }
    }

    /* JADX INFO: renamed from: g5.p$e */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PooledConnectionImpl", m71961f = "ConnectionPoolImpl.kt", m71962l = {629}, m71963m = "beginTransaction")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f77150h;

        /* JADX INFO: renamed from: i */
        public Object f77151i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f77152j;

        /* JADX INFO: renamed from: l */
        public int f77154l;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77152j = obj;
            this.f77154l |= Integer.MIN_VALUE;
            return C13866p.this.m73595i(null, this);
        }
    }

    /* JADX INFO: renamed from: g5.p$f */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PooledConnectionImpl", m71961f = "ConnectionPoolImpl.kt", m71962l = {629}, m71963m = "endTransaction")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public boolean f77155h;

        /* JADX INFO: renamed from: i */
        public Object f77156i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f77157j;

        /* JADX INFO: renamed from: l */
        public int f77159l;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77157j = obj;
            this.f77159l |= Integer.MIN_VALUE;
            return C13866p.this.m73596j(false, this);
        }
    }

    /* JADX INFO: renamed from: g5.p$g */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PooledConnectionImpl", m71961f = "ConnectionPoolImpl.kt", m71962l = {464, 468, 482, 482, 482}, m71963m = "transaction")
    public static final class g<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f77160h;

        /* JADX INFO: renamed from: i */
        public Object f77161i;

        /* JADX INFO: renamed from: j */
        public int f77162j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f77163k;

        /* JADX INFO: renamed from: m */
        public int f77165m;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77163k = obj;
            this.f77165m |= Integer.MIN_VALUE;
            return C13866p.this.m73594o(null, null, this);
        }
    }

    /* JADX INFO: renamed from: g5.p$h */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PooledConnectionImpl", m71961f = "ConnectionPoolImpl.kt", m71962l = {ScreenUtil.SCREEN_SIZE_Y_LARGE}, m71963m = "usePrepared")
    public static final class h<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f77166h;

        /* JADX INFO: renamed from: i */
        public Object f77167i;

        /* JADX INFO: renamed from: j */
        public Object f77168j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f77169k;

        /* JADX INFO: renamed from: m */
        public int f77171m;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77169k = obj;
            this.f77171m |= Integer.MIN_VALUE;
            return C13866p.this.mo6611d(null, null, this);
        }
    }

    public C13866p(C13852b c13852b, C13860j c13860j, boolean z10) {
        c13852b.getClass();
        c13860j.getClass();
        this.f77138a = c13852b;
        this.f77139b = c13860j;
        this.f77140c = z10;
        this.f77141d = new C20786i<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c1, code lost:
    
        if (m73596j(false, r0) == r1) goto L62;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <R> Object m73594o(InterfaceC1225u0.a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) throws Throwable {
        g gVar;
        Throwable th2;
        int i10;
        boolean z10;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i11 = gVar.f77165m;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f77165m = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object objInvoke = gVar.f77163k;
        Object objM10689f = C2524c.m10689f();
        int i12 = gVar.f77165m;
        InterfaceC13853c.a aVar2 = null;
        try {
            if (i12 == 0) {
                C20234p.m95621b(objInvoke);
                if (aVar == null) {
                    aVar = InterfaceC1225u0.a.DEFERRED;
                }
                gVar.f77160h = interfaceC16571p;
                gVar.f77165m = 1;
                if (m73595i(aVar, gVar) != objM10689f) {
                }
                return objM10689f;
            }
            if (i12 == 1) {
                interfaceC16571p = (InterfaceC16571p) gVar.f77160h;
                C20234p.m95621b(objInvoke);
            } else {
                if (i12 != 2) {
                    if (i12 == 3) {
                        Object obj = gVar.f77160h;
                        C20234p.m95621b(objInvoke);
                        return obj;
                    }
                    if (i12 == 4) {
                        Object obj2 = gVar.f77160h;
                        C20234p.m95621b(objInvoke);
                        return obj2;
                    }
                    if (i12 != 5) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) gVar.f77161i;
                    th2 = (Throwable) gVar.f77160h;
                    try {
                        C20234p.m95621b(objInvoke);
                    } catch (SQLException e10) {
                        e = e10;
                        if (th2 != null) {
                            throw e;
                        }
                        C20220e.m95598a(th2, e);
                    }
                    throw th;
                }
                i10 = gVar.f77162j;
                C20234p.m95621b(objInvoke);
            }
            z10 = i10 != 0;
            gVar.f77160h = objInvoke;
            gVar.f77165m = 3;
            if (m73596j(z10, gVar) != objM10689f) {
                return objM10689f;
            }
            return objInvoke;
            b bVar = new b();
            gVar.f77160h = null;
            gVar.f77162j = 1;
            gVar.f77165m = 2;
            objInvoke = interfaceC16571p.invoke(bVar, gVar);
            if (objInvoke != objM10689f) {
                i10 = 1;
                if (i10 != 0) {
                }
                gVar.f77160h = objInvoke;
                gVar.f77165m = 3;
                if (m73596j(z10, gVar) != objM10689f) {
                    return objInvoke;
                }
            }
        } catch (Throwable th3) {
            try {
                try {
                    if (th3 instanceof InterfaceC13853c.a) {
                        Object objM73546a = th3.m73546a();
                        gVar.f77160h = objM73546a;
                        gVar.f77165m = 4;
                        if (m73596j(false, gVar) == objM10689f) {
                            return objM10689f;
                        }
                        return objM73546a;
                    }
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        aVar2 = th3;
                        th = th4;
                        gVar.f77160h = aVar2;
                        gVar.f77161i = th;
                        gVar.f77165m = 5;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                gVar.f77160h = aVar2;
                gVar.f77161i = th;
                gVar.f77165m = 5;
            } catch (SQLException e11) {
                e = e11;
                th2 = aVar2;
                if (th2 != null) {
                    throw e;
                }
                C20220e.m95598a(th2, e);
            }
        }
        return objM10689f;
    }

    @Override // androidx.room.InterfaceC1225u0
    /* JADX INFO: renamed from: a */
    public Object mo6612a(InterfaceC2014e<? super Boolean> interfaceC2014e) {
        if (this.f77142e) {
            C15632a.m80247b(21, "Connection is recycled");
            C19620j0.m93943a();
            return null;
        }
        C13851a c13851a = (C13851a) interfaceC2014e.getContext().mo6504j(m73597k());
        if (c13851a != null && c13851a.m73544a() == this) {
            return C13431b.m71954a(!this.f77141d.isEmpty() || this.f77139b.mo73561t());
        }
        C15632a.m80247b(21, "Attempted to use connection on a different coroutine");
        C19620j0.m93943a();
        return null;
    }

    @Override // androidx.room.InterfaceC1225u0
    /* JADX INFO: renamed from: b */
    public <R> Object mo6613b(InterfaceC1225u0.a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        if (this.f77142e) {
            C15632a.m80247b(21, "Connection is recycled");
            C19620j0.m93943a();
            return null;
        }
        C13851a c13851a = (C13851a) interfaceC2014e.getContext().mo6504j(m73597k());
        if (c13851a != null && c13851a.m73544a() == this) {
            return m73594o(aVar, interfaceC16571p, interfaceC2014e);
        }
        C15632a.m80247b(21, "Attempted to use connection on a different coroutine");
        C19620j0.m93943a();
        return null;
    }

    @Override // p346g5.InterfaceC13867q
    /* JADX INFO: renamed from: c */
    public InterfaceC15633b mo73577c() {
        return this.f77139b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.InterfaceC1224u
    /* JADX INFO: renamed from: d */
    public <R> Object mo6611d(String str, InterfaceC16567l<? super InterfaceC15635d, ? extends R> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) throws Throwable {
        h hVar;
        Mutex mutex;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f77171m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f77171m = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        Object obj = hVar.f77169k;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar.f77171m;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (this.f77142e) {
                C15632a.m80247b(21, "Connection is recycled");
                C19620j0.m93943a();
                return null;
            }
            C13851a c13851a = (C13851a) hVar.getContext().mo6504j(m73597k());
            if (c13851a == null || c13851a.m73544a() != this) {
                C15632a.m80247b(21, "Attempted to use connection on a different coroutine");
                C19620j0.m93943a();
                return null;
            }
            mutex = this.f77139b;
            hVar.f77166h = str;
            hVar.f77167i = interfaceC16567l;
            hVar.f77168j = mutex;
            hVar.f77171m = 1;
            if (mutex.mo73556c(null, hVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) hVar.f77168j;
            interfaceC16567l = (InterfaceC16567l) hVar.f77167i;
            String str2 = (String) hVar.f77166h;
            C20234p.m95621b(obj);
            mutex = mutex2;
            str = str2;
        }
        try {
            a aVar = new a(this, this.f77139b.mo73562t1(str));
            try {
                R rInvoke = interfaceC16567l.invoke(aVar);
                C15829a.m80880a(aVar, null);
                mutex.mo73557d(null);
                return rInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15829a.m80880a(aVar, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            mutex.mo73557d(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: i */
    public final Object m73595i(InterfaceC1225u0.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        e eVar;
        Mutex mutex;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f77154l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f77154l = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        Object obj = eVar.f77152j;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar.f77154l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            mutex = this.f77139b;
            eVar.f77150h = aVar;
            eVar.f77151i = mutex;
            eVar.f77154l = 1;
            if (mutex.mo73556c(null, eVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) eVar.f77151i;
            InterfaceC1225u0.a aVar2 = (InterfaceC1225u0.a) eVar.f77150h;
            C20234p.m95621b(obj);
            mutex = mutex2;
            aVar = aVar2;
        }
        try {
            int size = this.f77141d.size();
            if (this.f77141d.isEmpty()) {
                int i12 = d.f77149a[aVar.ordinal()];
                if (i12 == 1) {
                    C15632a.m80246a(this.f77139b, "BEGIN DEFERRED TRANSACTION");
                } else if (i12 == 2) {
                    C15632a.m80246a(this.f77139b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i12 != 3) {
                        throw new C20230l();
                    }
                    C15632a.m80246a(this.f77139b, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                C15632a.m80246a(this.f77139b, "SAVEPOINT '" + size + '\'');
            }
            this.f77141d.addLast(new c(size, false));
            C20221e0 c20221e0 = C20221e0.f100007a;
            mutex.mo73557d(null);
            return c20221e0;
        } catch (Throwable th2) {
            mutex.mo73557d(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX INFO: renamed from: j */
    public final Object m73596j(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        f fVar;
        Mutex mutex;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f77159l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f77159l = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object obj = fVar.f77157j;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f77159l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C13860j c13860j = this.f77139b;
            fVar.f77156i = c13860j;
            fVar.f77155h = z10;
            fVar.f77159l = 1;
            if (c13860j.mo73556c(null, fVar) == objM10689f) {
                return objM10689f;
            }
            mutex = c13860j;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z10 = fVar.f77155h;
            mutex = (Mutex) fVar.f77156i;
            C20234p.m95621b(obj);
        }
        try {
            if (this.f77141d.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            c cVar = (c) C20808w.m97748I(this.f77141d);
            if (!z10 || cVar.m73602b()) {
                boolean zIsEmpty = this.f77141d.isEmpty();
                C13860j c13860j2 = this.f77139b;
                if (zIsEmpty) {
                    C15632a.m80246a(c13860j2, "ROLLBACK TRANSACTION");
                } else {
                    C15632a.m80246a(c13860j2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + cVar.m73601a() + '\'');
                }
            } else {
                boolean zIsEmpty2 = this.f77141d.isEmpty();
                C13860j c13860j3 = this.f77139b;
                if (zIsEmpty2) {
                    C15632a.m80246a(c13860j3, "END TRANSACTION");
                } else {
                    C15632a.m80246a(c13860j3, "RELEASE SAVEPOINT '" + cVar.m73601a() + '\'');
                }
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            mutex.mo73557d(null);
            return c20221e0;
        } catch (Throwable th2) {
            mutex.mo73557d(null);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final C13852b m73597k() {
        return this.f77138a;
    }

    /* JADX INFO: renamed from: l */
    public final C13860j m73598l() {
        return this.f77139b;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m73599m() {
        return this.f77140c;
    }

    /* JADX INFO: renamed from: n */
    public final void m73600n() throws Exception {
        if (this.f77142e) {
            return;
        }
        this.f77142e = true;
        if (this.f77139b.mo73561t()) {
            C15632a.m80246a(this.f77139b, "ROLLBACK TRANSACTION");
        }
    }
}
