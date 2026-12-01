package com.baidu.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SynthesizerTool;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.FileUtil;
import com.baidu.tts.tools.ResourceTools;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.baidu.tts.tools.StringTool;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.qix.library.utils.OtaConstant;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.d0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8001d0 extends AbstractC7980a0 {

    /* JADX INFO: renamed from: g */
    public static long f38636g;

    /* JADX INFO: renamed from: h */
    public static HashMap<String, a> f38637h = new HashMap<>();

    /* JADX INFO: renamed from: b */
    public b f38638b;

    /* JADX INFO: renamed from: c */
    public long[] f38639c = new long[1];

    /* JADX INFO: renamed from: d */
    public String f38640d = "";

    /* JADX INFO: renamed from: e */
    public Context f38641e = null;

    /* JADX INFO: renamed from: f */
    public String f38642f = null;

    /* JADX INFO: renamed from: com.baidu.tts.d0$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f38643a;

        /* JADX INFO: renamed from: b */
        public String f38644b;

        /* JADX INFO: renamed from: c */
        public String f38645c;

        /* JADX INFO: renamed from: d */
        public String f38646d;

        /* JADX INFO: renamed from: e */
        public String f38647e;

        /* JADX INFO: renamed from: f */
        public String f38648f;

        /* JADX INFO: renamed from: g */
        public String f38649g;

        public String toString() {
            return "OfflineResource{speaker='" + this.f38643a + "', type='" + this.f38644b + "', textFilePath='" + this.f38645c + "', speechFilePath='" + this.f38646d + "', subganFilePath='" + this.f38647e + "', tacFilePath='" + this.f38648f + "', tacSubganSpeakerAttr='" + this.f38649g + "'}";
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.d0$b */
    public static class b extends C8107t4 {

        /* JADX INFO: renamed from: h */
        public String f38651h;

        /* JADX INFO: renamed from: i */
        public String f38652i;

        /* JADX INFO: renamed from: j */
        public String f38653j;

        /* JADX INFO: renamed from: k */
        public String f38654k;

        /* JADX INFO: renamed from: l */
        public String f38655l;

        /* JADX INFO: renamed from: m */
        public String f38656m;

        /* JADX INFO: renamed from: n */
        public String f38657n;

        /* JADX INFO: renamed from: o */
        public String f38658o;

        /* JADX INFO: renamed from: p */
        public String f38659p;

        /* JADX INFO: renamed from: q */
        public String f38660q;

        /* JADX INFO: renamed from: u */
        public boolean f38664u;

        /* JADX INFO: renamed from: g */
        public String f38650g = "1";

        /* JADX INFO: renamed from: r */
        public String f38661r = "5";

        /* JADX INFO: renamed from: s */
        public String f38662s = "1";

        /* JADX INFO: renamed from: t */
        public String f38663t = "0";

        /* JADX INFO: renamed from: a */
        public int m42877a(String str) {
            if (DataTool.isLong(str)) {
                this.f38650g = str;
                return 0;
            }
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
            return -406;
        }

        /* JADX INFO: renamed from: b */
        public long m42878b() {
            try {
                return Long.parseLong(this.f38663t);
            } catch (Exception e10) {
                LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e10.getMessage());
                return 0L;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.d0$c */
    public class c implements Callable<TtsError>, EmbeddedSynthesizerEngine.OnNewDataListener {

        /* JADX INFO: renamed from: a */
        public C8139y4 f38665a;

        /* JADX INFO: renamed from: h */
        public int f38672h;

        /* JADX INFO: renamed from: b */
        public int f38666b = 0;

        /* JADX INFO: renamed from: c */
        public EnumC8111u2 f38667c = EnumC8111u2.HZ16K;

        /* JADX INFO: renamed from: d */
        public long f38668d = 0;

        /* JADX INFO: renamed from: e */
        public long f38669e = 0;

        /* JADX INFO: renamed from: f */
        public long f38670f = 0;

        /* JADX INFO: renamed from: g */
        public long f38671g = 0;

        /* JADX INFO: renamed from: i */
        public int f38673i = 0;

        public c(C8139y4 c8139y4) {
            this.f38672h = 0;
            Executors.newCachedThreadPool(new ThreadFactoryC7983a3("bdtts-OfflineSynthesizer"));
            this.f38665a = c8139y4;
            this.f38672h = c8139y4.m43060b();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TtsError call() throws Exception {
            long j10;
            long j11;
            byte[] bytes;
            LoggerProxy.m42870d("OfflineSynthesizer", "start offline Synthesizer " + this.f38665a.f39490i);
            C8061m.a aVarM42958a = C8042j.m42957a().m42958a(C8001d0.this.f38638b);
            if (aVarM42958a == null) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39356R);
            }
            if (!aVarM42958a.m42993b()) {
                return aVarM42958a.f39011e;
            }
            String str = C8001d0.this.f38638b.f39264c;
            if (str.matches("\\d+(.\\d+)?")) {
                EmbeddedSynthesizerEngine.bdTTSSetParamFloat(C8001d0.this.f38639c[0], 1, Float.parseFloat(str));
            }
            String str2 = C8001d0.this.f38638b.f39262a;
            if (str2.matches("\\d+(.\\d+)?")) {
                EmbeddedSynthesizerEngine.bdTTSSetParamFloat(C8001d0.this.f38639c[0], 2, Float.parseFloat(str2));
            }
            String str3 = C8001d0.this.f38638b.f39263b;
            if (str3.matches("\\d+(.\\d+)?")) {
                EmbeddedSynthesizerEngine.bdTTSSetParamFloat(C8001d0.this.f38639c[0], 3, Float.parseFloat(str3));
            }
            String str4 = C8001d0.this.f38638b.f38661r;
            if (str4.matches("\\d+(.\\d+)?")) {
                EmbeddedSynthesizerEngine.bdTTSSetParamFloat(C8001d0.this.f38639c[0], 4, Float.parseFloat(str4));
            }
            long j12 = 0;
            LoggerProxy.m42870d("OfflineSynthesizer", "engineResult = " + EmbeddedSynthesizerEngine.bdTTSSetParam(C8001d0.this.f38639c[0], 0, 0L));
            C8001d0 c8001d0 = C8001d0.this;
            long j13 = c8001d0.f38639c[0];
            b bVar = c8001d0.f38638b;
            bVar.getClass();
            try {
                j10 = Long.parseLong(bVar.f38650g);
            } catch (Exception e10) {
                LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e10.getMessage());
                j10 = 0L;
            }
            EmbeddedSynthesizerEngine.bdTTSSetParam(j13, 6, j10);
            long jBdTTSGetParam = EmbeddedSynthesizerEngine.bdTTSGetParam(C8001d0.this.f38639c[0], 6);
            LoggerProxy.m42870d("OfflineSynthesizer", "获取vocoder level " + jBdTTSGetParam);
            C8001d0 c8001d1 = C8001d0.this;
            long j14 = c8001d1.f38639c[0];
            b bVar2 = c8001d1.f38638b;
            bVar2.getClass();
            try {
                j12 = Long.parseLong(bVar2.f39266e);
            } catch (Exception unused) {
            }
            EmbeddedSynthesizerEngine.bdTTSSetParam(j14, 5, j12);
            C8001d0 c8001d2 = C8001d0.this;
            long j15 = c8001d2.f38639c[0];
            b bVar3 = c8001d2.f38638b;
            bVar3.getClass();
            try {
                j11 = Long.parseLong(bVar3.f38662s);
            } catch (Exception e11) {
                LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e11.getMessage());
                j11 = 0;
            }
            EmbeddedSynthesizerEngine.bdTTSSetParam(j15, 7, j11);
            C8001d0 c8001d3 = C8001d0.this;
            EmbeddedSynthesizerEngine.bdTTSSetParam(c8001d3.f38639c[0], 20, c8001d3.f38638b.m42878b());
            LoggerProxy.m42870d("OfflineSynthesizer", "获取vocoder level " + jBdTTSGetParam + " enalbeWm " + C8001d0.this.f38638b.m42878b());
            EmbeddedSynthesizerEngine.setOnNewDataListener(this);
            this.f38665a.f39483b = "gbk";
            long jBdTTSGetParam2 = EmbeddedSynthesizerEngine.bdTTSGetParam(C8001d0.this.f38639c[0], 8);
            if (jBdTTSGetParam2 == 24000) {
                this.f38667c = EnumC8111u2.HZ24K;
                if (C8109u0.f39280d) {
                    C8109u0.m43043a((int) jBdTTSGetParam2);
                }
            } else if (jBdTTSGetParam2 == OtaConstant.SCAN_TIMEOUT) {
                this.f38667c = EnumC8111u2.HZ16K;
                if (C8109u0.f39280d) {
                    C8109u0.m43043a((int) jBdTTSGetParam2);
                }
            }
            LoggerProxy.m42870d("OfflineSynthesizer", " sampleRate:" + jBdTTSGetParam2 + " sampleRateEnum:" + this.f38667c.f39288a + " enableAec:" + C8109u0.f39280d);
            C8139y4 c8139y4 = this.f38665a;
            c8139y4.getClass();
            try {
                bytes = c8139y4.f39482a.substring(c8139y4.f39491j).getBytes(c8139y4.f39483b);
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
                bytes = null;
            }
            LoggerProxy.m42870d("OfflineSynthesizer", "before bdttssynthesis");
            this.f38670f = System.currentTimeMillis();
            int iBdTTSSynthesis = EmbeddedSynthesizerEngine.bdTTSSynthesis(C8001d0.this.f38639c[0], bytes, bytes.length);
            LoggerProxy.m42870d("OfflineSynthesizer", "get last empty synthesizer audio " + this.f38665a.f39490i + ", progress " + this.f38673i);
            this.f38666b = 0 - (this.f38666b + 1);
            C8133x4 c8133x4M43048a = C8133x4.m43048a(this.f38665a);
            c8133x4M43048a.f39436b = 1;
            c8133x4M43048a.f39442h = EnumC8052k2.PCM;
            c8133x4M43048a.f39441g = new byte[0];
            c8133x4M43048a.f39440f = this.f38673i;
            c8133x4M43048a.f39445k = this.f38667c;
            int i10 = this.f38666b;
            c8133x4M43048a.f39438d = this.f38665a.f39490i;
            c8133x4M43048a.f39439e = i10;
            c8133x4M43048a.f39437c = iBdTTSSynthesis;
            C8057l1.m42978a().m42980a(c8133x4M43048a);
            LoggerProxy.m42870d("OfflineSynthesizer", "after bdttssynthesis result = " + iBdTTSSynthesis + ", sn=" + this.f38665a.f39490i);
            try {
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_SPEAKER, new JSONObject(C8001d0.this.f38640d).optString(TtsStatsUploadBag.KEY_SPEAKER, "null"));
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_AUDIO_DURATION, Long.valueOf(this.f38668d));
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_ENGINE_VERSION, SynthesizerTool.getEngineVersion() + "");
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_APP_ID, C8001d0.this.f38638b.f38659p);
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_OFFLINE_CODE, Integer.valueOf(iBdTTSSynthesis));
                this.f38665a.m43062b(TtsStatsUploadBag.KEY_FIRST_RESPONSE_TIME, Long.valueOf(this.f38669e));
            } catch (Throwable th2) {
                LoggerProxy.m42870d("OfflineSynthesizer", "offline mtj exception! e=" + th2.getMessage());
                th2.printStackTrace();
            }
            C8001d0 c8001d4 = C8001d0.this;
            if (iBdTTSSynthesis == 0) {
                SharedPreferencesUtils.putLong(C8001d0.this.f38641e, "Success_Count", SharedPreferencesUtils.getLong(c8001d4.f38641e, "Success_Count", 0L) + 1);
                return null;
            }
            SharedPreferencesUtils.putLong(C8001d0.this.f38641e, "Fail_Count", SharedPreferencesUtils.getLong(c8001d4.f38641e, "Fail_Count", 0L) + 1);
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39366Y);
            ttsErrorM42860a.setCode(iBdTTSSynthesis);
            ttsErrorM42860a.setMessage(null);
            ttsErrorM42860a.setThrowable(null);
            return ttsErrorM42860a;
        }

        @Override // com.baidu.tts.jni.EmbeddedSynthesizerEngine.OnNewDataListener
        public int onNewData(byte[] bArr, int i10) {
            this.f38673i = i10 + this.f38672h;
            LoggerProxy.m42870d("OfflineSynthesizer", "get synthesizer audio " + this.f38665a.f39490i + ", progress " + this.f38673i);
            this.f38666b = this.f38666b + 1;
            C8133x4 c8133x4M43048a = C8133x4.m43048a(this.f38665a);
            c8133x4M43048a.f39436b = 1;
            c8133x4M43048a.f39442h = EnumC8052k2.PCM;
            c8133x4M43048a.f39441g = bArr;
            c8133x4M43048a.f39440f = this.f38673i;
            c8133x4M43048a.f39445k = this.f38667c;
            int i11 = this.f38666b;
            c8133x4M43048a.f39438d = this.f38665a.f39490i;
            c8133x4M43048a.f39439e = i11;
            if (C8057l1.m42978a().m42980a(c8133x4M43048a) == -2) {
                LoggerProxy.m42870d("OfflineSynthesizer", "offline engine putdata interrupted!");
                return -1;
            }
            if (this.f38666b == 1) {
                this.f38669e = System.currentTimeMillis() - this.f38670f;
            }
            this.f38671g += (long) bArr.length;
            if (bArr.length == 0) {
                System.currentTimeMillis();
                this.f38668d = (this.f38671g * 8000) / ((long) (this.f38667c.f39288a * 16));
            }
            if (!Thread.currentThread().isInterrupted()) {
                return 0;
            }
            LoggerProxy.m42870d("OfflineSynthesizer", "interrupted to interrupt syn");
            return -1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0353  */
    /* JADX WARN: Code duplicated, block: B:104:0x0357  */
    /* JADX WARN: Code duplicated, block: B:106:0x036e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0372  */
    /* JADX WARN: Code duplicated, block: B:109:0x0388  */
    /* JADX WARN: Code duplicated, block: B:110:0x039e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x039f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x023e  */
    /* JADX WARN: Code duplicated, block: B:73:0x028d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0294  */
    /* JADX WARN: Code duplicated, block: B:78:0x029b  */
    /* JADX WARN: Code duplicated, block: B:79:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:94:0x0319 A[Catch: Exception -> 0x0327, TryCatch #2 {Exception -> 0x0327, blocks: (B:92:0x0313, B:94:0x0319, B:97:0x0329, B:99:0x032f), top: B:119:0x0313 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x032f A[Catch: Exception -> 0x0327, TRY_LEAVE, TryCatch #2 {Exception -> 0x0327, blocks: (B:92:0x0313, B:94:0x0319, B:97:0x0329, B:99:0x032f), top: B:119:0x0313 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x023e, please report this as an issue */
    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public TtsError mo42831a() {
        char c10;
        TtsError ttsErrorM42860a;
        String str;
        String str2;
        boolean zIsEmpty;
        byte[] bArrStringToByteArrayAddNull;
        byte[] bArrStringToByteArrayAddNull2;
        byte[] bArrStringToByteArrayAddNull3;
        byte[] bArrStringToByteArrayAddNull4;
        String strM42876a;
        String str3;
        Context context;
        int iBdTTSEngineInit;
        TtsError ttsErrorM42860a2;
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        if (this.f38638b == null) {
            this.f38638b = new b();
        }
        C8061m.a aVarM42958a = C8042j.m42957a().m42958a(this.f38638b);
        if (!aVarM42958a.m42993b()) {
            return aVarM42958a.f39011e;
        }
        String str4 = this.f38638b.f38651h;
        if (!TextUtils.isEmpty(str4)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(FileUtil.getOfflineResource(str4)).optJSONArray("speaker_info");
                if (jSONArrayOptJSONArray == null) {
                    LoggerProxy.m42871e("OfflineSynthesizer", "speakerInfo not right");
                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                    c10 = 0;
                } else {
                    int i10 = 0;
                    while (true) {
                        if (i10 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i10);
                            a aVar = new a();
                            String strOptString3 = jSONObject2.optString(TtsStatsUploadBag.KEY_SPEAKER);
                            if (!TextUtils.isEmpty(strOptString3)) {
                                aVar.f38643a = strOptString3;
                                String strOptString4 = jSONObject2.optString("text_file");
                                if (TextUtils.isEmpty(strOptString4)) {
                                    c10 = 0;
                                    LoggerProxy.m42871e("OfflineSynthesizer", "textFile is empty");
                                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                    break;
                                }
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(str4);
                                c10 = 0;
                                try {
                                    String str5 = File.separator;
                                    sb2.append(str5);
                                    sb2.append(strOptString4);
                                    aVar.f38645c = sb2.toString();
                                    String strOptString5 = jSONObject2.optString("type");
                                    aVar.f38644b = strOptString5;
                                    if (TextUtils.equals(strOptString5, "normal")) {
                                        String strOptString6 = jSONObject2.optString("speech_file");
                                        if (TextUtils.isEmpty(strOptString6)) {
                                            LoggerProxy.m42871e("OfflineSynthesizer", "speechFile is empty");
                                            ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                            break;
                                        }
                                        aVar.f38646d = str4 + str5 + strOptString6;
                                        f38637h.put(strOptString3, aVar);
                                        i10++;
                                    } else {
                                        if (TextUtils.equals(strOptString5, "tacotron")) {
                                            String strOptString7 = jSONObject2.optString("speaker_id");
                                            String strOptString8 = jSONObject2.optString("style_id");
                                            if (!TextUtils.isEmpty(strOptString7) && !TextUtils.isEmpty(strOptString8)) {
                                                JSONObject jSONObject3 = new JSONObject();
                                                try {
                                                    jSONObject3.put("model_speaker_id", strOptString7);
                                                    jSONObject3.put("model_style_id", strOptString8);
                                                    aVar.f38649g = jSONObject3.toString();
                                                } catch (JSONException e10) {
                                                    e10.printStackTrace();
                                                }
                                                String strOptString9 = jSONObject2.optString("tac_file");
                                                if (!TextUtils.isEmpty(strOptString9)) {
                                                    StringBuilder sb3 = new StringBuilder();
                                                    sb3.append(str4);
                                                    String str6 = File.separator;
                                                    sb3.append(str6);
                                                    sb3.append(strOptString9);
                                                    aVar.f38648f = sb3.toString();
                                                    String strOptString10 = jSONObject2.optString("subgan_file");
                                                    if (TextUtils.isEmpty(strOptString10)) {
                                                        LoggerProxy.m42871e("OfflineSynthesizer", "subganFile is empty");
                                                        ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                                        break;
                                                    }
                                                    aVar.f38647e = str4 + str6 + strOptString10;
                                                } else {
                                                    LoggerProxy.m42871e("OfflineSynthesizer", "tacFile is empty");
                                                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                                    break;
                                                }
                                            } else {
                                                LoggerProxy.m42871e("OfflineSynthesizer", "speakerId or styleId is empty");
                                                ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                                break;
                                            }
                                        } else {
                                            LoggerProxy.m42871e("OfflineSynthesizer", "wrong type in speakerInfo");
                                        }
                                        f38637h.put(strOptString3, aVar);
                                        i10++;
                                    }
                                } catch (JSONException e11) {
                                    e = e11;
                                    e.printStackTrace();
                                    LoggerProxy.m42871e("OfflineSynthesizer", "offline resource is invalid");
                                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                                }
                                if (ttsErrorM42860a != null) {
                                    return ttsErrorM42860a;
                                }
                                b bVar = this.f38638b;
                                String str7 = bVar.f38653j;
                                str = bVar.f38655l;
                                String str8 = bVar.f38656m;
                                str2 = bVar.f38657n;
                                this.f38642f = bVar.f38654k;
                                zIsEmpty = TextUtils.isEmpty(str8);
                                bArrStringToByteArrayAddNull = ResourceTools.stringToByteArrayAddNull(str7);
                                bArrStringToByteArrayAddNull2 = ResourceTools.stringToByteArrayAddNull(str);
                                bArrStringToByteArrayAddNull3 = ResourceTools.stringToByteArrayAddNull(str8);
                                bArrStringToByteArrayAddNull4 = ResourceTools.stringToByteArrayAddNull(this.f38642f);
                                LoggerProxy.m42870d("OfflineSynthesizer", "convertDatPath:" + this.f38642f + InternalFrame.f41882ID + bArrStringToByteArrayAddNull4);
                                this.f38641e = C8011e3.m42903e().m42905c();
                                if (StringTool.isEmpty(str)) {
                                    strM42876a = "";
                                } else {
                                    strM42876a = m42876a(str);
                                }
                                str3 = strM42876a;
                                context = this.f38641e;
                                if (zIsEmpty) {
                                    iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull2, null, bArrStringToByteArrayAddNull4, str3, this.f38639c);
                                } else {
                                    iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull3, bArrStringToByteArrayAddNull2, bArrStringToByteArrayAddNull4, str3, this.f38639c);
                                }
                                f38636g = this.f38639c[c10];
                                LoggerProxy.m42870d("OfflineSynthesizer", "engine init ret = " + iBdTTSEngineInit);
                                if (iBdTTSEngineInit != 0) {
                                    if (iBdTTSEngineInit == 12) {
                                        ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39378g0);
                                        ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                                        ttsErrorM42860a2.setMessage("offline resources version error");
                                        ttsErrorM42860a2.setThrowable(null);
                                    } else if (iBdTTSEngineInit == 13) {
                                        ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39380h0);
                                        ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                                        ttsErrorM42860a2.setMessage("offline resources authorize failed");
                                        ttsErrorM42860a2.setThrowable(null);
                                    } else {
                                        ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39363V);
                                        ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                                        ttsErrorM42860a2.setMessage("bdTTSEngineInit result not 0");
                                        ttsErrorM42860a2.setThrowable(null);
                                    }
                                    return ttsErrorM42860a2;
                                }
                                if (TextUtils.isEmpty(str2)) {
                                    return null;
                                }
                                try {
                                    jSONObject = new JSONObject(str2);
                                } catch (JSONException e12) {
                                    e12.printStackTrace();
                                    jSONObject = null;
                                }
                                if (jSONObject != null) {
                                    strOptString2 = jSONObject.optString("model_speaker_id");
                                    strOptString = jSONObject.optString("model_style_id");
                                } else {
                                    strOptString = null;
                                    strOptString2 = null;
                                }
                                LoggerProxy.m42870d("OfflineSynthesizer", "set model_speaker_id initial: " + strOptString2);
                                LoggerProxy.m42870d("OfflineSynthesizer", "set model_style_id initial: " + strOptString);
                                try {
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 9, Long.parseLong(strOptString2));
                                    }
                                    if (TextUtils.isEmpty(strOptString)) {
                                        return null;
                                    }
                                    EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 10, Long.parseLong(strOptString));
                                    return null;
                                } catch (Exception e13) {
                                    LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e13.getMessage());
                                    return null;
                                }
                            }
                            c10 = 0;
                            LoggerProxy.m42871e("OfflineSynthesizer", "speaker cannot be empty if offline resource exists");
                            ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39384j0);
                            break;
                        }
                        c10 = 0;
                        String str9 = this.f38638b.f38652i;
                        a aVar2 = f38637h.get(str9);
                        if (aVar2 != null) {
                            this.f38638b.f38653j = aVar2.f38645c;
                            String str10 = aVar2.f38644b;
                            if (!TextUtils.equals(str10, "normal")) {
                                if (!TextUtils.equals(str10, "tacotron")) {
                                    LoggerProxy.m42871e("OfflineSynthesizer", "speaker type not exists in offline resource");
                                    ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39386k0);
                                    break;
                                }
                                b bVar2 = this.f38638b;
                                bVar2.f38655l = aVar2.f38647e;
                                bVar2.f38656m = aVar2.f38648f;
                                bVar2.f38657n = aVar2.f38649g;
                            } else {
                                this.f38638b.f38655l = aVar2.f38646d;
                            }
                        } else {
                            LoggerProxy.m42870d("OfflineSynthesizer", "speaker(" + str9 + ") not exists in offline resource ，try to use speech and text data file");
                        }
                    }
                }
            } catch (JSONException e14) {
                e = e14;
                c10 = 0;
            }
            if (ttsErrorM42860a != null) {
                return ttsErrorM42860a;
            }
            b bVar3 = this.f38638b;
            String str11 = bVar3.f38653j;
            str = bVar3.f38655l;
            String str12 = bVar3.f38656m;
            str2 = bVar3.f38657n;
            this.f38642f = bVar3.f38654k;
            zIsEmpty = TextUtils.isEmpty(str12);
            bArrStringToByteArrayAddNull = ResourceTools.stringToByteArrayAddNull(str11);
            bArrStringToByteArrayAddNull2 = ResourceTools.stringToByteArrayAddNull(str);
            bArrStringToByteArrayAddNull3 = ResourceTools.stringToByteArrayAddNull(str12);
            bArrStringToByteArrayAddNull4 = ResourceTools.stringToByteArrayAddNull(this.f38642f);
            LoggerProxy.m42870d("OfflineSynthesizer", "convertDatPath:" + this.f38642f + InternalFrame.f41882ID + bArrStringToByteArrayAddNull4);
            this.f38641e = C8011e3.m42903e().m42905c();
            if (StringTool.isEmpty(str)) {
                strM42876a = m42876a(str);
            } else {
                strM42876a = "";
            }
            str3 = strM42876a;
            context = this.f38641e;
            if (zIsEmpty) {
                iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull2, null, bArrStringToByteArrayAddNull4, str3, this.f38639c);
            } else {
                iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull3, bArrStringToByteArrayAddNull2, bArrStringToByteArrayAddNull4, str3, this.f38639c);
            }
            f38636g = this.f38639c[c10];
            LoggerProxy.m42870d("OfflineSynthesizer", "engine init ret = " + iBdTTSEngineInit);
            if (iBdTTSEngineInit != 0) {
                if (iBdTTSEngineInit == 12) {
                    ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39378g0);
                    ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                    ttsErrorM42860a2.setMessage("offline resources version error");
                    ttsErrorM42860a2.setThrowable(null);
                } else if (iBdTTSEngineInit == 13) {
                    ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39380h0);
                    ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                    ttsErrorM42860a2.setMessage("offline resources authorize failed");
                    ttsErrorM42860a2.setThrowable(null);
                } else {
                    ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39363V);
                    ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                    ttsErrorM42860a2.setMessage("bdTTSEngineInit result not 0");
                    ttsErrorM42860a2.setThrowable(null);
                }
                return ttsErrorM42860a2;
            }
            if (TextUtils.isEmpty(str2)) {
                return null;
            }
            jSONObject = new JSONObject(str2);
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("model_speaker_id");
                strOptString = jSONObject.optString("model_style_id");
            } else {
                strOptString = null;
                strOptString2 = null;
            }
            LoggerProxy.m42870d("OfflineSynthesizer", "set model_speaker_id initial: " + strOptString2);
            LoggerProxy.m42870d("OfflineSynthesizer", "set model_style_id initial: " + strOptString);
            if (!TextUtils.isEmpty(strOptString2)) {
                EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 9, Long.parseLong(strOptString2));
            }
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 10, Long.parseLong(strOptString));
            return null;
        }
        c10 = 0;
        ttsErrorM42860a = null;
        if (ttsErrorM42860a != null) {
            return ttsErrorM42860a;
        }
        b bVar4 = this.f38638b;
        String str13 = bVar4.f38653j;
        str = bVar4.f38655l;
        String str14 = bVar4.f38656m;
        str2 = bVar4.f38657n;
        this.f38642f = bVar4.f38654k;
        zIsEmpty = TextUtils.isEmpty(str14);
        bArrStringToByteArrayAddNull = ResourceTools.stringToByteArrayAddNull(str13);
        bArrStringToByteArrayAddNull2 = ResourceTools.stringToByteArrayAddNull(str);
        bArrStringToByteArrayAddNull3 = ResourceTools.stringToByteArrayAddNull(str14);
        bArrStringToByteArrayAddNull4 = ResourceTools.stringToByteArrayAddNull(this.f38642f);
        LoggerProxy.m42870d("OfflineSynthesizer", "convertDatPath:" + this.f38642f + InternalFrame.f41882ID + bArrStringToByteArrayAddNull4);
        this.f38641e = C8011e3.m42903e().m42905c();
        if (StringTool.isEmpty(str)) {
            strM42876a = m42876a(str);
        } else {
            strM42876a = "";
        }
        str3 = strM42876a;
        context = this.f38641e;
        if (zIsEmpty) {
            iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull2, null, bArrStringToByteArrayAddNull4, str3, this.f38639c);
        } else {
            iBdTTSEngineInit = EmbeddedSynthesizerEngine.bdTTSEngineInit(context, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull3, bArrStringToByteArrayAddNull2, bArrStringToByteArrayAddNull4, str3, this.f38639c);
        }
        f38636g = this.f38639c[c10];
        LoggerProxy.m42870d("OfflineSynthesizer", "engine init ret = " + iBdTTSEngineInit);
        if (iBdTTSEngineInit != 0) {
            if (iBdTTSEngineInit == 12) {
                ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39378g0);
                ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                ttsErrorM42860a2.setMessage("offline resources version error");
                ttsErrorM42860a2.setThrowable(null);
            } else if (iBdTTSEngineInit == 13) {
                ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39380h0);
                ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                ttsErrorM42860a2.setMessage("offline resources authorize failed");
                ttsErrorM42860a2.setThrowable(null);
            } else {
                ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39363V);
                ttsErrorM42860a2.setCode(iBdTTSEngineInit);
                ttsErrorM42860a2.setMessage("bdTTSEngineInit result not 0");
                ttsErrorM42860a2.setThrowable(null);
            }
            return ttsErrorM42860a2;
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        jSONObject = new JSONObject(str2);
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("model_speaker_id");
            strOptString = jSONObject.optString("model_style_id");
        } else {
            strOptString = null;
            strOptString2 = null;
        }
        LoggerProxy.m42870d("OfflineSynthesizer", "set model_speaker_id initial: " + strOptString2);
        LoggerProxy.m42870d("OfflineSynthesizer", "set model_style_id initial: " + strOptString);
        if (!TextUtils.isEmpty(strOptString2)) {
            EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 9, Long.parseLong(strOptString2));
        }
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        EmbeddedSynthesizerEngine.bdTTSSetParam(this.f38639c[c10], 10, Long.parseLong(strOptString));
        return null;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: b */
    public int mo42835b(C8113u4 c8113u4) {
        return EmbeddedSynthesizerEngine.bdTTSDomainDataInit(ResourceTools.stringToByteArrayAddNull(c8113u4.f39290a), this.f38639c[0]);
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: b */
    public TtsError mo42836b() {
        EmbeddedSynthesizerEngine.bdTTSEngineUninit(this.f38639c[0]);
        f38636g = 0L;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public <OfflineSynthesizerParams> void mo42834a(OfflineSynthesizerParams offlinesynthesizerparams) {
        this.f38638b = (b) offlinesynthesizerparams;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42828a(C8119v4 c8119v4) {
        String str = c8119v4.f39303b;
        String str2 = c8119v4.f39302a;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (!TextUtils.isEmpty(str2) && !zIsEmpty) {
            int iLoadEnglishEngine = EmbeddedSynthesizerEngine.loadEnglishEngine(ResourceTools.stringToByteArrayAddNull(str2), ResourceTools.stringToByteArrayAddNull(str), this.f38639c[0]);
            LoggerProxy.m42870d("OfflineSynthesizer", "loadEnglishModel ret=" + iLoadEnglishEngine);
            return iLoadEnglishEngine;
        }
        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
        return -406;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public TtsError mo42832a(C8139y4 c8139y4) throws InterruptedException {
        int iIndexOf = c8139y4.f39482a.indexOf("<");
        if (iIndexOf > -1) {
            String strSubstring = c8139y4.f39482a.substring(iIndexOf + 1, c8139y4.f39482a.indexOf(">"));
            int iIndexOf2 = c8139y4.f39482a.indexOf("<" + strSubstring + ">");
            int iIndexOf3 = c8139y4.f39482a.indexOf("</" + strSubstring + ">");
            if (this.f38638b.f38664u && iIndexOf3 > iIndexOf2 && !TextUtils.isEmpty(strSubstring)) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39382i0);
            }
        }
        try {
            if (C8057l1.m42978a().m42981b()) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39331E0);
            }
            c cVar = new c(c8139y4);
            int i10 = c8139y4.f39491j;
            TtsError ttsErrorCall = cVar.call();
            c8139y4.m43062b(TtsStatsUploadBag.KEY_SYN_TEXT, c8139y4.f39482a.substring(i10));
            return ttsErrorCall;
        } catch (InterruptedException e10) {
            LoggerProxy.m42870d("OfflineSynthesizer", "offline syn call interrupted!");
            throw e10;
        } catch (Exception e11) {
            LoggerProxy.m42870d("OfflineSynthesizer", "offline syn call exception! e=" + e11.getMessage());
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39365X);
            ttsErrorM42860a.setThrowable(e11);
            return ttsErrorM42860a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m42876a(String str) {
        this.f38640d = EmbeddedSynthesizerEngine.bdTTSGetDatParam(str);
        LoggerProxy.m42870d("OfflineSynthesizer", "before bdTTSEngineInit SpeechInfo: " + this.f38640d);
        SharedPreferencesUtils.putString(this.f38641e, "offline_speechDatInfo", this.f38640d);
        try {
            return new JSONObject(this.f38640d).optString("authorize");
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42827a(C8113u4 c8113u4) {
        return EmbeddedSynthesizerEngine.bdTTSDomainDataUninit(this.f38639c[0]);
    }
}
