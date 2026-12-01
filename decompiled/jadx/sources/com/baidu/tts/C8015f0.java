package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.emstatistics.TtsStatsUpload;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.tools.StringTool;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8015f0 extends AbstractC7980a0 {

    /* JADX INFO: renamed from: d */
    public static final String f38788d = "f0";

    /* JADX INFO: renamed from: b */
    public C8008e0 f38789b;

    /* JADX INFO: renamed from: c */
    public double f38790c;

    /* JADX INFO: renamed from: com.baidu.tts.f0$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f38791a;

        /* JADX INFO: renamed from: b */
        public String f38792b;

        /* JADX INFO: renamed from: c */
        public String f38793c;

        public a(C8015f0 c8015f0, String str) {
            this.f38791a = str;
        }
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public TtsError mo42832a(C8139y4 c8139y4) throws InterruptedException {
        try {
            if (C8057l1.m42978a().m42981b()) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39331E0);
            }
            TtsError ttsErrorCall = new b(c8139y4).call();
            c8139y4.m43059a(TtsStatsUploadBag.KEY_SYN_TEXT, c8139y4.f39482a.length() > c8139y4.f39491j ? c8139y4.f39482a.substring(0, c8139y4.f39491j) : null);
            return ttsErrorCall;
        } catch (InterruptedException e10) {
            LoggerProxy.m42870d(f38788d, "ws syn call interrupted!");
            throw e10;
        } catch (Exception e11) {
            LoggerProxy.m42870d(f38788d, "ws syn call exception! e=" + e11.getMessage());
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39389m);
            ttsErrorM42860a.setThrowable(e11);
            return ttsErrorM42860a;
        }
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: b */
    public int mo42835b(C8113u4 c8113u4) {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public <OnlineSynthesizerParams> void mo42834a(OnlineSynthesizerParams onlinesynthesizerparams) {
        C8008e0 c8008e0 = (C8008e0) onlinesynthesizerparams;
        this.f38789b = c8008e0;
        String str = c8008e0.f38741s;
        C8022g0.f38827f = c8008e0.f38740r;
        C8022g0.f38828g = str;
        C8022g0 c8022g0 = C8022g0.b.f38835a;
        c8022g0.getClass();
        if (C8022g0.f38829h) {
            return;
        }
        c8022g0.f38831b.postDelayed(c8022g0.f38832c, 1000L);
        C8022g0.f38829h = true;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42827a(C8113u4 c8113u4) {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -11;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42829a(C8125w4 c8125w4) {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -11;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42828a(C8119v4 c8119v4) {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -11;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42830a(HashMap<String, String> map) {
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -11;
    }

    /* JADX INFO: renamed from: com.baidu.tts.f0$b */
    public class b implements Callable<TtsError>, InterfaceC8144z3 {

        /* JADX INFO: renamed from: a */
        public C8139y4 f38794a;

        /* JADX INFO: renamed from: b */
        public a f38795b;

        /* JADX INFO: renamed from: c */
        public C8138y3 f38796c;

        /* JADX INFO: renamed from: d */
        public C8008e0 f38797d;

        /* JADX INFO: renamed from: e */
        public int f38798e = 1;

        /* JADX INFO: renamed from: f */
        public volatile int f38799f = 0;

        /* JADX INFO: renamed from: g */
        public EnumC8111u2 f38800g = EnumC8111u2.HZ16K;

        /* JADX INFO: renamed from: h */
        public byte[] f38801h = null;

        /* JADX INFO: renamed from: i */
        public boolean f38802i = false;

        /* JADX INFO: renamed from: j */
        public boolean f38803j = false;

        /* JADX INFO: renamed from: k */
        public boolean f38804k = false;

        /* JADX INFO: renamed from: l */
        public int f38805l = 0;

        /* JADX INFO: renamed from: m */
        public volatile boolean f38806m = false;

        /* JADX INFO: renamed from: n */
        public long f38807n = 0;

        /* JADX INFO: renamed from: o */
        public volatile TtsError f38808o = null;

        /* JADX INFO: renamed from: p */
        public Object f38809p = new Object();

        public b(C8139y4 c8139y4) {
            this.f38794a = c8139y4;
            this.f38795b = new a(C8015f0.this, c8139y4.m43063c());
            this.f38796c = new C8138y3(this, this.f38794a.m43063c());
            this.f38797d = (C8008e0) C8015f0.this.f38789b.m42844a();
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:35:0x0121  */
        /* JADX WARN: Code duplicated, block: B:37:0x012e  */
        /* JADX WARN: Code duplicated, block: B:41:0x0145 A[Catch: all -> 0x014b, InterruptedException -> 0x014e, TryCatch #1 {InterruptedException -> 0x014e, blocks: (B:39:0x0141, B:41:0x0145, B:47:0x0156, B:49:0x015a, B:46:0x0151), top: B:80:0x0141, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0151 A[Catch: all -> 0x014b, InterruptedException -> 0x014e, TryCatch #1 {InterruptedException -> 0x014e, blocks: (B:39:0x0141, B:41:0x0145, B:47:0x0156, B:49:0x015a, B:46:0x0151), top: B:80:0x0141, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:53:0x0171  */
        /* JADX WARN: Code duplicated, block: B:55:0x0175  */
        /* JADX WARN: Code duplicated, block: B:56:0x0196  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:60:0x01b5  */
        /* JADX WARN: Code duplicated, block: B:61:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:80:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:55:0x0175, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:56:0x0196, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:60:0x01b5, please report this as an issue */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TtsError call() throws Exception {
            TtsError ttsErrorM42860a;
            TtsError ttsErrorM43055a;
            String str = C8015f0.f38788d;
            LoggerProxy.m42870d(str, "call...");
            this.f38807n = System.currentTimeMillis();
            String str2 = this.f38797d.f38741s;
            if (str2 == null || str2.isEmpty()) {
                str2 = "wss://tts.baidu.com/ws/sdktts";
            }
            this.f38794a.m43059a(TtsStatsUploadBag.KEY_CONNECT_TIMEOUT, Integer.valueOf(this.f38797d.f38736n));
            String strReplaceFirst = str2.replaceFirst("ws", SpeechSynthesizer.REQUEST_PROTOCOL_HTTP);
            a aVar = this.f38795b;
            aVar.f38793c = strReplaceFirst;
            aVar.f38792b = strReplaceFirst;
            this.f38806m = false;
            LoggerProxy.m42870d(str, "clickStart");
            if (this.f38795b.f38792b == null) {
                TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39403t);
                ttsErrorM42860a2.setSN(this.f38795b.f38791a);
                this.f38794a.m43059a(TtsStatsUploadBag.KEY_NET_EXCEPTION, -2);
                return ttsErrorM42860a2;
            }
            C8138y3 c8138y3 = this.f38796c;
            C8008e0 c8008e0 = this.f38797d;
            c8138y3.getClass();
            String str3 = C8138y3.f39467l;
            LoggerProxy.m42870d(str3, "Channel[" + c8138y3.f39473e + "], will open");
            c8138y3.f39475g = c8008e0.f38736n;
            C8047j4 c8047j4 = new C8047j4(c8008e0, c8138y3, c8138y3.f39478j);
            c8138y3.f39470b = c8047j4;
            c8047j4.f38926d = c8138y3.f39473e;
            c8138y3.f39477i = System.currentTimeMillis();
            c8138y3.f39471c.schedule(c8138y3.f39476h, c8008e0.f38736n);
            C8047j4 c8047j5 = c8138y3.f39470b;
            c8047j5.getClass();
            C8084p4 c8084p4M43008a = C8084p4.m43008a();
            WeakReference<C8047j4> weakReference = c8047j5.f38924b;
            synchronized (c8084p4M43008a) {
                synchronized (c8084p4M43008a) {
                    try {
                        if (c8084p4M43008a.f39089a == null) {
                            c8084p4M43008a.f39089a = new C8054k4(weakReference.get().f38925c, c8084p4M43008a);
                        }
                        if (c8084p4M43008a.f39090b.containsKey(c8084p4M43008a.f39089a)) {
                            ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39344L);
                        } else {
                            ttsErrorM42860a = c8084p4M43008a.f39089a.m42969a();
                            if (ttsErrorM42860a == null) {
                                c8084p4M43008a.f39090b.put(c8084p4M43008a.f39089a, weakReference);
                                LoggerProxy.m42870d("WsConnectionService", "has attached.");
                                ttsErrorM42860a = null;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (ttsErrorM42860a != null) {
                    c8138y3.f39476h.cancel();
                    c8138y3.f39471c.cancel();
                }
                LoggerProxy.m42870d(str3, "Channel[" + c8138y3.f39473e + "], open");
                if (ttsErrorM42860a != null) {
                    this.f38794a.m43059a(TtsStatsUploadBag.KEY_NET_EXCEPTION, -3);
                    return ttsErrorM42860a;
                }
                C7998c4.m42861a().m42865a(this.f38795b.f38793c, str2);
                LoggerProxy.m42870d(str, "wait before");
                synchronized (this.f38809p) {
                    try {
                        try {
                            if (this.f38806m) {
                                LoggerProxy.m42870d(str, "first run notify");
                            } else {
                                this.f38809p.wait();
                            }
                            this.f38794a.m43059a(TtsStatsUploadBag.KEY_TTS_PACKAGE_IDX, Integer.valueOf(this.f38798e));
                        } catch (InterruptedException e10) {
                            LoggerProxy.m42870d(C8015f0.f38788d, "because interrupt close");
                            this.f38803j = true;
                            C8138y3 c8138y4 = this.f38796c;
                            if (c8138y4 != null) {
                                if (this.f38804k) {
                                    c8138y4.m43055a(false);
                                } else {
                                    c8138y4.m43055a(true);
                                    ((b) c8138y4.f39469a).m42919b();
                                }
                            }
                            e10.printStackTrace();
                            throw e10;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                LoggerProxy.m42870d(str, "try stop chunk client");
                ttsErrorM43055a = this.f38796c.m43055a(false);
                if (ttsErrorM43055a != null) {
                    LoggerProxy.m42870d(str, "chunk client stopped no error.");
                } else if (this.f38802i) {
                    LoggerProxy.m42870d(str, "Synthesize done, ignore chunk client stopped error " + ttsErrorM43055a.getDetailMessage());
                } else {
                    LoggerProxy.m42870d(str, "chunk client stopped error " + ttsErrorM43055a.getDetailMessage());
                    m42916a(ttsErrorM43055a.getErrorEnum(), ttsErrorM43055a.getThrowable());
                }
                if (this.f38808o != null) {
                    LoggerProxy.m42870d(str, "stop with error " + this.f38808o.getDetailMessage());
                } else {
                    LoggerProxy.m42870d(str, "stop with no error.");
                }
                return this.f38808o;
            }
            if (ttsErrorM42860a != null) {
                c8138y3.f39476h.cancel();
                c8138y3.f39471c.cancel();
            }
            LoggerProxy.m42870d(str3, "Channel[" + c8138y3.f39473e + "], open");
            if (ttsErrorM42860a != null) {
                this.f38794a.m43059a(TtsStatsUploadBag.KEY_NET_EXCEPTION, -3);
                return ttsErrorM42860a;
            }
            C7998c4.m42861a().m42865a(this.f38795b.f38793c, str2);
            LoggerProxy.m42870d(str, "wait before");
            synchronized (this.f38809p) {
                if (this.f38806m) {
                    this.f38809p.wait();
                } else {
                    LoggerProxy.m42870d(str, "first run notify");
                }
                this.f38794a.m43059a(TtsStatsUploadBag.KEY_TTS_PACKAGE_IDX, Integer.valueOf(this.f38798e));
                LoggerProxy.m42870d(str, "try stop chunk client");
                ttsErrorM43055a = this.f38796c.m43055a(false);
                if (ttsErrorM43055a != null) {
                    LoggerProxy.m42870d(str, "chunk client stopped no error.");
                } else if (this.f38802i) {
                    LoggerProxy.m42870d(str, "chunk client stopped error " + ttsErrorM43055a.getDetailMessage());
                    m42916a(ttsErrorM43055a.getErrorEnum(), ttsErrorM43055a.getThrowable());
                } else {
                    LoggerProxy.m42870d(str, "Synthesize done, ignore chunk client stopped error " + ttsErrorM43055a.getDetailMessage());
                }
                if (this.f38808o != null) {
                    LoggerProxy.m42870d(str, "stop with error " + this.f38808o.getDetailMessage());
                } else {
                    LoggerProxy.m42870d(str, "stop with no error.");
                }
                return this.f38808o;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m42919b() {
            LoggerProxy.m42872i(C8015f0.f38788d, "[onFinish]notify");
            this.f38802i = true;
            this.f38804k = false;
            if (this.f38799f == 0) {
                m42916a(EnumC8131x2.f39348N, null);
            }
            m42920c();
        }

        /* JADX INFO: renamed from: c */
        public final void m42920c() {
            synchronized (this.f38809p) {
                LoggerProxy.m42872i(C8015f0.f38788d, "stop tts synthesizer.");
                this.f38806m = true;
                this.f38809p.notifyAll();
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m42915a(TtsError ttsError) {
            if (ttsError == null) {
                return;
            }
            if (this.f38808o == null) {
                LoggerProxy.m42870d(C8015f0.f38788d, "set first tts error.");
                this.f38808o = ttsError;
            } else {
                this.f38808o.log();
                LoggerProxy.m42870d(C8015f0.f38788d, "already has error, only log error.");
                ttsError.log();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m42917a(C8133x4 c8133x4) {
            this.f38799f++;
            if (c8133x4.f39444j != null || c8133x4.f39437c != 0) {
                LoggerProxy.m42872i(C8015f0.f38788d, "[onMessage] message has error, interrupted.");
                m42915a(c8133x4.f39444j);
                m42920c();
                return;
            }
            int i10 = c8133x4.f39439e;
            this.f38798e = i10;
            if (i10 < 0) {
                LoggerProxy.m42872i(C8015f0.f38788d, "count is " + c8133x4.f39439e);
                this.f38804k = true;
            }
            LoggerProxy.m42870d(C8015f0.f38788d, "receive " + c8133x4.f39439e + " package");
            if (Math.abs(this.f38798e) == 1) {
                this.f38794a.m43059a(TtsStatsUploadBag.KEY_FIRST_RESPONSE_TIME, Long.valueOf(System.currentTimeMillis() - this.f38807n));
            }
            if (this.f38798e == 1) {
                this.f38800g = c8133x4.f39445k;
                TtsStatsUpload.getInstance().setOnlineDoneFlag(false);
            } else {
                c8133x4.f39445k = this.f38800g;
            }
            C8139y4 c8139y4 = this.f38794a;
            int i11 = this.f38798e;
            synchronized (c8139y4) {
                JSONObject jSONObject = new JSONObject();
                c8139y4.f39489h = jSONObject;
                try {
                    jSONObject.put(TtsStatsUploadBag.KEY_TTS_PACKAGE_IDX, i11);
                    c8139y4.f39489h.put(TtsStatsUploadBag.KEY_QUERY_END_TIME, System.currentTimeMillis());
                    c8139y4.f39488g.put(c8139y4.f39489h);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
            c8133x4.f39443i = this.f38794a;
            C8015f0 c8015f0 = C8015f0.this;
            if (c8015f0.f38789b.f38730h == EnumC8058l2.f38995c) {
                c8133x4.f39435a = null;
            } else {
                c8133x4.f39446l = c8015f0.f38790c;
            }
            int iM42980a = C8057l1.m42978a().m42980a(c8133x4);
            LoggerProxy.m42870d(C8015f0.f38788d, "Decoder ret : " + iM42980a);
            if (iM42980a == -3) {
                m42916a(EnumC8131x2.f39336H, null);
            } else if (iM42980a == 0) {
                this.f38794a.f39491j = c8133x4.f39440f;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m42916a(EnumC8131x2 enumC8131x2, Throwable th2) {
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(enumC8131x2);
            ttsErrorM42860a.setThrowable(th2);
            ttsErrorM42860a.setSN(this.f38795b.f38791a);
            m42915a(ttsErrorM42860a);
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m42918a(String str, C8139y4 c8139y4, C8008e0 c8008e0) throws C8048j5 {
            long j10;
            double d10;
            String str2 = null;
            if (c8008e0 == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            C8011e3 c8011e3M42903e = C8011e3.m42903e();
            try {
                EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
                jSONObject.put("sn", str);
                c8011e3M42903e.getClass();
                try {
                    str2 = (String) c8011e3M42903e.f38760c.get("ctp");
                } catch (Exception unused) {
                }
                EnumC8088q2 enumC8088q3 = EnumC8088q2.STATE;
                jSONObject.put("ctp", str2);
                String str3 = c8008e0.f38729g;
                if (!StringTool.isEmpty(str3)) {
                    jSONObject.put("pdt", Integer.parseInt(str3));
                }
                String str4 = c8008e0.f38735m;
                if (!StringTool.isEmpty(str4)) {
                    jSONObject.put("key", str4);
                }
                jSONObject.put("multiplex", 1);
                jSONObject.put("tex", c8139y4.f39482a);
                String strM42906d = c8011e3M42903e.m42906d();
                if (strM42906d != null) {
                    jSONObject.put("cuid", strM42906d);
                }
                if (!StringTool.isEmpty(str3)) {
                    String str5 = C8015f0.f38788d;
                    LoggerProxy.m42870d(str5, "before online auth");
                    C8073o.a aVarM42959a = C8042j.m42957a().m42959a(c8008e0);
                    LoggerProxy.m42870d(str5, "after online auth");
                    if (aVarM42959a.mo42965a()) {
                        jSONObject.put("tok", aVarM42959a.f39050b);
                    } else {
                        throw new C8048j5();
                    }
                }
                jSONObject.put("spd", Float.valueOf(c8008e0.f39262a));
                jSONObject.put("pit", Float.valueOf(c8008e0.f39263b));
                jSONObject.put("vol", Float.valueOf(c8008e0.f39264c));
                jSONObject.put("per", Integer.valueOf(c8008e0.f38732j).intValue());
                jSONObject.put("aue", Integer.valueOf(c8008e0.f38730h.f38997a).intValue());
                jSONObject.put("ver", "3.2.7.163009b");
                String str6 = c8008e0.f38731i.f39020a;
                jSONObject.put("rate", StringTool.isEmpty(str6) ? 1 : Integer.parseInt(str6));
                EnumC8058l2 enumC8058l2M42986a = EnumC8058l2.m42986a(c8008e0.f38730h.f38997a);
                if (enumC8058l2M42986a != null) {
                    C8015f0 c8015f0 = C8015f0.this;
                    EnumC8064m2[] enumC8064m2ArrMo42987a = enumC8058l2M42986a.mo42987a();
                    int length = enumC8064m2ArrMo42987a.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            d10 = 0.0d;
                            break;
                        }
                        EnumC8064m2 enumC8064m2 = enumC8064m2ArrMo42987a[i10];
                        if (enumC8064m2.f39020a.equalsIgnoreCase(str6)) {
                            d10 = enumC8064m2.f39021b;
                            break;
                        }
                        i10++;
                    }
                    c8015f0.f38790c = d10;
                }
                if (C8015f0.this.f38790c == 0.0d) {
                    LoggerProxy.m42874w(C8015f0.f38788d, "unsupported rate " + str6);
                }
                EnumC8088q2 enumC8088q4 = EnumC8088q2.STATE;
                jSONObject.put("lan", c8008e0.f39265d);
                try {
                    j10 = Long.parseLong(c8008e0.f39266e);
                } catch (Exception unused2) {
                    j10 = 0;
                }
                jSONObject.put("xml", j10);
                jSONObject.put("mode", 0);
                EnumC8088q2 enumC8088q5 = EnumC8088q2.STATE;
                jSONObject.put("platform", AnalyticsConstants.SDK_TYPE);
                String str7 = c8008e0.f38743u;
                if (str7 != null) {
                    jSONObject.put("audio_ctrl", str7);
                }
                String str8 = c8008e0.f38742t;
                if (str8 != null) {
                    jSONObject.put("text_ctrl", str8);
                }
                String str9 = c8008e0.f38744v;
                if (str9 != null) {
                    jSONObject.put("lip_ctrl", str9);
                }
                String str10 = c8008e0.f38745w;
                if (str10 != null) {
                    jSONObject.put("lip", str10);
                }
                String str11 = c8008e0.f38746x;
                if (str11 != null && !str11.isEmpty()) {
                    jSONObject.put("stat_pam", str11);
                }
                String str12 = c8008e0.f38747y;
                if (str12 != null && !str12.isEmpty()) {
                    jSONObject.put("text_pos", str12);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            byte[] bytes = jSONObject.toString().getBytes(Charset.forName("UTF-8"));
            LoggerProxy.m42870d(C8015f0.f38788d, "request params: ".concat(new String(bytes)));
            return bytes;
        }
    }
}
