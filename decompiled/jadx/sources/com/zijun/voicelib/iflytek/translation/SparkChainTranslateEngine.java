package com.zijun.voicelib.iflytek.translation;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.iflytek.sparkchain.core.its.ITS;
import com.iflytek.sparkchain.core.its.ITSCallbacks;
import com.iflytek.sparkchain.core.its.TransType;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p314eo.C13437h;
import p467lq.C15836a;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainTranslateEngine {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SparkChainTranslateEngine";

    public enum TranslateType {
        ITRANS(TransType.ITRANS),
        NIUTRANS(TransType.NIUTRANS);

        private static final /* synthetic */ InterfaceC13781a $ENTRIES = C13782b.m73170a(values());
        private final TransType transType;

        TranslateType(TransType transType) {
            this.transType = transType;
        }

        public static InterfaceC13781a<TranslateType> getEntries() {
            return $ENTRIES;
        }

        public final TransType getTransType() {
            return this.transType;
        }
    }

    public static /* synthetic */ Object translate$default(SparkChainTranslateEngine sparkChainTranslateEngine, String str, String str2, String str3, TranslateType translateType, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            translateType = TranslateType.ITRANS;
        }
        return sparkChainTranslateEngine.translate(str, str2, str3, translateType, interfaceC2014e);
    }

    public final Object translate(String str, String str2, String str3, TranslateType translateType, InterfaceC2014e<? super String> interfaceC2014e) {
        final C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        if (C19614g0.m93923o0(str)) {
            C15836a.f84054a.m80962q(TAG).mo80959n("翻译文本为空", new Object[0]);
            C20233o.a aVar = C20233o.f100018b;
            c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(new TranslateException(-1, "翻译文本不能为空"))));
        } else {
            C15836a.a aVar2 = C15836a.f84054a;
            aVar2.m80962q(TAG).mo80953a("开始翻译: " + str2 + " -> " + str3 + ", 类型=" + translateType.name() + ", 文本长度=" + str.length(), new Object[0]);
            try {
                ITS its = new ITS(str2, str3, translateType.getTransType());
                its.registerCallbacks(new ITSCallbacks() { // from class: com.zijun.voicelib.iflytek.translation.SparkChainTranslateEngine$translate$2$1
                    @Override // com.iflytek.sparkchain.core.its.ITSCallbacks
                    public void onError(ITS.ITSError iTSError, Object obj) {
                        iTSError.getClass();
                        String errMsg = iTSError.getErrMsg();
                        if (errMsg == null) {
                            errMsg = "翻译失败";
                        }
                        int code = iTSError.getCode();
                        String sid = iTSError.getSid();
                        C15836a.f84054a.m80962q("SparkChainTranslateEngine").mo80954b("翻译错误: [sid=" + sid + "] 错误码=" + code + ", 错误信息=" + errMsg, new Object[0]);
                        InterfaceC20867l<String> interfaceC20867l = c20876n;
                        C20233o.a aVar3 = C20233o.f100018b;
                        interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(new TranslateException(code, errMsg))));
                    }

                    @Override // com.iflytek.sparkchain.core.its.ITSCallbacks
                    public void onResult(ITS.ITSResult iTSResult, Object obj) {
                        iTSResult.getClass();
                        ITS.TransResult transResult = iTSResult.getTransResult();
                        String dst = transResult != null ? transResult.getDst() : null;
                        if (dst == null) {
                            C15836a.f84054a.m80962q("SparkChainTranslateEngine").mo80954b("翻译结果为空", new Object[0]);
                            InterfaceC20867l<String> interfaceC20867l = c20876n;
                            C20233o.a aVar3 = C20233o.f100018b;
                            interfaceC20867l.resumeWith(C20233o.m95611b(C20234p.m95620a(new TranslateException(-1, "翻译结果为空"))));
                            return;
                        }
                        C15836a.f84054a.m80962q("SparkChainTranslateEngine").mo80953a("翻译成功: [" + iTSResult.getFrom() + " -> " + iTSResult.getTo() + "] 原文: " + iTSResult.getTransResult().getSrc() + ", 译文: " + dst + ", sid: " + iTSResult.getSid(), new Object[0]);
                        c20876n.resumeWith(C20233o.m95611b(dst));
                    }
                });
                int iArun = its.arun(str, null);
                if (iArun != 0) {
                    aVar2.m80962q(TAG).mo80954b("翻译请求失败，错误码: " + iArun, new Object[0]);
                    C20233o.a aVar3 = C20233o.f100018b;
                    c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(new TranslateException(iArun, "翻译请求失败，错误码: " + iArun))));
                }
                c20876n.mo75287q(new InterfaceC16567l<Throwable, C20221e0>() { // from class: com.zijun.voicelib.iflytek.translation.SparkChainTranslateEngine$translate$2$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Throwable th2) {
                        C15836a.f84054a.m80962q("SparkChainTranslateEngine").mo80953a("翻译已取消", new Object[0]);
                    }

                    @Override // no.InterfaceC16567l
                    public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
                        invoke2(th2);
                        return C20221e0.f100007a;
                    }
                });
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(TAG).mo80955c(e10, "翻译异常", new Object[0]);
                String message = e10.getMessage();
                if (message == null) {
                    message = "翻译异常: ".concat(e10.getClass().getSimpleName());
                }
                TranslateException translateException = new TranslateException(-1, message);
                C20233o.a aVar4 = C20233o.f100018b;
                c20876n.resumeWith(C20233o.m95611b(C20234p.m95620a(translateException)));
            }
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
