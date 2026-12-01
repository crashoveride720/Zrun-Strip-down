package com.artillery.ctc;

import android.content.Context;
import androidx.annotation.Keep;
import com.artillery.ctc.base.AiGcBody;
import com.artillery.ctc.base.AsrModel;
import com.artillery.ctc.base.AsrSilkyModel;
import com.artillery.ctc.base.Audio2TextBody;
import com.artillery.ctc.base.Audio2TextBodyRaw;
import com.artillery.ctc.base.ChatBodyRequest;
import com.artillery.ctc.base.ChatPictureRequestBody;
import com.artillery.ctc.base.ChatRequestBody;
import com.artillery.ctc.base.FunctionType;
import com.artillery.ctc.base.GPTInternalBody;
import com.artillery.ctc.base.HealthDataBody;
import com.artillery.ctc.base.HealthQABody;
import com.artillery.ctc.base.KeyResult;
import com.artillery.ctc.base.LargeModel;
import com.artillery.ctc.base.NetChatBody;
import com.artillery.ctc.base.QueryBody;
import com.artillery.ctc.base.StockQueryBody;
import com.artillery.ctc.base.Text2AudioBody;
import com.artillery.ctc.base.Text2AudioSilkyBody;
import com.artillery.ctc.base.Text2MusicBody;
import com.artillery.ctc.base.TranslateBody;
import com.artillery.ctc.interfaces.IChatPictureCallback;
import com.artillery.ctc.interfaces.IRealTimeCall;
import com.artillery.ctc.interfaces.IResultCallback;
import com.artillery.ctc.interfaces.ISimpleCallback;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p278d8.AbstractC13032i;
import p301e8.C13295b;
import p739xn.C20221e0;
import p739xn.C20232n;
import p765yn.C20795m0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class CtHelper {
    public static final Companion Companion = new Companion(null);
    private Boolean isSingleLanguage;

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$a */
    public static final class C2582a {

        /* JADX INFO: renamed from: a */
        public static final C2582a f12156a = new C2582a();

        /* JADX INFO: renamed from: b */
        public static final CtHelper f12157b = new CtHelper(null);

        /* JADX INFO: renamed from: a */
        public final CtHelper m10949a() {
            return f12157b;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$b */
    public /* synthetic */ class C2583b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12158a;

        static {
            int[] iArr = new int[FunctionType.values().length];
            try {
                iArr[FunctionType.AI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FunctionType.ST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FunctionType.STOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FunctionType.EYE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12158a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$c */
    public /* synthetic */ class C2584c extends C15521p implements InterfaceC16567l {
        public C2584c(Object obj) {
            super(1, obj, ISimpleCallback.class, "onSuccess", "onSuccess(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m10950i(String str) {
            str.getClass();
            ((ISimpleCallback) this.receiver).onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10950i((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$d */
    public /* synthetic */ class C2585d extends C15521p implements InterfaceC16567l {
        public C2585d(Object obj) {
            super(1, obj, ISimpleCallback.class, "onSuccess", "onSuccess(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m10951i(String str) {
            str.getClass();
            ((ISimpleCallback) this.receiver).onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10951i((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$e */
    public static final class C2586e extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ISimpleCallback f12159f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2586e(ISimpleCallback iSimpleCallback) {
            super(1);
            this.f12159f = iSimpleCallback;
        }

        /* JADX INFO: renamed from: b */
        public final void m10952b(String str) {
            str.getClass();
            this.f12159f.onSuccess(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10952b((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$f */
    public /* synthetic */ class C2587f extends C15521p implements InterfaceC16556a {
        public C2587f(Object obj) {
            super(0, obj, IRealTimeCall.class, "onClose", "onClose()V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m10953a() {
            ((IRealTimeCall) this.receiver).onClose();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m10953a();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$g */
    public /* synthetic */ class C2588g extends C15521p implements InterfaceC16567l {
        public C2588g(Object obj) {
            super(1, obj, IRealTimeCall.class, "onResult", "onResult(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m10954i(String str) {
            str.getClass();
            ((IRealTimeCall) this.receiver).onResult(str);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10954i((String) obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.CtHelper$h */
    public static final class C2589h extends AbstractC15528u implements InterfaceC16556a {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ IRealTimeCall f12160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2589h(IRealTimeCall iRealTimeCall) {
            super(0);
            this.f12160f = iRealTimeCall;
        }

        /* JADX INFO: renamed from: b */
        public final void m10955b() {
            this.f12160f.onReady(CtHelper.Companion.get());
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ Object invoke() {
            m10955b();
            return C20221e0.f100007a;
        }
    }

    public /* synthetic */ CtHelper(C15509j c15509j) {
        this();
    }

    public static /* synthetic */ void aiStyle$default(CtHelper ctHelper, Integer num, String str, ISimpleCallback iSimpleCallback, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        ctHelper.aiStyle(num, str, iSimpleCallback);
    }

    public static /* synthetic */ void aiStyleOverseas$default(CtHelper ctHelper, Integer num, String str, ISimpleCallback iSimpleCallback, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        ctHelper.aiStyleOverseas(num, str, iSimpleCallback);
    }

    public static /* synthetic */ void startInternalAsr$default(CtHelper ctHelper, AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            asrSilkyModel = null;
        }
        ctHelper.startInternalAsr(asrSilkyModel, interfaceC16567l);
    }

    public static /* synthetic */ void startInternalAsrOverseas$default(CtHelper ctHelper, AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            asrSilkyModel = null;
        }
        ctHelper.startInternalAsrOverseas(asrSilkyModel, interfaceC16567l);
    }

    public static /* synthetic */ void startSimultaneousInterpretation$default(CtHelper ctHelper, boolean z10, C13295b c13295b, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c13295b = null;
        }
        ctHelper.startSimultaneousInterpretation(z10, c13295b, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
    }

    public static /* synthetic */ void startSoftAsrByMicrophone$default(CtHelper ctHelper, AsrSilkyModel asrSilkyModel, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            asrSilkyModel = null;
        }
        ctHelper.startSoftAsrByMicrophone(asrSilkyModel, interfaceC16567l);
    }

    public static /* synthetic */ void writeAsrInternalByBytes$default(CtHelper ctHelper, byte[] bArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        ctHelper.writeAsrInternalByBytes(bArr, z10);
    }

    public static /* synthetic */ void writeAsrInternalByBytesOverseas$default(CtHelper ctHelper, byte[] bArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        ctHelper.writeAsrInternalByBytesOverseas(bArr, z10);
    }

    public static /* synthetic */ void writeRealTimeAsrByBytes$default(CtHelper ctHelper, byte[] bArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        ctHelper.writeRealTimeAsrByBytes(bArr, z10);
    }

    public static /* synthetic */ void writeSimultaneousInterpretationBytes$default(CtHelper ctHelper, byte[] bArr, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        ctHelper.writeSimultaneousInterpretationBytes(bArr, z10);
    }

    public final void aiImageWithBody(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        ChatPictureRequestBody.ChatPictureParams chatPictureParams = chatPictureRequestBody.params;
        if (chatPictureParams == null) {
            return;
        }
        String str = chatPictureParams.query;
        int i10 = chatPictureParams.height;
        int i11 = chatPictureParams.width;
        aiImageWithBodyV3Overseas(ChatPictureRequestBody.copy$default(chatPictureRequestBody, new ChatPictureRequestBody.ChatOverseasPictureParams(str, null, null, Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(chatPictureParams.batchSize), null, chatPictureParams.style, null, null, null, null, null, null, 16198, null), null, null, null, null, 30, null), iChatPictureCallback);
    }

    public final void aiImageWithBodyOverseas(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        aiImageWithBodyV3Overseas(chatPictureRequestBody, iChatPictureCallback);
    }

    public final void aiImageWithBodyV3(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        C2710k.f12397h.m11401a().m11359p0(chatPictureRequestBody, iChatPictureCallback);
    }

    public final void aiImageWithBodyV3Overseas(ChatPictureRequestBody chatPictureRequestBody, IChatPictureCallback iChatPictureCallback) {
        chatPictureRequestBody.getClass();
        iChatPictureCallback.getClass();
        C2710k.f12397h.m11401a().m11359p0(chatPictureRequestBody, iChatPictureCallback);
    }

    public final void aiStyle(Integer num, String str, ISimpleCallback iSimpleCallback) {
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11349k(num != null ? num.intValue() : 2, str, new C2584c(iSimpleCallback));
    }

    public final void aiStyleOverseas(Integer num, String str, ISimpleCallback iSimpleCallback) {
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11349k(num != null ? num.intValue() : 2, str, new C2585d(iSimpleCallback));
    }

    public final void audio2TextByJson(Audio2TextBody audio2TextBody, ISimpleCallback iSimpleCallback) {
        audio2TextBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11360q(audio2TextBody, iSimpleCallback);
    }

    public final void audio2TextByRaw(Audio2TextBodyRaw audio2TextBodyRaw, ISimpleCallback iSimpleCallback) {
        audio2TextBodyRaw.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11362r(audio2TextBodyRaw, iSimpleCallback);
    }

    public final void audio2TextRawOverseas(Audio2TextBodyRaw audio2TextBodyRaw, ISimpleCallback iSimpleCallback) {
        audio2TextBodyRaw.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11332X(audio2TextBodyRaw, iSimpleCallback);
    }

    public final void cancelWithAigcInternal(String str) {
        str.getClass();
        C2710k.f12397h.m11401a().m11347i0(str);
    }

    public final void cancelWithAigcInternalOverseas(String str) {
        str.getClass();
        C2710k.f12397h.m11401a().m11369u0(str);
    }

    public final void cancelWithGPTInternal(String str) {
        str.getClass();
        C2710k.f12397h.m11401a().m11299A0(str);
    }

    public final void cancelWithGPTInternalOverseas(String str) {
        str.getClass();
        C2710k.f12397h.m11401a().m11305D0(str);
    }

    public final void chatWithBody(ChatRequestBody chatRequestBody, ISimpleCallback iSimpleCallback) {
        chatRequestBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11368u(chatRequestBody, iSimpleCallback);
    }

    public final void chatWithBodyOverseas(ChatRequestBody chatRequestBody, ISimpleCallback iSimpleCallback) {
        chatRequestBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11334Z(chatRequestBody, iSimpleCallback);
    }

    public final void chatWithBodyOverseasNew(NetChatBody netChatBody, IResultCallback iResultCallback) {
        netChatBody.getClass();
        iResultCallback.getClass();
        C2710k.f12397h.m11401a().m11372w(netChatBody, iResultCallback);
    }

    public final void chatWithBodyV2(ChatBodyRequest chatBodyRequest, ISimpleCallback iSimpleCallback) {
        chatBodyRequest.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11364s(chatBodyRequest, iSimpleCallback);
    }

    public final void finishRealTimeAsr() {
        C2710k.f12397h.m11401a().m11329U();
    }

    public final void getLanguages(InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11323O(interfaceC16567l);
    }

    public final void getTtsLanguagesConfig(InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11348j0(interfaceC16567l);
    }

    public final void healthAnalysisWithBody(QueryBody<HealthDataBody> queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11373x(queryBody, iSimpleCallback);
    }

    public final void healthQAWithBody(QueryBody<HealthQABody> queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11338c0(queryBody, iSimpleCallback);
    }

    public final void initMagicWithParams(Context context, String str, String str2, FunctionType functionType, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        functionType.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        AbstractC13032i.m70191c(context);
        C2708i.f12386d.m11281a().m11272b(new KeyResult(null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, str, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -786433, 255, null));
        C2710k c2710kM11401a = C2710k.f12397h.m11401a();
        C20232n c20232n = new C20232n("mac", str);
        C20232n c20232n2 = new C20232n("channle", str2);
        int i10 = C2583b.f12158a[functionType.ordinal()];
        String str3 = "1";
        if (i10 != 1) {
            if (i10 == 2) {
                str3 = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            } else if (i10 == 3) {
                str3 = "7";
            } else if (i10 == 4) {
                str3 = "6";
            }
        }
        c2710kM11401a.m11353m(context, C20795m0.m97645k(c20232n, c20232n2, new C20232n("type", str3)), interfaceC16567l2, interfaceC16567l);
    }

    public final boolean isGPTDebugEnable() {
        return C2710k.f12397h.m11401a().m11309G0();
    }

    public final boolean isOverseas() {
        return C2710k.f12397h.m11401a().m11310H0();
    }

    public final void pauseSimultaneousInterpretation() {
        C2710k.f12397h.m11401a().m11312I0();
    }

    public final List<LargeModel> queryLargeModelList() {
        return C2710k.f12397h.m11401a().m11314J0();
    }

    public final void queryRecommend(StockQueryBody stockQueryBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11298A(stockQueryBody, interfaceC16567l);
    }

    public final void queryStock(StockQueryBody stockQueryBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11340d0(stockQueryBody, interfaceC16567l);
    }

    public final void queryStockHistory(StockQueryBody stockQueryBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        stockQueryBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11365s0(stockQueryBody, interfaceC16567l);
    }

    public final void resumeSimultaneousInterpretation(C13295b c13295b) {
        c13295b.getClass();
        C2710k.f12397h.m11401a().m11311I(c13295b);
    }

    public final void setAsrModel(AsrModel asrModel) {
        asrModel.getClass();
        C2710k.f12397h.m11401a().m11354n(asrModel);
    }

    public final void setGPTDebugEnable(boolean z10) {
        C2710k.f12397h.m11401a().m11325P(z10);
    }

    public final void setInternalAsr(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        C2710k.f12397h.m11401a().m11356o(asrSilkyModel);
    }

    public final void setInternalAsrOverseas(AsrSilkyModel asrSilkyModel) {
        asrSilkyModel.getClass();
        C2710k.f12397h.m11401a().m11330V(asrSilkyModel);
    }

    public final void setLogcatEnable(boolean z10) {
        C2710k.f12397h.m11401a().m11350k0(z10);
    }

    public final void startInternalAsr(AsrSilkyModel asrSilkyModel, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11358p(asrSilkyModel, interfaceC16567l);
    }

    public final void startInternalAsrOverseas(AsrSilkyModel asrSilkyModel, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11331W(asrSilkyModel, interfaceC16567l);
    }

    public final void startRealTimeAsr(IRealTimeCall iRealTimeCall) {
        iRealTimeCall.getClass();
        C2710k.f12397h.m11401a().m11321N(new C2587f(iRealTimeCall), new C2589h(iRealTimeCall), new C2588g(iRealTimeCall));
    }

    public final void startSimultaneousInterpretation(boolean z10, C13295b c13295b, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16567l<? super String, C20221e0> interfaceC16567l3) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        this.isSingleLanguage = Boolean.valueOf(z10);
        if (z10) {
            C2710k.f12397h.m11401a().m11346h0(c13295b, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
        } else {
            startSimultaneousInterpretation(c13295b, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
        }
    }

    public final void startSoftAsrByMicrophone(AsrSilkyModel asrSilkyModel, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11357o0(asrSilkyModel, interfaceC16567l);
    }

    public final String startWithAigcInternal(AiGcBody aiGcBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, IChatPictureCallback iChatPictureCallback) {
        aiGcBody.getClass();
        interfaceC16567l.getClass();
        iChatPictureCallback.getClass();
        return C2710k.f12397h.m11401a().m11339d(aiGcBody, interfaceC16567l, iChatPictureCallback);
    }

    public final String startWithAigcInternalOverseas(AiGcBody aiGcBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, IChatPictureCallback iChatPictureCallback) {
        aiGcBody.getClass();
        interfaceC16567l.getClass();
        iChatPictureCallback.getClass();
        return C2710k.f12397h.m11401a().m11327R(aiGcBody, interfaceC16567l, iChatPictureCallback);
    }

    public final String startWithGPTInternal(GPTInternalBody gPTInternalBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16567l<? super String, C20221e0> interfaceC16567l3) {
        gPTInternalBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        return C2710k.f12397h.m11401a().m11341e(gPTInternalBody, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
    }

    public final String startWithGPTInternalOverseas(GPTInternalBody gPTInternalBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16567l<? super String, C20221e0> interfaceC16567l3) {
        gPTInternalBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16567l3.getClass();
        return C2710k.f12397h.m11401a().m11328S(gPTInternalBody, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
    }

    public final void stopInternalAsr() {
        C2710k.f12397h.m11401a().m11316K0();
    }

    public final void stopInternalAsrOverseas() {
        C2710k.f12397h.m11401a().m11318L0();
    }

    public final void stopRealTimeAsr() {
        C2710k.f12397h.m11401a().m11320M0();
    }

    public final void stopSimultaneousInterpretation() {
        C2710k.f12397h.m11401a().m11322N0();
    }

    public final void stopSoftAsrByMicrophone() {
        C2710k.f12397h.m11401a().m11324O0();
    }

    public final void text2Audio(Text2AudioBody text2AudioBody, ISimpleCallback iSimpleCallback) {
        text2AudioBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11300B(text2AudioBody, iSimpleCallback);
    }

    public final void text2AudioAfterPlay(Text2AudioBody text2AudioBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2AudioBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11302C(text2AudioBody, interfaceC16567l);
    }

    public final void text2AudioAfterPlayOverseas(Text2AudioBody text2AudioBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2AudioBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11342e0(text2AudioBody, interfaceC16567l);
    }

    public final void text2AudioInternal(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11304D(text2AudioSilkyBody, interfaceC16567l);
    }

    public final void text2AudioInternalByHttpOverseas(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11343f0(text2AudioSilkyBody, interfaceC16567l);
    }

    public final void text2AudioInternalOverseas(Text2AudioSilkyBody text2AudioSilkyBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2AudioSilkyBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11367t0(text2AudioSilkyBody, interfaceC16567l);
    }

    public final void text2Music(Text2MusicBody text2MusicBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        text2MusicBody.getClass();
        interfaceC16567l.getClass();
        C2710k.f12397h.m11401a().m11306E(text2MusicBody, interfaceC16567l);
    }

    public final void translateWithBody(QueryBody<TranslateBody> queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11363r0(queryBody, iSimpleCallback);
    }

    public final void translateWithBodyOverseas(QueryBody<TranslateBody> queryBody, ISimpleCallback iSimpleCallback) {
        queryBody.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11378z0(queryBody, iSimpleCallback);
    }

    public final void writeAsrInternalByBytes(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2710k.f12397h.m11401a().m11326Q(bArr, z10);
    }

    public final void writeAsrInternalByBytesOverseas(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2710k.f12397h.m11401a().m11352l0(bArr, z10);
    }

    public final void writeRealTimeAsrByBytes(byte[] bArr, boolean z10) {
        bArr.getClass();
        C2710k.f12397h.m11401a().m11371v0(bArr, z10);
    }

    public final void writeSimultaneousInterpretationBytes(byte[] bArr, boolean z10) {
        bArr.getClass();
        if (C15526s.m79938b(this.isSingleLanguage, Boolean.TRUE)) {
            C2710k.f12397h.m11401a().m11307E0(bArr, z10);
        } else {
            C2710k.f12397h.m11401a().m11301B0(bArr, z10);
        }
    }

    @Keep
    public static final class Companion {
        private Companion() {
        }

        @Keep
        public final CtHelper get() {
            return C2582a.f12156a.m10949a();
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    private CtHelper() {
    }

    public static /* synthetic */ void startSimultaneousInterpretation$default(CtHelper ctHelper, C13295b c13295b, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16567l interfaceC16567l3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c13295b = null;
        }
        ctHelper.startSimultaneousInterpretation(c13295b, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
    }

    public final String startWithGPTInternal(GPTInternalBody gPTInternalBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        gPTInternalBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        return C2710k.f12397h.m11401a().m11341e(gPTInternalBody, null, interfaceC16567l, interfaceC16567l2);
    }

    public final String startWithGPTInternalOverseas(GPTInternalBody gPTInternalBody, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        gPTInternalBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        return C2710k.f12397h.m11401a().m11328S(gPTInternalBody, null, interfaceC16567l, interfaceC16567l2);
    }

    public final void aiStyle(ISimpleCallback iSimpleCallback) {
        iSimpleCallback.getClass();
        aiStyleOverseas(3, null, iSimpleCallback);
    }

    public final void startRealTimeAsr(InputStream inputStream, ISimpleCallback iSimpleCallback) {
        inputStream.getClass();
        iSimpleCallback.getClass();
        C2710k.f12397h.m11401a().m11315K(inputStream, new C2586e(iSimpleCallback));
    }

    private final void startSimultaneousInterpretation(C13295b c13295b, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16567l<? super String, C20221e0> interfaceC16567l3) {
        C2710k.f12397h.m11401a().m11313J(c13295b, interfaceC16567l, interfaceC16567l2, interfaceC16567l3);
    }
}
