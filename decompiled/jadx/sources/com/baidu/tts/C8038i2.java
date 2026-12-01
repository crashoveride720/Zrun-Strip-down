package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUpload;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.jni.TtsLogLoad;
import com.baidu.tts.tools.StringTool;
import com.baidu.tts.tools.Utility;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.i2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8038i2 {

    /* JADX INFO: renamed from: h */
    public static C8038i2 f38875h = null;

    /* JADX INFO: renamed from: i */
    public static C8045j2 f38876i = null;

    /* JADX INFO: renamed from: j */
    public static boolean f38877j = false;

    /* JADX INFO: renamed from: k */
    public static String f38878k;

    /* JADX INFO: renamed from: l */
    public static volatile long f38879l;

    /* JADX INFO: renamed from: a */
    public Context f38880a;

    /* JADX INFO: renamed from: b */
    public int f38881b = 0;

    /* JADX INFO: renamed from: c */
    public int f38882c = 0;

    /* JADX INFO: renamed from: d */
    public long f38883d = 0;

    /* JADX INFO: renamed from: e */
    public long f38884e = 0;

    /* JADX INFO: renamed from: f */
    public int f38885f = 0;

    /* JADX INFO: renamed from: g */
    public int f38886g = 0;

    /* JADX INFO: renamed from: com.baidu.tts.i2$a */
    public class a implements Callable<Integer> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ byte[] f38887a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f38888b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ d f38889c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f38890d;

        public a(byte[] bArr, boolean z10, d dVar, String str) {
            this.f38887a = bArr;
            this.f38888b = z10;
            this.f38889c = dVar;
            this.f38890d = str;
        }

        @Override // java.util.concurrent.Callable
        public Integer call() throws Exception {
            TtsStatsUpload.getInstance().dataCollectStat(this.f38887a, new C8031h2(this), this.f38890d);
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.i2$b */
    public class b implements d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EnumC8082p2 f38892a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TtsError f38893b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ TtsError f38894c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C8095r4 f38895d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C8139y4 f38896e;

        public b(EnumC8082p2 enumC8082p2, TtsError ttsError, TtsError ttsError2, C8095r4 c8095r4, C8139y4 c8139y4) {
            this.f38892a = enumC8082p2;
            this.f38893b = ttsError;
            this.f38894c = ttsError2;
            this.f38895d = c8095r4;
            this.f38896e = c8139y4;
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.i2$c */
    public interface c {
    }

    /* JADX INFO: renamed from: com.baidu.tts.i2$d */
    public interface d {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0006, B:6:0x000a, B:9:0x0015, B:12:0x0026, B:14:0x0045, B:16:0x004b, B:18:0x0051, B:20:0x005e, B:22:0x0062, B:24:0x0068, B:26:0x0075, B:28:0x0093, B:25:0x0071, B:19:0x005a, B:13:0x002b), top: B:32:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: Exception -> 0x0012, TryCatch #0 {Exception -> 0x0012, blocks: (B:4:0x0006, B:6:0x000a, B:9:0x0015, B:12:0x0026, B:14:0x0045, B:16:0x004b, B:18:0x0051, B:20:0x005e, B:22:0x0062, B:24:0x0068, B:26:0x0075, B:28:0x0093, B:25:0x0071, B:19:0x005a, B:13:0x002b), top: B:32:0x0006 }] */
    /* JADX INFO: renamed from: a */
    public void m42951a(TtsError ttsError, String str) {
        if (f38877j) {
            try {
                if (f38876i == null) {
                    f38876i = new C8045j2();
                }
                int i10 = this.f38882c + 1;
                this.f38882c = i10;
                C8045j2 c8045j2 = f38876i;
                c8045j2.f38915b = i10;
                c8045j2.f38918e = str;
                if (ttsError == null) {
                    c8045j2.f38916c = "";
                    c8045j2.f38917d = 0;
                } else {
                    c8045j2.f38918e = ttsError.getSN();
                    f38876i.f38916c = ttsError.getErrorEnum().f39419c;
                    f38876i.f38917d = ttsError.getErrorEnum().f39418b;
                }
                int i11 = this.f38885f;
                if (i11 != 0) {
                    long j10 = this.f38883d;
                    if (j10 > 0) {
                        f38876i.f38919f = j10 / ((long) (i11 / 500));
                    } else {
                        f38876i.f38919f = 0L;
                    }
                } else {
                    f38876i.f38919f = 0L;
                }
                int i12 = this.f38886g;
                if (i12 != 0) {
                    long j11 = this.f38884e;
                    if (j11 > 0) {
                        f38876i.f38920g = j11 / ((long) (i12 / 500));
                    } else {
                        f38876i.f38920g = 0L;
                    }
                } else {
                    f38876i.f38920g = 0L;
                }
                this.f38883d = 0L;
                this.f38884e = 0L;
                f38876i.f38914a = 0;
                JSONObject jSONObject = new JSONObject(f38876i.m42964a());
                m42954a("", 5);
                f38876i.f38921h = null;
                LoggerProxy.m42870d("TtsStatsInterceptor", "Writes data to the file 2:" + jSONObject.toString());
                TtsLogLoad.writeLocalFile(jSONObject.toString(), jSONObject.toString().getBytes("UTF-8").length, 5);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42956b(EnumC8082p2 enumC8082p2, TtsError ttsError, TtsError ttsError2, C8095r4 c8095r4, C8139y4 c8139y4) {
        try {
            this.f38881b++;
            TtsStatsUploadBag ttsStatsUploadBagM42949a = m42949a(enumC8082p2, c8095r4, ttsError, ttsError2);
            m42952a(ttsStatsUploadBagM42949a, c8139y4);
            if (f38879l == 0) {
                f38879l = ttsStatsUploadBagM42949a.getTimestamp();
            }
            ttsStatsUploadBagM42949a.setTimeInterval(ttsStatsUploadBagM42949a.getTimestamp() - f38879l);
            f38879l = ttsStatsUploadBagM42949a.getTimestamp();
            JSONObject jSONObject = new JSONObject(ttsStatsUploadBagM42949a.getAttributes());
            C8001d0.b bVar = c8095r4.f39215b;
            m42954a(bVar == null ? "" : bVar.f38659p, 4);
            LoggerProxy.m42870d("TtsStatsInterceptor", "Writes data to the file:" + jSONObject.toString());
            TtsLogLoad.writeLocalFile(jSONObject.toString(), jSONObject.toString().getBytes("UTF-8").length, 4);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m42952a(TtsStatsUploadBag ttsStatsUploadBag, C8139y4 c8139y4) {
        String string;
        String string2;
        if (c8139y4 != null) {
            ttsStatsUploadBag.setSn(c8139y4.f39490i);
            synchronized (c8139y4) {
                string = c8139y4.f39487f.toString();
            }
            if (string == null) {
                return;
            }
            try {
                ttsStatsUploadBag.setTimestamp(new JSONObject(string).getLong(TtsStatsUploadBag.KEY_SYN_STIME));
                synchronized (c8139y4) {
                    string2 = c8139y4.f39487f.toString();
                }
                ttsStatsUploadBag.setExtension(string2);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C8038i2 m42948a() {
        try {
            if (f38875h == null) {
                f38875h = new C8038i2();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f38875h;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42955a(String str, boolean z10, d dVar) {
        if (StringTool.isEmpty(str)) {
            return false;
        }
        f38878k = str;
        this.f38880a = C8011e3.m42903e().m42905c();
        TtsStatsUpload.getInstance().setContext(this.f38880a);
        new Thread(new FutureTask(new a(new byte[]{0, 5, 0, 0, 0}, z10, dVar, str))).start();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m42950a(int i10, int i11, long j10, long j11) {
        if (f38876i == null) {
            f38876i = new C8045j2();
        }
        C8045j2 c8045j2 = f38876i;
        if (c8045j2 != null) {
            if (c8045j2.f38921h == null) {
                c8045j2.f38921h = new JSONArray();
            }
            C8045j2 c8045j3 = f38876i;
            c8045j3.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("idx", i10);
                jSONObject.put("type", i11);
                jSONObject.put("te", j11);
                jSONObject.put("ts", j10);
                JSONArray jSONArray = c8045j3.f38921h;
                if (jSONArray != null) {
                    jSONArray.put(jSONObject);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42953a(EnumC8082p2 enumC8082p2, TtsError ttsError, TtsError ttsError2, C8095r4 c8095r4, C8139y4 c8139y4) {
        String strM43025c = c8095r4.m43025c();
        f38878k = strM43025c;
        if (f38877j) {
            m42956b(enumC8082p2, ttsError, ttsError2, c8095r4, c8139y4);
        } else {
            if (StringTool.isEmpty(strM43025c)) {
                return;
            }
            m42948a().m42955a(strM43025c, true, new b(enumC8082p2, ttsError, ttsError2, c8095r4, c8139y4));
        }
    }

    /* JADX INFO: renamed from: a */
    public final TtsStatsUploadBag m42949a(EnumC8082p2 enumC8082p2, C8095r4 c8095r4, TtsError ttsError, TtsError ttsError2) {
        String str;
        TtsStatsUploadBag ttsStatsUploadBag = new TtsStatsUploadBag();
        ttsStatsUploadBag.setTimestamp(System.currentTimeMillis());
        ttsStatsUploadBag.setPhoneModel(Utility.getSystemModel());
        ttsStatsUploadBag.setIndex(this.f38881b);
        ttsStatsUploadBag.setSubErrorCode(0);
        ttsStatsUploadBag.setTtsMode(enumC8082p2.f39085a);
        int i10 = c8095r4.f39217d;
        if (i10 == 10) {
            str = NetworkUtil.NETWORK_TYPE_WIFI;
        } else if (i10 == 11) {
            str = "ether";
        } else if (i10 == 2) {
            str = "2G";
        } else if (i10 == 3) {
            str = "3G";
        } else if (i10 != 4) {
            str = i10 != 5 ? NetworkUtil.NETWORK_CLASS_UNKNOWN : "5G";
        } else {
            str = "4G";
        }
        ttsStatsUploadBag.setNetType(str);
        String strM43025c = c8095r4.m43025c();
        if (!StringTool.isEmpty(strM43025c)) {
            ttsStatsUploadBag.setPid(Integer.parseInt(strM43025c));
        }
        C8008e0 c8008e0 = c8095r4.f39214a;
        ttsStatsUploadBag.setSpeaker(c8008e0 == null ? "" : c8008e0.f38732j);
        C8001d0.b bVar = c8095r4.f39215b;
        String str2 = bVar != null ? bVar.f38655l : "";
        if (!StringTool.isEmpty(str2)) {
            ttsStatsUploadBag.setSpeechInfo(EmbeddedSynthesizerEngine.bdTTSGetDatParam(str2));
        }
        if (ttsError != null) {
            ttsStatsUploadBag.setErrorCode(ttsError.getDetailCode());
            ttsStatsUploadBag.setErrorDes(ttsError.getDetailMessage());
        }
        if (ttsError2 != null) {
            ttsStatsUploadBag.setTtsresult(ttsError2.getDetailCode());
        }
        return ttsStatsUploadBag;
    }

    /* JADX INFO: renamed from: a */
    public void m42954a(String str, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strBdTTSGetEngineParam = EmbeddedSynthesizerEngine.bdTTSGetEngineParam();
            String strOptString = new JSONObject(strBdTTSGetEngineParam).optString("version", "");
            if (strBdTTSGetEngineParam != null) {
                jSONObject.put("etts_version", strOptString);
            }
            jSONObject.put(TtsStatsUploadBag.KEY_APP_ID, str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        TtsLogLoad.setLogHeadSring(jSONObject.toString(), i10);
    }
}
