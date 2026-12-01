package p336fl;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.iflytek.translation.SparkChainTranslateEngine;
import com.zijun.voicelib.iflytek.translation.TranslateException;
import com.zijun.voicelib.iflytek.translation.TranslateLanguageMapper;
import kotlin.jvm.internal.C15509j;
import p311el.AbstractC13410o;
import p311el.InterfaceC13408m;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20234p;

/* JADX INFO: renamed from: fl.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13746l implements InterfaceC13408m {

    /* JADX INFO: renamed from: b */
    public static final a f76632b = new a(null);

    /* JADX INFO: renamed from: a */
    public final SparkChainTranslateEngine f76633a = new SparkChainEngineFactory(null, 1, null).createTranslateEngine();

    /* JADX INFO: renamed from: fl.l$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.ai.service.impl.SparkChainTranslateService", m71961f = "SparkChainTranslateService.kt", m71962l = {59}, m71963m = "translate")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f76634h;

        /* JADX INFO: renamed from: i */
        public Object f76635i;

        /* JADX INFO: renamed from: j */
        public Object f76636j;

        /* JADX INFO: renamed from: k */
        public Object f76637k;

        /* JADX INFO: renamed from: l */
        public Object f76638l;

        /* JADX INFO: renamed from: m */
        public Object f76639m;

        /* JADX INFO: renamed from: n */
        public /* synthetic */ Object f76640n;

        /* JADX INFO: renamed from: p */
        public int f76642p;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f76640n = obj;
            this.f76642p |= Integer.MIN_VALUE;
            return C13746l.this.translate(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p311el.InterfaceC13408m
    public Object translate(String str, String str2, String str3, String str4, InterfaceC2014e<? super AbstractC13410o> interfaceC2014e) throws Throwable {
        b bVar;
        AbstractC13410o.a aVar;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f76642p;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f76642p = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        b bVar2 = bVar;
        Object objTranslate = bVar2.f76640n;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar2.f76642p;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objTranslate);
                C15836a.f84054a.m80962q("SparkChainTranslateService").mo80953a("%skull", "翻译请求: [" + str2 + " -> " + str3 + "] userId=" + str4 + ", ");
                TranslateLanguageMapper translateLanguageMapper = TranslateLanguageMapper.INSTANCE;
                String sparkChainLanguageCode = translateLanguageMapper.toSparkChainLanguageCode(str2);
                String sparkChainLanguageCode2 = translateLanguageMapper.toSparkChainLanguageCode(str3);
                SparkChainTranslateEngine sparkChainTranslateEngine = this.f76633a;
                SparkChainTranslateEngine.TranslateType translateType = SparkChainTranslateEngine.TranslateType.ITRANS;
                bVar2.f76634h = C13441l.m71974a(str);
                bVar2.f76635i = C13441l.m71974a(str2);
                bVar2.f76636j = C13441l.m71974a(str3);
                bVar2.f76637k = C13441l.m71974a(str4);
                bVar2.f76638l = C13441l.m71974a(sparkChainLanguageCode);
                bVar2.f76639m = C13441l.m71974a(sparkChainLanguageCode2);
                bVar2.f76642p = 1;
                objTranslate = sparkChainTranslateEngine.translate(str, sparkChainLanguageCode, sparkChainLanguageCode2, translateType, bVar2);
                if (objTranslate == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(objTranslate);
            }
            return new AbstractC13410o.b((String) objTranslate);
        } catch (TranslateException e10) {
            C15836a.f84054a.m80962q("SparkChainTranslateService").mo80955c(e10, "翻译失败: code=" + e10.getCode() + ", message=" + e10.getMessage(), new Object[0]);
            int code = e10.getCode();
            String message = e10.getMessage();
            if (message == null) {
                message = "翻译失败";
            }
            aVar = new AbstractC13410o.a(code, message);
            return aVar;
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("SparkChainTranslateService").mo80955c(e11, "翻译异常: ".concat(e11.getClass().getSimpleName()), new Object[0]);
            String message2 = e11.getMessage();
            if (message2 == null) {
                message2 = "翻译异常";
            }
            aVar = new AbstractC13410o.a(-1, message2);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: fl.l$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
