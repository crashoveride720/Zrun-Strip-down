package p288dl;

import android.content.Context;
import bo.InterfaceC2014e;
import cm.EnumC2240a0;
import co.C2524c;
import com.baidu.p055ar.constants.HttpConstants;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.sdk.BTCommandManager;
import com.theeasiestway.opus.Constants;
import com.theeasiestway.opus.Opus;
import com.zijun.voicelib.asr.AsrConfig;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.AsrState;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.tti.TtiConfig;
import com.zijun.voicelib.tti.TtiResult;
import com.zijun.voicelib.tti.TtiState;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import com.zijun.zrun.model.PictureSizeModel;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import ml.InterfaceC16015a;
import nl.C16497a;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p585ql.C17732f0;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21272a0;
import p789zl.C21275b0;
import p789zl.C21328y0;
import to.C18912h;

/* JADX INFO: renamed from: dl.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13157k {

    /* JADX INFO: renamed from: s */
    public static final a f73978s = new a(null);

    /* JADX INFO: renamed from: t */
    public static final InterfaceC20227i<C13157k> f73979t = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: dl.i
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13157k.m70658b();
        }
    });

    /* JADX INFO: renamed from: d */
    public IAsrEngine f73983d;

    /* JADX INFO: renamed from: j */
    public final InterfaceC2058w<EnumC13158l> f73989j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC2041k0<EnumC13158l> f73990k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC2057v<AbstractC13154h> f73991l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC2021a0<AbstractC13154h> f73992m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC2058w<Boolean> f73993n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC2041k0<Boolean> f73994o;

    /* JADX INFO: renamed from: p */
    public String f73995p;

    /* JADX INFO: renamed from: q */
    public boolean f73996q;

    /* JADX INFO: renamed from: r */
    public String f73997r;

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f73980a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f73981b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final SparkChainTtiEngine f73982c = new SparkChainTtiEngine();

    /* JADX INFO: renamed from: e */
    public final InterfaceC16015a f73984e = C17726d0.f90531a.m86442b().mo66931e();

    /* JADX INFO: renamed from: f */
    public final InterfaceC20227i f73985f = C20228j.m95603a(new InterfaceC16556a() { // from class: dl.j
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C13157k.m70657a();
        }
    });

    /* JADX INFO: renamed from: g */
    public TtiConfig f73986g = new TtiConfig(0, 0, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 63, null);

    /* JADX INFO: renamed from: h */
    public String f73987h = "";

    /* JADX INFO: renamed from: i */
    public String f73988i = "";

    /* JADX INFO: renamed from: dl.k$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$cancel$1", m71961f = "AIImageManager.kt", m71962l = {405}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73998h;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73998h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.e eVar = AbstractC13154h.e.f73970a;
                this.f73998h = 1;
                if (interfaceC2057v.emit(eVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$generateFromText$1", m71961f = "AIImageManager.kt", m71962l = {268}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74000h;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74000h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.b bVar = new AbstractC13154h.b(-1, "Prompt不能为空");
                this.f74000h = 1;
                if (interfaceC2057v.emit(bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$generateFromText$2", m71961f = "AIImageManager.kt", m71962l = {283, 287, 294, 298, 302}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f74002h;

        /* JADX INFO: renamed from: i */
        public Object f74003i;

        /* JADX INFO: renamed from: j */
        public int f74004j;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f74006l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ TtiConfig f74007m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, TtiConfig ttiConfig, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74006l = str;
            this.f74007m = ttiConfig;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new d(this.f74006l, this.f74007m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:32:0x00da  */
        /* JADX WARN: Code duplicated, block: B:35:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:37:0x010a  */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0133, code lost:
        
            if (r2.emit(r3, r13) == r0) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x015b, code lost:
        
            if (r1.emit(r2, r13) == r0) goto L42;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            TtiResult ttiResult;
            String strM70677D;
            C13157k c13157k;
            String sid;
            String str;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74004j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13157k.this.f73989j.setValue(EnumC13158l.GENERATING);
                C13157k.this.f73993n.setValue(C13431b.m71954a(true));
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.d dVar = AbstractC13154h.d.f73969a;
                this.f74004j = 1;
                if (interfaceC2057v.emit(dVar, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else if (i10 == 2) {
                C20234p.m95621b(obj);
                ttiResult = (TtiResult) obj;
                if (ttiResult != null) {
                    if (!(ttiResult.getImageData().length == 0)) {
                        strM70677D = C13157k.this.m70677D(ttiResult.getImageData());
                        c13157k = C13157k.this;
                        if (strM70677D != null) {
                            sid = ttiResult.getSid();
                            this.f74002h = C13441l.m71974a(ttiResult);
                            this.f74003i = strM70677D;
                            this.f74004j = 3;
                            if (c13157k.m70676C(strM70677D, sid, this) != objM10689f) {
                                str = strM70677D;
                                C15836a.f84054a.m80962q("AIImageManager").mo80953a("Image generated successfully: " + str, new Object[0]);
                            }
                        } else {
                            c13157k.f73989j.setValue(EnumC13158l.ERROR);
                            InterfaceC2057v interfaceC2057v2 = C13157k.this.f73991l;
                            AbstractC13154h.b bVar = new AbstractC13154h.b(-3, "保存图片失败");
                            this.f74002h = C13441l.m71974a(ttiResult);
                            this.f74003i = C13441l.m71974a(strM70677D);
                            this.f74004j = 4;
                        }
                        return objM10689f;
                    }
                }
                C13157k.this.f73989j.setValue(EnumC13158l.ERROR);
                InterfaceC2057v interfaceC2057v3 = C13157k.this.f73991l;
                AbstractC13154h.b bVar2 = new AbstractC13154h.b(-4, "图片生成失败");
                this.f74002h = C13441l.m71974a(ttiResult);
                this.f74004j = 5;
            } else if (i10 != 3) {
                if (i10 == 4) {
                } else if (i10 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            } else {
                str = (String) this.f74003i;
                C20234p.m95621b(obj);
                C15836a.f84054a.m80962q("AIImageManager").mo80953a("Image generated successfully: " + str, new Object[0]);
            }
            C13157k.this.f73993n.setValue(C13431b.m71954a(false));
            return C20221e0.f100007a;
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("Start generating image: prompt=" + this.f74006l + ", size=" + this.f74007m.getWidth() + "x" + this.f74007m.getHeight(), new Object[0]);
            SparkChainTtiEngine sparkChainTtiEngine = C13157k.this.f73982c;
            String str2 = this.f74006l;
            TtiConfig ttiConfig = this.f74007m;
            this.f74004j = 2;
            obj = sparkChainTtiEngine.generate(str2, ttiConfig, this);
            if (obj != objM10689f) {
                ttiResult = (TtiResult) obj;
                if (ttiResult != null) {
                    if (!(ttiResult.getImageData().length == 0)) {
                        strM70677D = C13157k.this.m70677D(ttiResult.getImageData());
                        c13157k = C13157k.this;
                        if (strM70677D != null) {
                            sid = ttiResult.getSid();
                            this.f74002h = C13441l.m71974a(ttiResult);
                            this.f74003i = strM70677D;
                            this.f74004j = 3;
                            if (c13157k.m70676C(strM70677D, sid, this) != objM10689f) {
                                str = strM70677D;
                                C15836a.f84054a.m80962q("AIImageManager").mo80953a("Image generated successfully: " + str, new Object[0]);
                                C13157k.this.f73993n.setValue(C13431b.m71954a(false));
                                return C20221e0.f100007a;
                            }
                        } else {
                            c13157k.f73989j.setValue(EnumC13158l.ERROR);
                            InterfaceC2057v interfaceC2057v4 = C13157k.this.f73991l;
                            AbstractC13154h.b bVar3 = new AbstractC13154h.b(-3, "保存图片失败");
                            this.f74002h = C13441l.m71974a(ttiResult);
                            this.f74003i = C13441l.m71974a(strM70677D);
                            this.f74004j = 4;
                        }
                    }
                }
                C13157k.this.f73989j.setValue(EnumC13158l.ERROR);
                InterfaceC2057v interfaceC2057v5 = C13157k.this.f73991l;
                AbstractC13154h.b bVar4 = new AbstractC13154h.b(-4, "图片生成失败");
                this.f74002h = C13441l.m71974a(ttiResult);
                this.f74004j = 5;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: dl.k$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$generateImageFromRecognizedText$1", m71961f = "AIImageManager.kt", m71962l = {475}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74008h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74008h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.b bVar = new AbstractC13154h.b(-6, "没有可用的识别文本");
                this.f74008h = 1;
                if (interfaceC2057v.emit(bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$init$1", m71961f = "AIImageManager.kt", m71962l = {197}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74010h;

        /* JADX INFO: renamed from: dl.k$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13157k f74012a;

            /* JADX INFO: renamed from: dl.k$f$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21702a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f74013a;

                static {
                    int[] iArr = new int[TtiState.values().length];
                    try {
                        iArr[TtiState.GENERATING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[TtiState.COMPLETED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[TtiState.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[TtiState.IDLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f74013a = iArr;
                }
            }

            public a(C13157k c13157k) {
                this.f74012a = c13157k;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(TtiState ttiState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                int i10 = C21702a.f74013a[ttiState.ordinal()];
                if (i10 == 1) {
                    this.f74012a.f73993n.setValue(C13431b.m71954a(true));
                    this.f74012a.f73989j.setValue(EnumC13158l.GENERATING);
                } else {
                    if (i10 != 2 && i10 != 3 && i10 != 4) {
                        C16666h.m83504a();
                        return null;
                    }
                    this.f74012a.f73993n.setValue(C13431b.m71954a(false));
                }
                return C20221e0.f100007a;
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74010h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<TtiState> stateFlow = C13157k.this.f73982c.getStateFlow();
                a aVar = new a(C13157k.this);
                this.f74010h = 1;
                if (stateFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.k$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$init$2$1", m71961f = "AIImageManager.kt", m71962l = {Command.CMD_GET_LOW_LATENCY_SETTINGS}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74014h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f74015i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13157k f74016j;

        /* JADX INFO: renamed from: dl.k$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13157k f74017a;

            /* JADX INFO: renamed from: dl.k$g$a$a, reason: collision with other inner class name */
            public static final /* synthetic */ class C21703a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f74018a;

                static {
                    int[] iArr = new int[AsrState.values().length];
                    try {
                        iArr[AsrState.LISTENING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AsrState.PROCESSING.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AsrState.IDLE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AsrState.STOPPED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f74018a = iArr;
                }
            }

            public a(C13157k c13157k) {
                this.f74017a = c13157k;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrState asrState, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                int i10 = C21703a.f74018a[asrState.ordinal()];
                if (i10 == 1) {
                    this.f74017a.f73989j.setValue(EnumC13158l.LISTENING);
                } else if (i10 == 2) {
                    this.f74017a.f73989j.setValue(EnumC13158l.RECOGNIZING);
                } else if ((i10 == 3 || i10 == 4) && (this.f74017a.f73989j.getValue() == EnumC13158l.LISTENING || this.f74017a.f73989j.getValue() == EnumC13158l.RECOGNIZING)) {
                    this.f74017a.f73989j.setValue(EnumC13158l.IDLE);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(IAsrEngine iAsrEngine, C13157k c13157k, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74015i = iAsrEngine;
            this.f74016j = c13157k;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new g(this.f74015i, this.f74016j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74014h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<AsrState> stateFlow = this.f74015i.getStateFlow();
                a aVar = new a(this.f74016j);
                this.f74014h = 1;
                if (stateFlow.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: dl.k$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$init$2$2", m71961f = "AIImageManager.kt", m71962l = {233}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74019h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f74020i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13157k f74021j;

        /* JADX INFO: renamed from: dl.k$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13157k f74022a;

            public a(C13157k c13157k) {
                this.f74022a = c13157k;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                Object objM70694z = this.f74022a.m70694z(asrResult, interfaceC2014e);
                return objM70694z == C2524c.m10689f() ? objM70694z : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(IAsrEngine iAsrEngine, C13157k c13157k, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74020i = iAsrEngine;
            this.f74021j = c13157k;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f74020i, this.f74021j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74019h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrResult> resultFlow = this.f74020i.getResultFlow();
                a aVar = new a(this.f74021j);
                this.f74019h = 1;
                if (resultFlow.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$init$2$3", m71961f = "AIImageManager.kt", m71962l = {239}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74023h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IAsrEngine f74024i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13157k f74025j;

        /* JADX INFO: renamed from: dl.k$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13157k f74026a;

            public a(C13157k c13157k) {
                this.f74026a = c13157k;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q("AIImageManager").mo80954b("ASR Error: " + asrError.getCode() + " - " + asrError.getMessage(), new Object[0]);
                this.f74026a.f73989j.setValue(EnumC13158l.ERROR);
                Object objEmit = this.f74026a.f73991l.emit(new AbstractC13154h.b(asrError.getCode(), "ASR错误: " + asrError.getMessage()), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(IAsrEngine iAsrEngine, C13157k c13157k, InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74024i = iAsrEngine;
            this.f74025j = c13157k;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new i(this.f74024i, this.f74025j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74023h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<AsrError> errorFlow = this.f74024i.getErrorFlow();
                a aVar = new a(this.f74025j);
                this.f74023h = 1;
                if (errorFlow.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager", m71961f = "AIImageManager.kt", m71962l = {556, 581, 582, 583, 588}, m71963m = "processGeneratedImage")
    public static final class j extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74027h;

        /* JADX INFO: renamed from: i */
        public Object f74028i;

        /* JADX INFO: renamed from: j */
        public Object f74029j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f74030k;

        /* JADX INFO: renamed from: m */
        public int f74032m;

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74030k = obj;
            this.f74032m |= Integer.MIN_VALUE;
            return C13157k.this.m70676C(null, null, this);
        }
    }

    /* JADX INFO: renamed from: dl.k$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$saveToHistory$1", m71961f = "AIImageManager.kt", m71962l = {543}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f74033h;

        /* JADX INFO: renamed from: i */
        public int f74034i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f74035j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f74036k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C13157k f74037l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2, C13157k c13157k, InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74035j = str;
            this.f74036k = str2;
            this.f74037l = c13157k;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new k(this.f74035j, this.f74036k, this.f74037l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74034i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C16497a c16497a = new C16497a(0, this.f74035j, System.currentTimeMillis() / 1000, this.f74036k, "ai_creation", 1, null);
                InterfaceC16015a interfaceC16015a = this.f74037l.f73984e;
                this.f74033h = C13441l.m71974a(c16497a);
                this.f74034i = 1;
                if (interfaceC16015a.mo81687c(c16497a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("AI图片已保存到历史记录: " + this.f74036k, new Object[0]);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager", m71961f = "AIImageManager.kt", m71962l = {456}, m71963m = "sendAsrFinalResult")
    public static final class l extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74038h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f74039i;

        /* JADX INFO: renamed from: k */
        public int f74041k;

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74039i = obj;
            this.f74041k |= Integer.MIN_VALUE;
            return C13157k.this.m70679F(null, this);
        }
    }

    /* JADX INFO: renamed from: dl.k$m */
    public static final class m implements TaskListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f74042a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13157k f74043b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f74044c;

        /* JADX INFO: renamed from: dl.k$m$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$sendImageToDevice$1$onBegin$1", m71961f = "AIImageManager.kt", m71962l = {608}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74045h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f74046i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C13157k f74047j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, C13157k c13157k, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74046i = z10;
                this.f74047j = c13157k;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f74046i, this.f74047j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f74045h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    boolean z10 = this.f74046i;
                    C13157k c13157k = this.f74047j;
                    if (z10) {
                        c13157k.f73989j.setValue(EnumC13158l.SENDING_FULL);
                    } else {
                        c13157k.f73989j.setValue(EnumC13158l.SENDING_THUMBNAIL);
                    }
                    InterfaceC2057v interfaceC2057v = this.f74047j.f73991l;
                    AbstractC13154h.k kVar = AbstractC13154h.k.f73976a;
                    this.f74045h = 1;
                    if (interfaceC2057v.emit(kVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: dl.k$m$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$sendImageToDevice$1$onCancel$1", m71961f = "AIImageManager.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74048h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13157k f74049i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C13157k c13157k, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74049i = c13157k;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f74049i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f74048h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f74049i.f73989j.setValue(EnumC13158l.COMPLETED);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: dl.k$m$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$sendImageToDevice$1$onError$1", m71961f = "AIImageManager.kt", m71962l = {630}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74050h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13157k f74051i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f74052j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C13157k c13157k, String str, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74051i = c13157k;
                this.f74052j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f74051i, this.f74052j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f74050h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f74051i.f73991l;
                    AbstractC13154h.i iVar = new AbstractC13154h.i(this.f74052j);
                    this.f74050h = 1;
                    if (interfaceC2057v.emit(iVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f74051i.f73989j.setValue(EnumC13158l.ERROR);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: dl.k$m$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$sendImageToDevice$1$onFinish$1", m71961f = "AIImageManager.kt", m71962l = {622}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74053h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13157k f74054i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C13157k c13157k, InterfaceC2014e<? super d> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74054i = c13157k;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f74054i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f74053h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f74054i.f73991l;
                    AbstractC13154h.h hVar = AbstractC13154h.h.f73973a;
                    this.f74053h = 1;
                    if (interfaceC2057v.emit(hVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                this.f74054i.f73989j.setValue(EnumC13158l.COMPLETED);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: dl.k$m$e */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$sendImageToDevice$1$onProgress$1", m71961f = "AIImageManager.kt", m71962l = {615}, m71963m = "invokeSuspend")
        public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f74055h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C13157k f74056i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f74057j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C13157k c13157k, int i10, InterfaceC2014e<? super e> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f74056i = c13157k;
                this.f74057j = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new e(this.f74056i, this.f74057j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f74055h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2057v interfaceC2057v = this.f74056i.f73991l;
                    AbstractC13154h.j jVar = new AbstractC13154h.j(this.f74057j);
                    this.f74055h = 1;
                    if (interfaceC2057v.emit(jVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
        }

        public m(String str, C13157k c13157k, boolean z10) {
            this.f74042a = str;
            this.f74043b = c13157k;
            this.f74044c = z10;
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("开始传输: " + this.f74042a, new Object[0]);
            C20852i.m97865d(this.f74043b.f73980a, null, null, new a(this.f74044c, this.f74043b, null), 3, null);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(int i10) {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("传输取消: " + i10, new Object[0]);
            C20852i.m97865d(this.f74043b.f73980a, null, null, new b(this.f74043b, null), 3, null);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q("AIImageManager").mo80954b("传输错误: " + i10 + " - " + str, new Object[0]);
            C20852i.m97865d(this.f74043b.f73980a, null, null, new c(this.f74043b, str, null), 3, null);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("传输完成: " + this.f74042a, new Object[0]);
            C20852i.m97865d(this.f74043b.f73980a, null, null, new d(this.f74043b, null), 3, null);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(int i10) {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("传输进度: " + i10 + "%", new Object[0]);
            if (this.f74044c) {
                C20852i.m97865d(this.f74043b.f73980a, null, null, new e(this.f74043b, i10, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: dl.k$n */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$startAsrListening$1", m71961f = "AIImageManager.kt", m71962l = {334, 336}, m71963m = "invokeSuspend")
    public static final class n extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74058h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IAsrEngine f74060j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(IAsrEngine iAsrEngine, InterfaceC2014e<? super n> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f74060j = iAsrEngine;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new n(this.f74060j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((n) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
        
            if (r15.start(r3, r14) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74058h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C13157k.this.f73989j.setValue(EnumC13158l.LISTENING);
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.f fVar = AbstractC13154h.f.f73971a;
                this.f74058h = 1;
                if (interfaceC2057v.emit(fVar, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("ASR listening started", new Object[0]);
            return C20221e0.f100007a;
            IAsrEngine iAsrEngine = this.f74060j;
            AsrConfig asrConfig = new AsrConfig(AsrConfig.LANGUAGE_CHINESE, AsrConfig.DOMAIN_IAT, null, 16000, 0, false, false, null, 244, null);
            this.f74058h = 2;
        }
    }

    /* JADX INFO: renamed from: dl.k$o */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$startAsrListening$engine$1$1", m71961f = "AIImageManager.kt", m71962l = {317}, m71963m = "invokeSuspend")
    public static final class o extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f74061h;

        public o(InterfaceC2014e<? super o> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new o(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((o) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74061h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C13157k.this.f73991l;
                AbstractC13154h.b bVar = new AbstractC13154h.b(-5, "ASR引擎未初始化");
                this.f74061h = 1;
                if (interfaceC2057v.emit(bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: dl.k$p */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.AIImageManager$stopAsrListening$1", m71961f = "AIImageManager.kt", m71962l = {354, 360, 363}, m71963m = "invokeSuspend")
    public static final class p extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f74063h;

        /* JADX INFO: renamed from: i */
        public int f74064i;

        /* JADX INFO: renamed from: j */
        public int f74065j;

        public p(InterfaceC2014e<? super p> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C13157k.this.new p(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((p) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            if (r1.m70679F(r8, r7) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x009b, code lost:
        
            if (r1.emit(r3, r7) == r0) goto L26;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f74065j;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2 && i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C13157k.this.f73997r = null;
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            IAsrEngine iAsrEngine = C13157k.this.f73983d;
            if (iAsrEngine != null) {
                this.f74065j = 1;
                if (iAsrEngine.stop(this) != objM10689f) {
                }
                return objM10689f;
            }
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("ASR listening stopped", new Object[0]);
            String str = C13157k.this.f73997r;
            if (str != null) {
                C13157k c13157k = C13157k.this;
                if (C19614g0.m93923o0(str)) {
                    c13157k.f73989j.setValue(EnumC13158l.ERROR);
                    InterfaceC2057v interfaceC2057v = c13157k.f73991l;
                    String string = MyApp.f69527f.m66896a().getString(R.string.asr_no_recognition_result_prompt);
                    string.getClass();
                    AbstractC13154h.b bVar = new AbstractC13154h.b(-6, string);
                    this.f74063h = C13441l.m71974a(str);
                    this.f74064i = 0;
                    this.f74065j = 3;
                } else {
                    this.f74063h = C13441l.m71974a(str);
                    this.f74064i = 0;
                    this.f74065j = 2;
                }
            }
            C13157k.this.f73997r = null;
            return C20221e0.f100007a;
        }
    }

    public C13157k() {
        InterfaceC2058w<EnumC13158l> interfaceC2058wM8759a = C2045m0.m8759a(EnumC13158l.IDLE);
        this.f73989j = interfaceC2058wM8759a;
        this.f73990k = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<AbstractC13154h> interfaceC2057vM8676b = C2025c0.m8676b(0, 20, null, 5, null);
        this.f73991l = interfaceC2057vM8676b;
        this.f73992m = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a2 = C2045m0.m8759a(Boolean.FALSE);
        this.f73993n = interfaceC2058wM8759a2;
        this.f73994o = C2030f.m8696b(interfaceC2058wM8759a2);
        this.f73995p = "";
    }

    /* JADX INFO: renamed from: a */
    public static Opus m70657a() {
        Opus opus = new Opus();
        opus.decoderInit(Constants.SampleRate.Companion._16000(), Constants.Channels.Companion.mono());
        return opus;
    }

    /* JADX INFO: renamed from: b */
    public static C13157k m70658b() {
        return new C13157k();
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m70673t(C13157k c13157k, String str, TtiConfig ttiConfig, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            ttiConfig = null;
        }
        c13157k.m70688s(str, ttiConfig);
    }

    /* JADX INFO: renamed from: A */
    public final void m70674A() {
        if (!this.f73981b.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("AIImageManager already initialized", new Object[0]);
            return;
        }
        this.f73983d = new SparkChainEngineFactory(null, 1, null).createAsrEngine();
        C20852i.m97865d(this.f73980a, null, null, new f(null), 3, null);
        IAsrEngine iAsrEngine = this.f73983d;
        if (iAsrEngine != null) {
            C20852i.m97865d(this.f73980a, null, null, new g(iAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f73980a, null, null, new h(iAsrEngine, this, null), 3, null);
            C20852i.m97865d(this.f73980a, null, null, new i(iAsrEngine, this, null), 3, null);
        }
        C15836a.f84054a.m80962q("AIImageManager").mo80956h("AIImageManager initialized", new Object[0]);
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Boolean> m70675B() {
        return this.f73994o;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0180  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00dd, code lost:
    
        if (r4.emit(r5, r2) == r3) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a3, code lost:
    
        if (r1.emit(r10, r2) == r3) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01fa, code lost:
    
        if (r4.emit(r5, r2) == r3) goto L52;
     */
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m70676C(String str, String str2, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        j jVar;
        String str3;
        String str4;
        PictureSizeModel pictureSizeModel;
        InterfaceC2057v<AbstractC13154h> interfaceC2057v;
        AbstractC13154h.l lVar;
        String str5;
        String str6;
        if (interfaceC2014e instanceof j) {
            jVar = (j) interfaceC2014e;
            int i10 = jVar.f74032m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f74032m = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC2014e);
            }
        } else {
            jVar = new j(interfaceC2014e);
        }
        Object obj = jVar.f74030k;
        Object objM10689f = C2524c.m10689f();
        int i11 = jVar.f74032m;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            PictureSizeModel pictureSizeModel2 = (PictureSizeModel) C21275b0.f103086a.m99172k().m63907f("device_picture_info", PictureSizeModel.class);
            if (pictureSizeModel2 == null) {
                C15836a.f84054a.m80962q("AIImageManager").mo80954b("无法获取设备图片尺寸信息", new Object[0]);
                this.f73989j.setValue(EnumC13158l.ERROR);
                InterfaceC2057v<AbstractC13154h> interfaceC2057v2 = this.f73991l;
                AbstractC13154h.b bVar = new AbstractC13154h.b(-5, "无法获取设备图片尺寸信息");
                jVar.f74027h = C13441l.m71974a(str);
                jVar.f74028i = C13441l.m71974a(str2);
                jVar.f74029j = C13441l.m71974a(pictureSizeModel2);
                jVar.f74032m = 1;
            } else {
                C21272a0 c21272a0 = C21272a0.f103067a;
                int aiDialWidth = pictureSizeModel2.getAiDialWidth();
                int aiDialHeight = pictureSizeModel2.getAiDialHeight();
                C21272a0.b bVar2 = C21272a0.b.JPEG;
                String strM99138k = C21272a0.m99138k(c21272a0, str, aiDialWidth, aiDialHeight, null, null, bVar2, 70, 24, null);
                if (strM99138k == null) {
                    strM99138k = "";
                }
                this.f73987h = strM99138k;
                String strM99138k2 = C21272a0.m99138k(c21272a0, str, pictureSizeModel2.getAiDialShrinkWidth(), pictureSizeModel2.getAiDialShrinkHeight(), null, "AI_Image_Preview", bVar2, 50, 8, null);
                if (strM99138k2 == null) {
                    strM99138k2 = "";
                }
                this.f73988i = strM99138k2;
                int length = strM99138k2.length();
                InterfaceC2058w<EnumC13158l> interfaceC2058w = this.f73989j;
                if (length > 0) {
                    interfaceC2058w.setValue(EnumC13158l.COMPLETED);
                    InterfaceC2057v<AbstractC13154h> interfaceC2057v3 = this.f73991l;
                    str3 = str2;
                    AbstractC13154h.c cVar = new AbstractC13154h.c(this.f73987h, str3);
                    jVar.f74027h = C13441l.m71974a(str);
                    jVar.f74028i = C13441l.m71974a(str3);
                    jVar.f74029j = C13441l.m71974a(pictureSizeModel2);
                    jVar.f74032m = 2;
                    if (interfaceC2057v3.emit(cVar, jVar) != objM10689f) {
                        str4 = str;
                        pictureSizeModel = pictureSizeModel2;
                        interfaceC2057v = this.f73991l;
                        lVar = new AbstractC13154h.l(this.f73988i);
                        jVar.f74027h = C13441l.m71974a(str4);
                        jVar.f74028i = C13441l.m71974a(str3);
                        jVar.f74029j = C13441l.m71974a(pictureSizeModel);
                        jVar.f74032m = 3;
                        if (interfaceC2057v.emit(lVar, jVar) != objM10689f) {
                            str5 = str4;
                            str6 = str3;
                            InterfaceC2057v<AbstractC13154h> interfaceC2057v4 = this.f73991l;
                            AbstractC13154h.a aVar = new AbstractC13154h.a(this.f73987h);
                            jVar.f74027h = C13441l.m71974a(str5);
                            jVar.f74028i = C13441l.m71974a(str6);
                            jVar.f74029j = C13441l.m71974a(pictureSizeModel);
                            jVar.f74032m = 4;
                        }
                    }
                } else {
                    interfaceC2058w.setValue(EnumC13158l.ERROR);
                    InterfaceC2057v<AbstractC13154h> interfaceC2057v5 = this.f73991l;
                    AbstractC13154h.b bVar3 = new AbstractC13154h.b(-6, "缩略图生成失败");
                    jVar.f74027h = C13441l.m71974a(str);
                    jVar.f74028i = C13441l.m71974a(str2);
                    jVar.f74029j = C13441l.m71974a(pictureSizeModel2);
                    jVar.f74032m = 5;
                }
            }
            return objM10689f;
        }
        if (i11 == 1) {
            C20234p.m95621b(obj);
            return C20221e0.f100007a;
        }
        if (i11 == 2) {
            pictureSizeModel = (PictureSizeModel) jVar.f74029j;
            String str7 = (String) jVar.f74028i;
            str4 = (String) jVar.f74027h;
            C20234p.m95621b(obj);
            str3 = str7;
            interfaceC2057v = this.f73991l;
            lVar = new AbstractC13154h.l(this.f73988i);
            jVar.f74027h = C13441l.m71974a(str4);
            jVar.f74028i = C13441l.m71974a(str3);
            jVar.f74029j = C13441l.m71974a(pictureSizeModel);
            jVar.f74032m = 3;
            if (interfaceC2057v.emit(lVar, jVar) != objM10689f) {
                str5 = str4;
                str6 = str3;
                InterfaceC2057v<AbstractC13154h> interfaceC2057v6 = this.f73991l;
                AbstractC13154h.a aVar2 = new AbstractC13154h.a(this.f73987h);
                jVar.f74027h = C13441l.m71974a(str5);
                jVar.f74028i = C13441l.m71974a(str6);
                jVar.f74029j = C13441l.m71974a(pictureSizeModel);
                jVar.f74032m = 4;
            }
            return objM10689f;
        }
        if (i11 == 3) {
            pictureSizeModel = (PictureSizeModel) jVar.f74029j;
            str6 = (String) jVar.f74028i;
            str5 = (String) jVar.f74027h;
            C20234p.m95621b(obj);
            InterfaceC2057v<AbstractC13154h> interfaceC2057v7 = this.f73991l;
            AbstractC13154h.a aVar3 = new AbstractC13154h.a(this.f73987h);
            jVar.f74027h = C13441l.m71974a(str5);
            jVar.f74028i = C13441l.m71974a(str6);
            jVar.f74029j = C13441l.m71974a(pictureSizeModel);
            jVar.f74032m = 4;
        } else {
            if (i11 != 4) {
                if (i11 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
        }
        C15836a.f84054a.m80962q("AIImageManager").mo80953a("图片处理完成 - 完整图: " + this.f73987h + ", 缩略图: " + this.f73988i, new Object[0]);
        m70682I();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: D */
    public final String m70677D(byte[] bArr) {
        String str = "default";
        try {
            Context contextM99414j = C21328y0.f103277a.m99414j();
            String strM99174n = C21275b0.f103086a.m99174n(HttpConstants.HTTP_USER_ID, "default");
            if (strM99174n != null) {
                str = strM99174n;
            }
            File file = new File(contextM99414j.getFilesDir(), "spark_images/".concat(str));
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "ai_" + new SimpleDateFormat("HHmmss_SSS", Locale.getDefault()).format(new Date()) + ".png");
            C15108l.m78123o(file2, bArr);
            String absolutePath = file2.getAbsolutePath();
            absolutePath.getClass();
            m70678E(absolutePath);
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("Image saved: " + file2.getAbsolutePath() + ", size=" + bArr.length + " bytes", new Object[0]);
            return file2.getAbsolutePath();
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("AIImageManager").mo80955c(e10, "Failed to save image", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m70678E(String str) {
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        if (strM99174n == null || strM99174n.length() == 0) {
            return;
        }
        C20852i.m97865d(this.f73980a, null, null, new k(strM99174n, str, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: F */
    public final Object m70679F(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        l lVar;
        if (interfaceC2014e instanceof l) {
            lVar = (l) interfaceC2014e;
            int i10 = lVar.f74041k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f74041k = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(interfaceC2014e);
            }
        } else {
            lVar = new l(interfaceC2014e);
        }
        Object obj = lVar.f74039i;
        Object objM10689f = C2524c.m10689f();
        int i11 = lVar.f74041k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("Sending ASR final result: " + str, new Object[0]);
            BTCommandManager.getInstance().command_a2d_getPictureSize();
            BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 5);
            BTCommandManager.getInstance().command_a2d_send_AiDial_Msg(str);
            InterfaceC2057v<AbstractC13154h> interfaceC2057v = this.f73991l;
            AbstractC13154h.g gVar = new AbstractC13154h.g(str);
            lVar.f74038h = C13441l.m71974a(str);
            lVar.f74041k = 1;
            if (interfaceC2057v.emit(gVar, lVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        C15836a.f84054a.m80962q("AIImageManager").mo80953a("ASR result sent, waiting for manual image generation trigger", new Object[0]);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G */
    public final void m70680G() {
        if (this.f73987h.length() > 0) {
            m70681H(this.f73987h, true);
        } else {
            C15836a.f84054a.m80962q("AIImageManager").mo80954b("完整图路径为空，无法发送", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m70681H(String str, boolean z10) {
        BTCommandManager.getInstance().command_a2d_setSendFileType((z10 ? EnumC2240a0.AI_IMAGE_DIAL : EnumC2240a0.AI_IMAGE_PREVIEW).m9360b());
        C17732f0.m86447h().m86461q(str, new m(str, this, z10));
    }

    /* JADX INFO: renamed from: I */
    public final void m70682I() {
        if (this.f73988i.length() <= 0) {
            C15836a.f84054a.m80962q("AIImageManager").mo80954b("缩略图路径为空，无法发送", new Object[0]);
        } else {
            BTCommandManager.getInstance().command_a2d_send_AiDial_MakeST((byte) 3);
            m70681H(this.f73988i, false);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m70683J(int i10, int i11) {
        this.f73986g = new TtiConfig(i10, i11, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 60, null);
        C15836a.f84054a.m80962q("AIImageManager").mo80953a("Config updated: " + i10 + "x" + i11, new Object[0]);
    }

    /* JADX INFO: renamed from: K */
    public final void m70684K() {
        BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 4);
        IAsrEngine iAsrEngine = this.f73983d;
        if (iAsrEngine == null) {
            C15836a.f84054a.m80962q("AIImageManager").mo80954b("ASR engine not initialized", new Object[0]);
            C20852i.m97865d(this.f73980a, null, null, new o(null), 3, null);
        } else {
            if (this.f73993n.getValue().booleanValue()) {
                C15836a.f84054a.m80962q("AIImageManager").mo80959n("Already generating, cannot start ASR", new Object[0]);
                return;
            }
            this.f73995p = "";
            this.f73996q = true;
            this.f73997r = null;
            C20852i.m97865d(this.f73980a, null, null, new n(iAsrEngine, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m70685L() {
        this.f73996q = false;
        C20852i.m97865d(this.f73980a, null, null, new p(null), 3, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m70686q() {
        this.f73982c.stop();
        IAsrEngine iAsrEngine = this.f73983d;
        if (iAsrEngine != null) {
            iAsrEngine.cancel();
        }
        this.f73996q = false;
        this.f73997r = null;
        this.f73993n.setValue(Boolean.FALSE);
        this.f73989j.setValue(EnumC13158l.IDLE);
        C20852i.m97865d(this.f73980a, null, null, new b(null), 3, null);
        C15836a.f84054a.m80962q("AIImageManager").mo80953a("Task cancelled", new Object[0]);
    }

    /* JADX INFO: renamed from: r */
    public final void m70687r(byte[] bArr) {
        IAsrEngine iAsrEngine;
        if (bArr == null || (iAsrEngine = this.f73983d) == null) {
            return;
        }
        int length = bArr.length / 40;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 * 40;
            i10++;
            byte[] bArrDecode$default = Opus.decode$default(m70691w(), C20796n.m97690f0(bArr, C18912h.m91904p(i11, i10 * 40)), Constants.FrameSize.Companion._320(), 0, 4, (Object) null);
            if (bArrDecode$default != null) {
                iAsrEngine.writeAudioData(bArrDecode$default);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m70688s(String str, TtiConfig ttiConfig) {
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            C20852i.m97865d(this.f73980a, null, null, new c(null), 3, null);
        } else {
            if (this.f73993n.getValue().booleanValue()) {
                C15836a.f84054a.m80962q("AIImageManager").mo80959n("Already generating, please wait", new Object[0]);
                return;
            }
            if (ttiConfig == null) {
                ttiConfig = this.f73986g;
            }
            C20852i.m97865d(this.f73980a, null, null, new d(str, ttiConfig, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m70689u() {
        String str = this.f73995p;
        if (C19614g0.m93923o0(str)) {
            C15836a.f84054a.m80962q("AIImageManager").mo80959n("No recognized text available for image generation", new Object[0]);
            C20852i.m97865d(this.f73980a, null, null, new e(null), 3, null);
            return false;
        }
        if (this.f73993n.getValue().booleanValue()) {
            C15836a.f84054a.m80962q("AIImageManager").mo80959n("Already generating, please wait", new Object[0]);
            return false;
        }
        C15836a.f84054a.m80962q("AIImageManager").mo80953a("Starting image generation with recognized text: " + str, new Object[0]);
        m70673t(this, str, null, 2, null);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC2021a0<AbstractC13154h> m70690v() {
        return this.f73992m;
    }

    /* JADX INFO: renamed from: w */
    public final Opus m70691w() {
        return (Opus) this.f73985f.getValue();
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<EnumC13158l> m70692x() {
        return this.f73990k;
    }

    /* JADX INFO: renamed from: y */
    public final void m70693y(int i10) {
        if (i10 == 4) {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("AI指令：开始生成图片", new Object[0]);
            m70689u();
        } else if (i10 == 5) {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("AI指令：发送完整图片", new Object[0]);
            m70680G();
        } else {
            C15836a.f84054a.m80962q("AIImageManager").mo80959n("未知的AI指令: " + i10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: z */
    public final Object m70694z(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        if (asrResult.isFinal()) {
            this.f73995p = asrResult.getText();
            this.f73997r = asrResult.getText();
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("ASR final result cached: " + this.f73995p, new Object[0]);
            if (!this.f73996q) {
                if (!C19614g0.m93923o0(this.f73995p)) {
                    Object objM70679F = m70679F(this.f73995p, interfaceC2014e);
                    return objM70679F == C2524c.m10689f() ? objM70679F : C20221e0.f100007a;
                }
                this.f73989j.setValue(EnumC13158l.ERROR);
                InterfaceC2057v<AbstractC13154h> interfaceC2057v = this.f73991l;
                String string = MyApp.f69527f.m66896a().getString(R.string.asr_no_recognition_result_prompt);
                string.getClass();
                Object objEmit = interfaceC2057v.emit(new AbstractC13154h.b(-6, string), interfaceC2014e);
                return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
            }
        } else {
            C15836a.f84054a.m80962q("AIImageManager").mo80953a("ASR partial result (suppressed during recording): " + asrResult.getText(), new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: dl.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C13157k m70695a() {
            return (C13157k) C13157k.f73979t.getValue();
        }

        public a() {
        }
    }
}
