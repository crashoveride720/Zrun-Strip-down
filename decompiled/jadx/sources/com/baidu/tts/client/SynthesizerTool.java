package com.baidu.tts.client;

import com.baidu.tts.C8001d0;
import com.baidu.tts.EnumC8137y2;
import com.baidu.tts.chainofresponsibility.logger.ILoggerUploadCallBack;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.ResourceTools;
import com.baidu.tts.tools.StringTool;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SynthesizerTool {
    public static int CheckDomainFile(String str) {
        if (StringTool.isEmpty(str)) {
            return -12;
        }
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            return EmbeddedSynthesizerEngine.bdTTSCheckDomainFile(ResourceTools.stringToByteArrayAddNull(str));
        }
        return -12;
    }

    public static long getDomainSampleRate(String str) {
        if (StringTool.isEmpty(str)) {
            return -12L;
        }
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            return EmbeddedSynthesizerEngine.bdTTSGetDomainSampleRate(ResourceTools.stringToByteArrayAddNull(str));
        }
        return -12L;
    }

    public static String getEngineInfo() {
        return EmbeddedSynthesizerEngine.bdTTSGetEngineParam();
    }

    public static int getEngineVersion() {
        try {
            return new JSONObject(getEngineInfo()).getInt("version");
        } catch (JSONException e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    public static String getModelInfo(String str) {
        if (StringTool.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            return EmbeddedSynthesizerEngine.bdTTSGetDatParam(str);
        }
        return null;
    }

    public static long getOfflineSampleRate() {
        long j10 = C8001d0.f38636g;
        if (j10 != 0) {
            return EmbeddedSynthesizerEngine.bdTTSGetParam(j10, 8);
        }
        return -1L;
    }

    public static long getSpeechSampleRate(String str) {
        if (StringTool.isEmpty(str)) {
            return -12L;
        }
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            return EmbeddedSynthesizerEngine.bdTTSGetSpeechSampleRate(ResourceTools.stringToByteArrayAddNull(str));
        }
        return -12L;
    }

    public static int matchResEngine(String str) {
        return EmbeddedSynthesizerEngine.bdTTSResEngineMatch(ResourceTools.stringToByteArrayAddNull(str));
    }

    public static void setGetLicenseServer(String str) {
        EnumC8137y2.GETLICENSE_V2_SERVER.f39466a = str;
    }

    public static void setLogUploadOnListener(ILoggerUploadCallBack iLoggerUploadCallBack) {
        LoggerProxy.setLoggerListener(iLoggerUploadCallBack);
    }

    public static void setModelServer(String str) {
        EnumC8137y2.MODEL_SERVER.f39466a = str;
    }

    public static boolean verifyModelFile(String str) {
        if (StringTool.isEmpty(str)) {
            return false;
        }
        try {
            return EmbeddedSynthesizerEngine.bdTTSVerifyDataFile(ResourceTools.stringToByteArrayAddNull(str)) == 0;
        } catch (Exception unused) {
        }
    }
}
