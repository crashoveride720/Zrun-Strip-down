package com.baidu.mshield.p102x0.p103c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p089a.C4127b;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.c.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4175c extends C4174b {

    /* JADX INFO: renamed from: a */
    public static String f20769a;

    /* JADX INFO: renamed from: b */
    public static String f20770b;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.c.c$a */
    public static class a extends TimerTask {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ JSONObject f20771a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f20772b;

        public a(JSONObject jSONObject, Context context) {
            this.f20771a = jSONObject;
            this.f20772b = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            String str;
            JSONObject jSONObject;
            String str2;
            int i10;
            String str3;
            boolean z10;
            String str4 = "4";
            try {
                int iOptInt = this.f20771a.optInt("1", 0);
                String strOptString = this.f20771a.optString("4", "");
                int iOptInt2 = this.f20771a.has("7") ? this.f20771a.optJSONObject("7").optInt("1", 1) : 0;
                String strValueOf = String.valueOf(System.currentTimeMillis());
                C4134a.m17967b("detect app encryptStr====" + C4175c.f20770b);
                String strM43102b = C8158a.m43102b(C4175c.f20770b);
                C4134a.m17967b("detect app decryptStr====" + strM43102b);
                JSONObject jSONObject2 = !TextUtils.isEmpty(strM43102b) ? new JSONObject(strM43102b) : new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str5 = "0";
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Iterator<String> it = itKeys;
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
                        JSONObject jSONObject4 = jSONObject2;
                        String strOptString2 = jSONObjectOptJSONObject.optString("p");
                        String str6 = strOptString;
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("f");
                        JSONObject jSONObject5 = new JSONObject();
                        String str7 = strValueOf;
                        PackageInfo packageInfoM18243b = C4174b.m18243b(this.f20772b, strOptString2);
                        if (packageInfoM18243b != null) {
                            jSONObject = jSONObject3;
                            if (iOptInt == 1) {
                                jSONObject5.put(str5, C4146e.m18015a(new File(packageInfoM18243b.applicationInfo.sourceDir)));
                            }
                            jSONObject5.put("1", "1");
                            if (C4174b.m18244c(this.f20772b, strOptString2)) {
                                jSONObject5.put(str4, "1");
                            } else {
                                jSONObject5.put(str4, str5);
                            }
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject6 = new JSONObject();
                            str = str4;
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    next = next;
                                    StringBuffer stringBuffer = new StringBuffer();
                                    iOptInt2 = iOptInt2;
                                    String next2 = itKeys2.next();
                                    str5 = str5;
                                    String strOptString3 = jSONObjectOptJSONObject2.optString(next2);
                                    if (!TextUtils.isEmpty(strOptString3)) {
                                        JSONObject jSONObject7 = jSONObjectOptJSONObject2;
                                        if (new File(strOptString3).exists()) {
                                            String[] strArrM17940a = C4127b.m17940a(strOptString3);
                                            stringBuffer.append(strArrM17940a[0]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[1]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[2]);
                                            stringBuffer.append("#");
                                            stringBuffer.append(strArrM17940a[3]);
                                        }
                                        arrayList.add(strOptString3);
                                        jSONObject6.put(next2, stringBuffer.toString());
                                        jSONObjectOptJSONObject2 = jSONObject7;
                                    }
                                }
                            }
                            String str8 = str5;
                            JSONObject jSONObject8 = jSONObjectOptJSONObject2;
                            int i11 = iOptInt2;
                            str3 = next;
                            jSONObject5.put("3", String.valueOf(C4174b.m18241a(this.f20772b, strOptString2, arrayList)));
                            jSONObject5.put("5", jSONObject6.toString());
                            jSONObject5.put("6", packageInfoM18243b.firstInstallTime);
                            jSONObject5.put("7", packageInfoM18243b.lastUpdateTime);
                            if (jSONObject8 == null || jSONObject8.length() <= 0) {
                                str2 = str8;
                                jSONObject5.put(ResultKt.QUERY_DEVICE_TYPE, str2);
                            } else {
                                jSONObject5.put(ResultKt.QUERY_DEVICE_TYPE, "1");
                                str2 = str8;
                            }
                            jSONObject5.put("9", packageInfoM18243b.versionName);
                            i10 = i11;
                            if (i10 == 1) {
                                String[] strArrM18242a = C4174b.m18242a(this.f20772b, strOptString2);
                                for (int i12 = 0; i12 < strArrM18242a.length; i12++) {
                                    String str9 = strArrM18242a[i12];
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    if (!TextUtils.isEmpty(str9)) {
                                        String[] strArrM17940a2 = C4127b.m17940a(str9);
                                        stringBuffer2.append(strArrM17940a2[0]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[1]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[2]);
                                        stringBuffer2.append("#");
                                        stringBuffer2.append(strArrM17940a2[3]);
                                    }
                                    jSONObject5.put(String.valueOf(i12 + 10), stringBuffer2.toString());
                                }
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                        } else {
                            str = str4;
                            jSONObject = jSONObject3;
                            iOptInt = iOptInt;
                            str2 = str5;
                            i10 = iOptInt2;
                            str3 = next;
                            z10 = true;
                            jSONObject5.put("1", str2);
                        }
                        JSONObject jSONObject9 = jSONObject;
                        jSONObject9.put(str3, jSONObject5);
                        iOptInt2 = i10;
                        itKeys = it;
                        jSONObject2 = jSONObject4;
                        strOptString = str6;
                        strValueOf = str7;
                        iOptInt = iOptInt;
                        str5 = str2;
                        jSONObject3 = jSONObject9;
                        str4 = str;
                    }
                }
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject10 = new JSONObject();
                jSONObject10.put("3", jSONObject3);
                jSONObject10.put(str5, strValueOf);
                jSONObject10.put("5", strOptString);
                jSONObject10.put(ResultKt.QUERY_DEVICE_TYPE, EngineImpl.getInstance(this.f20772b).getPropertyByType("mod"));
                jSONArray.put(jSONObject10);
                C4134a.m17967b("handleNativeCollect: upArray=" + jSONArray);
                C4179d.m18280b(this.f20772b, jSONArray, "1001159");
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18246a(Context context) {
        try {
            C4198a c4198a = new C4198a(context);
            String strM18391c = c4198a.m18391c("plc115");
            C4134a.m17967b("handleCollectRoutine: policy=" + strM18391c);
            if (TextUtils.isEmpty(strM18391c)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM18391c);
            boolean z10 = true;
            if (jSONObject.optInt("1", 0) != 1) {
                z10 = false;
            }
            C4134a.m17967b("handleCollectRoutine: sw=" + z10);
            if (z10) {
                if (System.currentTimeMillis() - c4198a.m18410h() < ((long) jSONObject.optInt("3", 24)) * 3600000) {
                    C4134a.m17967b("handleCollectRoutine not time");
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("5").optJSONObject("uv4");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("3", 10);
                    if ((jSONObjectOptJSONObject.has("7") ? jSONObjectOptJSONObject.optJSONObject("7").optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, 0) : 0) == 0) {
                        f20770b = f20769a;
                    } else {
                        f20770b = jSONObjectOptJSONObject.optString(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
                    }
                    if (TextUtils.isEmpty(f20770b)) {
                        return;
                    }
                    new Timer().schedule(new a(jSONObjectOptJSONObject, context), iOptInt * 1000);
                }
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}
