package com.baidu.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import com.baidu.tts.jni.EmbeddedSynthesizerEngine;
import com.baidu.tts.tools.ResourceTools;
import com.baidu.tts.tools.StringTool;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.c0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7994c0 extends AbstractC7980a0 {

    /* JADX INFO: renamed from: b */
    public C8095r4 f38553b = null;

    /* JADX INFO: renamed from: c */
    public C8015f0 f38554c;

    /* JADX INFO: renamed from: d */
    public C8001d0 f38555d;

    /* JADX INFO: renamed from: e */
    public C7987b0 f38556e;

    /* JADX INFO: renamed from: f */
    public TtsError f38557f;

    /* JADX INFO: renamed from: g */
    public EnumC8082p2 f38558g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8079p f38559h;

    /* JADX INFO: renamed from: com.baidu.tts.c0$a */
    public class a implements InterfaceC8079p {
        public a() {
        }

        @Override // com.baidu.tts.InterfaceC8079p
        /* JADX INFO: renamed from: a */
        public void mo42853a(C8133x4 c8133x4) {
        }

        @Override // com.baidu.tts.InterfaceC8079p
        public void onError(C8133x4 c8133x4) {
        }

        @Override // com.baidu.tts.InterfaceC8079p
        public void onSynthesizeDataArrived(C8133x4 c8133x4) {
            InterfaceC8079p interfaceC8079p = C7994c0.this.f38502a;
            if (interfaceC8079p != null) {
                interfaceC8079p.onSynthesizeDataArrived(c8133x4);
            }
        }

        @Override // com.baidu.tts.InterfaceC8079p
        public void onSynthesizeFinished(C8133x4 c8133x4) {
            InterfaceC8079p interfaceC8079p = C7994c0.this.f38502a;
            if (interfaceC8079p != null) {
                interfaceC8079p.onSynthesizeFinished(c8133x4);
            }
        }

        @Override // com.baidu.tts.InterfaceC8079p
        public void onSynthesizeStart(C8133x4 c8133x4) {
        }
    }

    public C7994c0(EnumC8082p2 enumC8082p2) {
        this.f38554c = null;
        this.f38555d = null;
        this.f38556e = null;
        this.f38559h = null;
        this.f38558g = enumC8082p2;
        this.f38559h = new a();
        if (enumC8082p2 != EnumC8082p2.OFFLINE) {
            this.f38554c = new C8015f0();
        }
        if (this.f38558g != EnumC8082p2.ONLINE) {
            this.f38555d = new C8001d0();
        }
        if (this.f38558g == EnumC8082p2.MIX) {
            this.f38556e = new C7987b0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0171  */
    /* JADX WARN: Code duplicated, block: B:129:0x0173 A[Catch: Exception -> 0x0135, TryCatch #4 {Exception -> 0x0135, blocks: (B:110:0x012a, B:113:0x0130, B:124:0x014a, B:126:0x0150, B:129:0x0173, B:137:0x0189, B:141:0x0197, B:145:0x01a8, B:151:0x01bd, B:153:0x01d7, B:156:0x01dc, B:158:0x01e0, B:161:0x01e6, B:132:0x017e, B:116:0x0139, B:119:0x013f, B:122:0x0147), top: B:298:0x012a }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0194  */
    /* JADX WARN: Code duplicated, block: B:140:0x0196  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d7 A[Catch: Exception -> 0x0135, TryCatch #4 {Exception -> 0x0135, blocks: (B:110:0x012a, B:113:0x0130, B:124:0x014a, B:126:0x0150, B:129:0x0173, B:137:0x0189, B:141:0x0197, B:145:0x01a8, B:151:0x01bd, B:153:0x01d7, B:156:0x01dc, B:158:0x01e0, B:161:0x01e6, B:132:0x017e, B:116:0x0139, B:119:0x013f, B:122:0x0147), top: B:298:0x012a }] */
    /* JADX WARN: Code duplicated, block: B:165:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:166:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:171:0x0212  */
    /* JADX WARN: Code duplicated, block: B:197:0x024c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0294  */
    /* JADX WARN: Code duplicated, block: B:217:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:219:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:220:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:222:0x02df  */
    /* JADX WARN: Code duplicated, block: B:224:0x0306  */
    /* JADX WARN: Code duplicated, block: B:238:0x0331 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:239:0x0332 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:246:0x0339  */
    /* JADX WARN: Code duplicated, block: B:292:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0236 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x0221 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x035d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0394 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0317 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0390 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0348 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:197:0x024c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:222:0x02df, please report this as an issue */
    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public TtsError mo42832a(C8139y4 c8139y4) throws InterruptedException {
        EnumC8105t2 enumC8105t2;
        boolean z10;
        Long lValueOf;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Long lValueOf2;
        JSONObject jSONObject3;
        Long lValueOf3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        TtsError ttsErrorMo42832a;
        TtsError ttsError;
        Long lValueOf4;
        JSONObject jSONObject6;
        EnumC8131x2 errorEnum;
        String strSubstring;
        boolean z11;
        C8026g4 c8026g4M42927a;
        boolean z12;
        boolean z13;
        boolean z14;
        int iM42928b;
        boolean z15;
        EnumC8105t2 enumC8105t3;
        int iM42928b2;
        boolean z16 = true;
        if (C8057l1.m42978a().m42981b()) {
            return C7997c3.m42859a().m42860a(EnumC8131x2.f39331E0);
        }
        String networkOperatorName = ResourceTools.getNetworkOperatorName(C8011e3.m42903e().m42905c());
        synchronized (c8139y4) {
            JSONObject jSONObject7 = c8139y4.f39487f;
            if (jSONObject7 != null) {
                try {
                    jSONObject7.put(TtsStatsUploadBag.KEY_OPERATOR_NAME, networkOperatorName);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        EnumC8082p2 enumC8082p2 = this.f38558g;
        if (enumC8082p2 == EnumC8082p2.OFFLINE) {
            Long lValueOf5 = Long.valueOf(System.currentTimeMillis());
            synchronized (c8139y4) {
                JSONObject jSONObject8 = c8139y4.f39487f;
                if (jSONObject8 != null) {
                    try {
                        jSONObject8.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf5);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            synchronized (c8139y4) {
                JSONObject jSONObject9 = c8139y4.f39487f;
                if (jSONObject9 != null) {
                    try {
                        jSONObject9.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                }
            }
            TtsError ttsErrorMo42832a2 = this.f38555d.mo42832a(c8139y4);
            Long lValueOf6 = Long.valueOf(System.currentTimeMillis());
            synchronized (c8139y4) {
                JSONObject jSONObject10 = c8139y4.f39487f;
                if (jSONObject10 != null) {
                    try {
                        jSONObject10.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf6);
                    } catch (JSONException e13) {
                        e13.printStackTrace();
                    }
                }
            }
            C8038i2.m42948a().m42953a(this.f38558g, null, ttsErrorMo42832a2, this.f38553b, c8139y4);
            return ttsErrorMo42832a2;
        }
        EnumC8082p2 enumC8082p3 = EnumC8082p2.ONLINE;
        C8095r4 c8095r4 = this.f38553b;
        if (enumC8082p2 == enumC8082p3) {
            c8095r4.m43024b();
            Long lValueOf7 = Long.valueOf(System.currentTimeMillis());
            synchronized (c8139y4) {
                JSONObject jSONObject11 = c8139y4.f39487f;
                if (jSONObject11 != null) {
                    try {
                        jSONObject11.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf7);
                    } catch (JSONException e14) {
                        e14.printStackTrace();
                    }
                }
            }
            synchronized (c8139y4) {
                JSONObject jSONObject12 = c8139y4.f39487f;
                if (jSONObject12 != null) {
                    try {
                        jSONObject12.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                    } catch (JSONException e15) {
                        e15.printStackTrace();
                    }
                }
            }
            TtsError ttsErrorMo42832a3 = this.f38554c.mo42832a(c8139y4);
            Long lValueOf8 = Long.valueOf(System.currentTimeMillis());
            synchronized (c8139y4) {
                JSONObject jSONObject13 = c8139y4.f39487f;
                if (jSONObject13 != null) {
                    try {
                        jSONObject13.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf8);
                    } catch (JSONException e16) {
                        e16.printStackTrace();
                    }
                }
            }
            C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a3, null, this.f38553b, c8139y4);
            return ttsErrorMo42832a3;
        }
        c8095r4.m43024b();
        C7987b0 c7987b0 = this.f38556e;
        c7987b0.getClass();
        TtsError ttsErrorMo42832a4 = null;
        try {
            enumC8105t2 = c7987b0.f38534a.f39216c;
        } catch (Exception unused) {
            enumC8105t2 = null;
        }
        try {
            EnumC8105t2 enumC8105t4 = c7987b0.f38535b;
            if (enumC8105t4 != null) {
                if (enumC8105t2 == null || enumC8105t4.equals(enumC8105t2)) {
                    z11 = false;
                } else {
                    c7987b0.f38535b = enumC8105t2;
                }
                LoggerProxy.m42870d("MixStrategy", "MixOnlineRequestTimeout: " + c7987b0.f38534a.f39214a.f38736n + " isModeChanged: " + z11);
                c8026g4M42927a = C8026g4.m42927a();
                if (c8026g4M42927a.f38849c) {
                    z12 = c8026g4M42927a.m42928b() == 10 || c8026g4M42927a.m42928b() == 11;
                    StringBuilder sb2 = new StringBuilder("detector.isNetworkTypeWifi(): ");
                    if (c8026g4M42927a.m42928b() == 10) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    sb2.append(z13);
                    sb2.append(",detector.isNetworkTypeEther():");
                    if (c8026g4M42927a.m42928b() == 11) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    sb2.append(z14);
                    sb2.append(",detector.isHighSpeedNetwork():");
                    iM42928b = c8026g4M42927a.m42928b();
                    if (iM42928b < 3 || iM42928b == 0) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    sb2.append(z15);
                    sb2.append(" mOldMode: ");
                    sb2.append(c7987b0.f38535b);
                    LoggerProxy.m42870d("MixStrategy", sb2.toString());
                    enumC8105t3 = c7987b0.f38535b;
                    if (enumC8105t3 != EnumC8105t2.DEFAULT || enumC8105t3 == EnumC8105t2.HIGH_SPEED_SYNTHESIZE_WIFI) {
                        if (z12) {
                            z10 = true;
                        }
                    } else if ((enumC8105t3 == EnumC8105t2.HIGH_SPEED_NETWORK || enumC8105t3 == EnumC8105t2.HIGH_SPEED_SYNTHESIZE) && (z12 || (iM42928b2 = c8026g4M42927a.m42928b()) >= 3 || iM42928b2 == 0)) {
                        z10 = true;
                    }
                    LoggerProxy.m42870d("MultiModeSynthesizer", "isuseonline=" + z10);
                    if (!z10) {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                        synchronized (c8139y4) {
                            jSONObject = c8139y4.f39487f;
                            if (jSONObject != null) {
                                try {
                                    jSONObject.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf);
                                } catch (JSONException e17) {
                                    e17.printStackTrace();
                                }
                            }
                        }
                        synchronized (c8139y4) {
                            jSONObject2 = c8139y4.f39487f;
                            if (jSONObject2 != null) {
                                try {
                                    jSONObject2.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                                } catch (JSONException e18) {
                                    e18.printStackTrace();
                                }
                            }
                        }
                        LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> directly to offline synth " + c8139y4.f39482a);
                        TtsError ttsErrorMo42832a5 = this.f38555d.mo42832a(c8139y4);
                        lValueOf2 = Long.valueOf(System.currentTimeMillis());
                        synchronized (c8139y4) {
                            jSONObject3 = c8139y4.f39487f;
                            if (jSONObject3 != null) {
                                try {
                                    jSONObject3.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf2);
                                } catch (JSONException e19) {
                                    e19.printStackTrace();
                                }
                            }
                        }
                        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39357R0);
                        ttsErrorM42860a.setSN("");
                        C8038i2.m42948a().m42953a(this.f38558g, ttsErrorM42860a, ttsErrorMo42832a5, this.f38553b, c8139y4);
                        return ttsErrorMo42832a5;
                    }
                    lValueOf3 = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject4 = c8139y4.f39487f;
                        if (jSONObject4 != null) {
                            try {
                                jSONObject4.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf3);
                            } catch (JSONException e20) {
                                e20.printStackTrace();
                            }
                        }
                    }
                    synchronized (c8139y4) {
                        jSONObject5 = c8139y4.f39487f;
                        if (jSONObject5 != null) {
                            try {
                                jSONObject5.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                            } catch (JSONException e21) {
                                e21.printStackTrace();
                            }
                        }
                    }
                    ttsErrorMo42832a = this.f38554c.mo42832a(c8139y4);
                    if (ttsErrorMo42832a != null) {
                        LoggerProxy.m42870d("MultiModeSynthesizer", "online synthesize tts error=" + ttsErrorMo42832a.getDetailMessage());
                        c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_CODE, Integer.valueOf(ttsErrorMo42832a.getDetailCode()));
                        c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_MESSAGE, ttsErrorMo42832a.getDetailMessage());
                        errorEnum = ttsErrorMo42832a.getErrorEnum();
                        LoggerProxy.m42870d("MultiModeSynthesizer", "ttserror enum=" + errorEnum);
                        if (errorEnum != EnumC8131x2.f39373e || errorEnum == EnumC8131x2.f39399r || errorEnum == EnumC8131x2.f39381i || errorEnum == EnumC8131x2.f39403t || errorEnum == EnumC8131x2.f39405u || errorEnum == EnumC8131x2.f39409w || errorEnum == EnumC8131x2.f39411x || errorEnum == EnumC8131x2.f39407v || errorEnum == EnumC8131x2.f39415z) {
                            if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                            } else {
                                strSubstring = null;
                            }
                            if (strSubstring != null) {
                                LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                            }
                        } else {
                            LoggerProxy.m42871e("MultiModeSynthesizer", "---> errorenum=" + errorEnum);
                        }
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    ttsError = ttsErrorMo42832a4;
                    lValueOf4 = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject6 = c8139y4.f39487f;
                        if (jSONObject6 != null) {
                            try {
                                jSONObject6.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf4);
                            } catch (JSONException e22) {
                                e22.printStackTrace();
                            }
                        }
                    }
                    C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a, ttsError, this.f38553b, c8139y4);
                    if (z16) {
                        return ttsError;
                    }
                    return ttsErrorMo42832a;
                }
                z10 = false;
                LoggerProxy.m42870d("MultiModeSynthesizer", "isuseonline=" + z10);
                if (!z10) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject = c8139y4.f39487f;
                        if (jSONObject != null) {
                            jSONObject.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf);
                        }
                        synchronized (c8139y4) {
                            jSONObject2 = c8139y4.f39487f;
                            if (jSONObject2 != null) {
                                jSONObject2.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                            }
                            LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> directly to offline synth " + c8139y4.f39482a);
                            TtsError ttsErrorMo42832a6 = this.f38555d.mo42832a(c8139y4);
                            lValueOf2 = Long.valueOf(System.currentTimeMillis());
                            synchronized (c8139y4) {
                                jSONObject3 = c8139y4.f39487f;
                                if (jSONObject3 != null) {
                                    jSONObject3.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf2);
                                }
                                TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39357R0);
                                ttsErrorM42860a2.setSN("");
                                C8038i2.m42948a().m42953a(this.f38558g, ttsErrorM42860a2, ttsErrorMo42832a6, this.f38553b, c8139y4);
                                return ttsErrorMo42832a6;
                            }
                        }
                    }
                }
                lValueOf3 = Long.valueOf(System.currentTimeMillis());
                synchronized (c8139y4) {
                    jSONObject4 = c8139y4.f39487f;
                    if (jSONObject4 != null) {
                        jSONObject4.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf3);
                    }
                    synchronized (c8139y4) {
                        jSONObject5 = c8139y4.f39487f;
                        if (jSONObject5 != null) {
                            jSONObject5.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                        }
                        ttsErrorMo42832a = this.f38554c.mo42832a(c8139y4);
                        if (ttsErrorMo42832a != null) {
                            LoggerProxy.m42870d("MultiModeSynthesizer", "online synthesize tts error=" + ttsErrorMo42832a.getDetailMessage());
                            c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_CODE, Integer.valueOf(ttsErrorMo42832a.getDetailCode()));
                            c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_MESSAGE, ttsErrorMo42832a.getDetailMessage());
                            errorEnum = ttsErrorMo42832a.getErrorEnum();
                            LoggerProxy.m42870d("MultiModeSynthesizer", "ttserror enum=" + errorEnum);
                            if (errorEnum != EnumC8131x2.f39373e) {
                                if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                    strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                } else {
                                    strSubstring = null;
                                }
                                if (strSubstring != null) {
                                    LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                    ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                } else {
                                    z16 = false;
                                }
                            } else {
                                if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                    strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                } else {
                                    strSubstring = null;
                                }
                                if (strSubstring != null) {
                                    LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                    ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                } else {
                                    z16 = false;
                                }
                            }
                        } else {
                            z16 = false;
                        }
                        ttsError = ttsErrorMo42832a4;
                        lValueOf4 = Long.valueOf(System.currentTimeMillis());
                        synchronized (c8139y4) {
                            jSONObject6 = c8139y4.f39487f;
                            if (jSONObject6 != null) {
                                jSONObject6.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf4);
                            }
                            C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a, ttsError, this.f38553b, c8139y4);
                            if (z16) {
                                return ttsError;
                            }
                            return ttsErrorMo42832a;
                        }
                    }
                }
            }
            if (enumC8105t2 == null) {
                c7987b0.f38535b = EnumC8105t2.DEFAULT;
            } else {
                c7987b0.f38535b = enumC8105t2;
            }
            z11 = true;
            LoggerProxy.m42870d("MixStrategy", "MixOnlineRequestTimeout: " + c7987b0.f38534a.f39214a.f38736n + " isModeChanged: " + z11);
            c8026g4M42927a = C8026g4.m42927a();
            if (c8026g4M42927a.f38849c) {
                if (c8026g4M42927a.m42928b() == 10) {
                    StringBuilder sb3 = new StringBuilder("detector.isNetworkTypeWifi(): ");
                    if (c8026g4M42927a.m42928b() == 10) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    sb3.append(z13);
                    sb3.append(",detector.isNetworkTypeEther():");
                    if (c8026g4M42927a.m42928b() == 11) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    sb3.append(z14);
                    sb3.append(",detector.isHighSpeedNetwork():");
                    iM42928b = c8026g4M42927a.m42928b();
                    if (iM42928b < 3) {
                        z15 = true;
                    } else {
                        z15 = true;
                    }
                    sb3.append(z15);
                    sb3.append(" mOldMode: ");
                    sb3.append(c7987b0.f38535b);
                    LoggerProxy.m42870d("MixStrategy", sb3.toString());
                    enumC8105t3 = c7987b0.f38535b;
                    if (enumC8105t3 != EnumC8105t2.DEFAULT) {
                        if (z12) {
                            z10 = true;
                        }
                    } else if (z12) {
                        z10 = true;
                    }
                    LoggerProxy.m42870d("MultiModeSynthesizer", "isuseonline=" + z10);
                    if (!z10) {
                        lValueOf = Long.valueOf(System.currentTimeMillis());
                        synchronized (c8139y4) {
                            jSONObject = c8139y4.f39487f;
                            if (jSONObject != null) {
                                jSONObject.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf);
                            }
                            synchronized (c8139y4) {
                                jSONObject2 = c8139y4.f39487f;
                                if (jSONObject2 != null) {
                                    jSONObject2.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                                }
                                LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> directly to offline synth " + c8139y4.f39482a);
                                TtsError ttsErrorMo42832a7 = this.f38555d.mo42832a(c8139y4);
                                lValueOf2 = Long.valueOf(System.currentTimeMillis());
                                synchronized (c8139y4) {
                                    jSONObject3 = c8139y4.f39487f;
                                    if (jSONObject3 != null) {
                                        jSONObject3.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf2);
                                    }
                                    TtsError ttsErrorM42860a3 = C7997c3.m42859a().m42860a(EnumC8131x2.f39357R0);
                                    ttsErrorM42860a3.setSN("");
                                    C8038i2.m42948a().m42953a(this.f38558g, ttsErrorM42860a3, ttsErrorMo42832a7, this.f38553b, c8139y4);
                                    return ttsErrorMo42832a7;
                                }
                            }
                        }
                    }
                    lValueOf3 = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject4 = c8139y4.f39487f;
                        if (jSONObject4 != null) {
                            jSONObject4.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf3);
                        }
                        synchronized (c8139y4) {
                            jSONObject5 = c8139y4.f39487f;
                            if (jSONObject5 != null) {
                                jSONObject5.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                            }
                            ttsErrorMo42832a = this.f38554c.mo42832a(c8139y4);
                            if (ttsErrorMo42832a != null) {
                                LoggerProxy.m42870d("MultiModeSynthesizer", "online synthesize tts error=" + ttsErrorMo42832a.getDetailMessage());
                                c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_CODE, Integer.valueOf(ttsErrorMo42832a.getDetailCode()));
                                c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_MESSAGE, ttsErrorMo42832a.getDetailMessage());
                                errorEnum = ttsErrorMo42832a.getErrorEnum();
                                LoggerProxy.m42870d("MultiModeSynthesizer", "ttserror enum=" + errorEnum);
                                if (errorEnum != EnumC8131x2.f39373e) {
                                    if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                        strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                    } else {
                                        strSubstring = null;
                                    }
                                    if (strSubstring != null) {
                                        LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                        ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                    } else {
                                        z16 = false;
                                    }
                                } else {
                                    if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                        strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                    } else {
                                        strSubstring = null;
                                    }
                                    if (strSubstring != null) {
                                        LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                        ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                    } else {
                                        z16 = false;
                                    }
                                }
                            } else {
                                z16 = false;
                            }
                            ttsError = ttsErrorMo42832a4;
                            lValueOf4 = Long.valueOf(System.currentTimeMillis());
                            synchronized (c8139y4) {
                                jSONObject6 = c8139y4.f39487f;
                                if (jSONObject6 != null) {
                                    jSONObject6.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf4);
                                }
                                C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a, ttsError, this.f38553b, c8139y4);
                                if (z16) {
                                    return ttsError;
                                }
                                return ttsErrorMo42832a;
                            }
                        }
                    }
                }
                StringBuilder sb4 = new StringBuilder("detector.isNetworkTypeWifi(): ");
                if (c8026g4M42927a.m42928b() == 10) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                sb4.append(z13);
                sb4.append(",detector.isNetworkTypeEther():");
                if (c8026g4M42927a.m42928b() == 11) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                sb4.append(z14);
                sb4.append(",detector.isHighSpeedNetwork():");
                iM42928b = c8026g4M42927a.m42928b();
                if (iM42928b < 3) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                sb4.append(z15);
                sb4.append(" mOldMode: ");
                sb4.append(c7987b0.f38535b);
                LoggerProxy.m42870d("MixStrategy", sb4.toString());
                enumC8105t3 = c7987b0.f38535b;
                if (enumC8105t3 != EnumC8105t2.DEFAULT) {
                    if (z12) {
                        z10 = true;
                    }
                } else if (z12) {
                    z10 = true;
                }
                LoggerProxy.m42870d("MultiModeSynthesizer", "isuseonline=" + z10);
                if (!z10) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject = c8139y4.f39487f;
                        if (jSONObject != null) {
                            jSONObject.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf);
                        }
                        synchronized (c8139y4) {
                            jSONObject2 = c8139y4.f39487f;
                            if (jSONObject2 != null) {
                                jSONObject2.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                            }
                            LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> directly to offline synth " + c8139y4.f39482a);
                            TtsError ttsErrorMo42832a8 = this.f38555d.mo42832a(c8139y4);
                            lValueOf2 = Long.valueOf(System.currentTimeMillis());
                            synchronized (c8139y4) {
                                jSONObject3 = c8139y4.f39487f;
                                if (jSONObject3 != null) {
                                    jSONObject3.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf2);
                                }
                                TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39357R0);
                                ttsErrorM42860a4.setSN("");
                                C8038i2.m42948a().m42953a(this.f38558g, ttsErrorM42860a4, ttsErrorMo42832a8, this.f38553b, c8139y4);
                                return ttsErrorMo42832a8;
                            }
                        }
                    }
                }
                lValueOf3 = Long.valueOf(System.currentTimeMillis());
                synchronized (c8139y4) {
                    jSONObject4 = c8139y4.f39487f;
                    if (jSONObject4 != null) {
                        jSONObject4.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf3);
                    }
                    synchronized (c8139y4) {
                        jSONObject5 = c8139y4.f39487f;
                        if (jSONObject5 != null) {
                            jSONObject5.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                        }
                        ttsErrorMo42832a = this.f38554c.mo42832a(c8139y4);
                        if (ttsErrorMo42832a != null) {
                            LoggerProxy.m42870d("MultiModeSynthesizer", "online synthesize tts error=" + ttsErrorMo42832a.getDetailMessage());
                            c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_CODE, Integer.valueOf(ttsErrorMo42832a.getDetailCode()));
                            c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_MESSAGE, ttsErrorMo42832a.getDetailMessage());
                            errorEnum = ttsErrorMo42832a.getErrorEnum();
                            LoggerProxy.m42870d("MultiModeSynthesizer", "ttserror enum=" + errorEnum);
                            if (errorEnum != EnumC8131x2.f39373e) {
                                if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                    strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                } else {
                                    strSubstring = null;
                                }
                                if (strSubstring != null) {
                                    LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                    ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                } else {
                                    z16 = false;
                                }
                            } else {
                                if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                                    strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                                } else {
                                    strSubstring = null;
                                }
                                if (strSubstring != null) {
                                    LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                                    ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                                } else {
                                    z16 = false;
                                }
                            }
                        } else {
                            z16 = false;
                        }
                        ttsError = ttsErrorMo42832a4;
                        lValueOf4 = Long.valueOf(System.currentTimeMillis());
                        synchronized (c8139y4) {
                            jSONObject6 = c8139y4.f39487f;
                            if (jSONObject6 != null) {
                                jSONObject6.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf4);
                            }
                            C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a, ttsError, this.f38553b, c8139y4);
                            if (z16) {
                                return ttsError;
                            }
                            return ttsErrorMo42832a;
                        }
                    }
                }
            }
        } catch (Exception e23) {
            LoggerProxy.m42870d("MixStrategy", e23.toString());
        }
        z10 = false;
        LoggerProxy.m42870d("MultiModeSynthesizer", "isuseonline=" + z10);
        if (!z10) {
            lValueOf = Long.valueOf(System.currentTimeMillis());
            synchronized (c8139y4) {
                jSONObject = c8139y4.f39487f;
                if (jSONObject != null) {
                    jSONObject.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf);
                }
                synchronized (c8139y4) {
                    jSONObject2 = c8139y4.f39487f;
                    if (jSONObject2 != null) {
                        jSONObject2.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 0);
                    }
                    LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> directly to offline synth " + c8139y4.f39482a);
                    TtsError ttsErrorMo42832a9 = this.f38555d.mo42832a(c8139y4);
                    lValueOf2 = Long.valueOf(System.currentTimeMillis());
                    synchronized (c8139y4) {
                        jSONObject3 = c8139y4.f39487f;
                        if (jSONObject3 != null) {
                            jSONObject3.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf2);
                        }
                        TtsError ttsErrorM42860a5 = C7997c3.m42859a().m42860a(EnumC8131x2.f39357R0);
                        ttsErrorM42860a5.setSN("");
                        C8038i2.m42948a().m42953a(this.f38558g, ttsErrorM42860a5, ttsErrorMo42832a9, this.f38553b, c8139y4);
                        return ttsErrorMo42832a9;
                    }
                }
            }
        }
        lValueOf3 = Long.valueOf(System.currentTimeMillis());
        synchronized (c8139y4) {
            jSONObject4 = c8139y4.f39487f;
            if (jSONObject4 != null) {
                jSONObject4.put(TtsStatsUploadBag.KEY_SYN_STIME, lValueOf3);
            }
            synchronized (c8139y4) {
                jSONObject5 = c8139y4.f39487f;
                if (jSONObject5 != null) {
                    jSONObject5.put(TtsStatsUploadBag.KEY_USE_ONLINE, (Object) 1);
                }
                ttsErrorMo42832a = this.f38554c.mo42832a(c8139y4);
                if (ttsErrorMo42832a != null) {
                    LoggerProxy.m42870d("MultiModeSynthesizer", "online synthesize tts error=" + ttsErrorMo42832a.getDetailMessage());
                    c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_CODE, Integer.valueOf(ttsErrorMo42832a.getDetailCode()));
                    c8139y4.m43059a(TtsStatsUploadBag.KEY_ONLINE_MESSAGE, ttsErrorMo42832a.getDetailMessage());
                    errorEnum = ttsErrorMo42832a.getErrorEnum();
                    LoggerProxy.m42870d("MultiModeSynthesizer", "ttserror enum=" + errorEnum);
                    if (errorEnum != EnumC8131x2.f39373e) {
                        if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                            strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                        } else {
                            strSubstring = null;
                        }
                        if (strSubstring != null) {
                            LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                            ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                        } else {
                            z16 = false;
                        }
                    } else {
                        if (c8139y4.f39482a.length() > c8139y4.f39491j) {
                            strSubstring = c8139y4.f39482a.substring(c8139y4.f39491j);
                        } else {
                            strSubstring = null;
                        }
                        if (strSubstring != null) {
                            LoggerProxy.m42870d("MultiModeSynthesizer", "mix_a ---> switch to offline synth " + strSubstring + ", sn=" + ttsErrorMo42832a.getSN());
                            ttsErrorMo42832a4 = this.f38555d.mo42832a(c8139y4);
                        } else {
                            z16 = false;
                        }
                    }
                } else {
                    z16 = false;
                }
                ttsError = ttsErrorMo42832a4;
                lValueOf4 = Long.valueOf(System.currentTimeMillis());
                synchronized (c8139y4) {
                    jSONObject6 = c8139y4.f39487f;
                    if (jSONObject6 != null) {
                        jSONObject6.put(TtsStatsUploadBag.KEY_SYN_ETIME, lValueOf4);
                    }
                    C8038i2.m42948a().m42953a(this.f38558g, ttsErrorMo42832a, ttsError, this.f38553b, c8139y4);
                    if (z16) {
                        return ttsError;
                    }
                    return ttsErrorMo42832a;
                }
            }
        }
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: b */
    public int mo42835b(C8113u4 c8113u4) {
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 == null) {
            return -1;
        }
        return EmbeddedSynthesizerEngine.bdTTSDomainDataInit(ResourceTools.stringToByteArrayAddNull(c8113u4.f39290a), c8001d0.f38639c[0]);
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: b */
    public TtsError mo42836b() {
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 != null) {
            c8001d0.mo42836b();
        }
        C7987b0 c7987b0 = this.f38556e;
        if (c7987b0 != null) {
            c7987b0.f38534a = null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public <AllSynthesizerParams> void mo42834a(AllSynthesizerParams allsynthesizerparams) {
        C8095r4 c8095r4 = (C8095r4) allsynthesizerparams;
        this.f38553b = c8095r4;
        if (this.f38554c != null) {
            C8008e0 c8008e0 = c8095r4.f39214a;
            c8008e0.getClass();
            this.f38554c.mo42834a(c8008e0);
        }
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 != null) {
            c8001d0.f38638b = this.f38553b.f39215b;
        }
        C7987b0 c7987b0 = this.f38556e;
        if (c7987b0 != null) {
            c7987b0.f38534a = this.f38553b;
        }
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public TtsError mo42831a() {
        C8015f0 c8015f0 = this.f38554c;
        if (c8015f0 != null) {
            c8015f0.m42833a(this.f38559h);
            this.f38554c.getClass();
        }
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 != null) {
            c8001d0.m42833a(this.f38559h);
            TtsError ttsErrorMo42831a = this.f38555d.mo42831a();
            this.f38557f = ttsErrorMo42831a;
            if (ttsErrorMo42831a != null && this.f38558g == EnumC8082p2.OFFLINE) {
                return C7997c3.m42859a().m42860a(EnumC8131x2.f39363V);
            }
        }
        C8038i2.m42948a().m42955a(this.f38553b.m43025c(), false, null);
        if (this.f38557f != null) {
            return C7997c3.m42859a().m42860a(EnumC8131x2.f39398q0);
        }
        return null;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42827a(C8113u4 c8113u4) {
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 == null) {
            return -1;
        }
        return EmbeddedSynthesizerEngine.bdTTSDomainDataUninit(c8001d0.f38639c[0]);
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42829a(C8125w4 c8125w4) {
        int i10;
        int iBdTTSReInitData;
        char c10;
        if (this.f38558g == EnumC8082p2.ONLINE) {
            LoggerProxy.m42871e("MultiModeSynthesizer", "current mode not support to use loadModel");
            return -1;
        }
        String str = c8125w4.f39311a;
        String str2 = c8125w4.f39312b;
        String str3 = c8125w4.f39313c;
        String str4 = c8125w4.f39314d;
        int i11 = 0;
        if (this.f38557f == null) {
            C8001d0 c8001d0 = this.f38555d;
            c8001d0.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            boolean zIsEmpty3 = TextUtils.isEmpty(str);
            boolean zIsEmpty4 = TextUtils.isEmpty(str4);
            if (zIsEmpty2 && zIsEmpty3) {
                EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
                i10 = -406;
            } else {
                Context contextM42905c = C8011e3.m42903e().m42905c();
                int iBdTTSReInitData2 = !zIsEmpty3 ? EmbeddedSynthesizerEngine.bdTTSReInitData(contextM42905c, ResourceTools.stringToByteArrayAddNull(str), null, ResourceTools.stringToByteArrayAddNull(c8001d0.f38642f), c8001d0.f38639c[0]) : 0;
                if (!zIsEmpty2) {
                    byte[] bArrStringToByteArrayAddNull = ResourceTools.stringToByteArrayAddNull(str2);
                    byte[] bArrStringToByteArrayAddNull2 = ResourceTools.stringToByteArrayAddNull(str3);
                    byte[] bArrStringToByteArrayAddNull3 = ResourceTools.stringToByteArrayAddNull(c8001d0.f38642f);
                    if (!StringTool.isEmpty(str2)) {
                        c8001d0.m42876a(str2);
                    }
                    long[] jArr = c8001d0.f38639c;
                    if (zIsEmpty) {
                        iBdTTSReInitData = EmbeddedSynthesizerEngine.bdTTSReInitData(contextM42905c, bArrStringToByteArrayAddNull, null, bArrStringToByteArrayAddNull3, jArr[0]);
                    } else {
                        iBdTTSReInitData = EmbeddedSynthesizerEngine.bdTTSReInitData(contextM42905c, bArrStringToByteArrayAddNull2, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull3, jArr[0]);
                    }
                    if (iBdTTSReInitData == 0) {
                        if (StringTool.isEmpty(str2) || c8001d0.f38638b == null) {
                            c10 = 0;
                        } else {
                            c10 = 0;
                            c8001d0.f38638b.m42877a(String.valueOf(EmbeddedSynthesizerEngine.bdTTSGetParam(c8001d0.f38639c[0], 6)));
                        }
                        if (!zIsEmpty4) {
                            try {
                                JSONObject jSONObject = new JSONObject(str4);
                                String strOptString = jSONObject.optString("model_speaker_id");
                                String strOptString2 = jSONObject.optString("model_style_id");
                                LoggerProxy.m42870d("OfflineSynthesizer", "set model_speaker_id: " + strOptString);
                                LoggerProxy.m42870d("OfflineSynthesizer", "set model_style_id: " + strOptString2);
                                try {
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        EmbeddedSynthesizerEngine.bdTTSSetParam(c8001d0.f38639c[c10], 9, Long.parseLong(strOptString));
                                    }
                                    if (!TextUtils.isEmpty(strOptString2)) {
                                        EmbeddedSynthesizerEngine.bdTTSSetParam(c8001d0.f38639c[c10], 10, Long.parseLong(strOptString2));
                                    }
                                } catch (Exception e10) {
                                    LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e10.getMessage());
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    } else {
                        iBdTTSReInitData = iBdTTSReInitData;
                    }
                    i11 = iBdTTSReInitData;
                }
                LoggerProxy.m42870d("OfflineSynthesizer", "load model  textRet: " + iBdTTSReInitData2 + " , speechRet:" + i11);
                i10 = iBdTTSReInitData2 + i11;
            }
            if (i10 == 0) {
                m42854a(str, str2, str3, str4);
            }
            return i10;
        }
        m42854a(str, str2, str3, str4);
        TtsError ttsErrorMo42831a = this.f38555d.mo42831a();
        this.f38557f = ttsErrorMo42831a;
        if (ttsErrorMo42831a != null) {
            return ttsErrorMo42831a.getDetailCode();
        }
        return 0;
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42828a(C8119v4 c8119v4) {
        C8001d0 c8001d0 = this.f38555d;
        if (c8001d0 == null) {
            return -1;
        }
        return c8001d0.mo42828a(c8119v4);
    }

    @Override // com.baidu.tts.AbstractC7980a0
    /* JADX INFO: renamed from: a */
    public int mo42830a(HashMap<String, String> map) {
        String strM42876a;
        int i10;
        if (this.f38558g == EnumC8082p2.ONLINE) {
            LoggerProxy.m42871e("MultiModeSynthesizer", "current mode not support to use loadModel");
            return -1;
        }
        String str = map.get(SpeechSynthesizer.PARAM_TTS_TEXT_MODEL_FILE);
        String str2 = map.get(SpeechSynthesizer.PARAM_TTS_SPEECH_MODEL_FILE);
        String str3 = map.get(SpeechSynthesizer.PARAM_TTS_EXT_SPEECH_MODEL_FILE);
        String str4 = map.get(SpeechSynthesizer.PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR);
        if (this.f38557f == null) {
            C8001d0 c8001d0 = this.f38555d;
            c8001d0.getClass();
            boolean zIsEmpty = TextUtils.isEmpty(str3);
            boolean zIsEmpty2 = TextUtils.isEmpty(str2);
            boolean zIsEmpty3 = TextUtils.isEmpty(str);
            boolean zIsEmpty4 = TextUtils.isEmpty(str4);
            if (zIsEmpty2 && zIsEmpty3) {
                EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
                i10 = -406;
            } else {
                Context contextM42905c = C8011e3.m42903e().m42905c();
                byte[] bArrStringToByteArrayAddNull = ResourceTools.stringToByteArrayAddNull(str);
                byte[] bArrStringToByteArrayAddNull2 = ResourceTools.stringToByteArrayAddNull(str2);
                byte[] bArrStringToByteArrayAddNull3 = ResourceTools.stringToByteArrayAddNull(str3);
                byte[] bArrStringToByteArrayAddNull4 = ResourceTools.stringToByteArrayAddNull(c8001d0.f38642f);
                if (!StringTool.isEmpty(str2)) {
                    strM42876a = c8001d0.m42876a(str2);
                } else {
                    strM42876a = "";
                }
                String str5 = strM42876a;
                if (zIsEmpty3) {
                    bArrStringToByteArrayAddNull = null;
                }
                if (zIsEmpty2) {
                    bArrStringToByteArrayAddNull2 = null;
                }
                int iLoadSuitedEngine = EmbeddedSynthesizerEngine.loadSuitedEngine(contextM42905c, bArrStringToByteArrayAddNull4, bArrStringToByteArrayAddNull, bArrStringToByteArrayAddNull2, zIsEmpty ? null : bArrStringToByteArrayAddNull3, str5, c8001d0.f38639c[0]);
                LoggerProxy.m42870d("OfflineSynthesizer", "loadSuitedModel ret=" + iLoadSuitedEngine);
                if (!zIsEmpty2 && iLoadSuitedEngine == 0) {
                    if (!StringTool.isEmpty(str2) && c8001d0.f38638b != null) {
                        c8001d0.f38638b.m42877a(String.valueOf(EmbeddedSynthesizerEngine.bdTTSGetParam(c8001d0.f38639c[0], 6)));
                    }
                    if (!zIsEmpty4) {
                        try {
                            JSONObject jSONObject = new JSONObject(str4);
                            String strOptString = jSONObject.optString("model_speaker_id");
                            String strOptString2 = jSONObject.optString("model_style_id");
                            LoggerProxy.m42870d("OfflineSynthesizer", "set model_speaker_id: " + strOptString);
                            LoggerProxy.m42870d("OfflineSynthesizer", "set model_style_id: " + strOptString2);
                            try {
                                if (!TextUtils.isEmpty(strOptString)) {
                                    EmbeddedSynthesizerEngine.bdTTSSetParam(c8001d0.f38639c[0], 9, Long.parseLong(strOptString));
                                }
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    EmbeddedSynthesizerEngine.bdTTSSetParam(c8001d0.f38639c[0], 10, Long.parseLong(strOptString2));
                                }
                            } catch (Exception e10) {
                                LoggerProxy.m42870d("OfflineSynthesizer", "parseLong exception = " + e10.getMessage());
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                }
                i10 = iLoadSuitedEngine;
            }
            if (i10 == 0) {
                m42854a(str, str2, str3, str4);
            }
            return i10;
        }
        m42854a(str, str2, str3, str4);
        TtsError ttsErrorMo42831a = this.f38555d.mo42831a();
        this.f38557f = ttsErrorMo42831a;
        if (ttsErrorMo42831a != null) {
            return ttsErrorMo42831a.getDetailCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m42854a(String str, String str2, String str3, String str4) {
        C8001d0.b bVar = this.f38553b.f39215b;
        bVar.f38653j = str;
        bVar.f38655l = str2;
        bVar.f38656m = str3;
        bVar.f38657n = str4;
    }
}
