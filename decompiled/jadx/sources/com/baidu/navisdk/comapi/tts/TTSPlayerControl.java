package com.baidu.navisdk.comapi.tts;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4692h;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.interfaces.InterfaceC4712p;
import com.baidu.navisdk.framework.interfaces.commute.InterfaceC4681b;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.jni.nativeif.JNIStatisticsControl;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.C7279n0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTSPlayerControl {
    public static final String CAR_LIMIT_VOICE_TAG = "CarLimitVoice-";
    private static final String CRUISERVOICEPREFIX = "嗒嗒嗒";
    private static final String DINGVOICEBUFFER = "叮";
    private static final String HIGHTWAYVOICEPREFIX = "嘀嘀嘀";
    private static final String MULTI_ROUTE_VOICE = "嘀咕";
    private static final String OVER_SPEED_VOICE = "当当";
    public static final int PER_TTS_DEFAULT_SPEED = 5;
    public static final int PER_TTS_DEFAULT_VOL = 9;
    private static final String TTS_RES_FAIL = "Fail";
    private static final String TTS_RES_SUCCESS = "Success";
    private static IBNTTSPlayerListener mTtsPlayerListener;
    private static final C4622d mJNIStat = new C4622d();
    private static boolean mIsFellowSpeaking = false;
    private static boolean mIsTTSPlaying = false;
    private static boolean bStopVoiceOutput = false;
    private static boolean mPlayYawSound = true;
    private static C7279n0 mDingSound = null;
    private static C7279n0 mFastRouteSound = null;
    private static final C7279n0 mBlankSound = null;
    private static final HashMap<String, String> stasStrTagMap = null;
    private static final ArrayList<InterfaceC4617f> mOnTTSStateListenerList = new ArrayList<>();
    private static final ArrayList<InterfaceC4615d> sTTSBreakListenerList = new ArrayList<>();
    private static final List<InterfaceC4616e> sTTSInitList = new ArrayList();
    private static final InterfaceC4615d DUPLEX_BREAK_LISTENER = new C4612a();
    private static final String TAG = "TTSTTSPlayerControl";
    private static final HandlerC7426a mHandler = new HandlerC4613b(TAG);

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$a */
    public class C4612a implements InterfaceC4615d {
        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4615d
        /* JADX INFO: renamed from: a */
        public boolean mo20692a(C4621c c4621c) {
            if (c4621c.m20710b() != 1 || !C4338e.m19198E().m19255p() || !C4338e.m19198E().m19259t()) {
                return false;
            }
            C4338e.m19198E().m19229a(c4621c.m20717d());
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$b */
    public class HandlerC4613b extends HandlerC7426a {
        public HandlerC4613b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.arg1;
            if (message.what == 5556) {
                if (i10 == 1 || i10 == 3) {
                    TTSPlayerControl.setPhoneIn(true);
                    TTSPlayerControl.stopSound();
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    TTSPlayerControl.setPhoneIn(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$c */
    public class C4614c extends AbstractC7421f<String, String> {
        public C4614c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            TTSPlayerControl.initDingVoice();
            TTSPlayerControl.initFastRouteVoice();
            TTSPlayerControl.initBluetoothBlankVoice();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$d */
    public interface InterfaceC4615d {
        /* JADX INFO: renamed from: a */
        boolean mo20692a(C4621c c4621c);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$e */
    public interface InterfaceC4616e {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$f */
    public interface InterfaceC4617f {
        /* JADX INFO: renamed from: a */
        void mo20693a(String str);

        void onPlayEnd(String str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.TTSPlayerControl$g */
    public static class C4618g implements InterfaceC4617f {
    }

    public static void addTTSBreakListener(InterfaceC4615d interfaceC4615d) {
        ArrayList<InterfaceC4615d> arrayList = sTTSBreakListenerList;
        if (arrayList == null || interfaceC4615d == null) {
            return;
        }
        if (!arrayList.contains(interfaceC4615d)) {
            arrayList.add(interfaceC4615d);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "addTTSBreakListener,already added!!!," + interfaceC4615d);
        }
    }

    public static void addTTSInitCallback(InterfaceC4616e interfaceC4616e) {
        List<InterfaceC4616e> list = sTTSInitList;
        if (list == null || interfaceC4616e == null) {
            return;
        }
        if (!list.contains(interfaceC4616e)) {
            list.add(interfaceC4616e);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c(TAG, "addTTSInitCallback,already added!!!," + interfaceC4616e);
        }
    }

    public static void addTTSPlayStateListener(InterfaceC4617f interfaceC4617f) {
        ArrayList<InterfaceC4617f> arrayList = mOnTTSStateListenerList;
        if (arrayList == null || interfaceC4617f == null) {
            return;
        }
        if (!arrayList.contains(interfaceC4617f)) {
            arrayList.add(interfaceC4617f);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "addTTSPlayStateListener,already added!!!," + interfaceC4617f);
        }
    }

    @Deprecated
    public static int cancelAudio() {
        IBNTTSPlayerListener iBNTTSPlayerListener;
        if (getTTSState() != 2 || (iBNTTSPlayerListener = mTtsPlayerListener) == null) {
            return -1;
        }
        return iBNTTSPlayerListener.cancelAudio();
    }

    public static void clearTagMap() {
        HashMap<String, String> map = stasStrTagMap;
        if (map != null) {
            map.clear();
        }
    }

    private static int commonPlayTTS(C4621c c4621c) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "TTSPlayerControl.playTTSText(). data=" + c4621c + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener);
        }
        Iterator<InterfaceC4615d> it = sTTSBreakListenerList.iterator();
        while (it.hasNext()) {
            if (it.next().mo20692a(c4621c)) {
                return -2;
            }
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        boolean zMo21251y0 = abstractC4714bM21157g != null ? abstractC4714bM21157g.mo21251y0() : false;
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "commonPlayTTS: " + zMo21251y0);
        }
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (interfaceC4712pM21163m != null && interfaceC4712pM21163m.mo21190b() == 3 && zMo21251y0 && !isContainWarningVoice(c4621c.m20717d())) {
            if (!LogUtil.LOGGABLE) {
                return -3;
            }
            LogUtil.m37974e(TAG, "just play warn, return");
            return -3;
        }
        if (bStopVoiceOutput || mTtsPlayerListener == null) {
            if (enumC7268i.m38111a()) {
                enumC7268i.m38104a("TTSPlayerControl end. speech=" + c4621c.m20717d() + ", bPreempt=" + c4621c.m20709a() + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener + ",pStrTag" + c4621c.m20714c());
            }
            return 0;
        }
        String strM20717d = c4621c.m20717d();
        boolean zM20979Q = C4666b.m20979Q();
        String[] strArrTrimBlankVoiceStr = trimBlankVoiceStr(strM20717d, zM20979Q);
        String strSubstring = strArrTrimBlankVoiceStr[0];
        String str = strArrTrimBlankVoiceStr[1];
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null && interfaceC4704lM21161k.mo20011k()) {
            if (!TextUtils.isEmpty(strSubstring)) {
                if (strSubstring.startsWith(DINGVOICEBUFFER)) {
                    if (mPlayYawSound && mDingSound != null && interfaceC4712pM21163m != null && interfaceC4712pM21163m.mo21190b() != 2) {
                        mDingSound.m38188a();
                    }
                    strSubstring = strSubstring.substring(1);
                } else {
                    if (strSubstring.startsWith(CRUISERVOICEPREFIX)) {
                        return -4;
                    }
                    if (strSubstring.startsWith(HIGHTWAYVOICEPREFIX)) {
                        strSubstring = strSubstring.substring(3);
                    }
                }
            }
            if (strSubstring.startsWith("。")) {
                strSubstring = strSubstring.substring(1);
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return -4;
            }
        } else {
            if (interfaceC4712pM21163m != null && interfaceC4712pM21163m.mo21190b() == 2 && zMo21251y0) {
                if (!LogUtil.LOGGABLE) {
                    return -5;
                }
                LogUtil.m37974e(TAG, "Quiet, return");
                return -5;
            }
            if (strSubstring.startsWith(DINGVOICEBUFFER) && !TextUtils.isEmpty(strSubstring) && !mPlayYawSound) {
                strSubstring = strSubstring.substring(1);
            }
        }
        if (!TextUtils.isEmpty(str) && zM20979Q) {
            strSubstring = str + strSubstring;
        }
        c4621c.m20718d(strSubstring);
        c4621c.m20711b(getSource(c4621c.m20719e()));
        int iPlayTTSText = mTtsPlayerListener.playTTSText(c4621c);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "commonPlayTTS(), result = " + iPlayTTSText);
        }
        return iPlayTTSText;
    }

    public static int getCurrentVolume() {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            return iBNTTSPlayerListener.getCurrentVolume();
        }
        return -1;
    }

    public static boolean getFellowSpeakStatus() {
        return mIsFellowSpeaking;
    }

    public static boolean getMapTTSPlayStatus() {
        return getTTSState() == 2;
    }

    private static int getSource(String str) {
        InterfaceC4692h interfaceC4692hM21153c;
        if (!TextUtils.isEmpty(str) && str.startsWith("scenic_broadcast")) {
            return 4;
        }
        if (C4338e.m19198E().m19259t()) {
            return 1;
        }
        AbstractC4714b abstractC4714bM21157g = C4678c.m21147p().m21157g();
        if (abstractC4714bM21157g == null || !abstractC4714bM21157g.mo21251y0() || (interfaceC4692hM21153c = C4678c.m21147p().m21153c()) == null) {
            InterfaceC4681b interfaceC4681bM21154d = C4678c.m21147p().m21154d();
            return (interfaceC4681bM21154d == null || !interfaceC4681bM21154d.m21169b()) ? -1 : 8;
        }
        if (interfaceC4692hM21153c.mo21183c() == 2) {
            return 6;
        }
        return interfaceC4692hM21153c.mo21183c() == 3 ? 7 : 0;
    }

    public static List<InterfaceC4616e> getTTSInitCallbackLIst() {
        return sTTSInitList;
    }

    public static ArrayList<InterfaceC4617f> getTTSPlayStateListener() {
        return mOnTTSStateListenerList;
    }

    public static boolean getTTSPlayStatus() {
        return mIsTTSPlaying;
    }

    public static IBNTTSPlayerListener getTTSPlayerListener() {
        return mTtsPlayerListener;
    }

    public static String getTTSSpeech() {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener == null) {
            return "";
        }
        String curTTSSpeech = iBNTTSPlayerListener.getCurTTSSpeech();
        LogUtil.m37974e(TAG, "getTTSSpeech =  " + curTTSSpeech);
        return curTTSSpeech;
    }

    public static int getTTSState() {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener == null) {
            return 1;
        }
        int tTSState = iBNTTSPlayerListener.getTTSState();
        LogUtil.m37974e(TAG, "getTTSState =  " + tTSState);
        C7411b.m39083r().mo21702a("d.1.4", String.valueOf(tTSState));
        return tTSState;
    }

    public static int getTTSStateForJni() {
        int tTSState = getTTSState();
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getTTSStateForJni --> state = " + tTSState);
        }
        if (!C4338e.m19198E().m19259t()) {
            return tTSState;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getTTSStateForJni --> xiao du is wake up!");
        }
        return 100;
    }

    public static boolean hasInitialized() {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener == null) {
            return false;
        }
        boolean zHasInitialized = iBNTTSPlayerListener.hasInitialized();
        LogUtil.m37974e(TAG, "hasInitialized =  " + zHasInitialized);
        return zHasInitialized;
    }

    public static void init() {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.initTTSPlayer();
        }
        C7418c.m39119a().mo18732a((AbstractC7421f) new C4614c("InitFastRouteVoice", null), new C7420e(2, 0));
        mJNIStat.m20738a();
        C4619a.f22059d.m20702a().m20697a();
        C7354a.m38622a(mHandler);
        addTTSBreakListener(DUPLEX_BREAK_LISTENER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initBluetoothBlankVoice() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initDingVoice() {
        mDingSound = new C7279n0(C4665a.m20958c().m20959a(), C4662R.raw.ding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initFastRouteVoice() {
        mFastRouteSound = new C7279n0(C4665a.m20958c().m20959a(), C4662R.raw.fast_route_ding);
    }

    public static boolean isContainWarningVoice(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(DINGVOICEBUFFER) || str.startsWith(HIGHTWAYVOICEPREFIX) || str.startsWith(CRUISERVOICEPREFIX) || str.startsWith(OVER_SPEED_VOICE) || str.startsWith(MULTI_ROUTE_VOICE);
    }

    public static void pauseVoiceTTSOutput() {
        LogUtil.m37974e(TAG, "pauseVoiceTTSOutput! mTtsPlayerListener = " + mTtsPlayerListener);
        setStopVoiceOutput(true);
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.pauseTTS();
        }
        C7411b.m39083r().m39087a("d.1.1", "1", null, null);
    }

    @Deprecated
    public static int playAudio(String str, IBNTTSPlayerListener.InterfaceC4611a interfaceC4611a) {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            return iBNTTSPlayerListener.playAudio(str, interfaceC4611a);
        }
        return -1;
    }

    public static void playBluetoothBlankVoice() {
        StringBuilder sb2 = new StringBuilder("playBluetoothBlankVoice,mBlankSound is null:");
        C7279n0 c7279n0 = mBlankSound;
        sb2.append(c7279n0 == null);
        LogUtil.m37974e(TAG, sb2.toString());
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (c7279n0 == null || interfaceC4712pM21163m == null || interfaceC4712pM21163m.mo21190b() == 2) {
            return;
        }
        c7279n0.m38188a();
    }

    public static void playFastRouteVoice() {
        LogUtil.m37974e(TAG, "playFastRouteVoice");
        InterfaceC4712p interfaceC4712pM21163m = C4678c.m21147p().m21163m();
        if (mFastRouteSound == null || interfaceC4712pM21163m == null || interfaceC4712pM21163m.mo21190b() == 2) {
            return;
        }
        mFastRouteSound.m38188a();
    }

    public static int playTTS(String str, int i10, String str2, String str3, int i11, boolean z10) {
        LogUtil.m37974e(TAG, "playTTSText from SDK. speech=" + str + ", bPreempt=" + i10 + ", speechid = " + str2 + ", scene = " + str3 + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener);
        return commonPlayTTS(new C4621c.a(str).m20727a(i10 == 1).m20734e(str2).m20733d(str3).m20723a(i11).m20730b(z10).m20728a());
    }

    public static int playTTSText(String str, String str2, int i10, String str3, boolean z10, String str4) {
        int iCommonPlayTTS;
        String str5 = "NaviEngine-";
        if (!TextUtils.isEmpty(str2)) {
            str5 = "NaviEngine-" + SystemClock.elapsedRealtime();
        }
        String str6 = str5;
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "playTTSText from JNI. speech=" + str + "pStrTag=" + str2 + ", speechId=" + str6 + ", bPreempt=" + i10 + ", scene =" + str3 + ", needSpec = " + z10 + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener + ", jsonText=" + str4);
        }
        boolean zM19259t = C4338e.m19198E().m19259t();
        boolean zM23235a = C5044f.m23195c().f24132i0.m23235a();
        if (!zM19259t && zM23235a && !TextUtils.isEmpty(str4)) {
            try {
                JSONObject jSONObject = new JSONObject(str4);
                if (jSONObject.has("bIsJavirsCanInterrupt")) {
                    jSONObject.put("bIsJavirsCanInterrupt", false);
                    str4 = jSONObject.toString();
                }
            } catch (Exception e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.TTS;
                if (enumC7268i2.m38123e()) {
                    enumC7268i2.m38128g(TAG, "playTTSText jsonText convert to json exception, " + e10);
                }
            }
        }
        EnumC7268i enumC7268i3 = EnumC7268i.TTS;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e(TAG, "playTTSText from JNI. speechId=" + str6 + ", isXdWakeUp=" + zM19259t + ", judgeXDWakeUpWhenTtsInsert=" + zM23235a + ", jsonText=" + str4);
        }
        mJNIStat.m20739a(new C4622d.d(str, str6, str2, Integer.MIN_VALUE, i10));
        C4619a.f22059d.m20702a().m20698a(new C4619a.a(str, str4, getSource(str6), str6));
        try {
            iCommonPlayTTS = commonPlayTTS(new C4621c.a(str).m20731c(str2).m20727a(i10 == 1).m20734e(str6).m20733d(str3).m20732c(z10).m20724a(str4).m20728a());
        } catch (Exception e11) {
            if (EnumC7268i.TTS.m38117c()) {
                LogUtil.printException("playTTSText", e11);
            }
            iCommonPlayTTS = -1;
        }
        int i11 = iCommonPlayTTS;
        mJNIStat.m20740b(new C4622d.d(str, str6, str2, i11, i10));
        return i11;
    }

    public static int playXDTTSText(C4621c c4621c) {
        IBNTTSPlayerListener iBNTTSPlayerListener;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "TTSPlayerControl.playXDTTSText(). data=" + c4621c + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener);
        }
        c4621c.m20711b(getSource(c4621c.m20719e()));
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "playXDTTSTextForResult(),getSpecTagInText newSpeech = " + c4621c.m20717d());
        }
        Iterator<InterfaceC4615d> it = sTTSBreakListenerList.iterator();
        while (it.hasNext()) {
            if (it.next().mo20692a(c4621c)) {
                return 0;
            }
        }
        C4338e.m19198E().m19238b(c4621c.m20717d());
        if (!bStopVoiceOutput && (iBNTTSPlayerListener = mTtsPlayerListener) != null) {
            return iBNTTSPlayerListener.playXDTTSText(c4621c);
        }
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("TTSPlayerControl end. speech=" + c4621c.m20717d() + ", bPreempt=" + c4621c.m20709a() + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener + ",pStrTagnull");
        }
        return 0;
    }

    public static int playXDTTSTextForResult(String str, int i10, String str2) {
        return playXDTTSText(new C4621c.a(str).m20727a(i10 == 1).m20734e(str2).m20728a());
    }

    public static void removeTTSBreakListener(InterfaceC4615d interfaceC4615d) {
        ArrayList<InterfaceC4615d> arrayList = sTTSBreakListenerList;
        if (arrayList == null || interfaceC4615d == null) {
            return;
        }
        arrayList.remove(interfaceC4615d);
    }

    public static void removeTTSInitCallback(InterfaceC4616e interfaceC4616e) {
        List<InterfaceC4616e> list = sTTSInitList;
        if (list == null || interfaceC4616e == null) {
            return;
        }
        list.remove(interfaceC4616e);
    }

    public static void removeTTSPlayStateListener(InterfaceC4617f interfaceC4617f) {
        ArrayList<InterfaceC4617f> arrayList = mOnTTSStateListenerList;
        if (arrayList == null || interfaceC4617f == null) {
            return;
        }
        arrayList.remove(interfaceC4617f);
    }

    public static void resumeVoiceTTSOutput() {
        LogUtil.m37974e(TAG, "resumeVoiceTTSOutput! mTtsPlayerListener = " + mTtsPlayerListener);
        setStopVoiceOutput(false);
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.resumeTTS();
        }
        C7411b.m39083r().m39087a("d.1.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
    }

    public static void setEnableTimeOut(boolean z10) {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.setEnableTimeOut(z10);
        }
    }

    public static void setFellowSpeakStatus(boolean z10) {
        mIsFellowSpeaking = z10;
    }

    public static void setPhoneIn(boolean z10) {
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            if (z10) {
                iBNTTSPlayerListener.phoneCalling();
            } else {
                iBNTTSPlayerListener.phoneHangUp();
            }
        }
    }

    public static void setStopVoiceOutput(boolean z10) {
        LogUtil.m37974e(TAG, "setStopVoiceOutput " + z10);
        bStopVoiceOutput = z10;
    }

    public static void setTTSPlayStatus(boolean z10) {
        mIsTTSPlaying = z10;
    }

    public static void setTTSPlayerListener(IBNTTSPlayerListener iBNTTSPlayerListener) {
        mTtsPlayerListener = iBNTTSPlayerListener;
    }

    public static void setTTSTextPlayResult(String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("setTTSTextPlayResult:", "speechId" + str);
            HashMap<String, String> map = stasStrTagMap;
            if (map != null) {
                LogUtil.m37974e("stasStrTagMap:", map.toString());
            }
        }
        HashMap<String, String> map2 = stasStrTagMap;
        if (map2 == null || TextUtils.isEmpty(str) || !map2.containsKey(str)) {
            return;
        }
        Iterator<Map.Entry<String, String>> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            it.remove();
            String key = next.getKey();
            String value = next.getValue();
            if (str.equals(key)) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("setTTSTextPlayResult result:", key + ", " + value + ":Success");
                }
                JNIStatisticsControl.sInstance.setTTSTextPlayResult(value, TTS_RES_SUCCESS);
                return;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("setTTSTextPlayResult result:", key + ", " + value + ":Fail");
            }
            JNIStatisticsControl.sInstance.setTTSTextPlayResult(value, TTS_RES_FAIL);
        }
    }

    public static void setTTSVolume(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "setTTSVolume: " + i10);
        }
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.setTTSVolume(i10);
        }
    }

    public static void setYawSoundEnable(boolean z10) {
        mPlayYawSound = z10;
    }

    public static void stopSound() {
        C7279n0 c7279n0 = mFastRouteSound;
        if (c7279n0 != null) {
            c7279n0.m38190c();
        }
    }

    public static void stopVoiceTTSOutput() {
        IBNTTSPlayerListener iBNTTSPlayerListener;
        LogUtil.m37974e("TTSPlayerControl", "stopVoiceTTSOutput()");
        if (getTTSState() != 2 || (iBNTTSPlayerListener = mTtsPlayerListener) == null) {
            return;
        }
        iBNTTSPlayerListener.stopTTS();
    }

    public static String[] trimBlankVoiceStr(String str, boolean z10) {
        String str2 = "";
        if (!TextUtils.isEmpty(str) && z10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "before_filter_blankStr:" + str);
            }
            Matcher matcher = Pattern.compile("<usraud>.*</usraud>").matcher(str);
            if (matcher.lookingAt()) {
                String strGroup = matcher.group();
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "blankStr:" + strGroup);
                }
                if (!TextUtils.isEmpty(strGroup)) {
                    str = str.replace(strGroup, "");
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(TAG, "after_filter_blankStr:" + str);
                    }
                }
                str2 = strGroup;
            }
        }
        return new String[]{str, str2};
    }

    public static void unInit() {
        C7279n0 c7279n0 = mDingSound;
        if (c7279n0 != null) {
            c7279n0.m38189b();
        }
        C7279n0 c7279n1 = mFastRouteSound;
        if (c7279n1 != null) {
            c7279n1.m38189b();
        }
        IBNTTSPlayerListener iBNTTSPlayerListener = mTtsPlayerListener;
        if (iBNTTSPlayerListener != null) {
            iBNTTSPlayerListener.releaseTTSPlayer();
        }
        C7354a.m38626b(mHandler);
    }

    public static int playTTS(String str, int i10, String str2) {
        return playTTS(str, i10, str2, null, 0, true);
    }

    public static int playTTS(String str, int i10, String str2, int i11) {
        return playTTS(str, i10, str2, null, i11, true);
    }

    public static int playTTS(String str, int i10, String str2, boolean z10) {
        return playTTS(str, i10, str2, null, 0, z10);
    }

    public static int playTTS(String str, int i10, String str2, int i11, boolean z10) {
        return playTTS(str, i10, str2, null, i11, z10);
    }

    public static int playTTS(String str, int i10) {
        return playTTS(str, i10, null);
    }

    public static int playTTS(C4621c c4621c) {
        LogUtil.m37974e(TAG, "playTTSText from SDK. data=" + c4621c + ", bStopVoiceOutput=" + bStopVoiceOutput + ", mTtsPlayerListener=" + mTtsPlayerListener);
        return commonPlayTTS(c4621c);
    }

    public static int playXDTTSText(String str, int i10, boolean z10) {
        return playXDTTSText(new C4621c.a(str).m20727a(i10 == 1).m20730b(z10).m20728a());
    }

    public static int playXDTTSText(String str, int i10, int i11) {
        return playXDTTSText(new C4621c.a(str).m20727a(i10 == 1).m20723a(i11).m20728a());
    }

    public static int playXDTTSText(String str, int i10, int i11, boolean z10) {
        return playXDTTSText(new C4621c.a(str).m20727a(i10 == 1).m20723a(i11).m20730b(z10).m20728a());
    }

    public static int playXDTTSText(String str, int i10, String str2) {
        return playXDTTSText(new C4621c.a(str).m20727a(i10 == 1).m20733d(str2).m20728a());
    }

    public static int playXDTTSText(String str, int i10) {
        return playXDTTSText(str, i10, (String) null);
    }

    @Deprecated
    public static int playTTSText(String str, String str2, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "playTTSText from JNI. with 3 params");
        }
        return playTTSText(str, str2, i10, null, true);
    }

    public static int playTTSText(String str, String str2, int i10, String str3, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "playTTSText from JNI. with 5 params");
        }
        return playTTSText(str, str2, i10, null, true, str);
    }

    @Deprecated
    public static int playTTSText(String str, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "playTTSText from JNI. with 2 params");
        }
        return playTTSText(str, null, i10);
    }
}
