package com.baidu.navcore.tts;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.baidu.navisdk.C4815i;
import com.baidu.navisdk.adapter.IBNTTSManager;
import com.baidu.navisdk.adapter.struct.BNTTsInitConfig;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.C4621c;
import com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.tts.BNTTS;
import com.baidu.navisdk.tts.BNTTSPlayer;
import com.baidu.navisdk.tts.BNTTSUtils;
import com.baidu.navisdk.tts.ITTSInitListener;
import com.baidu.navisdk.tts.OnTTSStateChangedListener;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class BaseTTSPlayer implements IBNTTSManager {

    /* JADX INFO: renamed from: o */
    private static volatile BaseTTSPlayer f20981o;

    /* JADX INFO: renamed from: g */
    private Handler f20988g;

    /* JADX INFO: renamed from: i */
    private boolean f20990i;

    /* JADX INFO: renamed from: j */
    private boolean f20991j;

    /* JADX INFO: renamed from: k */
    private C4256a f20992k;

    /* JADX INFO: renamed from: l */
    private Method f20993l;

    /* JADX INFO: renamed from: a */
    private final ConditionVariable f20982a = new ConditionVariable();

    /* JADX INFO: renamed from: b */
    private C4257b f20983b = null;

    /* JADX INFO: renamed from: c */
    private C4257b f20984c = null;

    /* JADX INFO: renamed from: d */
    private C4257b f20985d = null;

    /* JADX INFO: renamed from: e */
    private C4257b f20986e = null;

    /* JADX INFO: renamed from: f */
    private C4257b f20987f = null;

    /* JADX INFO: renamed from: h */
    private int f20989h = -99;

    /* JADX INFO: renamed from: m */
    private IBNTTSPlayerListener f20994m = null;

    /* JADX INFO: renamed from: n */
    private IBNTTSManager.IOnTTSPlayStateChangedListener f20995n = null;

    /* JADX INFO: renamed from: j */
    public static BaseTTSPlayer m18755j() {
        if (f20981o == null) {
            synchronized (BaseTTSPlayer.class) {
                try {
                    if (f20981o == null) {
                        f20981o = new BaseTTSPlayer();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f20981o;
    }

    /* JADX INFO: renamed from: k */
    private void m18756k() {
        IBNTTSPlayerListener iBNTTSPlayerListener = this.f20994m;
        if (iBNTTSPlayerListener != null) {
            TTSPlayerControl.setTTSPlayerListener(iBNTTSPlayerListener);
        } else {
            TTSPlayerControl.setTTSPlayerListener(new IBNTTSPlayerListener() { // from class: com.baidu.navcore.tts.BaseTTSPlayer.5
                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int cancelAudio() {
                    return -1;
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public String getCurTTSSpeech() {
                    return "";
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int getCurrentVolume() {
                    return BaseTTSPlayer.m18755j().m18759a();
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int getTTSState() {
                    return BaseTTSPlayer.m18755j().m18765d();
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public boolean hasInitialized() {
                    return BaseTTSPlayer.m18755j().m18763b() == 2;
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void initTTSPlayer() {
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void pauseTTS() {
                    BaseTTSPlayer.m18755j().m18767f();
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void phoneCalling() {
                    BaseTTSPlayer.m18755j().m18770i();
                    BaseTTSPlayer.m18755j().m18769h();
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void phoneHangUp() {
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int playAudio(String str, IBNTTSPlayerListener.InterfaceC4611a interfaceC4611a) {
                    return -1;
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int playTTSText(int i10, String str, String str2, int i11, String str3, String str4, boolean z10) {
                    LogUtil.out("BaseTTSPlayer", "tts -- playTTSText speech = " + str + ", bPreempt = " + i11 + ", pStrTag = " + str2 + ", speechId = " + str3);
                    return BaseTTSPlayer.m18755j().m18760a(str, str2, str3, i11 == 1);
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int playXDTTSText(C4621c c4621c) {
                    return BaseTTSPlayer.m18755j().m18760a(c4621c.m20717d(), c4621c.m20714c(), c4621c.m20719e(), c4621c.m20709a());
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void releaseTTSPlayer() {
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void resumeTTS() {
                    if (!C5098a.m23421a()) {
                        LogUtil.out("BaseTTSPlayer", "resumeTTS --> init is failed.");
                    } else {
                        BaseTTSPlayer.m18755j().m18768g();
                        JNIGuidanceControl.getInstance().setTTSPlayEnd();
                    }
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void setEnableTimeOut(boolean z10) {
                    BaseTTSPlayer.m18755j().m18762a(z10);
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void setTTSVolume(int i10) {
                    LogUtil.out("BaseTTSPlayer", "setTTSVolume: " + i10);
                    BaseTTSPlayer.m18755j().m18761a(i10);
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public void stopTTS() {
                    BaseTTSPlayer.m18755j().m18770i();
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int playXDTTSText(int i10, String str, String str2, int i11, String str3, String str4) {
                    return 0;
                }

                @Override // com.baidu.navisdk.comapi.tts.IBNTTSPlayerListener
                public int playTTSText(C4621c c4621c) {
                    return BaseTTSPlayer.m18755j().m18760a(c4621c.m20717d(), c4621c.m20714c(), c4621c.m20719e(), c4621c.m20709a());
                }
            });
        }
        TTSPlayerControl.init();
    }

    /* JADX INFO: renamed from: l */
    private void m18757l() {
        try {
            Method declaredMethod = BNTTSPlayer.class.getDeclaredMethod("playTTSText", String.class, String.class, Boolean.TYPE);
            this.f20993l = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m18758m() {
    }

    /* JADX INFO: renamed from: a */
    public int m18760a(String str, final String str2, final String str3, final boolean z10) {
        if (BNSettingManager.getVoiceModeQuite()) {
            return 0;
        }
        if (BNSettingManager.getVoiceMode() == 2 && C6784b.m34170h0()) {
            return 0;
        }
        if (m18763b() == 0) {
            LogUtil.out("BaseTTSPlayer", "tts not init");
            return 0;
        }
        if (str != null && str.length() != 0) {
            if (!this.f20990i) {
                if (str.startsWith("叮")) {
                    C4257b c4257b = this.f20983b;
                    if (c4257b != null) {
                        c4257b.m18776a();
                    }
                    m18758m();
                    return 1;
                }
                if (str.startsWith("嗒嗒嗒")) {
                    C4257b c4257b2 = this.f20985d;
                    if (c4257b2 != null) {
                        c4257b2.m18776a();
                    }
                    m18758m();
                    return 1;
                }
                if (str.startsWith("嘀嘀嘀")) {
                    C4257b c4257b3 = this.f20984c;
                    if (c4257b3 != null) {
                        c4257b3.m18776a();
                    }
                    str = str.substring(3);
                    if (TextUtils.isEmpty(str)) {
                        m18758m();
                        return 1;
                    }
                } else {
                    if (str.startsWith("当当")) {
                        C4257b c4257b4 = this.f20986e;
                        if (c4257b4 != null) {
                            c4257b4.m18776a();
                        }
                        m18758m();
                        return 1;
                    }
                    if (str.startsWith("嘀咕")) {
                        C4257b c4257b5 = this.f20987f;
                        if (c4257b5 != null) {
                            c4257b5.m18776a();
                        }
                        m18758m();
                        return 1;
                    }
                    if (this.f20992k != null && !TextUtils.isEmpty(str)) {
                        str = this.f20992k.m18772a(str);
                        if (TextUtils.isEmpty(str)) {
                            m18758m();
                            return 1;
                        }
                    }
                }
                final String str4 = str;
                AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
                boolean zMo21251y0 = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21251y0() : false;
                if (BNCommSettingManager.getInstance().getVoiceMode() == 3 && zMo21251y0) {
                    return 0;
                }
                this.f20988g.postDelayed(new Runnable() { // from class: com.baidu.navcore.tts.BaseTTSPlayer.4
                    @Override // java.lang.Runnable
                    public void run() {
                        LogUtil.out("BaseTTSPlayer", "playTTSText > " + str4);
                        try {
                            BaseTTSPlayer.this.f20993l.invoke(BNTTSPlayer.getInstance(), str4, str3, Boolean.valueOf(z10));
                        } catch (Exception e10) {
                            e10.printStackTrace();
                        }
                        TTSPlayerControl.setTTSTextPlayResult(str2);
                    }
                }, 200L);
                return 0;
            }
            LogUtil.out("BaseTTSPlayer", " BaseTTSPlayer playTTSText bStopVoiceOutput " + this.f20990i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public int m18763b() {
        return BNTTS.getInitState();
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m18765d() {
        int i10;
        this.f20989h = -99;
        this.f20988g.post(new Runnable() { // from class: com.baidu.navcore.tts.BaseTTSPlayer.3
            @Override // java.lang.Runnable
            public void run() {
                BaseTTSPlayer.this.f20989h = BNTTS.getTTSState();
                BaseTTSPlayer.this.f20982a.open();
            }
        });
        this.f20982a.block(1000L);
        this.f20982a.close();
        i10 = this.f20989h;
        if (i10 == -99) {
            i10 = 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public boolean m18766e() {
        return this.f20991j;
    }

    /* JADX INFO: renamed from: f */
    public void m18767f() {
        this.f20990i = true;
        BNTTS.pauseTTS();
    }

    /* JADX INFO: renamed from: g */
    public void m18768g() {
        this.f20990i = false;
        BNTTS.resumeTTS();
    }

    /* JADX INFO: renamed from: h */
    public void m18769h() {
        C4257b c4257b = this.f20983b;
        if (c4257b != null) {
            c4257b.m18777b();
        }
        C4257b c4257b2 = this.f20984c;
        if (c4257b2 != null) {
            c4257b2.m18777b();
        }
        C4257b c4257b3 = this.f20985d;
        if (c4257b3 != null) {
            c4257b3.m18777b();
        }
        C4257b c4257b4 = this.f20986e;
        if (c4257b4 != null) {
            c4257b4.m18777b();
        }
        C4257b c4257b5 = this.f20987f;
        if (c4257b5 != null) {
            c4257b5.m18777b();
        }
        C4256a c4256a = this.f20992k;
        if (c4256a != null) {
            c4256a.m18773a();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m18770i() {
        BNTTS.stopTTS();
    }

    @Override // com.baidu.navisdk.adapter.IBNTTSManager
    public void initTTS(BNTTsInitConfig bNTTsInitConfig) {
        C4815i.m21698b().m21701a("initTTS");
        HandlerThread handlerThread = new HandlerThread("BNTTSPlayer");
        handlerThread.start();
        this.f20988g = new Handler(handlerThread.getLooper());
        m18751a(bNTTsInitConfig.context);
        try {
            m18752a(bNTTsInitConfig);
        } catch (Throwable th2) {
            LogUtil.out("BaseTTSPlayer", th2.getMessage());
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNTTSManager
    public void setOnTTSStateChangedListener(IBNTTSManager.IOnTTSPlayStateChangedListener iOnTTSPlayStateChangedListener) {
        this.f20995n = iOnTTSPlayStateChangedListener;
    }

    @Override // com.baidu.navisdk.adapter.IBNTTSManager
    public void setRemovePolyphonicPinyin(boolean z10) {
        this.f20991j = z10;
    }

    /* JADX INFO: renamed from: c */
    public IBNTTSPlayerListener m18764c() {
        return this.f20994m;
    }

    @Override // com.baidu.navisdk.adapter.IBNTTSManager
    public void initTTS(IBNTTSManager.IBNOuterTTSPlayerCallback iBNOuterTTSPlayerCallback) {
        C4815i.m21698b().m21701a("initTTS -> out");
        this.f20994m = iBNOuterTTSPlayerCallback;
        m18756k();
    }

    /* JADX INFO: renamed from: a */
    private void m18752a(final BNTTsInitConfig bNTTsInitConfig) {
        BNTTS.setTTSLogEnable(LogUtil.OUT_LOGGABLE);
        BNTTS.init(bNTTsInitConfig.context, bNTTsInitConfig.appKey, bNTTsInitConfig.secretKey, bNTTsInitConfig.authsn, new ITTSInitListener() { // from class: com.baidu.navcore.tts.BaseTTSPlayer.1
            @Override // com.baidu.navisdk.tts.ITTSInitListener
            public void onFail(int i10) {
                C7411b.m39083r().m39086a("4.0.20.1684", "1", String.valueOf(i10));
                ITTSInitListener iTTSInitListener = bNTTsInitConfig.initListener;
                if (iTTSInitListener != null) {
                    iTTSInitListener.onFail(i10);
                }
            }

            @Override // com.baidu.navisdk.tts.ITTSInitListener
            public void onSuccess() {
                C7411b.m39083r().mo21702a("4.0.20.1684", "0");
                ITTSInitListener iTTSInitListener = bNTTsInitConfig.initListener;
                if (iTTSInitListener != null) {
                    iTTSInitListener.onSuccess();
                }
            }
        });
        m18757l();
        BNTTS.setOnTTSStateChangedListener(new OnTTSStateChangedListener() { // from class: com.baidu.navcore.tts.BaseTTSPlayer.2
            @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
            public void onPlayEnd(String str) {
                TTSPlayerControl.setTTSPlayStatus(false);
                ArrayList<TTSPlayerControl.InterfaceC4617f> tTSPlayStateListener = TTSPlayerControl.getTTSPlayStateListener();
                if (tTSPlayStateListener != null && tTSPlayStateListener.size() > 0) {
                    Iterator it = new ArrayList(tTSPlayStateListener).iterator();
                    while (it.hasNext()) {
                        ((TTSPlayerControl.InterfaceC4617f) it.next()).onPlayEnd(str);
                    }
                }
                Context contextM20959a = C4665a.m20958c().m20959a();
                if (contextM20959a != null) {
                    BNTTSUtils.releaseAudioFocus(contextM20959a);
                }
                if (BaseTTSPlayer.this.f20995n != null) {
                    BaseTTSPlayer.this.f20995n.onPlayEnd(str);
                }
            }

            @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
            public void onPlayError(int i10, String str) {
                TTSPlayerControl.setTTSPlayStatus(false);
                if (BaseTTSPlayer.this.f20995n != null) {
                    BaseTTSPlayer.this.f20995n.onPlayError(i10, str);
                }
            }

            @Override // com.baidu.navisdk.tts.OnTTSStateChangedListener
            public void onPlayStart() {
                TTSPlayerControl.setTTSPlayStatus(true);
                ArrayList<TTSPlayerControl.InterfaceC4617f> tTSPlayStateListener = TTSPlayerControl.getTTSPlayStateListener();
                if (tTSPlayStateListener != null && tTSPlayStateListener.size() > 0) {
                    Iterator it = new ArrayList(tTSPlayStateListener).iterator();
                    while (it.hasNext()) {
                        ((TTSPlayerControl.InterfaceC4617f) it.next()).mo20693a("1234556");
                    }
                }
                Context contextM20959a = C4665a.m20958c().m20959a();
                if (contextM20959a != null) {
                    if (BNCommSettingManager.getInstance().getPlayTTsVoiceMode() == 1) {
                        BNTTSUtils.requestAudioFocusToStopMusic(contextM20959a);
                    } else {
                        BNTTSUtils.requestAudioFocus(contextM20959a);
                    }
                }
                if (BaseTTSPlayer.this.f20995n != null) {
                    BaseTTSPlayer.this.f20995n.onPlayStart();
                }
            }
        });
        m18756k();
    }

    /* JADX INFO: renamed from: a */
    private void m18751a(Context context) {
        this.f20983b = new C4257b(context, C4662R.raw.ding);
        this.f20984c = new C4257b(context, C4662R.raw.dididi);
        this.f20985d = new C4257b(context, C4662R.raw.cruiser_pass);
        this.f20986e = new C4257b(context, C4662R.raw.overspeed);
        this.f20987f = new C4257b(context, C4662R.raw.multi_route);
        C4256a c4256a = new C4256a();
        this.f20992k = c4256a;
        c4256a.m18774a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m18762a(boolean z10) {
        BNTTS.setEnableTimeOut(z10);
    }

    /* JADX INFO: renamed from: a */
    public int m18759a() {
        return BNTTS.getCurrentVolume();
    }

    /* JADX INFO: renamed from: a */
    public void m18761a(int i10) {
        if (i10 > 15) {
            i10 = 15;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        BNTTS.setCurrentVolume(i10);
    }
}
