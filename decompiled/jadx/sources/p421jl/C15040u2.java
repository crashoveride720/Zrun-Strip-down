package p421jl;

import android.provider.Settings;
import android.util.Base64;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.artillery.wechat.WeChatHelper;
import com.artillery.wechat.model.AudioJson2TextBody;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.blankj.utilcode.util.C8191c;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.voicelib.asr.AsrError;
import com.zijun.voicelib.asr.AsrResult;
import com.zijun.voicelib.asr.IAsrEngine;
import com.zijun.zrun.MyApp;
import java.io.File;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import org.bouncycastle.i18n.TextBundle;
import org.json.JSONObject;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17719b;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p687vo.C19605c;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p766yo.C20834e1;
import p766yo.C20841f3;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: jl.u2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C15040u2 {

    /* JADX INFO: renamed from: e */
    public static final a f81526e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i<C15040u2> f81527f = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: jl.t2
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C15040u2.m77820a();
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f81528a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: b */
    public volatile boolean f81529b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f81530c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f81531d;

    /* JADX INFO: renamed from: jl.u2$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$sdkTranscribeFile$2", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {315}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81532h;

        /* JADX INFO: renamed from: i */
        public Object f81533i;

        /* JADX INFO: renamed from: j */
        public Object f81534j;

        /* JADX INFO: renamed from: k */
        public Object f81535k;

        /* JADX INFO: renamed from: l */
        public int f81536l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f81537m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f81538n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ C15040u2 f81539o;

        /* JADX INFO: renamed from: jl.u2$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$sdkTranscribeFile$2$response$1", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {459}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f81540h;

            /* JADX INFO: renamed from: i */
            public Object f81541i;

            /* JADX INFO: renamed from: j */
            public int f81542j;

            /* JADX INFO: renamed from: k */
            public int f81543k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ byte[] f81544l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f81545m;

            /* JADX INFO: renamed from: jl.u2$b$a$a, reason: collision with other inner class name */
            public static final class C21725a implements InterfaceC16567l<Throwable, C20221e0> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC20867l<String> f81546a;

                /* JADX WARN: Multi-variable type inference failed */
                public C21725a(InterfaceC20867l<? super String> interfaceC20867l) {
                    this.f81546a = interfaceC20867l;
                }

                /* JADX INFO: renamed from: b */
                public final void m77837b(Throwable th2) {
                    th2.getClass();
                    C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("SDK 转写失败: " + th2.getMessage(), new Object[0]);
                    if (this.f81546a.isActive()) {
                        this.f81546a.resumeWith(C20233o.m95611b(null));
                    }
                }

                @Override // no.InterfaceC16567l
                public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
                    m77837b(th2);
                    return C20221e0.f100007a;
                }
            }

            /* JADX INFO: renamed from: jl.u2$b$a$b, reason: collision with other inner class name */
            public static final class C21726b implements InterfaceC16567l<String, C20221e0> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC20867l<String> f81547a;

                /* JADX WARN: Multi-variable type inference failed */
                public C21726b(InterfaceC20867l<? super String> interfaceC20867l) {
                    this.f81547a = interfaceC20867l;
                }

                /* JADX INFO: renamed from: b */
                public final void m77838b(String str) {
                    str.getClass();
                    if (this.f81547a.isActive()) {
                        this.f81547a.resumeWith(C20233o.m95611b(str));
                    }
                }

                @Override // no.InterfaceC16567l
                public /* bridge */ /* synthetic */ C20221e0 invoke(String str) {
                    m77838b(str);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(byte[] bArr, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f81544l = bArr;
                this.f81545m = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f81544l, this.f81545m, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object obj2;
                int i10;
                C20876n c20876n;
                Object objM10689f = C2524c.m10689f();
                int i11 = this.f81543k;
                if (i11 != 0) {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return obj;
                }
                C20234p.m95621b(obj);
                byte[] bArr = this.f81544l;
                String str = this.f81545m;
                this.f81540h = bArr;
                this.f81541i = str;
                this.f81542j = 0;
                this.f81543k = 1;
                C20876n c20876n2 = new C20876n(C2523b.m10686c(this), 1);
                c20876n2.m97993G();
                try {
                    WeChatHelper weChatHelper = WeChatHelper.Companion.get();
                    try {
                        String strEncodeToString = Base64.encodeToString(bArr, 2);
                        strEncodeToString.getClass();
                        try {
                            obj2 = objM10689f;
                            i10 = 0;
                            c20876n = c20876n2;
                            try {
                                weChatHelper.queryAudio2Text(new AudioJson2TextBody(strEncodeToString, bArr.length, "pcm", 16000, 1, str, C13431b.m71958e(1537), (Integer) null, (String) null, (String) null, 896, (C15509j) null), new C21725a(c20876n), new C21726b(c20876n));
                            } catch (Exception e10) {
                                e = e10;
                                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80955c(e, "SDK 转写调用异常", new Object[i10]);
                                if (c20876n.isActive()) {
                                    c20876n.resumeWith(C20233o.m95611b(null));
                                }
                            }
                        } catch (Exception e11) {
                            e = e11;
                            obj2 = objM10689f;
                            c20876n = c20876n2;
                            i10 = 0;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        obj2 = objM10689f;
                        c20876n = c20876n2;
                        i10 = 0;
                    }
                } catch (Exception e13) {
                    e = e13;
                    obj2 = objM10689f;
                    i10 = 0;
                    c20876n = c20876n2;
                }
                Object objM97990A = c20876n.m97990A();
                if (objM97990A == C2524c.m10689f()) {
                    C13437h.m71971c(this);
                }
                Object obj3 = obj2;
                return objM97990A == obj3 ? obj3 : objM97990A;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, C15040u2 c15040u2, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81538n = str;
            this.f81539o = c15040u2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f81538n, this.f81539o, interfaceC2014e);
            bVar.f81537m = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM95611b;
            String strM93942u1;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f81537m;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81536l;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                File file = new File(this.f81538n);
                try {
                    C20233o.a aVar = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C15108l.m78117i(file));
                } catch (Throwable th2) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
                }
                if (C20233o.m95616g(objM95611b)) {
                    objM95611b = null;
                }
                byte[] bArr = (byte[]) objM95611b;
                if (bArr == null || bArr.length == 0) {
                    C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("SDK 转写: PCM 文件读取失败 " + this.f81538n, new Object[0]);
                    return null;
                }
                if (bArr.length > 1920000) {
                    C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("SDK 转写: PCM " + bArr.length + "B 超平台模式上限 1920000，失败", new Object[0]);
                    return null;
                }
                MyApp myAppM66896a = MyApp.f69527f.m66896a();
                String string = Settings.Secure.getString(myAppM66896a.getContentResolver(), "android_id");
                if (string == null || (strM93942u1 = C19618i0.m93942u1(string, 60)) == null) {
                    String packageName = myAppM66896a.getPackageName();
                    packageName.getClass();
                    strM93942u1 = C19618i0.m93942u1(packageName, 60);
                } else {
                    if (C19614g0.m93923o0(strM93942u1)) {
                        String packageName2 = myAppM66896a.getPackageName();
                        packageName2.getClass();
                        strM93942u1 = C19618i0.m93942u1(packageName2, 60);
                    }
                    if (strM93942u1 == null) {
                        String packageName3 = myAppM66896a.getPackageName();
                        packageName3.getClass();
                        strM93942u1 = C19618i0.m93942u1(packageName3, 60);
                    }
                }
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("SDK 转写: 调用 queryAudio2Text, pcm=" + bArr.length + "B, cuid=" + strM93942u1, new Object[0]);
                a aVar3 = new a(bArr, strM93942u1, null);
                this.f81537m = C13441l.m71974a(interfaceC20877n0);
                this.f81532h = C13441l.m71974a(file);
                this.f81533i = C13441l.m71974a(bArr);
                this.f81534j = C13441l.m71974a(myAppM66896a);
                this.f81535k = C13441l.m71974a(strM93942u1);
                this.f81536l = 1;
                obj = C20841f3.m97835e(35000L, aVar3, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            String str = (String) obj;
            if (str == null || str.length() == 0) {
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("SDK 转写: 无响应（超时/失败/异常）", new Object[0]);
                return null;
            }
            String strM77831l = this.f81539o.m77831l(str);
            if (strM77831l == null || C19614g0.m93923o0(strM77831l)) {
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("SDK 转写: 结果无法解析: " + C19618i0.m93942u1(str, 200), new Object[0]);
            } else {
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80956h("SDK 转写结果: " + strM77831l, new Object[0]);
            }
            if (strM77831l == null || C19614g0.m93923o0(strM77831l)) {
                return null;
            }
            return strM77831l;
        }
    }

    /* JADX INFO: renamed from: jl.u2$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$startAsrAndReply$1", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {199, 222, 225}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81548h;

        /* JADX INFO: renamed from: i */
        public Object f81549i;

        /* JADX INFO: renamed from: j */
        public boolean f81550j;

        /* JADX INFO: renamed from: k */
        public int f81551k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f81552l;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = C15040u2.this.new c(interfaceC2014e);
            cVar.f81552l = obj;
            return cVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00fb A[Catch: all -> 0x0028, Exception -> 0x002b, Merged into TryCatch #1 {all -> 0x0028, Exception -> 0x002b, blocks: (B:8:0x0023, B:43:0x00f7, B:45:0x00fb, B:48:0x0102, B:49:0x013d, B:54:0x0185, B:17:0x003d, B:39:0x00c4, B:18:0x0042, B:24:0x0057, B:26:0x005b, B:29:0x0063, B:31:0x0072, B:36:0x0080, B:40:0x00c7, B:51:0x0160, B:21:0x0049), top: B:60:0x0017 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x013d A[Catch: all -> 0x0028, Exception -> 0x002b, Merged into TryCatch #1 {all -> 0x0028, Exception -> 0x002b, blocks: (B:8:0x0023, B:43:0x00f7, B:45:0x00fb, B:48:0x0102, B:49:0x013d, B:54:0x0185, B:17:0x003d, B:39:0x00c4, B:18:0x0042, B:24:0x0057, B:26:0x005b, B:29:0x0063, B:31:0x0072, B:36:0x0080, B:40:0x00c7, B:51:0x0160, B:21:0x0049), top: B:60:0x0017 }, TRY_LEAVE] */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
        
            if (r15 == r4) goto L42;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f81552l;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81551k;
            boolean z10 = true;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15040u2 c15040u2 = C15040u2.this;
                    this.f81552l = interfaceC20877n0;
                    this.f81551k = 1;
                    obj = c15040u2.m77835p(this);
                    if (obj == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        C20234p.m95621b(obj);
                        str = (String) obj;
                        if (str != null) {
                            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("转写结果为空", new Object[0]);
                            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                        } else {
                            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("转写结果为空", new Object[0]);
                            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                        }
                        return C20221e0.f100007a;
                    }
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    str = (String) obj;
                    if (str != null || C19614g0.m93923o0(str)) {
                        C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("转写结果为空", new Object[0]);
                        BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                    } else {
                        C15836a.b bVarM80962q = C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr");
                        byte[] bytes = str.getBytes(C19605c.f98122b);
                        bytes.getClass();
                        bVarM80962q.mo80953a("转写成功，回传文本: " + str + ", hex=" + C15050w2.m77843c(bytes), new Object[0]);
                        BTCommandManager.getInstance().command_a2d_send_translator_cur_msg(str);
                        BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 3);
                    }
                    return C20221e0.f100007a;
                }
                C20234p.m95621b(obj);
                String str2 = (String) obj;
                if (str2 != null && str2.length() != 0) {
                    byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
                    if (bArrM99168c.length < 16 || C21328y0.f103277a.m99412h(bArrM99168c, 71) != 1) {
                        z10 = false;
                    }
                    if (z10) {
                        String strM77829j = C15040u2.this.m77829j();
                        C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("开始 RTASR 转写（bit71=1 支持 AI）: " + str2 + ", lang=" + strM77829j, new Object[0]);
                        C15040u2 c15040u3 = C15040u2.this;
                        this.f81552l = C13441l.m71974a(interfaceC20877n0);
                        this.f81548h = C13441l.m71974a(str2);
                        this.f81549i = C13441l.m71974a(strM77829j);
                        this.f81550j = z10;
                        this.f81551k = 2;
                        obj = c15040u3.m77834o(str2, strM77829j, this);
                        if (obj == objM10689f) {
                        }
                        str = (String) obj;
                        if (str != null) {
                            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("转写结果为空", new Object[0]);
                            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                        } else {
                            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("转写结果为空", new Object[0]);
                            BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                        }
                        return C20221e0.f100007a;
                    }
                    C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("开始 SDK 语音转文本（bit71=0 不支持 AI）: " + str2, new Object[0]);
                    C15040u2 c15040u4 = C15040u2.this;
                    this.f81552l = C13441l.m71974a(interfaceC20877n0);
                    this.f81548h = C13441l.m71974a(str2);
                    this.f81550j = z10;
                    this.f81551k = 3;
                    obj = c15040u4.m77832m(str2, this);
                    return objM10689f;
                }
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("等待 PCM 解码超时", new Object[0]);
                BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15040u2.this.f81531d = false;
                C17719b.f90458u.m86435a().m86423n();
                return c20221e0;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80955c(e10, "微信语音转文本失败", new Object[0]);
                BTCommandManager.getInstance().command_a2d_send_translator_state((byte) 6);
            } finally {
                C15040u2.this.f81531d = false;
                C17719b.f90458u.m86435a().m86423n();
            }
        }
    }

    /* JADX INFO: renamed from: jl.u2$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$transcribeFile$2", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {417, 435, 445}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81554h;

        /* JADX INFO: renamed from: i */
        public Object f81555i;

        /* JADX INFO: renamed from: j */
        public Object f81556j;

        /* JADX INFO: renamed from: k */
        public Object f81557k;

        /* JADX INFO: renamed from: l */
        public Object f81558l;

        /* JADX INFO: renamed from: m */
        public Object f81559m;

        /* JADX INFO: renamed from: n */
        public Object f81560n;

        /* JADX INFO: renamed from: o */
        public Object f81561o;

        /* JADX INFO: renamed from: p */
        public int f81562p;

        /* JADX INFO: renamed from: q */
        public long f81563q;

        /* JADX INFO: renamed from: r */
        public long f81564r;

        /* JADX INFO: renamed from: s */
        public int f81565s;

        /* JADX INFO: renamed from: t */
        public /* synthetic */ Object f81566t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ String f81567u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f81568v;

        /* JADX INFO: renamed from: jl.u2$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$transcribeFile$2$collectJob$1", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {402}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f81569h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ IAsrEngine f81570i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ StringBuilder f81571j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AtomicLong f81572k;

            /* JADX INFO: renamed from: jl.u2$d$a$a, reason: collision with other inner class name */
            public static final class C21727a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ StringBuilder f81573a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ AtomicLong f81574b;

                public C21727a(StringBuilder sb2, AtomicLong atomicLong) {
                    this.f81573a = sb2;
                    this.f81574b = atomicLong;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AsrResult asrResult, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (asrResult.isFinal() && asrResult.getText().length() > 0) {
                        this.f81573a.append(asrResult.getText());
                        this.f81574b.set(System.currentTimeMillis());
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(IAsrEngine iAsrEngine, StringBuilder sb2, AtomicLong atomicLong, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f81570i = iAsrEngine;
                this.f81571j = sb2;
                this.f81572k = atomicLong;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f81570i, this.f81571j, this.f81572k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f81569h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<AsrResult> resultFlow = this.f81570i.getResultFlow();
                    C21727a c21727a = new C21727a(this.f81571j, this.f81572k);
                    this.f81569h = 1;
                    if (resultFlow.mo1397a(c21727a, this) == objM10689f) {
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

        /* JADX INFO: renamed from: jl.u2$d$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager$transcribeFile$2$errorJob$1", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {410}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f81575h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ IAsrEngine f81576i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AtomicReference<String> f81577j;

            /* JADX INFO: renamed from: jl.u2$d$b$a */
            public static final class a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AtomicReference<String> f81578a;

                public a(AtomicReference<String> atomicReference) {
                    this.f81578a = atomicReference;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AsrError asrError, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80954b("RTASR 错误: " + asrError.getCode() + " " + asrError.getMessage(), new Object[0]);
                    this.f81578a.set(asrError.getCode() + SystemInfoUtil.COLON + asrError.getMessage());
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(IAsrEngine iAsrEngine, AtomicReference<String> atomicReference, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f81576i = iAsrEngine;
                this.f81577j = atomicReference;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f81576i, this.f81577j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f81575h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<AsrError> errorFlow = this.f81576i.getErrorFlow();
                    a aVar = new a(this.f81577j);
                    this.f81575h = 1;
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81567u = str;
            this.f81568v = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            d dVar = new d(this.f81567u, this.f81568v, interfaceC2014e);
            dVar.f81566t = obj;
            return dVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:49:0x01c4
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 600
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p421jl.C15040u2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: jl.u2$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.WeChatVoiceTranslateManager", m71961f = "WeChatVoiceTranslateManager.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN}, m71963m = "waitPcmPath")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public int f81579h;

        /* JADX INFO: renamed from: i */
        public int f81580i;

        /* JADX INFO: renamed from: j */
        public int f81581j;

        /* JADX INFO: renamed from: k */
        public int f81582k;

        /* JADX INFO: renamed from: l */
        public Object f81583l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f81584m;

        /* JADX INFO: renamed from: o */
        public int f81586o;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81584m = obj;
            this.f81586o |= Integer.MIN_VALUE;
            return C15040u2.this.m77835p(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C15040u2 m77820a() {
        return new C15040u2();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m77828i(Object obj) {
        if (!this.f81529b && !this.f81530c) {
            return false;
        }
        int[] iArr = obj instanceof int[] ? (int[]) obj : null;
        if (iArr == null || iArr.length == 0) {
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("微信语音翻译会话：忽略 0x88 非数组数据 " + obj, new Object[0]);
            return true;
        }
        if (iArr[0] != 0 || iArr.length < 2) {
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("微信语音翻译会话：忽略 0x88 " + C20796n.m97685a0(iArr, null, null, null, 0, null, null, 63, null), new Object[0]);
            return true;
        }
        int i10 = iArr[1];
        if (i10 == 0) {
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("微信语音翻译会话结束：开始 ASR", new Object[0]);
            this.f81529b = false;
            this.f81530c = false;
            m77833n();
        } else if (i10 == 1) {
            this.f81530c = true;
            C17719b.a aVar = C17719b.f90458u;
            aVar.m86435a().m86414R(EnumC17729e0.WECHAT);
            aVar.m86435a().m86423n();
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("微信语音翻译会话确认：开启翻译官功能", new Object[0]);
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final String m77829j() {
        String language = C8191c.m43374c().getLanguage();
        if (language == null) {
            return "cn";
        }
        int iHashCode = language.hashCode();
        if (iHashCode == 3241) {
            return !language.equals("en") ? "cn" : "en";
        }
        if (iHashCode == 3246) {
            return !language.equals("es") ? "cn" : "es";
        }
        if (iHashCode == 3276) {
            return !language.equals("fr") ? "cn" : "fr";
        }
        if (iHashCode == 3383) {
            return !language.equals("ja") ? "cn" : "ja";
        }
        if (iHashCode == 3428) {
            return !language.equals("ko") ? "cn" : "ko";
        }
        if (iHashCode == 3651) {
            return !language.equals("ru") ? "cn" : "ru";
        }
        if (iHashCode == 3763) {
            return !language.equals("vi") ? "cn" : "vi";
        }
        if (iHashCode != 3886) {
            return "cn";
        }
        language.equals("zh");
        return "cn";
    }

    /* JADX INFO: renamed from: k */
    public final void m77830k(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            this.f81529b = true;
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("进入语音翻译页面，标记待确认", new Object[0]);
            return;
        }
        if (this.f81530c) {
            return;
        }
        this.f81529b = false;
        C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80953a("离开语音录入页（非翻译会话），清除标记", new Object[0]);
    }

    /* JADX INFO: renamed from: l */
    public final String m77831l(String str) {
        Object objM95611b;
        String string = C19614g0.m93920m1(str).toString();
        if (string.length() == 0) {
            return null;
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(new JSONObject(string));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        JSONObject jSONObject = (JSONObject) objM95611b;
        if (jSONObject == null) {
            if (C19606c0.m93828U(string, "{", false, 2, null) || C19606c0.m93828U(string, "[", false, 2, null)) {
                return null;
            }
            return string;
        }
        String[] strArr = {"data", TextBundle.TEXT_ENTRY, "transcript", "sentence", "recognizedtext", "recognitionresult", "asrresult", "result"};
        for (int i10 = 0; i10 < 8; i10++) {
            String strOptString = jSONObject.optString(strArr[i10], "");
            strOptString.getClass();
            String string2 = C19614g0.m93920m1(strOptString).toString();
            if (string2.length() > 0) {
                return string2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final Object m77832m(String str, InterfaceC2014e<? super String> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new b(str, this, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: n */
    public final void m77833n() {
        if (this.f81531d) {
            C15836a.f84054a.m80962q("WeChatVoiceTranslateMgr").mo80959n("ASR 正在执行，忽略重复触发", new Object[0]);
        } else {
            this.f81531d = true;
            C20852i.m97865d(this.f81528a, null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: o */
    public final Object m77834o(String str, String str2, InterfaceC2014e<? super String> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new d(str2, str, null), interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0077 -> B:27:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: p */
    public final java.lang.Object m77835p(bo.InterfaceC2014e<? super java.lang.String> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof p421jl.C15040u2.e
            if (r0 == 0) goto L13
            r0 = r9
            jl.u2$e r0 = (p421jl.C15040u2.e) r0
            int r1 = r0.f81586o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81586o = r1
            goto L18
        L13:
            jl.u2$e r0 = new jl.u2$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f81584m
            java.lang.Object r1 = co.C2524c.m10689f()
            int r2 = r0.f81586o
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L32
            int r2 = r0.f81580i
            int r5 = r0.f81579h
            java.lang.Object r6 = r0.f81583l
            java.lang.String r6 = (java.lang.String) r6
            p739xn.C20234p.m95621b(r9)
            goto L7a
        L32:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p614rp.C18248r0.m88772a(r9)
            r9 = 0
            return r9
        L39:
            p739xn.C20234p.m95621b(r9)
            r9 = 25
            r5 = r9
            r2 = r3
        L40:
            if (r2 >= r5) goto L7c
            ql.b$a r9 = p585ql.C17719b.f90458u
            ql.b r9 = r9.m86435a()
            java.lang.String r9 = r9.m86430v()
            if (r9 == 0) goto L61
            int r6 = r9.length()
            if (r6 != 0) goto L55
            goto L61
        L55:
            java.io.File r6 = new java.io.File
            r6.<init>(r9)
            boolean r6 = r6.exists()
            if (r6 == 0) goto L61
            return r9
        L61:
            java.lang.Object r9 = p314eo.C13441l.m71974a(r9)
            r0.f81583l = r9
            r0.f81579h = r5
            r0.f81580i = r2
            r0.f81581j = r2
            r0.f81582k = r3
            r0.f81586o = r4
            r6 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = p766yo.C20917x0.m98062a(r6, r0)
            if (r9 != r1) goto L7a
            return r1
        L7a:
            int r2 = r2 + r4
            goto L40
        L7c:
            ql.b$a r9 = p585ql.C17719b.f90458u
            ql.b r9 = r9.m86435a()
            java.lang.String r9 = r9.m86430v()
            r0 = 0
            if (r9 == 0) goto L9b
            int r1 = r9.length()
            if (r1 <= 0) goto L9b
            java.io.File r1 = new java.io.File
            r1.<init>(r9)
            boolean r1 = r1.exists()
            if (r1 == 0) goto L9b
            return r9
        L9b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p421jl.C15040u2.m77835p(bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: jl.u2$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C15040u2 m77836a() {
            return (C15040u2) C15040u2.f81527f.getValue();
        }

        public a() {
        }
    }
}
