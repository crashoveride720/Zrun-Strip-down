package p585ql;

import bo.InterfaceC2014e;
import cm.C2239a;
import cm.C2302x0;
import co.C2524c;
import com.baidu.platform.comapi.UIMsg;
import com.blankj.utilcode.util.C8191c;
import com.jieli.watchtool.RecordingEvent;
import com.jieli.watchtool.WatchRecordManager;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.voicelib.iflytek.transcription.RecordingTranscriptionManager;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.tti.TtiConfig;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16029b4;
import nl.C16521t;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p288dl.AbstractC13153g;
import p288dl.AbstractC13154h;
import p288dl.AbstractC13159m;
import p288dl.C13150d;
import p288dl.C13152f;
import p288dl.C13157k;
import p288dl.C13162p;
import p288dl.C13165s;
import p288dl.EnumC13158l;
import p311el.AbstractC13404i;
import p311el.C13402g;
import p311el.EnumC13403h;
import p311el.InterfaceC13405j;
import p311el.InterfaceC13407l;
import p311el.InterfaceC13408m;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21274b;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: ql.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C17719b {

    /* JADX INFO: renamed from: u */
    public static final a f90458u = new a(null);

    /* JADX INFO: renamed from: v */
    public static final InterfaceC20227i<C17719b> f90459v = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: ql.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C17719b.m86383a();
        }
    });

    /* JADX INFO: renamed from: j */
    public volatile InterfaceC16567l<? super String, C20221e0> f90469j;

    /* JADX INFO: renamed from: o */
    public final InterfaceC13407l f90474o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC13405j f90475p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC13408m f90476q;

    /* JADX INFO: renamed from: r */
    public final C13162p f90477r;

    /* JADX INFO: renamed from: s */
    public final C13157k f90478s;

    /* JADX INFO: renamed from: t */
    public final AtomicBoolean f90479t;

    /* JADX INFO: renamed from: a */
    public final String f90460a = "AIManager";

    /* JADX INFO: renamed from: b */
    public final InterfaceC20877n0 f90461b = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f90462c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d */
    public EnumC17729e0 f90463d = EnumC17729e0.CHAT;

    /* JADX INFO: renamed from: e */
    public int f90464e = 1;

    /* JADX INFO: renamed from: f */
    public EnumC17720b0 f90465f = EnumC17720b0.CT_HELPER;

    /* JADX INFO: renamed from: g */
    public String f90466g = "";

    /* JADX INFO: renamed from: h */
    public String f90467h = "";

    /* JADX INFO: renamed from: i */
    public final ConcurrentLinkedQueue<String> f90468i = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: k */
    public final C13150d f90470k = C13150d.f73859s.m70631a();

    /* JADX INFO: renamed from: l */
    public final C13152f f90471l = C13152f.f73922j.m70652a();

    /* JADX INFO: renamed from: m */
    public final C13165s f90472m = C13165s.f74140l.m70743a();

    /* JADX INFO: renamed from: n */
    public final RecordingTranscriptionManager f90473n = RecordingTranscriptionManager.Companion.getInstance();

    /* JADX INFO: renamed from: ql.b$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f90480a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f90481b;

        static {
            int[] iArr = new int[EnumC17720b0.values().length];
            try {
                iArr[EnumC17720b0.SPARK_CHAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC17720b0.CT_HELPER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f90480a = iArr;
            int[] iArr2 = new int[EnumC17729e0.values().length];
            try {
                iArr2[EnumC17729e0.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC17729e0.AI_DIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC17729e0.INTERPRETATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC17729e0.AI_IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC17729e0.AI_SCHEDULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC17729e0.AI_ALARM.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC17729e0.TRANSLATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC17729e0.AI_RECORD.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC17729e0.WECHAT.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            f90481b = iArr2;
        }
    }

    /* JADX INFO: renamed from: ql.b$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$handleAiRecord$1", m71961f = "AIManager.kt", m71962l = {537, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90482h;

        /* JADX INFO: renamed from: i */
        public int f90483i;

        /* JADX INFO: renamed from: j */
        public Object f90484j;

        /* JADX INFO: renamed from: k */
        public Object f90485k;

        /* JADX INFO: renamed from: l */
        public Object f90486l;

        /* JADX INFO: renamed from: m */
        public long f90487m;

        /* JADX INFO: renamed from: n */
        public long f90488n;

        /* JADX INFO: renamed from: o */
        public int f90489o;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ String f90491q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90491q = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new c(this.f90491q, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x016b A[Catch: Exception -> 0x002c, TryCatch #0 {Exception -> 0x002c, blocks: (B:7:0x0027, B:36:0x015e, B:38:0x016b, B:39:0x018d, B:14:0x0044, B:32:0x0117, B:17:0x0052, B:24:0x009b, B:26:0x00a6, B:28:0x00c6, B:23:0x0096, B:20:0x008b), top: B:46:0x0013 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:38:0x016b, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object objMo81741c;
            C16521t c16521t;
            int i10;
            int i11;
            long j10;
            String str2;
            File file;
            Object objM10689f = C2524c.m10689f();
            int i12 = this.f90489o;
            try {
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.a aVar = C15836a.f84054a;
                    aVar.m80962q(C17719b.this.f90460a).mo80953a("开始处理AI录音: " + this.f90491q, new Object[0]);
                    C21275b0 c21275b0 = C21275b0.f103086a;
                    int iM99171i = c21275b0.m99171i("RECORD_OUTPUT_SAMPLE_RATE", 16000);
                    int iM99171i2 = c21275b0.m99171i("RECORD_OUTPUT_CHANNELS", 1);
                    C21274b c21274b = C21274b.f103085a;
                    String strM99156c = c21274b.m99156c(this.f90491q, 16000, 1, 16, iM99171i == 16000 ? null : C13431b.m71958e(iM99171i), iM99171i2 != 1 ? C13431b.m71958e(iM99171i2) : null);
                    if (strM99156c == null) {
                        aVar.m80962q(C17719b.this.f90460a).mo80954b("PCM转WAV失败: " + this.f90491q, new Object[0]);
                        return C20221e0.f100007a;
                    }
                    long jM99154a = c21274b.m99154a(strM99156c, iM99171i, iM99171i2, 16);
                    C16521t c16521t2 = new C16521t(0L, "", System.currentTimeMillis(), jM99154a, strM99156c, C17719b.this.f90464e, null, null, 1, null);
                    str = strM99156c;
                    InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                    this.f90484j = str;
                    this.f90485k = C13441l.m71974a(c16521t2);
                    this.f90482h = iM99171i;
                    this.f90483i = iM99171i2;
                    this.f90487m = jM99154a;
                    this.f90489o = 1;
                    objMo81741c = interfaceC16029b4Mo66949w.mo81741c(c16521t2, this);
                    if (objMo81741c != objM10689f) {
                        c16521t = c16521t2;
                        i10 = iM99171i;
                        i11 = iM99171i2;
                        j10 = jM99154a;
                    }
                    return objM10689f;
                }
                if (i12 == 1) {
                    j10 = this.f90487m;
                    int i13 = this.f90483i;
                    int i14 = this.f90482h;
                    C16521t c16521t3 = (C16521t) this.f90485k;
                    String str3 = (String) this.f90484j;
                    C20234p.m95621b(obj);
                    c16521t = c16521t3;
                    i11 = i13;
                    str = str3;
                    i10 = i14;
                    objMo81741c = obj;
                } else {
                    if (i12 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j10 = this.f90487m;
                    str2 = (String) this.f90486l;
                    str = (String) this.f90484j;
                    C20234p.m95621b(obj);
                }
                file = new File(this.f90491q);
                if (file.exists()) {
                    file.delete();
                    C15836a.f84054a.m80962q(C17719b.this.f90460a).mo80953a("已删除中间PCM文件: " + this.f90491q, new Object[0]);
                }
                C15836a.f84054a.m80962q(C17719b.this.f90460a).mo80953a("AI录音处理完成: type=" + C17719b.this.f90464e + ", title=" + str2 + ", duration=" + j10 + "ms, filePath=" + str, new Object[0]);
                return C20221e0.f100007a;
                long jLongValue = ((Number) objMo81741c).longValue();
                String str4 = MyApp.f69527f.m66896a().getString(R.string.record_name) + jLongValue;
                InterfaceC16029b4 interfaceC16029b4Mo66949w2 = C17726d0.f90531a.m86442b().mo66949w();
                this.f90484j = str;
                this.f90485k = C13441l.m71974a(c16521t);
                this.f90486l = str4;
                this.f90482h = i10;
                this.f90483i = i11;
                this.f90487m = j10;
                this.f90488n = jLongValue;
                this.f90489o = 2;
                if (interfaceC16029b4Mo66949w2.mo81740b(jLongValue, str4, this) != objM10689f) {
                    str2 = str4;
                    file = new File(this.f90491q);
                    if (file.exists()) {
                        file.delete();
                        C15836a.f84054a.m80962q(C17719b.this.f90460a).mo80953a("已删除中间PCM文件: " + this.f90491q, new Object[0]);
                    }
                    C15836a.f84054a.m80962q(C17719b.this.f90460a).mo80953a("AI录音处理完成: type=" + C17719b.this.f90464e + ", title=" + str2 + ", duration=" + j10 + "ms, filePath=" + str, new Object[0]);
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.a aVar2 = C15836a.f84054a;
                aVar2.m80962q(C17719b.this.f90460a).mo80955c(e10, "AI录音处理失败: " + this.f90491q, new Object[0]);
                String strM93824Q = C19606c0.m93824Q(this.f90491q, ".pcm", ".wav", false, 4, null);
                File file2 = new File(strM93824Q);
                if (file2.exists()) {
                    file2.delete();
                    aVar2.m80962q(C17719b.this.f90460a).mo80953a("已删除错误WAV文件: " + strM93824Q, new Object[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ql.b$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$handleCtHelperChat$1", m71961f = "AIManager.kt", m71962l = {453}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90492h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f90494j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f90495k;

        /* JADX INFO: renamed from: ql.b$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$handleCtHelperChat$1$1$1$1", m71961f = "AIManager.kt", m71962l = {460}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f90496h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C17719b f90497i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f90498j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C17719b c17719b, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f90497i = c17719b;
                this.f90498j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f90497i, this.f90498j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f90496h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C17719b c17719b = this.f90497i;
                    String str = this.f90498j;
                    this.f90496h = 1;
                    if (c17719b.m86411O(str, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90494j = str;
            this.f90495k = str2;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m86436j(C17719b c17719b, C20233o c20233o) {
            Object objM95619j = c20233o.m95619j();
            if (C20233o.m95617h(objM95619j)) {
                String str = (String) objM95619j;
                c17719b.f90467h = str;
                BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 5);
                BTCommandManager.getInstance().command_a2d_sendChatAI_ReqTxt(str);
                C20852i.m97865d(c17719b.f90461b, null, null, new a(c17719b, str, null), 3, null);
            }
            Throwable thM95614e = C20233o.m95614e(objM95619j);
            if (thM95614e != null) {
                C15836a.f84054a.m80962q(c17719b.f90460a).mo80955c(thM95614e, "CtHelper ASR失败", new Object[0]);
                BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 11);
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new d(this.f90494j, this.f90495k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90492h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC13407l interfaceC13407l = C17719b.this.f90474o;
                String str = this.f90494j;
                String str2 = this.f90495k;
                final C17719b c17719b = C17719b.this;
                InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l = new InterfaceC16567l() { // from class: ql.c
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C17719b.d.m86436j(c17719b, (C20233o) obj2);
                    }
                };
                this.f90492h = 1;
                if (interfaceC13407l.mo71945a(str, str2, interfaceC16567l, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.b$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$init$1", m71961f = "AIManager.kt", m71962l = {156}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90499h;

        /* JADX INFO: renamed from: ql.b$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17719b f90501a;

            public a(C17719b c17719b) {
                this.f90501a = c17719b;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RecordingEvent recordingEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                Object objM86434z = this.f90501a.m86434z(recordingEvent, interfaceC2014e);
                return objM86434z == C2524c.m10689f() ? objM86434z : C20221e0.f100007a;
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90499h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<RecordingEvent> recordingEvent = WatchRecordManager.Companion.getInstance().getRecordingEvent();
                a aVar = new a(C17719b.this);
                this.f90499h = 1;
                if (recordingEvent.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.b$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$onDecodeCompleted$1", m71961f = "AIManager.kt", m71962l = {328}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90502h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f90504j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f90505k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90504j = str;
            this.f90505k = str2;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m86438j(C17719b c17719b, C20233o c20233o) {
            Object objM95619j = c20233o.m95619j();
            if (C20233o.m95617h(objM95619j)) {
                String str = (String) objM95619j;
                c17719b.f90466g = str;
                c17719b.f90471l.m70651r(str);
                BTCommandManager.getInstance().command_a2d_getPictureSize();
                BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 5);
                BTCommandManager.getInstance().command_a2d_send_AiDial_Msg(str);
            }
            if (C20233o.m95614e(objM95619j) != null) {
                BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 11);
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new f(this.f90504j, this.f90505k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90502h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC13407l interfaceC13407l = C17719b.this.f90474o;
                String str = this.f90504j;
                String str2 = this.f90505k;
                final C17719b c17719b = C17719b.this;
                InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l = new InterfaceC16567l() { // from class: ql.d
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C17719b.f.m86438j(c17719b, (C20233o) obj2);
                    }
                };
                this.f90502h = 1;
                if (interfaceC13407l.mo71945a(str, str2, interfaceC16567l, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.b$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$onDecodeCompleted$2", m71961f = "AIManager.kt", m71962l = {347}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90506h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f90508j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f90509k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90508j = str;
            this.f90509k = str2;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m86439j(C17719b c17719b, C20233o c20233o) {
            Object objM95619j = c20233o.m95619j();
            if (C20233o.m95617h(objM95619j)) {
                String str = (String) objM95619j;
                C15836a.f84054a.m80962q(c17719b.f90460a).mo80953a("翻译官 音频 -》 文本：" + str, new Object[0]);
                c17719b.f90472m.m70740h(str);
            }
            Throwable thM95614e = C20233o.m95614e(objM95619j);
            if (thM95614e != null) {
                C15836a.f84054a.m80962q(c17719b.f90460a).mo80955c(thM95614e, "TRANSLATE ASR失败", new Object[0]);
                BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
            }
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new g(this.f90508j, this.f90509k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90506h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC13407l interfaceC13407l = C17719b.this.f90474o;
                String str = this.f90508j;
                String str2 = this.f90509k;
                final C17719b c17719b = C17719b.this;
                InterfaceC16567l<? super C20233o<String>, C20221e0> interfaceC16567l = new InterfaceC16567l() { // from class: ql.e
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C17719b.g.m86439j(c17719b, (C20233o) obj2);
                    }
                };
                this.f90506h = 1;
                if (interfaceC13407l.mo71945a(str, str2, interfaceC16567l, this) == objM10689f) {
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

    /* JADX INFO: renamed from: ql.b$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager", m71961f = "AIManager.kt", m71962l = {266}, m71963m = "onRecordingStopped")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public /* synthetic */ Object f90510h;

        /* JADX INFO: renamed from: j */
        public int f90512j;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90510h = obj;
            this.f90512j |= Integer.MIN_VALUE;
            return C17719b.this.m86408L(this);
        }
    }

    /* JADX INFO: renamed from: ql.b$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager", m71961f = "AIManager.kt", m71962l = {478}, m71963m = "sendCtHelperTextChat")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f90513h;

        /* JADX INFO: renamed from: i */
        public Object f90514i;

        /* JADX INFO: renamed from: j */
        public Object f90515j;

        /* JADX INFO: renamed from: k */
        public Object f90516k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f90517l;

        /* JADX INFO: renamed from: n */
        public int f90519n;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f90517l = obj;
            this.f90519n |= Integer.MIN_VALUE;
            return C17719b.this.m86411O(null, this);
        }
    }

    /* JADX INFO: renamed from: ql.b$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.manager.AIManager$sendTextChatMessage$1", m71961f = "AIManager.kt", m71962l = {440}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f90520h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f90522j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f90522j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17719b.this.new j(this.f90522j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f90520h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C17719b c17719b = C17719b.this;
                String str = this.f90522j;
                this.f90520h = 1;
                if (c17719b.m86411O(str, this) == objM10689f) {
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

    public C17719b() {
        C13402g c13402g = C13402g.f75299a;
        this.f90474o = C13402g.m71927h(c13402g, null, 1, null);
        EnumC13403h enumC13403h = EnumC13403h.CT_HELPER;
        this.f90475p = c13402g.m71931i(enumC13403h);
        this.f90476q = c13402g.m71939r(enumC13403h);
        this.f90477r = C13162p.f74089l.m70728a();
        this.f90478s = C13157k.f73978s.m70695a();
        this.f90479t = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ void m86382V(C17719b c17719b, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        c17719b.m86417U(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: a */
    public static C17719b m86383a() {
        return new C17719b();
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m86396p(C17719b c17719b, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 512;
        }
        if ((i12 & 4) != 0) {
            i11 = 512;
        }
        c17719b.m86424o(str, i10, i11);
    }

    /* JADX INFO: renamed from: A */
    public final void m86397A() {
        if (!this.f90462c.compareAndSet(false, true)) {
            C15836a.f84054a.m80962q(this.f90460a).mo80953a("AIManager init skipped (already initialized)", new Object[0]);
            return;
        }
        m86398B();
        this.f90478s.m70674A();
        C17745j1.f90597u.m86536a().m86522G();
        C17749l.f90693t.m86598a().m86583I();
        C20852i.m97865d(this.f90461b, null, null, new e(null), 3, null);
        C15836a.f84054a.m80962q(this.f90460a).mo80956h("AIManager initialized", new Object[0]);
    }

    /* JADX INFO: renamed from: B */
    public final void m86398B() {
        boolean zM70609D = this.f90470k.m70609D();
        this.f90465f = zM70609D ? EnumC17720b0.SPARK_CHAIN : EnumC17720b0.CT_HELPER;
        if (!zM70609D) {
            C15836a.f84054a.m80962q(this.f90460a).mo80953a("服务商设备，跳过讯飞组件初始化（chatProvider=CT_HELPER）", new Object[0]);
            return;
        }
        if (this.f90479t.compareAndSet(false, true)) {
            this.f90470k.m70606A(C21328y0.f103277a.m99414j());
            String strM99174n = C21275b0.f103086a.m99174n("raasr_api_key", "b78b134cf7177dda2407c6b9fefd071f");
            if (strM99174n == null) {
                strM99174n = "";
            }
            if (strM99174n.length() > 0) {
                this.f90473n.init(strM99174n);
                this.f90477r.m70722p("c360bf36f6335411af450ce1868476f9");
            } else {
                C15836a.f84054a.m80962q(this.f90460a).mo80959n("录音转写API Key未配置", new Object[0]);
            }
            C15836a.f84054a.m80962q(this.f90460a).mo80956h("讯飞组件初始化完成（chatProvider=SPARK_CHAIN）", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC2041k0<Boolean> m86399C() {
        return this.f90470k.m70608C();
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Boolean> m86400D() {
        return this.f90478s.m70675B();
    }

    /* JADX INFO: renamed from: E */
    public final void m86401E() {
        this.f90471l.m70646m();
    }

    /* JADX INFO: renamed from: F */
    public final void m86402F() {
        this.f90471l.m70647n();
    }

    /* JADX INFO: renamed from: G */
    public final void m86403G(String str) {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(this.f90460a).mo80953a("音频解码完成 - " + str, new Object[0]);
        int i10 = b.f90481b[this.f90463d.ordinal()];
        if (i10 == 1) {
            if (this.f90465f == EnumC17720b0.CT_HELPER) {
                m86433y(str);
                return;
            } else {
                aVar.m80962q(this.f90460a).mo80953a("CHAT: SparkChain模式，PCM解码完成", new Object[0]);
                return;
            }
        }
        if (i10 == 2) {
            BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 4);
            Locale localeM43374c = C8191c.m43374c();
            C20852i.m97865d(this.f90461b, null, null, new f(str, localeM43374c.getLanguage() + "-" + localeM43374c.getCountry(), null), 3, null);
            return;
        }
        if (i10 == 7) {
            String strM99410f = C21328y0.f103277a.m99410f((byte) this.f90472m.m70739g());
            aVar.m80962q(this.f90460a).mo80953a("开始翻译官功能：" + strM99410f, new Object[0]);
            C20852i.m97865d(this.f90461b, null, null, new g(str, strM99410f, null), 3, null);
            return;
        }
        if (i10 == 8) {
            m86432x(str);
            return;
        }
        if (i10 != 9) {
            return;
        }
        this.f90468i.offer(str);
        aVar.m80962q(this.f90460a).mo80953a("WECHAT: 语音回复 PCM 就绪 - " + str + " (队列=" + this.f90468i.size() + ")", new Object[0]);
        InterfaceC16567l<? super String, C20221e0> interfaceC16567l = this.f90469j;
        if (interfaceC16567l != null) {
            interfaceC16567l.invoke(str);
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m86404H(String str, String str2) {
        C15836a.f84054a.m80962q(this.f90460a).mo80953a("解码开始：" + str + " -> " + str2, new Object[0]);
    }

    /* JADX INFO: renamed from: I */
    public final void m86405I(String str) {
        C15836a.f84054a.m80962q(this.f90460a).mo80954b("处理错误 - " + str, new Object[0]);
        switch (b.f90481b[this.f90463d.ordinal()]) {
            case 1:
                BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 11);
                break;
            case 2:
                BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 11);
                break;
            case 3:
                this.f90477r.m70717k();
                break;
            case 4:
                this.f90478s.m70686q();
                break;
            case 5:
                C17745j1.f90597u.m86536a().m86533x();
                break;
            case 6:
                C17749l.f90693t.m86598a().m86597z();
                break;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m86406J(String str) {
        C15836a.f84054a.m80962q(this.f90460a).mo80953a("录音文件已保存 - " + str, new Object[0]);
        int i10 = b.f90481b[this.f90463d.ordinal()];
        if (i10 == 1) {
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 2);
        } else if (i10 == 2) {
            BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 2);
        } else {
            if (i10 != 7) {
                return;
            }
            BTCommandManager.getInstance().command_a2d_send_translator_language();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m86407K() {
        C15836a.f84054a.m80962q(this.f90460a).mo80953a("录音开始", new Object[0]);
        this.f90466g = "";
        this.f90467h = "";
        switch (b.f90481b[this.f90463d.ordinal()]) {
            case 1:
                int i10 = b.f90480a[this.f90465f.ordinal()];
                if (i10 == 1) {
                    this.f90470k.m70618M();
                    BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 1);
                    break;
                } else if (i10 != 2) {
                    C16666h.m83504a();
                    break;
                }
                break;
            case 2:
                BTCommandManager.getInstance().command_a2d_send_AiDial_InfoST((byte) 1);
                break;
            case 3:
                this.f90477r.m70726t();
                break;
            case 4:
                this.f90478s.m70684K();
                break;
            case 5:
                C17745j1.f90597u.m86536a().m86530Q();
                break;
            case 6:
                C17749l.f90693t.m86598a().m86593T();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: L */
    public final Object m86408L(InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        h hVar;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f90512j;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f90512j = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        Object obj = hVar.f90510h;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar.f90512j;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(this.f90460a).mo80953a("录音结束", new Object[0]);
            hVar.f90512j = 1;
            if (C20917x0.m98062a(100L, hVar) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        int i12 = b.f90481b[this.f90463d.ordinal()];
        if (i12 != 1) {
            if (i12 == 3) {
                this.f90477r.m70727u();
            } else if (i12 == 4) {
                this.f90478s.m70685L();
            } else if (i12 == 5) {
                C17745j1.f90597u.m86536a().m86531R();
            } else if (i12 == 6) {
                C17749l.f90693t.m86598a().m86594U();
            }
        } else if (this.f90465f == EnumC17720b0.SPARK_CHAIN) {
            this.f90470k.m70620O();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public final void m86409M(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int i10 = b.f90481b[this.f90463d.ordinal()];
        if (i10 == 1) {
            if (this.f90465f == EnumC17720b0.SPARK_CHAIN) {
                this.f90470k.m70624t(bArr);
            }
        } else {
            if (i10 == 3) {
                this.f90477r.m70719m(bArr);
                return;
            }
            if (i10 == 4) {
                this.f90478s.m70687r(bArr);
            } else if (i10 == 5) {
                C17745j1.f90597u.m86536a().m86534y(bArr);
            } else {
                if (i10 != 6) {
                    return;
                }
                C17749l.f90693t.m86598a().m86575A(bArr);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final String m86410N() {
        return this.f90468i.poll();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: O */
    public final Object m86411O(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        i iVar;
        if (interfaceC2014e instanceof i) {
            iVar = (i) interfaceC2014e;
            int i10 = iVar.f90519n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f90519n = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC2014e);
            }
        } else {
            iVar = new i(interfaceC2014e);
        }
        i iVar2 = iVar;
        Object objMo71943a = iVar2.f90517l;
        Object objM10689f = C2524c.m10689f();
        int i11 = iVar2.f90519n;
        if (i11 == 0) {
            C20234p.m95621b(objMo71943a);
            String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
            if (strM99174n == null) {
                return C20221e0.f100007a;
            }
            Locale localeM43374c = C8191c.m43374c();
            String language = C15526s.m79938b(localeM43374c.getLanguage(), "zh") ? "zh" : localeM43374c.getLanguage();
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 4);
            C15836a.f84054a.m80962q(this.f90460a).mo80953a("开始ctHelperChat AI对话功能：" + str, new Object[0]);
            InterfaceC13405j interfaceC13405j = this.f90475p;
            iVar2.f90513h = C13441l.m71974a(str);
            iVar2.f90514i = C13441l.m71974a(strM99174n);
            iVar2.f90515j = C13441l.m71974a(localeM43374c);
            iVar2.f90516k = C13441l.m71974a(language);
            iVar2.f90519n = 1;
            objMo71943a = interfaceC13405j.mo71943a(str, strM99174n, language, 1500, false, iVar2);
            if (objMo71943a == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo71943a);
        }
        AbstractC13404i abstractC13404i = (AbstractC13404i) objMo71943a;
        if (abstractC13404i instanceof AbstractC13404i.b) {
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 7);
            BTCommandManager.getInstance().command_a2d_sendChatAI_ResTxt(((AbstractC13404i.b) abstractC13404i).m71942a());
        } else {
            if (!(abstractC13404i instanceof AbstractC13404i.a)) {
                C16666h.m83504a();
                return null;
            }
            C15836a.f84054a.m80962q(this.f90460a).mo80954b("CtHelper Chat失败: " + ((AbstractC13404i.a) abstractC13404i).m71941a(), new Object[0]);
            BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 13);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m86412P(String str) {
        str.getClass();
        int i10 = b.f90480a[this.f90465f.ordinal()];
        if (i10 == 1) {
            return this.f90470k.m70615J(str);
        }
        if (i10 == 2) {
            C20852i.m97865d(this.f90461b, null, null, new j(str, null), 3, null);
            return true;
        }
        C16666h.m83504a();
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public final void m86413Q(String str) {
        str.getClass();
        this.f90471l.m70650q(str);
    }

    /* JADX INFO: renamed from: R */
    public final void m86414R(EnumC17729e0 enumC17729e0) {
        enumC17729e0.getClass();
        this.f90463d = enumC17729e0;
        C15836a.f84054a.m80962q(this.f90460a).mo80953a("切换功能类型: " + enumC17729e0, new Object[0]);
    }

    /* JADX INFO: renamed from: S */
    public final void m86415S(int i10, int i11) {
        this.f90478s.m70683J(i10, i11);
    }

    /* JADX INFO: renamed from: T */
    public final void m86416T(boolean z10) {
        this.f90477r.m70725s(z10);
    }

    /* JADX INFO: renamed from: U */
    public final void m86417U(String str, String str2, String str3, boolean z10) {
        str.getClass();
        str2.getClass();
        this.f90477r.m70718l(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: W */
    public final void m86418W(int i10) {
        this.f90464e = C2302x0.f10368a.m9631a(i10);
        C15836a.f84054a.m80962q(this.f90460a).mo80953a("切换录音类型: " + this.f90464e, new Object[0]);
    }

    /* JADX INFO: renamed from: X */
    public final void m86419X(int i10, int i11) {
        this.f90472m.m70741i(i10, i11);
    }

    /* JADX INFO: renamed from: Y */
    public final void m86420Y(InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        this.f90469j = interfaceC16567l;
    }

    /* JADX INFO: renamed from: Z */
    public final void m86421Z() {
        this.f90470k.m70619N();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m86422a0() {
        this.f90477r.m70727u();
    }

    /* JADX INFO: renamed from: n */
    public final void m86423n() {
        this.f90468i.poll();
    }

    /* JADX INFO: renamed from: o */
    public final void m86424o(String str, int i10, int i11) {
        str.getClass();
        this.f90478s.m70688s(str, new TtiConfig(i10, i11, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 60, null));
    }

    /* JADX INFO: renamed from: q */
    public final List<C2239a> m86425q() {
        return this.f90471l.m70643j();
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC2021a0<AbstractC13153g> m86426r() {
        return this.f90471l.m70644k();
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC2021a0<AbstractC13154h> m86427s() {
        return this.f90478s.m70690v();
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<EnumC13158l> m86428t() {
        return this.f90478s.m70692x();
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC2021a0<AbstractC13159m> m86429u() {
        return this.f90477r.m70720n();
    }

    /* JADX INFO: renamed from: v */
    public final String m86430v() {
        return this.f90468i.peek();
    }

    /* JADX INFO: renamed from: w */
    public final void m86431w(int i10) {
        int i11 = b.f90481b[this.f90463d.ordinal()];
        if (i11 == 2) {
            this.f90471l.m70645l(i10);
            return;
        }
        if (i11 == 4) {
            this.f90478s.m70693y(i10);
            return;
        }
        C15836a.f84054a.m80962q(this.f90460a).mo80959n("handleAiCommand: 不支持的功能类型 " + this.f90463d, new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public final void m86432x(String str) {
        C20852i.m97865d(this.f90461b, C20834e1.m97804b(), null, new c(str, null), 2, null);
    }

    /* JADX INFO: renamed from: y */
    public final void m86433y(String str) {
        BTCommandManager.getInstance().command_a2d_sendChatAI_OPST((byte) 4);
        Locale localeM43374c = C8191c.m43374c();
        C20852i.m97865d(this.f90461b, null, null, new d(str, localeM43374c.getLanguage() + "-" + localeM43374c.getCountry(), null), 3, null);
    }

    /* JADX INFO: renamed from: z */
    public final Object m86434z(RecordingEvent recordingEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        if (recordingEvent instanceof RecordingEvent.Started) {
            m86407K();
        } else if (recordingEvent instanceof RecordingEvent.Working) {
            m86409M(((RecordingEvent.Working) recordingEvent).getVoiceData());
        } else {
            if (recordingEvent instanceof RecordingEvent.Stopped) {
                Object objM86408L = m86408L(interfaceC2014e);
                return objM86408L == C2524c.m10689f() ? objM86408L : C20221e0.f100007a;
            }
            if (recordingEvent instanceof RecordingEvent.FileSaved) {
                m86406J(((RecordingEvent.FileSaved) recordingEvent).getOpusFilePath());
            } else if (recordingEvent instanceof RecordingEvent.DecodeStarted) {
                RecordingEvent.DecodeStarted decodeStarted = (RecordingEvent.DecodeStarted) recordingEvent;
                m86404H(decodeStarted.getInputPath(), decodeStarted.getOutputPath());
            } else if (recordingEvent instanceof RecordingEvent.DecodeCompleted) {
                m86403G(((RecordingEvent.DecodeCompleted) recordingEvent).getOutputPath());
            } else {
                if (!(recordingEvent instanceof RecordingEvent.Error)) {
                    C16666h.m83504a();
                    return null;
                }
                m86405I(((RecordingEvent.Error) recordingEvent).getMessage());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: ql.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C17719b m86435a() {
            return (C17719b) C17719b.f90459v.getValue();
        }

        public a() {
        }
    }
}
