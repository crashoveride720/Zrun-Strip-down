package com.baidu.tts.client;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.tts.C7979a;
import com.baidu.tts.C7979a.b;
import com.baidu.tts.C7979a.c;
import com.baidu.tts.C7979a.d;
import com.baidu.tts.C8001d0;
import com.baidu.tts.C8038i2;
import com.baidu.tts.C8109u0;
import com.baidu.tts.C8113u4;
import com.baidu.tts.C8119v4;
import com.baidu.tts.C8125w4;
import com.baidu.tts.EnumC8088q2;
import com.baidu.tts.EnumC8105t2;
import com.baidu.tts.EnumC8117v2;
import com.baidu.tts.EnumC8131x2;
import com.baidu.tts.aop.tts.ITts;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.auth.AuthInfo;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUpload;
import com.baidu.tts.tools.ConfigTool;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.ResourceTools;
import com.baidu.tts.tools.StringTool;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SpeechSynthesizer {
    public static final String AUDIO_BITRATE_OPUS_128K;
    public static final String AUDIO_BITRATE_OPUS_16K;
    public static final String AUDIO_BITRATE_OPUS_32K;
    public static final String AUDIO_BITRATE_OPUS_64K;
    public static final String AUDIO_BITRATE_PCM;
    public static final String AUDIO_ENCODE_OPUS;
    public static final String AUDIO_ENCODE_PCM;
    public static final int AUDIO_SAMPLERATE_16K;
    public static final int AUDIO_SAMPLERATE_24K;
    public static final int AUDIO_SAMPLERATE_8K;
    public static final int ERROR_APP_ID_IS_INVALID;
    public static final int ERROR_LIST_IS_TOO_LONG;
    public static final int ERROR_QUEUE_IS_FULL;
    public static final int ERROR_TEXT_ENCODE_IS_WRONG;
    public static final int ERROR_TEXT_IS_EMPTY;
    public static final int ERROR_TEXT_IS_TOO_LONG;
    public static final String LANGUAGE_EN;
    public static final String LANGUAGE_ZH;
    public static final int MAX_LIST_SIZE = 100;
    public static final int MAX_ONLINE_REQUEST_TIMEOUT = 6000;
    public static final int MAX_QUEUE_SIZE = 15000;
    public static final int MIN_ONLINE_REQUEST_TIMEOUT = 200;
    public static final String MIX_MODE_DEFAULT;
    public static final String MIX_MODE_HIGH_SPEED_NETWORK;
    public static final String MIX_MODE_HIGH_SPEED_SYNTHESIZE;
    public static final String MIX_MODE_HIGH_SPEED_SYNTHESIZE_WIFI;
    public static final String PARAM_AUDIO_CTRL;
    public static final String PARAM_AUDIO_ENCODE;
    public static final String PARAM_AUDIO_RATE;
    public static final String PARAM_AUTH_SN;
    public static final String PARAM_BILINGUAL_MODE;
    public static final String PARAM_CITYID;
    public static final String PARAM_CLOSE_UPLOG = "false";
    public static final String PARAM_CLOSE_WM = "0";
    public static final String PARAM_CUSTOM_SYNTH;
    public static final String PARAM_INTERCEPT_SSML;
    public static final String PARAM_KEY;
    public static final String PARAM_KEY_ENABLE_UPLOG;
    public static final String PARAM_KEY_ENABLE_WM;
    public static final String PARAM_LANGUAGE;
    public static final String PARAM_LIP_CTRL;
    public static final String PARAM_LIP_ENABLE;
    public static final String PARAM_MIX_MODE;
    public static final String PARAM_MIX_MODE_TIMEOUT;
    public static final String PARAM_MIX_TIMEOUT_FOUR_SECOND;
    public static final String PARAM_MIX_TIMEOUT_ONE_SECOND;
    public static final String PARAM_MIX_TIMEOUT_THREE_SECOND;
    public static final String PARAM_MIX_TIMEOUT_TWO_SECOND;
    public static final String PARAM_OFFLINE_SPEED;
    public static final String PARAM_ONLINE_SPEED;
    public static final String PARAM_ONLINE_TIMEOUT;
    public static final String PARAM_OPEN_UPLOG = "true";
    public static final String PARAM_OPEN_WM = "1";
    public static final String PARAM_OPEN_XML;
    public static final String PARAM_PITCH;
    public static final String PARAM_PRODUCT_ID;
    public static final String PARAM_PROXY_HOST;
    public static final String PARAM_PROXY_PORT;
    public static final String PARAM_REC_PER = "rec_per";
    public static final String PARAM_REQUEST_ENABLE_DNS;
    public static final String PARAM_REQUEST_PROTOCOL;
    public static final String PARAM_SPEAKER;
    public static final String PARAM_SPEC;
    public static final String PARAM_SPEED;
    public static final String PARAM_STAT_PARAM;
    public static final String PARAM_TEXT_CTRL;
    public static final String PARAM_TEXT_POS;
    public static final String PARAM_TTS_CONVERT_MODEL_FILE;
    public static final String PARAM_TTS_EXT_SPEECH_MODEL_FILE;
    public static final String PARAM_TTS_LICENCE_FILE;
    public static final String PARAM_TTS_OFFLINE_RESOURCE;
    public static final String PARAM_TTS_OFFLINE_SPEAKER;
    public static final String PARAM_TTS_SPEECH_MODEL_FILE;
    public static final String PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR;
    public static final String PARAM_TTS_TEXT_MODEL_FILE;
    public static final String PARAM_URL;
    public static final String PARAM_USERID;
    public static final String PARAM_VOCODER_OPTIM_LEVEL;
    public static final String PARAM_VOLUME;
    public static final String REQUEST_DNS_OFF = "0";
    public static final String REQUEST_DNS_ON = "1";
    public static final String REQUEST_HTTP_DNS_ON = "2";
    public static final String REQUEST_PROTOCOL_HTTP = "http";
    public static final String REQUEST_PROTOCOL_HTTPS = "https";
    public static final String TEXT_ENCODE_BIG5;
    public static final String TEXT_ENCODE_GBK;
    public static final String TEXT_ENCODE_UTF8;

    /* JADX INFO: renamed from: b */
    public static volatile SpeechSynthesizer f38577b;

    /* JADX INFO: renamed from: a */
    public C7979a f38578a = new C7979a();

    static {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        ERROR_QUEUE_IS_FULL = -402;
        ERROR_LIST_IS_TOO_LONG = -403;
        ERROR_TEXT_IS_EMPTY = -300;
        ERROR_TEXT_IS_TOO_LONG = -301;
        ERROR_TEXT_ENCODE_IS_WRONG = -302;
        ERROR_APP_ID_IS_INVALID = -405;
        PARAM_REQUEST_PROTOCOL = EnumC8088q2.m43020a(EnumC8088q2.REQUEST_PROTOCOL);
        PARAM_REQUEST_ENABLE_DNS = EnumC8088q2.m43020a(EnumC8088q2.REQUEST_ENABLE_DNS);
        PARAM_PROXY_HOST = EnumC8088q2.m43020a(EnumC8088q2.PROXY_HOST);
        PARAM_PROXY_PORT = EnumC8088q2.m43020a(EnumC8088q2.PROXY_PORT);
        PARAM_URL = EnumC8088q2.m43020a(EnumC8088q2.URL);
        PARAM_AUDIO_CTRL = EnumC8088q2.m43020a(EnumC8088q2.AUDIO_CTRL);
        PARAM_TEXT_CTRL = EnumC8088q2.m43020a(EnumC8088q2.TEXT_CTRL);
        PARAM_LIP_CTRL = EnumC8088q2.m43020a(EnumC8088q2.LIP_CTRL);
        PARAM_LIP_ENABLE = EnumC8088q2.m43020a(EnumC8088q2.LIP_ENABLE);
        PARAM_STAT_PARAM = EnumC8088q2.m43020a(EnumC8088q2.STAT_PAM);
        PARAM_TEXT_POS = EnumC8088q2.m43020a(EnumC8088q2.TEXT_POS);
        PARAM_SPEED = EnumC8088q2.m43020a(EnumC8088q2.SPEED);
        PARAM_OFFLINE_SPEED = EnumC8088q2.m43020a(EnumC8088q2.OFFLINE_SPEED);
        PARAM_ONLINE_SPEED = EnumC8088q2.m43020a(EnumC8088q2.ONLINE_SPEED);
        PARAM_PITCH = EnumC8088q2.m43020a(EnumC8088q2.PITCH);
        PARAM_VOLUME = EnumC8088q2.m43020a(EnumC8088q2.VOLUME);
        PARAM_SPEC = EnumC8088q2.m43020a(EnumC8088q2.SPEC);
        PARAM_TTS_OFFLINE_RESOURCE = EnumC8088q2.m43020a(EnumC8088q2.OFFLINE_RESOURCE_PATH);
        PARAM_TTS_OFFLINE_SPEAKER = EnumC8088q2.m43020a(EnumC8088q2.OFFLINE_SPEAKER);
        PARAM_TTS_TEXT_MODEL_FILE = EnumC8088q2.m43020a(EnumC8088q2.TEXT_DAT_PATH);
        PARAM_TTS_SPEECH_MODEL_FILE = EnumC8088q2.m43020a(EnumC8088q2.SPEECH_DAT_PATH);
        PARAM_TTS_CONVERT_MODEL_FILE = EnumC8088q2.m43020a(EnumC8088q2.CONVERT_DAT_PATH);
        PARAM_TTS_EXT_SPEECH_MODEL_FILE = EnumC8088q2.m43020a(EnumC8088q2.SPEECH_EXT_DAT_PATH);
        PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR = EnumC8088q2.m43020a(EnumC8088q2.TAC_SUBGAN_SPEAKER_ATTR);
        PARAM_TTS_LICENCE_FILE = EnumC8088q2.m43020a(EnumC8088q2.TTS_LICENSE_FILE_PATH);
        PARAM_VOCODER_OPTIM_LEVEL = EnumC8088q2.m43020a(EnumC8088q2.TTS_VOCODER_OPTIMIZATION);
        PARAM_INTERCEPT_SSML = EnumC8088q2.m43020a(EnumC8088q2.INTERCEPT_SSML);
        PARAM_CUSTOM_SYNTH = EnumC8088q2.m43020a(EnumC8088q2.CUSTOM_SYNTH);
        PARAM_OPEN_XML = EnumC8088q2.m43020a(EnumC8088q2.OPEN_XML);
        PARAM_BILINGUAL_MODE = EnumC8088q2.m43020a(EnumC8088q2.BILINGUAL_MODE);
        PARAM_PRODUCT_ID = EnumC8088q2.m43020a(EnumC8088q2.PRODUCT_ID);
        PARAM_KEY = EnumC8088q2.m43020a(EnumC8088q2.KEY);
        PARAM_AUTH_SN = EnumC8088q2.m43020a(EnumC8088q2.AUTH_SERIAL_NUMBER);
        PARAM_LANGUAGE = EnumC8088q2.m43020a(EnumC8088q2.LANGUAGE);
        PARAM_AUDIO_ENCODE = EnumC8088q2.m43020a(EnumC8088q2.AUDIO_ENCODE);
        PARAM_AUDIO_RATE = EnumC8088q2.m43020a(EnumC8088q2.BITRATE);
        PARAM_SPEAKER = EnumC8088q2.m43020a(EnumC8088q2.SPEAKER);
        PARAM_MIX_MODE = EnumC8088q2.m43020a(EnumC8088q2.MIX_MODE);
        MIX_MODE_DEFAULT = EnumC8105t2.DEFAULT.name();
        MIX_MODE_HIGH_SPEED_NETWORK = EnumC8105t2.HIGH_SPEED_NETWORK.name();
        PARAM_MIX_MODE_TIMEOUT = EnumC8088q2.m43020a(EnumC8088q2.MIX_ONLINE_REQUEST_TIMEOUT);
        PARAM_ONLINE_TIMEOUT = EnumC8088q2.m43020a(EnumC8088q2.ONLINE_REQUEST_TIMEOUT);
        PARAM_MIX_TIMEOUT_ONE_SECOND = EnumC8117v2.ONE_SECOND.name();
        PARAM_MIX_TIMEOUT_TWO_SECOND = EnumC8117v2.TWO_SECOND.name();
        PARAM_MIX_TIMEOUT_THREE_SECOND = EnumC8117v2.THREE_SECOND.name();
        PARAM_MIX_TIMEOUT_FOUR_SECOND = EnumC8117v2.FOUR_SECOND.name();
        MIX_MODE_HIGH_SPEED_SYNTHESIZE = EnumC8105t2.HIGH_SPEED_SYNTHESIZE.name();
        MIX_MODE_HIGH_SPEED_SYNTHESIZE_WIFI = EnumC8105t2.HIGH_SPEED_SYNTHESIZE_WIFI.name();
        LANGUAGE_ZH = "ZH";
        LANGUAGE_EN = "EN";
        TEXT_ENCODE_GBK = "0";
        TEXT_ENCODE_BIG5 = "1";
        TEXT_ENCODE_UTF8 = REQUEST_HTTP_DNS_ON;
        AUDIO_ENCODE_OPUS = REQUEST_HTTP_DNS_ON;
        AUDIO_ENCODE_PCM = "4";
        AUDIO_SAMPLERATE_8K = 8000;
        AUDIO_SAMPLERATE_16K = 16000;
        AUDIO_SAMPLERATE_24K = 24000;
        AUDIO_BITRATE_OPUS_16K = "16";
        AUDIO_BITRATE_OPUS_32K = "32";
        AUDIO_BITRATE_OPUS_64K = "64";
        AUDIO_BITRATE_OPUS_128K = "128";
        AUDIO_BITRATE_PCM = "0";
        PARAM_CITYID = EnumC8088q2.m43020a(EnumC8088q2.CITYID);
        PARAM_USERID = EnumC8088q2.m43020a(EnumC8088q2.USERID);
        PARAM_KEY_ENABLE_UPLOG = EnumC8088q2.m43020a(EnumC8088q2.ENABLE_UPLOG);
        PARAM_KEY_ENABLE_WM = EnumC8088q2.m43020a(EnumC8088q2.ENABLE_WM);
        f38577b = null;
    }

    public static SpeechSynthesizer getInstance() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "SpeechSynthesizer getInstance versionName:3.2.7.163009b");
        if (f38577b == null) {
            synchronized (SpeechSynthesizer.class) {
                try {
                    if (f38577b == null) {
                        f38577b = new SpeechSynthesizer();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38577b;
    }

    public AuthInfo auth(TtsMode ttsMode) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "auth  ttsMode: " + ttsMode.getMode());
        return this.f38578a.f38488a.auth(ttsMode.getTtsEnum());
    }

    public int batchSpeak(List<SpeechSynthesizeBag> list) {
        if (DataTool.isListEmpty(list)) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        return list.size() <= 100 ? c7979a.m42821a(c7979a.new b(list)) : ERROR_LIST_IS_TOO_LONG;
    }

    public int freeCustomResource() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "freeCustomResource: ");
        return this.f38578a.f38488a.freeCustomResource(null);
    }

    public synchronized int initTts(TtsMode ttsMode) {
        TtsError ttsErrorCreate;
        LoggerProxy.m42870d("SpeechSynthesizer==", "VersionName: 3.2.7.163009b VersionName_CODE: 28 initTts ttsMode:" + ttsMode);
        C7979a c7979a = this.f38578a;
        c7979a.f38488a.setMode(ttsMode.getTtsEnum());
        ttsErrorCreate = c7979a.f38488a.create();
        return ttsErrorCreate == null ? 0 : ttsErrorCreate.getDetailCode();
    }

    public String libVersion() {
        this.f38578a.getClass();
        return "3.2.7.163009b";
    }

    public int loadCustomResource(String str) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "loadCustomResource: " + str);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C8113u4 c8113u4 = new C8113u4();
        c8113u4.f39290a = str;
        return c7979a.f38488a.loadCustomResource(c8113u4);
    }

    public int loadEnglishModel(String str, String str2) {
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C8119v4 c8119v4 = new C8119v4();
        c8119v4.f39302a = str;
        c8119v4.f39303b = str2;
        return c7979a.f38488a.loadEnglishModel(c8119v4);
    }

    public int loadModel(String str) {
        if (TextUtils.isEmpty(str)) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
        LoggerProxy.m42870d("SpeechSynthesizer==", "loadModel speaker: " + str);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C8001d0.a aVar = C8001d0.f38637h.get(str);
        if (aVar == null) {
            EnumC8131x2 enumC8131x3 = EnumC8131x2.f39371d;
            return -406;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put(PARAM_TTS_TEXT_MODEL_FILE, aVar.f38645c);
        String str2 = aVar.f38644b;
        if (TextUtils.equals(str2, "normal")) {
            map.put(PARAM_TTS_SPEECH_MODEL_FILE, aVar.f38646d);
        } else if (TextUtils.equals(str2, "tacotron")) {
            map.put(PARAM_TTS_SPEECH_MODEL_FILE, aVar.f38647e);
            map.put(PARAM_TTS_EXT_SPEECH_MODEL_FILE, aVar.f38648f);
            map.put(PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR, aVar.f38649g);
        } else {
            LoggerProxy.m42871e("SpeechSynthesizerAdapter", str2 + " is not exist ");
        }
        return c7979a.m42820a(map);
    }

    public int loadSuitedModel(String str) {
        if (TextUtils.isEmpty(str)) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
        LoggerProxy.m42870d("SpeechSynthesizer==", "modelId: " + str);
        C7979a c7979a = this.f38578a;
        String textModelFileAbsPath = c7979a.m42823b().getTextModelFileAbsPath(str);
        String speechModelFileAbsPath = c7979a.m42823b().getSpeechModelFileAbsPath(str);
        String speechExtModelFileAbsPath = c7979a.m42823b().getSpeechExtModelFileAbsPath(str);
        String tacSubganSpeakerAttr = c7979a.m42823b().getTacSubganSpeakerAttr(str);
        HashMap<String, String> map = new HashMap<>();
        map.put(PARAM_TTS_TEXT_MODEL_FILE, textModelFileAbsPath);
        map.put(PARAM_TTS_SPEECH_MODEL_FILE, speechModelFileAbsPath);
        map.put(PARAM_TTS_EXT_SPEECH_MODEL_FILE, speechExtModelFileAbsPath);
        map.put(PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR, tacSubganSpeakerAttr);
        return c7979a.m42820a(map);
    }

    public synchronized int pause() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "pause");
        ITts iTts = this.f38578a.f38488a;
        if (iTts != null) {
            iTts.pause();
        }
        return 0;
    }

    public synchronized int release() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "release");
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        ConfigTool.sPlayStreamType = 0;
        c7979a.m42825d();
        try {
            ITts iTts = c7979a.f38488a;
            if (iTts != null) {
                iTts.destroy();
                c7979a.f38488a = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        f38577b = null;
        return 0;
    }

    public synchronized int resume() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "resume");
        ITts iTts = this.f38578a.f38488a;
        if (iTts != null) {
            iTts.resume();
        }
        return 0;
    }

    public int setApiKey(String str, String str2) {
        setParam(EnumC8088q2.API_KEY.name(), str);
        setParam(EnumC8088q2.SECRET_KEY.name(), str2);
        return 0;
    }

    public int setAppId(String str) {
        if (!StringTool.isAllNumber(str)) {
            return ERROR_APP_ID_IS_INVALID;
        }
        setParam(EnumC8088q2.APP_CODE.name(), str);
        return 0;
    }

    public int setAudioAttributes(int i10, int i11) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setAudioAttributes usage:" + i10 + " contentType:" + i11);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        ConfigTool.sPlayStreamType = 2;
        ITts iTts = c7979a.f38488a;
        if (iTts == null) {
            return 0;
        }
        iTts.setAudioAttributes(i10, i11);
        return 0;
    }

    public int setAudioSampleRate(int i10) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setAudioSampleRate ");
        ITts iTts = this.f38578a.f38488a;
        if (iTts == null) {
            return 0;
        }
        iTts.setAudioSampleRate(i10);
        return 0;
    }

    public int setAudioStreamType(int i10) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setAudioStreamType: " + i10);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        ConfigTool.sPlayStreamType = 1;
        ITts iTts = c7979a.f38488a;
        if (iTts == null) {
            return 0;
        }
        iTts.setAudioStreamType(i10);
        return 0;
    }

    public void setContext(Context context) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setContext");
        this.f38578a.f38488a.setContext(context);
    }

    public void setEnableAECPlay(boolean z10) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setEnableAECPlay " + z10);
        C8109u0.f39280d = z10;
    }

    public int setParam(String str, String str2) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setParam key: " + str + " value:" + str2);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        try {
            return c7979a.f38488a.setParam(EnumC8088q2.valueOf(str), str2);
        } catch (Exception unused) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
    }

    public void setSpeechSynthesizerListener(SpeechSynthesizerListener speechSynthesizerListener) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setSpeechSynthesizerListener");
        C7979a c7979a = this.f38578a;
        if (c7979a.f38489b != speechSynthesizerListener) {
            c7979a.f38489b = speechSynthesizerListener;
        }
    }

    public int setStereoVolume(float f10, float f11) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "setStereoVolume: " + f10 + " " + f11);
        ITts iTts = this.f38578a.f38488a;
        if (iTts == null) {
            return 0;
        }
        iTts.setStereoVolume(f10, f11);
        return 0;
    }

    public void setTtsLogEnable(boolean z10) {
        C8038i2.m42948a().getClass();
        C8038i2.f38877j = z10;
    }

    public void setTtsLogUrl(String str) {
        TtsStatsUpload.getInstance().setTtsLogUrl(str);
    }

    public int speak(String str, String str2, Bundle bundle) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "speak  text: " + str);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C7979a.c cVar = c7979a.new c(str, str2);
        EnumC8131x2 enumC8131x2IsTextValid = ResourceTools.isTextValid(str);
        return enumC8131x2IsTextValid == null ? c7979a.m42821a(cVar) : enumC8131x2IsTextValid.f39418b;
    }

    public synchronized int stop() {
        LoggerProxy.m42870d("SpeechSynthesizer==", "stop");
        C7979a c7979a = this.f38578a;
        c7979a.m42825d();
        ITts iTts = c7979a.f38488a;
        if (iTts != null) {
            iTts.stop();
        }
        return 0;
    }

    public int synthesize(String str, String str2, Bundle bundle) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "synthesize  text: " + str);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C7979a.d dVar = c7979a.new d(str, str2);
        EnumC8131x2 enumC8131x2IsTextValid = ResourceTools.isTextValid(str);
        return enumC8131x2IsTextValid == null ? c7979a.m42821a(dVar) : enumC8131x2IsTextValid.f39418b;
    }

    public int speak(SpeechSynthesizeBag speechSynthesizeBag) {
        try {
            return speak(speechSynthesizeBag.getText(), speechSynthesizeBag.getUtteranceId());
        } catch (Exception unused) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
    }

    public int synthesize(SpeechSynthesizeBag speechSynthesizeBag) {
        try {
            return synthesize(speechSynthesizeBag.getText(), speechSynthesizeBag.getUtteranceId());
        } catch (Exception unused) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
    }

    public int speak(String str, String str2) {
        return speak(str, str2, null);
    }

    public int synthesize(String str, String str2) {
        return synthesize(str, str2, null);
    }

    public int speak(String str) {
        return speak(str, null);
    }

    public int synthesize(String str) {
        return synthesize(str, null);
    }

    public int loadSuitedModel(HashMap<String, String> map) {
        if (DataTool.isMapEmpty(map)) {
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }
        LoggerProxy.m42870d("SpeechSynthesizer==", "loadModel: " + map.toString());
        return this.f38578a.m42820a(map);
    }

    @Deprecated
    public int loadModel(String str, String str2) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "loadModel: " + str + " " + str2);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C8125w4 c8125w4 = new C8125w4();
        c8125w4.f39312b = str;
        c8125w4.f39313c = null;
        c8125w4.f39311a = str2;
        c8125w4.f39314d = null;
        return c7979a.f38488a.loadModel(c8125w4);
    }

    @Deprecated
    public int loadModel(String str, String str2, String str3, String str4) {
        LoggerProxy.m42870d("SpeechSynthesizer==", "loadModel: " + str + " " + str3);
        C7979a c7979a = this.f38578a;
        c7979a.getClass();
        C8125w4 c8125w4 = new C8125w4();
        c8125w4.f39312b = str;
        c8125w4.f39313c = str2;
        c8125w4.f39311a = str3;
        c8125w4.f39314d = str4;
        return c7979a.f38488a.loadModel(c8125w4);
    }
}
