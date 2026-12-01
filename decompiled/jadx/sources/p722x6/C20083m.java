package p722x6;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.IOException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1536q;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p348g7.C13899v;
import p490n6.C16410g0;
import p490n6.InterfaceC16424r;
import p508o6.C16687u;
import p508o6.EnumC16662f;
import p508o6.InterfaceC16686t;
import p553p6.InterfaceC17392a;
import p571q6.C17615q;
import p571q6.InterfaceC17609k;
import p571q6.InterfaceC17610l;
import p614rp.AbstractC18249s;
import p614rp.C18219e0;
import p614rp.C18231j;
import p614rp.C18238m0;
import p614rp.C18248r0;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p749y6.C20555b;
import p749y6.C20556c;
import p749y6.C20558e;
import p749y6.C20559f;

/* JADX INFO: renamed from: x6.m */
/* JADX INFO: loaded from: classes.dex */
public final class C20083m implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final String f99642a;

    /* JADX INFO: renamed from: b */
    public final C1536q f99643b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i<InterfaceC20079i> f99644c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i<InterfaceC17392a> f99645d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20227i<InterfaceC20072b> f99646e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20074d f99647f;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: x6.m$b */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher$executeNetworkRequest$2", m71961f = "NetworkFetcher.kt", m71962l = {204}, m71963m = "invokeSuspend")
    public static final class b<T> extends AbstractC13442m implements InterfaceC16571p<C20087q, InterfaceC2014e<? super T>, Object> {

        /* JADX INFO: renamed from: h */
        public int f99652h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f99653i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16571p<C20087q, InterfaceC2014e<? super T>, Object> f99654j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC16571p<? super C20087q, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f99654j = interfaceC16571p;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f99654j, interfaceC2014e);
            bVar.f99653i = obj;
            return bVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f99652h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C20087q c20087q = (C20087q) this.f99653i;
            int iM95240d = c20087q.m95240d();
            if ((200 > iM95240d || iM95240d >= 300) && c20087q.m95240d() != 304) {
                throw new C20077g(c20087q);
            }
            InterfaceC16571p<C20087q, InterfaceC2014e<? super T>, Object> interfaceC16571p = this.f99654j;
            this.f99652h = 1;
            Object objInvoke = interfaceC16571p.invoke(c20087q, this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20087q c20087q, InterfaceC2014e<? super T> interfaceC2014e) {
            return ((b) create(c20087q, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: x6.m$c */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher", m71961f = "NetworkFetcher.kt", m71962l = {61, PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER, 102}, m71963m = "fetch")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f99655h;

        /* JADX INFO: renamed from: i */
        public Object f99656i;

        /* JADX INFO: renamed from: j */
        public Object f99657j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f99658k;

        /* JADX INFO: renamed from: m */
        public int f99660m;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f99658k = obj;
            this.f99660m |= Integer.MIN_VALUE;
            return C20083m.this.mo74608a(this);
        }
    }

    /* JADX INFO: renamed from: x6.m$d */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher$fetch$2", m71961f = "NetworkFetcher.kt", m71962l = {104}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<C20087q, InterfaceC2014e<? super C17615q>, Object> {

        /* JADX INFO: renamed from: h */
        public int f99661h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f99662i;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            d dVar = C20083m.this.new d(interfaceC2014e);
            dVar.f99662i = obj;
            return dVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C20087q c20087q;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f99661h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20087q c20087q2 = (C20087q) this.f99662i;
                C20083m c20083m = C20083m.this;
                InterfaceC20088r interfaceC20088rM96975f = C20558e.m96975f(c20087q2);
                this.f99662i = c20087q2;
                this.f99661h = 1;
                Object objM95211n = c20083m.m95211n(interfaceC20088rM96975f, this);
                if (objM95211n == objM10689f) {
                    return objM10689f;
                }
                c20087q = c20087q2;
                obj = objM95211n;
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c20087q = (C20087q) this.f99662i;
                C20234p.m95621b(obj);
            }
            C20083m c20083m2 = C20083m.this;
            return new C17615q((InterfaceC16686t) obj, c20083m2.m95208k(c20083m2.f99642a, c20087q.m95241e().m95226c("Content-Type")), EnumC16662f.NETWORK);
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20087q c20087q, InterfaceC2014e<? super C17615q> interfaceC2014e) {
            return ((d) create(c20087q, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: x6.m$e */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher$fetch$fetchResult$1", m71961f = "NetworkFetcher.kt", m71962l = {PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER, 87}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<C20087q, InterfaceC2014e<? super C17615q>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f99664h;

        /* JADX INFO: renamed from: i */
        public int f99665i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f99666j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C15510j0<InterfaceC17392a.c> f99667k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C20083m f99668l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C15510j0<C20087q> f99669m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C20085o f99670n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C15510j0<InterfaceC17392a.c> c15510j0, C20083m c20083m, C15510j0<C20087q> c15510j1, C20085o c20085o, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f99667k = c15510j0;
            this.f99668l = c20083m;
            this.f99669m = c15510j1;
            this.f99670n = c20085o;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            e eVar = new e(this.f99667k, this.f99668l, this.f99669m, this.f99670n, interfaceC2014e);
            eVar.f99666j = obj;
            return eVar;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e0 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v12, types: [T, x6.q] */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Exception {
            C15510j0<InterfaceC17392a.c> c15510j0;
            e eVar;
            C20087q c20087q;
            T t10;
            C20087q c20087q2;
            C20084n c20084nM95241e;
            Object obj2;
            C18231j c18231j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f99665i;
            String strM95226c = null;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20087q c20087q3 = (C20087q) this.f99666j;
                c15510j0 = this.f99667k;
                C20083m c20083m = this.f99668l;
                InterfaceC17392a.c cVar = c15510j0.f83335a;
                C20087q c20087q4 = this.f99669m.f83335a;
                C20085o c20085o = this.f99670n;
                this.f99666j = c20087q3;
                this.f99664h = c15510j0;
                this.f99665i = 1;
                eVar = this;
                Object objM95215r = c20083m.m95215r(cVar, c20087q4, c20085o, c20087q3, eVar);
                if (objM95215r != objM10689f) {
                    c20087q = c20087q3;
                    t10 = objM95215r;
                }
                return objM10689f;
            }
            if (i10 == 1) {
                c15510j0 = (C15510j0) this.f99664h;
                c20087q = (C20087q) this.f99666j;
                C20234p.m95621b(obj);
                eVar = this;
                t10 = obj;
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c20087q2 = (C20087q) this.f99666j;
                C20234p.m95621b(obj);
                eVar = this;
                obj2 = obj;
            }
            c18231j = (C18231j) obj2;
            if (c18231j.size() > 0) {
                return null;
            }
            InterfaceC16686t interfaceC16686tM95213p = eVar.f99668l.m95213p(c18231j);
            C20083m c20083m2 = eVar.f99668l;
            return new C17615q(interfaceC16686tM95213p, c20083m2.m95208k(c20083m2.f99642a, c20087q2.m95241e().m95226c("Content-Type")), EnumC16662f.NETWORK);
            c15510j0.f83335a = t10;
            InterfaceC17392a.c cVar2 = eVar.f99667k.f83335a;
            if (cVar2 != null) {
                C15510j0<C20087q> c15510j1 = eVar.f99669m;
                C20083m c20083m3 = eVar.f99668l;
                cVar2.getClass();
                c15510j1.f83335a = c20083m3.m95214q(cVar2);
                C20083m c20083m4 = eVar.f99668l;
                InterfaceC17392a.c cVar3 = eVar.f99667k.f83335a;
                cVar3.getClass();
                InterfaceC16686t interfaceC16686tM95212o = c20083m4.m95212o(cVar3);
                C20083m c20083m5 = eVar.f99668l;
                String str = c20083m5.f99642a;
                C20087q c20087q5 = eVar.f99669m.f83335a;
                if (c20087q5 != null && (c20084nM95241e = c20087q5.m95241e()) != null) {
                    strM95226c = c20084nM95241e.m95226c("Content-Type");
                }
                return new C17615q(interfaceC16686tM95212o, c20083m5.m95208k(str, strM95226c), EnumC16662f.NETWORK);
            }
            InterfaceC20088r interfaceC20088rM96975f = C20558e.m96975f(c20087q);
            eVar.f99666j = c20087q;
            eVar.f99664h = null;
            eVar.f99665i = 2;
            Object objM96974e = C20558e.m96974e(interfaceC20088rM96975f, this);
            if (objM96974e != objM10689f) {
                c20087q2 = c20087q;
                obj2 = objM96974e;
                c18231j = (C18231j) obj2;
                if (c18231j.size() > 0) {
                    return null;
                }
                InterfaceC16686t interfaceC16686tM95213p2 = eVar.f99668l.m95213p(c18231j);
                C20083m c20083m6 = eVar.f99668l;
                return new C17615q(interfaceC16686tM95213p2, c20083m6.m95208k(c20083m6.f99642a, c20087q2.m95241e().m95226c("Content-Type")), EnumC16662f.NETWORK);
            }
            return objM10689f;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C20087q c20087q, InterfaceC2014e<? super C17615q> interfaceC2014e) {
            return ((e) create(c20087q, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: x6.m$f */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher", m71961f = "NetworkFetcher.kt", m71962l = {244}, m71963m = "toImageSource")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f99671h;

        /* JADX INFO: renamed from: i */
        public Object f99672i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f99673j;

        /* JADX INFO: renamed from: l */
        public int f99675l;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f99673j = obj;
            this.f99675l |= Integer.MIN_VALUE;
            return C20083m.this.m95211n(null, this);
        }
    }

    /* JADX INFO: renamed from: x6.m$g */
    @InterfaceC13435f(m71960c = "coil3.network.NetworkFetcher", m71961f = "NetworkFetcher.kt", m71962l = {138, 153}, m71963m = "writeToDiskCache")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f99676h;

        /* JADX INFO: renamed from: i */
        public Object f99677i;

        /* JADX INFO: renamed from: j */
        public Object f99678j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f99679k;

        /* JADX INFO: renamed from: m */
        public int f99681m;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f99679k = obj;
            this.f99681m |= Integer.MIN_VALUE;
            return C20083m.this.m95215r(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20083m(String str, C1536q c1536q, InterfaceC20227i<? extends InterfaceC20079i> interfaceC20227i, InterfaceC20227i<? extends InterfaceC17392a> interfaceC20227i2, InterfaceC20227i<? extends InterfaceC20072b> interfaceC20227i3, InterfaceC20074d interfaceC20074d) {
        this.f99642a = str;
        this.f99643b = c1536q;
        this.f99644c = interfaceC20227i;
        this.f99645d = interfaceC20227i2;
        this.f99646e = interfaceC20227i3;
        this.f99647f = interfaceC20074d;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a A[PHI: r14
      0x012a: PHI (r14v9 x6.o) = (r14v7 x6.o), (r14v11 x6.o) binds: [B:57:0x0127, B:62:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0150 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #0 {Exception -> 0x004e, blocks: (B:21:0x0049, B:67:0x014c, B:69:0x0150), top: B:79:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, p6.a$c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, x6.q] */
    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) throws Exception {
        c cVar;
        C15510j0 c15510j0;
        C15510j0 c15510j1;
        C20083m c20083m;
        C15510j0 c15510j2;
        InterfaceC20072b.b bVar;
        C15510j0 c15510j3;
        C20083m c20083m2;
        Exception exc;
        C20085o c20085oM95189a;
        C15510j0 c15510j4;
        C20083m c20083m3;
        C17615q c17615q;
        InterfaceC17392a.c cVar2;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f99660m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f99660m = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object objM95205h = cVar.f99658k;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f99660m;
        if (i11 == 0) {
            C20234p.m95621b(objM95205h);
            C15510j0 c15510j5 = new C15510j0();
            c15510j5.f83335a = m95210m();
            try {
                c15510j1 = new C15510j0();
                if (c15510j5.f83335a != 0) {
                    Long lM88769d = m95207j().m88775P(((InterfaceC17392a.c) c15510j5.f83335a).mo85080r()).m88769d();
                    if (lM88769d != null && lM88769d.longValue() == 0) {
                        return new C17615q(m95212o((InterfaceC17392a.c) c15510j5.f83335a), m95208k(this.f99642a, null), EnumC16662f.DISK);
                    }
                    ?? M95214q = m95214q((InterfaceC17392a.c) c15510j5.f83335a);
                    c15510j1.f83335a = M95214q;
                    if (M95214q != 0) {
                        InterfaceC20072b value = this.f99646e.getValue();
                        C20087q c20087q = (C20087q) c15510j1.f83335a;
                        C20085o c20085oM95209l = m95209l();
                        C1536q c1536q = this.f99643b;
                        cVar.f99655h = this;
                        cVar.f99656i = c15510j5;
                        cVar.f99657j = c15510j1;
                        cVar.f99660m = 1;
                        Object objMo95187a = value.mo95187a(c20087q, c20085oM95209l, c1536q, cVar);
                        if (objMo95187a != objM10689f) {
                            c15510j3 = c15510j5;
                            objM95205h = objMo95187a;
                            c20083m2 = this;
                        }
                    }
                    return objM10689f;
                }
                c20083m = this;
                c15510j2 = c15510j5;
                bVar = null;
                C15510j0 c15510j6 = c15510j1;
                if (bVar != null) {
                    try {
                        c20085oM95189a = bVar.m95189a();
                        if (c20085oM95189a == null) {
                            C20085o c20085o = c20085oM95189a;
                            e eVar = new e(c15510j2, c20083m, c15510j6, c20085o, null);
                            cVar.f99655h = c20083m;
                            cVar.f99656i = c15510j2;
                            cVar.f99657j = null;
                            cVar.f99660m = 2;
                            objM95205h = c20083m.m95205h(c20085o, eVar, cVar);
                            if (objM95205h != objM10689f) {
                                c15510j4 = c15510j2;
                                c20083m3 = c20083m;
                                c17615q = (C17615q) objM95205h;
                                if (c17615q != null) {
                                    return c17615q;
                                }
                                C20085o c20085oM95209l2 = c20083m3.m95209l();
                                d dVar = c20083m3.new d(null);
                                cVar.f99655h = c15510j4;
                                cVar.f99656i = null;
                                cVar.f99660m = 3;
                                objM95205h = c20083m3.m95205h(c20085oM95209l2, dVar, cVar);
                                if (objM95205h != objM10689f) {
                                    c15510j0 = c15510j4;
                                    return (C17615q) objM95205h;
                                }
                            }
                        }
                        return objM10689f;
                    } catch (Exception e10) {
                        exc = e10;
                        c15510j0 = c15510j2;
                        cVar2 = (InterfaceC17392a.c) c15510j0.f83335a;
                        if (cVar2 == null) {
                            throw exc;
                        }
                        C20558e.m96972c(cVar2);
                        throw exc;
                    }
                }
                c20085oM95189a = c20083m.m95209l();
                C20085o c20085o2 = c20085oM95189a;
                e eVar2 = new e(c15510j2, c20083m, c15510j6, c20085o2, null);
                cVar.f99655h = c20083m;
                cVar.f99656i = c15510j2;
                cVar.f99657j = null;
                cVar.f99660m = 2;
                objM95205h = c20083m.m95205h(c20085o2, eVar2, cVar);
                if (objM95205h != objM10689f) {
                    c15510j4 = c15510j2;
                    c20083m3 = c20083m;
                    c17615q = (C17615q) objM95205h;
                    if (c17615q != null) {
                        return c17615q;
                    }
                    C20085o c20085oM95209l3 = c20083m3.m95209l();
                    d dVar2 = c20083m3.new d(null);
                    cVar.f99655h = c15510j4;
                    cVar.f99656i = null;
                    cVar.f99660m = 3;
                    objM95205h = c20083m3.m95205h(c20085oM95209l3, dVar2, cVar);
                    if (objM95205h != objM10689f) {
                        c15510j0 = c15510j4;
                        return (C17615q) objM95205h;
                    }
                }
                return objM10689f;
            } catch (Exception e11) {
                e = e11;
                c15510j0 = c15510j5;
                exc = e;
                cVar2 = (InterfaceC17392a.c) c15510j0.f83335a;
                if (cVar2 == null) {
                    throw exc;
                }
                C20558e.m96972c(cVar2);
                throw exc;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c15510j0 = (C15510j0) cVar.f99655h;
                try {
                    C20234p.m95621b(objM95205h);
                    return (C17615q) objM95205h;
                } catch (Exception e12) {
                    e = e12;
                    exc = e;
                    cVar2 = (InterfaceC17392a.c) c15510j0.f83335a;
                    if (cVar2 == null) {
                        throw exc;
                    }
                    C20558e.m96972c(cVar2);
                    throw exc;
                }
            }
            c15510j4 = (C15510j0) cVar.f99656i;
            c20083m3 = (C20083m) cVar.f99655h;
            try {
                C20234p.m95621b(objM95205h);
                c17615q = (C17615q) objM95205h;
                if (c17615q != null) {
                    return c17615q;
                }
                C20085o c20085oM95209l4 = c20083m3.m95209l();
                d dVar3 = c20083m3.new d(null);
                cVar.f99655h = c15510j4;
                cVar.f99656i = null;
                cVar.f99660m = 3;
                objM95205h = c20083m3.m95205h(c20085oM95209l4, dVar3, cVar);
                if (objM95205h != objM10689f) {
                    c15510j0 = c15510j4;
                    return (C17615q) objM95205h;
                }
                return objM10689f;
            } catch (Exception e13) {
                exc = e13;
                c15510j0 = c15510j4;
                cVar2 = (InterfaceC17392a.c) c15510j0.f83335a;
                if (cVar2 == null) {
                    throw exc;
                }
                C20558e.m96972c(cVar2);
                throw exc;
            }
        }
        c15510j1 = (C15510j0) cVar.f99657j;
        c15510j3 = (C15510j0) cVar.f99656i;
        c20083m2 = (C20083m) cVar.f99655h;
        try {
            C20234p.m95621b(objM95205h);
        } catch (Exception e14) {
            exc = e14;
            c15510j0 = c15510j3;
            cVar2 = (InterfaceC17392a.c) c15510j0.f83335a;
            if (cVar2 == null) {
                throw exc;
            }
            C20558e.m96972c(cVar2);
            throw exc;
        }
        bVar = (InterfaceC20072b.b) objM95205h;
        if (bVar.m95190b() != null) {
            return new C17615q(c20083m2.m95212o((InterfaceC17392a.c) c15510j3.f83335a), c20083m2.m95208k(c20083m2.f99642a, bVar.m95190b().m95241e().m95226c("Content-Type")), EnumC16662f.DISK);
        }
        c15510j2 = c15510j3;
        c20083m = c20083m2;
        C15510j0 c15510j7 = c15510j1;
        if (bVar != null) {
            c20085oM95189a = bVar.m95189a();
            if (c20085oM95189a == null) {
                C20085o c20085o3 = c20085oM95189a;
                e eVar3 = new e(c15510j2, c20083m, c15510j7, c20085o3, null);
                cVar.f99655h = c20083m;
                cVar.f99656i = c15510j2;
                cVar.f99657j = null;
                cVar.f99660m = 2;
                objM95205h = c20083m.m95205h(c20085o3, eVar3, cVar);
                if (objM95205h != objM10689f) {
                    c15510j4 = c15510j2;
                    c20083m3 = c20083m;
                    c17615q = (C17615q) objM95205h;
                    if (c17615q != null) {
                        return c17615q;
                    }
                    C20085o c20085oM95209l5 = c20083m3.m95209l();
                    d dVar4 = c20083m3.new d(null);
                    cVar.f99655h = c15510j4;
                    cVar.f99656i = null;
                    cVar.f99660m = 3;
                    objM95205h = c20083m3.m95205h(c20085oM95209l5, dVar4, cVar);
                    if (objM95205h != objM10689f) {
                        c15510j0 = c15510j4;
                        return (C17615q) objM95205h;
                    }
                }
            }
            return objM10689f;
        }
        c20085oM95189a = c20083m.m95209l();
        C20085o c20085o4 = c20085oM95189a;
        e eVar4 = new e(c15510j2, c20083m, c15510j7, c20085o4, null);
        cVar.f99655h = c20083m;
        cVar.f99656i = c15510j2;
        cVar.f99657j = null;
        cVar.f99660m = 2;
        objM95205h = c20083m.m95205h(c20085o4, eVar4, cVar);
        if (objM95205h != objM10689f) {
            c15510j4 = c15510j2;
            c20083m3 = c20083m;
            c17615q = (C17615q) objM95205h;
            if (c17615q != null) {
                return c17615q;
            }
            C20085o c20085oM95209l6 = c20083m3.m95209l();
            d dVar5 = c20083m3.new d(null);
            cVar.f99655h = c15510j4;
            cVar.f99656i = null;
            cVar.f99660m = 3;
            objM95205h = c20083m3.m95205h(c20085oM95209l6, dVar5, cVar);
            if (objM95205h != objM10689f) {
                c15510j0 = c15510j4;
                return (C17615q) objM95205h;
            }
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: h */
    public final <T> Object m95205h(C20085o c20085o, InterfaceC16571p<? super C20087q, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        if (this.f99643b.m8126h().m8009b()) {
            C20559f.m96976a();
        }
        return this.f99644c.getValue().mo720a(c20085o, new b(interfaceC16571p, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: i */
    public final String m95206i() {
        String strM8122d = this.f99643b.m8122d();
        return strM8122d == null ? this.f99642a : strM8122d;
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC18249s m95207j() {
        AbstractC18249s fileSystem;
        InterfaceC17392a value = this.f99645d.getValue();
        return (value == null || (fileSystem = value.getFileSystem()) == null) ? this.f99643b.m8125g() : fileSystem;
    }

    /* JADX INFO: renamed from: k */
    public final String m95208k(String str, String str2) {
        String strM73696b;
        if ((str2 == null || C19606c0.m93828U(str2, "text/plain", false, 2, null)) && (strM73696b = C13899v.f77221a.m73696b(str)) != null) {
            return strM73696b;
        }
        if (str2 != null) {
            return C19614g0.m93906f1(str2, ';', null, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final C20085o m95209l() {
        C20084n.a aVarM95227d = C20078h.m95196b(this.f99643b).m95227d();
        boolean zM8009b = this.f99643b.m8123e().m8009b();
        boolean z10 = this.f99643b.m8126h().m8009b() && this.f99647f.mo95192b();
        if (!z10 && zM8009b) {
            aVarM95227d.m95230c("Cache-Control", "only-if-cached, max-stale=2147483647");
        } else if (!z10 || zM8009b) {
            if (!z10 && !zM8009b) {
                aVarM95227d.m95230c("Cache-Control", "no-cache, only-if-cached");
            }
        } else if (this.f99643b.m8123e().m8010c()) {
            aVarM95227d.m95230c("Cache-Control", "no-cache");
        } else {
            aVarM95227d.m95230c("Cache-Control", "no-cache, no-store");
        }
        return new C20085o(this.f99642a, C20078h.m95197c(this.f99643b), aVarM95227d.m95229b(), C20078h.m95195a(this.f99643b));
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC17392a.c m95210m() {
        InterfaceC17392a value;
        if (!this.f99643b.m8123e().m8009b() || (value = this.f99645d.getValue()) == null) {
            return null;
        }
        return value.mo85074b(m95206i());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m95211n(InterfaceC20088r interfaceC20088r, InterfaceC2014e<? super InterfaceC16686t> interfaceC2014e) throws Throwable {
        f fVar;
        C20083m c20083m;
        C18231j c18231j;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f99675l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f99675l = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        Object obj = fVar.f99673j;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar.f99675l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C18231j c18231j2 = new C18231j();
            fVar.f99671h = this;
            fVar.f99672i = c18231j2;
            fVar.f99675l = 1;
            if (interfaceC20088r.mo95245h(c18231j2, fVar) == objM10689f) {
                return objM10689f;
            }
            c20083m = this;
            c18231j = c18231j2;
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c18231j = (C18231j) fVar.f99672i;
            c20083m = (C20083m) fVar.f99671h;
            C20234p.m95621b(obj);
        }
        return c20083m.m95213p(c18231j);
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC16686t m95212o(InterfaceC17392a.c cVar) {
        return C16687u.m83537d(cVar.getData(), m95207j(), m95206i(), cVar, null, 16, null);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC16686t m95213p(C18231j c18231j) {
        return C16687u.m83536c(c18231j, m95207j(), null, 4, null);
    }

    /* JADX INFO: renamed from: q */
    public final C20087q m95214q(InterfaceC17392a.c cVar) throws Throwable {
        Throwable th2;
        C20087q c20087qM95185a;
        try {
            InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(m95207j().mo88546e0(cVar.mo85080r()));
            try {
                c20087qM95185a = C20071a.f99624a.m95185a(interfaceC18235lM88561d);
                if (interfaceC18235lM88561d != null) {
                    try {
                        interfaceC18235lM88561d.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                th2 = null;
            } catch (Throwable th4) {
                if (interfaceC18235lM88561d != null) {
                    try {
                        interfaceC18235lM88561d.close();
                    } catch (Throwable th5) {
                        C20220e.m95598a(th4, th5);
                    }
                }
                th2 = th4;
                c20087qM95185a = null;
            }
            if (th2 == null) {
                return c20087qM95185a;
            }
            throw th2;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x0121  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0104, code lost:
    
        if (r0.mo95244Y0(r14, r3, r7) == r1) goto L62;
     */
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m95215r(InterfaceC17392a.c cVar, C20087q c20087q, C20085o c20085o, C20087q c20087q2, InterfaceC2014e<? super InterfaceC17392a.c> interfaceC2014e) throws Exception {
        g gVar;
        C20083m c20083m;
        C20087q c20087q3;
        InterfaceC17392a.b bVarMo85073a;
        C20087q c20087q4;
        C20087q c20087q5;
        InterfaceC20088r interfaceC20088rM95239c;
        InterfaceC20088r interfaceC20088rM95239c2;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f99681m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f99681m = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        g gVar2 = gVar;
        Object objMo95188b = gVar2.f99679k;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar2.f99681m;
        Throwable th2 = null;
        if (i11 == 0) {
            C20234p.m95621b(objMo95188b);
            if (!this.f99643b.m8123e().m8010c()) {
                if (cVar != null) {
                    C20558e.m96972c(cVar);
                }
                return null;
            }
            InterfaceC20072b value = this.f99646e.getValue();
            C1536q c1536q = this.f99643b;
            gVar2.f99676h = this;
            gVar2.f99677i = cVar;
            gVar2.f99678j = c20087q2;
            gVar2.f99681m = 1;
            objMo95188b = value.mo95188b(c20087q, c20085o, c20087q2, c1536q, gVar2);
            if (objMo95188b != objM10689f) {
                c20083m = this;
                c20087q3 = c20087q2;
            }
            return objM10689f;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bVarMo85073a = (InterfaceC17392a.b) gVar2.f99678j;
            c20087q5 = (C20087q) gVar2.f99677i;
            c20087q4 = (C20087q) gVar2.f99676h;
            try {
                C20234p.m95621b(objMo95188b);
                return bVarMo85073a.mo85077a();
            } catch (Exception e10) {
                e = e10;
                C20558e.m96970a(bVarMo85073a);
                interfaceC20088rM95239c = c20087q4.m95239c();
                if (interfaceC20088rM95239c != null) {
                    C20558e.m96972c(interfaceC20088rM95239c);
                }
                interfaceC20088rM95239c2 = c20087q5.m95239c();
                if (interfaceC20088rM95239c2 != null) {
                    C20558e.m96972c(interfaceC20088rM95239c2);
                }
                throw e;
            }
        }
        C20087q c20087q6 = (C20087q) gVar2.f99678j;
        InterfaceC17392a.c cVar2 = (InterfaceC17392a.c) gVar2.f99677i;
        c20083m = (C20083m) gVar2.f99676h;
        C20234p.m95621b(objMo95188b);
        c20087q3 = c20087q6;
        cVar = cVar2;
        C20087q c20087qM95191a = ((InterfaceC20072b.c) objMo95188b).m95191a();
        if (c20087qM95191a == null) {
            return null;
        }
        if (cVar != null) {
            bVarMo85073a = cVar.mo85079R0();
        } else {
            InterfaceC17392a value2 = c20083m.f99645d.getValue();
            bVarMo85073a = value2 != null ? value2.mo85073a(c20083m.m95206i()) : null;
        }
        if (bVarMo85073a == null) {
            return null;
        }
        try {
            InterfaceC18233k interfaceC18233kM88560c = C18219e0.m88560c(c20083m.m95207j().mo85139c0(bVarMo85073a.mo85078r(), false));
            try {
                C20071a.f99624a.m95186b(c20087qM95191a, interfaceC18233kM88560c);
                C20221e0 c20221e0 = C20221e0.f100007a;
                if (interfaceC18233kM88560c != null) {
                    try {
                        interfaceC18233kM88560c.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (interfaceC18233kM88560c != null) {
                    try {
                        interfaceC18233kM88560c.close();
                    } catch (Throwable th5) {
                        C20220e.m95598a(th2, th5);
                    }
                }
            }
            if (th2 != null) {
                throw th2;
            }
            InterfaceC20088r interfaceC20088rM95239c3 = c20087qM95191a.m95239c();
            if (interfaceC20088rM95239c3 != null) {
                AbstractC18249s abstractC18249sM95207j = c20083m.m95207j();
                C18238m0 data = bVarMo85073a.getData();
                gVar2.f99676h = c20087q3;
                gVar2.f99677i = c20087qM95191a;
                gVar2.f99678j = bVarMo85073a;
                gVar2.f99681m = 2;
            }
            c20087q4 = c20087q3;
            c20087q5 = c20087qM95191a;
            return bVarMo85073a.mo85077a();
        } catch (Exception e11) {
            e = e11;
            c20087q4 = c20087q3;
            c20087q5 = c20087qM95191a;
            C20558e.m96970a(bVarMo85073a);
            interfaceC20088rM95239c = c20087q4.m95239c();
            if (interfaceC20088rM95239c != null) {
                C20558e.m96972c(interfaceC20088rM95239c);
            }
            interfaceC20088rM95239c2 = c20087q5.m95239c();
            if (interfaceC20088rM95239c2 != null) {
                C20558e.m96972c(interfaceC20088rM95239c2);
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: x6.m$a */
    public static final class a implements InterfaceC17610l.a<C16410g0> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20227i<InterfaceC20079i> f99648a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC20227i<InterfaceC20072b> f99649b;

        /* JADX INFO: renamed from: c */
        public final C20555b<Context, InterfaceC20074d> f99650c;

        /* JADX INFO: renamed from: x6.m$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C21790a extends C15521p implements InterfaceC16567l<Context, InterfaceC20074d> {

            /* JADX INFO: renamed from: b */
            public static final C21790a f99651b = new C21790a();

            public C21790a() {
                super(1, C20076f.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final InterfaceC20074d invoke(Context context) {
                return C20076f.m95194a(context);
            }
        }

        public a(InterfaceC16556a<? extends InterfaceC20079i> interfaceC16556a, InterfaceC16556a<? extends InterfaceC20072b> interfaceC16556a2, InterfaceC16567l<? super Context, ? extends InterfaceC20074d> interfaceC16567l) {
            this.f99648a = C20228j.m95603a(interfaceC16556a);
            this.f99649b = C20228j.m95603a(interfaceC16556a2);
            this.f99650c = C20556c.m96969a(interfaceC16567l);
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC20072b m95216b() {
            return InterfaceC20072b.f99626b;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC17392a m95217c(InterfaceC16424r interfaceC16424r) {
            return interfaceC16424r.mo82640a();
        }

        /* JADX INFO: renamed from: e */
        private final boolean m95218e(C16410g0 c16410g0) {
            return C15526s.m79938b(c16410g0.m82573c(), SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) || C15526s.m79938b(c16410g0.m82573c(), SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS);
        }

        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(C16410g0 c16410g0, C1536q c1536q, final InterfaceC16424r interfaceC16424r) {
            if (m95218e(c16410g0)) {
                return new C20083m(c16410g0.toString(), c1536q, this.f99648a, C20228j.m95603a(new InterfaceC16556a() { // from class: x6.k
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C20083m.a.m95217c(interfaceC16424r);
                    }
                }), this.f99649b, this.f99650c.m96968a(c1536q.m8121c()));
            }
            return null;
        }

        public /* synthetic */ a(InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16567l interfaceC16567l, int i10, C15509j c15509j) {
            this(interfaceC16556a, (i10 & 2) != 0 ? new InterfaceC16556a() { // from class: x6.l
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return C20083m.a.m95216b();
                }
            } : interfaceC16556a2, (i10 & 4) != 0 ? C21790a.f99651b : interfaceC16567l);
        }
    }
}
