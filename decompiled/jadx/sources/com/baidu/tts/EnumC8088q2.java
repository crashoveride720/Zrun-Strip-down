package com.baidu.tts;

import com.baidu.location.LocationConst;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGState;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.analytics.pro.C11869f;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: renamed from: com.baidu.tts.q2 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8088q2 {
    STATE(null, LocationConst.HDYawConst.KEY_HD_YAW_STATE, null),
    CODE(null, "code", null),
    DATA(null, "data", null),
    IVERSION(null, "iversion", null),
    URL("url", "url", null),
    MD5(null, "md5", null),
    LENGTH(null, "length", null),
    ABS_PATH(null, "absPath", null),
    ID("id", "id", null),
    IS_PID("is_pid", null, null),
    GENDER(null, "gender", null),
    DOMAIN(null, "domain", null),
    QUALITY(null, "quality", null),
    DATA_COUNT(null, "data_count", null),
    DATA_LIST(null, "data_list", null),
    NAME(null, "name", null),
    VERSION_MIN(null, "version_min", null),
    VERSION_MAX(null, "version_max", null),
    TEXT_DATA_ID(null, "text_data_id", null),
    SPEECH_DATA_ID(null, "speech_data_id", null),
    SPEECH_EXT_DATA_ID(null, "speech_ext_data_id", null),
    TAC_SUBGAN_SPEAKER_ATTR(null, "tac_subgan_speaker_attr", null),
    FUNCTION("func", "function", ""),
    MODELSINFO("modelsinfo", "modelsinfo", ""),
    ERROR_NUMBER("err_no", "errorNumber", ""),
    ERROR_MESSAGE("err_msg", "errorMessage", ""),
    MIX_MODE(null, "mixMode", null),
    NOTIFICATION_COUNT_PER_SECOND("ncps", "notificationCountPerSecond", ""),
    PERCENT("pct", "percent", ""),
    APP_CODE(TtsStatsUploadBag.KEY_APP_ID, "appCode", ""),
    AUTH_SERIAL_NUMBER("authSN", "authSerialNumber", ""),
    PACKAGE_NAME("pn", "packageName", "app_name"),
    PLATFORM("", "platform", ""),
    SPEED("spd", RouteGuideParams.RGKey.AssistInfo.Speed, ""),
    ONLINE_SPEED("spd", RouteGuideParams.RGKey.AssistInfo.Speed, ""),
    OFFLINE_SPEED("spd", RouteGuideParams.RGKey.AssistInfo.Speed, ""),
    INTERCEPT_SSML("inte", RGState.METHOD_NAME_INTERCEPT, ""),
    VOLUME("vol", "volume", ""),
    PITCH("pit", "pitch", ""),
    LANGUAGE("lan", C11807bt.f67003N, ""),
    TEXT_ENCODE("cod", "textEncode", ""),
    STREAM_TYPE("st", "streamType", ""),
    AUDIO_ENCODE("aue", "audioEncode", ""),
    BITRATE("rate", "audioRate", ""),
    SPEAKER("per", TtsStatsUploadBag.KEY_SPEAKER, ""),
    STYLE("sty", StyleAttr.NAME_STYLE, ""),
    BACKGROUND("bcg", StyleAttr.NAME_BACKGROUND, ""),
    PRODUCT_ID("pdt", "productId", ""),
    OFFLINE_RESOURCE_PATH("orp", "offlineResourcePath", ""),
    OFFLINE_SPEAKER("osr", "offlineSpeaker", ""),
    TEXT_DAT_PATH("tdp", "textDatPath", ""),
    SPEECH_DAT_PATH("sdp", "speechDatPath", ""),
    CONVERT_DAT_PATH("convert", "convertDatPath", ""),
    SPEECH_EXT_DAT_PATH("sedp", "speechExtDatPath", ""),
    TTS_LICENSE_FILE_PATH("tlfp", "ttsLicenseFilePath", ""),
    CUSTOM_SYNTH("cs", "custom_synth", ""),
    OPEN_XML("xml", "open_xml", ""),
    TTS_VOCODER_OPTIMIZATION("tvo", "ttsVocoderOptimzation", ""),
    SAMPLE_RATE("sr", "sampleRate", ""),
    SERIAL_NUMBER("sn", "serialNumber", ""),
    INDEX("idx", "index", ""),
    TEXT("tex", TextBundle.TEXT_ENTRY, ""),
    CTP("ctp", "clientPath", ""),
    CUID("cuid", "deviceId", "wise_cuid"),
    VERSION("ver", "version", "sdkversion"),
    NUMBER("num", "number", ""),
    ENGINE("en", "engine", ""),
    TERRITORY("ter", "territory", ""),
    PUNCTUATION("puc", "punctuation", ""),
    CONTEXT("ctx", C11869f.f67397X, ""),
    API_KEY("", "apiKey", ""),
    SECRET_KEY("", "secretKey", ""),
    TOKEN("tok", "token", ""),
    SPEC("spec", "spec", ""),
    KEY("key", "key", ""),
    PROXY_HOST("ph", "proxyHost", ""),
    PROXY_PORT("pp", "proxyPort", ""),
    REQUEST_PROTOCOL("rp", "requestProtocol", ""),
    REQUEST_ENABLE_DNS("dns", "dns", ""),
    SIGN(HttpConstants.SIGN, "", "appidmd5"),
    APPNAME("app", "", "app_package_name"),
    SELFDEF("selfDef", "", ""),
    STA(C11791bd.f66951x, "", ""),
    GETLICENSE_ERRNO("errno", "", ""),
    BILINGUAL_MODE("bmode", "bilingualmode", ""),
    MIX_ONLINE_REQUEST_TIMEOUT(null, "mix_online_request_timeout", null),
    ONLINE_REQUEST_TIMEOUT(null, "online_request_timeout", null),
    RESPONSE_CHANNEL("channel", "channel", ""),
    RESPONSE_SAMPLE_RATE("samplerate", "samplerate", ""),
    AUDIO_CTRL("audio_ctrl", "audio_ctrl", ""),
    TEXT_CTRL("text_ctrl", "text_ctrl", ""),
    LIP_CTRL("lip_ctrl", "lip_ctrl", ""),
    LIP_ENABLE("lip", "lip", ""),
    CUID_NUM("cuid_num", "cuid_num", ""),
    STAT_PAM("stat_pam", "stat_pam", ""),
    PHONE_MODEL("phone_model", "phone_model", ""),
    TEXT_POS("text_pos", "text_pos", ""),
    CITYID("cityid", "cityid", ""),
    USERID("userid", "userid", ""),
    ENABLE_UPLOG("eableuplog", "eableuplog", ""),
    ENABLE_WM("enablewm", "enable_water_mark", ""),
    MULTIPLEX("multiplex", "multiplex", "");


    /* JADX INFO: renamed from: a */
    public final String f39198a;

    /* JADX INFO: renamed from: b */
    public final String f39199b;

    /* JADX INFO: renamed from: c */
    public final String f39200c;

    EnumC8088q2(String str, String str2, String str3) {
        this.f39198a = str;
        this.f39199b = str2;
        this.f39200c = str3;
    }

    /* JADX INFO: renamed from: a */
    public static String m43020a(EnumC8088q2 enumC8088q2) {
        return enumC8088q2.name();
    }

    /* JADX INFO: renamed from: b */
    public String m43022b() {
        return this.f39198a;
    }

    /* JADX INFO: renamed from: a */
    public String m43021a() {
        return this.f39199b;
    }
}
