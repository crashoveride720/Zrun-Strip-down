package com.baidu.navisdk.module.userclassification;

import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.util.common.C7252a;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7285q0;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5363c {

    /* JADX INFO: renamed from: a */
    private static final String f26209a;

    /* JADX INFO: renamed from: b */
    private static final String f26210b;

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7285q0.m38240j().m38245b());
        String str = File.separator;
        sb2.append(str);
        sb2.append("classificationConfig15.1.0");
        f26209a = sb2.toString();
        f26210b = C7285q0.m38240j().m38245b() + str + "userGroup15.1.0";
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0025: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:8:0x0025 */
    /* JADX INFO: renamed from: a */
    private static JSONObject m25702a(File file) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        StringBuilder sb2 = new StringBuilder();
        char[] cArr = new char[1024];
        InputStreamReader inputStreamReader3 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream(file));
                while (true) {
                    try {
                        int i10 = inputStreamReader.read(cArr);
                        if (i10 == -1) {
                            break;
                        }
                        sb2.append(cArr, 0, i10);
                    } catch (Exception e10) {
                        e = e10;
                        LogUtil.m37974e("LocalDataCacheUtils", "getJsonFromFile --> e = " + e);
                        if (inputStreamReader == null) {
                            return null;
                        }
                        try {
                            inputStreamReader.close();
                            return null;
                        } catch (IOException e11) {
                            LogUtil.m37974e("LocalDataCacheUtils", "getJsonFromFile --> close e = " + e11);
                            return null;
                        }
                    }
                }
                String strM37976a = C7252a.m37976a(m25715h(), sb2.toString());
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("LocalDataCacheUtils", "getJsonFromFile --> decrypt content: " + strM37976a);
                }
                JSONObject jSONObject = new JSONObject(strM37976a);
                try {
                    inputStreamReader.close();
                } catch (IOException e12) {
                    LogUtil.m37974e("LocalDataCacheUtils", "getJsonFromFile --> close e = " + e12);
                }
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader3 = inputStreamReader2;
                if (inputStreamReader3 != null) {
                    try {
                        inputStreamReader3.close();
                    } catch (IOException e13) {
                        LogUtil.m37974e("LocalDataCacheUtils", "getJsonFromFile --> close e = " + e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamReader3 != null) {
                inputStreamReader3.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25709b(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LocalDataCacheUtils", "saveUserGroupToFile --> userGroup = " + jSONObject);
        }
        if (jSONObject == null) {
            m25708b();
        } else {
            m25706a(jSONObject, m25713f());
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m25710c() {
        if (!m25714g()) {
            return null;
        }
        JSONObject jSONObjectM25702a = m25702a(m25712e());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LocalDataCacheUtils", "getCacheConfigFromFile --> config = " + jSONObjectM25702a);
        }
        return jSONObjectM25702a;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m25711d() {
        if (!m25714g()) {
            return null;
        }
        JSONObject jSONObjectM25702a = m25702a(m25713f());
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LocalDataCacheUtils", "getCacheGroupFromFile --> userGroup = " + jSONObjectM25702a);
        }
        return jSONObjectM25702a;
    }

    /* JADX INFO: renamed from: e */
    private static File m25712e() {
        File file = new File(f26209a);
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (Exception e10) {
                LogUtil.m37974e("LocalDataCacheUtils", e10.toString());
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    private static File m25713f() {
        File file = new File(f26210b);
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (Exception e10) {
                LogUtil.m37974e("LocalDataCacheUtils", e10.toString());
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m25714g() {
        return new File(f26209a).exists();
    }

    /* JADX INFO: renamed from: h */
    private static String m25715h() {
        return (JNITrajectoryControl.sInstance.getUrlParamsSign(C7261e0.m38054e() + "") + "").substring(8, 24);
    }

    /* JADX INFO: renamed from: b */
    public static void m25708b() {
        m25704a(f26210b);
    }

    /* JADX INFO: renamed from: b */
    private static String m25707b(String str) throws Exception {
        return C7252a.m37979b(m25715h(), str);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static void m25704a(String str) throws Throwable {
        FileWriter fileWriter;
        Exception e10;
        File file = new File(str);
        if (!file.exists()) {
            return;
        }
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file);
                try {
                    try {
                        fileWriter.write("");
                        fileWriter.close();
                        fileWriter.close();
                    } catch (Exception e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter2 = fileWriter;
                    if (fileWriter2 != null) {
                        try {
                            fileWriter2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        } catch (Exception e14) {
            fileWriter = null;
            e10 = e14;
        } catch (Throwable th3) {
            th = th3;
            if (fileWriter2 != null) {
                fileWriter2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25705a(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LocalDataCacheUtils", "saveCloudDataToFile --> config = " + jSONObject);
        }
        m25706a(jSONObject, m25712e());
    }

    /* JADX INFO: renamed from: a */
    private static void m25706a(JSONObject jSONObject, File file) throws Throwable {
        String string = jSONObject == null ? "" : jSONObject.toString();
        if (file == null || !file.exists()) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                try {
                    String strM25707b = m25707b(string);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("LocalDataCacheUtils", "encrypt content: " + strM25707b);
                    }
                    FileWriter fileWriter2 = new FileWriter(file);
                    try {
                        fileWriter2.write(strM25707b);
                        fileWriter2.close();
                        fileWriter2.close();
                    } catch (Exception e10) {
                        e = e10;
                        fileWriter = fileWriter2;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("LocalDataCacheUtils", e.toString());
                            e.printStackTrace();
                        }
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25703a() {
        m25704a(f26209a);
    }
}
