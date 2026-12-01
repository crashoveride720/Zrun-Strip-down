package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.tools.CommonUtility;
import com.baidu.tts.tools.StringTool;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.o */
/* JADX INFO: loaded from: classes3.dex */
public class C8073o implements InterfaceCallableC8053k3<C8073o, a> {

    /* JADX INFO: renamed from: a */
    public String f39045a;

    /* JADX INFO: renamed from: b */
    public String f39046b;

    /* JADX INFO: renamed from: c */
    public String f39047c;

    /* JADX INFO: renamed from: d */
    public String f39048d = SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS;

    /* JADX INFO: renamed from: a */
    public final String m43003a(String str, String str2, String str3) {
        String strUrlEncoded;
        HashMap map = new HashMap();
        map.put("grant_type", "client_credentials");
        map.put("client_id", str);
        map.put("client_secret", str2);
        try {
            strUrlEncoded = CommonUtility.urlEncoded(map);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            strUrlEncoded = null;
        }
        return (str3 + "://openapi.baidu.com/oauth/2.0/token?") + strUrlEncoded;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Exception {
        LoggerProxy.m42870d("OnlineAuth", "enter online auth");
        a aVar = new a();
        if (StringTool.isEmpty(this.f39045a)) {
            try {
                String str = this.f39046b;
                String str2 = this.f39047c;
                if (StringTool.isEmpty(str) || StringTool.isEmpty(str2)) {
                    aVar.m43004a(C7997c3.m42859a().m42860a(EnumC8131x2.f39329D0));
                } else {
                    String strM43003a = m43003a(this.f39046b, this.f39047c, this.f39048d);
                    LoggerProxy.m42870d("OnlineAuth", "url=" + strM43003a);
                    new C7984a4().m42843a(strM43003a, "", "POST", new C8067n(this, aVar));
                }
            } catch (Exception e10) {
                TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39371d);
                ttsErrorM42860a.setThrowable(e10);
                aVar.m43004a(ttsErrorM42860a);
            }
        } else {
            aVar.f39049a = this.f39045a;
        }
        LoggerProxy.m42870d("OnlineAuth", "end online auth");
        return aVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        C8073o c8073o = (C8073o) obj;
        String str = c8073o.f39045a;
        if (!StringTool.isEmpty(this.f39045a)) {
            LoggerProxy.m42870d("OnlineAuth", "mProductId=" + this.f39045a + "--productId2=" + str);
            if (str == null) {
                return 1;
            }
            return this.f39045a.compareTo(str);
        }
        String str2 = c8073o.f39046b;
        String str3 = c8073o.f39047c;
        LoggerProxy.m42870d("OnlineAuth", "mAK=" + this.f39046b + "--mSK=" + this.f39047c + "--ak2=" + str2 + "--sk2=" + str3);
        return (StringTool.isEqual(this.f39046b, str2) && StringTool.isEqual(this.f39047c, str3)) ? 0 : 1;
    }

    /* JADX INFO: renamed from: com.baidu.tts.o$a */
    public static class a implements InterfaceC8046j3 {

        /* JADX INFO: renamed from: a */
        public String f39049a;

        /* JADX INFO: renamed from: b */
        public String f39050b;

        /* JADX INFO: renamed from: c */
        public long f39051c;

        /* JADX INFO: renamed from: d */
        public TtsError f39052d;

        /* JADX INFO: renamed from: a */
        public void m43004a(TtsError ttsError) {
            LoggerProxy.m42870d("OnlineAuth", "this=" + this + "--error=" + ttsError.getDetailMessage());
            this.f39052d = ttsError;
        }

        @Override // com.baidu.tts.InterfaceC8046j3
        /* JADX INFO: renamed from: a */
        public boolean mo42965a() {
            return !StringTool.isEmpty(this.f39049a) || (this.f39050b != null && System.currentTimeMillis() < this.f39051c);
        }
    }
}
