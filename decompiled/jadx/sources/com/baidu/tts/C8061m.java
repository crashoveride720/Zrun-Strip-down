package com.baidu.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.baidu.tts.tools.StringTool;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.baidu.tts.m */
/* JADX INFO: loaded from: classes3.dex */
public class C8061m implements InterfaceCallableC8053k3<C8061m, a> {

    /* JADX INFO: renamed from: a */
    public String f39003a;

    /* JADX INFO: renamed from: b */
    public String f39004b;

    /* JADX INFO: renamed from: c */
    public String f39005c;

    /* JADX INFO: renamed from: d */
    public String f39006d;

    @Override // java.util.concurrent.Callable
    public Object call() throws Exception {
        a aVar = new a();
        aVar.f39008b = this.f39006d;
        aVar.f39009c = this.f39004b;
        aVar.f39010d = this.f39005c;
        if (!aVar.mo42965a()) {
            Context contextM42905c = C8011e3.m42903e().m42905c();
            LoggerProxy.m42870d("OfflineAuth", "+ downloadLicense");
            long j10 = SharedPreferencesUtils.getLong(contextM42905c, SharedPreferencesUtils.LICENSE_EXPIRES, 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - SharedPreferencesUtils.getLong(contextM42905c, SharedPreferencesUtils.LICENSE_TIME, 0L);
            int iIntValue = -1;
            int i10 = SharedPreferencesUtils.getInt(contextM42905c, SharedPreferencesUtils.LICENSE_LAST_ERROR_NO, -1);
            if (SharedPreferencesUtils.getString(contextM42905c, SharedPreferencesUtils.LICENSE_LAST_SN, "").equals(this.f39005c) && ((i10 == -1006 || i10 == -1007 || i10 == -1008 || i10 == -1011) && jCurrentTimeMillis <= 86400000)) {
                C7997c3 c7997c3M42859a = C7997c3.m42859a();
                EnumC8131x2 enumC8131x2 = EnumC8131x2.f39388l0;
                String str = "appCode=" + this.f39003a + "--licensePath=" + this.f39006d + " SN=" + this.f39005c;
                TtsError ttsErrorM42860a = c7997c3M42859a.m42860a(enumC8131x2);
                ttsErrorM42860a.setCode(-1);
                ttsErrorM42860a.setMessage(str);
                ttsErrorM42860a.setThrowable(null);
                aVar.m42992a(ttsErrorM42860a);
                return aVar;
            }
            if (jCurrentTimeMillis > j10) {
                try {
                    FutureTask futureTask = new FutureTask(new CallableC8055l(this.f39003a, this.f39004b, this.f39005c, this.f39006d));
                    Thread thread = new Thread(futureTask);
                    thread.setName("bdtts-offlineCall");
                    thread.start();
                    iIntValue = ((Integer) futureTask.get(2000L, TimeUnit.MILLISECONDS)).intValue();
                } catch (InterruptedException e10) {
                    e = e10;
                    LoggerProxy.m42870d("OfflineAuth", e.toString());
                } catch (ExecutionException e11) {
                    LoggerProxy.m42870d("OfflineAuth", e11.getCause().toString());
                } catch (TimeoutException e12) {
                    e = e12;
                    LoggerProxy.m42870d("OfflineAuth", e.toString());
                }
            }
            LoggerProxy.m42870d("OfflineAuth", "- downloadLicense ret = " + iIntValue);
            if (iIntValue < 0) {
                C7997c3 c7997c3M42859a2 = C7997c3.m42859a();
                EnumC8131x2 enumC8131x3 = EnumC8131x2.f39354Q;
                String str2 = "appCode=" + this.f39003a + "--licensePath=" + this.f39006d;
                TtsError ttsErrorM42860a2 = c7997c3M42859a2.m42860a(enumC8131x3);
                ttsErrorM42860a2.setCode(iIntValue);
                ttsErrorM42860a2.setMessage(str2);
                ttsErrorM42860a2.setThrowable(null);
                aVar.m42992a(ttsErrorM42860a2);
            } else if (!aVar.mo42965a()) {
                aVar.m42992a(C7997c3.m42859a().m42860a(EnumC8131x2.f39350O));
            }
        }
        return aVar;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        C8061m c8061m = (C8061m) obj;
        return (StringTool.isEqual(this.f39003a, c8061m.f39003a) && StringTool.isEqual(this.f39006d, c8061m.f39006d)) ? 0 : 1;
    }

    /* JADX INFO: renamed from: com.baidu.tts.m$a */
    public static class a implements InterfaceC8046j3 {

        /* JADX INFO: renamed from: a */
        public int f39007a = -1;

        /* JADX INFO: renamed from: b */
        public String f39008b;

        /* JADX INFO: renamed from: c */
        public String f39009c;

        /* JADX INFO: renamed from: d */
        public String f39010d;

        /* JADX INFO: renamed from: e */
        public TtsError f39011e;

        @Override // com.baidu.tts.InterfaceC8046j3
        /* JADX INFO: renamed from: a */
        public boolean mo42965a() {
            if (StringTool.isEmpty(this.f39008b) || !new File(this.f39008b).exists()) {
                return false;
            }
            C8011e3 c8011e3M42903e = C8011e3.m42903e();
            Context contextM42905c = c8011e3M42903e.m42905c();
            String strM42906d = c8011e3M42903e.m42906d();
            byte[] bArr = new byte[32];
            LoggerProxy.m42870d("OfflineAuth", "verify license before " + this.f39008b);
            this.f39007a = EmbeddedSynthesizerEngine.bdTTSVerifyLicense(contextM42905c, 2, this.f39009c, strM42906d, TextUtils.isEmpty(this.f39010d) ? "" : this.f39010d, this.f39008b, bArr);
            LoggerProxy.m42870d("OfflineAuth", "verify result=" + this.f39007a);
            String str = new String(bArr);
            LoggerProxy.m42870d("OfflineAuth", "get idStr=".concat(str));
            try {
                int iIndexOf = str.indexOf("end");
                if (iIndexOf != -1) {
                    new C8024g2(contextM42905c, str.substring(0, iIndexOf)).start();
                }
            } catch (Exception e10) {
                LoggerProxy.m42870d("OfflineAuth", "embedded statistics start exception=" + e10.toString());
            }
            return this.f39007a >= 0;
        }

        /* JADX INFO: renamed from: b */
        public boolean m42993b() {
            int i10 = this.f39007a;
            return i10 >= 0 && i10 < 10000;
        }

        /* JADX INFO: renamed from: a */
        public void m42992a(TtsError ttsError) {
            LoggerProxy.m42870d("OfflineAuth", "this=" + this + "--error=" + ttsError.getDetailMessage());
            this.f39011e = ttsError;
        }
    }
}
