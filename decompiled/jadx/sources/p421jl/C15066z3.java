package p421jl;

import android.app.Activity;
import android.app.Application;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.qix.library.bean.WCAppRepEvent;
import com.qix.library.bean.WCAppSendMsgBean;
import com.qix.library.bean.WeChatMsgType;
import com.qix.library.sdk.BTCommandManager;
import com.watchchat.whatsapp.sdk.WaAuthorizationStatus;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import com.watchchat.whatsapp.sdk.WaExistingSessionSnapshot;
import com.watchchat.whatsapp.sdk.WaExitResult;
import com.watchchat.whatsapp.sdk.compat.SDKEventListener;
import com.watchchat.whatsapp.sdk.compat.SDKInitCallback;
import com.watchchat.whatsapp.sdk.compat.SDKUserInfo;
import com.watchchat.whatsapp.sdk.compat.WatchChatSDKClient;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import nl.C16506e0;
import org.bouncycastle.i18n.TextBundle;
import p789zl.C21275b0;
import p789zl.C21295i;

/* JADX INFO: renamed from: jl.z3 */
/* JADX INFO: loaded from: classes5.dex */
public class C15066z3 {

    /* JADX INFO: renamed from: W */
    public static final long[] f81627W = {5000, BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS, 30000};

    /* JADX INFO: renamed from: X */
    public static volatile C15066z3 f81628X;

    /* JADX INFO: renamed from: A */
    public Runnable f81629A;

    /* JADX INFO: renamed from: B */
    public long f81630B;

    /* JADX INFO: renamed from: C */
    public volatile boolean f81631C;

    /* JADX INFO: renamed from: D */
    public volatile e f81632D;

    /* JADX INFO: renamed from: E */
    public ConnectivityManager.NetworkCallback f81633E;

    /* JADX INFO: renamed from: F */
    public boolean f81634F;

    /* JADX INFO: renamed from: G */
    public int f81635G;

    /* JADX INFO: renamed from: H */
    public Runnable f81636H;

    /* JADX INFO: renamed from: I */
    public Runnable f81637I;

    /* JADX INFO: renamed from: J */
    public final Map<String, String> f81638J;

    /* JADX INFO: renamed from: K */
    public final Map<String, String> f81639K;

    /* JADX INFO: renamed from: L */
    public final Map<String, String> f81640L;

    /* JADX INFO: renamed from: M */
    public volatile boolean f81641M;

    /* JADX INFO: renamed from: N */
    public volatile long f81642N;

    /* JADX INFO: renamed from: O */
    public final C14980i4 f81643O;

    /* JADX INFO: renamed from: P */
    public ExecutorService f81644P;

    /* JADX INFO: renamed from: Q */
    public final Object f81645Q;

    /* JADX INFO: renamed from: R */
    public ExecutorService f81646R;

    /* JADX INFO: renamed from: S */
    public final Object f81647S;

    /* JADX INFO: renamed from: T */
    public final SDKEventListener f81648T;

    /* JADX INFO: renamed from: U */
    public long f81649U;

    /* JADX INFO: renamed from: V */
    public int f81650V;

    /* JADX INFO: renamed from: c */
    public Runnable f81653c;

    /* JADX INFO: renamed from: h */
    public MediaPlayer f81658h;

    /* JADX INFO: renamed from: i */
    public volatile f f81659i;

    /* JADX INFO: renamed from: l */
    public volatile boolean f81662l;

    /* JADX INFO: renamed from: m */
    public volatile int f81663m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f81664n;

    /* JADX INFO: renamed from: s */
    public WatchChatSDKClient f81669s;

    /* JADX INFO: renamed from: t */
    public final Handler f81670t;

    /* JADX INFO: renamed from: u */
    public String f81671u;

    /* JADX INFO: renamed from: v */
    public String f81672v;

    /* JADX INFO: renamed from: w */
    public int f81673w;

    /* JADX INFO: renamed from: x */
    public int f81674x;

    /* JADX INFO: renamed from: y */
    public volatile long f81675y;

    /* JADX INFO: renamed from: z */
    public Runnable f81676z;

    /* JADX INFO: renamed from: a */
    public boolean f81651a = false;

    /* JADX INFO: renamed from: b */
    public boolean f81652b = false;

    /* JADX INFO: renamed from: d */
    public boolean f81654d = false;

    /* JADX INFO: renamed from: e */
    public boolean f81655e = false;

    /* JADX INFO: renamed from: f */
    public String f81656f = "";

    /* JADX INFO: renamed from: g */
    public String f81657g = "";

    /* JADX INFO: renamed from: j */
    public final AtomicLong f81660j = new AtomicLong(m77915g2());

    /* JADX INFO: renamed from: k */
    public final AtomicBoolean f81661k = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    public final AtomicBoolean f81665o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    public volatile long f81666p = 0;

    /* JADX INFO: renamed from: q */
    public final Map<String, Long> f81667q = new ConcurrentHashMap();

    /* JADX INFO: renamed from: r */
    public final Map<String, Long> f81668r = new ConcurrentHashMap();

    /* JADX INFO: renamed from: jl.z3$a */
    public class a implements SDKInitCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f81677a;

        public a(String str) {
            this.f81677a = str;
        }

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ void m78064b(WatchChatSDKClient watchChatSDKClient) {
            try {
                WaExistingSessionSnapshot waExistingSessionSnapshotM77958A1 = C15066z3.this.m77958A1(watchChatSDKClient);
                if (waExistingSessionSnapshotM77958A1 != null && waExistingSessionSnapshotM77958A1.state == WaExistingSessionSnapshot.State.AUTHENTICATED && !waExistingSessionSnapshotM77958A1.strictNoPairing) {
                    C15066z3.this.m77978N2(watchChatSDKClient);
                }
            } catch (Exception e10) {
                C14997m.m77534d("WhatsAppMsgHelper", "pre-logout restore error: " + C15066z3.m77886Q2(e10));
            }
            C15066z3.this.m77971H2();
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKInitCallback
        public void onError(String str) {
            C15066z3.this.f81652b = false;
            C15066z3.this.m77999X0();
            C14997m.m77532b("WhatsAppMsgHelper", "auth onError: " + str);
            if (!C15066z3.m77875L1(str) || TextUtils.isEmpty(C15066z3.this.f81671u)) {
                C15066z3.this.m78056w1("onError " + str);
                return;
            }
            C15066z3.this.m78039n1();
            C15066z3.this.f81673w = 0;
            C15066z3.this.m77995V2(false);
            C15066z3.this.m77992U2();
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKInitCallback
        public void onSuccess(int i10) {
            C15066z3.this.f81652b = false;
            C15066z3.this.m77999X0();
            C15066z3.this.m77996W0();
            C15066z3.this.f81673w = 0;
            C15066z3.this.f81674x = 0;
            C14997m.m77533c("WhatsAppMsgHelper", "auth onSuccess: code=" + i10);
            C15066z3.this.f81669s = WatchChatSDKClient.getInstanceForMac(this.f81677a);
            if (C15066z3.this.f81669s == null) {
                C14997m.m77532b("WhatsAppMsgHelper", "auth onSuccess but client is null");
                C15066z3.this.m78056w1("client null after onSuccess");
                return;
            }
            C15066z3.this.f81651a = true;
            C15066z3.this.f81675y = 0L;
            C15066z3.this.f81669s.setEventListener(C15066z3.this.f81648T);
            C15066z3.this.m77995V2(true);
            C15066z3.this.m78027h2("init");
            boolean z10 = C15066z3.this.f81631C;
            C15066z3 c15066z3 = C15066z3.this;
            if (z10) {
                c15066z3.f81631C = false;
                C14997m.m77533c("WhatsAppMsgHelper", "auth onSuccess: pending logout requested, restore session then logout");
                final WatchChatSDKClient watchChatSDKClient = C15066z3.this.f81669s;
                C15066z3.this.m77982P2(new Runnable() { // from class: jl.y3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81617a.m78064b(watchChatSDKClient);
                    }
                });
                return;
            }
            Runnable runnable = c15066z3.f81653c;
            C15066z3.this.f81653c = null;
            C15066z3 c15066z4 = C15066z3.this;
            c15066z4.m77976M2(c15066z4.f81669s, runnable);
        }
    }

    /* JADX INFO: renamed from: jl.z3$b */
    public class b extends ConnectivityManager.NetworkCallback {
        public b() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (!networkCapabilities.hasCapability(16) || C15066z3.this.f81651a || C15066z3.this.f81652b || C15066z3.this.f81676z != null || TextUtils.isEmpty(C15066z3.this.f81671u)) {
                return;
            }
            C14997m.m77534d("WhatsAppMsgHelper", "network validated with no pending retry, schedule init in 10000ms");
            C15066z3.this.m77987S2(10000L);
        }
    }

    /* JADX INFO: renamed from: jl.z3$c */
    public class c implements Application.ActivityLifecycleCallbacks {
        public c() {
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
            C15066z3 c15066z3 = C15066z3.this;
            int i10 = c15066z3.f81635G;
            c15066z3.f81635G = i10 + 1;
            if (i10 == 0) {
                C15066z3.this.m78042o2();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (C15066z3.this.f81635G > 0) {
                C15066z3.this.f81635G--;
            }
        }
    }

    /* JADX INFO: renamed from: jl.z3$d */
    public class d implements SDKEventListener {
        public d() {
        }

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ void m78073i() {
            if (TextUtils.isEmpty(C15066z3.this.f81656f)) {
                return;
            }
            C15066z3 c15066z3 = C15066z3.this;
            c15066z3.m78012b3(c15066z3.f81656f);
        }

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ void m78074j() {
            if (TextUtils.isEmpty(C15066z3.this.f81656f)) {
                return;
            }
            C15066z3 c15066z3 = C15066z3.this;
            c15066z3.m78012b3(c15066z3.f81656f);
        }

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ void m78075k(String str) {
            C15066z3.this.m78007Z2(str);
        }

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ void m78076l(f fVar) {
            C15066z3.this.m78016d2(fVar);
        }

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ void m78077m(String str) {
            C15066z3.this.m78007Z2(str);
        }

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ void m78078n(String str) {
            C15066z3.this.m78007Z2(str);
        }

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ void m78079o() {
            C15066z3.this.m78016d2(new f() { // from class: jl.h4
                @Override // p421jl.C15066z3.f
                /* JADX INFO: renamed from: a */
                public final void mo77392a(String str) {
                    this.f81223a.m78078n(str);
                }
            });
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onConnectionStateChanged(boolean z10) {
            C14997m.m77531a("WhatsAppMsgHelper", "onConnectionStateChanged: " + z10);
            C15066z3 c15066z3 = C15066z3.this;
            if (z10) {
                c15066z3.m78005Z0();
            } else if (c15066z3.f81654d) {
                C15066z3.this.m77989T2();
            }
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onContactsResult(boolean z10, String str, String str2) {
            if (z10) {
                C15066z3.this.m78045q2(str);
                return;
            }
            C14997m.m77534d("WhatsAppMsgHelper", "onContactsResult: failed, error=" + str2);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onExistingSession(WaExistingSessionSnapshot waExistingSessionSnapshot) {
            WaExistingSessionSnapshot.State state = waExistingSessionSnapshot == null ? null : waExistingSessionSnapshot.state;
            C14997m.m77533c("WhatsAppMsgHelper", "onExistingSession: state=" + state);
            if (state == WaExistingSessionSnapshot.State.REVOKED) {
                if (C15066z3.this.f81654d) {
                    C15066z3.this.m78017d3("onExistingSession");
                }
            } else {
                if (state != WaExistingSessionSnapshot.State.AUTHENTICATED || C15066z3.this.f81654d) {
                    return;
                }
                C15066z3.this.f81654d = true;
                C15066z3.this.f81655e = true;
                C15066z3.m77923j2(true);
                C15066z3.this.m78001X2(1);
                C15066z3.this.m78041o1(new Runnable() { // from class: jl.a4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81124a.m78073i();
                    }
                });
            }
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onLinkedDevicesResult(boolean z10, String str, String str2) {
            C14997m.m77531a("WhatsAppMsgHelper", "onLinkedDevicesResult: " + z10);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onLogError(String str) {
            C14997m.m77532b("WhatsAppMsgHelper", "sdk error: " + str);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onLogWarn(String str) {
            C14997m.m77534d("WhatsAppMsgHelper", "sdk warn: " + str);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onLoginResult(boolean z10, String str) {
            C14997m.m77533c("WhatsAppMsgHelper", "onLoginResult: " + z10 + " / " + str);
            C15066z3 c15066z3 = C15066z3.this;
            if (z10) {
                c15066z3.m78008a1();
                C15066z3.this.f81654d = true;
                C15066z3.this.f81655e = true;
                C15066z3.m77923j2(true);
                C15066z3.m77903b1();
                C15066z3.this.f81659i = null;
                C15066z3.this.m78001X2(1);
                C15066z3.this.m78027h2("login");
                C15066z3.this.m78041o1(new Runnable() { // from class: jl.f4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81211a.m78074j();
                    }
                });
                C15066z3.this.m77968F2("login result");
                return;
            }
            if (c15066z3.m77972K1(str)) {
                return;
            }
            boolean zM77960B1 = C15066z3.this.m77960B1(str);
            C15066z3 c15066z4 = C15066z3.this;
            if (zM77960B1) {
                c15066z4.m78008a1();
                C15066z3.this.m78020e3();
                return;
            }
            boolean zM77857F1 = C15066z3.m77857F1(c15066z4.f81655e, z10, str);
            C15066z3 c15066z5 = C15066z3.this;
            if (zM77857F1) {
                c15066z5.m78017d3("onLoginResult");
                return;
            }
            c15066z5.m78008a1();
            C15066z3.this.f81654d = false;
            C15066z3.this.f81659i = null;
            C15066z3.this.m78001X2("NEEDS_LOGIN".equals(str) ? 0 : 3);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onLogoutResult(boolean z10, String str) {
            C14997m.m77533c("WhatsAppMsgHelper", "onLogoutResult: " + z10 + " / " + str);
            boolean zM77865I1 = C15066z3.m77865I1(str);
            C15066z3.m77923j2(false);
            C15066z3 c15066z3 = C15066z3.this;
            if (zM77865I1) {
                c15066z3.f81650V = 0;
            } else {
                c15066z3.m77985R2();
            }
            if (z10 && !zM77865I1) {
                C14997m.m77534d("WhatsAppMsgHelper", "onLogoutResult: local logout done but remote unlink NOT confirmed, user should verify linked devices on phone");
            }
            C15066z3.this.f81654d = false;
            C15066z3.this.f81655e = false;
            C15066z3.this.f81656f = "";
            C15066z3.this.f81657g = "";
            if (C15066z3.this.f81665o.compareAndSet(true, false)) {
                C14997m.m77533c("WhatsAppMsgHelper", "deleted device recovery: session cleared, re-init then re-login for fresh QR");
                final f fVar = C15066z3.this.f81659i != null ? C15066z3.this.f81659i : new f() { // from class: jl.b4
                    @Override // p421jl.C15066z3.f
                    /* JADX INFO: renamed from: a */
                    public final void mo77392a(String str2) {
                        this.f81136a.m78075k(str2);
                    }
                };
                C15066z3.this.f81653c = new Runnable() { // from class: jl.c4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81144a.m78076l(fVar);
                    }
                };
                C15066z3.this.m77967E2();
                if (!TextUtils.isEmpty(C15066z3.this.f81671u)) {
                    C15066z3 c15066z4 = C15066z3.this;
                    c15066z4.m78061z1(c15066z4.f81671u, C15066z3.this.f81672v);
                    return;
                } else {
                    C14997m.m77532b("WhatsAppMsgHelper", "deleted device recovery: no init mac, abort");
                    C15066z3.this.f81653c = null;
                    C15066z3.this.f81659i = null;
                    C15066z3.this.m78001X2(3);
                    return;
                }
            }
            e eVar = C15066z3.this.f81632D;
            C15066z3.this.f81632D = null;
            boolean z11 = z10 && zM77865I1;
            C15066z3.this.m78004Y2(5, z11);
            if (eVar != null) {
                eVar.mo77844a(z11);
            }
            if (!z11 || eVar == null || C15066z3.this.f81669s == null || !C15066z3.this.f81661k.compareAndSet(false, true)) {
                if (z11) {
                    C14997m.m77532b("WhatsAppMsgHelper", "logout success but client null or login in flight, skip auto re-login");
                }
                C15066z3.this.m78018e1();
                return;
            }
            C15066z3.this.f81654d = false;
            C15066z3.this.f81656f = "";
            C15066z3.this.f81657g = "";
            C15066z3.this.f81659i = new f() { // from class: jl.d4
                @Override // p421jl.C15066z3.f
                /* JADX INFO: renamed from: a */
                public final void mo77392a(String str2) {
                    this.f81178a.m78077m(str2);
                }
            };
            C15066z3.this.f81662l = false;
            C15066z3.this.m78025g3();
            final WatchChatSDKClient watchChatSDKClient = C15066z3.this.f81669s;
            new Thread(new Runnable() { // from class: jl.e4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81195a.m78080p(watchChatSDKClient);
                }
            }, "whatsapp-relogin-after-logout").start();
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onMessageHistoryLoaded(String str, boolean z10, String str2) {
            C14997m.m77531a("WhatsAppMsgHelper", "onMessageHistoryLoaded: " + str + " / " + z10);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onMessageStatusUpdated(String str, String str2, String str3) {
            C14997m.m77531a("WhatsAppMsgHelper", "onMessageStatusUpdated: " + str + " / " + str3);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onNewMessage(String str, String str2) {
            StringBuilder sb2 = new StringBuilder("onNewMessage: chatJID=");
            sb2.append(str);
            sb2.append(", jsonLen=");
            sb2.append(str2 == null ? 0 : str2.length());
            C14997m.m77531a("WhatsAppMsgHelper", sb2.toString());
            C15066z3.this.m78035l1(str, str2);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onQRCodeReceived(String str, String str2) {
            StringBuilder sb2 = new StringBuilder("onQRCodeReceived: status=");
            sb2.append(str2);
            sb2.append(", len=");
            sb2.append(str == null ? 0 : str.length());
            C14997m.m77531a("WhatsAppMsgHelper", sb2.toString());
            if (TextUtils.isEmpty(str)) {
                if ("success".equals(str2) || "succeeded".equals(str2)) {
                    C15066z3.this.m78008a1();
                    C15066z3.this.f81664n = true;
                    C15066z3.this.m78001X2(2);
                    return;
                } else if (!"expired".equals(str2)) {
                    if ("failed".equals(str2)) {
                        C14997m.m77532b("WhatsAppMsgHelper", "onQRCodeReceived: QR failed by sdk");
                        return;
                    }
                    return;
                } else {
                    C14997m.m77534d("WhatsAppMsgHelper", "onQRCodeReceived: QR #" + C15066z3.this.f81663m + " expired by sdk, awaiting sdk rotated code");
                    return;
                }
            }
            C15066z3.this.m78008a1();
            C15066z3.this.f81662l = true;
            C15066z3.this.f81663m++;
            boolean z10 = C15066z3.this.f81664n;
            C15066z3 c15066z3 = C15066z3.this;
            if (z10) {
                C14997m.m77533c("WhatsAppMsgHelper", "onQRCodeReceived: QR #" + c15066z3.f81663m + " arrived after scan confirmed, skip deliver");
                return;
            }
            C14997m.m77533c("WhatsAppMsgHelper", "onQRCodeReceived: deliver QR #" + c15066z3.f81663m + " to watch");
            f fVar = C15066z3.this.f81659i;
            if (fVar != null) {
                fVar.mo77392a(str);
            }
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onSyncMessageHistoryComplete(boolean z10) {
            C14997m.m77531a("WhatsAppMsgHelper", "onSyncMessageHistoryComplete: " + z10);
        }

        @Override // com.watchchat.whatsapp.sdk.compat.SDKEventListener
        public void onUserInfoReady(String str, String str2) {
            C14997m.m77531a("WhatsAppMsgHelper", "onUserInfoReady: " + str + " / " + str2);
            try {
                JsonObject asJsonObject = JsonParser.parseString(str).getAsJsonObject();
                String asString = "";
                String asString2 = (!asJsonObject.has("jid") || asJsonObject.get("jid").isJsonNull()) ? "" : asJsonObject.get("jid").getAsString();
                if (TextUtils.isEmpty(asString2)) {
                    if (asJsonObject.has("phone") && !asJsonObject.get("phone").isJsonNull()) {
                        str2 = asJsonObject.get("phone").getAsString();
                    }
                    asString2 = str2;
                }
                if (asJsonObject.has("name") && !asJsonObject.get("name").isJsonNull()) {
                    asString = asJsonObject.get("name").getAsString();
                }
                if (!TextUtils.isEmpty(asString)) {
                    C15066z3.this.f81657g = asString;
                }
                if (TextUtils.isEmpty(asString2)) {
                    return;
                }
                C15066z3.this.f81656f = asString2;
                if (C15066z3.this.f81654d) {
                    C15066z3 c15066z3 = C15066z3.this;
                    c15066z3.m78012b3(c15066z3.f81656f);
                }
            } catch (Exception e10) {
                C14997m.m77532b("WhatsAppMsgHelper", "onUserInfoReady parse error: " + C15066z3.m77886Q2(e10));
            }
        }

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ void m78080p(WatchChatSDKClient watchChatSDKClient) {
            try {
                watchChatSDKClient.login();
                Thread.sleep(1500L);
                if (!C15066z3.this.f81662l && !C15066z3.this.f81654d && C15066z3.this.f81659i != null) {
                    C14997m.m77534d("WhatsAppMsgHelper", "relogin after logout: first login() returned without QR, retry once");
                    watchChatSDKClient.login();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception e10) {
                C14997m.m77532b("WhatsAppMsgHelper", "relogin after logout error: " + C15066z3.m77886Q2(e10) + ", fallback to full re-init");
                C15066z3.this.f81653c = new Runnable() { // from class: jl.g4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81219a.m78079o();
                    }
                };
                C15066z3.this.m77967E2();
                if (!TextUtils.isEmpty(C15066z3.this.f81671u)) {
                    C15066z3 c15066z3 = C15066z3.this;
                    c15066z3.m78061z1(c15066z3.f81671u, C15066z3.this.f81672v);
                }
            } finally {
                C15066z3.this.f81661k.set(false);
            }
        }
    }

    /* JADX INFO: renamed from: jl.z3$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo77844a(boolean z10);
    }

    /* JADX INFO: renamed from: jl.z3$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo77392a(String str);
    }

    public C15066z3() {
        HandlerThread handlerThread = new HandlerThread("whatsapp-init");
        handlerThread.start();
        this.f81670t = new Handler(handlerThread.getLooper());
        this.f81675y = 0L;
        this.f81631C = false;
        this.f81634F = false;
        this.f81635G = 0;
        this.f81638J = new HashMap();
        this.f81639K = new HashMap();
        this.f81640L = new HashMap();
        this.f81643O = C14980i4.m77502e();
        this.f81645Q = new Object();
        this.f81647S = new Object();
        this.f81648T = new d();
        this.f81649U = 0L;
        this.f81650V = 0;
    }

    /* JADX INFO: renamed from: F1 */
    public static boolean m77857F1(boolean z10, boolean z11, String str) {
        return z10 && !z11 && "NEEDS_LOGIN".equals(str);
    }

    /* JADX INFO: renamed from: G1 */
    public static boolean m77860G1(String str) {
        if (str != null) {
            return str.contains("RATE_LIMITED") || str.contains("NOT_READY");
        }
        return false;
    }

    /* JADX INFO: renamed from: I1 */
    public static boolean m77865I1(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }
        return "LOCAL_CLEARED_REMOTE_UNLINK_CONFIRMED".equals(str);
    }

    /* JADX INFO: renamed from: I2 */
    public static String m77866I2(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return str2 == null ? "" : str2;
        }
        return str;
    }

    /* JADX INFO: renamed from: J1 */
    public static boolean m77869J1() {
        return C21275b0.f103086a.m99167a("wa_suppress_restore_once", false);
    }

    /* JADX INFO: renamed from: J2 */
    public static String m77870J2(String str, String str2, String str3, String str4) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        if (str2 == null || str2.isEmpty()) {
            return (str3 == null || str3.isEmpty()) ? str4 : str3;
        }
        return str2;
    }

    /* JADX INFO: renamed from: L1 */
    public static boolean m77875L1(String str) {
        if (str == null) {
            return false;
        }
        return str.matches(".*\\b40[34]\\b.*");
    }

    /* JADX INFO: renamed from: Q2 */
    public static String m77886Q2(Throwable th2) {
        if (th2 == null) {
            return NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        String message = th2.getMessage();
        if (!(th2 instanceof WaException)) {
            if (message != null && message.matches("E_[A-Z0-9_]{3,64}")) {
                return message;
            }
            return "unknown(" + th2.getClass().getSimpleName() + ")";
        }
        WaErrorCode waErrorCode = ((WaException) th2).f68856a;
        if (message == null || !message.matches("E_[A-Z0-9_]{3,64}")) {
            return "unknown(WaException:" + waErrorCode + ")";
        }
        return message + "(WaException:" + waErrorCode + ")";
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m77899a(WatchChatSDKClient watchChatSDKClient) {
        try {
            watchChatSDKClient.getContacts();
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "maybeRefetchContacts error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: b1 */
    public static void m77903b1() {
        if (m77869J1()) {
            C21275b0.f103086a.m99175p("wa_suppress_restore_once", Boolean.FALSE);
            C14997m.m77533c("WhatsAppMsgHelper", "restore suppression cleared");
        }
    }

    /* JADX INFO: renamed from: c1 */
    public static long m77906c1(long j10, long j11) {
        return j10 - j11 <= 100 ? j11 + 101 : j10;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m77911f(WatchChatSDKClient watchChatSDKClient) {
        try {
            watchChatSDKClient.close();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "release close error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Thread m77913g(Runnable runnable) {
        Thread thread = new Thread(runnable, "whatsapp-worker");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: g2 */
    public static long m77915g2() {
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 1099511627776L;
        try {
            return Math.max(jCurrentTimeMillis, C21275b0.f103086a.m99173l("whatsapp_msg_seq_next", 1099511627776L));
        } catch (Exception unused) {
            return jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: i3 */
    public static void m77920i3() {
        C21275b0.f103086a.m99175p("wa_suppress_restore_once", Boolean.TRUE);
    }

    /* JADX INFO: renamed from: j2 */
    public static void m77923j2(boolean z10) {
        C21275b0.f103086a.m99175p("wa_session_alive", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m77932o(WatchChatSDKClient watchChatSDKClient, String str) {
        try {
            WaAuthorizationStatus waAuthorizationStatusAuthorizationStatus = watchChatSDKClient.authorizationStatus();
            C14997m.m77533c("WhatsAppMsgHelper", "authorizationStatus(" + str + "): verified=" + waAuthorizationStatusAuthorizationStatus.verified + ", renewalRequired=" + waAuthorizationStatusAuthorizationStatus.renewalRequired + ", remainingMillis=" + waAuthorizationStatusAuthorizationStatus.remainingMillis + ", nextRenewalMillis=" + waAuthorizationStatusAuthorizationStatus.nextRenewalMillis);
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "authorizationStatus(" + str + ") error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ boolean m77934p(long j10, Long l10) {
        return l10.longValue() < j10;
    }

    /* JADX INFO: renamed from: p1 */
    public static C15066z3 m77936p1() {
        if (f81628X == null) {
            synchronized (C15066z3.class) {
                try {
                    if (f81628X == null) {
                        f81628X = new C15066z3();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f81628X;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ Thread m77937q(Runnable runnable) {
        Thread thread = new Thread(runnable, "whatsapp-dispatch");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ boolean m77945u(long j10, Long l10) {
        return l10.longValue() < j10;
    }

    /* JADX INFO: renamed from: y1 */
    public static boolean m77955y1() {
        return C21275b0.f103086a.m99167a("wa_session_alive", false);
    }

    /* JADX INFO: renamed from: A1 */
    public final WaExistingSessionSnapshot m77958A1(WatchChatSDKClient watchChatSDKClient) {
        try {
            WaExistingSessionSnapshot waExistingSessionSnapshot = watchChatSDKClient.inspectExistingSession().get(5000L, TimeUnit.MILLISECONDS);
            StringBuilder sb2 = new StringBuilder("inspectExistingSession: state=");
            sb2.append(waExistingSessionSnapshot == null ? null : waExistingSessionSnapshot.state);
            sb2.append(", strictNoPairing=");
            boolean z10 = false;
            sb2.append(waExistingSessionSnapshot != null && waExistingSessionSnapshot.strictNoPairing);
            sb2.append(", requiresPairing=");
            if (waExistingSessionSnapshot != null && waExistingSessionSnapshot.requiresPairing()) {
                z10 = true;
            }
            sb2.append(z10);
            C14997m.m77533c("WhatsAppMsgHelper", sb2.toString());
            return waExistingSessionSnapshot;
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "inspectExistingSession unavailable/fallback: " + m77886Q2(e10));
            return null;
        }
    }

    /* JADX INFO: renamed from: A2 */
    public final void m77959A2(String str, String str2, JsonObject jsonObject, long j10, long j11, boolean z10) {
        String str3;
        String strM77505c;
        String strM78048s1 = m78048s1(jsonObject, "messageId");
        if (TextUtils.isEmpty(strM78048s1)) {
            strM78048s1 = m78054v1(jsonObject);
        }
        if (TextUtils.isEmpty(strM78048s1)) {
            strM77505c = null;
            str3 = str;
        } else {
            str3 = str;
            strM77505c = this.f81643O.m77505c(str3, strM78048s1, ".ogg");
        }
        if (TextUtils.isEmpty(strM77505c)) {
            C14997m.m77532b("WhatsAppMsgHelper", "pushVoiceWithFile: download failed, send voice frame with 1s fallback");
            m78062z2(str3, str2, j10, j11, z10);
            return;
        }
        long[] jArrM78038m2 = m78038m2();
        long j12 = jArrM78038m2[1];
        String strM78015d1 = m78015d1(strM77505c, j12);
        if (strM78015d1 != null) {
            strM77505c = strM78015d1;
        }
        int iM77963C2 = m77963C2(strM77505c);
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, str2, jArrM78038m2[0], j11);
        wCAppSendMsgBeanM77990U0.setMsgContent("");
        wCAppSendMsgBeanM77990U0.setVoiceDuration(iM77963C2);
        C15002n c15002n = C15002n.f81319a;
        c15002n.m77560z(j12);
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, WeChatMsgType.VOICE.getValue() + (z10 ? (byte) 16 : (byte) 0), j12);
        C14997m.m77533c("WhatsAppMsgHelper", "pushVoiceWithFile: sent 0x72 voiceId=" + j12 + ", duration=" + iM77963C2 + "s");
        String str4 = strM77505c;
        C15007o.m77570b(new C16506e0(0, str, str2, j11, str4, System.currentTimeMillis()));
        c15002n.m77548m(str4, j12, 1, "whatsapp");
    }

    /* JADX INFO: renamed from: B1 */
    public final boolean m77960B1(String str) {
        if (str == null) {
            return false;
        }
        if (str.contains("invalid use of deleted device")) {
            return true;
        }
        return "NEEDS_LOGIN".equals(str) && this.f81659i != null;
    }

    /* JADX INFO: renamed from: B2 */
    public void m77961B2() {
        if (TextUtils.isEmpty(this.f81671u)) {
            C14997m.m77533c("WhatsAppMsgHelper", "reInitWithCurrentEnv: never initialized, skip (will init on next bind)");
            return;
        }
        StringBuilder sb2 = new StringBuilder("reInitWithCurrentEnv: rebuild auth with env=");
        MyApp.C12341a c12341a = MyApp.f69527f;
        sb2.append(C15017q.m77575c(c12341a.m66896a()));
        C14997m.m77534d("WhatsAppMsgHelper", sb2.toString());
        m77969G2();
        m78061z1(this.f81671u, C15017q.m77573a(c12341a.m66896a()));
    }

    /* JADX INFO: renamed from: C1 */
    public final boolean m77962C1(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Long lPut = this.f81668r.put(str, Long.valueOf(600000 + jCurrentTimeMillis));
        this.f81668r.values().removeIf(new Predicate() { // from class: jl.g3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C15066z3.m77945u(jCurrentTimeMillis, (Long) obj);
            }
        });
        return lPut != null && lPut.longValue() >= jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: C2 */
    public final int m77963C2(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                if (TextUtils.isEmpty(strExtractMetadata)) {
                    return 1;
                }
                return (int) Math.max(1L, Long.parseLong(strExtractMetadata) / 1000);
            } catch (Exception e10) {
                C14997m.m77532b("WhatsAppMsgHelper", "readAudioDurationSec error: " + m77886Q2(e10) + ", path=" + str);
                return 1;
            } finally {
                mediaMetadataRetriever.release();
            }
            mediaMetadataRetriever.release();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: D1 */
    public boolean m77964D1() {
        return this.f81651a;
    }

    /* JADX INFO: renamed from: D2 */
    public final void m77965D2(String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.f81667q.put(str, Long.valueOf(10000 + jCurrentTimeMillis));
        this.f81667q.values().removeIf(new Predicate() { // from class: jl.o3
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return C15066z3.m77934p(jCurrentTimeMillis, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: E1 */
    public boolean m77966E1() {
        return this.f81652b;
    }

    /* JADX INFO: renamed from: E2 */
    public final void m77967E2() {
        this.f81651a = false;
        this.f81654d = false;
        this.f81655e = false;
        this.f81656f = "";
        this.f81657g = "";
        this.f81659i = null;
        this.f81661k.set(false);
        m78008a1();
        m77996W0();
        WatchChatSDKClient watchChatSDKClient = this.f81669s;
        this.f81669s = null;
        if (watchChatSDKClient != null) {
            try {
                watchChatSDKClient.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: F2 */
    public final void m77968F2(String str) {
        if (this.f81641M) {
            return;
        }
        this.f81641M = true;
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            return;
        }
        C14997m.m77533c("WhatsAppMsgHelper", "refreshNameCaches: load contacts/groups/chats (" + str + ")");
        m77982P2(new Runnable() { // from class: jl.t3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81514a.m77983Q1(watchChatSDKClient);
            }
        });
    }

    /* JADX INFO: renamed from: G2 */
    public void m77969G2() {
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        this.f81669s = null;
        if (watchChatSDKClient != null) {
            new Thread(new Runnable() { // from class: jl.x2
                @Override // java.lang.Runnable
                public final void run() {
                    C15066z3.m77911f(watchChatSDKClient);
                }
            }, "whatsapp-close").start();
        }
        this.f81651a = false;
        this.f81652b = false;
        m77999X0();
        m77996W0();
        m78008a1();
        m78005Z0();
        this.f81673w = 0;
        this.f81674x = 0;
        this.f81630B = 0L;
        this.f81653c = null;
        this.f81654d = false;
        this.f81655e = false;
        this.f81656f = "";
        this.f81657g = "";
        this.f81659i = null;
        this.f81661k.set(false);
        this.f81664n = false;
        this.f81663m = 0;
        this.f81638J.clear();
        this.f81639K.clear();
        this.f81640L.clear();
        this.f81641M = false;
        this.f81642N = 0L;
        this.f81667q.clear();
        this.f81668r.clear();
        synchronized (this.f81645Q) {
            try {
                ExecutorService executorService = this.f81644P;
                if (executorService != null) {
                    executorService.shutdownNow();
                    this.f81644P = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f81647S) {
            try {
                ExecutorService executorService2 = this.f81646R;
                if (executorService2 != null) {
                    executorService2.shutdownNow();
                    this.f81646R = null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        m78028h3();
    }

    /* JADX INFO: renamed from: H1 */
    public final boolean m77970H1(String str) {
        Long lRemove;
        return (TextUtils.isEmpty(str) || (lRemove = this.f81667q.remove(str)) == null || lRemove.longValue() < System.currentTimeMillis()) ? false : true;
    }

    /* JADX INFO: renamed from: H2 */
    public void m77971H2() {
        String strReplace = this.f81671u;
        if (TextUtils.isEmpty(strReplace)) {
            String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
            if (!TextUtils.isEmpty(strM99174n)) {
                strReplace = strM99174n.replace(SystemInfoUtil.COLON, "");
            }
        }
        StringBuilder sb2 = new StringBuilder("releaseAndLogout: loggedIn=");
        sb2.append(this.f81654d);
        sb2.append(", sessionAliveFlag=");
        sb2.append(m77955y1());
        sb2.append(", macAvailable=");
        sb2.append(!TextUtils.isEmpty(strReplace));
        C14997m.m77533c("WhatsAppMsgHelper", sb2.toString());
        m77920i3();
        if (TextUtils.isEmpty(strReplace)) {
            C14997m.m77533c("WhatsAppMsgHelper", "releaseAndLogout: mac empty, release only");
            m77969G2();
            return;
        }
        if (this.f81651a && this.f81669s != null) {
            m78021f1();
            return;
        }
        if (this.f81652b) {
            this.f81631C = true;
            C14997m.m77533c("WhatsAppMsgHelper", "releaseAndLogout: init in progress, logout after init");
            return;
        }
        StringBuilder sb3 = new StringBuilder("releaseAndLogout: sdk not initialized, init first then logout (env=");
        MyApp.C12341a c12341a = MyApp.f69527f;
        sb3.append(C15017q.m77575c(c12341a.m66896a()));
        sb3.append(")");
        C14997m.m77533c("WhatsAppMsgHelper", sb3.toString());
        this.f81631C = true;
        m78061z1(strReplace, C15017q.m77573a(c12341a.m66896a()));
    }

    /* JADX INFO: renamed from: K1 */
    public final boolean m77972K1(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.contains("需要扫描二维码") || lowerCase.contains("scan") || lowerCase.contains("二维码");
    }

    /* JADX INFO: renamed from: K2 */
    public final String m77973K2(String str, String str2, String str3) {
        if (!str.endsWith("@g.us")) {
            return m77870J2(this.f81640L.get(str), str2, str3, str);
        }
        if (!TextUtils.isEmpty(str3)) {
            return str3;
        }
        String str4 = this.f81638J.get(str);
        if (TextUtils.isEmpty(str4)) {
            return TextUtils.isEmpty(str2) ? str : str2;
        }
        return str4;
    }

    /* JADX INFO: renamed from: L2 */
    public final int m77974L2(JsonObject jsonObject, String str) {
        int asInt;
        JsonObject jsonObjectM78052u1 = m78052u1(jsonObject);
        if (jsonObjectM78052u1 != null && jsonObjectM78052u1.has("duration") && !jsonObjectM78052u1.get("duration").isJsonNull() && (asInt = jsonObjectM78052u1.get("duration").getAsInt()) > 0) {
            return asInt;
        }
        if (TextUtils.isEmpty(str)) {
            return 1;
        }
        return m77963C2(str);
    }

    /* JADX INFO: renamed from: M2 */
    public final void m77976M2(final WatchChatSDKClient watchChatSDKClient, final Runnable runnable) {
        m77982P2(new Runnable() { // from class: jl.j3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81286a.m77986S1(watchChatSDKClient, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: N1 */
    public final /* synthetic */ void m77977N1(WatchChatSDKClient watchChatSDKClient, Runnable runnable) {
        try {
            SDKUserInfo userInfo = watchChatSDKClient.getUserInfo();
            if (userInfo != null) {
                if (!TextUtils.isEmpty(userInfo.getJid())) {
                    this.f81656f = userInfo.getJid();
                }
                if (!TextUtils.isEmpty(userInfo.getName())) {
                    this.f81657g = userInfo.getName();
                }
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "fillLoginUserNick error: " + m77886Q2(e10));
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: N2 */
    public final WaExistingSessionSnapshot m77978N2(WatchChatSDKClient watchChatSDKClient) {
        try {
            WaExistingSessionSnapshot waExistingSessionSnapshot = watchChatSDKClient.restoreExistingSession().get(30000L, TimeUnit.MILLISECONDS);
            StringBuilder sb2 = new StringBuilder("restoreExistingSession: state=");
            sb2.append(waExistingSessionSnapshot == null ? null : waExistingSessionSnapshot.state);
            sb2.append(", strictNoPairing=");
            sb2.append(waExistingSessionSnapshot != null && waExistingSessionSnapshot.strictNoPairing);
            C14997m.m77533c("WhatsAppMsgHelper", sb2.toString());
            return waExistingSessionSnapshot;
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "restoreExistingSession unavailable/fallback: " + m77886Q2(e10));
            return null;
        }
    }

    /* JADX INFO: renamed from: O1 */
    public final /* synthetic */ void m77979O1(String str, String str2) {
        try {
            MyApp.C12341a c12341a = MyApp.f69527f;
            WatchChatSDKClient.auth(c12341a.m66896a(), C15017q.m77574b(c12341a.m66896a()), str, str2, "DIAGNOSTIC", new a(str));
        } catch (Exception e10) {
            this.f81652b = false;
            m77999X0();
            C14997m.m77532b("WhatsAppMsgHelper", "init error: " + m77886Q2(e10));
            m78056w1("exception " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: O2 */
    public void m77980O2(Runnable runnable) {
        if (this.f81651a) {
            runnable.run();
        } else {
            this.f81653c = runnable;
        }
    }

    /* JADX INFO: renamed from: P1 */
    public final /* synthetic */ void m77981P1(MediaPlayer mediaPlayer) {
        m78028h3();
    }

    /* JADX INFO: renamed from: P2 */
    public final void m77982P2(Runnable runnable) {
        synchronized (this.f81647S) {
            try {
                if (this.f81646R == null) {
                    this.f81646R = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: jl.k3
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable2) {
                            return C15066z3.m77913g(runnable2);
                        }
                    });
                }
                this.f81646R.execute(runnable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public final /* synthetic */ void m77983Q1(WatchChatSDKClient watchChatSDKClient) {
        try {
            m78047r2(watchChatSDKClient.getGroupsJSON());
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "refreshNameCaches: getGroupsJSON error: " + m77886Q2(e10));
        }
        try {
            watchChatSDKClient.getContacts();
        } catch (Exception e11) {
            C14997m.m77534d("WhatsAppMsgHelper", "refreshNameCaches: getContacts error: " + m77886Q2(e11));
        }
        try {
            m78043p2(watchChatSDKClient.getChatsJSON());
        } catch (Exception e12) {
            C14997m.m77534d("WhatsAppMsgHelper", "refreshNameCaches: getChatsJSON error: " + m77886Q2(e12));
        }
    }

    /* JADX INFO: renamed from: R1 */
    public final /* synthetic */ void m77984R1() {
        if (TextUtils.isEmpty(this.f81656f)) {
            return;
        }
        m78012b3(this.f81656f);
    }

    /* JADX INFO: renamed from: R2 */
    public final void m77985R2() {
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            C14997m.m77534d("WhatsAppMsgHelper", "scheduleExitRetry: client null, skip");
            return;
        }
        int i10 = this.f81650V;
        if (i10 >= 3) {
            C14997m.m77532b("WhatsAppMsgHelper", "scheduleExitRetry: max attempts reached, remote unlink stays unverified");
            return;
        }
        final int i11 = i10 + 1;
        this.f81650V = i11;
        this.f81670t.postDelayed(new Runnable() { // from class: jl.s3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81507a.m77991U1(i11, watchChatSDKClient);
            }
        }, 5000L);
    }

    /* JADX INFO: renamed from: S1 */
    public final /* synthetic */ void m77986S1(WatchChatSDKClient watchChatSDKClient, Runnable runnable) {
        try {
            if (m77869J1()) {
                C14997m.m77534d("WhatsAppMsgHelper", "restoreSessionAfterAuth: suppressed after unbind, skip restore");
                m78001X2(0);
                if (runnable != null) {
                    return;
                } else {
                    return;
                }
            }
            WaExistingSessionSnapshot waExistingSessionSnapshotM77958A1 = m77958A1(watchChatSDKClient);
            WaExistingSessionSnapshot.State state = null;
            WaExistingSessionSnapshot.State state2 = waExistingSessionSnapshotM77958A1 == null ? null : waExistingSessionSnapshotM77958A1.state;
            if (state2 == WaExistingSessionSnapshot.State.NO_SAVED_SESSION || state2 == WaExistingSessionSnapshot.State.PAIRING_REQUIRED || state2 == WaExistingSessionSnapshot.State.REVOKED) {
                m77903b1();
            }
            WaExistingSessionSnapshot.State state3 = WaExistingSessionSnapshot.State.AUTHENTICATED;
            if (state2 == state3 && !waExistingSessionSnapshotM77958A1.strictNoPairing) {
                C14997m.m77533c("WhatsAppMsgHelper", "restoreSessionAfterAuth: AUTHENTICATED but strictNoPairing=false, strict restore");
                WaExistingSessionSnapshot waExistingSessionSnapshotM77978N2 = m77978N2(watchChatSDKClient);
                if (waExistingSessionSnapshotM77978N2 != null) {
                    state = waExistingSessionSnapshotM77978N2.state;
                }
                state2 = state;
            }
            if (state2 == state3) {
                C14997m.m77533c("WhatsAppMsgHelper", "restoreSessionAfterAuth: session alive, report online");
                this.f81654d = true;
                this.f81655e = true;
                m77923j2(true);
                m78001X2(1);
                m78041o1(new Runnable() { // from class: jl.p3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81423a.m77984R1();
                    }
                });
                m77968F2("restore session");
            } else if (state2 == WaExistingSessionSnapshot.State.REVOKED) {
                m78017d3("restoreSessionAfterAuth");
            } else {
                C14997m.m77531a("WhatsAppMsgHelper", "restoreSessionAfterAuth: no live session, state=" + state2);
                m78001X2(0);
            }
        } finally {
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: S2 */
    public final void m77987S2(long j10) {
        m77996W0();
        Runnable runnable = new Runnable() { // from class: jl.r3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81499a.m77994V1();
            }
        };
        this.f81676z = runnable;
        this.f81670t.postDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: T1 */
    public final /* synthetic */ void m77988T1(int i10, WatchChatSDKClient watchChatSDKClient) {
        try {
            C14997m.m77534d("WhatsAppMsgHelper", "retryExit attempt " + i10);
            WaExitResult waExitResult = watchChatSDKClient.retryExit().get(10000L, TimeUnit.MILLISECONDS);
            boolean z10 = waExitResult != null && waExitResult.serverUnbind == WaExitResult.Phase.COMPLETE;
            StringBuilder sb2 = new StringBuilder("retryExit result: serverUnbind=");
            sb2.append(waExitResult == null ? null : waExitResult.serverUnbind);
            C14997m.m77533c("WhatsAppMsgHelper", sb2.toString());
            if (!z10) {
                m77985R2();
            } else {
                this.f81650V = 0;
                C14997m.m77533c("WhatsAppMsgHelper", "retryExit: remote unlink confirmed");
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "retryExit error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: T2 */
    public final void m77989T2() {
        m78005Z0();
        Runnable runnable = new Runnable() { // from class: jl.z2
            @Override // java.lang.Runnable
            public final void run() {
                this.f81626a.m77997W1();
            }
        };
        this.f81637I = runnable;
        this.f81670t.postDelayed(runnable, 10000L);
    }

    /* JADX INFO: renamed from: U0 */
    public final WCAppSendMsgBean m77990U0(String str, String str2, long j10, long j11) {
        WCAppSendMsgBean wCAppSendMsgBean = new WCAppSendMsgBean();
        wCAppSendMsgBean.setChatAppType(1);
        wCAppSendMsgBean.setContactId(str);
        if (str2 == null) {
            str2 = "";
        }
        wCAppSendMsgBean.setContact(str2);
        wCAppSendMsgBean.setMsgSerNum(j11);
        if (j10 <= 0) {
            j10 = System.currentTimeMillis() / 1000;
        }
        wCAppSendMsgBean.setTime(j10);
        return wCAppSendMsgBean;
    }

    /* JADX INFO: renamed from: U1 */
    public final /* synthetic */ void m77991U1(final int i10, final WatchChatSDKClient watchChatSDKClient) {
        new Thread(new Runnable() { // from class: jl.m3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81316a.m77988T1(i10, watchChatSDKClient);
            }
        }, "whatsapp-exit-retry").start();
    }

    /* JADX INFO: renamed from: U2 */
    public final void m77992U2() {
        int i10 = this.f81674x;
        if (i10 >= 3) {
            C14997m.m77532b("WhatsAppMsgHelper", "settle retries exhausted, stay unauthorized until next trigger");
            this.f81674x = 0;
            return;
        }
        this.f81674x = i10 + 1;
        C14997m.m77534d("WhatsAppMsgHelper", "schedule settle retry #" + this.f81674x + " in 60000ms");
        m77987S2(60000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0022, code lost:
    
        p421jl.C14997m.m77532b("WhatsAppMsgHelper", "persist msgSeq error: " + r6.getMessage());
     */
    /* JADX INFO: renamed from: V0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77993V0(long j10) {
        long j11;
        long j12;
        do {
            j11 = this.f81660j.get();
            if (j11 > j10) {
                return;
            } else {
                j12 = 1 + j10;
            }
        } while (!this.f81660j.compareAndSet(j11, j12));
        C21275b0.f103086a.m99175p("whatsapp_msg_seq_next", Long.valueOf(j12));
    }

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ void m77994V1() {
        this.f81676z = null;
        if (this.f81651a || this.f81652b || TextUtils.isEmpty(this.f81671u)) {
            return;
        }
        m78061z1(this.f81671u, this.f81672v);
    }

    /* JADX INFO: renamed from: V2 */
    public void m77995V2(boolean z10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(0);
        wCAppRepEvent.setChatAppType(1);
        wCAppRepEvent.setAuthState(!z10 ? 1 : 0);
        BTCommandManager.getInstance().command_a2d_rep_wechat_device_event(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: W0 */
    public final void m77996W0() {
        Runnable runnable = this.f81676z;
        if (runnable != null) {
            this.f81670t.removeCallbacks(runnable);
            this.f81676z = null;
        }
    }

    /* JADX INFO: renamed from: W1 */
    public final /* synthetic */ void m77997W1() {
        WatchChatSDKClient watchChatSDKClient;
        this.f81637I = null;
        if (!this.f81654d || (watchChatSDKClient = this.f81669s) == null) {
            return;
        }
        try {
            if (watchChatSDKClient.isLoggedIn()) {
                return;
            }
            C14997m.m77534d("WhatsAppMsgHelper", "logout probe: sdk reports logged out, reset login state");
            m78017d3("logoutProbe");
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "logout probe error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: W2 */
    public void m77998W2() {
        WatchChatSDKClient watchChatSDKClient;
        if (this.f81651a && (watchChatSDKClient = this.f81669s) != null) {
            try {
                this.f81654d = watchChatSDKClient.isLoggedIn();
            } catch (Exception e10) {
                C14997m.m77532b("WhatsAppMsgHelper", "sendLoginStateToWatch probe error: " + m77886Q2(e10));
            }
        }
        m78001X2(this.f81654d ? 1 : 0);
    }

    /* JADX INFO: renamed from: X0 */
    public final void m77999X0() {
        Runnable runnable = this.f81629A;
        if (runnable != null) {
            this.f81670t.removeCallbacks(runnable);
            this.f81629A = null;
        }
    }

    /* JADX INFO: renamed from: X1 */
    public final /* synthetic */ void m78000X1(WatchChatSDKClient watchChatSDKClient, String str, String str2, C15020q2.e eVar) {
        try {
            String strSendMessage = watchChatSDKClient.sendMessage(str, str2);
            C14997m.m77533c("WhatsAppMsgHelper", "sendText success: messageId=" + strSendMessage);
            if (!TextUtils.isEmpty(strSendMessage)) {
                m77965D2(strSendMessage);
            }
            if (eVar != null) {
                eVar.onResult(!TextUtils.isEmpty(strSendMessage));
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendText error: " + m77886Q2(e10));
            if (eVar != null) {
                eVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: X2 */
    public void m78001X2(int i10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(1);
        wCAppRepEvent.setChatAppType(1);
        wCAppRepEvent.setLoginState(i10);
        BTCommandManager.getInstance().command_a2d_rep_wechat_device_event(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: Y0 */
    public void m78002Y0() {
        m78008a1();
        this.f81654d = false;
        this.f81655e = false;
        this.f81656f = "";
        this.f81657g = "";
        this.f81659i = null;
        m78004Y2(4, true);
    }

    /* JADX INFO: renamed from: Y1 */
    public final /* synthetic */ void m78003Y1(WatchChatSDKClient watchChatSDKClient, String str, String str2, long j10, C15020q2.e eVar) {
        try {
            String strSendOggAudio = watchChatSDKClient.sendOggAudio(str, str2, j10);
            C14997m.m77533c("WhatsAppMsgHelper", "sendVoice success: messageId=" + strSendOggAudio);
            if (!TextUtils.isEmpty(strSendOggAudio)) {
                m77965D2(strSendOggAudio);
            }
            if (eVar != null) {
                eVar.onResult(!TextUtils.isEmpty(strSendOggAudio));
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendVoice error: " + m77886Q2(e10));
            if (eVar != null) {
                eVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m78004Y2(int i10, boolean z10) {
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(i10);
        wCAppRepEvent.setChatAppType(1);
        wCAppRepEvent.setResult(z10);
        BTCommandManager.getInstance().command_a2d_rep_wechat_device_event(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m78005Z0() {
        Runnable runnable = this.f81637I;
        if (runnable != null) {
            this.f81670t.removeCallbacks(runnable);
            this.f81637I = null;
        }
    }

    /* JADX INFO: renamed from: Z1 */
    public final /* synthetic */ void m78006Z1() {
        try {
            WatchChatSDKClient watchChatSDKClient = this.f81669s;
            if (watchChatSDKClient == null) {
                return;
            }
            WaAuthorizationStatus waAuthorizationStatusAuthorizationStatus = watchChatSDKClient.authorizationStatus();
            C14997m.m77533c("WhatsAppMsgHelper", "passive logout authorization: verified=" + waAuthorizationStatusAuthorizationStatus.verified + ", renewalRequired=" + waAuthorizationStatusAuthorizationStatus.renewalRequired + ", remainingMillis=" + waAuthorizationStatusAuthorizationStatus.remainingMillis);
            if (waAuthorizationStatusAuthorizationStatus.verified && !waAuthorizationStatusAuthorizationStatus.renewalRequired) {
                return;
            }
            watchChatSDKClient.revalidateAuthorization();
            C14997m.m77533c("WhatsAppMsgHelper", "passive logout: revalidateAuthorization requested");
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "passive logout authorization error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: Z2 */
    public void m78007Z2(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendQRCodeToWatch: qrCode is empty");
            return;
        }
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(2);
        wCAppRepEvent.setChatAppType(1);
        wCAppRepEvent.setLoginCode(str);
        BTCommandManager.getInstance().command_a2d_rep_wechat_device_event(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: a1 */
    public final void m78008a1() {
        Runnable runnable = this.f81636H;
        if (runnable != null) {
            this.f81670t.removeCallbacks(runnable);
            this.f81636H = null;
        }
    }

    /* JADX INFO: renamed from: a2 */
    public final /* synthetic */ void m78009a2() {
        this.f81629A = null;
        if (this.f81652b) {
            C14997m.m77532b("WhatsAppMsgHelper", "auth watchdog timeout, treat as failure");
            this.f81652b = false;
            m78056w1("watchdog timeout");
        }
    }

    /* JADX INFO: renamed from: a3 */
    public void m78010a3(final String str, final String str2, final C15020q2.e eVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendText: text or jid empty");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendText: client is null");
            if (eVar != null) {
                eVar.onResult(false);
            }
        } else {
            if (this.f81654d) {
                m77982P2(new Runnable() { // from class: jl.w3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81603a.m78000X1(watchChatSDKClient, str2, str, eVar);
                    }
                });
                return;
            }
            C14997m.m77534d("WhatsAppMsgHelper", "sendText: not logged in, reject");
            if (eVar != null) {
                eVar.onResult(false);
            }
        }
    }

    /* JADX INFO: renamed from: b2 */
    public final /* synthetic */ void m78011b2() {
        this.f81636H = null;
        C14997m.m77532b("WhatsAppMsgHelper", "QR watchdog timeout: no QR/login result within 45000ms");
        this.f81661k.set(false);
        this.f81659i = null;
        m78001X2(3);
    }

    /* JADX INFO: renamed from: b3 */
    public void m78012b3(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77534d("WhatsAppMsgHelper", "sendUserIdToWatch: userId is empty");
            return;
        }
        WCAppRepEvent wCAppRepEvent = new WCAppRepEvent();
        wCAppRepEvent.setEventType(3);
        wCAppRepEvent.setChatAppType(1);
        wCAppRepEvent.setUserId(str);
        BTCommandManager.getInstance().command_a2d_rep_wechat_device_event(wCAppRepEvent);
    }

    /* JADX INFO: renamed from: c3 */
    public void m78014c3(final String str, final long j10, final String str2, final C15020q2.e eVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendVoice: oggPath or jid empty");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        if (!new File(str).exists()) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendVoice: ogg file not exists");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            C14997m.m77532b("WhatsAppMsgHelper", "sendVoice: client is null");
            if (eVar != null) {
                eVar.onResult(false);
                return;
            }
            return;
        }
        if (this.f81654d) {
            m77982P2(new Runnable() { // from class: jl.e3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81189a.m78003Y1(watchChatSDKClient, str2, str, j10, eVar);
                }
            });
            return;
        }
        C14997m.m77534d("WhatsAppMsgHelper", "sendVoice: not logged in, reject");
        if (eVar != null) {
            eVar.onResult(false);
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final String m78015d1(String str, long j10) {
        File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            C14997m.m77532b("WhatsAppMsgHelper", "copyToUniqueVoiceFile: src not exists, path=" + str);
            return null;
        }
        try {
            File file2 = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_voice");
            if (!file2.exists() && !file2.mkdirs()) {
                C14997m.m77532b("WhatsAppMsgHelper", "copyToUniqueVoiceFile: mkdirs failed, dir=" + file2);
                return null;
            }
            File file3 = new File(file2, "in_" + j10 + ".ogg");
            if (!file.renameTo(file3)) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i10 = fileInputStream.read(bArr);
                            if (i10 <= 0) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i10);
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                        fileOutputStream.close();
                        fileInputStream.close();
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
            }
            return file3.getAbsolutePath();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "copyToUniqueVoiceFile error: " + m77886Q2(e10));
            return null;
        }
    }

    /* JADX INFO: renamed from: d3 */
    public final void m78017d3(String str) {
        C14997m.m77534d("WhatsAppMsgHelper", "settlePassiveLogout: 被动登出落定, source=" + str);
        m78005Z0();
        m78008a1();
        this.f81654d = false;
        this.f81655e = false;
        m77923j2(false);
        this.f81656f = "";
        this.f81657g = "";
        this.f81659i = null;
        m78001X2(0);
        m78004Y2(5, true);
        m77982P2(new Runnable() { // from class: jl.y2
            @Override // java.lang.Runnable
            public final void run() {
                this.f81616a.m78006Z1();
            }
        });
    }

    /* JADX INFO: renamed from: e1 */
    public final void m78018e1() {
        m78008a1();
        this.f81654d = false;
        this.f81655e = false;
        m77923j2(false);
        this.f81656f = "";
        this.f81657g = "";
        this.f81659i = null;
        this.f81661k.set(false);
        m77969G2();
    }

    /* JADX INFO: renamed from: e2 */
    public final /* synthetic */ void m78019e2() {
        if (TextUtils.isEmpty(this.f81657g)) {
            return;
        }
        m78012b3(this.f81657g);
    }

    /* JADX INFO: renamed from: e3 */
    public final void m78020e3() {
        this.f81654d = false;
        this.f81655e = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f81666p <= 60000 || !this.f81665o.compareAndSet(false, true)) {
            C14997m.m77532b("WhatsAppMsgHelper", "deleted device again within 60s, give up recovery");
            this.f81659i = null;
            m78001X2(3);
            return;
        }
        this.f81666p = jCurrentTimeMillis;
        C14997m.m77534d("WhatsAppMsgHelper", "deleted device detected, auto logout+relogin to recover");
        try {
            this.f81669s.logout();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "recovery logout error: " + m77886Q2(e10));
            this.f81665o.set(false);
            this.f81659i = null;
            m78001X2(3);
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m78021f1() {
        WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            m77969G2();
            return;
        }
        try {
            watchChatSDKClient.logout();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "sdk logout error, release anyway: " + m77886Q2(e10));
            m77969G2();
        }
    }

    /* JADX INFO: renamed from: f2 */
    public final /* synthetic */ void m78022f2(WatchChatSDKClient watchChatSDKClient) {
        WaExistingSessionSnapshot waExistingSessionSnapshotM77978N2;
        try {
            WaExistingSessionSnapshot waExistingSessionSnapshotM77958A1 = m77958A1(watchChatSDKClient);
            WaExistingSessionSnapshot.State state = null;
            WaExistingSessionSnapshot.State state2 = waExistingSessionSnapshotM77958A1 == null ? null : waExistingSessionSnapshotM77958A1.state;
            if (state2 == WaExistingSessionSnapshot.State.NO_SAVED_SESSION || state2 == WaExistingSessionSnapshot.State.PAIRING_REQUIRED) {
                m77903b1();
            }
            if (state2 == WaExistingSessionSnapshot.State.REVOKED) {
                m77903b1();
                C14997m.m77534d("WhatsAppMsgHelper", "takeQRCode: session REVOKED, skip blind login");
                m78020e3();
            } else {
                WaExistingSessionSnapshot.State state3 = WaExistingSessionSnapshot.State.AUTHENTICATED;
                if (state2 == state3 && m77869J1()) {
                    C14997m.m77534d("WhatsAppMsgHelper", "takeQRCode: AUTHENTICATED but suppressed after unbind, force fresh pairing");
                } else if (state2 == state3) {
                    if (waExistingSessionSnapshotM77958A1.strictNoPairing) {
                        waExistingSessionSnapshotM77978N2 = waExistingSessionSnapshotM77958A1;
                    } else {
                        C14997m.m77534d("WhatsAppMsgHelper", "takeQRCode: AUTHENTICATED but strictNoPairing=false, strict restore first");
                        waExistingSessionSnapshotM77978N2 = m77978N2(watchChatSDKClient);
                    }
                    if (waExistingSessionSnapshotM77978N2 == null || waExistingSessionSnapshotM77978N2.state != state3) {
                        StringBuilder sb2 = new StringBuilder("takeQRCode: strict restore not AUTHENTICATED(state=");
                        if (waExistingSessionSnapshotM77978N2 != null) {
                            state = waExistingSessionSnapshotM77978N2.state;
                        }
                        sb2.append(state);
                        sb2.append("), fallback to login()");
                        C14997m.m77534d("WhatsAppMsgHelper", sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder("takeQRCode: session AUTHENTICATED");
                        sb3.append(waExistingSessionSnapshotM77958A1.strictNoPairing ? "" : " after strict restore");
                        sb3.append(", report online without QR");
                        C14997m.m77534d("WhatsAppMsgHelper", sb3.toString());
                        m78008a1();
                        this.f81654d = true;
                        this.f81655e = true;
                        m77923j2(true);
                        m78001X2(1);
                        m78041o1(new Runnable() { // from class: jl.n3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f81407a.m78019e2();
                            }
                        });
                        m77968F2("takeQRCode authenticated");
                    }
                }
                watchChatSDKClient.login();
                Thread.sleep(1500L);
                if (!this.f81662l && !this.f81654d && this.f81659i != null) {
                    C14997m.m77534d("WhatsAppMsgHelper", "first login() returned without QR, retry login once");
                    watchChatSDKClient.login();
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "takeQRCode login error: " + m77886Q2(e10));
        } finally {
            this.f81661k.set(false);
        }
    }

    /* JADX INFO: renamed from: f3 */
    public final void m78023f3() {
        m77999X0();
        Runnable runnable = new Runnable() { // from class: jl.q3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81489a.m78009a2();
            }
        };
        this.f81629A = runnable;
        this.f81670t.postDelayed(runnable, 30000L);
    }

    /* JADX INFO: renamed from: g1 */
    public final void m78024g1(String str, String str2, String str3, JsonObject jsonObject, long j10, long j11, boolean z10) {
        m78055v2(str, str2, str3 + m78049s2(R.string.chat_placeholder_image), j10, j11, z10);
    }

    /* JADX INFO: renamed from: g3 */
    public final void m78025g3() {
        m78008a1();
        Runnable runnable = new Runnable() { // from class: jl.a3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81123a.m78011b2();
            }
        };
        this.f81636H = runnable;
        this.f81670t.postDelayed(runnable, 45000L);
    }

    /* JADX INFO: renamed from: h1 */
    public final void m78026h1(String str, String str2, String str3, JsonObject jsonObject, long j10, long j11, boolean z10) {
        if (C14946d0.m77395C()) {
            m77959A2(str, str2, jsonObject, j10, j11, z10);
            return;
        }
        String strM78048s1 = m78048s1(jsonObject, "messageId");
        if (TextUtils.isEmpty(strM78048s1)) {
            strM78048s1 = m78054v1(jsonObject);
        }
        String strM77505c = TextUtils.isEmpty(strM78048s1) ? null : this.f81643O.m77505c(str, strM78048s1, ".ogg");
        if (TextUtils.isEmpty(strM77505c)) {
            m78055v2(str, str2, str3 + m78049s2(R.string.chat_placeholder_voice), j10, j11, z10);
            return;
        }
        C15007o.m77570b(new C16506e0(0, str, str2, j11, strM77505c, System.currentTimeMillis()));
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, str2, j10, j11);
        wCAppSendMsgBeanM77990U0.setMsgContent("");
        wCAppSendMsgBeanM77990U0.setVoiceDuration(m77974L2(jsonObject, strM77505c));
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, WeChatMsgType.VOICE.getValue() + (z10 ? (byte) 16 : (byte) 0));
    }

    /* JADX INFO: renamed from: h2 */
    public final void m78027h2(final String str) {
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            return;
        }
        m77982P2(new Runnable() { // from class: jl.v3
            @Override // java.lang.Runnable
            public final void run() {
                C15066z3.m77932o(watchChatSDKClient, str);
            }
        });
    }

    /* JADX INFO: renamed from: h3 */
    public final void m78028h3() {
        try {
            MediaPlayer mediaPlayer = this.f81658h;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    this.f81658h.stop();
                }
                this.f81658h.release();
                this.f81658h = null;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "stopVoice error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: i1 */
    public boolean m78029i1(String str, String str2, String str3) {
        if (this.f81669s == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C14997m.m77532b("WhatsAppMsgHelper", "downloadMediaById: client/chatJid/messageId/destPath empty");
            return false;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str3);
            try {
                this.f81669s.downloadMedia(str, str2, fileOutputStream);
                boolean z10 = new File(str3).length() > 0;
                if (!z10) {
                    C14997m.m77532b("WhatsAppMsgHelper", "downloadMediaById: downloaded empty file, chat=" + str + ", msgId=" + str2);
                }
                fileOutputStream.close();
                return z10;
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "downloadMediaById error: " + m77886Q2(e10));
            return false;
        }
    }

    /* JADX INFO: renamed from: i2 */
    public void m78030i2(e eVar) {
        this.f81632D = eVar;
        WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null || !this.f81651a) {
            C14997m.m77534d("WhatsAppMsgHelper", "logoutAndNotifyWatch: sdk not initialized, reset local only");
            m78018e1();
            if (eVar != null) {
                eVar.mo77844a(false);
                return;
            }
            return;
        }
        try {
            watchChatSDKClient.logout();
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "logout error: " + m77886Q2(e10));
            m78018e1();
            if (eVar != null) {
                eVar.mo77844a(false);
            }
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final String m78031j1(String str) {
        if (str != null) {
            String str2 = this.f81639K.get(str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            if (str.endsWith("@g.us")) {
                String str3 = this.f81638J.get(str);
                if (!TextUtils.isEmpty(str3)) {
                    return str3;
                }
            }
        }
        C14997m.m77534d("WhatsAppMsgHelper", "echoTitle: cache miss for " + str + ", fallback to loginUserNick");
        return this.f81657g;
    }

    /* JADX INFO: renamed from: j3, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m78016d2(final f fVar) {
        WatchChatSDKClient watchChatSDKClient;
        if (!this.f81651a || (watchChatSDKClient = this.f81669s) == null) {
            C14997m.m77532b("WhatsAppMsgHelper", "takeQRCode: sdk not initialized");
            if (this.f81652b || TextUtils.isEmpty(this.f81671u)) {
                return;
            }
            C14997m.m77534d("WhatsAppMsgHelper", "takeQRCode: defer until auth done");
            this.f81659i = fVar;
            m77980O2(new Runnable() { // from class: jl.b3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81134a.m78013c2(fVar);
                }
            });
            return;
        }
        try {
            watchChatSDKClient.isLoggedIn();
            this.f81659i = fVar;
            final WatchChatSDKClient watchChatSDKClient2 = this.f81669s;
            try {
                if (!this.f81661k.compareAndSet(false, true)) {
                    C14997m.m77534d("WhatsAppMsgHelper", "takeQRCode: login already in flight, ignore");
                    return;
                }
                this.f81662l = false;
                this.f81663m = 0;
                this.f81664n = false;
                m78025g3();
                new Thread(new Runnable() { // from class: jl.d3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f81176a.m78022f2(watchChatSDKClient2);
                    }
                }, "whatsapp-login").start();
            } catch (Exception e10) {
                C14997m.m77532b("WhatsAppMsgHelper", "takeQRCode error: " + m77886Q2(e10));
            }
        } catch (Throwable th2) {
            C14997m.m77532b("WhatsAppMsgHelper", "takeQRCode: client unusable, re-init. reason=" + th2.getMessage());
            m77967E2();
            if (TextUtils.isEmpty(this.f81671u)) {
                return;
            }
            String str = this.f81671u;
            String str2 = this.f81672v;
            m77980O2(new Runnable() { // from class: jl.c3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81142a.m78016d2(fVar);
                }
            });
            m78061z1(str, str2);
        }
    }

    /* JADX INFO: renamed from: k1 */
    public final void m78033k1(Runnable runnable) {
        synchronized (this.f81645Q) {
            try {
                if (this.f81644P == null) {
                    this.f81644P = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: jl.h3
                        @Override // java.util.concurrent.ThreadFactory
                        public final Thread newThread(Runnable runnable2) {
                            return C15066z3.m77937q(runnable2);
                        }
                    });
                }
                this.f81644P.execute(runnable);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k2 */
    public final void m78034k2() {
        if (!this.f81654d || this.f81669s == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f81642N < 60000) {
            return;
        }
        this.f81642N = jCurrentTimeMillis;
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        C14997m.m77533c("WhatsAppMsgHelper", "maybeRefetchContacts: contact cache miss, refetch");
        m77982P2(new Runnable() { // from class: jl.l3
            @Override // java.lang.Runnable
            public final void run() {
                C15066z3.m77899a(watchChatSDKClient);
            }
        });
    }

    /* JADX INFO: renamed from: l1 */
    public final void m78035l1(final String str, final String str2) {
        m78033k1(new Runnable() { // from class: jl.x3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81610a.m77975M1(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: l2 */
    public final long m78036l2() {
        long andIncrement = this.f81660j.getAndIncrement();
        try {
            C21275b0.f103086a.m99175p("whatsapp_msg_seq_next", Long.valueOf(this.f81660j.get()));
            return andIncrement;
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "persist msgSeq error: " + e10.getMessage());
            return andIncrement;
        }
    }

    /* JADX INFO: renamed from: m1 */
    public final void m78037m1() {
        if (this.f81634F) {
            return;
        }
        this.f81634F = true;
        MyApp.f69527f.m66896a().registerActivityLifecycleCallbacks(new c());
    }

    /* JADX INFO: renamed from: m2 */
    public synchronized long[] m78038m2() {
        long jM77906c1;
        jM77906c1 = m77906c1(System.currentTimeMillis(), this.f81649U);
        this.f81649U = jM77906c1;
        return new long[]{jM77906c1 / 1000, BTCommandManager.toVoiceIdFromUtcMillis(jM77906c1)};
    }

    /* JADX INFO: renamed from: n1 */
    public final void m78039n1() {
        if (this.f81633E != null) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) MyApp.f69527f.m66896a().getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            this.f81633E = new b();
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), this.f81633E);
        } catch (Exception e10) {
            this.f81633E = null;
            C14997m.m77532b("WhatsAppMsgHelper", "ensureNetworkWatcher error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: n2 */
    public void m78040n2() {
        if (C21295i.m99214c()) {
            if (this.f81651a || this.f81654d || m77955y1()) {
                C14997m.m77533c("WhatsAppMsgHelper", "notifyUnbindLogoutToWatch: push not-logged-in + logout before unbind");
                m78001X2(0);
                m78004Y2(5, true);
            }
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final void m78041o1(final Runnable runnable) {
        final WatchChatSDKClient watchChatSDKClient = this.f81669s;
        if (watchChatSDKClient == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        try {
            m77982P2(new Runnable() { // from class: jl.u3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81587a.m77977N1(watchChatSDKClient, runnable);
                }
            });
        } catch (Exception e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "fillLoginUserNick dispatch error: " + m77886Q2(e10));
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    /* JADX INFO: renamed from: o2 */
    public final void m78042o2() {
        if (this.f81651a || this.f81652b || TextUtils.isEmpty(this.f81671u)) {
            return;
        }
        C14997m.m77534d("WhatsAppMsgHelper", "app foreground but sdk not initialized, retry init now");
        m77996W0();
        m78061z1(this.f81671u, this.f81672v);
    }

    /* JADX INFO: renamed from: p2 */
    public final void m78043p2(String str) {
        if (TextUtils.isEmpty(str)) {
            C14997m.m77534d("WhatsAppMsgHelper", "parseChatsIntoCache: empty chats json");
            return;
        }
        try {
            JsonArray asJsonArray = JsonParser.parseString(str).getAsJsonArray();
            String strSubstring = "";
            int i10 = 0;
            for (int i11 = 0; i11 < asJsonArray.size(); i11++) {
                JsonObject asJsonObject = asJsonArray.get(i11).getAsJsonObject();
                String strM78048s1 = m78048s1(asJsonObject, "jid");
                String strM78048s2 = m78048s1(asJsonObject, "name");
                if (!TextUtils.isEmpty(strM78048s1) && !TextUtils.isEmpty(strM78048s2)) {
                    if (strSubstring.isEmpty() && strM78048s1.contains("@")) {
                        strSubstring = strM78048s1.substring(strM78048s1.lastIndexOf(64));
                    }
                    if (!this.f81640L.containsKey(strM78048s1)) {
                        this.f81640L.put(strM78048s1, strM78048s2);
                        i10++;
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("parseChatsIntoCache: ");
            sb2.append(i10);
            sb2.append(WatchConstant.FAT_FS_ROOT);
            sb2.append(asJsonArray.size());
            sb2.append(" chats cached, first jid shape=");
            sb2.append(strSubstring);
            sb2.append(asJsonArray.size() > 0 ? ", entry keys=" + asJsonArray.get(0).getAsJsonObject().keySet() : "");
            C14997m.m77533c("WhatsAppMsgHelper", sb2.toString());
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "parseChatsIntoCache error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final boolean m78044q1(JsonObject jsonObject, String str) {
        if (jsonObject == null || !jsonObject.has(str) || jsonObject.get(str).isJsonNull()) {
            return false;
        }
        try {
            return jsonObject.get(str).getAsBoolean();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: q2 */
    public final void m78045q2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JsonArray asJsonArray = JsonParser.parseString(str).getAsJsonArray();
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < asJsonArray.size(); i12++) {
                JsonObject asJsonObject = asJsonArray.get(i12).getAsJsonObject();
                String strM78048s1 = m78048s1(asJsonObject, "jid");
                String strM78048s2 = m78048s1(asJsonObject, "name");
                if (!TextUtils.isEmpty(strM78048s1) && !TextUtils.isEmpty(strM78048s2)) {
                    this.f81640L.put(strM78048s1, strM78048s2);
                    i10++;
                }
                if (strM78048s2 != null && !strM78048s2.isEmpty() && asJsonObject.has("aliases") && asJsonObject.get("aliases").isJsonArray()) {
                    for (JsonElement jsonElement : asJsonObject.getAsJsonArray("aliases")) {
                        if (jsonElement != null && !jsonElement.isJsonNull()) {
                            String asString = jsonElement.getAsString();
                            if (!TextUtils.isEmpty(asString)) {
                                this.f81640L.put(asString, strM78048s2);
                                i11++;
                            }
                        }
                    }
                }
            }
            C14997m.m77533c("WhatsAppMsgHelper", "parseContactsIntoCache: " + i10 + WatchConstant.FAT_FS_ROOT + asJsonArray.size() + " contacts cached (+" + i11 + " alias keys)");
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "parseContactsIntoCache error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: r1 */
    public final long m78046r1(JsonObject jsonObject, String str) {
        if (jsonObject == null || !jsonObject.has(str) || jsonObject.get(str).isJsonNull()) {
            return 0L;
        }
        try {
            return jsonObject.get(str).getAsLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m78047r2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JsonArray asJsonArray = JsonParser.parseString(str).getAsJsonArray();
            int i10 = 0;
            for (int i11 = 0; i11 < asJsonArray.size(); i11++) {
                JsonObject asJsonObject = asJsonArray.get(i11).getAsJsonObject();
                String strM78048s1 = m78048s1(asJsonObject, "jid");
                String strM78048s2 = m78048s1(asJsonObject, "name");
                if (!TextUtils.isEmpty(strM78048s1) && !TextUtils.isEmpty(strM78048s2) && !this.f81638J.containsKey(strM78048s1)) {
                    this.f81638J.put(strM78048s1, strM78048s2);
                    i10++;
                }
            }
            C14997m.m77533c("WhatsAppMsgHelper", "parseGroupsIntoCache: " + i10 + WatchConstant.FAT_FS_ROOT + asJsonArray.size() + " groups seeded");
        } catch (Exception e10) {
            C14997m.m77534d("WhatsAppMsgHelper", "parseGroupsIntoCache error: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: s1 */
    public final String m78048s1(JsonObject jsonObject, String str) {
        if (jsonObject == null || !jsonObject.has(str) || jsonObject.get(str).isJsonNull()) {
            return null;
        }
        return jsonObject.get(str).getAsString();
    }

    /* JADX INFO: renamed from: s2 */
    public final String m78049s2(int i10) {
        return MyApp.f69527f.m66896a().getString(i10);
    }

    /* JADX INFO: renamed from: t1 */
    public String m78050t1() {
        return this.f81656f;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m78051t2(String str) {
        m78028h3();
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f81658h = mediaPlayer;
            mediaPlayer.setDataSource(str);
            this.f81658h.prepare();
            this.f81658h.start();
            this.f81658h.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: jl.f3
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    this.f81210a.m77981P1(mediaPlayer2);
                }
            });
        } catch (IOException e10) {
            C14997m.m77532b("WhatsAppMsgHelper", "playAudio error: " + m77886Q2(e10));
        }
    }

    /* JADX INFO: renamed from: u1 */
    public final JsonObject m78052u1(JsonObject jsonObject) {
        if (jsonObject != null && jsonObject.has("mediaInfo") && jsonObject.get("mediaInfo").isJsonObject()) {
            return jsonObject.getAsJsonObject("mediaInfo");
        }
        return null;
    }

    /* JADX INFO: renamed from: u2 */
    public void m78053u2(String str, long j10) {
        C16506e0 c16506e0M77569a = C15007o.m77569a(str, j10);
        if (c16506e0M77569a != null && !TextUtils.isEmpty(c16506e0M77569a.m82965d())) {
            m78051t2(c16506e0M77569a.m82965d());
            return;
        }
        C14997m.m77532b("WhatsAppMsgHelper", "playVoice: not found chatJID=" + str + ", msgSeq=" + j10);
    }

    /* JADX INFO: renamed from: v1 */
    public final String m78054v1(JsonObject jsonObject) {
        JsonObject jsonObjectM78052u1 = m78052u1(jsonObject);
        if (jsonObjectM78052u1 == null) {
            return null;
        }
        String strM78048s1 = m78048s1(jsonObjectM78052u1, "url");
        return TextUtils.isEmpty(strM78048s1) ? m78048s1(jsonObjectM78052u1, "mediaId") : strM78048s1;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m78055v2(String str, String str2, String str3, long j10, long j11, boolean z10) {
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, str2, j10, j11);
        wCAppSendMsgBeanM77990U0.setMsgContent(str3);
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, WeChatMsgType.TEXT.getValue() + (z10 ? (byte) 16 : (byte) 0));
    }

    /* JADX INFO: renamed from: w1 */
    public final void m78056w1(String str) {
        m78039n1();
        if (TextUtils.isEmpty(this.f81671u)) {
            C14997m.m77532b("WhatsAppMsgHelper", "init failed(" + str + ") after retries, no command to watch");
            this.f81673w = 0;
            return;
        }
        if (m77860G1(str)) {
            this.f81675y = System.currentTimeMillis() + 300000;
            this.f81673w = 0;
            C14997m.m77532b("WhatsAppMsgHelper", "init failed(" + str + "), rate-limited, cooldown 300s");
            m77987S2(300000L);
            return;
        }
        int i10 = this.f81673w;
        long[] jArr = f81627W;
        if (i10 >= jArr.length) {
            C14997m.m77532b("WhatsAppMsgHelper", "init failed(" + str + ") after retries, no command to watch");
            this.f81673w = 0;
            m77992U2();
            return;
        }
        this.f81673w = i10 + 1;
        long j10 = jArr[i10];
        C14997m.m77534d("WhatsAppMsgHelper", "init failed(" + str + "), retry #" + this.f81673w + " in " + j10 + "ms");
        m77987S2(j10);
    }

    /* JADX INFO: renamed from: w2 */
    public void m78057w2(String str, String str2, long j10) {
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, m78031j1(str), System.currentTimeMillis() / 1000, j10);
        WeChatMsgType weChatMsgType = WeChatMsgType.TEXT;
        wCAppSendMsgBeanM77990U0.setMsgType(weChatMsgType);
        wCAppSendMsgBeanM77990U0.setMsgContent(str2);
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, weChatMsgType.getValue() + 16);
        m77993V0(j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x02b5, code lost:
    
        if (r3.equals(com.jieli.component.audio.AudioConfig.DIR_AUDIO) != false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0305, code lost:
    
        if (r3.equals("gif") != false) goto L131;
     */
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77975M1(String str, String str2) {
        String str3;
        String accountSlotId;
        boolean z10;
        boolean z11;
        boolean z12;
        String str4;
        long j10;
        long j11;
        C15066z3 c15066z3 = this;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(str2).getAsJsonObject();
            String strM78048s1 = c15066z3.m78048s1(asJsonObject, "slotId");
            if (!TextUtils.isEmpty(strM78048s1)) {
                try {
                    WatchChatSDKClient watchChatSDKClient = c15066z3.f81669s;
                    accountSlotId = watchChatSDKClient != null ? watchChatSDKClient.getAccountSlotId() : null;
                } catch (Exception e10) {
                    C14997m.m77532b("WhatsAppMsgHelper", "handleNewMessage getAccountSlotId error: " + m77886Q2(e10));
                }
                if (accountSlotId != null && !strM78048s1.equals(accountSlotId)) {
                    C14997m.m77534d("WhatsAppMsgHelper", "handleNewMessage: drop message from other account slot");
                    return;
                }
            }
            String strM78048s2 = c15066z3.m78048s1(asJsonObject, "messageId");
            if (c15066z3.m77962C1(strM78048s2)) {
                C14997m.m77534d("WhatsAppMsgHelper", "handleNewMessage: drop duplicated delivery " + strM78048s2);
                return;
            }
            boolean z13 = c15066z3.m78044q1(asJsonObject, "isFromMe") || c15066z3.m78044q1(asJsonObject, "fromMe");
            if (z13 && c15066z3.m77970H1(strM78048s2)) {
                C14997m.m77531a("WhatsAppMsgHelper", "handleNewMessage: skip echoed self message " + strM78048s2);
                return;
            }
            String strM78048s3 = c15066z3.m78048s1(asJsonObject, "messageType");
            String strM78048s4 = c15066z3.m78048s1(asJsonObject, "senderName");
            String strM78048s5 = c15066z3.m78048s1(asJsonObject, "senderJid");
            String strM78048s6 = c15066z3.m78048s1(asJsonObject, "chatName");
            String strM78048s7 = c15066z3.m78048s1(asJsonObject, "messageCont");
            long jM78046r1 = c15066z3.m78046r1(asJsonObject, "messageTime");
            try {
                long jM78036l2 = c15066z3.m78036l2();
                boolean zEndsWith = str.endsWith("@g.us");
                if (zEndsWith && !TextUtils.isEmpty(strM78048s6)) {
                    c15066z3.f81638J.put(str, strM78048s6);
                }
                String strM77973K2 = c15066z3.m77973K2(str, strM78048s4, strM78048s6);
                if (zEndsWith == 0) {
                    z10 = z13;
                    if (!c15066z3.f81640L.containsKey(str)) {
                        c15066z3.m78034k2();
                    }
                } else {
                    z10 = z13;
                }
                if (!TextUtils.isEmpty(strM77973K2)) {
                    c15066z3.f81639K.put(str, strM77973K2);
                }
                String str5 = TextUtils.isEmpty(strM78048s5) ? null : c15066z3.f81640L.get(strM78048s5);
                String strM77866I2 = m77866I2(str5, strM78048s4);
                String str6 = (z10 || !zEndsWith || TextUtils.isEmpty(strM77866I2)) ? "" : strM77866I2 + ": ";
                String strConcat = str6.concat(strM78048s7 == null ? "" : strM78048s7);
                if (!z10 && zEndsWith != 0 && str5 == null && !TextUtils.isEmpty(strM78048s5)) {
                    c15066z3.m78034k2();
                }
                StringBuilder sb2 = new StringBuilder("handleNewMessage: type=");
                sb2.append(strM78048s3);
                sb2.append(", sender=");
                sb2.append(strM78048s4);
                sb2.append(", senderJid=");
                sb2.append(strM78048s5);
                sb2.append(", chat=");
                sb2.append(strM78048s6);
                sb2.append(", seq=");
                sb2.append(jM78036l2);
                sb2.append(", title=");
                sb2.append(strM77973K2);
                sb2.append(zEndsWith != 0 ? ", groupCacheHit=" + c15066z3.f81638J.containsKey(str) + ", groupCacheSize=" + c15066z3.f81638J.size() : "");
                String string = sb2.toString();
                str3 = "WhatsAppMsgHelper";
                try {
                    C14997m.m77531a(str3, string);
                    String str7 = strM78048s3 == null ? "" : strM78048s3;
                    switch (str7.hashCode()) {
                        case -1890252483:
                            String str8 = str6;
                            boolean z14 = z10;
                            if (str7.equals("sticker")) {
                                c15066z3.m78055v2(str, strM77973K2, str8 + c15066z3.m78049s2(R.string.chat_placeholder_sticker), jM78046r1, jM78036l2, z14);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 102340:
                            z11 = z10;
                            break;
                        case 111344:
                            try {
                                if (!str7.equals("ptt")) {
                                    C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                                }
                                m78026h1(str, strM77973K2, str6, asJsonObject, jM78046r1, jM78036l2, z10);
                            } catch (Exception e11) {
                                e = e11;
                                C14997m.m77532b(str3, "handleNewMessage error: " + m77886Q2(e));
                            }
                            break;
                        case 3556653:
                            z12 = z10;
                            if (str7.equals(TextBundle.TEXT_ENTRY)) {
                                str4 = strM77973K2;
                                j10 = jM78046r1;
                                j11 = jM78036l2;
                                c15066z3 = this;
                                c15066z3.m78060y2(str, str4, strConcat, j10, j11, z12);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 93166550:
                            break;
                        case 100313435:
                            boolean z15 = z10;
                            if (str7.equals("image")) {
                                m78024g1(str, strM77973K2, str6, asJsonObject, jM78046r1, jM78036l2, z15);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 112202875:
                            boolean z16 = z10;
                            if (str7.equals("video")) {
                                c15066z3 = this;
                                z11 = z16;
                                c15066z3.m78055v2(str, strM77973K2, str6 + c15066z3.m78049s2(R.string.chat_placeholder_video), jM78046r1, jM78036l2, z11);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 861720859:
                            boolean z17 = z10;
                            if (str7.equals("document")) {
                                c15066z3.m78055v2(str, strM77973K2, str6 + c15066z3.m78049s2(R.string.chat_placeholder_file), jM78046r1, jM78036l2, z17);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 951526432:
                            boolean z18 = z10;
                            if (str7.equals("contact")) {
                                c15066z3.m78055v2(str, strM77973K2, str6 + c15066z3.m78049s2(R.string.chat_placeholder_contact_card), jM78046r1, jM78036l2, z18);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 1708780659:
                            j11 = jM78036l2;
                            j10 = jM78046r1;
                            boolean z19 = z10;
                            if (str7.equals("extended_text")) {
                                str4 = strM77973K2;
                                z12 = z19;
                                c15066z3.m78060y2(str, str4, strConcat, j10, j11, z12);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        case 1901043637:
                            if (str7.equals("location")) {
                                c15066z3.m78055v2(str, strM77973K2, str6 + c15066z3.m78049s2(R.string.chat_placeholder_location), jM78046r1, jM78036l2, z10);
                            }
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                        default:
                            C14997m.m77534d(str3, "handleNewMessage: unsupported type=" + strM78048s3);
                            break;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Exception e13) {
                e = e13;
                str3 = "WhatsAppMsgHelper";
            }
        } catch (Exception e14) {
            e = e14;
            str3 = "WhatsAppMsgHelper";
            C14997m.m77532b(str3, "handleNewMessage error: " + m77886Q2(e));
        }
    }

    /* JADX INFO: renamed from: x2 */
    public void m78059x2(String str, int i10, long j10, long j11, long j12) {
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, m78031j1(str), j11, j10);
        WeChatMsgType weChatMsgType = WeChatMsgType.VOICE;
        wCAppSendMsgBeanM77990U0.setMsgType(weChatMsgType);
        wCAppSendMsgBeanM77990U0.setMsgContent("");
        wCAppSendMsgBeanM77990U0.setVoiceDuration(i10);
        if (C14946d0.m77395C()) {
            C15002n.f81319a.m77560z(j12);
        }
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, weChatMsgType.getValue() + 16, j12);
        m77993V0(j10);
    }

    /* JADX INFO: renamed from: y2 */
    public final void m78060y2(String str, String str2, String str3, long j10, long j11, boolean z10) {
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, str2, j10, j11);
        wCAppSendMsgBeanM77990U0.setMsgContent(str3);
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, WeChatMsgType.TEXT.getValue() + (z10 ? (byte) 16 : (byte) 0));
    }

    /* JADX INFO: renamed from: z1 */
    public void m78061z1(final String str, final String str2) {
        if (!C21295i.m99214c()) {
            C14997m.m77534d("WhatsAppMsgHelper", "whatsapp assistant disabled for this flavor, skip init");
            return;
        }
        if (this.f81651a) {
            C14997m.m77534d("WhatsAppMsgHelper", "already initialized, resend auth state");
            m77995V2(true);
            return;
        }
        if (this.f81652b) {
            C14997m.m77534d("WhatsAppMsgHelper", "init already in progress, skip");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C14997m.m77532b("WhatsAppMsgHelper", "init: mac is empty");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.f81675y) {
            long j10 = this.f81675y - jCurrentTimeMillis;
            C14997m.m77534d("WhatsAppMsgHelper", "init in rate-limit cooldown, retry in " + j10 + "ms");
            m77987S2(j10);
            return;
        }
        m78037m1();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j11 = this.f81630B;
        long j12 = jCurrentTimeMillis2 - j11;
        if (j11 > 0 && j12 < 5000) {
            long j13 = 5000 - j12;
            C14997m.m77534d("WhatsAppMsgHelper", "init throttled, retry in " + j13 + "ms");
            m77987S2(j13);
            return;
        }
        this.f81630B = System.currentTimeMillis();
        this.f81671u = str;
        this.f81672v = str2;
        this.f81652b = true;
        m78023f3();
        if (TextUtils.isEmpty(str2)) {
            str2 = "1694dab318854c772bb1933479f42f17";
        }
        new Thread(new Runnable() { // from class: jl.i3
            @Override // java.lang.Runnable
            public final void run() {
                this.f81273a.m77979O1(str, str2);
            }
        }, "whatsapp-auth").start();
    }

    /* JADX INFO: renamed from: z2 */
    public final void m78062z2(String str, String str2, long j10, long j11, boolean z10) {
        WCAppSendMsgBean wCAppSendMsgBeanM77990U0 = m77990U0(str, str2, j10, j11);
        wCAppSendMsgBeanM77990U0.setMsgContent("");
        wCAppSendMsgBeanM77990U0.setVoiceDuration(1);
        BTCommandManager.getInstance().command_a2d_sync_msg_2_device(wCAppSendMsgBeanM77990U0, WeChatMsgType.VOICE.getValue() + (z10 ? (byte) 16 : (byte) 0));
    }
}
