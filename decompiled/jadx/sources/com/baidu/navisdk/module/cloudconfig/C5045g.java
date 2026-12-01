package com.baidu.navisdk.module.cloudconfig;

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

/* JADX INFO: renamed from: com.baidu.navisdk.module.cloudconfig.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5045g {

    /* JADX INFO: renamed from: c */
    private static final String f24440c = "com.baidu.navisdk.module.cloudconfig.g";

    /* JADX INFO: renamed from: d */
    private static String f24441d;

    /* JADX INFO: renamed from: e */
    private static String f24442e;

    /* JADX INFO: renamed from: f */
    private static String f24443f;

    /* JADX INFO: renamed from: a */
    private JSONObject f24444a = null;

    /* JADX INFO: renamed from: b */
    private JSONObject f24445b = null;

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C7285q0.m38240j().m38245b());
        String str = File.separator;
        sb2.append(str);
        sb2.append("initConfig9_7_5");
        f24441d = sb2.toString();
        f24442e = C7285q0.m38240j().m38245b() + str + "initConfig10_8_0";
        f24443f = C7285q0.m38240j().m38245b() + str + "ABTest10_14_0";
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0023: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:8:0x0023 */
    /* JADX INFO: renamed from: a */
    private JSONObject m23252a(File file) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        StringBuffer stringBuffer = new StringBuffer();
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
                        stringBuffer.append(cArr, 0, i10);
                    } catch (Exception e10) {
                        e = e10;
                        LogUtil.m37974e("EncryptData", e.toString());
                        if (inputStreamReader == null) {
                            return null;
                        }
                        try {
                            inputStreamReader.close();
                            return null;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return null;
                        }
                    }
                }
                String strM37976a = C7252a.m37976a(m23269i(), stringBuffer.toString());
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("EncryptData", "decrypt content: " + strM37976a);
                }
                JSONObject jSONObject = new JSONObject(strM37976a);
                try {
                    inputStreamReader.close();
                } catch (IOException e12) {
                    e12.printStackTrace();
                }
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader3 = inputStreamReader2;
                if (inputStreamReader3 != null) {
                    try {
                        inputStreamReader3.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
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

    /* JADX WARN: Code duplicated, block: B:32:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private void m23253b(String str) throws Throwable {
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

    /* JADX INFO: renamed from: j */
    private boolean m23255j() {
        return new File(f24443f).exists();
    }

    /* JADX INFO: renamed from: k */
    private boolean m23256k() {
        return new File(f24442e).exists();
    }

    /* JADX INFO: renamed from: c */
    public String m23263c() {
        JSONObject jSONObjectM23265e = m23265e();
        if (jSONObjectM23265e == null) {
            m23258a();
            return "";
        }
        try {
            String string = jSONObjectM23265e.getString("ab_test_etag");
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("EncryptData", "abTestEtag = " + string);
            }
            if (string != null) {
                this.f24445b = jSONObjectM23265e;
                return string;
            }
            m23258a();
            return "";
        } catch (Exception unused) {
            m23258a();
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public File m23264d() {
        File file = new File(f24443f);
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (Exception e10) {
                LogUtil.m37974e(f24440c, e10.toString());
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m23265e() {
        JSONObject jSONObject = this.f24445b;
        if (jSONObject != null) {
            return jSONObject;
        }
        if (m23255j()) {
            return m23252a(m23264d());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public JSONObject m23266f() {
        m23254c(f24441d);
        JSONObject jSONObject = this.f24444a;
        if (jSONObject != null) {
            return jSONObject;
        }
        if (!m23256k()) {
            return null;
        }
        JSONObject jSONObjectM23252a = m23252a(m23267g());
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("getCloudConfigJSonObjectFromFile->jsonObject=");
            sb2.append(jSONObjectM23252a == null ? "null" : jSONObjectM23252a.toString());
            LogUtil.m37974e("EncryptData", sb2.toString());
        }
        return jSONObjectM23252a;
    }

    /* JADX INFO: renamed from: g */
    public File m23267g() {
        File file = new File(f24442e);
        if (!file.exists()) {
            try {
                file.createNewFile();
                return file;
            } catch (Exception e10) {
                LogUtil.m37974e(f24440c, e10.toString());
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: h */
    public String m23268h() {
        JSONObject jSONObjectM23266f = m23266f();
        if (jSONObjectM23266f == null) {
            m23261b();
            return "";
        }
        try {
            String string = jSONObjectM23266f.getJSONObject("data").getString("etag");
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("EncryptData", "eTagStr = " + string);
            }
            if (string != null) {
                this.f24444a = jSONObjectM23266f;
                return string;
            }
            m23261b();
            return "";
        } catch (Exception unused) {
            m23261b();
            return "";
        }
    }

    /* JADX INFO: renamed from: i */
    public String m23269i() {
        return (JNITrajectoryControl.sInstance.getUrlParamsSign(C7261e0.m38054e() + "") + "").substring(8, 24);
    }

    /* JADX INFO: renamed from: c */
    private void m23254c(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23261b() {
        m23253b(f24442e);
    }

    /* JADX INFO: renamed from: b */
    public void m23262b(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("saveCloudDataToFile->mJSONObject=");
            sb2.append(jSONObject == null ? "null" : jSONObject.toString());
            LogUtil.m37974e("EncryptData", sb2.toString());
        }
        m23260a(jSONObject, m23267g());
    }

    /* JADX INFO: renamed from: a */
    public void m23259a(JSONObject jSONObject) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("saveABTestDataToFile->mJSONObject=");
            sb2.append(jSONObject == null ? "null" : jSONObject.toString());
            LogUtil.m37974e("EncryptData", sb2.toString());
        }
        m23260a(jSONObject, m23264d());
    }

    /* JADX INFO: renamed from: a */
    public void m23260a(JSONObject jSONObject, File file) throws Throwable {
        String string = jSONObject.toString();
        if (file == null || !file.exists()) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                try {
                    String strM23257a = m23257a(string);
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("EncryptData", "encrypt content: " + strM23257a);
                    }
                    FileWriter fileWriter2 = new FileWriter(file);
                    try {
                        fileWriter2.write(strM23257a);
                        fileWriter2.close();
                        fileWriter2.close();
                    } catch (Exception e10) {
                        e = e10;
                        fileWriter = fileWriter2;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("EncryptData", e.toString());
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
    public String m23257a(String str) throws Exception {
        return C7252a.m37979b(m23269i(), str);
    }

    /* JADX INFO: renamed from: a */
    public void m23258a() {
        m23253b(f24443f);
    }
}
