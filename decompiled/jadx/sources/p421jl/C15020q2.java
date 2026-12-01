package p421jl;

import android.app.Activity;
import android.app.Application;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.artillery.wechat.WeChatHelper;
import com.artillery.wechat.model.ChatRoomInfoDetailBody;
import com.artillery.wechat.model.ContractDetailBody;
import com.artillery.wechat.model.DataStr;
import com.artillery.wechat.model.DownloadImageCDNBody;
import com.artillery.wechat.model.InitBody;
import com.artillery.wechat.model.MessageBody;
import com.artillery.wechat.model.ResultKt;
import com.artillery.wechat.model.WxImageMessage;
import com.artillery.wechat.model.WxLoginRecord;
import com.artillery.wechat.model.WxMessage;
import com.artillery.wechat.model.WxRedPacketInfo;
import com.artillery.wechat.model.WxTransferInfo;
import com.artillery.wechat.model.WxVoiceMessage;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.bean.WCAppRepEvent;
import com.qix.library.bean.WCAppSendMsgBean;
import com.qix.library.bean.WeChatMsgType;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import com.zijun.zrun.core.services.SliderVerificationReminderService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nl.C16506e0;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import p442kl.C15424a;
import p442kl.C15425b;
import p739xn.C20221e0;
import p789zl.C21275b0;
import p789zl.C21295i;

/* JADX INFO: renamed from: jl.q2 */
/* JADX INFO: loaded from: classes5.dex */
public class C15020q2 {

    /* JADX INFO: renamed from: g0 */
    public static volatile C15020q2 f81427g0;

    /* JADX INFO: renamed from: h0 */
    public static final long[] f81428h0 = {5000, BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS, 30000};

    /* JADX INFO: renamed from: A */
    public Runnable f81429A;

    /* JADX INFO: renamed from: D */
    public d f81432D;

    /* JADX INFO: renamed from: H */
    public long f81436H;

    /* JADX INFO: renamed from: J */
    public Runnable f81438J;

    /* JADX INFO: renamed from: K */
    public Runnable f81439K;

    /* JADX INFO: renamed from: N */
    public ConnectivityManager f81442N;

    /* JADX INFO: renamed from: O */
    public ConnectivityManager.NetworkCallback f81443O;

    /* JADX INFO: renamed from: W */
    public Runnable f81451W;

    /* JADX INFO: renamed from: X */
    public Runnable f81452X;

    /* JADX INFO: renamed from: Z */
    public Runnable f81454Z;

    /* JADX INFO: renamed from: b0 */
    public Runnable f81458b0;

    /* JADX INFO: renamed from: h */
    public MediaPlayer f81468h;

    /* JADX INFO: renamed from: r */
    public ExecutorService f81478r;

    /* JADX INFO: renamed from: a */
    public volatile String f81455a = "";

    /* JADX INFO: renamed from: b */
    public volatile long f81457b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f81459c = false;

    /* JADX INFO: renamed from: d */
    public boolean f81461d = false;

    /* JADX INFO: renamed from: e */
    public boolean f81463e = false;

    /* JADX INFO: renamed from: f */
    public boolean f81465f = false;

    /* JADX INFO: renamed from: g */
    public String f81467g = "";

    /* JADX INFO: renamed from: i */
    public final Map<String, String> f81469i = new HashMap();

    /* JADX INFO: renamed from: j */
    public final Map<String, String> f81470j = new HashMap();

    /* JADX INFO: renamed from: k */
    public final Set<String> f81471k = new HashSet();

    /* JADX INFO: renamed from: l */
    public final Map<String, List<Runnable>> f81472l = new HashMap();

    /* JADX INFO: renamed from: m */
    public final Map<String, Runnable> f81473m = new HashMap();

    /* JADX INFO: renamed from: n */
    public final Handler f81474n = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: o */
    public final Set<String> f81475o = new HashSet();

    /* JADX INFO: renamed from: p */
    public final Map<String, Runnable> f81476p = new HashMap();

    /* JADX INFO: renamed from: q */
    public final Map<String, Long> f81477q = new ConcurrentHashMap();

    /* JADX INFO: renamed from: s */
    public final Object f81479s = new Object();

    /* JADX INFO: renamed from: t */
    public long f81480t = 0;

    /* JADX INFO: renamed from: u */
    public String f81481u = "";

    /* JADX INFO: renamed from: v */
    public boolean f81482v = false;

    /* JADX INFO: renamed from: w */
    public boolean f81483w = false;

    /* JADX INFO: renamed from: x */
    public boolean f81484x = false;

    /* JADX INFO: renamed from: y */
    public boolean f81485y = false;

    /* JADX INFO: renamed from: z */
    public boolean f81486z = false;

    /* JADX INFO: renamed from: B */
    public long f81430B = 0;

    /* JADX INFO: renamed from: C */
    public volatile boolean f81431C = false;

    /* JADX INFO: renamed from: E */
    public volatile boolean f81433E = false;

    /* JADX INFO: renamed from: F */
    public final Handler f81434F = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: G */
    public volatile int f81435G = 0;

    /* JADX INFO: renamed from: I */
    public final Handler f81437I = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: L */
    public int f81440L = 0;

    /* JADX INFO: renamed from: M */
    public boolean f81441M = false;

    /* JADX INFO: renamed from: P */
    public long f81444P = 0;

    /* JADX INFO: renamed from: Q */
    public int f81445Q = 0;

    /* JADX INFO: renamed from: R */
    public boolean f81446R = false;

    /* JADX INFO: renamed from: S */
    public int f81447S = 0;

    /* JADX INFO: renamed from: T */
    public int f81448T = 0;

    /* JADX INFO: renamed from: U */
    public String f81449U = "";

    /* JADX INFO: renamed from: V */
    public String f81450V = "";

    /* JADX INFO: renamed from: Y */
    public volatile boolean f81453Y = false;

    /* JADX INFO: renamed from: a0 */
    public int f81456a0 = 0;

    /* JADX INFO: renamed from: c0 */
    public final C15025r2 f81460c0 = C15025r2.m77815c();

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC16556a<C20221e0> f81462d0 = new InterfaceC16556a() { // from class: jl.w1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return this.f81602a.m77667D1();
        }
    };

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC16567l<List<WxMessage>, C20221e0> f81464e0 = new InterfaceC16567l() { // from class: jl.h2
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return this.f81222a.m77663C1((List) obj);
        }
    };

    /* JADX INFO: renamed from: f0 */
    public volatile boolean f81466f0 = false;

    /* JADX INFO: renamed from: jl.q2$a */
    public class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (networkCapabilities.hasCapability(16)) {
                C15020q2.this.m77781r2();
            }
        }
    }

    /* JADX INFO: renamed from: jl.q2$b */
    public class b implements Application.ActivityLifecycleCallbacks {
        public b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C15020q2 c15020q2 = C15020q2.this;
            int i10 = c15020q2.f81447S + 1;
            c15020q2.f81447S = i10;
            if (i10 == 1) {
                C15020q2.this.m77773p2();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (C15020q2.this.f81447S > 0) {
                C15020q2.this.f81447S--;
            }
        }
    }

    /* JADX INFO: renamed from: jl.q2$c */
    public interface c {
        void onResult(boolean z10);
    }

    /* JADX INFO: renamed from: jl.q2$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo77511a(String str);
    }

    /* JADX INFO: renamed from: jl.q2$e */
    public interface e {
        void onResult(boolean z10);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m77578A() {
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ C20221e0 m77582E(long j10, int i10, String str) {
        C14997m.m77533c("WeChatMsgHelper", "sendImageFromWatch success: msgSerNum=" + j10 + ", result=" + m77624g1(str, 200));
        C14946d0.m77414x().m77441f0(i10, j10, true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ C20221e0 m77587J(WxMessage wxMessage, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "downloadAndPushVoiceFile: download fail msgSeq=" + wxMessage.MsgSeq + ", err=" + th2.getMessage());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M2 */
    public static int m77591M2(JsonObject jsonObject) {
        String[] strArr = {"MemberCount", "memberCount", "MemberNum", "memberNum", "ChatRoomMemberCount"};
        for (int i10 = 0; i10 < 5; i10++) {
            JsonElement jsonElement = jsonObject.get(strArr[i10]);
            if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                try {
                    return jsonElement.getAsInt();
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        String[] strArr2 = {"ChatRoomMember", "Members", "members", "MemberList", "memberList"};
        for (int i11 = 0; i11 < 5; i11++) {
            JsonElement jsonElement2 = jsonObject.get(strArr2[i11]);
            if (jsonElement2 != null && jsonElement2.isJsonArray()) {
                return jsonElement2.getAsJsonArray().size();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: N2 */
    public static String m77593N2(JsonElement jsonElement) {
        JsonElement jsonElement2;
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonPrimitive()) {
            String asString = jsonElement.getAsString();
            if (TextUtils.isEmpty(asString)) {
                return null;
            }
            return asString;
        }
        if (!jsonElement.isJsonObject() || (jsonElement2 = jsonElement.getAsJsonObject().get("string")) == null || !jsonElement2.isJsonPrimitive() || jsonElement2.getAsString().isEmpty()) {
            return null;
        }
        return jsonElement2.getAsString();
    }

    /* JADX INFO: renamed from: R0 */
    public static String m77598R0(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = Pattern.compile(str2 + "=\"([^\"]*)\"").matcher(str);
        return matcher.find() ? matcher.group(1) : "";
    }

    /* JADX INFO: renamed from: W0 */
    public static String m77604W0(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ C20221e0 m77605X(e eVar, String str) {
        C14997m.m77533c("WeChatMsgHelper", "sendVoice success: " + str);
        if (eVar != null) {
            eVar.onResult(true);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X0 */
    public static String m77606X0(JsonObject jsonObject, String... strArr) {
        for (String str : strArr) {
            if (jsonObject.has(str) && !jsonObject.get(str).isJsonNull()) {
                String asString = jsonObject.get(str).getAsString();
                if (!TextUtils.isEmpty(asString)) {
                    return asString;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ C20221e0 m77607Y(Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "fetchContactsList error: " + th2.getMessage());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static C15020q2 m77609Z0() {
        if (f81427g0 == null) {
            synchronized (C15020q2.class) {
                try {
                    if (f81427g0 == null) {
                        f81427g0 = new C15020q2();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f81427g0;
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ void m77613b0(String str, long j10, long j11, int i10, long j12, String str2) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(0);
        WeChatMsgType weChatMsgType = WeChatMsgType.VOICE;
        wCAppSendMsgBean.setMsgType(weChatMsgType);
        wCAppSendMsgBean.setContactId(str);
        wCAppSendMsgBean.setContact(str2);
        wCAppSendMsgBean.setMsgSerNum(j10);
        wCAppSendMsgBean.setTime(j11);
        wCAppSendMsgBean.setMsgContent("");
        wCAppSendMsgBean.setVoiceDuration(i10);
        C14969h.m77477k(wCAppSendMsgBean, weChatMsgType.getValue() + 16, j12);
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ void m77621f0(String str, long j10, String str2, String str3) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(0);
        WeChatMsgType weChatMsgType = WeChatMsgType.TEXT;
        wCAppSendMsgBean.setMsgType(weChatMsgType);
        wCAppSendMsgBean.setContactId(str);
        wCAppSendMsgBean.setContact(str3);
        wCAppSendMsgBean.setMsgSerNum(j10);
        wCAppSendMsgBean.setTime(System.currentTimeMillis() / 1000);
        if (C15012p.m77572b(str2)) {
            str2 = MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_sticker);
        }
        wCAppSendMsgBean.setMsgContent(str2);
        C14969h.m77476j(wCAppSendMsgBean, weChatMsgType.getValue() + 16);
    }

    /* JADX INFO: renamed from: g0 */
    public static /* synthetic */ C20221e0 m77623g0(e eVar, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "sendVoice error: " + th2.getMessage());
        if (eVar != null) {
            eVar.onResult(false);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g1 */
    public static String m77624g1(String str, int i10) {
        if (str == null) {
            return "null";
        }
        return str.length() <= i10 ? str : str.substring(0, i10).concat("...");
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ C20221e0 m77628i0(e eVar, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "sendText error: " + th2.getMessage());
        if (eVar != null) {
            eVar.onResult(false);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ List m77633l(String str) {
        return new ArrayList();
    }

    /* JADX INFO: renamed from: m1 */
    public static boolean m77637m1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("<msg") || str.contains("<img");
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ C20221e0 m77653z(e eVar, String str) {
        C14997m.m77533c("WeChatMsgHelper", "sendText success: " + str);
        if (eVar != null) {
            eVar.onResult(true);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m77654A0(WxMessage wxMessage) {
        if (TextUtils.isEmpty(wxMessage.chatroomNickName)) {
            return;
        }
        String strM77735c1 = m77735c1(wxMessage);
        if (strM77735c1.endsWith("@chatroom")) {
            this.f81470j.put(strM77735c1, wxMessage.chatroomNickName);
            if (this.f81471k.contains(strM77735c1)) {
                m77716U2(strM77735c1, wxMessage.chatroomNickName);
            }
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final /* synthetic */ C20221e0 m77655A1(c cVar, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "logout error: " + th2.getMessage());
        m77763l3(false);
        if (cVar != null) {
            cVar.onResult(false);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: A2 */
    public final void m77656A2() {
        if (TextUtils.isEmpty(this.f81467g)) {
            C14997m.m77531a("WeChatMsgHelper", "prefetchContacts: 未登录，跳过");
            return;
        }
        try {
            WeChatHelper.Companion.get().fetchContactsList(new InterfaceC16567l() { // from class: jl.x1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77607Y((Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.y1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81615a.m77676G1((String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "prefetchContacts error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: A3 */
    public final void m77657A3(JsonElement jsonElement) {
        String strM77672F0;
        String strM77593N2;
        if (jsonElement == null) {
            return;
        }
        if (!jsonElement.isJsonObject()) {
            if (jsonElement.isJsonArray()) {
                Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                while (it.hasNext()) {
                    m77657A3(it.next());
                }
                return;
            }
            return;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String[] strArr = {"UserName", "userName", "ChatroomId", "chatroomId", "ChatRoomId", "ChatRoomID"};
        int i10 = 0;
        while (true) {
            strM77672F0 = null;
            if (i10 >= 6) {
                strM77593N2 = null;
                break;
            }
            strM77593N2 = m77593N2(asJsonObject.get(strArr[i10]));
            if (!TextUtils.isEmpty(strM77593N2)) {
                break;
            } else {
                i10++;
            }
        }
        if (strM77593N2 != null && strM77593N2.endsWith("@chatroom")) {
            String[] strArr2 = {"NickName", "nickName", "ChatRoomName", "chatroomName", "name", "Name"};
            for (int i11 = 0; i11 < 6; i11++) {
                String strM77593N3 = m77593N2(asJsonObject.get(strArr2[i11]));
                if (!TextUtils.isEmpty(strM77593N3)) {
                    strM77672F0 = strM77593N3;
                    break;
                }
            }
            if (TextUtils.isEmpty(strM77672F0)) {
                int iM77591M2 = m77591M2(asJsonObject);
                strM77672F0 = iM77591M2 > 0 ? m77672F0() + "(" + iM77591M2 + ")" : m77672F0();
            }
            this.f81470j.put(strM77593N2, strM77672F0);
        }
        Iterator<Map.Entry<String, JsonElement>> it2 = asJsonObject.entrySet().iterator();
        while (it2.hasNext()) {
            m77657A3(it2.next().getValue());
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final String m77658B0(WxMessage wxMessage) {
        String str = wxMessage.Msg;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(wxMessage.senderWxid)) {
            if (str.startsWith(wxMessage.senderWxid + ":\n")) {
                return str.substring(wxMessage.senderWxid.length() + 2);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: B1 */
    public final /* synthetic */ void m77659B1(WxMessage wxMessage, Integer num) {
        m77675G0(wxMessage, num.intValue());
    }

    /* JADX INFO: renamed from: B2 */
    public final void m77660B2(WxMessage wxMessage) {
        m77664C2(wxMessage, WeChatMsgType.TEXT, MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_image));
    }

    /* JADX INFO: renamed from: B3 */
    public final String m77661B3(JsonElement jsonElement, String str, boolean z10) {
        if (jsonElement == null) {
            return null;
        }
        if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            boolean z11 = !z10;
            if (z10) {
                String[] strArr = {"UserName", "userName", "Wxid", "wxid"};
                for (int i10 = 0; i10 < 4; i10++) {
                    if (TextUtils.equals(m77593N2(asJsonObject.get(strArr[i10])), str)) {
                        z11 = true;
                        break;
                    }
                }
            }
            if (z11) {
                String[] strArr2 = {"Remark", "remark", "NickName", "nickName", "DisplayName", "displayName", "name", "Name"};
                for (int i11 = 0; i11 < 8; i11++) {
                    String strM77593N2 = m77593N2(asJsonObject.get(strArr2[i11]));
                    if (!TextUtils.isEmpty(strM77593N2)) {
                        return strM77593N2;
                    }
                }
            }
            Iterator<Map.Entry<String, JsonElement>> it = asJsonObject.entrySet().iterator();
            while (it.hasNext()) {
                String strM77661B3 = m77661B3(it.next().getValue(), str, z10);
                if (strM77661B3 != null) {
                    return strM77661B3;
                }
            }
        } else if (jsonElement.isJsonArray()) {
            Iterator<JsonElement> it2 = jsonElement.getAsJsonArray().iterator();
            while (it2.hasNext()) {
                String strM77661B4 = m77661B3(it2.next(), str, z10);
                if (strM77661B4 != null) {
                    return strM77661B4;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final void m77662C0() {
        this.f81470j.clear();
        this.f81471k.clear();
        this.f81472l.clear();
        this.f81466f0 = false;
        Iterator<Runnable> it = this.f81473m.values().iterator();
        while (it.hasNext()) {
            this.f81474n.removeCallbacks(it.next());
        }
        this.f81473m.clear();
    }

    /* JADX INFO: renamed from: C1 */
    public final /* synthetic */ C20221e0 m77663C1(List list) {
        if (list == null || list.isEmpty()) {
            return C20221e0.f100007a;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final WxMessage wxMessage = (WxMessage) it.next();
            final Integer num = wxMessage.MsgType;
            C14997m.m77531a("WeChatMsgHelper", "messageListener: msgSeq=" + wxMessage.MsgSeq + ", msgType=" + num + ", isReceive=" + wxMessage.isReceive + ", from=" + wxMessage.fromUserName + ", to=" + wxMessage.toUserName + ", senderWxid=" + wxMessage.senderWxid + ", senderNick=" + wxMessage.senderNickName + ", chatroomNick=" + wxMessage.chatroomNickName + ", toNick=" + wxMessage.toNickName + ", toRemark=" + wxMessage.toRemark + ", senderRemark=" + wxMessage.senderRemark + ", content=" + wxMessage.Msg);
            m77806x3(wxMessage);
            m77654A0(wxMessage);
            if (num != null) {
                m77690L0(new Runnable() { // from class: jl.n2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81404a.m77659B1(wxMessage, num);
                    }
                });
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: C2 */
    public final void m77664C2(final WxMessage wxMessage, final WeChatMsgType weChatMsgType, final String str) {
        final String strM77735c1 = m77735c1(wxMessage);
        m77665C3(strM77735c1, m77738d1(wxMessage), new Consumer() { // from class: jl.f1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f81199a.m77679H1(weChatMsgType, strM77735c1, wxMessage, str, (String) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006a A[PHI: r6
      0x006a: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v5 java.lang.String) binds: [B:7:0x0014, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: C3 */
    public final void m77665C3(String str, String str2, Consumer<String> consumer) {
        if (!str.endsWith("@chatroom")) {
            consumer.accept(str2);
            return;
        }
        String str3 = this.f81470j.get(str);
        if (str3 == null) {
            this.f81472l.computeIfAbsent(str, new Function() { // from class: jl.a2
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return C15020q2.m77633l((String) obj);
                }
            }).add(new Runnable() { // from class: jl.b2
                @Override // java.lang.Runnable
                public final void run() {
                    C15020q2.m77578A();
                }
            });
            if (this.f81471k.add(str)) {
                m77683I2(str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + 8000;
            while (str3 == null && System.currentTimeMillis() < jCurrentTimeMillis) {
                try {
                    Thread.sleep(50L);
                    str3 = this.f81470j.get(str);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            if (str3 == null) {
                C14997m.m77532b("WeChatMsgHelper", "withConversationTitle: 群名等待超时，按群 id 下发: ".concat(str));
            } else {
                str = str3;
            }
        } else {
            str = str3;
        }
        consumer.accept(str);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m77666D0() {
        try {
            WeChatHelper.Companion.get().clearCachedUserInfo();
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "clearCachedUserInfo error: " + e10.getMessage());
        }
        C21275b0.f103086a.m99175p("wechat_last_wxid", "");
    }

    /* JADX INFO: renamed from: D1 */
    public final /* synthetic */ C20221e0 m77667D1() {
        if (this.f81433E) {
            this.f81433E = false;
            C14997m.m77531a("WeChatMsgHelper", "needLogin: suppressed (internal logout)");
            return C20221e0.f100007a;
        }
        if (System.currentTimeMillis() - this.f81457b < 10000) {
            C14997m.m77531a("WeChatMsgHelper", "needLogin: duplicate of accountState LOGGED_OUT, skip");
            return C20221e0.f100007a;
        }
        C14997m.m77534d("WeChatMsgHelper", "needLogin: 微信账号已退出，通知设备并重新获取登录码");
        m77741e1();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: D2 */
    public final void m77668D2(final String str, final long j10, String str2) {
        long[] jArrM77764m2 = m77764m2();
        final long j11 = jArrM77764m2[0];
        final long j12 = jArrM77764m2[1];
        final long length = new File(str2).length();
        m77690L0(new Runnable() { // from class: jl.f2
            @Override // java.lang.Runnable
            public final void run() {
                this.f81204a.m77682I1(str, j10, j11, length, j12);
            }
        });
        if (C14946d0.m77394B()) {
            C14975i.f81224a.m77492l(str2, j12, 0, "wechat_echo");
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final String m77669E0(String str, long j10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                return null;
            }
            File file2 = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_voice");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File file3 = new File(file2, "in_" + j10 + ".mp3");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 <= 0) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            fileInputStream.close();
                            return file3.getAbsolutePath();
                        }
                        fileOutputStream.write(bArr, 0, i10);
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                fileInputStream.close();
                throw th5;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "copyToUniqueVoiceFile error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: E1 */
    public final /* synthetic */ void m77670E1(WxMessage wxMessage, String str, long j10, long j11, long j12, String str2) {
        C14969h.m77471e(0, m77721W2(wxMessage, WeChatMsgType.IMAGE), str, str2, wxMessage.MsgSeq.longValue(), j10, j11, j12);
    }

    /* JADX INFO: renamed from: E2 */
    public void m77671E2(final String str, final String str2, final long j10) {
        C14997m.m77531a("WeChatMsgHelper", "pushSentTextEchoToWatch: contactId=" + str + ", msgSerNum=" + j10);
        m77690L0(new Runnable() { // from class: jl.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81394a.m77685J1(str, j10, str2);
            }
        });
    }

    /* JADX INFO: renamed from: F0 */
    public final String m77672F0() {
        try {
            return MyApp.f69527f.m66896a().getString(R.string.wechat_group_default_name);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "defaultGroupName error: " + e10.getMessage());
            return "群聊";
        }
    }

    /* JADX INFO: renamed from: F1 */
    public final /* synthetic */ void m77673F1(MediaPlayer mediaPlayer) {
        m77790t3();
    }

    /* JADX INFO: renamed from: F2 */
    public void m77674F2(final String str, final int i10, final long j10, final long j11, final long j12) {
        C14997m.m77531a("WeChatMsgHelper", "pushSentVoiceEchoToWatch: contactId=" + str + ", duration=" + i10 + "s, msgSerNum=" + j10);
        m77690L0(new Runnable() { // from class: jl.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81181a.m77688K1(str, j10, j11, i10, j12);
            }
        });
    }

    /* JADX INFO: renamed from: G0 */
    public final void m77675G0(WxMessage wxMessage, int i10) {
        if (i10 == 1) {
            m77677G2(wxMessage);
            return;
        }
        if (i10 == 3) {
            m77681I0(wxMessage);
            return;
        }
        if (i10 == 34) {
            m77680H2(wxMessage);
            return;
        }
        if (i10 == 43) {
            m77664C2(wxMessage, WeChatMsgType.TEXT, MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_video));
            return;
        }
        switch (i10) {
            case 47:
                m77664C2(wxMessage, WeChatMsgType.TEXT, MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_sticker));
                break;
            case 48:
                m77664C2(wxMessage, WeChatMsgType.TEXT, MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_location));
                break;
            case 49:
                m77664C2(wxMessage, WeChatMsgType.TEXT, m77779r0(wxMessage));
                break;
            default:
                C14997m.m77534d("WeChatMsgHelper", "unsupported msgType: " + i10);
                break;
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final /* synthetic */ C20221e0 m77676G1(String str) {
        StringBuilder sb2 = new StringBuilder("fetchContactsList raw(head): ");
        sb2.append((str == null || str.length() <= 2000) ? str : str.substring(0, 2000));
        C14997m.m77531a("WeChatMsgHelper", sb2.toString());
        C14997m.m77533c("WeChatMsgHelper", "fetchContactsList: 通讯录预拉完成，灌入 " + m77714U0(str) + " 个昵称");
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G2 */
    public final void m77677G2(final WxMessage wxMessage) {
        final String strM77735c1 = m77735c1(wxMessage);
        m77665C3(strM77735c1, m77738d1(wxMessage), new Consumer() { // from class: jl.r0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f81493a.m77691L1(strM77735c1, wxMessage, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: H0 */
    public final void m77678H0() {
        try {
            WeChatHelper.Companion.get().exitAccountByWeChat(new InterfaceC16567l() { // from class: jl.o2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81417a.m77766n1((String) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.p2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81422a.m77769o1((Throwable) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "doSdkLogoutAndClear error: " + e10.getMessage());
            C21275b0.f103086a.m99175p("wechat_last_wxid", "");
            m77702P2();
        }
    }

    /* JADX INFO: renamed from: H1 */
    public final /* synthetic */ void m77679H1(WeChatMsgType weChatMsgType, String str, WxMessage wxMessage, String str2, String str3) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(0);
        wCAppSendMsgBean.setMsgType(weChatMsgType);
        wCAppSendMsgBean.setContactId(str);
        wCAppSendMsgBean.setContact(str3);
        wCAppSendMsgBean.setMsgSerNum(wxMessage.MsgSeq.longValue());
        wCAppSendMsgBean.setTime(System.currentTimeMillis() / 1000);
        wCAppSendMsgBean.setMsgContent(m77783s0(wxMessage, str, str2));
        C14969h.m77476j(wCAppSendMsgBean, m77721W2(wxMessage, weChatMsgType));
    }

    /* JADX INFO: renamed from: H2 */
    public final void m77680H2(final WxMessage wxMessage) {
        DataStr dataStr = wxMessage.Content;
        long j10 = 0;
        try {
            String strM77598R0 = m77598R0(dataStr != null ? dataStr.getString() : null, "voicelength");
            if (!TextUtils.isEmpty(strM77598R0)) {
                j10 = Long.parseLong(strM77598R0);
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "pushVoiceMessageToWatch: parse voicelength error: " + e10.getMessage());
        }
        final int iRound = (int) Math.round(j10 / 1000.0d);
        C14997m.m77531a("WeChatMsgHelper", "pushVoiceMessageToWatch: msgSeq=" + wxMessage.MsgSeq + ", voicelength=" + j10 + "ms -> " + iRound + "s");
        long[] jArrM77764m2 = m77764m2();
        final long j11 = jArrM77764m2[0];
        final long j12 = jArrM77764m2[1];
        final String strM77735c1 = m77735c1(wxMessage);
        m77665C3(strM77735c1, m77738d1(wxMessage), new Consumer() { // from class: jl.b1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f81128a.m77694M1(strM77735c1, wxMessage, j11, iRound, j12, (String) obj);
            }
        });
        if (C14946d0.m77395C()) {
            m77684J0(wxMessage, strM77735c1, j12);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m77681I0(final WxMessage wxMessage) {
        if (wxMessage == null) {
            C14997m.m77532b("WeChatMsgHelper", "downloadAndPushImageMessageToWatch: msg is null");
            return;
        }
        if (!C14946d0.m77394B()) {
            m77660B2(wxMessage);
            return;
        }
        StringBuilder sb2 = new StringBuilder("downloadAndPushImageMessageToWatch: fields diag msgSeq=");
        sb2.append(wxMessage.MsgSeq);
        sb2.append(", MsgContent=");
        sb2.append(m77624g1(wxMessage.MsgContent, 200));
        sb2.append(", Xml=");
        sb2.append(m77624g1(wxMessage.Xml, 200));
        sb2.append(", Content.string=");
        DataStr dataStr = wxMessage.Content;
        sb2.append(m77624g1(dataStr != null ? dataStr.getString() : null, 200));
        C14997m.m77531a("WeChatMsgHelper", sb2.toString());
        String str = wxMessage.MsgContent;
        String str2 = m77637m1(wxMessage.Xml) ? wxMessage.Xml : null;
        DataStr dataStr2 = wxMessage.Content;
        String strM77604W0 = m77604W0(str, str2, dataStr2 != null ? dataStr2.getString() : null);
        String strM77604W1 = m77604W0(m77598R0(strM77604W0, "aeskey"), m77598R0(strM77604W0, "cdnthumbaeskey"));
        String strM77604W2 = m77604W0(m77598R0(strM77604W0, "cdnmidimgurl"), m77598R0(strM77604W0, "cdnthumburl"), m77598R0(strM77604W0, "cdnbigimgurl"), m77598R0(strM77604W0, "cdnurl"));
        if (TextUtils.isEmpty(strM77604W1) || TextUtils.isEmpty(strM77604W2)) {
            StringBuilder sb3 = new StringBuilder("downloadAndPushImageMessageToWatch: img XML 缺 aeskey/cdnurl, msgSeq=");
            sb3.append(wxMessage.MsgSeq);
            sb3.append(", xml=");
            sb3.append(strM77604W0 == null ? "null" : strM77604W0.substring(0, Math.min(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE, strM77604W0.length())));
            C14997m.m77532b("WeChatMsgHelper", sb3.toString());
            m77660B2(wxMessage);
            return;
        }
        final String strM77735c1 = m77735c1(wxMessage);
        C14997m.m77531a("WeChatMsgHelper", "downloadAndPushImageMessageToWatch: CDN 下载开始 msgSeq=" + wxMessage.MsgSeq);
        final Runnable[] runnableArr = {new Runnable() { // from class: jl.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81511a.m77772p1(wxMessage);
            }
        }};
        this.f81437I.postDelayed(runnableArr[0], 30000L);
        try {
            WeChatHelper.Companion.get().downloadImageByCDN(new DownloadImageCDNBody(strM77604W2, strM77604W1, ""), new InterfaceC16567l() { // from class: jl.u0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81519a.m77776q1(runnableArr, wxMessage, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.v0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81593a.m77780r1(runnableArr, wxMessage, strM77735c1, (String) obj);
                }
            });
        } catch (Exception e10) {
            this.f81437I.removeCallbacks(runnableArr[0]);
            C14997m.m77532b("WeChatMsgHelper", "downloadAndPushImageMessageToWatch error: " + e10.getMessage());
            m77660B2(wxMessage);
        }
    }

    /* JADX INFO: renamed from: I1 */
    public final /* synthetic */ void m77682I1(final String str, final long j10, final long j11, final long j12, final long j13) {
        m77665C3(str, m77732b1(str), new Consumer() { // from class: jl.j2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C14969h.m77471e(0, WeChatMsgType.IMAGE.getValue() + 16, str, (String) obj, j10, j11, j12, j13);
            }
        });
    }

    /* JADX INFO: renamed from: I2 */
    public final void m77683I2(final String str) {
        Runnable runnable = new Runnable() { // from class: jl.c2
            @Override // java.lang.Runnable
            public final void run() {
                this.f81140a.m77696N1(str);
            }
        };
        this.f81473m.put(str, runnable);
        this.f81474n.postDelayed(runnable, 5000L);
        m77708S0();
    }

    /* JADX INFO: renamed from: J0 */
    public final void m77684J0(final WxMessage wxMessage, final String str, final long j10) {
        C14997m.m77533c("WeChatMsgHelper", "downloadAndPushVoiceFile: enter, msgSeq=" + wxMessage.MsgSeq + ", peerId=" + str + ", voiceId=" + j10);
        try {
            WeChatHelper.Companion.get().downloadAudioByMsg(wxMessage, new InterfaceC16567l() { // from class: jl.t1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77587J(wxMessage, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.u1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81522a.m77784s1(wxMessage, j10, str, (String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "downloadAndPushVoiceFile error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final /* synthetic */ void m77685J1(final String str, final long j10, final String str2) {
        m77665C3(str, m77732b1(str), new Consumer() { // from class: jl.z1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C15020q2.m77621f0(str, j10, str2, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: J2 */
    public final void m77686J2(final String str) {
        try {
            WeChatHelper.Companion.get().queryChatRoomInfoDetail(new ChatRoomInfoDetailBody(null, str, null), new InterfaceC16567l() { // from class: jl.k2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81292a.m77698O1(str, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.l2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81309a.m77701P1(str, (String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "queryGroupNickByInfo error: " + e10.getMessage());
            m77716U2(str, null);
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final String m77687K0(String str, long j10) {
        File file = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_image" + File.separator + "cdn_" + j10 + ".jpg");
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        try {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            Response responseExecute = builder.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit).build().newCall(new Request.Builder().url(str).build()).execute();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                        fileOutputStream.write(responseExecute.body().bytes());
                        C14997m.m77531a("WeChatMsgHelper", "downloadToCache: " + file.length() + "B -> " + file.getAbsolutePath());
                        String absolutePath = file.getAbsolutePath();
                        fileOutputStream.close();
                        responseExecute.close();
                        return absolutePath;
                    }
                    C14997m.m77532b("WeChatMsgHelper", "downloadToCache: http " + responseExecute.code());
                    fileOutputStream.close();
                    responseExecute.close();
                    return null;
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (responseExecute != null) {
                    try {
                        responseExecute.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "downloadToCache error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: K1 */
    public final /* synthetic */ void m77688K1(final String str, final long j10, final long j11, final int i10, final long j12) {
        m77665C3(str, m77732b1(str), new Consumer() { // from class: jl.s1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C15020q2.m77613b0(str, j10, j11, i10, j12, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: K2 */
    public final void m77689K2(final String str) {
        if (TextUtils.isEmpty(this.f81467g)) {
            C14997m.m77532b("WeChatMsgHelper", "queryPeerNick: currentUserId 为空，按 wxid 下发: " + str);
            m77723X2(str, null);
            return;
        }
        Runnable runnable = new Runnable() { // from class: jl.p1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81420a.m77704Q1(str);
            }
        };
        this.f81476p.put(str, runnable);
        this.f81474n.postDelayed(runnable, 3000L);
        InterfaceC16567l interfaceC16567l = new InterfaceC16567l() { // from class: jl.q1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return this.f81425a.m77706R1(str, (Throwable) obj);
            }
        };
        InterfaceC16567l interfaceC16567l2 = new InterfaceC16567l() { // from class: jl.r1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return this.f81496a.m77709S1(str, (String) obj);
            }
        };
        try {
            Method declaredMethod = WeChatHelper.class.getDeclaredMethod("queryContractDetail", ContractDetailBody.class, InterfaceC16567l.class, InterfaceC16567l.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(WeChatHelper.Companion.get(), new ContractDetailBody(null, str, this.f81467g), interfaceC16567l, interfaceC16567l2);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "queryPeerNick error: " + e10.getMessage());
            m77723X2(str, null);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m77690L0(Runnable runnable) {
        synchronized (this.f81479s) {
            try {
                ExecutorService executorService = this.f81478r;
                if (executorService == null || executorService.isShutdown()) {
                    this.f81478r = Executors.newSingleThreadExecutor();
                }
                this.f81478r.execute(runnable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final /* synthetic */ void m77691L1(String str, WxMessage wxMessage, String str2) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(0);
        WeChatMsgType weChatMsgType = WeChatMsgType.TEXT;
        wCAppSendMsgBean.setMsgType(weChatMsgType);
        wCAppSendMsgBean.setContactId(str);
        wCAppSendMsgBean.setContact(str2);
        wCAppSendMsgBean.setMsgSerNum(wxMessage.MsgSeq.longValue());
        wCAppSendMsgBean.setTime(System.currentTimeMillis() / 1000);
        String strM77658B0 = m77658B0(wxMessage);
        if (C15012p.m77572b(strM77658B0)) {
            strM77658B0 = MyApp.f69527f.m66896a().getString(R.string.chat_placeholder_sticker);
        }
        wCAppSendMsgBean.setMsgContent(m77783s0(wxMessage, str, strM77658B0));
        C14969h.m77476j(wCAppSendMsgBean, m77721W2(wxMessage, weChatMsgType));
    }

    /* JADX INFO: renamed from: L2 */
    public final byte[] m77692L2(File file) throws Throwable {
        byte[] bArr = new byte[(int) file.length()];
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileInputStream2.read(bArr);
                fileInputStream2.close();
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m77693M0() {
        if (this.f81446R) {
            return;
        }
        this.f81446R = true;
        MyApp.f69527f.m66896a().registerActivityLifecycleCallbacks(new b());
    }

    /* JADX INFO: renamed from: M1 */
    public final /* synthetic */ void m77694M1(String str, WxMessage wxMessage, long j10, int i10, long j11, String str2) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(0);
        WeChatMsgType weChatMsgType = WeChatMsgType.VOICE;
        wCAppSendMsgBean.setMsgType(weChatMsgType);
        wCAppSendMsgBean.setContactId(str);
        wCAppSendMsgBean.setContact(str2);
        wCAppSendMsgBean.setMsgSerNum(wxMessage.MsgSeq.longValue());
        wCAppSendMsgBean.setTime(j10);
        wCAppSendMsgBean.setMsgContent("");
        wCAppSendMsgBean.setVoiceDuration(i10);
        C14969h.m77477k(wCAppSendMsgBean, m77721W2(wxMessage, weChatMsgType), j11);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m77695N0(String str) {
        if (TextUtils.isEmpty(str) || str.endsWith("@chatroom") || this.f81469i.containsKey(str)) {
            return;
        }
        Long l10 = this.f81477q.get(str);
        if (l10 == null || System.currentTimeMillis() - l10.longValue() >= 30000) {
            if (this.f81475o.add(str)) {
                m77689K2(str);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() + 4000;
            while (!this.f81469i.containsKey(str) && System.currentTimeMillis() < jCurrentTimeMillis) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            if (this.f81469i.containsKey(str)) {
                return;
            }
            C14997m.m77532b("WeChatMsgHelper", "ensurePeerNick: 昵称等待超时，按 wxid 下发: ".concat(str));
            m77723X2(str, null);
        }
    }

    /* JADX INFO: renamed from: N1 */
    public final /* synthetic */ void m77696N1(String str) {
        C14997m.m77532b("WeChatMsgHelper", "queryGroupNick timeout: " + str);
        m77716U2(str, null);
    }

    /* JADX INFO: renamed from: O0 */
    public final String m77697O0(Throwable th2) {
        if (th2 == null) {
            return "null";
        }
        String[] strArr = {"result", "getResult", "body", "getBody", "getMessage"};
        for (int i10 = 0; i10 < 5; i10++) {
            try {
                Object objInvoke = th2.getClass().getMethod(strArr[i10], null).invoke(th2, null);
                if (objInvoke != null && !objInvoke.toString().isEmpty()) {
                    return objInvoke.toString();
                }
            } catch (Exception unused) {
            }
        }
        return "(none)";
    }

    /* JADX INFO: renamed from: O1 */
    public final /* synthetic */ C20221e0 m77698O1(String str, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "queryChatRoomInfoDetail error: " + th2.getMessage());
        m77716U2(str, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m77699O2() {
        try {
            WeChatHelper.Companion companion = WeChatHelper.Companion;
            companion.get().removeMessageChangeListener(this.f81464e0);
            companion.get().removeNeedLogin(this.f81462d0);
            companion.get().addMessageChangeListener(this.f81464e0);
            companion.get().addNeedLogin(this.f81462d0);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "registerMessageListener error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final String m77700P0(JsonObject jsonObject, String... strArr) {
        for (String str : strArr) {
            if (jsonObject.has(str) && !jsonObject.get(str).isJsonNull()) {
                JsonElement jsonElement = jsonObject.get(str);
                try {
                    if (jsonElement.isJsonPrimitive()) {
                        String asString = jsonElement.getAsString();
                        if (!TextUtils.isEmpty(asString)) {
                            return asString;
                        }
                    } else if (jsonElement.isJsonObject() && jsonElement.getAsJsonObject().has("string")) {
                        String asString2 = jsonElement.getAsJsonObject().get("string").getAsString();
                        if (!TextUtils.isEmpty(asString2)) {
                            return asString2;
                        }
                    }
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: P1 */
    public final /* synthetic */ C20221e0 m77701P1(String str, String str2) {
        C14997m.m77531a("WeChatMsgHelper", "queryChatRoomInfoDetail: " + str2);
        m77716U2(str, m77793u2(str2));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P2 */
    public void m77702P2() {
        try {
            WeChatHelper.Companion companion = WeChatHelper.Companion;
            companion.get().removeMessageChangeListener(this.f81464e0);
            companion.get().removeNeedLogin(this.f81462d0);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "release error: " + e10.getMessage());
        }
        this.f81459c = false;
        this.f81461d = false;
        m77787t0();
        m77791u0();
        m77802w3();
        this.f81440L = 0;
        this.f81448T = 0;
        this.f81445Q = 0;
        this.f81449U = "";
        this.f81450V = "";
        this.f81451W = null;
        this.f81465f = false;
        this.f81467g = "";
        this.f81469i.clear();
        m77662C0();
        this.f81481u = "";
        this.f81482v = false;
        this.f81453Y = false;
        this.f81456a0 = 0;
        m77811z0();
        this.f81432D = null;
        m77799w0();
        m77790t3();
        synchronized (this.f81479s) {
            try {
                ExecutorService executorService = this.f81478r;
                if (executorService != null) {
                    executorService.shutdownNow();
                    this.f81478r = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public String m77703Q0(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String query = new URL(str).getQuery();
        if (query != null) {
            for (String str2 : query.split("&")) {
                if (str2.startsWith("t=")) {
                    return str2.substring(2);
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: Q1 */
    public final /* synthetic */ void m77704Q1(String str) {
        C14997m.m77532b("WeChatMsgHelper", "queryPeerNick timeout: " + str);
        m77723X2(str, null);
    }

    /* JADX INFO: renamed from: Q2 */
    public void m77705Q2() {
        boolean zIsEmpty;
        try {
            zIsEmpty = WeChatHelper.Companion.get().loggedInUsers().isEmpty();
        } catch (Exception unused) {
            zIsEmpty = TextUtils.isEmpty(C21275b0.f103086a.m99174n("wechat_last_wxid", ""));
        }
        if (!(!zIsEmpty)) {
            C14997m.m77533c("WeChatMsgHelper", "releaseAndLogout: no login record, skip sdk logout");
            C21275b0.f103086a.m99175p("wechat_last_wxid", "");
            m77702P2();
            return;
        }
        this.f81433E = true;
        if (this.f81459c) {
            m77678H0();
            return;
        }
        if (this.f81461d) {
            this.f81463e = true;
            C14997m.m77533c("WeChatMsgHelper", "releaseAndLogout: init in progress, logout after init");
            return;
        }
        C21275b0 c21275b0 = C21275b0.f103086a;
        String strM99174n = c21275b0.m99174n("device_mac", "");
        if (TextUtils.isEmpty(strM99174n)) {
            C14997m.m77532b("WeChatMsgHelper", "releaseAndLogout: sdk not initialized and mac empty, clear local only");
            c21275b0.m99175p("wechat_last_wxid", "");
            m77702P2();
        } else {
            C14997m.m77533c("WeChatMsgHelper", "releaseAndLogout: sdk not initialized, initCore first then logout");
            this.f81463e = true;
            m77749h1(strM99174n.replace(SystemInfoUtil.COLON, ""), "cc2f4eward4tqcxv2");
        }
    }

    /* JADX INFO: renamed from: R1 */
    public final /* synthetic */ C20221e0 m77706R1(String str, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "queryContractDetail error: " + th2.getMessage());
        m77723X2(str, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: R2 */
    public final void m77707R2(final d dVar) {
        C14997m.m77533c("WeChatMsgHelper", "reloginAndTakeQRCode: logout first, then takeQRCode again");
        this.f81433E = true;
        try {
            WeChatHelper.Companion.get().exitAccountByWeChat(new InterfaceC16567l() { // from class: jl.l0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81306a.m77712T1(dVar, (String) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.m0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81312a.m77715U1((Throwable) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "reloginAndTakeQRCode error: " + e10.getMessage());
            m77760k3(3);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m77708S0() {
        if (this.f81466f0) {
            m77726Y2();
            return;
        }
        this.f81466f0 = true;
        try {
            WeChatHelper.Companion.get().fetchContactsList(new InterfaceC16567l() { // from class: jl.g2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81217a.m77788t1((Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.i2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81272a.m77792u1((String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "fetchGroupNamesOnce error: " + e10.getMessage());
            m77726Y2();
        }
    }

    /* JADX INFO: renamed from: S1 */
    public final /* synthetic */ C20221e0 m77709S1(String str, String str2) {
        C14997m.m77531a("WeChatMsgHelper", "queryContractDetail: " + str2);
        m77723X2(str, m77801w2(str2, str));
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S2 */
    public void m77710S2() {
        if (this.f81465f) {
            m77760k3(1);
        } else if (this.f81453Y) {
            C14997m.m77531a("WeChatMsgHelper", "replyLoginState: qr login already in progress, skip");
        } else {
            m77794u3(new d() { // from class: jl.j1
                @Override // p421jl.C15020q2.d
                /* JADX INFO: renamed from: a */
                public final void mo77511a(String str) {
                    this.f81280a.m77718V1(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m77711T0() {
        WxLoginRecord wxLoginRecordM77717V0 = m77717V0();
        if (wxLoginRecordM77717V0 == null || TextUtils.isEmpty(wxLoginRecordM77717V0.wxid) || TextUtils.equals(this.f81467g, wxLoginRecordM77717V0.wxid)) {
            return;
        }
        String str = wxLoginRecordM77717V0.wxid;
        this.f81467g = str;
        C21275b0.f103086a.m99175p("wechat_last_wxid", str);
        C14997m.m77531a("WeChatMsgHelper", "fillCurrentUserIdFromLoginRecords: currentUserId=" + this.f81467g);
    }

    /* JADX INFO: renamed from: T1 */
    public final /* synthetic */ C20221e0 m77712T1(d dVar, String str) {
        C14997m.m77533c("WeChatMsgHelper", "reloginAndTakeQRCode: logout success, retake QRCode");
        m77794u3(dVar);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: T2 */
    public final void m77713T2(String str) {
        if (this.f81435G == 2001) {
            m77751h3(false);
            return;
        }
        C14997m.m77534d("WeChatMsgHelper", "init failed(" + str + "), code=" + this.f81435G + "≠2001 非未授权，不向设备下发 0x71 0x00（保持沉默等重试）");
    }

    /* JADX INFO: renamed from: U0 */
    public final int m77714U0(String str) {
        HashMap map = new HashMap();
        int i10 = 0;
        try {
            m77814z3(JsonParser.parseString(str), map);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!this.f81469i.containsKey(entry.getKey())) {
                    this.f81469i.put(entry.getKey(), entry.getValue());
                    i10++;
                }
            }
            return i10;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "fillPeerNickFromContacts parse error: " + e10.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: U1 */
    public final /* synthetic */ C20221e0 m77715U1(Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "reloginAndTakeQRCode: logout error: " + th2.getMessage() + ", give up retake");
        m77760k3(3);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U2 */
    public final void m77716U2(String str, String str2) {
        if (this.f81471k.remove(str)) {
            Runnable runnableRemove = this.f81473m.remove(str);
            if (runnableRemove != null) {
                this.f81474n.removeCallbacks(runnableRemove);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = m77672F0();
            }
            C14997m.m77531a("WeChatMsgHelper", "resolveGroupNick: " + str + " -> " + str2);
            this.f81470j.put(str, str2);
            List<Runnable> listRemove = this.f81472l.remove(str);
            if (listRemove != null) {
                Iterator<Runnable> it = listRemove.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final WxLoginRecord m77717V0() {
        try {
            List<WxLoginRecord> listLoggedInUsers = WeChatHelper.Companion.get().loggedInUsers();
            if (listLoggedInUsers == null) {
                return null;
            }
            for (WxLoginRecord wxLoginRecord : listLoggedInUsers) {
                if (wxLoginRecord != null && wxLoginRecord.isLoggedIn) {
                    return wxLoginRecord;
                }
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "loggedInUsers error: " + e10.getMessage());
        }
        return null;
    }

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ void m77718V1(String str) {
        m77760k3(0);
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WeChatMsgHelper", "replyLoginState: takeQRCode result empty");
        } else {
            m77765m3(str);
        }
    }

    /* JADX INFO: renamed from: V2 */
    public final String m77719V2(String str, long j10) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (!strTrim.startsWith("{")) {
            return str;
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(strTrim).getAsJsonObject();
            if (asJsonObject.has("Data") && asJsonObject.get("Data").isJsonObject()) {
                asJsonObject = asJsonObject.getAsJsonObject("Data");
            }
            String strM77604W0 = m77604W0(m77789t2(asJsonObject, "fileUrl"), m77789t2(asJsonObject, "imageUrl"), m77789t2(asJsonObject, "url"));
            if (!TextUtils.isEmpty(strM77604W0)) {
                return m77687K0(strM77604W0, j10);
            }
            String strM77604W1 = m77604W0(m77789t2(asJsonObject, "buffer"), m77789t2(asJsonObject, "base64"));
            if (!TextUtils.isEmpty(strM77604W1)) {
                return m77731a3(strM77604W1, j10);
            }
            C14997m.m77532b("WeChatMsgHelper", "resolveImagePayload: 无法物化回调内容: " + m77624g1(str, 200));
            return null;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "resolveImagePayload parse error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: W1 */
    public final /* synthetic */ void m77720W1() {
        this.f81438J = null;
        if (this.f81459c || this.f81461d || TextUtils.isEmpty(this.f81449U)) {
            return;
        }
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: W2 */
    public final int m77721W2(WxMessage wxMessage, WeChatMsgType weChatMsgType) {
        boolean zEquals;
        byte value = weChatMsgType.getValue();
        if (TextUtils.isEmpty(this.f81467g) || !(TextUtils.equals(wxMessage.fromUserName, this.f81467g) || TextUtils.equals(wxMessage.toUserName, this.f81467g))) {
            Integer num = wxMessage.isReceive;
            zEquals = (num == null || num.intValue() == 1) ? false : true;
        } else {
            zEquals = TextUtils.equals(wxMessage.fromUserName, this.f81467g);
        }
        return zEquals ? value + 16 : value;
    }

    /* JADX INFO: renamed from: X1 */
    public final /* synthetic */ void m77722X1() {
        if (this.f81431C) {
            return;
        }
        C14997m.m77533c("WeChatMsgHelper", "no userInfo within 2s after login success: silent login, reply online");
        this.f81431C = true;
        m77799w0();
        WxLoginRecord wxLoginRecordM77717V0 = m77717V0();
        if (wxLoginRecordM77717V0 != null) {
            m77775q0(wxLoginRecordM77717V0);
        }
        m77760k3(1);
        if (TextUtils.isEmpty(this.f81467g)) {
            return;
        }
        m77771o3(this.f81467g);
    }

    /* JADX INFO: renamed from: X2 */
    public final void m77723X2(String str, String str2) {
        if (this.f81475o.remove(str)) {
            Runnable runnableRemove = this.f81476p.remove(str);
            if (runnableRemove != null) {
                this.f81474n.removeCallbacks(runnableRemove);
            }
            if (TextUtils.isEmpty(str2)) {
                this.f81477q.put(str, Long.valueOf(System.currentTimeMillis()));
                C14997m.m77534d("WeChatMsgHelper", "resolvePeerNick: " + str + " 查询失败，记冷却（不写死缓存）");
                return;
            }
            C14997m.m77531a("WeChatMsgHelper", "resolvePeerNick: " + str + " -> " + str2);
            this.f81469i.put(str, str2);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final String m77724Y0(WxMessage wxMessage) {
        if (!TextUtils.isEmpty(wxMessage.senderNickName)) {
            return wxMessage.senderNickName;
        }
        if (TextUtils.isEmpty(wxMessage.senderWxid)) {
            return null;
        }
        String str = this.f81469i.get(wxMessage.senderWxid);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: Y1 */
    public final /* synthetic */ void m77725Y1(d dVar) {
        this.f81429A = null;
        this.f81486z = false;
        this.f81485y = false;
        this.f81483w = true;
        C14997m.m77533c("WeChatMsgHelper", "takeQRCode 9104 retry: 重新取码");
        m77742e2(dVar);
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m77726Y2() {
        for (String str : new ArrayList(this.f81472l.keySet())) {
            if (this.f81470j.containsKey(str)) {
                m77716U2(str, this.f81470j.get(str));
            } else {
                m77686J2(str);
            }
        }
    }

    /* JADX INFO: renamed from: Z2 */
    public void m77728Z2(Runnable runnable) {
        if (this.f81459c) {
            runnable.run();
        } else {
            this.f81451W = runnable;
        }
    }

    /* JADX INFO: renamed from: a1 */
    public String m77729a1() {
        return this.f81467g;
    }

    /* JADX INFO: renamed from: a2 */
    public final /* synthetic */ void m77730a2() {
        this.f81438J = null;
        if (this.f81459c || this.f81461d) {
            return;
        }
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: a3 */
    public final String m77731a3(String str, long j10) {
        File file = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_image" + File.separator + "cdn_" + j10 + ".jpg");
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                fileOutputStream.write(Base64.decode(str, 2));
                String absolutePath = file.getAbsolutePath();
                fileOutputStream.close();
                return absolutePath;
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "saveBase64ToCache error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b1 */
    public final String m77732b1(String str) {
        String str2 = this.f81469i.get(str);
        if (TextUtils.isEmpty(str2)) {
            m77695N0(str);
            str2 = this.f81469i.get(str);
        }
        return TextUtils.isEmpty(str2) ? str : str2;
    }

    /* JADX INFO: renamed from: b2 */
    public final /* synthetic */ C20221e0 m77733b2(int i10, long j10, Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "sendImageFromWatch error: " + th2 + ", respBody=" + m77697O0(th2));
        C14946d0.m77414x().m77441f0(i10, j10, false);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b3 */
    public final void m77734b3(long j10) {
        m77787t0();
        Runnable runnable = new Runnable() { // from class: jl.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81597a.m77720W1();
            }
        };
        this.f81438J = runnable;
        this.f81437I.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: c1 */
    public final String m77735c1(WxMessage wxMessage) {
        Integer num;
        if (wxMessage == null) {
            return "";
        }
        String str = wxMessage.fromUserName;
        if (str == null) {
            str = "";
        }
        String str2 = wxMessage.toUserName;
        String str3 = str2 != null ? str2 : "";
        if (str.endsWith("@chatroom")) {
            this.f81481u = str;
            return str;
        }
        if (str3.endsWith("@chatroom")) {
            this.f81481u = str3;
            return str3;
        }
        if (str.equals(str3) && !TextUtils.isEmpty(this.f81481u)) {
            return this.f81481u;
        }
        String str4 = ((TextUtils.isEmpty(this.f81467g) || !TextUtils.equals(str, this.f81467g)) && ((!TextUtils.isEmpty(this.f81467g) && TextUtils.equals(str3, this.f81467g)) || ((num = wxMessage.isReceive) != null && num.intValue() == 1))) ? str : str3;
        if (!str.equals(str3) && !TextUtils.isEmpty(str4)) {
            this.f81481u = str4;
        }
        return str4;
    }

    /* JADX INFO: renamed from: c2 */
    public final /* synthetic */ void m77736c2() {
        this.f81439K = null;
        if (this.f81461d) {
            C14997m.m77532b("WeChatMsgHelper", "initCore watchdog timeout, treat as failure");
            this.f81461d = false;
            m77744f1("watchdog timeout");
        }
    }

    /* JADX INFO: renamed from: c3 */
    public final void m77737c3() {
        m77799w0();
        Runnable runnable = new Runnable() { // from class: jl.g1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81216a.m77722X1();
            }
        };
        this.f81452X = runnable;
        this.f81434F.postDelayed(runnable, 2000L);
    }

    /* JADX INFO: renamed from: d1 */
    public final String m77738d1(WxMessage wxMessage) {
        Integer num;
        String strM77735c1 = m77735c1(wxMessage);
        boolean z10 = !TextUtils.isEmpty(this.f81467g) && TextUtils.equals(wxMessage.senderWxid, this.f81467g);
        if (!z10 && (num = wxMessage.isReceive) != null) {
            z10 = num.intValue() != 1;
        }
        if (!z10) {
            if (!TextUtils.isEmpty(wxMessage.senderRemark)) {
                if (!this.f81469i.containsKey(strM77735c1)) {
                    this.f81469i.put(strM77735c1, wxMessage.senderRemark);
                }
                return wxMessage.senderRemark;
            }
            if (!TextUtils.isEmpty(wxMessage.senderNickName)) {
                return wxMessage.senderNickName;
            }
        }
        if (!TextUtils.isEmpty(wxMessage.toRemark)) {
            if (!this.f81469i.containsKey(strM77735c1)) {
                this.f81469i.put(strM77735c1, wxMessage.toRemark);
            }
            return wxMessage.toRemark;
        }
        boolean zIsEmpty = TextUtils.isEmpty(wxMessage.toNickName);
        Map<String, String> map = this.f81469i;
        if (!zIsEmpty) {
            if (!map.containsKey(strM77735c1)) {
                this.f81469i.put(strM77735c1, wxMessage.toNickName);
            }
            return wxMessage.toNickName;
        }
        String str = map.get(strM77735c1);
        if (TextUtils.isEmpty(str)) {
            m77695N0(strM77735c1);
            str = this.f81469i.get(strM77735c1);
        }
        return TextUtils.isEmpty(str) ? strM77735c1 : str;
    }

    /* JADX INFO: renamed from: d2 */
    public final /* synthetic */ void m77739d2() {
        this.f81458b0 = null;
        if (!this.f81453Y || this.f81465f) {
            return;
        }
        C14997m.m77534d("WeChatMsgHelper", "qr session watchdog: 二维码下发 250s 无扫码终态（已过期），通知设备退回取码页");
        this.f81453Y = false;
        m77760k3(0);
    }

    /* JADX INFO: renamed from: d3 */
    public final void m77740d3() {
        this.f81474n.postDelayed(new Runnable() { // from class: jl.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81291a.m77656A2();
            }
        }, 3000L);
    }

    /* JADX INFO: renamed from: e1 */
    public final void m77741e1() {
        this.f81457b = System.currentTimeMillis();
        this.f81465f = false;
        this.f81467g = "";
        this.f81469i.clear();
        m77662C0();
        this.f81481u = "";
        this.f81453Y = false;
        m77763l3(true);
        if (TextUtils.isEmpty(this.f81449U)) {
            return;
        }
        this.f81459c = false;
        this.f81461d = false;
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: e3 */
    public final void m77743e3(final d dVar, long j10, String str) {
        if (this.f81483w) {
            C14997m.m77532b("WeChatMsgHelper", "takeQRCode 9104: 重试后仍失败，回登录失败");
            this.f81485y = false;
            SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
            m77760k3(3);
            return;
        }
        if (this.f81486z) {
            C14997m.m77531a("WeChatMsgHelper", "takeQRCode 9104: 重试已调度，跳过重复触发（" + str + "）");
            return;
        }
        this.f81486z = true;
        C14997m.m77533c("WeChatMsgHelper", "takeQRCode 9104: " + str + "，" + j10 + "ms 后重试取码");
        Runnable runnable = new Runnable() { // from class: jl.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81179a.m77725Y1(dVar);
            }
        };
        this.f81429A = runnable;
        this.f81437I.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: f1 */
    public final void m77744f1(String str) {
        if (TextUtils.isEmpty(this.f81449U)) {
            C14997m.m77532b("WeChatMsgHelper", "init failed(" + str + ") after retries");
            this.f81440L = 0;
            m77713T2(str);
            return;
        }
        if (!m77758k1()) {
            C14997m.m77534d("WeChatMsgHelper", "init failed(" + str + "), network unavailable, wait for restore");
            m77810y3();
            return;
        }
        int i10 = this.f81440L;
        long[] jArr = f81428h0;
        if (i10 >= jArr.length) {
            C14997m.m77532b("WeChatMsgHelper", "init failed(" + str + ") after retries");
            this.f81440L = 0;
            m77713T2(str);
            m77748g3();
            return;
        }
        this.f81440L = i10 + 1;
        long j10 = jArr[i10];
        C14997m.m77534d("WeChatMsgHelper", "init failed(" + str + "), retry #" + this.f81440L + " in " + j10 + "ms");
        m77787t0();
        Runnable runnable = new Runnable() { // from class: jl.m2
            @Override // java.lang.Runnable
            public final void run() {
                this.f81315a.m77796v1();
            }
        };
        this.f81438J = runnable;
        this.f81437I.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: f2 */
    public final /* synthetic */ void m77745f2(final d dVar) {
        this.f81454Z = null;
        this.f81453Y = false;
        m77799w0();
        int i10 = this.f81456a0;
        if (i10 >= 2) {
            C14997m.m77532b("WeChatMsgHelper", "takeQRCode still stuck after " + this.f81456a0 + " re-init retries, report failed");
            m77760k3(3);
            return;
        }
        this.f81456a0 = i10 + 1;
        C14997m.m77534d("WeChatMsgHelper", "takeQRCode no callback in 12s (sdk stuck), force re-init and retry #" + this.f81456a0);
        this.f81459c = false;
        this.f81461d = false;
        this.f81451W = new Runnable() { // from class: jl.o1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81415a.m77742e2(dVar);
            }
        };
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: f3 */
    public final void m77746f3(final d dVar) {
        if (this.f81484x) {
            C14997m.m77532b("WeChatMsgHelper", "takeQRCode 9106: 重试后仍失败，回登录失败");
            SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
            m77760k3(3);
        } else {
            this.f81484x = true;
            C14997m.m77533c("WeChatMsgHelper", "takeQRCode 9106: 退出期间禁取码，2000ms 后重试取码");
            this.f81437I.postDelayed(new Runnable() { // from class: jl.m1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81313a.m77727Z1(dVar);
                }
            }, 2000L);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public final /* synthetic */ C20221e0 m77747g2(d dVar, String str) {
        C14997m.m77531a("WeChatMsgHelper", "takeQRCode 二维码onLogInfo: " + str);
        m77811z0();
        C21275b0.f103086a.m99175p("wechat_last_wxid", "");
        this.f81467g = "";
        C15424a c15424aM77805x2 = m77805x2(str);
        if (dVar != null && c15424aM77805x2 != null) {
            try {
                String strM77703Q0 = m77703Q0(c15424aM77805x2.m79825a());
                if (TextUtils.isEmpty(strM77703Q0)) {
                    C14997m.m77532b("WeChatMsgHelper", "extractTFromQrUrl empty, qrUrl=" + c15424aM77805x2.m79825a());
                    m77760k3(3);
                } else {
                    dVar.mo77511a(strM77703Q0);
                    this.f81482v = false;
                    this.f81483w = false;
                    this.f81484x = false;
                    m77782r3();
                }
            } catch (Exception e10) {
                C14997m.m77532b("WeChatMsgHelper", "extractTFromQrUrl error: " + e10.getMessage());
                m77760k3(3);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: g3 */
    public final void m77748g3() {
        if (TextUtils.isEmpty(this.f81449U)) {
            return;
        }
        int i10 = this.f81448T;
        if (i10 >= 3) {
            C14997m.m77532b("WeChatMsgHelper", "settle retries exhausted, stay unauthorized until next trigger");
            this.f81448T = 0;
            return;
        }
        this.f81448T = i10 + 1;
        C14997m.m77534d("WeChatMsgHelper", "schedule settle retry #" + this.f81448T + " in 60000ms");
        m77787t0();
        Runnable runnable = new Runnable() { // from class: jl.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81139a.m77730a2();
            }
        };
        this.f81438J = runnable;
        this.f81437I.postDelayed(runnable, 60000L);
    }

    /* JADX INFO: renamed from: h1 */
    public void m77749h1(String str, String str2) {
        if (!C21295i.m99213b()) {
            C14997m.m77534d("WeChatMsgHelper", "wechat assistant disabled for this flavor, skip init");
            return;
        }
        if (this.f81459c) {
            C14997m.m77534d("WeChatMsgHelper", "already initialized, resend auth state");
            m77751h3(true);
            return;
        }
        if (this.f81461d) {
            C14997m.m77534d("WeChatMsgHelper", "init already in progress, skip");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WeChatMsgHelper", "init: mac is empty");
            return;
        }
        m77693M0();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f81436H;
        long j11 = jCurrentTimeMillis - j10;
        if (j10 <= 0 || j11 >= 5000) {
            this.f81436H = System.currentTimeMillis();
            this.f81449U = str;
            this.f81450V = str2;
            this.f81435G = 0;
            this.f81461d = true;
            m77778q3();
            if (TextUtils.isEmpty(str2)) {
                str2 = "cc2f4eward4tqcxv2";
            }
            WeChatHelper.Companion.get().setEnvironment(false).initCore(new InitBody(str, str2, ResultKt.QUERY_DEVICE_TYPE), new InterfaceC16571p() { // from class: jl.a1
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return this.f81122a.m77804x1((Integer) obj, (String) obj2);
                }
            }, new InterfaceC16556a() { // from class: jl.l1
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return this.f81308a.m77808y1();
                }
            });
            return;
        }
        long j12 = 5000 - j11;
        C14997m.m77534d("WeChatMsgHelper", "init throttled, retry in " + j12 + "ms");
        m77787t0();
        Runnable runnable = new Runnable() { // from class: jl.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81419a.m77800w1();
            }
        };
        this.f81438J = runnable;
        this.f81437I.postDelayed(runnable, j12);
    }

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ C20221e0 m77750h2(String str) {
        C14997m.m77531a("WeChatMsgHelper", "takeQRCode onLoginUserInfo: " + str);
        this.f81431C = true;
        this.f81453Y = false;
        m77799w0();
        m77807y0();
        SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
        m77760k3(1);
        m77711T0();
        if (!TextUtils.isEmpty(this.f81467g)) {
            m77771o3(this.f81467g);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: h3 */
    public void m77751h3(boolean z10) {
        C14997m.m77533c("WeChatMsgHelper", "sendAuthStateToWatch: authorized=" + z10 + ", initialized=" + this.f81459c + ", initializing=" + this.f81461d);
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(0);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setAuthState(!z10 ? 1 : 0);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: i1 */
    public boolean m77752i1() {
        return this.f81459c;
    }

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ C20221e0 m77753i2() {
        C14997m.m77533c("WeChatMsgHelper", "takeQRCode onLoginSuccessful");
        m77811z0();
        m77807y0();
        this.f81465f = true;
        m77737c3();
        m77740d3();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: i3 */
    public final void m77754i3(boolean z10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(4);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setResult(z10);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: j1 */
    public boolean m77755j1() {
        return this.f81461d;
    }

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ C20221e0 m77756j2(d dVar, Integer num) {
        C14997m.m77532b("WeChatMsgHelper", "takeQRCode onError: " + num);
        m77811z0();
        m77807y0();
        this.f81465f = false;
        this.f81453Y = false;
        if (num != null && num.intValue() == 9105) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f81482v || jCurrentTimeMillis - this.f81430B <= 60000) {
                this.f81482v = false;
                SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
                m77760k3(3);
            } else {
                this.f81482v = true;
                this.f81430B = jCurrentTimeMillis;
                m77707R2(dVar);
            }
        } else if (num != null && num.intValue() == 9104) {
            this.f81482v = false;
            if ("ONLINE".equals(this.f81455a)) {
                C14997m.m77533c("WeChatMsgHelper", "takeQRCode 9104 but accountState ONLINE: 按在线处理");
                this.f81465f = true;
                m77711T0();
                m77760k3(1);
                if (!TextUtils.isEmpty(this.f81467g)) {
                    m77771o3(this.f81467g);
                }
            } else if ("LOGGED_OUT".equals(this.f81455a)) {
                this.f81485y = true;
                m77743e3(dVar, 1000L, "accountState 已落定 LOGGED_OUT");
            } else {
                C14997m.m77534d("WeChatMsgHelper", "takeQRCode 9104: 状态未确认，等 accountState 落定（5s 窗口）");
                this.f81485y = true;
                m77743e3(dVar, 5000L, "5s 内状态未落定，按已退出处理");
            }
        } else if (num != null && num.intValue() == 9106) {
            this.f81482v = false;
            m77746f3(dVar);
        } else if (num == null || num.intValue() != 9107) {
            this.f81482v = false;
            SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
            m77760k3(3);
        } else {
            this.f81482v = false;
            if ("ONLINE".equals(this.f81455a) || m77717V0() != null) {
                C14997m.m77533c("WeChatMsgHelper", "takeQRCode 9107: SDK 保持已登录身份，按在线处理");
                this.f81465f = true;
                m77711T0();
                m77760k3(1);
                if (!TextUtils.isEmpty(this.f81467g)) {
                    m77771o3(this.f81467g);
                }
            } else {
                C14997m.m77532b("WeChatMsgHelper", "takeQRCode 9107 但无活跃登录记录，回登录失败");
                SliderVerificationReminderService.m67025o(MyApp.f69527f.m66896a());
                m77760k3(3);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: j3 */
    public void m77757j3(final int i10, String str, final long j10, String str2) {
        m77668D2(str, j10, str2);
        if (i10 != 0) {
            C14997m.m77534d("WeChatMsgHelper", "sendImageFromWatch: chatAppType=" + i10 + " 本期未实现，丢弃");
            C14946d0.m77414x().m77441f0(i10, j10, false);
            return;
        }
        File file = new File(str2 == null ? "" : str2);
        if (TextUtils.isEmpty(str) || !file.exists()) {
            C14997m.m77532b("WeChatMsgHelper", "sendImageFromWatch: contactId empty or file missing: " + str2);
            C14946d0.m77414x().m77441f0(i10, j10, false);
            return;
        }
        if (TextUtils.isEmpty(this.f81467g)) {
            C14997m.m77532b("WeChatMsgHelper", "sendImageFromWatch: currentUserId empty, 无法发送");
            C14946d0.m77414x().m77441f0(i10, j10, false);
            return;
        }
        try {
            WeChatHelper.Companion.get().sendImage(WxImageMessage.fromData(m77692L2(file), str), new InterfaceC16567l() { // from class: jl.d2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81173a.m77733b2(i10, j10, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.e2
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77582E(j10, i10, (String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "sendImageFromWatch error: " + e10.getMessage());
            C14946d0.m77414x().m77441f0(i10, j10, false);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final boolean m77758k1() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) MyApp.f69527f.m66896a().getSystemService("connectivity");
            return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "isNetworkAvailable error: " + e10.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: k2 */
    public final /* synthetic */ C20221e0 m77759k2() {
        C14997m.m77531a("WeChatMsgHelper", "takeQRCode onScan");
        m77807y0();
        m77760k3(2);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k3 */
    public void m77760k3(int i10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(1);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setLoginState(i10);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: l1 */
    public boolean m77761l1() {
        return this.f81435G == 2001;
    }

    /* JADX INFO: renamed from: l2 */
    public void m77762l2(final c cVar) {
        this.f81433E = true;
        try {
            WeChatHelper.Companion.get().exitAccountByWeChat(new InterfaceC16567l() { // from class: jl.y0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81613a.m77812z1(cVar, (String) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.z0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81621a.m77655A1(cVar, (Throwable) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "logoutAndNotifyWatch error: " + e10.getMessage());
            m77763l3(false);
            if (cVar != null) {
                cVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: l3 */
    public final void m77763l3(boolean z10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(5);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setResult(z10);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: m2 */
    public synchronized long[] m77764m2() {
        long jCurrentTimeMillis;
        jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = this.f81480t;
        if (jCurrentTimeMillis - j10 <= 100) {
            jCurrentTimeMillis = 101 + j10;
        }
        this.f81480t = jCurrentTimeMillis;
        return new long[]{jCurrentTimeMillis / 1000, C14969h.m77479m(jCurrentTimeMillis)};
    }

    /* JADX INFO: renamed from: m3 */
    public void m77765m3(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WeChatMsgHelper", "sendQRCodeToWatch: qrUrl is empty");
            return;
        }
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(2);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setLoginCode(str);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: n1 */
    public final /* synthetic */ C20221e0 m77766n1(String str) {
        C14997m.m77533c("WeChatMsgHelper", "exitAccountByWeChat success: " + str);
        m77666D0();
        m77702P2();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: n2 */
    public void m77767n2() {
        m77760k3(3);
    }

    /* JADX INFO: renamed from: n3 */
    public void m77768n3(String str, String str2, final e eVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C14997m.m77532b("WeChatMsgHelper", "sendText: text or toWxid empty");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        try {
            WeChatHelper.Companion.get().sendMessage(new MessageBody(str, str2, "", 1), new InterfaceC16567l() { // from class: jl.h1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77628i0(eVar, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.i1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77653z(eVar, (String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "sendText error: " + e10.getMessage());
            if (eVar != null) {
                eVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final /* synthetic */ C20221e0 m77769o1(Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "exitAccountByWeChat error: " + th2.getMessage());
        C21275b0.f103086a.m99175p("wechat_last_wxid", "");
        m77702P2();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: o2 */
    public void m77770o2() {
        boolean zIsEmpty;
        if (C21295i.m99213b()) {
            try {
                zIsEmpty = WeChatHelper.Companion.get().loggedInUsers().isEmpty();
            } catch (Exception unused) {
                zIsEmpty = TextUtils.isEmpty(C21275b0.f103086a.m99174n("wechat_last_wxid", ""));
            }
            boolean z10 = !zIsEmpty;
            if (this.f81465f || z10) {
                C14997m.m77533c("WeChatMsgHelper", "notifyUnbindLogoutToWatch: push not-logged-in + logout before unbind");
                m77760k3(0);
                m77763l3(true);
            }
        }
    }

    /* JADX INFO: renamed from: o3 */
    public void m77771o3(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77534d("WeChatMsgHelper", "sendUserIdToWatch: userId is empty");
            return;
        }
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(3);
        wCAppRepEvent.setChatAppType(0);
        wCAppRepEvent.setUserId(str);
        C14969h.m77475i(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: p1 */
    public final /* synthetic */ void m77772p1(WxMessage wxMessage) {
        C14997m.m77532b("WeChatMsgHelper", "downloadAndPushImageMessageToWatch: CDN 下载超时(30s), msgSeq=" + wxMessage.MsgSeq);
        m77660B2(wxMessage);
    }

    /* JADX INFO: renamed from: p2 */
    public final void m77773p2() {
        if (this.f81459c || this.f81461d || TextUtils.isEmpty(this.f81449U)) {
            return;
        }
        C14997m.m77533c("WeChatMsgHelper", "app foreground, retry init immediately");
        this.f81445Q = 0;
        m77787t0();
        m77802w3();
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: p3 */
    public void m77774p3(String str, int i10, String str2, final e eVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C14997m.m77532b("WeChatMsgHelper", "sendVoice: silkPath or toWxid empty");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            C14997m.m77532b("WeChatMsgHelper", "sendVoice: silk file not exists");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        try {
            WeChatHelper.Companion.get().sendVoice(WxVoiceMessage.fromData(m77692L2(file), i10, str2), new InterfaceC16567l() { // from class: jl.w0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77623g0(eVar, (Throwable) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.x0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C15020q2.m77605X(eVar, (String) obj);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "sendVoice error: " + e10.getMessage());
            if (eVar != null) {
                eVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m77775q0(WxLoginRecord wxLoginRecord) {
        if (wxLoginRecord == null || TextUtils.isEmpty(wxLoginRecord.wxid)) {
            return;
        }
        String str = wxLoginRecord.wxid;
        this.f81467g = str;
        C21275b0.f103086a.m99175p("wechat_last_wxid", str);
    }

    /* JADX INFO: renamed from: q1 */
    public final /* synthetic */ C20221e0 m77776q1(Runnable[] runnableArr, WxMessage wxMessage, Throwable th2) {
        this.f81437I.removeCallbacks(runnableArr[0]);
        C14997m.m77532b("WeChatMsgHelper", "downloadAndPushImageMessageToWatch: CDN 下载失败 msgSeq=" + wxMessage.MsgSeq + ", err=" + th2.getMessage());
        m77660B2(wxMessage);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: q2 */
    public final void m77777q2(final WxMessage wxMessage, final String str, String str2) {
        long[] jArrM77764m2 = m77764m2();
        final long j10 = jArrM77764m2[0];
        final long j11 = jArrM77764m2[1];
        String strM77719V2 = m77719V2(str2, j11);
        if (strM77719V2 == null) {
            m77660B2(wxMessage);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(MyApp.f69527f.m66896a().getCacheDir());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append("chat_image");
        sb2.append(str3);
        sb2.append("download_");
        sb2.append(j11);
        sb2.append(".jpg");
        String string = sb2.toString();
        if (!C14981j.f81277a.m77510b(strM77719V2, string)) {
            m77660B2(wxMessage);
            return;
        }
        final long length = new File(string).length();
        m77665C3(str, m77738d1(wxMessage), new Consumer() { // from class: jl.n1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f81398a.m77670E1(wxMessage, str, j10, length, j11, (String) obj);
            }
        });
        C14975i.f81224a.m77492l(string, j11, 0, "wechat_recv");
        C14997m.m77533c("WeChatMsgHelper", "onImageCdnDownloaded: 图片帧+推送已发 msgSeq=" + wxMessage.MsgSeq + ", imageId=" + j11 + ", size=" + length);
    }

    /* JADX INFO: renamed from: q3 */
    public final void m77778q3() {
        m77791u0();
        Runnable runnable = new Runnable() { // from class: jl.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81290a.m77736c2();
            }
        };
        this.f81439K = runnable;
        this.f81437I.postDelayed(runnable, 30000L);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046 A[PHI: r1 r5
      0x0046: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:18:0x0050, B:15:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v3 java.lang.String) binds: [B:18:0x0050, B:15:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: r0 */
    public final String m77779r0(WxMessage wxMessage) {
        String string;
        String str;
        MyApp myAppM66896a = MyApp.f69527f.m66896a();
        String str2 = wxMessage.messageKind;
        String str3 = "";
        if ("redPacket".equals(str2)) {
            string = myAppM66896a.getString(R.string.chat_placeholder_red_packet);
            WxRedPacketInfo wxRedPacketInfo = wxMessage.redPacket;
            if (wxRedPacketInfo != null) {
                str3 = wxRedPacketInfo.greeting;
            }
        } else if ("transfer".equals(str2)) {
            string = myAppM66896a.getString(R.string.chat_placeholder_transfer);
            WxTransferInfo wxTransferInfo = wxMessage.transfer;
            if (wxTransferInfo != null) {
                str3 = wxTransferInfo.amountText;
            }
        } else if ("document".equals(str2)) {
            string = myAppM66896a.getString(R.string.chat_placeholder_file);
            str = wxMessage.documentName;
            if (str != null) {
                str3 = str;
            }
        } else {
            string = myAppM66896a.getString(R.string.chat_placeholder_app_message);
            str = wxMessage.appMsgTitle;
            if (str != null) {
                str3 = str;
            }
        }
        return TextUtils.isEmpty(str3) ? string : myAppM66896a.getString(R.string.chat_placeholder_with_detail, string, str3);
    }

    /* JADX INFO: renamed from: r1 */
    public final /* synthetic */ C20221e0 m77780r1(Runnable[] runnableArr, WxMessage wxMessage, String str, String str2) {
        this.f81437I.removeCallbacks(runnableArr[0]);
        m77777q2(wxMessage, str, str2);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: r2 */
    public final void m77781r2() {
        if (this.f81441M) {
            if (this.f81444P <= 0 || System.currentTimeMillis() - this.f81444P >= 3000) {
                this.f81445Q = 0;
                m77802w3();
                C14997m.m77533c("WeChatMsgHelper", "network restored, retry init in 10000ms");
                m77734b3(10000L);
                return;
            }
            int i10 = this.f81445Q + 1;
            this.f81445Q = i10;
            if (i10 > 5) {
                C14997m.m77532b("WeChatMsgHelper", "instant-fire restore x" + this.f81445Q + ", stop init retry until foreground or real network change");
                return;
            }
            m77802w3();
            long jMin = Math.min(30000 << (this.f81445Q - 1), 300000L);
            C14997m.m77534d("WeChatMsgHelper", "instant-fire restore #" + this.f81445Q + " (uid-limited in background?), retry init in " + jMin + "ms");
            m77734b3(jMin);
        }
    }

    /* JADX INFO: renamed from: r3 */
    public final void m77782r3() {
        m77807y0();
        Runnable runnable = new Runnable() { // from class: jl.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f81424a.m77739d2();
            }
        };
        this.f81458b0 = runnable;
        this.f81437I.postDelayed(runnable, 250000L);
    }

    /* JADX INFO: renamed from: s0 */
    public final String m77783s0(WxMessage wxMessage, String str, String str2) {
        boolean zEquals;
        if (!TextUtils.isEmpty(str2) && str.endsWith("@chatroom")) {
            if (TextUtils.isEmpty(this.f81467g) || !(TextUtils.equals(wxMessage.fromUserName, this.f81467g) || TextUtils.equals(wxMessage.toUserName, this.f81467g))) {
                Integer num = wxMessage.isReceive;
                zEquals = num == null || num.intValue() != 1;
            } else {
                zEquals = TextUtils.equals(wxMessage.fromUserName, this.f81467g);
            }
            if (!zEquals) {
                String strM77724Y0 = m77724Y0(wxMessage);
                if (!TextUtils.isEmpty(strM77724Y0)) {
                    return strM77724Y0 + ": " + str2;
                }
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: s1 */
    public final /* synthetic */ C20221e0 m77784s1(WxMessage wxMessage, long j10, String str, String str2) {
        C14997m.m77531a("WeChatMsgHelper", "downloadAndPushVoiceFile: downloaded msgSeq=" + wxMessage.MsgSeq + ", path=" + str2);
        String strM77669E0 = m77669E0(str2, j10);
        if (strM77669E0 != null) {
            C15007o.m77570b(new C16506e0(0, str, m77738d1(wxMessage), wxMessage.MsgSeq.longValue(), strM77669E0, System.currentTimeMillis()));
            C15002n.f81319a.m77548m(strM77669E0, j10, 0, "wechat");
            return C20221e0.f100007a;
        }
        C14997m.m77532b("WeChatMsgHelper", "downloadAndPushVoiceFile: copy fail msgSeq=" + wxMessage.MsgSeq);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: s2 */
    public void m77785s2(String str, String str2) {
        this.f81455a = str == null ? "" : str;
        C14997m.m77531a("WeChatMsgHelper", "accountState: status=" + str + ", wxid=" + str2 + ", initialized=" + this.f81459c + ", loggedIn=" + this.f81465f);
        if (this.f81459c) {
            if (!"ONLINE".equals(str)) {
                if ("LOGGED_OUT".equals(str)) {
                    if (this.f81485y) {
                        C14997m.m77533c("WeChatMsgHelper", "accountState 落定 LOGGED_OUT：9104 等待结束，立即重试取码");
                        m77803x0();
                        m77743e3(this.f81432D, 1000L, "accountState 落定 LOGGED_OUT");
                    }
                    if (!this.f81465f || System.currentTimeMillis() - this.f81457b < 10000) {
                        return;
                    }
                    C14997m.m77534d("WeChatMsgHelper", "accountState LOGGED_OUT: 按账号失效处理");
                    m77741e1();
                    return;
                }
                return;
            }
            m77803x0();
            if (this.f81465f) {
                return;
            }
            C14997m.m77533c("WeChatMsgHelper", "accountState ONLINE: 纠正登录态并回设备在线");
            this.f81465f = true;
            this.f81453Y = false;
            m77799w0();
            m77711T0();
            m77760k3(1);
            if (TextUtils.isEmpty(this.f81467g)) {
                return;
            }
            m77771o3(this.f81467g);
        }
    }

    /* JADX INFO: renamed from: s3 */
    public final void m77786s3(final d dVar) {
        m77811z0();
        Runnable runnable = new Runnable() { // from class: jl.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f81171a.m77745f2(dVar);
            }
        };
        this.f81454Z = runnable;
        this.f81437I.postDelayed(runnable, 12000L);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m77787t0() {
        Runnable runnable = this.f81438J;
        if (runnable != null) {
            this.f81437I.removeCallbacks(runnable);
            this.f81438J = null;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final /* synthetic */ C20221e0 m77788t1(Throwable th2) {
        C14997m.m77532b("WeChatMsgHelper", "fetchContactsList error: " + th2.getMessage());
        m77726Y2();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t2 */
    public final String m77789t2(JsonObject jsonObject, String str) {
        try {
            if (jsonObject.has(str) && !jsonObject.get(str).isJsonNull()) {
                return jsonObject.get(str).getAsString();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: t3 */
    public final void m77790t3() {
        try {
            MediaPlayer mediaPlayer = this.f81468h;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    this.f81468h.stop();
                }
                this.f81468h.release();
                this.f81468h = null;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "stopVoice error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m77791u0() {
        Runnable runnable = this.f81439K;
        if (runnable != null) {
            this.f81437I.removeCallbacks(runnable);
            this.f81439K = null;
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final /* synthetic */ C20221e0 m77792u1(String str) {
        C14997m.m77531a("WeChatMsgHelper", "fetchContactsList: " + str);
        m77797v2(str);
        m77726Y2();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u2 */
    public final String m77793u2(String str) {
        try {
            JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
            String[] strArr = {"NickName", "nickName", "ChatRoomName", "chatroomName", "name", "Name"};
            for (int i10 = 0; i10 < 6; i10++) {
                String strM77593N2 = m77593N2(asJsonObject.get(strArr[i10]));
                if (!TextUtils.isEmpty(strM77593N2)) {
                    return strM77593N2;
                }
            }
            JsonElement jsonElement = asJsonObject.get("Data");
            if (jsonElement == null || !jsonElement.isJsonObject()) {
                return null;
            }
            String[] strArr2 = {"NickName", "nickName", "ChatRoomName", "chatroomName", "name", "Name"};
            for (int i11 = 0; i11 < 6; i11++) {
                String strM77593N3 = m77593N2(jsonElement.getAsJsonObject().get(strArr2[i11]));
                if (!TextUtils.isEmpty(strM77593N3)) {
                    return strM77593N3;
                }
            }
            JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("ContactList");
            if (jsonElement2 == null || !jsonElement2.isJsonArray() || jsonElement2.getAsJsonArray().size() <= 0) {
                return null;
            }
            JsonElement jsonElement3 = jsonElement2.getAsJsonArray().get(0);
            if (!jsonElement3.isJsonObject()) {
                return null;
            }
            String[] strArr3 = {"NickName", "nickName", "ChatRoomName", "chatroomName", "name", "Name"};
            for (int i12 = 0; i12 < 6; i12++) {
                String strM77593N4 = m77593N2(jsonElement3.getAsJsonObject().get(strArr3[i12]));
                if (!TextUtils.isEmpty(strM77593N4)) {
                    return strM77593N4;
                }
            }
            return null;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "parseGroupName error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: u3 */
    public void m77794u3(d dVar) {
        this.f81456a0 = 0;
        this.f81483w = false;
        m77803x0();
        m77742e2(dVar);
    }

    /* JADX INFO: renamed from: v0 */
    public void m77795v0() {
        this.f81465f = false;
        this.f81467g = "";
        this.f81481u = "";
        this.f81469i.clear();
        m77662C0();
        this.f81453Y = false;
        m77754i3(true);
    }

    /* JADX INFO: renamed from: v1 */
    public final /* synthetic */ void m77796v1() {
        this.f81438J = null;
        if (this.f81459c || this.f81461d) {
            return;
        }
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m77797v2(String str) {
        try {
            m77657A3(JsonParser.parseString(str));
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "parseGroupsFromContacts error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: v3, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m77742e2(final d dVar) {
        if (!this.f81459c) {
            C14997m.m77532b("WeChatMsgHelper", "takeQRCode: sdk not initialized");
            return;
        }
        this.f81431C = false;
        this.f81432D = dVar;
        m77799w0();
        m77807y0();
        this.f81453Y = true;
        m77786s3(dVar);
        try {
            String strM99174n = C21275b0.f103086a.m99174n("wechat_last_wxid", "");
            StringBuilder sb2 = new StringBuilder("takeQRCode with cached wxid: ");
            sb2.append(TextUtils.isEmpty(strM99174n) ? "(null)" : strM99174n);
            C14997m.m77531a("WeChatMsgHelper", sb2.toString());
            WeChatHelper weChatHelper = WeChatHelper.Companion.get();
            if (TextUtils.isEmpty(strM99174n)) {
                strM99174n = null;
            }
            weChatHelper.takeQRCode(strM99174n, new InterfaceC16567l() { // from class: jl.f0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81197a.m77747g2(dVar, (String) obj);
                }
            }, new InterfaceC16567l() { // from class: jl.g0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81215a.m77750h2((String) obj);
                }
            }, new InterfaceC16556a() { // from class: jl.h0
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return this.f81220a.m77753i2();
                }
            }, new InterfaceC16567l() { // from class: jl.i0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return this.f81269a.m77756j2(dVar, (Integer) obj);
                }
            }, new InterfaceC16556a() { // from class: jl.j0
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return this.f81279a.m77759k2();
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "takeQRCode error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m77799w0() {
        Runnable runnable = this.f81452X;
        if (runnable != null) {
            this.f81434F.removeCallbacks(runnable);
            this.f81452X = null;
        }
    }

    /* JADX INFO: renamed from: w1 */
    public final /* synthetic */ void m77800w1() {
        this.f81438J = null;
        if (this.f81459c || this.f81461d) {
            return;
        }
        m77749h1(this.f81449U, this.f81450V);
    }

    /* JADX INFO: renamed from: w2 */
    public final String m77801w2(String str, String str2) {
        try {
            JsonElement string = JsonParser.parseString(str);
            String strM77661B3 = m77661B3(string, str2, true);
            return !TextUtils.isEmpty(strM77661B3) ? strM77661B3 : m77661B3(string, str2, false);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "parsePeerNick error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: w3 */
    public final void m77802w3() {
        this.f81441M = false;
        ConnectivityManager.NetworkCallback networkCallback = this.f81443O;
        this.f81443O = null;
        ConnectivityManager connectivityManager = this.f81442N;
        if (connectivityManager == null || networkCallback == null) {
            return;
        }
        try {
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "unregisterNetworkCallback error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m77803x0() {
        Runnable runnable = this.f81429A;
        if (runnable != null) {
            this.f81437I.removeCallbacks(runnable);
            this.f81429A = null;
        }
        this.f81486z = false;
        this.f81485y = false;
    }

    /* JADX INFO: renamed from: x1 */
    public final /* synthetic */ C20221e0 m77804x1(Integer num, String str) {
        this.f81461d = false;
        m77791u0();
        this.f81435G = num.intValue();
        C14997m.m77532b("WeChatMsgHelper", "initCore onError: " + num + " / " + str);
        if (this.f81463e) {
            this.f81463e = false;
            C21275b0.f103086a.m99175p("wechat_last_wxid", "");
            m77702P2();
            return C20221e0.f100007a;
        }
        if (num.intValue() == 2001) {
            C14997m.m77534d("WeChatMsgHelper", "initCore 2001 未授权，立即下发并停止重试");
            m77787t0();
            this.f81440L = 0;
            this.f81448T = 0;
            m77751h3(false);
            return C20221e0.f100007a;
        }
        m77744f1("onError " + num + WatchConstant.FAT_FS_ROOT + str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: x2 */
    public final C15424a m77805x2(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
            String strM77606X0 = m77606X0(asJsonObject, "qrUrl", "QrUrl");
            if (TextUtils.isEmpty(strM77606X0)) {
                return ((C15425b) new Gson().fromJson(str, C15425b.class)).m79828a();
            }
            C15424a c15424a = new C15424a();
            c15424a.m79827c(strM77606X0);
            c15424a.m79826b(m77606X0(asJsonObject, "qrBase64", "QrBase64"));
            return c15424a;
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "parseQRResult error: " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: x3 */
    public final void m77806x3(final WxMessage wxMessage) {
        if (wxMessage == null || TextUtils.isEmpty(wxMessage.fromUserName) || TextUtils.isEmpty(wxMessage.toUserName) || TextUtils.isEmpty(wxMessage.senderWxid) || TextUtils.equals(wxMessage.senderWxid, this.f81467g) || TextUtils.isEmpty(wxMessage.senderNickName)) {
            return;
        }
        this.f81469i.computeIfAbsent(wxMessage.senderWxid, new Function() { // from class: jl.o0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return wxMessage.senderNickName;
            }
        });
    }

    /* JADX INFO: renamed from: y0 */
    public final void m77807y0() {
        Runnable runnable = this.f81458b0;
        if (runnable != null) {
            this.f81437I.removeCallbacks(runnable);
            this.f81458b0 = null;
        }
    }

    /* JADX INFO: renamed from: y1 */
    public final /* synthetic */ C20221e0 m77808y1() {
        this.f81461d = false;
        m77791u0();
        m77787t0();
        this.f81440L = 0;
        this.f81448T = 0;
        this.f81445Q = 0;
        C14997m.m77533c("WeChatMsgHelper", "initCore onSuccess");
        this.f81459c = true;
        if (this.f81463e) {
            this.f81463e = false;
            m77678H0();
            return C20221e0.f100007a;
        }
        m77699O2();
        m77751h3(true);
        Runnable runnable = this.f81451W;
        this.f81451W = null;
        if (runnable != null) {
            runnable.run();
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y2 */
    public final void m77809y2(String str) {
        m77790t3();
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f81468h = mediaPlayer;
            mediaPlayer.setDataSource(str);
            this.f81468h.prepare();
            this.f81468h.start();
            this.f81468h.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: jl.s0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    this.f81501a.m77673F1(mediaPlayer2);
                }
            });
        } catch (IOException e10) {
            C14997m.m77532b("WeChatMsgHelper", "playMp3 error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: y3 */
    public final void m77810y3() {
        if (this.f81441M) {
            return;
        }
        if (this.f81442N == null) {
            this.f81442N = (ConnectivityManager) MyApp.f69527f.m66896a().getSystemService("connectivity");
        }
        if (this.f81442N == null) {
            C14997m.m77532b("WeChatMsgHelper", "waitForNetworkRestore: ConnectivityManager unavailable");
            return;
        }
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
        a aVar = new a();
        try {
            this.f81442N.registerNetworkCallback(networkRequestBuild, aVar);
            this.f81443O = aVar;
            this.f81444P = System.currentTimeMillis();
            this.f81441M = true;
            C14997m.m77533c("WeChatMsgHelper", "waiting for network restore to retry init");
        } catch (Exception e10) {
            C14997m.m77532b("WeChatMsgHelper", "registerNetworkCallback error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m77811z0() {
        Runnable runnable = this.f81454Z;
        if (runnable != null) {
            this.f81437I.removeCallbacks(runnable);
            this.f81454Z = null;
        }
    }

    /* JADX INFO: renamed from: z1 */
    public final /* synthetic */ C20221e0 m77812z1(c cVar, String str) {
        C14997m.m77533c("WeChatMsgHelper", "logout success: " + str);
        this.f81465f = false;
        this.f81467g = "";
        this.f81481u = "";
        this.f81469i.clear();
        m77662C0();
        this.f81453Y = false;
        m77763l3(true);
        if (cVar != null) {
            cVar.onResult(true);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z2 */
    public void m77813z2(String str, long j10) {
        C16506e0 c16506e0M77569a = C15007o.m77569a(str, j10);
        if (c16506e0M77569a != null && !TextUtils.isEmpty(c16506e0M77569a.m82965d())) {
            m77809y2(c16506e0M77569a.m82965d());
            return;
        }
        C14997m.m77532b("WeChatMsgHelper", "playVoice: not found fromUserName=" + str + ", msgSeq=" + j10);
    }

    /* JADX INFO: renamed from: z3 */
    public final void m77814z3(JsonElement jsonElement, Map<String, String> map) {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return;
        }
        if (!jsonElement.isJsonObject()) {
            if (jsonElement.isJsonArray()) {
                Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                while (it.hasNext()) {
                    m77814z3(it.next(), map);
                }
                return;
            }
            return;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        String strM77700P0 = m77700P0(asJsonObject, "UserName", "userName", "username", "wxid", "Wxid");
        if (!TextUtils.isEmpty(strM77700P0)) {
            String strM77700P1 = m77700P0(asJsonObject, "RemarkName", "remarkName", "Remark", "remark");
            String strM77700P2 = m77700P0(asJsonObject, "NickName", "nickName", "Nick", "nick", "DisplayName", "displayName", "displayname");
            if (TextUtils.isEmpty(strM77700P1)) {
                strM77700P1 = strM77700P2;
            }
            if (!TextUtils.isEmpty(strM77700P1)) {
                map.put(strM77700P0, strM77700P1);
            }
        }
        Iterator<Map.Entry<String, JsonElement>> it2 = asJsonObject.entrySet().iterator();
        while (it2.hasNext()) {
            m77814z3(it2.next().getValue(), map);
        }
    }
}
