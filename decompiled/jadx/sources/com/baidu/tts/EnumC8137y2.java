package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: renamed from: com.baidu.tts.y2 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8137y2 {
    TTS_SERVER("https://tts.baidu.com/text2audio"),
    MODEL_SERVER("https://tts.baidu.com/bos/story.php?"),
    STATISTICS_SERVER("http://upl.baidu.com/offline/confirm"),
    STATISTICS_MODELLOAD_SERVER("https://upl.baidu.com/ttsdlstats"),
    GETLICENSE_V1_SERVER("https://upl.baidu.com/offline/auth"),
    GETLICENSE_V2_SERVER("https://upl.baidu.com/auth");


    /* JADX INFO: renamed from: a */
    public String f39466a;

    EnumC8137y2(String str) {
        this.f39466a = str;
    }

    /* JADX INFO: renamed from: a */
    public String m43052a() {
        try {
            return new URL(this.f39466a).getHost();
        } catch (MalformedURLException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public String m43053b() {
        String strM42864a = C7998c4.m42861a().m42864a(this.f39466a, true);
        LoggerProxy.m42870d(EnumC8137y2.class.getName(), "ipUrl: " + strM42864a);
        return !strM42864a.isEmpty() ? strM42864a : this.f39466a;
    }
}
