package com.artillery.wechat;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.Keep;
import com.artillery.wechat.WeChatHelper;
import com.artillery.wechat.helper.AbstractC2799q;
import com.artillery.wechat.helper.C2767a;
import com.artillery.wechat.helper.C2773d;
import com.artillery.wechat.helper.C2805t;
import com.artillery.wechat.helper.C2811w;
import com.artillery.wechat.helper.C2816y0;
import com.artillery.wechat.model.AudioFile2TextBody;
import com.artillery.wechat.model.AudioJson2TextBody;
import com.artillery.wechat.model.ChatRoomInfoDetailBody;
import com.artillery.wechat.model.ContractDetailBody;
import com.artillery.wechat.model.DownloadImageCDNBody;
import com.artillery.wechat.model.DownloadVideoBody;
import com.artillery.wechat.model.DownloadVoiceBody;
import com.artillery.wechat.model.ErrorCode;
import com.artillery.wechat.model.InitBody;
import com.artillery.wechat.model.MessageBody;
import com.artillery.wechat.model.MessageImageBody;
import com.artillery.wechat.model.MessageVoiceBody;
import com.artillery.wechat.model.SliderVerificationListener;
import com.artillery.wechat.model.SliderVerificationState;
import com.artillery.wechat.model.WxAccountState;
import com.artillery.wechat.model.WxAccountStatus;
import com.artillery.wechat.model.WxImageMessage;
import com.artillery.wechat.model.WxLoginRecord;
import com.artillery.wechat.model.WxMessage;
import com.artillery.wechat.model.WxVoiceMessage;
import com.artillery.wechat.verification.C2872d;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2041k0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class WeChatHelper {
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC20227i<WeChatHelper> instance$delegate = C20228j.m95603a(new InterfaceC16556a() { // from class: f8.l
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return WeChatHelper.m11719b();
        }
    });
    private String macOfInit;

    /* JADX INFO: renamed from: com.artillery.wechat.WeChatHelper$a */
    public static final class C2727a {

        /* JADX INFO: renamed from: a */
        public static final C2727a f12976a = new C2727a();

        /* JADX INFO: renamed from: b */
        public static final WeChatHelper f12977b = new WeChatHelper(null);

        /* JADX INFO: renamed from: a */
        public final WeChatHelper m11736a() {
            return f12977b;
        }
    }

    public /* synthetic */ WeChatHelper(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m11718a(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static WeChatHelper m11719b() {
        return C2727a.f12976a.m11736a();
    }

    /* JADX INFO: renamed from: c */
    public static C20221e0 m11720c(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public static C20221e0 m11721d(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void downloadAudioByMsg$default(WeChatHelper weChatHelper, WxMessage wxMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.f
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11729l((Throwable) obj2);
                }
            };
        }
        weChatHelper.downloadAudioByMsg(wxMessage, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void downloadImageByCDN$default(WeChatHelper weChatHelper, DownloadImageCDNBody downloadImageCDNBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.a
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11725h((Throwable) obj2);
                }
            };
        }
        weChatHelper.downloadImageByCDN(downloadImageCDNBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void downloadVideo$default(WeChatHelper weChatHelper, DownloadVideoBody downloadVideoBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.g
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11731n((Throwable) obj2);
                }
            };
        }
        weChatHelper.downloadVideo(downloadVideoBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void downloadVoice$default(WeChatHelper weChatHelper, DownloadVoiceBody downloadVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.e
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11732o((Throwable) obj2);
                }
            };
        }
        weChatHelper.downloadVoice(downloadVoiceBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: e */
    public static C20221e0 m11722e(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WeChatHelper exportLogs$default(WeChatHelper weChatHelper, Context context, String str, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "导出微信 SDK 日志";
        }
        if ((i10 & 4) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.m
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11722e((Throwable) obj2);
                }
            };
        }
        if ((i10 & 8) != 0) {
            interfaceC16567l2 = new InterfaceC16567l() { // from class: f8.n
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11724g((Uri) obj2);
                }
            };
        }
        return weChatHelper.exportLogs(context, str, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: f */
    public static C20221e0 m11723f(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fetchContactsList$default(WeChatHelper weChatHelper, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.b
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11734q((Throwable) obj2);
                }
            };
        }
        weChatHelper.fetchContactsList(interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: g */
    public static C20221e0 m11724g(Uri uri) {
        uri.getClass();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getPersonalQrCode$default(WeChatHelper weChatHelper, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.c
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11720c((Throwable) obj2);
                }
            };
        }
        weChatHelper.getPersonalQrCode(interfaceC16567l, interfaceC16567l2);
    }

    /* JADX INFO: renamed from: h */
    public static C20221e0 m11725h(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: i */
    public static C20221e0 m11726i(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    private final void initCoreByService(InitBody initBody, InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p, InterfaceC16556a<C20221e0> interfaceC16556a) {
        C2744b.f13014j.m11828a().m11800a(initBody, interfaceC16571p, interfaceC16556a);
    }

    /* JADX INFO: renamed from: j */
    public static C20221e0 m11727j(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k */
    public static C20221e0 m11728k(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static C20221e0 m11729l(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: m */
    public static C20221e0 m11730m(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n */
    public static C20221e0 m11731n(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: o */
    public static C20221e0 m11732o(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: p */
    public static C20221e0 m11733p(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: q */
    public static C20221e0 m11734q(Throwable th2) {
        th2.getClass();
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryChatRoomInfoDetail$default(WeChatHelper weChatHelper, ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.o
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11728k((Throwable) obj2);
                }
            };
        }
        weChatHelper.queryChatRoomInfoDetail(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryChatRoomMemberDetail$default(WeChatHelper weChatHelper, ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.d
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11733p((Throwable) obj2);
                }
            };
        }
        weChatHelper.queryChatRoomMemberDetail(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    private final void queryContractDetail(ContractDetailBody contractDetailBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        C2744b.f13014j.m11828a().m11796a(contractDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryContractDetail$default(WeChatHelper weChatHelper, ContractDetailBody contractDetailBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.k
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11726i((Throwable) obj2);
                }
            };
        }
        weChatHelper.queryContractDetail(contractDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendImage$default(WeChatHelper weChatHelper, MessageImageBody messageImageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.h
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11723f((Throwable) obj2);
                }
            };
        }
        weChatHelper.sendImage(messageImageBody, (InterfaceC16567l<? super Throwable, C20221e0>) interfaceC16567l, (InterfaceC16567l<? super String, C20221e0>) interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessage$default(WeChatHelper weChatHelper, MessageBody messageBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.p
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11721d((Throwable) obj2);
                }
            };
        }
        weChatHelper.sendMessage(messageBody, interfaceC16567l, interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendVoice$default(WeChatHelper weChatHelper, MessageVoiceBody messageVoiceBody, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.i
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11730m((Throwable) obj2);
                }
            };
        }
        weChatHelper.sendVoice(messageVoiceBody, (InterfaceC16567l<? super Throwable, C20221e0>) interfaceC16567l, (InterfaceC16567l<? super String, C20221e0>) interfaceC16567l2);
    }

    private final void takeQRCodeByService(InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2, String str) {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            if (C2773d.f13165r.m12168a().m12157j()) {
                interfaceC16567l3.invoke(Integer.valueOf(ErrorCode.ERROR_CODE_LOGOUT_IN_PROGRESS));
                return;
            }
            if (((WxAccountState) c2767a.m12001e().getValue()).getStatus() != WxAccountStatus.ONLINE) {
                C2744b.a aVar = C2744b.f13014j;
                aVar.m11828a().m11815b(str);
                aVar.m11828a().m11810a(interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2);
                C20221e0 c20221e0 = C20221e0.f100007a;
                return;
            }
            if (str == null || (!C19614g0.m93923o0(str) && C15526s.m79938b(C19614g0.m93920m1(str).toString(), AbstractC2799q.m12396j()))) {
                interfaceC16556a.invoke();
            } else {
                interfaceC16567l3.invoke(Integer.valueOf(ErrorCode.ERROR_CODE_ALREADY_LOGGED_IN));
            }
        }
    }

    public static /* synthetic */ void takeQRCodeByService$default(WeChatHelper weChatHelper, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, InterfaceC16556a interfaceC16556a, InterfaceC16567l interfaceC16567l3, InterfaceC16556a interfaceC16556a2, String str, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str = null;
        }
        weChatHelper.takeQRCodeByService(interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, str);
    }

    @Keep
    public final InterfaceC2041k0<WxAccountState> accountState() {
        C2767a c2767a = C2767a.f13136a;
        c2767a.m12005i();
        return c2767a.m12001e();
    }

    public final WeChatHelper addMessageChangeListener(InterfaceC16567l<? super List<WxMessage>, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2744b.f13014j.m11828a().m11808a(interfaceC16567l);
        return this;
    }

    public final WeChatHelper addNeedLogin(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        C2744b.f13014j.m11828a().m11807a(interfaceC16556a);
        return this;
    }

    @Keep
    public final WeChatHelper addSliderVerificationListener(SliderVerificationListener sliderVerificationListener) {
        sliderVerificationListener.getClass();
        C2872d.f13555a.m12592a(sliderVerificationListener);
        return this;
    }

    @Keep
    public final void clearCachedUserInfo() {
        C2744b.f13014j.m11828a().m11819c();
    }

    @Keep
    public final WxAccountState currentAccountState() {
        C2767a c2767a = C2767a.f13136a;
        c2767a.m12005i();
        return (WxAccountState) c2767a.m12001e().getValue();
    }

    @Keep
    public final SliderVerificationState currentSliderVerificationState() {
        return C2872d.f13555a.m12601d();
    }

    @Keep
    public final void downloadAudioByMsg(WxMessage wxMessage, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        wxMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11805a(wxMessage, interfaceC16567l, interfaceC16567l2);
    }

    public final void downloadImageByCDN(DownloadImageCDNBody downloadImageCDNBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        downloadImageCDNBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11797a(downloadImageCDNBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void downloadVideo(DownloadVideoBody downloadVideoBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        downloadVideoBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11798a(downloadVideoBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void downloadVoice(DownloadVoiceBody downloadVoiceBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        downloadVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11799a(downloadVoiceBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void exitAccountByWeChat(InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11809a(interfaceC16567l, interfaceC16567l2);
    }

    @Keep
    public final WeChatHelper exportLogs(Context context, String str, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        context.getClass();
        str.getClass();
        interfaceC16567l.getClass();
        return exportLogs$default(this, context, str, interfaceC16567l, null, 8, null);
    }

    public final void fetchContactsList(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11818b(interfaceC16567l, interfaceC16567l2);
    }

    @Keep
    public final void getPersonalQrCode(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11821c(interfaceC16567l, interfaceC16567l2);
    }

    public final void initCore(InitBody initBody, InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p, InterfaceC16556a<C20221e0> interfaceC16556a) {
        initBody.getClass();
        interfaceC16571p.getClass();
        interfaceC16556a.getClass();
        initCoreByService(initBody, interfaceC16571p, interfaceC16556a);
    }

    @Keep
    public final List<WxLoginRecord> loggedInUsers() {
        return C2744b.f13014j.m11828a().m11826h();
    }

    public final void queryAudio2Text(AudioJson2TextBody audioJson2TextBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        audioJson2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11794a(audioJson2TextBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void queryAudio2TextOverseas(AudioFile2TextBody audioFile2TextBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        audioFile2TextBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11793a(audioFile2TextBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void queryChatRoomInfoDetail(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11795a(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void queryChatRoomMemberDetail(ChatRoomInfoDetailBody chatRoomInfoDetailBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        chatRoomInfoDetailBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11814b(chatRoomInfoDetailBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void release() {
        C2744b.f13014j.m11828a().m11827i();
    }

    public final WeChatHelper removeMessageChangeListener(InterfaceC16567l<? super List<WxMessage>, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C2744b.f13014j.m11828a().m11817b(interfaceC16567l);
        return this;
    }

    public final WeChatHelper removeNeedLogin(InterfaceC16556a<C20221e0> interfaceC16556a) {
        interfaceC16556a.getClass();
        C2744b.f13014j.m11828a().m11816b(interfaceC16556a);
        return this;
    }

    @Keep
    public final WeChatHelper removeSliderVerificationListener(SliderVerificationListener sliderVerificationListener) {
        sliderVerificationListener.getClass();
        C2872d.f13555a.m12599c(sliderVerificationListener);
        return this;
    }

    @Keep
    public final void resumePendingLogin() {
        C2811w.m12466a(C2811w.f13482a, false, 1, null);
    }

    public final void sendImage(MessageImageBody messageImageBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        messageImageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11802a(messageImageBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void sendMessage(MessageBody messageBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        messageBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11801a(messageBody, interfaceC16567l, interfaceC16567l2);
    }

    public final void sendVoice(MessageVoiceBody messageVoiceBody, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        messageVoiceBody.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11803a(messageVoiceBody, interfaceC16567l, interfaceC16567l2);
    }

    @Keep
    public final WeChatHelper setAutoSliding(boolean z10) {
        C2872d.f13555a.m12596a(z10);
        return this;
    }

    public final WeChatHelper setEnvironment(boolean z10) {
        C2744b.f13014j.m11828a().m11811a(z10);
        return this;
    }

    @Keep
    public final boolean showPendingSliderVerification(Activity activity) {
        activity.getClass();
        return C2872d.f13555a.m12597a(activity);
    }

    public final void takeQRCode(InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a.getClass();
        interfaceC16567l3.getClass();
        interfaceC16556a2.getClass();
        takeQRCodeByService$default(this, interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, null, 32, null);
    }

    public final void takeWhatAppQR(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16556a<C20221e0> interfaceC16556a3) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16567l.getClass();
        interfaceC16556a3.getClass();
        C2816y0.f13532c.m12546a().m12543a(interfaceC16556a, interfaceC16556a2, interfaceC16567l, interfaceC16556a3);
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final WeChatHelper m11735a() {
            return (WeChatHelper) WeChatHelper.instance$delegate.getValue();
        }

        @Keep
        public final WeChatHelper get() {
            return m11735a();
        }

        public Companion() {
        }
    }

    private WeChatHelper() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendImage$default(WeChatHelper weChatHelper, WxImageMessage wxImageMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.j
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11727j((Throwable) obj2);
                }
            };
        }
        weChatHelper.sendImage(wxImageMessage, (InterfaceC16567l<? super Throwable, C20221e0>) interfaceC16567l, (InterfaceC16567l<? super String, C20221e0>) interfaceC16567l2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendVoice$default(WeChatHelper weChatHelper, WxVoiceMessage wxVoiceMessage, InterfaceC16567l interfaceC16567l, InterfaceC16567l interfaceC16567l2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: f8.q
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return WeChatHelper.m11718a((Throwable) obj2);
                }
            };
        }
        weChatHelper.sendVoice(wxVoiceMessage, (InterfaceC16567l<? super Throwable, C20221e0>) interfaceC16567l, (InterfaceC16567l<? super String, C20221e0>) interfaceC16567l2);
    }

    @Keep
    public final void sendImage(WxImageMessage wxImageMessage, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        wxImageMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11804a(wxImageMessage, interfaceC16567l, interfaceC16567l2);
    }

    @Keep
    public final void sendVoice(WxVoiceMessage wxVoiceMessage, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2) {
        wxVoiceMessage.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2744b.f13014j.m11828a().m11806a(wxVoiceMessage, interfaceC16567l, interfaceC16567l2);
    }

    @Keep
    public final WeChatHelper exportLogs(Context context, String str) {
        context.getClass();
        str.getClass();
        return exportLogs$default(this, context, str, null, null, 12, null);
    }

    @Keep
    public final WeChatHelper exportLogs(Context context) {
        context.getClass();
        return exportLogs$default(this, context, null, null, null, 14, null);
    }

    @Keep
    public final WeChatHelper exportLogs(Context context, String str, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16567l<? super Uri, C20221e0> interfaceC16567l2) {
        context.getClass();
        str.getClass();
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        C2805t.f13469a.m12428a(context, str, interfaceC16567l, interfaceC16567l2);
        return this;
    }

    @Keep
    public final void takeQRCode(String str, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC16567l<? super String, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16567l<? super Integer, C20221e0> interfaceC16567l3, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        interfaceC16556a.getClass();
        interfaceC16567l3.getClass();
        interfaceC16556a2.getClass();
        takeQRCodeByService(interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16567l3, interfaceC16556a2, str);
    }
}
