package com.artillery.wechat.helper;

import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.model.DataStr;
import com.artillery.wechat.model.MessageType;
import com.artillery.wechat.model.ReceiveType;
import com.artillery.wechat.model.WxLocationInfo;
import com.artillery.wechat.model.WxMessage;
import com.artillery.wechat.model.WxRedPacketInfo;
import com.artillery.wechat.model.WxTransferInfo;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16590f0;
import np.C16601l;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20799o0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2810v0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final String m12456a(AbstractC16597j abstractC16597j, Set set) {
        String strM12455a;
        boolean z10 = abstractC16597j instanceof C16590f0;
        if (z10) {
            Iterator<T> it = ((C16590f0) abstractC16597j).entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    strM12455a = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                AbstractC16597j abstractC16597j2 = (AbstractC16597j) entry.getValue();
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                strM12455a = set.contains(lowerCase) ? m12455a(abstractC16597j2) : null;
            } while (strM12455a == null);
            if (strM12455a != null) {
                return strM12455a;
            }
        }
        if (z10) {
            Iterator<T> it2 = ((C16590f0) abstractC16597j).values().iterator();
            while (it2.hasNext()) {
                String strM12456a = m12456a((AbstractC16597j) it2.next(), set);
                if (strM12456a != null) {
                    return strM12456a;
                }
            }
        } else if (abstractC16597j instanceof C16583c) {
            Iterator it3 = ((Iterable) abstractC16597j).iterator();
            while (it3.hasNext()) {
                String strM12456a2 = m12456a((AbstractC16597j) it3.next(), set);
                if (strM12456a2 != null) {
                    return strM12456a2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final String m12458b(String str) {
        Object objM95611b;
        str.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
            objM95611b = C20233o.m95611b(abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        C16590f0 c16590f0 = (C16590f0) objM95611b;
        if (c16590f0 == null) {
            return null;
        }
        Iterator it = C20803r.m97728o("Message", "message", "msg").iterator();
        while (it.hasNext()) {
            String strM12455a = m12455a((AbstractC16597j) c16590f0.get((String) it.next()));
            if (strM12455a != null) {
                return strM12455a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2812w0 m12457b(WxMessage wxMessage, String str) {
        wxMessage.getClass();
        str.getClass();
        String str2 = wxMessage.voiceUrl;
        String string = str2 != null ? C19614g0.m93920m1(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!C19606c0.m93828U(string, BNWebViewClient.URL_HTTP_PREFIX, false, 2, null) && !C19606c0.m93828U(string, BNWebViewClient.URL_HTTPS_PREFIX, false, 2, null)) {
            C2814x0 c2814x0M12452a = m12452a(wxMessage, str);
            if (c2814x0M12452a != null) {
                return new InterfaceC2812w0.b(c2814x0M12452a);
            }
            return null;
        }
        return new InterfaceC2812w0.a(string);
    }

    /* JADX INFO: renamed from: a */
    public static final WxMessage m12453a(long j10, String str, String str2, String str3, boolean z10, String str4) {
        str.getClass();
        str3.getClass();
        int type = MessageType.Audio.INSTANCE.getType();
        return new WxMessage("发送了一条音频", Long.valueOf(j10), Integer.valueOf(ReceiveType.SDKSend.INSTANCE.getType()), Integer.valueOf(type), str, str2, Boolean.valueOf(z10), (DataStr) null, (Long) null, str, str3, (String) null, (String) null, "sdkVoice", (String) null, (Integer) null, (String) null, (String) null, (WxRedPacketInfo) null, (WxTransferInfo) null, (WxLocationInfo) null, (String) null, (String) null, (Long) null, str4, (String) null, (String) null, (String) null, 251648384, (C15509j) null);
    }

    /* JADX INFO: renamed from: a */
    public static final C2814x0 m12452a(WxMessage wxMessage, String str) {
        Object next;
        wxMessage.getClass();
        str.getClass();
        Long l10 = wxMessage.NewMsgId;
        String string = l10 != null ? l10.toString() : null;
        if (string == null) {
            string = "";
        }
        String str2 = wxMessage.MsgContent;
        String str3 = wxMessage.Xml;
        DataStr dataStr = wxMessage.Content;
        Iterator it = C20803r.m97728o(str2, str3, dataStr != null ? dataStr.getString() : null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str4 = (String) next;
            if (str4 != null && !C19614g0.m93923o0(str4)) {
                break;
            }
        }
        String str5 = (String) next;
        String string2 = str5 != null ? C19614g0.m93920m1(str5).toString() : null;
        String str6 = string2 != null ? string2 : "";
        if (string.length() == 0 || C19614g0.m93923o0(str) || str6.length() == 0) {
            return null;
        }
        return new C2814x0(string, C19614g0.m93920m1(str).toString(), str6);
    }

    /* JADX INFO: renamed from: a */
    public static final C2808u0 m12451a(String str) {
        Object objM95611b;
        str.getClass();
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(SerializationExtsKt.getDefaultJson().m83168f(str));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        AbstractC16597j abstractC16597j = (AbstractC16597j) objM95611b;
        if (abstractC16597j == null) {
            return null;
        }
        String strM12456a = m12456a(abstractC16597j, C20799o0.m97711f("buffer", "base64"));
        String strM12456a2 = m12456a(abstractC16597j, C20799o0.m97711f("fileurl", "voiceurl", "url"));
        String strM12456a3 = m12456a(abstractC16597j, C20799o0.m97711f("filename", "name"));
        if ((strM12456a == null || C19614g0.m93923o0(strM12456a)) && (strM12456a2 == null || C19614g0.m93923o0(strM12456a2))) {
            return null;
        }
        return new C2808u0(strM12456a, strM12456a2, strM12456a3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WxMessage m12454a(long j10, String str, String str2, String str3, boolean z10, String str4, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        return m12453a(j10, str, str2, str3, z10, str4);
    }

    /* JADX INFO: renamed from: a */
    public static final String m12455a(AbstractC16597j abstractC16597j) {
        String strM83234g;
        AbstractC16596i0 abstractC16596i0 = abstractC16597j instanceof AbstractC16596i0 ? (AbstractC16596i0) abstractC16597j : null;
        if (abstractC16596i0 == null || (strM83234g = C16601l.m83234g(abstractC16596i0)) == null || C19614g0.m93923o0(strM83234g)) {
            return null;
        }
        return strM83234g;
    }
}
