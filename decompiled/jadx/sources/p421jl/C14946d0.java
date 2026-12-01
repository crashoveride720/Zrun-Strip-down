package p421jl;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.bean.WCAppRepEvent;
import com.qix.library.bean.WCDeviceMsgBean;
import com.qix.library.bean.WCDeviceReqEvent;
import com.qix.library.bean.WCVoiceStateBean;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.core.services.SliderVerificationReminderService;
import java.util.Deque;
import java.util.LinkedList;
import no.InterfaceC16567l;
import p585ql.C17719b;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p739xn.C20221e0;
import p789zl.C21275b0;
import p789zl.C21295i;

/* JADX INFO: renamed from: jl.d0 */
/* JADX INFO: loaded from: classes5.dex */
public class C14946d0 {

    /* JADX INFO: renamed from: o */
    public static volatile C14946d0 f81146o = null;

    /* JADX INFO: renamed from: p */
    public static volatile int f81147p = 0;

    /* JADX INFO: renamed from: q */
    public static volatile boolean f81148q = false;

    /* JADX INFO: renamed from: r */
    public static volatile boolean f81149r = false;

    /* JADX INFO: renamed from: s */
    public static volatile int f81150s;

    /* JADX INFO: renamed from: t */
    public static volatile int f81151t;

    /* JADX INFO: renamed from: u */
    public static volatile int f81152u;

    /* JADX INFO: renamed from: v */
    public static volatile int f81153v;

    /* JADX INFO: renamed from: g */
    public boolean f81160g;

    /* JADX INFO: renamed from: h */
    public boolean f81161h;

    /* JADX INFO: renamed from: i */
    public boolean f81162i;

    /* JADX INFO: renamed from: j */
    public long f81163j;

    /* JADX INFO: renamed from: k */
    public long f81164k;

    /* JADX INFO: renamed from: l */
    public long f81165l;

    /* JADX INFO: renamed from: m */
    public Runnable f81166m;

    /* JADX INFO: renamed from: a */
    public final C15020q2 f81154a = C15020q2.m77609Z0();

    /* JADX INFO: renamed from: b */
    public final C15025r2 f81155b = C15025r2.m77815c();

    /* JADX INFO: renamed from: c */
    public final C15066z3 f81156c = C15066z3.m77936p1();

    /* JADX INFO: renamed from: d */
    public final C14980i4 f81157d = C14980i4.m77502e();

    /* JADX INFO: renamed from: e */
    public final Handler f81158e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    public final Deque<a> f81159f = new LinkedList();

    /* JADX INFO: renamed from: n */
    public boolean f81167n = false;

    /* JADX INFO: renamed from: jl.d0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f81168a;

        /* JADX INFO: renamed from: b */
        public final String f81169b;

        /* JADX INFO: renamed from: c */
        public final long f81170c;

        public a(int i10, String str, long j10) {
            this.f81168a = i10;
            this.f81169b = str;
            this.f81170c = j10;
        }
    }

    /* JADX INFO: renamed from: A */
    public static boolean m77393A(int i10) {
        if (i10 == 0) {
            return C21295i.m99213b();
        }
        if (i10 == 1) {
            return C21295i.m99214c();
        }
        return true;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m77394B() {
        return f81149r;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m77395C() {
        return f81148q;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m77396D() {
        return C21295i.m99213b() && (f81147p & 1) != 0;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m77397E() {
        return C21295i.m99214c() && (f81147p & 2) != 0;
    }

    /* JADX INFO: renamed from: o */
    public static int m77410o() {
        return C21295i.m99214c() ? 2 : 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX INFO: renamed from: u */
    public static int m77411u(int i10) {
        boolean zM99213b = C21295i.m99213b();
        ?? r10 = zM99213b;
        if (C21295i.m99214c()) {
            r10 = (zM99213b ? 1 : 0) | 2;
        }
        return (i10 & r10) == true ? 1 : 0;
    }

    /* JADX INFO: renamed from: v */
    public static int m77412v() {
        return f81153v;
    }

    /* JADX INFO: renamed from: w */
    public static int m77413w() {
        return f81152u;
    }

    /* JADX INFO: renamed from: x */
    public static C14946d0 m77414x() {
        if (f81146o == null) {
            synchronized (C14946d0.class) {
                try {
                    if (f81146o == null) {
                        f81146o = new C14946d0();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f81146o;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m77415F(long j10, String str, boolean z10) {
        m77440e0(0, 2, j10, !z10 ? 1 : 0);
        this.f81155b.m77816a(str);
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m77416G(long j10, String str, boolean z10) {
        m77440e0(1, 2, j10, !z10 ? 1 : 0);
        this.f81157d.m77504b(str);
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m77417H(int i10, long j10, boolean z10) {
        m77440e0(i10, 0, j10, !z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m77418I(int i10, long j10, boolean z10) {
        m77440e0(i10, 0, j10, !z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m77419J(a aVar) {
        boolean zRemove;
        synchronized (this.f81159f) {
            zRemove = this.f81159f.remove(aVar);
        }
        if (zRemove) {
            C14997m.m77532b("WeChatMsgDispatcher", "pendVoiceSend: 等待 PCM 解码超时，回发送失败 contactId=" + aVar.f81169b);
            m77440e0(aVar.f81168a, 2, aVar.f81170c, 1);
        }
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ C20221e0 m77420K(String str) throws Throwable {
        m77432W(str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ void m77421L(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WeChatMsgDispatcher", "takeQRCode result empty");
        } else {
            this.f81154a.m77765m3(str);
        }
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m77422M(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WeChatMsgDispatcher", "whatsapp takeQRCode result empty");
        } else {
            this.f81156c.m78007Z2(str);
        }
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m77423N() {
        this.f81166m = null;
        C14997m.m77531a("WeChatMsgDispatcher", "startChatSdkNegotiation: no 0x70 0x0F within 5000ms (old firmware), init default mask=" + m77410o());
        m77453z(m77410o());
    }

    /* JADX INFO: renamed from: O */
    public final void m77424O(int i10) {
        m77445m();
        C17762r.a aVar = C17762r.f90892k1;
        f81148q = aVar.m86958a().m86935u2() == 1;
        f81149r = aVar.m86958a().m86824S1() == 1;
        C14997m.m77531a("WeChatMsgDispatcher", "onChatAssistantTypes: bitmask=" + i10 + ", voiceDownloadPlaybackSupported=" + f81148q + ", imageDownloadUploadSupported=" + f81149r);
        if (f81149r && (i10 & 1) != 0) {
            C14969h.m77474h(0);
        }
        if (i10 == 0) {
            i10 = m77410o();
        }
        m77453z(i10);
    }

    /* JADX INFO: renamed from: P */
    public void m77425P(WCDeviceReqEvent wCDeviceReqEvent) {
        if (wCDeviceReqEvent == null) {
            C14997m.m77534d("WeChatMsgDispatcher", "onDeviceRequest: event is null");
            return;
        }
        if (!C21295i.m99212a()) {
            C14997m.m77531a("WeChatMsgDispatcher", "onDeviceRequest: ignored, chat assistant disabled for flavor");
            return;
        }
        int eventType = wCDeviceReqEvent.getEventType();
        int chatAppType = wCDeviceReqEvent.getChatAppType();
        C14997m.m77531a("WeChatMsgDispatcher", "onDeviceRequest: eventType=" + eventType + ", chatAppType=" + chatAppType);
        if (eventType == 15) {
            m77424O(chatAppType);
            return;
        }
        if (eventType == 0) {
            if (C21295i.m99213b()) {
                m77431V(wCDeviceReqEvent, eventType);
                return;
            } else {
                m77433X(wCDeviceReqEvent, eventType);
                return;
            }
        }
        if (chatAppType != 0 && chatAppType != 1) {
            if ((f81147p & 2) != 0 && (f81147p & 1) == 0) {
                chatAppType = 1;
            } else if ((f81147p & 1) != 0 && (f81147p & 2) == 0) {
                chatAppType = 0;
            }
            C14997m.m77531a("WeChatMsgDispatcher", "onDeviceRequest: chatAppType normalized to " + chatAppType + " (mask=" + f81147p + ")");
        }
        if (m77393A(chatAppType)) {
            if (chatAppType == 1) {
                m77433X(wCDeviceReqEvent, eventType);
                return;
            } else {
                m77431V(wCDeviceReqEvent, eventType);
                return;
            }
        }
        C14997m.m77531a("WeChatMsgDispatcher", "onDeviceRequest: chatAppType=" + chatAppType + " not allowed for flavor, ignored");
    }

    /* JADX INFO: renamed from: Q */
    public void m77426Q(int i10, long j10, long j11, byte[] bArr) {
        if (C21295i.m99212a()) {
            C14992l.f81294a.m77515d(i10, j10, j11, bArr);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m77427R(int i10, int i11, int i12, int i13, int i14) {
        f81150s = i11;
        f81151t = i12;
        f81152u = i13;
        f81153v = i14;
        C14997m.m77533c("WeChatMsgDispatcher", "onImageInfoReply: 预置图片 " + i12 + WatchConstant.FAT_FS_ROOT + i11 + ", 分辨率=" + i13 + "x" + i14);
    }

    /* JADX INFO: renamed from: S */
    public void m77428S(int i10, String str, long j10, long j11, long j12, long j13, int i11) {
        if (C21295i.m99212a() && m77393A(i10)) {
            if (f81149r) {
                C14992l.f81294a.m77516e(i10, str, j10, j11, j12, j13, i11);
                return;
            }
            C14997m.m77534d("WeChatMsgDispatcher", "onImageSendRequest: 设备未声明图片能力，拒绝 imageId=" + j11);
            C14969h.m77472f(i10, false, 0L, 0L);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m77429T(WCDeviceMsgBean wCDeviceMsgBean) {
        if (C21295i.m99212a()) {
            if (wCDeviceMsgBean == null || wCDeviceMsgBean.getText() == null) {
                if (wCDeviceMsgBean == null || wCDeviceMsgBean.getSendType() != 1) {
                    C14997m.m77534d("WeChatMsgDispatcher", "onTextReply: msgBean or text is null");
                    return;
                } else {
                    C14997m.m77531a("WeChatMsgDispatcher", "onTextReply: 语音翻译页控制帧，忽略");
                    return;
                }
            }
            final int chatAppType = wCDeviceMsgBean.getChatAppType();
            if (!m77393A(chatAppType)) {
                C14997m.m77531a("WeChatMsgDispatcher", "onTextReply: chatAppType=" + chatAppType + " not allowed for flavor, ignored");
                return;
            }
            int sendType = wCDeviceMsgBean.getSendType();
            String contactId = wCDeviceMsgBean.getText().getContactId();
            String text = wCDeviceMsgBean.getText().getText();
            final long msgSerNum = wCDeviceMsgBean.getText().getMsgSerNum();
            C14997m.m77531a("WeChatMsgDispatcher", "onTextReply: chatAppType=" + chatAppType + ", sendType=" + sendType + ", contactId=" + contactId + ", text=" + text);
            if (sendType == 0) {
                if (chatAppType == 1) {
                    this.f81156c.m78057w2(contactId, text, msgSerNum);
                    this.f81156c.m78010a3(text, contactId, new C15020q2.e() { // from class: jl.u
                        @Override // p421jl.C15020q2.e
                        public final void onResult(boolean z10) {
                            this.f81516a.m77417H(chatAppType, msgSerNum, z10);
                        }
                    });
                } else {
                    this.f81154a.m77671E2(contactId, text, msgSerNum);
                    this.f81154a.m77768n3(text, contactId, new C15020q2.e() { // from class: jl.v
                        @Override // p421jl.C15020q2.e
                        public final void onResult(boolean z10) {
                            this.f81590a.m77418I(chatAppType, msgSerNum, z10);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m77430U(WCVoiceStateBean wCVoiceStateBean, int i10) {
        if (wCVoiceStateBean == null) {
            C14997m.m77534d("WeChatMsgDispatcher", "onVoiceState: stateBean is null");
            return;
        }
        if (C21295i.m99212a()) {
            if (!m77393A(i10)) {
                C14997m.m77531a("WeChatMsgDispatcher", "onVoiceState: chatAppType=" + i10 + " not allowed for flavor, ignored");
                return;
            }
            int type = wCVoiceStateBean.getType();
            int state = wCVoiceStateBean.getState();
            String contactId = wCVoiceStateBean.getContactId();
            long msgSerNum = wCVoiceStateBean.getMsgSerNum();
            C14997m.m77531a("WeChatMsgDispatcher", "onVoiceState: chatAppType=" + i10 + ", type=" + type + ", state=" + state + ", contactId=" + contactId);
            if (type != 0) {
                if (type == 1) {
                    m77452y(i10, state, contactId, msgSerNum);
                    return;
                }
                C14997m.m77534d("WeChatMsgDispatcher", "onVoiceState: unknown type=" + type);
                return;
            }
            C14997m.m77531a("WeChatMsgDispatcher", "onVoiceState: page state=" + state);
            if (state == 1) {
                m77439d0(System.currentTimeMillis());
            } else if (state == 0) {
                m77447p();
            }
            C15040u2.f81526e.m77836a().m77830k(state);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m77431V(WCDeviceReqEvent wCDeviceReqEvent, int i10) {
        switch (i10) {
            case 0:
                if (this.f81154a.m77752i1()) {
                    this.f81154a.m77751h3(true);
                    break;
                } else {
                    m77450s();
                    if (!this.f81154a.m77752i1() && !this.f81154a.m77755j1()) {
                        if (!this.f81154a.m77761l1()) {
                            C14997m.m77534d("WeChatMsgDispatcher", "onWeChatDeviceRequest: 未鉴权且非 2001，沉默不回授权状态");
                        } else {
                            this.f81154a.m77751h3(false);
                        }
                        break;
                    }
                }
                break;
            case 1:
                this.f81154a.m77710S2();
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.WECHAT);
                break;
            case 2:
                if (!this.f81154a.m77752i1()) {
                    C14997m.m77534d("WeChatMsgDispatcher", "onWeChatDeviceRequest: sdk not ready, defer QR request until init");
                    this.f81154a.m77728Z2(new Runnable() { // from class: jl.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f81600a.m77436a0();
                        }
                    });
                    m77450s();
                } else {
                    m77436a0();
                }
                break;
            case 3:
                C15020q2 c15020q2 = this.f81154a;
                c15020q2.m77771o3(c15020q2.m77729a1());
                break;
            case 4:
                C14997m.m77533c("WeChatMsgDispatcher", "onWeChatDeviceRequest: cancel login");
                this.f81154a.m77795v0();
                SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
                break;
            case 5:
                this.f81154a.m77762l2(new C15020q2.c() { // from class: jl.x
                    @Override // p421jl.C15020q2.c
                    public final void onResult(boolean z10) {
                        C14997m.m77533c("WeChatMsgDispatcher", "logout result: " + z10);
                    }
                });
                SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
                break;
            case 6:
                if (wCDeviceReqEvent.isPlaying()) {
                    this.f81154a.m77813z2(wCDeviceReqEvent.getUserId(), wCDeviceReqEvent.getMsgSerNum());
                }
                break;
            default:
                C14997m.m77534d("WeChatMsgDispatcher", "onWeChatDeviceRequest: unknown eventType=" + i10);
                break;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0068 */
    /* JADX INFO: renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77432W(String str) throws Throwable {
        a aVarPollFirst;
        synchronized (this.f81159f) {
            try {
                aVarPollFirst = this.f81159f.pollFirst();
            } catch (Throwable th2) {
                th = th2;
                while (true) {
                    throw th;
                }
            }
        }
        if (aVarPollFirst == null) {
            return;
        }
        String strM86410N = C17719b.f90458u.m86435a().m86410N();
        if (TextUtils.isEmpty(strM86410N)) {
            C14997m.m77532b("WeChatMsgDispatcher", "onWeChatVoicePcmReady: PCM 队列为空，回发送失败");
            m77440e0(aVarPollFirst.f81168a, 2, aVarPollFirst.f81170c, 1);
            return;
        }
        C14997m.m77531a("WeChatMsgDispatcher", "onWeChatVoicePcmReady: 执行挂起的语音发送, chatAppType=" + aVarPollFirst.f81168a + ", contactId=" + aVarPollFirst.f81169b);
        int i10 = aVarPollFirst.f81168a;
        String str2 = aVarPollFirst.f81169b;
        if (i10 == 1) {
            m77449r(str2, aVarPollFirst.f81170c, strM86410N);
        } else {
            m77448q(str2, aVarPollFirst.f81170c, strM86410N);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m77433X(WCDeviceReqEvent wCDeviceReqEvent, int i10) {
        switch (i10) {
            case 0:
                if (this.f81156c.m77964D1()) {
                    this.f81156c.m77995V2(true);
                    break;
                } else {
                    m77451t();
                    if (!this.f81156c.m77964D1() && !this.f81156c.m77966E1()) {
                        this.f81156c.m77995V2(false);
                        break;
                    }
                }
                break;
            case 1:
                this.f81156c.m77998W2();
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.WECHAT);
                break;
            case 2:
                m77437b0();
                break;
            case 3:
                C15066z3 c15066z3 = this.f81156c;
                c15066z3.m78012b3(c15066z3.m78050t1());
                break;
            case 4:
                C14997m.m77533c("WeChatMsgDispatcher", "onWhatsAppDeviceRequest: cancel login");
                this.f81156c.m78002Y0();
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
                break;
            case 5:
                this.f81156c.m78030i2(new C15066z3.e() { // from class: jl.y
                    @Override // p421jl.C15066z3.e
                    /* JADX INFO: renamed from: a */
                    public final void mo77844a(boolean z10) {
                        C14997m.m77533c("WeChatMsgDispatcher", "whatsapp logout result: " + z10);
                    }
                });
                C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
                break;
            case 6:
                if (wCDeviceReqEvent.isPlaying()) {
                    this.f81156c.m78053u2(wCDeviceReqEvent.getUserId(), wCDeviceReqEvent.getMsgSerNum());
                }
                break;
            default:
                C14997m.m77534d("WeChatMsgDispatcher", "onWhatsAppDeviceRequest: unknown eventType=" + i10);
                break;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m77434Y(int i10, String str, long j10) {
        final a aVar = new a(i10, str, j10);
        synchronized (this.f81159f) {
            this.f81159f.addLast(aVar);
        }
        m77435Z();
        this.f81158e.postDelayed(new Runnable() { // from class: jl.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f81619a.m77419J(aVar);
            }
        }, 10000L);
    }

    /* JADX INFO: renamed from: Z */
    public final void m77435Z() {
        if (this.f81167n) {
            return;
        }
        this.f81167n = true;
        C17719b.f90458u.m86435a().m86420Y(new InterfaceC16567l() { // from class: jl.s
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return this.f81500a.m77420K((String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    public final void m77436a0() {
        SliderVerificationReminderService.m67024j(MyApp.f69527f.m66896a());
        this.f81154a.m77794u3(new C15020q2.d() { // from class: jl.t
            @Override // p421jl.C15020q2.d
            /* JADX INFO: renamed from: a */
            public final void mo77511a(String str) {
                this.f81510a.m77421L(str);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final void m77437b0() {
        this.f81156c.m78016d2(new C15066z3.f() { // from class: jl.b0
            @Override // p421jl.C15066z3.f
            /* JADX INFO: renamed from: a */
            public final void mo77392a(String str) {
                this.f81127a.m77422M(str);
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public synchronized void m77438c0() {
        m77445m();
        f81147p = 0;
        f81148q = false;
        f81149r = false;
        f81150s = 0;
        f81151t = 0;
        f81152u = 0;
        f81153v = 0;
        C14992l.f81294a.m77517f();
        C17762r.f90892k1.m86958a().m86932t3();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m77439d0(long j10) {
        this.f81160g = false;
        this.f81161h = false;
        this.f81162i = false;
        this.f81163j = j10;
        this.f81164k = 0L;
        this.f81165l = 0L;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m77440e0(int i10, int i11, long j10, int i12) {
        try {
            C14969h.m77473g(i10, i11, j10, i12);
            C14997m.m77531a("WeChatMsgDispatcher", "sendAck: chatAppType=" + i10 + ", msgType=" + i11 + ", msgSerNum=" + j10 + ", stateCode=" + i12);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgDispatcher", "sendAck error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m77441f0(int i10, long j10, boolean z10) {
        m77440e0(i10, 3, j10, !z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m77442g0(String str, long j10) {
        String strM86410N = C17719b.f90458u.m86435a().m86410N();
        if (!TextUtils.isEmpty(strM86410N)) {
            m77448q(str, j10, strM86410N);
        } else {
            C14997m.m77531a("WeChatMsgDispatcher", "sendVoiceReply: pcm 未就绪，挂起等待解码完成");
            m77434Y(0, str, j10);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m77443h0(String str, long j10) throws Throwable {
        String strM86410N = C17719b.f90458u.m86435a().m86410N();
        if (!TextUtils.isEmpty(strM86410N)) {
            m77449r(str, j10, strM86410N);
        } else {
            C14997m.m77531a("WeChatMsgDispatcher", "sendWhatsAppVoiceReply: pcm 未就绪，挂起等待解码完成");
            m77434Y(1, str, j10);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m77444i0() {
        if (!C21295i.m99212a()) {
            C14997m.m77531a("WeChatMsgDispatcher", "startChatSdkNegotiation: skipped, chat assistant disabled for flavor");
            return;
        }
        m77445m();
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(15);
        C14969h.m77475i(wCAppRepEvent);
        C14997m.m77531a("WeChatMsgDispatcher", "startChatSdkNegotiation: 0x71 0x0F sent, wait 5000ms for 0x70 0x0F");
        Runnable runnable = new Runnable() { // from class: jl.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81138a.m77423N();
            }
        };
        this.f81166m = runnable;
        this.f81158e.postDelayed(runnable, 5000L);
    }

    /* JADX INFO: renamed from: m */
    public final void m77445m() {
        Runnable runnable = this.f81166m;
        if (runnable != null) {
            this.f81158e.removeCallbacks(runnable);
            this.f81166m = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m77446n() {
        synchronized (this.f81159f) {
            this.f81159f.clear();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m77447p() {
        if (!this.f81161h || this.f81162i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z10 = !TextUtils.isEmpty(C17719b.f90458u.m86435a().m86430v());
        StringBuilder sb2 = new StringBuilder("语音会话异常结束：页面已关闭但未收到发送确认帧(state=3)，疑似上行丢帧, recordStartSeen=");
        sb2.append(this.f81160g);
        sb2.append(", recordDurationMs=");
        sb2.append(this.f81160g ? this.f81165l - this.f81164k : -1L);
        sb2.append(", pageDurationMs=");
        sb2.append(jCurrentTimeMillis - this.f81163j);
        sb2.append(", pcmReady=");
        sb2.append(z10);
        C14997m.m77534d("WeChatMsgDispatcher", sb2.toString());
    }

    /* JADX INFO: renamed from: q */
    public final void m77448q(String str, final long j10, String str2) {
        int i10;
        final String strM77817b = this.f81155b.m77817b(str2);
        if (TextUtils.isEmpty(strM77817b)) {
            C14997m.m77532b("WeChatMsgDispatcher", "doSendWeChatVoice: silk encode failed");
            m77440e0(0, 2, j10, 1);
            return;
        }
        int iM77818d = this.f81155b.m77818d(str2, 16000, 1, 16);
        int iMax = Math.max(1, iM77818d / 1000);
        C14997m.m77531a("WeChatMsgDispatcher", "doSendWeChatVoice: durationMs=" + iM77818d + " -> echo " + iMax + "s");
        long[] jArrM77764m2 = this.f81154a.m77764m2();
        long j11 = jArrM77764m2[0];
        long j12 = jArrM77764m2[1];
        this.f81154a.m77674F2(str, iMax, j10, j11, j12);
        if (f81148q) {
            i10 = iM77818d;
            C15002n.f81319a.m77549n(str2, j12, 0, "wechat_echo", true);
        } else {
            i10 = iM77818d;
        }
        this.f81154a.m77774p3(strM77817b, i10, str, new C15020q2.e() { // from class: jl.r
            @Override // p421jl.C15020q2.e
            public final void onResult(boolean z10) {
                this.f81490a.m77415F(j10, strM77817b, z10);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public final void m77449r(String str, final long j10, String str2) throws Throwable {
        final String strM77506d = this.f81157d.m77506d(str2);
        if (TextUtils.isEmpty(strM77506d)) {
            C14997m.m77532b("WeChatMsgDispatcher", "doSendWhatsAppVoice: ogg encode failed");
            m77440e0(1, 2, j10, 1);
            return;
        }
        long jMax = Math.max(1L, Math.round(((double) this.f81155b.m77818d(str2, 16000, 1, 16)) / 1000.0d));
        long[] jArrM78038m2 = this.f81156c.m78038m2();
        long j11 = jArrM78038m2[0];
        long j12 = jArrM78038m2[1];
        this.f81156c.m78059x2(str, (int) jMax, j10, j11, j12);
        if (m77395C()) {
            C15002n.f81319a.m77549n(str2, j12, 1, "whatsapp_echo", true);
        }
        this.f81156c.m78014c3(strM77506d, jMax, str, new C15020q2.e() { // from class: jl.a0
            @Override // p421jl.C15020q2.e
            public final void onResult(boolean z10) {
                this.f81119a.m77416G(j10, strM77506d, z10);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m77450s() {
        if (this.f81154a.m77752i1()) {
            return;
        }
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        if (TextUtils.isEmpty(strM99174n)) {
            C14997m.m77532b("WeChatMsgDispatcher", "ensureWeChatInitialized: mac is empty");
            return;
        }
        C14997m.m77533c("WeChatMsgDispatcher", "ensureWeChatInitialized: init wechat sdk, mac=" + strM99174n);
        this.f81154a.m77749h1(strM99174n.replace(SystemInfoUtil.COLON, ""), "cc2f4eward4tqcxv2");
    }

    /* JADX INFO: renamed from: t */
    public final void m77451t() {
        if (this.f81156c.m77964D1()) {
            this.f81156c.m77998W2();
            return;
        }
        String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
        if (TextUtils.isEmpty(strM99174n)) {
            C14997m.m77532b("WeChatMsgDispatcher", "ensureWhatsAppInitialized: mac is empty");
            return;
        }
        StringBuilder sb2 = new StringBuilder("ensureWhatsAppInitialized: init whatsapp sdk, mac=");
        sb2.append(strM99174n);
        sb2.append(", env=");
        MyApp.C12341a c12341a = MyApp.f69527f;
        sb2.append(C15017q.m77575c(c12341a.m66896a()));
        C14997m.m77533c("WeChatMsgDispatcher", sb2.toString());
        this.f81156c.m78061z1(strM99174n.replace(SystemInfoUtil.COLON, ""), C15017q.m77573a(c12341a.m66896a()));
    }

    /* JADX INFO: renamed from: y */
    public final void m77452y(int i10, int i11, String str, long j10) throws Throwable {
        if (i11 == 0) {
            C14997m.m77531a("WeChatMsgDispatcher", "handleVoiceSegmentControl: end input");
            this.f81162i = true;
            C17719b.f90458u.m86435a().m86423n();
            m77446n();
            return;
        }
        if (i11 == 1) {
            C14997m.m77531a("WeChatMsgDispatcher", "handleVoiceSegmentControl: start record");
            this.f81160g = true;
            this.f81164k = System.currentTimeMillis();
            C17719b.f90458u.m86435a().m86414R(EnumC17729e0.WECHAT);
            return;
        }
        if (i11 == 2) {
            C14997m.m77531a("WeChatMsgDispatcher", "handleVoiceSegmentControl: end record, wait for pcm");
            this.f81161h = true;
            this.f81165l = System.currentTimeMillis();
            return;
        }
        if (i11 == 3) {
            this.f81162i = true;
            if (i10 == 1) {
                m77443h0(str, j10);
                return;
            } else {
                m77442g0(str, j10);
                return;
            }
        }
        if (i11 != 4) {
            C14997m.m77534d("WeChatMsgDispatcher", "handleVoiceSegmentControl: unknown state=" + i11);
        } else {
            C14997m.m77531a("WeChatMsgDispatcher", "handleVoiceSegmentControl: cancel send");
            this.f81162i = true;
            C17719b.f90458u.m86435a().m86423n();
            m77446n();
            m77440e0(i10, 2, j10, 1);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m77453z(int i10) {
        int iM77411u = m77411u(i10);
        f81147p = iM77411u;
        if ((iM77411u & 2) != 0) {
            m77451t();
            C17762r.f90892k1.m86958a().m86857a3();
        }
        if ((iM77411u & 1) != 0) {
            if (!C21295i.m99213b()) {
                C14997m.m77534d("WeChatMsgDispatcher", "wechat assistant disabled for this flavor, skip wechat sdk init");
            } else {
                m77450s();
                C17762r.f90892k1.m86958a().m86857a3();
            }
        }
    }
}
