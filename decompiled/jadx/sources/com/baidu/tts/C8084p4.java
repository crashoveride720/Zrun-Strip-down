package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.emstatistics.TtsStatsUpload;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.iflytek.sparkchain.utils.DataUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.p4 */
/* JADX INFO: loaded from: classes3.dex */
public class C8084p4 implements C8054k4.b {

    /* JADX INFO: renamed from: c */
    public static volatile C8084p4 f39088c;

    /* JADX INFO: renamed from: a */
    public C8054k4 f39089a = null;

    /* JADX INFO: renamed from: b */
    public HashMap<C8054k4, WeakReference<C8047j4>> f39090b;

    public C8084p4() {
        this.f39090b = null;
        this.f39090b = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public int m43010a(C8054k4 c8054k4, byte[] bArr, boolean z10) {
        C8019f4.a aVar;
        C8133x4 c8133x4;
        LoggerProxy.m42870d("WsConnectionService", "onMessage isText =" + z10);
        C8047j4 c8047j4M43012b = m43012b(c8054k4);
        if (c8047j4M43012b == null) {
            return -1;
        }
        if (bArr[5] != c8047j4M43012b.f38926d) {
            LoggerProxy.m42870d(C8047j4.f38922h, "onMessage ignore message with idx " + ((int) bArr[5]));
            return -1;
        }
        if (c8047j4M43012b.f38923a != null) {
            LoggerProxy.m42870d(C8047j4.f38922h, "onMessage bridge[" + c8047j4M43012b.f38926d + "] receive message");
            C8138y3 c8138y3 = c8047j4M43012b.f38923a;
            c8138y3.getClass();
            LoggerProxy.m42870d(C8138y3.f39467l, "Channel[" + c8138y3.f39473e + "], on message");
            C8132x3 c8132x3 = c8138y3.f39472d;
            c8132x3.getClass();
            if (bArr.length < 8) {
                LoggerProxy.m42870d(C8019f4.f38819a, "tts-ws-ltv receive empty message.");
                aVar = null;
            } else {
                aVar = new C8019f4.a();
                int iM42923a = C8019f4.m42923a(bArr, 0) - 4;
                aVar.f38820a = iM42923a;
                byte b10 = bArr[4];
                aVar.f38821b = bArr[7];
                byte[] bArr2 = new byte[iM42923a];
                aVar.f38822c = bArr2;
                System.arraycopy(bArr, 8, bArr2, 0, iM42923a);
            }
            if (aVar == null) {
                TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39330E);
                C8133x4 c8133x5 = new C8133x4();
                c8133x5.f39444j = ttsErrorM42860a;
                ((C8015f0.b) c8132x3.f39431a).m42917a(c8133x5);
            } else {
                C8132x3.a aVar2 = c8132x3.f39432b;
                if (aVar2 != null) {
                    byte b11 = aVar.f38821b;
                    if (b11 == 80) {
                        byte[] bArr3 = aVar.f38822c;
                        if (bArr3 != null) {
                            int i10 = aVar.f38820a;
                            if (i10 < 4) {
                                c8133x4 = new C8133x4();
                                c8133x4.f39444j = C7997c3.m42859a().m42860a(EnumC8131x2.f39332F);
                            } else {
                                int iM42923a2 = C8019f4.m42923a(bArr3, 0);
                                int i11 = iM42923a2 + 4;
                                if (i10 < i11) {
                                    c8133x4 = new C8133x4();
                                    c8133x4.f39444j = C7997c3.m42859a().m42860a(EnumC8131x2.f39334G);
                                } else {
                                    try {
                                        String str = new String(bArr3, 4, iM42923a2, DataUtil.UTF8);
                                        String str2 = C8132x3.f39430c;
                                        LoggerProxy.m42872i(str2, "responseStr=".concat(str));
                                        C8133x4 c8133x6 = new C8133x4();
                                        try {
                                            JSONObject jSONObject = new JSONObject(str);
                                            EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
                                            int iOptInt = jSONObject.optInt("err_no");
                                            c8133x6.f39437c = iOptInt;
                                            if (iOptInt != 0) {
                                                String string = jSONObject.getString("err_msg");
                                                TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39383j);
                                                ttsErrorM42860a2.setCode(iOptInt);
                                                ttsErrorM42860a2.setMessage(string);
                                                ttsErrorM42860a2.setThrowable(null);
                                                LoggerProxy.m42870d(str2, "setTtsError" + ttsErrorM42860a2.getMessage());
                                                c8133x6.f39444j = ttsErrorM42860a2;
                                            } else {
                                                c8133x6.f39438d = jSONObject.optString("sn");
                                                c8133x6.f39439e = jSONObject.optInt("idx");
                                                c8133x6.f39440f = jSONObject.optInt("percent");
                                                int iOptInt2 = jSONObject.optInt("samplerate");
                                                if (iOptInt2 == 8000) {
                                                    c8133x6.f39445k = EnumC8111u2.HZ8K;
                                                } else if (iOptInt2 == 16000) {
                                                    c8133x6.f39445k = EnumC8111u2.HZ16K;
                                                } else if (iOptInt2 == 24000) {
                                                    c8133x6.f39445k = EnumC8111u2.HZ24K;
                                                }
                                                if (C8109u0.f39280d) {
                                                    C8109u0.m43043a(iOptInt2);
                                                }
                                            }
                                        } catch (Exception e10) {
                                            e10.printStackTrace();
                                            TtsError ttsErrorM42860a3 = C7997c3.m42859a().m42860a(EnumC8131x2.f39393o);
                                            LoggerProxy.m42870d(C8132x3.f39430c, "tts header ------->setTtsError" + ttsErrorM42860a3.getMessage());
                                            c8133x6.f39444j = ttsErrorM42860a3;
                                        }
                                        if (c8133x6.f39444j == null) {
                                            LoggerProxy.m42872i(C8132x3.f39430c, "jsonLength=" + iM42923a2 + ",responsePkg.body=" + i10);
                                            int i12 = (i10 - 4) - iM42923a2;
                                            if (i12 > 0) {
                                                byte[] bArr4 = new byte[i12];
                                                System.arraycopy(bArr3, i11, bArr4, 0, i12);
                                                c8133x6.f39441g = bArr4;
                                            } else {
                                                c8133x6.f39441g = new byte[0];
                                            }
                                        }
                                        c8133x4 = c8133x6;
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                        c8133x4 = new C8133x4();
                                        TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39383j);
                                        LoggerProxy.m42870d(C8132x3.f39430c, "setTtsError" + ttsErrorM42860a4.getMessage());
                                        c8133x4.f39444j = ttsErrorM42860a4;
                                    }
                                }
                            }
                            ((C8015f0.b) C8132x3.this.f39431a).m42917a(c8133x4);
                        }
                    } else if (b11 == 95) {
                        LoggerProxy.m42870d(C8132x3.f39430c, "tts reach end.");
                        ((C8015f0.b) C8132x3.this.f39431a).m42919b();
                        TtsStatsUpload.getInstance().setOnlineDoneFlag(true);
                        aVar2.f39433a = true;
                    } else {
                        LoggerProxy.m42870d(C8132x3.f39430c, "unsupported type=" + ((int) aVar.f38821b));
                    }
                }
            }
            if (c8138y3.f39472d.f39432b.f39433a) {
                c8138y3.f39476h.cancel();
            } else {
                c8138y3.m43056a(c8138y3.f39475g);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final void m43013b() {
        LoggerProxy.m42870d("WsConnectionService", "stop WsConnectionService start");
        if (this.f39089a != null) {
            Throwable th2 = new Throwable();
            C8047j4 c8047j4M43012b = m43012b(this.f39089a);
            if (c8047j4M43012b != null) {
                m43011a(this.f39089a);
                c8047j4M43012b.f38923a.m43057a(th2, 0);
            }
            this.f39089a.m42973b();
            C8054k4 c8054k4 = this.f39089a;
            c8054k4.getClass();
            LoggerProxy.m42870d("ConnectPoint", "stopService");
            synchronized (c8054k4) {
                try {
                    if (!c8054k4.f38954m) {
                        c8054k4.f38954m = true;
                        LoggerProxy.m42870d("ConnectPoint", "ConnectPoint stopService start.");
                        try {
                            c8054k4.m42975d();
                            LoggerProxy.m42870d("ConnectPoint", "CPT" + c8054k4.f38947f + " cancel.");
                            c8054k4.f38949h.cancel();
                            LoggerProxy.m42870d("ConnectPoint", "ConnectPoint stopService mExecutorService " + C8054k4.f38940o + " mState " + c8054k4.f38945d);
                            if (C8054k4.f38940o != null) {
                                LoggerProxy.m42870d("ConnectPoint", "stopService = " + c8054k4.f38945d);
                                if (c8054k4.f38945d == 1) {
                                    C8054k4.f38940o.getQueue().drainTo(new ArrayList());
                                }
                                if (c8054k4.f38945d != 0 || c8054k4.f38945d != 3) {
                                    c8054k4.m42976e();
                                }
                                C8054k4.f38940o.shutdown();
                                C8054k4.f38940o.awaitTermination(2000L, TimeUnit.MILLISECONDS);
                                C8054k4.f38940o = null;
                            }
                            try {
                                c8054k4.f38951j.put("connect_point_end", System.currentTimeMillis());
                                LoggerProxy.m42870d("ConnectPoint", "ConnectPoint stopped, details " + c8054k4.f38951j.toString());
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        } catch (InterruptedException e11) {
                            e11.printStackTrace();
                        }
                        LoggerProxy.m42870d("ConnectPoint", "ConnectPoint stopService end.");
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            this.f39089a = null;
        }
        C8072n4.f39041d = null;
        LoggerProxy.m42870d("WsConnectionService", "stop WsConnectionService end");
    }

    /* JADX INFO: renamed from: c */
    public int m43014c(C8054k4 c8054k4) {
        String str;
        LoggerProxy.m42870d("WsConnectionService", "onOpened");
        C8047j4 c8047j4M43012b = m43012b(c8054k4);
        if (c8047j4M43012b == null || c8047j4M43012b.f38923a == null || !c8047j4M43012b.f38929g) {
            return -1;
        }
        C8084p4 c8084p4M43008a = m43008a();
        WeakReference<C8047j4> weakReference = c8047j4M43012b.f38924b;
        C8047j4 c8047j4M43012b2 = c8084p4M43008a.m43012b(c8084p4M43008a.f39089a);
        synchronized (c8084p4M43008a) {
            try {
                if (c8047j4M43012b2 == weakReference.get()) {
                    C8054k4 c8054k5 = c8084p4M43008a.f39089a;
                    str = c8054k5.f38942a == null ? null : ((C8072n4) c8054k5.f38942a).f39044c;
                } else {
                    str = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c8047j4M43012b.f38927e = str;
        C8138y3 c8138y3 = c8047j4M43012b.f38923a;
        c8138y3.getClass();
        LoggerProxy.m42870d(C8138y3.f39467l, "Channel[" + c8138y3.f39473e + "], opened");
        c8138y3.f39474f = true;
        c8138y3.m43056a(c8138y3.f39475g);
        C8015f0.b bVar = (C8015f0.b) c8138y3.f39469a;
        bVar.getClass();
        try {
            LoggerProxy.m42872i(C8015f0.f38788d, "[onReady] network is ready.");
            C8139y4 c8139y4 = bVar.f38794a;
            C8047j4 c8047j4 = bVar.f38796c.f39470b;
            c8139y4.m43059a("url", c8047j4 != null ? c8047j4.f38927e : null);
            bVar.f38794a.m43059a(TtsStatsUploadBag.KEY_NET_EXCEPTION, 0);
            bVar.f38794a.m43059a(TtsStatsUploadBag.KEY_TP_READY_TIME, Long.valueOf(System.currentTimeMillis()));
            byte[] bArrM42918a = bVar.m42918a(bVar.f38795b.f38791a, bVar.f38794a, bVar.f38797d);
            bVar.f38801h = bArrM42918a;
            C8138y3 c8138y4 = bVar.f38796c;
            c8138y4.f39470b.m42966a(c8138y4.f39472d.m43047a(1, c8138y4.f39473e, bArrM42918a));
            bVar.m42915a((TtsError) null);
        } catch (C8048j5 unused) {
            bVar.m42915a(C7997c3.m42859a().m42860a(EnumC8131x2.f39385k));
        }
        if (bVar.f38808o != null) {
            bVar.m42920c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final C8047j4 m43012b(C8054k4 c8054k4) {
        WeakReference<C8047j4> weakReference;
        synchronized (this) {
            try {
                if (!this.f39090b.containsKey(c8054k4) || (weakReference = this.f39090b.get(c8054k4)) == null || weakReference.get() == null) {
                    return null;
                }
                return weakReference.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43011a(C8054k4 c8054k4) {
        synchronized (this) {
            try {
                if (this.f39090b.containsKey(c8054k4)) {
                    this.f39090b.remove(c8054k4);
                    this.f39089a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8084p4 m43008a() {
        if (f39088c == null) {
            synchronized (C8084p4.class) {
                try {
                    if (f39088c == null) {
                        f39088c = new C8084p4();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39088c;
    }

    /* JADX INFO: renamed from: a */
    public int m43009a(C8054k4 c8054k4, Throwable th2, int i10, String str) {
        C8047j4 c8047j4M43012b = m43012b(c8054k4);
        LoggerProxy.m42870d("WsConnectionService", "onFailure t =" + th2 + " code= " + i10 + " reason =null cb = " + c8047j4M43012b);
        if (c8047j4M43012b != null) {
            m43011a(c8054k4);
            c8047j4M43012b.f38923a.m43057a(th2, i10);
            return 0;
        }
        this.f39089a = null;
        return -1;
    }
}
