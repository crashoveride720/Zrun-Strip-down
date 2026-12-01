package com.baidu.mshield.p102x0.p104d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.artillery.wechat.model.ResultKt;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p093e.C4139a;
import com.baidu.mshield.p088b.p093e.C4140b;
import com.baidu.mshield.p088b.p093e.C4141c;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p095rp.Report;
import com.baidu.mshield.p102x0.C4171a;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b;
import com.baidu.mshield.p102x0.p104d.p105h.C4186d;
import com.baidu.mshield.p102x0.p106e.C4187a;
import com.baidu.mshield.p102x0.p106e.InterfaceC4188b;
import com.baidu.mshield.p102x0.p110i.C4195c;
import com.baidu.mshield.p102x0.p113l.C4198a;
import com.baidu.mshield.p102x0.p113l.C4199b;
import com.baidu.mshield.p102x0.p113l.C4200c;
import com.baidu.mshield.p114x6.p119f.C4222e;
import com.baidu.mshield.p114x6.p119f.C4228k;
import com.baidu.mshield.utility.C4164c;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.xclient.gdid.C8158a;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.d.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4179d {

    /* JADX INFO: renamed from: a */
    public static String f20783a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* JADX INFO: renamed from: b */
    public static final String[] f20784b = {"L3N5c3RlbS94YmluL3N1", "L3N5c3RlbS9iaW4vc3U", "L3N5c3RlbS94YmluLy5zdQ==", "L3N5c3RlbS9iaW4vLnN1", "L3N5c3RlbS9iaW4vLnN1dg==", "L3N5c3RlbS94YmluLy5zdXY=", "L3N5c3RlbS94YmluL2Jkc3U=", "L3N5c3RlbS9iaW4vYmRzdQ==", "L3N5c3RlbS94YmluL2F1", "L3N5c3RlbS9iaW4vYXU=", "L3N5c3RlbS94YmluL2t1LnN1ZA==", "L3N5c3RlbS9iaW4va3Uuc3Vk", "L3N5c3RlbS9iaW4vLnJncw==", "L3N5c3RlbS94YmluLy5yZ3M=", "L3NiaW4vc3U="};

    /* JADX INFO: renamed from: c */
    public static boolean f20785c = false;

    /* JADX INFO: renamed from: com.baidu.mshield.x0.d.d$a */
    public static class a extends AbstractC4184b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f20786b;

        public a(Context context) {
            this.f20786b = context;
        }

        @Override // com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b
        /* JADX INFO: renamed from: a */
        public void mo18238a() {
            boolean unused = C4179d.f20785c = true;
            C4179d.m18299p(this.f20786b);
            boolean unused2 = C4179d.f20785c = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 A[Catch: all -> 0x010e, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0129 A[Catch: all -> 0x014e, TRY_LEAVE, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x0174 A[Catch: all -> 0x014e, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0179 A[Catch: all -> 0x014e, TryCatch #4 {all -> 0x014e, blocks: (B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:101:0x011c, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3 A[Catch: all -> 0x010e, TRY_ENTER, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc A[Catch: all -> 0x010e, TRY_LEAVE, TryCatch #5 {all -> 0x010e, blocks: (B:20:0x0050, B:22:0x0057, B:24:0x006b, B:26:0x0074, B:28:0x0087, B:30:0x0090, B:32:0x0097, B:34:0x00a3, B:36:0x00ac, B:38:0x00c8, B:40:0x00d1, B:42:0x00da, B:44:0x00e3, B:46:0x00ec, B:48:0x00f5, B:50:0x00fe, B:52:0x0106, B:55:0x0111, B:84:0x01ab, B:87:0x01b3, B:88:0x01bc, B:83:0x01a8, B:19:0x004d, B:57:0x011c, B:59:0x0129, B:61:0x0137, B:64:0x0150, B:67:0x015a, B:69:0x0163, B:71:0x0174, B:73:0x017d, B:75:0x0184, B:77:0x018d, B:79:0x0196, B:81:0x019f, B:72:0x0179), top: B:103:0x004d, inners: #4 }] */
    /* JADX INFO: renamed from: a */
    public static JSONArray m18260a(Context context, C4199b c4199b, String str) {
        String str2;
        String string;
        int i10;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String strM18220j;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM18015a = "";
        try {
            PackageInfo packageInfoM17999a = C4141c.m17999a(context, context.getPackageName(), 0);
            str2 = packageInfoM17999a.versionName;
            try {
                i10 = packageInfoM17999a.versionCode;
                try {
                    string = packageInfoM17999a.applicationInfo.loadLabel(context.getPackageManager()).toString();
                    try {
                        if ("1001003".endsWith(c4199b.f20841d)) {
                            strM18015a = C4146e.m18015a(new File(packageInfoM17999a.applicationInfo.sourceDir));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            m18270a(th);
                        } catch (Throwable th3) {
                            m18270a(th3);
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    string = "";
                }
            } catch (Throwable th5) {
                th = th5;
                string = "";
                i10 = 0;
                m18270a(th);
                jSONObject3.put("1", string);
                jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, EngineImpl.getInstance(context).getPropertyByType("p"));
                jSONObject3.put("3", str2);
                jSONObject3.put("4", C4164c.m18212b(context));
                jSONObject3.put("5", c4199b.f20841d);
                jSONObject3.put("6", jCurrentTimeMillis);
                jSONObject3.put("7", "0");
                jSONObject3.put(ResultKt.QUERY_DEVICE_TYPE, m18282c(context));
                jSONObject3.put("9", c4199b.f20838a);
                jSONObject3.put("10", c4199b.f20840c);
                C4198a c4198a = new C4198a(context);
                jSONObject3.put("11", c4198a.m18390c());
                jSONObject3.put("12", c4198a.m18413k());
                jSONObject3.put("13", 1);
                jSONObject3.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
                jSONObject3.put("20", C4164c.m18220j(context));
                jSONObject3.put("21", C4164c.m18219i(context));
                jSONObject3.put("22", C4180e.m18304b(context));
                jSONObject3.put("23", m18292i(context));
                jSONObject3.put("26", C4180e.m18303a(context));
                jSONObject3.put("28", C4182g.m18305b(context));
                if ("1003003".endsWith(c4199b.f20841d)) {
                    jSONObject3.put("29", "x0");
                }
                jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject2 = new JSONObject(str);
                        if ("1001003".endsWith(c4199b.f20841d)) {
                            C4134a.m17967b("1001003 createAlive");
                            jSONObject2.put("14", m18293j(context));
                            jSONObject2.put("16", m18286e());
                            jSONObject2.put("17", strM18015a);
                            jSONObject2.put("18", str2);
                            jSONObject2.put("19", i10);
                        }
                        if (m18272a(context, "plc31", false)) {
                            jSONObject2.put("997", m18292i(context));
                        }
                        jSONObject2.put("998", C4180e.m18304b(context));
                        if (TextUtils.isEmpty(C4164c.m18220j(context))) {
                            strM18220j = C4164c.m18219i(context);
                        } else {
                            strM18220j = C4164c.m18220j(context);
                        }
                        jSONObject2.put("999", strM18220j);
                        jSONObject2.put("990", C8158a.m43106d(context));
                        jSONObject2.put("989", m18294k(context));
                        jSONObject2.put("985", C4222e.m18627a(context));
                        jSONObject2.put("971", C4222e.m18628b(context));
                        jSONObject = jSONObject2;
                    } catch (Throwable th6) {
                        m18270a(th6);
                    }
                }
                if (jSONObject.length() == 0) {
                    jSONObject3.put("module_section", new JSONArray());
                } else {
                    jSONObject3.put("module_section", new JSONArray().put(jSONObject));
                }
                return new JSONArray().put(jSONObject3);
            }
        } catch (Throwable th7) {
            th = th7;
            str2 = "";
            string = str2;
        }
        jSONObject3.put("1", string);
        jSONObject3.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, EngineImpl.getInstance(context).getPropertyByType("p"));
        jSONObject3.put("3", str2);
        jSONObject3.put("4", C4164c.m18212b(context));
        jSONObject3.put("5", c4199b.f20841d);
        jSONObject3.put("6", jCurrentTimeMillis);
        jSONObject3.put("7", "0");
        jSONObject3.put(ResultKt.QUERY_DEVICE_TYPE, m18282c(context));
        jSONObject3.put("9", c4199b.f20838a);
        jSONObject3.put("10", c4199b.f20840c);
        C4198a c4198a2 = new C4198a(context);
        jSONObject3.put("11", c4198a2.m18390c());
        jSONObject3.put("12", c4198a2.m18413k());
        jSONObject3.put("13", 1);
        jSONObject3.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
        jSONObject3.put("20", C4164c.m18220j(context));
        jSONObject3.put("21", C4164c.m18219i(context));
        jSONObject3.put("22", C4180e.m18304b(context));
        jSONObject3.put("23", m18292i(context));
        jSONObject3.put("26", C4180e.m18303a(context));
        jSONObject3.put("28", C4182g.m18305b(context));
        if ("1003003".endsWith(c4199b.f20841d)) {
            jSONObject3.put("29", "x0");
        }
        jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str)) {
            jSONObject2 = new JSONObject(str);
            if ("1001003".endsWith(c4199b.f20841d)) {
                C4134a.m17967b("1001003 createAlive");
                jSONObject2.put("14", m18293j(context));
                jSONObject2.put("16", m18286e());
                jSONObject2.put("17", strM18015a);
                jSONObject2.put("18", str2);
                jSONObject2.put("19", i10);
            }
            if (m18272a(context, "plc31", false)) {
                jSONObject2.put("997", m18292i(context));
            }
            jSONObject2.put("998", C4180e.m18304b(context));
            if (TextUtils.isEmpty(C4164c.m18220j(context))) {
                strM18220j = C4164c.m18219i(context);
            } else {
                strM18220j = C4164c.m18220j(context);
            }
            jSONObject2.put("999", strM18220j);
            jSONObject2.put("990", C8158a.m43106d(context));
            jSONObject2.put("989", m18294k(context));
            jSONObject2.put("985", C4222e.m18627a(context));
            jSONObject2.put("971", C4222e.m18628b(context));
            jSONObject = jSONObject2;
        }
        if (jSONObject.length() == 0) {
            jSONObject3.put("module_section", new JSONArray());
        } else {
            jSONObject3.put("module_section", new JSONArray().put(jSONObject));
        }
        return new JSONArray().put(jSONObject3);
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m18277b(Context context, C4199b c4199b, String str) {
        Throwable th2;
        String str2;
        int i10;
        String str3 = "";
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                if ("1001003".endsWith(c4199b.f20841d)) {
                    PackageInfo packageInfoM17999a = C4141c.m17999a(context, context.getPackageName(), 0);
                    String strM18015a = C4146e.m18015a(new File(packageInfoM17999a.applicationInfo.sourceDir));
                    try {
                        str3 = packageInfoM17999a.versionName;
                        int i11 = packageInfoM17999a.versionCode;
                        str2 = str3;
                        str3 = strM18015a;
                        i10 = i11;
                    } catch (Throwable th3) {
                        str2 = str3;
                        str3 = strM18015a;
                        th2 = th3;
                        m18270a(th2);
                        i10 = 0;
                    }
                } else {
                    str2 = "";
                    i10 = 0;
                }
            } catch (Throwable th4) {
                th2 = th4;
                str2 = "";
            }
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "0");
            jSONObject2.put("3", m18282c(context));
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put("6", 1);
            jSONObject2.put("7", 0);
            jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, c4199b.f20838a);
            jSONObject2.put("9", c4199b.f20840c);
            jSONObject2.put("10", c4199b.f20841d);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    if ("1001003".endsWith(c4199b.f20841d)) {
                        C4134a.m17967b("1001003 createInsertAlive");
                        jSONObject4.put("14", m18293j(context));
                        jSONObject4.put("16", m18286e());
                        jSONObject4.put("17", str3);
                        jSONObject4.put("18", str2);
                        jSONObject4.put("19", i10);
                    }
                    if (m18272a(context, "plc31", false)) {
                        jSONObject4.put("997", m18292i(context));
                    }
                    jSONObject4.put("998", C4180e.m18304b(context));
                    jSONObject4.put("990", C8158a.m43106d(context));
                    jSONObject4.put("989", m18294k(context));
                    jSONObject4.put("999", TextUtils.isEmpty(C4164c.m18220j(context)) ? C4164c.m18219i(context) : C4164c.m18220j(context));
                    jSONObject3 = jSONObject4;
                } catch (Throwable th5) {
                    m18270a(th5);
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
            m18254a(context, jSONObject.toString());
        } catch (Throwable th6) {
            m18270a(th6);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    public static String m18281c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m18285d() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f20783a.toCharArray();
            for (int i10 = 0; i10 < 16; i10++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i10] = charArray[iNextInt];
                }
            }
        } catch (Throwable th2) {
            m18270a(th2);
        }
        return new String(cArr).getBytes();
    }

    /* JADX INFO: renamed from: e */
    public static String m18286e() {
        LineNumberReader lineNumberReader;
        String strTrim = "";
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.build.version.security_patch").getInputStream());
                try {
                    LineNumberReader lineNumberReader2 = new LineNumberReader(inputStreamReader2);
                    String line = "";
                    while (line != null) {
                        try {
                            line = lineNumberReader2.readLine();
                            if (line != null) {
                                strTrim = line.trim();
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamReader = inputStreamReader2;
                            lineNumberReader = lineNumberReader2;
                            try {
                                m18270a(th);
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th3) {
                                        m18270a(th3);
                                    }
                                }
                                if (lineNumberReader != null) {
                                }
                                return strTrim;
                            } finally {
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th4) {
                                        m18270a(th4);
                                    }
                                }
                                if (lineNumberReader != null) {
                                    try {
                                        lineNumberReader.close();
                                    } catch (IOException e10) {
                                        m18270a(e10);
                                    }
                                }
                            }
                        }
                    }
                    try {
                        inputStreamReader2.close();
                    } catch (Throwable th5) {
                        m18270a(th5);
                    }
                    lineNumberReader2.close();
                } catch (Throwable th6) {
                    th = th6;
                    lineNumberReader = null;
                    inputStreamReader = inputStreamReader2;
                }
            } catch (Throwable th7) {
                th = th7;
                lineNumberReader = null;
            }
        } catch (IOException e11) {
        }
        return strTrim;
    }

    /* JADX INFO: renamed from: f */
    public static String m18289f() {
        try {
            return new String(C4145d.m18010a(Base64.decode(C4181f.f20789b, 2), C4142a.m18001a(16)));
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    public static JSONObject m18290g(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            int i10 = 0;
            for (String str : f20784b) {
                if (new File(new String(Base64.decode(str, 0))).exists()) {
                    jSONObject.put(Integer.toString(i10), "1");
                } else {
                    jSONObject.put(Integer.toString(i10), "0");
                }
                i10++;
            }
            try {
                File file = new File(new String(Base64.decode("L3NiaW5fb3JpZw==", 0)));
                if (!file.exists() || !file.isDirectory()) {
                    jSONObject.put(Integer.toString(i10), "0");
                    return jSONObject;
                }
                jSONObject.put(Integer.toString(i10), "0");
                for (String str2 : file.list()) {
                    C4134a.m17967b(str2 + " exits!!");
                    if (str2.startsWith("su")) {
                        jSONObject.put(Integer.toString(i10), "1");
                        return jSONObject;
                    }
                }
                return jSONObject;
            } catch (Throwable th2) {
                m18270a(th2);
            }
        } catch (Throwable th3) {
            m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m18291h(Context context) {
        try {
            File file = new File(context.getFilesDir(), C4171a.f20761a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m18292i(Context context) {
        try {
            return C8158a.m43104c(context);
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m18293j(Context context) {
        try {
            return Long.toString(C4141c.m17999a(context, context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m18294k(Context context) {
        return "4.2.6";
    }

    /* JADX INFO: renamed from: l */
    public static String m18295l(Context context) {
        try {
            return new String(C4145d.m18010a(Base64.decode(C4171a.f20762b, 0), C4142a.m18001a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: m */
    public static void m18296m(Context context) {
        C4187a.m18321a().m18323a(new b(context));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m18297n(Context context) {
        try {
            if (!C4228k.m18665a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return true;
            }
            NetworkInfo networkInfoM17998a = C4140b.m17998a(context);
            if (networkInfoM17998a == null) {
                return false;
            }
            return networkInfoM17998a.isConnected();
        } catch (Throwable th2) {
            m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m18298o(Context context) {
        try {
            return C4139a.m17991b(context, "adb_enabled") > 0;
        } catch (Throwable th2) {
            m18270a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m18299p(Context context) {
        try {
            C4198a c4198a = new C4198a(context);
            List<C4199b> listM18399e = c4198a.m18399e();
            if (listM18399e == null) {
                return;
            }
            C4134a.m17967b("re_con==" + listM18399e.size());
            for (C4199b c4199b : listM18399e) {
                if (m18271a(context, c4198a.m18379a(), c4199b.f20839b)) {
                    m18266a(context, c4199b);
                }
            }
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m18300q(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        String strM18015a = "";
        C4134a.m17967b("setAliveDate begin");
        int i10 = 0;
        try {
            PackageInfo packageInfoM17999a = C4141c.m17999a(context, context.getPackageName(), 16384);
            int i11 = packageInfoM17999a.applicationInfo.flags;
            i10 = ((i11 & 1) == 1 || (i11 & 128) == 128) ? 1 : 0;
            try {
                strM18015a = C4146e.m18015a(new File(packageInfoM17999a.applicationInfo.sourceDir));
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            m18270a(th2);
        }
        try {
            jSONObject2.put("0", "0");
            jSONObject2.put("15", Integer.toString(i10));
            jSONObject2.put("14", m18293j(context));
            jSONObject2.put("16", m18286e());
            jSONObject2.put("17", strM18015a);
            jSONObject2.put("18", m18287e(context));
            jSONObject2.put("19", m18288f(context));
            jSONObject2.put("990", C8158a.m43106d(context));
            jSONObject2.put("989", m18294k(context));
            jSONObject2.put("993", C4180e.m18303a(context));
            jSONObject2.put("995", C4182g.m18305b(context));
            if (m18272a(context, "plc31", true)) {
                jSONObject2.put("997", m18292i(context));
            }
            jSONObject2.put("998", C4180e.m18304b(context));
            jSONObject2.put("999", TextUtils.isEmpty(C4164c.m18220j(context)) ? C4164c.m18219i(context) : C4164c.m18220j(context));
            jSONObject2.put("981", new C4200c(context).m18420a());
            jSONObject.put("0", new JSONObject().put("1001003", jSONObject2));
            C4134a.m17967b("setAliveDate begin to report" + jSONObject.toString());
            m18283c(context, jSONObject.toString());
        } catch (Throwable th3) {
            m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18283c(Context context, String str) {
        try {
            Report.getInstance(context).m18044w(str);
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m18282c(Context context) {
        try {
            String str = EngineImpl.sAppkey;
            return str != null ? str : "";
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m18288f(Context context) {
        try {
            return C4141c.m17999a(context, context.getPackageName(), 0).versionCode;
        } catch (Throwable th2) {
            m18270a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m18284d(Context context) {
        try {
            String str = EngineImpl.sSecKey;
            return str != null ? str : "";
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: com.baidu.mshield.x0.d.d$b */
    public static class b implements InterfaceC4188b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f20787a;

        public b(Context context) {
            this.f20787a = context;
        }

        @Override // com.baidu.mshield.p102x0.p106e.InterfaceC4188b
        /* JADX INFO: renamed from: a */
        public void mo18301a(String str) {
            try {
                if (str.contains("mshield")) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", "mshield");
                    jSONObject.put("1", str.replaceAll("\t", ";").replaceAll("\n", ";"));
                    jSONArray.put(jSONObject);
                    C4179d.m18264a(this.f20787a, new C4178c(), jSONArray, "1003138");
                }
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
            }
        }

        @Override // com.baidu.mshield.p102x0.p106e.InterfaceC4188b
        /* JADX INFO: renamed from: a */
        public boolean mo18302a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m18287e(Context context) {
        return C4129d.m17945a(context);
    }

    /* JADX INFO: renamed from: b */
    public static void m18279b(Context context, String str) {
        try {
            Report.getInstance(context).m18043sr(str);
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18278b(Context context) {
        try {
            synchronized (C4179d.class) {
                try {
                    if (f20785c) {
                        return;
                    }
                    C4186d.m18317b().m18319a(new a(context));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18275b() {
        try {
            Calendar calendar = Calendar.getInstance();
            return calendar.get(1) + "" + calendar.get(2) + "" + calendar.get(5);
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18280b(Context context, JSONArray jSONArray, String str) {
        try {
            C4178c c4178c = new C4178c();
            String str2 = EngineImpl.KEY_CUID;
            c4178c.f20779c = 0;
            String str3 = C4171a.f20761a;
            if (jSONArray == null || jSONArray.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", c4178c.f20777a);
                jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c4178c.f20778b);
                jSONObject2.put("3", String.valueOf(m18282c(context)));
                jSONObject2.put("4", c4178c.f20779c);
                jSONObject2.put("5", c4178c.f20780d);
                jSONObject2.put("6", c4178c.f20781e);
                jSONObject2.put("7", c4178c.f20782f);
                jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, C4171a.f20764d);
                jSONObject2.put("9", EngineImpl.sLoadVersion);
                jSONObject2.put("10", str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                m18279b(context, jSONObject.toString());
            } catch (Throwable th2) {
                m18270a(th2);
            }
        } catch (Throwable th3) {
            m18270a(th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18276b(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : Base64.encodeToString(C4145d.m18011b(str.getBytes(), C4142a.m18001a(16)), 0);
        } catch (Throwable th2) {
            m18270a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18256a(long j10, String str) {
        if (j10 >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j10));
                }
            } catch (Throwable th2) {
                m18270a(th2);
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m18270a(Throwable th2) {
        C4134a.m17966a(th2);
    }

    /* JADX INFO: renamed from: a */
    public static void m18268a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            Report.getInstance(context).m18039i(str, str2, str3, str4, str5);
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18259a(String str, String str2, long j10) {
        try {
            return C4146e.m18016a(str + j10 + str2);
        } catch (Throwable th2) {
            m18270a(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18272a(Context context, String str, boolean z10) {
        try {
            String strM18391c = new C4198a(context).m18391c(str);
            if (TextUtils.isEmpty(strM18391c)) {
                return z10;
            }
            return new JSONObject(strM18391c).optInt("1") == 1;
        } catch (Throwable th2) {
            m18270a(th2);
            return z10;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18273a(Context context, String str, boolean z10, C4198a c4198a) {
        if (c4198a == null) {
            try {
                c4198a = new C4198a(context);
            } catch (Throwable th2) {
                m18270a(th2);
                return z10;
            }
        }
        String strM18391c = c4198a.m18391c(str);
        if (TextUtils.isEmpty(strM18391c)) {
            return z10;
        }
        return new JSONObject(strM18391c).optInt("1") == 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m18267a(Context context, String str, C4178c c4178c, C4198a c4198a) {
        if (c4178c == null) {
            return;
        }
        if (c4198a == null) {
            try {
                c4198a = new C4198a(context);
            } catch (Throwable th2) {
                m18270a(th2);
                return;
            }
        }
        String strM18391c = c4198a.m18391c(str);
        if (TextUtils.isEmpty(strM18391c)) {
            return;
        }
        JSONObject jSONObject = new JSONObject(strM18391c);
        c4178c.f20781e = jSONObject.optInt(SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        c4178c.f20780d = jSONObject.optInt("3");
        c4178c.f20782f = jSONObject.optInt("4");
    }

    /* JADX INFO: renamed from: a */
    public static void m18269a(Context context, JSONArray jSONArray, String str) {
        try {
            C4178c c4178c = new C4178c();
            String str2 = EngineImpl.KEY_CUID;
            c4178c.f20779c = 0;
            String str3 = C4171a.f20761a;
            m18265a(context, c4178c, jSONArray, str, true);
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18264a(Context context, C4178c c4178c, JSONArray jSONArray, String str) {
        m18265a(context, c4178c, jSONArray, str, true);
    }

    /* JADX INFO: renamed from: a */
    public static void m18265a(Context context, C4178c c4178c, JSONArray jSONArray, String str, boolean z10) {
        if (jSONArray == null || jSONArray.length() == 0 || c4178c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                jSONObject3.put("991", m18292i(context));
                jSONObject3.put("995", C4182g.m18305b(context));
                jSONObject3.put("998", C4180e.m18304b(context));
                jSONObject3.put("989", m18294k(context));
            }
            jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
            jSONObject2.put("1", c4178c.f20777a);
            jSONObject2.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, c4178c.f20778b);
            jSONObject2.put("3", String.valueOf(m18282c(context)));
            jSONObject2.put("4", c4178c.f20779c);
            jSONObject2.put("5", c4178c.f20780d);
            jSONObject2.put("6", c4178c.f20781e);
            jSONObject2.put("7", c4178c.f20782f);
            jSONObject2.put(ResultKt.QUERY_DEVICE_TYPE, C4171a.f20764d);
            jSONObject2.put("9", EngineImpl.sLoadVersion);
            jSONObject2.put("10", str);
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONArray);
            m18254a(context, jSONObject.toString());
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m18254a(Context context, String str) {
        try {
            Report.getInstance(context).m18042s(str);
            return 0;
        } catch (Throwable th2) {
            m18270a(th2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m18262a(Context context, String str, JSONArray jSONArray) {
        String str2;
        String string = "";
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM18282c = m18282c(context);
            String str3 = C4171a.f20764d;
            String str4 = EngineImpl.sLoadVersion;
            try {
                str2 = C4141c.m17999a(context, context.getPackageName(), 0).versionName;
                try {
                    string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
                } catch (Throwable th2) {
                    th = th2;
                    m18270a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = "";
            }
            jSONObject.put("1", string);
            jSONObject.put(SpeechSynthesizer.REQUEST_HTTP_DNS_ON, EngineImpl.getInstance(context).getPropertyByType("p"));
            jSONObject.put("3", str2);
            jSONObject.put("4", C4164c.m18212b(context));
            jSONObject.put("5", str);
            jSONObject.put("6", jCurrentTimeMillis);
            jSONObject.put("7", " ");
            jSONObject.put(ResultKt.QUERY_DEVICE_TYPE, strM18282c);
            jSONObject.put("9", str3);
            jSONObject.put("10", str4);
            jSONObject.put("11", " ");
            jSONObject.put("12", " ");
            jSONObject.put("13", " ");
            jSONObject.put("14", EngineImpl.getInstance(context).getPropertyByType("ws"));
            if (m18272a(context, "plc31", false)) {
                jSONObject.put("997", m18292i(context));
            }
            jSONObject.put("989", m18294k(context));
            jSONObject.put("module_section", jSONArray);
        } catch (Throwable th4) {
            m18270a(th4);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18271a(Context context, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            if (str2.equals(context.getPackageName()) || str2.equals(C4171a.f20761a)) {
                return true;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        if (str2.equals(jSONArray.get(i10))) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th2) {
            m18270a(th2);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m18266a(Context context, C4199b c4199b) {
        try {
            C4198a c4198a = new C4198a(context);
            String strM18395d = c4198a.m18395d(c4199b.f20841d);
            String strM18275b = m18275b();
            if (strM18395d.equals(strM18275b)) {
                return;
            }
            String strM18380a = c4198a.m18380a(c4199b.f20841d);
            if (!new C4195c(context, null).m18363a(m18260a(context, c4199b, strM18380a).toString())) {
                m18277b(context, c4199b, strM18380a);
            }
            c4198a.m18394c(c4199b.f20841d, strM18275b);
        } catch (Throwable th2) {
            m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18258a(String str) {
        try {
            return TextUtils.isEmpty(str) ? "" : new String(C4145d.m18010a(Base64.decode(str, 0), C4142a.m18001a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0004, B:7:0x000c, B:9:0x0016, B:11:0x0027), top: B:15:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 A[Catch: all -> 0x000a, TryCatch #0 {all -> 0x000a, blocks: (B:4:0x0004, B:7:0x000c, B:9:0x0016, B:11:0x0027), top: B:15:0x0004 }] */
    /* JADX INFO: renamed from: a */
    public static String m18257a(Context context, C4198a c4198a, String str, String str2) {
        String strM18391c;
        JSONObject jSONObject;
        if (c4198a == null) {
            try {
                c4198a = new C4198a(context);
                strM18391c = c4198a.m18391c(str);
                if (!TextUtils.isEmpty(strM18391c)) {
                    jSONObject = new JSONObject(strM18391c).getJSONObject("5");
                    if (jSONObject.has(str2)) {
                        return jSONObject.optString(str2, "");
                    }
                }
            } catch (Throwable th2) {
                m18270a(th2);
            }
        } else {
            strM18391c = c4198a.m18391c(str);
            if (!TextUtils.isEmpty(strM18391c)) {
                jSONObject = new JSONObject(strM18391c).getJSONObject("5");
                if (jSONObject.has(str2)) {
                    return jSONObject.optString(str2, "");
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static String m18255a() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m18261a(JSONArray jSONArray, int i10) {
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 != i10) {
                    jSONArray2.put(jSONArray.get(i11));
                }
            }
            return jSONArray2;
        } catch (Throwable th2) {
            m18270a(th2);
            return jSONArray2;
        }
    }
}
