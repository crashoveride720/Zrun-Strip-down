package om;

import androidx.lifecycle.C1054s0;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import ca.C2159b;
import co.C2524c;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.blankj.utilcode.util.C8191c;
import com.drake.net.exception.NetException;
import com.qix.library.bean.MoreDial;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.model.ClassifyClockDialResponse;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15938e;
import ma.C15939f;
import ma.C15940g;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p328fa.C13634a;
import p391ia.AbstractC14578c;
import p409j8.C14786h;
import p411ja.C14805a;
import p467lq.C15836a;
import p512oa.C16731a;
import p585ql.C17762r;
import p585ql.C17778z;
import p614rp.C18248r0;
import p663ul.C19098b;
import p687vo.C19606c0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: om.x1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16989x1 extends C1637f {

    /* JADX INFO: renamed from: P */
    public static final b f87486P = new b(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Integer> f87487A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Integer> f87488B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Integer> f87489C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Integer> f87490D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<Boolean> f87491E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<Boolean> f87492F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<ClassifyClockDialResponse> f87493G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<ClassifyClockDialResponse> f87494H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2058w<Boolean> f87495I;

    /* JADX INFO: renamed from: J */
    public final InterfaceC2041k0<Boolean> f87496J;

    /* JADX INFO: renamed from: K */
    public final InterfaceC2058w<Boolean> f87497K;

    /* JADX INFO: renamed from: L */
    public final InterfaceC2041k0<Boolean> f87498L;

    /* JADX INFO: renamed from: M */
    public final C19098b f87499M;

    /* JADX INFO: renamed from: N */
    public String f87500N;

    /* JADX INFO: renamed from: O */
    public final l f87501O;

    /* JADX INFO: renamed from: s */
    public InterfaceC20820b2 f87502s;

    /* JADX INFO: renamed from: t */
    public long f87503t;

    /* JADX INFO: renamed from: u */
    public boolean f87504u;

    /* JADX INFO: renamed from: v */
    public InterfaceC20820b2 f87505v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<ClassifyClockDialResponse> f87506w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<ClassifyClockDialResponse> f87507x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<Integer> f87508y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<Integer> f87509z;

    /* JADX INFO: renamed from: om.x1$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$1", m71961f = "MassiveDialViewModel.kt", m71962l = {87}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87510h;

        /* JADX INFO: renamed from: om.x1$a$a, reason: collision with other inner class name */
        public static final class C21756a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16989x1 f87512a;

            public C21756a(C16989x1 c16989x1) {
                this.f87512a = c16989x1;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(MoreDial moreDial, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (moreDial != null) {
                    this.f87512a.m84443r0(moreDial.getType());
                    this.f87512a.m84446u0();
                    if (!this.f87512a.m84441o0() && ((Boolean) this.f87512a.f87491E.getValue()).booleanValue()) {
                        this.f87512a.f87491E.setValue(C13431b.m71954a(false));
                        C21275b0.f103086a.m99175p("vip_dial_unlocked", C13431b.m71954a(false));
                    }
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new a(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87510h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<MoreDial> interfaceC2041k0M86817Q1 = C17762r.f90892k1.m86958a().m86817Q1();
                C21756a c21756a = new C21756a(C16989x1.this);
                this.f87510h = 1;
                if (interfaceC2041k0M86817Q1.mo1397a(c21756a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: om.x1$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$downloadBin$1", m71961f = "MassiveDialViewModel.kt", m71962l = {251, 253}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f87513h;

        /* JADX INFO: renamed from: i */
        public int f87514i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f87515j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f87516k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C16989x1 f87517l;

        /* JADX INFO: renamed from: om.x1$c$a */
        public static final class a extends AbstractC14578c {

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C16989x1 f87518d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C16989x1 c16989x1) {
                super(0L, 1, null);
                this.f87518d = c16989x1;
            }

            @Override // p391ia.AbstractC14578c
            /* JADX INFO: renamed from: d */
            public void mo67912d(C13634a c13634a) {
                c13634a.getClass();
                C15836a.f84054a.m80962q(this.f87518d.m8338O()).mo80953a("表盘文件下载进度：" + c13634a.m72708b(), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: om.x1$c$b */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Get$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

            /* JADX INFO: renamed from: h */
            public int f87519h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f87520i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f87521j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f87522k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f87523l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f87521j = str;
                this.f87522k = obj;
                this.f87523l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                b bVar = new b(this.f87521j, this.f87522k, this.f87523l, interfaceC2014e);
                bVar.f87520i = obj;
                return bVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f87519h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f87520i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15940g c15940g = new C15940g();
                String str = this.f87521j;
                Object obj2 = this.f87522k;
                InterfaceC16567l interfaceC16567l = this.f87523l;
                c15940g.m81405u(str);
                c15940g.mo81404t(EnumC15937d.GET);
                c15940g.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15940g.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15940g);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15940g.m81395k(), C15512k0.m79901j(File.class));
                Response responseExecute = c15940g.m81394j().newCall(c15940g.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(File.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (File) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.io.File");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, C16989x1 c16989x1, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f87516k = str;
            this.f87517l = c16989x1;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m84454j(C16989x1 c16989x1, C15940g c15940g) {
            c15940g.m81386a(new a(c16989x1));
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = new c(this.f87516k, this.f87517l, interfaceC2014e);
            cVar.f87515j = obj;
            return cVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x009b, code lost:
        
            if (r2.m84404K0(r11, r10) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f87515j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87514i;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            String str = this.f87516k;
            final C16989x1 c16989x1 = this.f87517l;
            C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new b(str, null, new InterfaceC16567l() { // from class: om.y1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return C16989x1.c.m84454j(c16989x1, (C15940g) obj2);
                }
            }, null), 2, null));
            this.f87515j = C13441l.m71974a(interfaceC20877n0);
            this.f87514i = 1;
            obj = c14805a.mo76751o0(this);
            if (obj != objM10689f) {
            }
            return objM10689f;
            File file = (File) obj;
            C15836a.f84054a.m80962q(this.f87517l.m8338O()).mo80953a("表盘文件下载成功：" + file.getPath(), new Object[0]);
            C16989x1 c16989x2 = this.f87517l;
            this.f87515j = C13441l.m71974a(interfaceC20877n0);
            this.f87513h = C13441l.m71974a(file);
            this.f87514i = 2;
        }
    }

    /* JADX INFO: renamed from: om.x1$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$fetchClockDialList$1", m71961f = "MassiveDialViewModel.kt", m71962l = {222}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f87524h;

        /* JADX INFO: renamed from: i */
        public int f87525i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f87527k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f87527k = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new d(this.f87527k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87525i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                String language = C8191c.m43374c().getLanguage();
                C19098b c19098b = C16989x1.this.f87499M;
                String strValueOf = String.valueOf(this.f87527k);
                language.getClass();
                this.f87524h = C13441l.m71974a(language);
                this.f87525i = 1;
                dVar = this;
                obj = C19098b.m92531c(c19098b, strValueOf, language, null, dVar, 4, null);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                dVar = this;
            }
            ClassifyClockDialResponse classifyClockDialResponse = (ClassifyClockDialResponse) obj;
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80953a("分类表盘数据：" + classifyClockDialResponse, new Object[0]);
            C16989x1.this.f87506w.setValue(classifyClockDialResponse);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: om.x1$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$fetchDialInfo$1", m71961f = "MassiveDialViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87528h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return new e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f87528h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C17762r.f90892k1.m86958a().m86876f2();
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: om.x1$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$fetchVipDialList$1", m71961f = "MassiveDialViewModel.kt", m71962l = {210}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87529h;

        /* JADX INFO: renamed from: i */
        public Object f87530i;

        /* JADX INFO: renamed from: j */
        public int f87531j;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87531j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int iM99171i = C21275b0.f103086a.m99171i("device_serial_num", -1);
                if (iM99171i != -1) {
                    String language = C8191c.m43374c().getLanguage();
                    C19098b c19098b = C16989x1.this.f87499M;
                    String strValueOf = String.valueOf(iM99171i);
                    language.getClass();
                    this.f87530i = C13441l.m71974a(language);
                    this.f87529h = iM99171i;
                    this.f87531j = 1;
                    obj = c19098b.m92535f(strValueOf, language, "vip", this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                }
                return C20221e0.f100007a;
            }
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ClassifyClockDialResponse classifyClockDialResponse = (ClassifyClockDialResponse) obj;
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80953a("VIP表盘数据：" + classifyClockDialResponse, new Object[0]);
            C16989x1.this.f87493G.setValue(classifyClockDialResponse);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: om.x1$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$fetchVipDialListAndUpdateState$1", m71961f = "MassiveDialViewModel.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87533h;

        /* JADX INFO: renamed from: i */
        public Object f87534i;

        /* JADX INFO: renamed from: j */
        public int f87535j;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<ClassifyClockDialResponse.C12363b> listM67077d;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87535j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                int iM99171i = C21275b0.f103086a.m99171i("device_serial_num", -1);
                if (iM99171i != -1) {
                    String language = C8191c.m43374c().getLanguage();
                    C19098b c19098b = C16989x1.this.f87499M;
                    String strValueOf = String.valueOf(iM99171i);
                    language.getClass();
                    this.f87534i = C13441l.m71974a(language);
                    this.f87533h = iM99171i;
                    this.f87535j = 1;
                    obj = c19098b.m92535f(strValueOf, language, "vip", this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                }
                return C20221e0.f100007a;
            }
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ClassifyClockDialResponse classifyClockDialResponse = (ClassifyClockDialResponse) obj;
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80953a("VIP表盘数据：" + classifyClockDialResponse, new Object[0]);
            if (classifyClockDialResponse != null && (listM67077d = classifyClockDialResponse.m67077d()) != null && (!listM67077d.isEmpty())) {
                C16989x1.this.f87493G.setValue(classifyClockDialResponse);
                C16989x1.this.f87495I.setValue(C13431b.m71954a(true));
                C16989x1.this.m84437I0(true);
            } else if (!C16989x1.this.m84441o0()) {
                C16989x1.this.f87495I.setValue(C13431b.m71954a(false));
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: om.x1$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel", m71961f = "MassiveDialViewModel.kt", m71962l = {268}, m71963m = "starPush")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f87537h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f87538i;

        /* JADX INFO: renamed from: k */
        public int f87540k;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f87538i = obj;
            this.f87540k |= Integer.MIN_VALUE;
            return C16989x1.this.m84404K0(null, this);
        }
    }

    /* JADX INFO: renamed from: om.x1$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$startConnectionMonitor$1", m71961f = "MassiveDialViewModel.kt", m71962l = {324}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87541h;

        /* JADX INFO: renamed from: om.x1$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C16989x1 f87543a;

            public a(C16989x1 c16989x1) {
                this.f87543a = c16989x1;
            }

            /* JADX INFO: renamed from: a */
            public final Object m84456a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (this.f87543a.f87504u && i10 != C17762r.f90892k1.m86960c()) {
                    C15836a.f84054a.m80962q(this.f87543a.m8338O()).mo80959n("推送过程中蓝牙断开，状态: " + i10, new Object[0]);
                    this.f87543a.m84401F0();
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m84456a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87541h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M86799K1 = C17762r.f90892k1.m86958a().m86799K1();
                a aVar = new a(C16989x1.this);
                this.f87541h = 1;
                if (interfaceC2041k0M86799K1.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: om.x1$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$startProgressTimeout$1", m71961f = "MassiveDialViewModel.kt", m71962l = {292}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87544h;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x002b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0034  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:14:0x002c). Please report as a decompilation issue!!! */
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
                int r1 = r7.f87544h
                r2 = 1
                if (r1 == 0) goto L16
                if (r1 != r2) goto Lf
                p739xn.C20234p.m95621b(r8)
                goto L2c
            Lf:
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                p614rp.C18248r0.m88772a(r8)
                r8 = 0
                return r8
            L16:
                p739xn.C20234p.m95621b(r8)
            L19:
                om.x1 r8 = om.C16989x1.this
                boolean r8 = om.C16989x1.m84423g0(r8)
                if (r8 == 0) goto L4b
                r7.f87544h = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r8 = p766yo.C20917x0.m98062a(r3, r7)
                if (r8 != r0) goto L2c
                return r0
            L2c:
                om.x1 r8 = om.C16989x1.this
                boolean r8 = om.C16989x1.m84423g0(r8)
                if (r8 == 0) goto L19
                long r3 = java.lang.System.currentTimeMillis()
                om.x1 r8 = om.C16989x1.this
                long r5 = om.C16989x1.m84415Y(r8)
                long r3 = r3 - r5
                r5 = 60000(0xea60, double:2.9644E-319)
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L19
                om.x1 r8 = om.C16989x1.this
                om.C16989x1.m84425i0(r8)
            L4b:
                xn.e0 r8 = p739xn.C20221e0.f100007a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: om.C16989x1.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: om.x1$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.MassiveDialViewModel$unlockVip$1", m71961f = "MassiveDialViewModel.kt", m71962l = {162}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f87546h;

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C16989x1.this.new k(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f87546h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                if (!((Boolean) C16989x1.this.f87495I.getValue()).booleanValue()) {
                    C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80959n("设备不支持VIP表盘", new Object[0]);
                    return C20221e0.f100007a;
                }
                C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80953a("解锁VIP表盘", new Object[0]);
                C16989x1.this.f87491E.setValue(C13431b.m71954a(true));
                C21275b0.f103086a.m99175p("vip_dial_unlocked", C13431b.m71954a(true));
                C16989x1.this.m84445t0();
                this.f87546h = 1;
                if (C20917x0.m98062a(300L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            if (C16989x1.this.f87493G.getValue() == null) {
                C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80959n("VIP表盘数据仍为空，再次请求", new Object[0]);
                C16989x1.this.m84445t0();
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: om.x1$l */
    public static final class l implements UpdateListener {
        public l() {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateProgress(float f10) {
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80956h("推送表盘进度：" + f10, new Object[0]);
            C16989x1.this.f87487A.setValue(1);
            C16989x1.this.f87508y.setValue(Integer.valueOf((int) f10));
            C16989x1.this.m84403H0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onResponseUpdateRequest(int i10) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onReturnNewVersionInfo(int i10, String str, int i11) {
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateCompleted() {
            C16989x1.this.f87487A.setValue(2);
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80956h("推送表盘成功", new Object[0]);
            C16989x1.this.f87504u = false;
            C16989x1.this.m84431p0();
        }

        @Override // com.qix.library.sdk.UpdateListener
        public void onUpdateError() {
            C16989x1.this.f87487A.setValue(3);
            C15836a.f84054a.m80962q(C16989x1.this.m8338O()).mo80954b("推送表盘失败", new Object[0]);
            C16989x1.this.f87504u = false;
            C16989x1.this.m84431p0();
        }
    }

    public C16989x1() {
        InterfaceC2058w<ClassifyClockDialResponse> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f87506w = interfaceC2058wM8759a;
        this.f87507x = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<Integer> interfaceC2058wM8759a2 = C2045m0.m8759a(0);
        this.f87508y = interfaceC2058wM8759a2;
        this.f87509z = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<Integer> interfaceC2058wM8759a3 = C2045m0.m8759a(-1);
        this.f87487A = interfaceC2058wM8759a3;
        this.f87488B = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<Integer> interfaceC2058wM8759a4 = C2045m0.m8759a(0);
        this.f87489C = interfaceC2058wM8759a4;
        this.f87490D = C2030f.m8696b(interfaceC2058wM8759a4);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a5 = C2045m0.m8759a(bool);
        this.f87491E = interfaceC2058wM8759a5;
        this.f87492F = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<ClassifyClockDialResponse> interfaceC2058wM8759a6 = C2045m0.m8759a(null);
        this.f87493G = interfaceC2058wM8759a6;
        this.f87494H = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a7 = C2045m0.m8759a(bool);
        this.f87495I = interfaceC2058wM8759a7;
        this.f87496J = C2030f.m8696b(interfaceC2058wM8759a7);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a8 = C2045m0.m8759a(bool);
        this.f87497K = interfaceC2058wM8759a8;
        this.f87498L = C2030f.m8696b(interfaceC2058wM8759a8);
        this.f87499M = new C19098b();
        interfaceC2058wM8759a7.setValue(Boolean.valueOf(m84441o0()));
        interfaceC2058wM8759a5.setValue(Boolean.valueOf(C21275b0.f103086a.m99167a("vip_dial_unlocked", false)));
        m8339P(new a(null));
        m84446u0();
        this.f87501O = new l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public final void m84401F0() {
        this.f87504u = false;
        this.f87487A.setValue(5);
        m84431p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final void m84402G0() {
        C15836a.f84054a.m80962q(m8338O()).mo80959n("推送超时 - 60秒无进度响应", new Object[0]);
        this.f87504u = false;
        this.f87487A.setValue(4);
        m84431p0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final void m84403H0() {
        this.f87503t = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: K0 */
    public final Object m84404K0(File file, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        h hVar;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f87540k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f87540k = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        h hVar2 = hVar;
        Object objM86989b = hVar2.f87538i;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar2.f87540k;
        if (i11 == 0) {
            C20234p.m95621b(objM86989b);
            C15836a.f84054a.m80962q(m8338O()).mo80956h("开始推送表盘！", new Object[0]);
            this.f87487A.setValue(C13431b.m71958e(0));
            C17778z c17778z = C17778z.f91519a;
            hVar2.f87537h = file;
            hVar2.f87540k = 1;
            objM86989b = C17778z.m86989b(c17778z, "massive_dial", 0, 0L, hVar2, 6, null);
            if (objM86989b == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            file = (File) hVar2.f87537h;
            C20234p.m95621b(objM86989b);
        }
        if (!((Boolean) objM86989b).booleanValue()) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("升级通道被占用超时，表盘推送失败", new Object[0]);
            this.f87487A.setValue(C13431b.m71958e(3));
            m84431p0();
            return C20221e0.f100007a;
        }
        m84406M0();
        m84405L0();
        byte[] bArrM76632a = C14786h.m76632a(file);
        UpdateManager.getInstance().init(this.f87501O, false);
        UpdateManager.getInstance().startUpdate(bArrM76632a);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: L0 */
    private final void m84405L0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87505v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87505v = C20852i.m97865d(C1064x0.m5375a(this), null, null, new i(null), 3, null);
    }

    /* JADX INFO: renamed from: M0 */
    private final void m84406M0() {
        m84430n0();
        this.f87503t = System.currentTimeMillis();
        this.f87504u = true;
        this.f87502s = C20852i.m97865d(C1064x0.m5375a(this), null, null, new j(null), 3, null);
    }

    /* JADX INFO: renamed from: N0 */
    private final void m84407N0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87505v;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87505v = null;
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m84408R(C16989x1 c16989x1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c16989x1.m8338O()).mo80954b("请求VIP表盘发生错误：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static C20221e0 m84409S(C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m84410T(C16989x1 c16989x1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c16989x1.m8338O()).mo80954b("下载表盘失败：" + th2, new Object[0]);
        c16989x1.f87487A.setValue(3);
        c16989x1.m84431p0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static C20221e0 m84411U(C16989x1 c16989x1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c16989x1.m8338O()).mo80954b("请求VIP表盘发生错误：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V */
    public static C20221e0 m84412V(C16989x1 c16989x1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        th2.getClass();
        C15836a.f84054a.m80962q(c16989x1.m8338O()).mo80954b("请求海量表盘发生错误：" + th2, new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: W */
    public static C20221e0 m84413W(C16989x1 c16989x1, C16731a c16731a, Throwable th2) {
        c16731a.getClass();
        c16989x1.f87497K.setValue(Boolean.FALSE);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n0 */
    private final void m84430n0() {
        InterfaceC20820b2 interfaceC20820b2 = this.f87502s;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f87502s = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public final void m84431p0() {
        m84430n0();
        m84407N0();
        try {
            UpdateManager.getInstance().close();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "关闭UpdateManager出错", new Object[0]);
        }
        C17778z.f91519a.m86991c("massive_dial");
    }

    /* JADX INFO: renamed from: A0 */
    public final InterfaceC2041k0<Integer> m84432A0() {
        return this.f87509z;
    }

    /* JADX INFO: renamed from: B0 */
    public final InterfaceC2041k0<Integer> m84433B0() {
        return this.f87488B;
    }

    /* JADX INFO: renamed from: C0 */
    public final InterfaceC2041k0<ClassifyClockDialResponse> m84434C0() {
        return this.f87494H;
    }

    /* JADX INFO: renamed from: D0 */
    public final String m84435D0(String str) {
        return "vip_dial_device_support_" + C19606c0.m93824Q(str, SystemInfoUtil.COLON, JNISearchConst.LAYER_ID_DIVIDER, false, 4, null);
    }

    /* JADX INFO: renamed from: E0 */
    public final InterfaceC2041k0<Boolean> m84436E0() {
        return this.f87492F;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m84437I0(boolean z10) {
        String strM84447v0 = m84447v0();
        if (strM84447v0.length() > 0) {
            C21275b0.f103086a.m99175p(m84435D0(strM84447v0), Boolean.valueOf(z10));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("保存设备VIP表盘支持状态: mac=" + strM84447v0 + ", hasVipDial=" + z10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m84438J0(String str) {
        this.f87500N = str;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m84439O0(int i10) {
        if (!this.f87495I.getValue().booleanValue() && i10 == 1) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("设备不支持VIP表盘，无法切换到VIP表盘", new Object[0]);
        } else {
            this.f87489C.setValue(Integer.valueOf(i10));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("切换到Tab: ".concat(i10 == 0 ? "海量表盘" : "VIP表盘"), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m84440P0() {
        m8339P(new k(null));
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m84441o0() {
        String strM84447v0 = m84447v0();
        if (strM84447v0.length() == 0) {
            return false;
        }
        return C21275b0.f103086a.m99167a(m84435D0(strM84447v0), false);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m84442q0(String str) {
        str.getClass();
        this.f87508y.setValue(0);
        this.f87487A.setValue(0);
        C1054s0.m5352b(this, null, new c(str, this, null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.w1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84410T(this.f87476a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: r0 */
    public final void m84443r0(int i10) {
        C1054s0.m5352b(this, null, new d(i10, null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.r1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84412V(this.f87462a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: om.s1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84409S((C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m84444s0() {
        m8339P(new e(null));
    }

    /* JADX INFO: renamed from: t0 */
    public final void m84445t0() {
        C1054s0.m5352b(this, null, new f(null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.v1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84411U(this.f87471a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    public final void m84446u0() {
        this.f87497K.setValue(Boolean.TRUE);
        C1054s0.m5352b(this, null, new g(null), 1, null).m83781e(new InterfaceC16571p() { // from class: om.t1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84408R(this.f87466a, (C16731a) obj, (Throwable) obj2);
            }
        }).m83783j(new InterfaceC16571p() { // from class: om.u1
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C16989x1.m84413W(this.f87468a, (C16731a) obj, (Throwable) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: v0 */
    public final String m84447v0() {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        return strM99174n == null ? "" : strM99174n;
    }

    /* JADX INFO: renamed from: w0 */
    public final InterfaceC2041k0<Integer> m84448w0() {
        return this.f87490D;
    }

    /* JADX INFO: renamed from: x0 */
    public final InterfaceC2041k0<ClassifyClockDialResponse> m84449x0() {
        return this.f87507x;
    }

    /* JADX INFO: renamed from: y0 */
    public final InterfaceC2041k0<Boolean> m84450y0() {
        return this.f87496J;
    }

    /* JADX INFO: renamed from: z0 */
    public final String m84451z0() {
        return this.f87500N;
    }

    /* JADX INFO: renamed from: om.x1$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }
}
