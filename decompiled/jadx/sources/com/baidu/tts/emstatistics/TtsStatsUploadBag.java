package com.baidu.tts.emstatistics;

import com.baidu.mapapi.SDKInitializer;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class TtsStatsUploadBag {
    public static final String KEY_APP_ID = "appid";
    public static final String KEY_AUDIO_DURATION = "audio_duration";
    public static final String KEY_CONNECT_TIMEOUT = "ctimeout";
    public static final String KEY_DNS_ETIME = "dns_etime";
    public static final String KEY_DNS_STIME = "dns_stime";
    public static final String KEY_ENGINE_VERSION = "so_version";
    public static final String KEY_FIRST_RESPONSE_TIME = "time_first_bag";
    public static final String KEY_HTTP_STATUS_CODE = "status_code";
    public static final String KEY_NET_EXCEPTION = "net_exception";
    public static final String KEY_NET_TYPE = "net_type";
    public static final String KEY_OFFLINE_CODE = "offline_error_code";
    public static final String KEY_ONLINE_CODE = "online_ecode";
    public static final String KEY_ONLINE_MESSAGE = "online_msg";
    public static final String KEY_OPERATOR_NAME = "operator";
    public static final String KEY_PACKAGE_INFOS = "package_infos";
    public static final String KEY_QUERY_END_TIME = "query_etime";
    public static final String KEY_QUERY_START_TIME = "query_stime";
    public static final String KEY_READ_EXCEPTION = "read_exception";
    public static final String KEY_SPEAKER = "speaker";
    public static final String KEY_SYN_ETIME = "syn_etime";
    public static final String KEY_SYN_STIME = "syn_stime";
    public static final String KEY_SYN_TEXT = "syn_text";
    public static final String KEY_TP_READY_TIME = "tp_ready_time";
    public static final String KEY_TTS_PACKAGE_IDX = "tts_idx";
    public static final String KEY_URL = "url";
    public static final String KEY_USE_ONLINE = "use_online";

    /* JADX INFO: renamed from: b */
    public String f38767b;

    /* JADX INFO: renamed from: c */
    public int f38768c;

    /* JADX INFO: renamed from: d */
    public int f38769d;

    /* JADX INFO: renamed from: f */
    public String f38771f;

    /* JADX INFO: renamed from: g */
    public String f38772g;

    /* JADX INFO: renamed from: i */
    public String f38774i;

    /* JADX INFO: renamed from: l */
    public String f38777l;

    /* JADX INFO: renamed from: n */
    public String f38779n;

    /* JADX INFO: renamed from: o */
    public long f38780o;

    /* JADX INFO: renamed from: a */
    public int f38766a = 0;

    /* JADX INFO: renamed from: e */
    public int f38770e = -1;

    /* JADX INFO: renamed from: h */
    public long f38773h = 0;

    /* JADX INFO: renamed from: j */
    public String f38775j = "";

    /* JADX INFO: renamed from: k */
    public int f38776k = 0;

    /* JADX INFO: renamed from: m */
    public int f38778m = 0;

    /* JADX INFO: renamed from: p */
    public String f38781p = "{}";

    public Map<String, Object> getAttributes() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("index", Integer.valueOf(this.f38768c));
        linkedHashMap.put("sn", this.f38779n);
        linkedHashMap.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(this.f38778m));
        linkedHashMap.put("sub_error_code", Integer.valueOf(this.f38766a));
        linkedHashMap.put("error_des", this.f38775j);
        linkedHashMap.put("tts_mode", Integer.valueOf(this.f38769d));
        linkedHashMap.put(KEY_SPEAKER, this.f38777l);
        linkedHashMap.put("timestamp", Long.valueOf(this.f38780o));
        linkedHashMap.put("time_interval", Long.valueOf(this.f38773h));
        linkedHashMap.put(KEY_NET_TYPE, this.f38767b);
        linkedHashMap.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, Integer.valueOf(this.f38770e));
        linkedHashMap.put("ttsresult", Integer.valueOf(this.f38776k));
        linkedHashMap.put("speech_info", this.f38771f);
        linkedHashMap.put("phone_model", this.f38774i);
        LoggerProxy.m42870d("statistics", "cityid=" + this.f38772g);
        linkedHashMap.put("cityid", this.f38772g);
        linkedHashMap.put("extension", this.f38781p);
        return linkedHashMap;
    }

    public String getCityid() {
        return this.f38772g;
    }

    public int getErrorCode() {
        return this.f38778m;
    }

    public String getErrorDes() {
        return this.f38775j;
    }

    public int getIndex() {
        return this.f38768c;
    }

    public String getNetType() {
        return this.f38767b;
    }

    public String getPhoneModel() {
        return this.f38774i;
    }

    public int getPid() {
        return this.f38770e;
    }

    public String getSn() {
        return this.f38779n;
    }

    public String getSpeaker() {
        return this.f38777l;
    }

    public String getSpeechInfo() {
        return this.f38771f;
    }

    public int getSubErrorCode() {
        return this.f38766a;
    }

    public double getTimeInterval() {
        return this.f38773h;
    }

    public long getTimestamp() {
        return this.f38780o;
    }

    public int getTtsMode() {
        return this.f38769d;
    }

    public int getTtsresult() {
        return this.f38776k;
    }

    public void setCityid(String str) {
        this.f38772g = str;
    }

    public void setErrorCode(int i10) {
        this.f38778m = i10;
    }

    public void setErrorDes(String str) {
        this.f38775j = str;
    }

    public void setExtension(String str) {
        if (str.isEmpty()) {
            return;
        }
        this.f38781p = str;
    }

    public void setIndex(int i10) {
        this.f38768c = i10;
    }

    public void setNetType(String str) {
        this.f38767b = str;
    }

    public void setPhoneModel(String str) {
        this.f38774i = str;
    }

    public void setPid(int i10) {
        this.f38770e = i10;
    }

    public void setSn(String str) {
        this.f38779n = str;
    }

    public void setSpeaker(String str) {
        this.f38777l = str;
    }

    public void setSpeechInfo(String str) {
        this.f38771f = str;
    }

    public void setSubErrorCode(int i10) {
        this.f38766a = i10;
    }

    public void setTimeInterval(long j10) {
        this.f38773h = j10;
    }

    public void setTimestamp(long j10) {
        this.f38780o = j10;
    }

    public void setTtsMode(int i10) {
        this.f38769d = i10;
    }

    public void setTtsresult(int i10) {
        this.f38776k = i10;
    }
}
