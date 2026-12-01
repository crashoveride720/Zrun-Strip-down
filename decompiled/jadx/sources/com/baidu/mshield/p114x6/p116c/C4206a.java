package com.baidu.mshield.p114x6.p116c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.xclient.gdid.C8158a;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x6.c.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4206a {
    /* JADX INFO: renamed from: a */
    public static List<String> m18544a(String str) {
        String strValueOf;
        int i10;
        String string;
        String string2;
        FileReader fileReader;
        BufferedReader bufferedReader;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                try {
                    strValueOf = String.valueOf(jSONObject.getInt("eid"));
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                    strValueOf = null;
                }
                int i12 = -1;
                try {
                    i10 = jSONObject.getInt("pattern");
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                    i10 = -1;
                }
                try {
                    string = jSONObject.getString("item");
                } catch (Throwable th4) {
                    C4223f.m18642b(th4);
                    string = null;
                }
                try {
                    i12 = jSONObject.getInt("type");
                } catch (Throwable th5) {
                    C4223f.m18642b(th5);
                }
                try {
                    string2 = jSONObject.getString("value");
                } catch (Throwable th6) {
                    C4223f.m18642b(th6);
                    string2 = null;
                }
                if (i12 == 0 && !TextUtils.isEmpty(string)) {
                    m18545a(i10, string, strValueOf, string2, arrayList);
                } else if (i12 == 1 && !TextUtils.isEmpty(string)) {
                    m18550b(i10, string, strValueOf, string2, arrayList);
                } else if (i12 == 2 && !TextUtils.isEmpty(string)) {
                    m18559e(i10, string, strValueOf, string2, arrayList);
                } else if (i12 == 3 && !TextUtils.isEmpty(string)) {
                    m18560f(i10, string, strValueOf, string2, arrayList);
                } else if (i12 == 4 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    try {
                        fileReader = new FileReader(new File("/proc/cpuinfo"));
                        try {
                            bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.contains(string)) {
                                        String strM18543a = m18543a(line, string);
                                        if (!TextUtils.isEmpty(strM18543a) && strM18543a.startsWith(string2)) {
                                            if (!arrayList.contains(strValueOf)) {
                                                arrayList.add(strValueOf);
                                                break;
                                            }
                                            break;
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    try {
                                        C4223f.m18642b(th);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                    } catch (Throwable th8) {
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        throw th8;
                                    }
                                }
                            }
                            fileReader.close();
                            bufferedReader.close();
                        } catch (Throwable th9) {
                            th = th9;
                            bufferedReader = null;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        fileReader = null;
                        bufferedReader = null;
                    }
                } else if (i12 == 13 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m18553c(i10, string, strValueOf, string2, arrayList);
                } else if (i12 == 14 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    m18556d(i10, string, strValueOf, string2, arrayList);
                }
            }
            return arrayList;
        } catch (Throwable th11) {
            C4223f.m18642b(th11);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m18549b(String str) {
        String strValueOf;
        int i10;
        String string;
        String string2;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                try {
                    strValueOf = String.valueOf(jSONObject2.getInt("eid"));
                } catch (Throwable th2) {
                    C4223f.m18642b(th2);
                    strValueOf = null;
                }
                int i12 = -1;
                try {
                    i10 = jSONObject2.getInt("pattern");
                } catch (Throwable th3) {
                    C4223f.m18642b(th3);
                    i10 = -1;
                }
                try {
                    string = jSONObject2.getString("item");
                } catch (Throwable th4) {
                    C4223f.m18642b(th4);
                    string = null;
                }
                try {
                    i12 = jSONObject2.getInt("type");
                } catch (Throwable th5) {
                    C4223f.m18642b(th5);
                }
                try {
                    string2 = jSONObject2.getString("value");
                } catch (Throwable th6) {
                    C4223f.m18642b(th6);
                    string2 = null;
                }
                if (i12 == 9 && !TextUtils.isEmpty(string)) {
                    m18557d(i10, string, strValueOf, string2, jSONObject);
                } else if (i12 == 11 && !TextUtils.isEmpty(string)) {
                    m18546a(i10, string, strValueOf, string2, jSONObject);
                } else if (i12 == 12 && !TextUtils.isEmpty(string)) {
                    m18551b(i10, string, strValueOf, string2, jSONObject);
                } else if (i12 == 20 && !TextUtils.isEmpty(string)) {
                    m18554c(i10, string, strValueOf, string2, jSONObject);
                }
            }
            return jSONObject;
        } catch (Throwable th7) {
            C4223f.m18642b(th7);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18554c(int i10, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4134a.m17967b("hanldeEmulatorData20 item=" + str);
            if (i10 == 0) {
                String str4 = (String) C8158a.m43092a(24, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C4134a.m17967b("hanldeEmulatorData20 pat=0, jniRet=" + str4);
                return;
            }
            if (i10 == 2) {
                String str5 = (String) C8158a.m43092a(25, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C4134a.m17967b("hanldeEmulatorData20 pat=2, jniRet=" + str5);
                return;
            }
            if (i10 == 3) {
                String str6 = (String) C8158a.m43092a(26, str, str3, (Object) null);
                jSONObject.put(str2, str6);
                C4134a.m17967b("hanldeEmulatorData20 pat=3, jniRet=" + str6);
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18556d(int i10, String str, String str2, String str3, List<String> list) {
        try {
            C4134a.m17967b("hanldeEmulatorData14===" + i10 + ";" + str + ";" + str2 + ";" + str3);
            if (i10 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (strArrSplit.length != 2) {
                    return;
                }
                String str4 = (String) C8158a.m43092a(16, str, strArrSplit[0], new long[]{Long.valueOf(strArrSplit[1]).longValue(), m18552c(str)});
                C4134a.m17967b("GH jniCtl ===" + str4);
                if ("1".equals(str4)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m18559e(int i10, String str, String str2, String str3, List<String> list) {
        try {
            if (i10 == 1) {
                if (!m18561f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 == 2) {
                if (m18561f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 != 6 || TextUtils.isEmpty(str3)) {
                return;
            }
            if (str.contains("?")) {
                if (!m18547a(str, str3, 2) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                String name = file.getName();
                if (name != null && name.contains(str3)) {
                    if (list.contains(str2)) {
                        return;
                    }
                    list.add(str2);
                    return;
                }
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m18560f(int i10, String str, String str2, String str3, List<String> list) {
        try {
            if (i10 == 1) {
                if (TextUtils.isEmpty(m18555d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 == 2) {
                if (!TextUtils.isEmpty(m18555d(str)) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 == 3) {
                String strM18555d = m18555d(str);
                if (TextUtils.isEmpty(strM18555d) || TextUtils.isEmpty(str3) || !strM18555d.contains(str3) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 != 4 || TextUtils.isEmpty(str)) {
                return;
            }
            String strM18555d2 = m18555d(str);
            if (TextUtils.isEmpty(strM18555d2) || TextUtils.isEmpty(str3) || !strM18555d2.startsWith(str3) || list.contains(str2)) {
                return;
            }
            list.add(str2);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m18555d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m18552c(String str) {
        String line;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("proc/self/maps", "r");
            do {
                line = randomAccessFile.readLine();
                if (line == null) {
                    break;
                }
                line = line.trim();
            } while (!line.endsWith(str));
            long jM18558e = !TextUtils.isEmpty(line) ? m18558e(line.split("-")[0]) : 0L;
            randomAccessFile.close();
            return jM18558e;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18557d(int i10, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4134a.m17967b("hanldeEmulatorData9 item=" + str);
            String str4 = (String) C8158a.m43092a(10, str, str3, (Object) null);
            C4134a.m17967b("hanldeEmulatorData9 prop=" + str4);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(str2, str4);
            } else {
                jSONObject.put(str2, "");
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static long m18558e(String str) {
        try {
            return Long.valueOf(str, 16).longValue();
        } catch (NumberFormatException e10) {
            C4223f.m18642b(e10);
            return -2147483648L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18553c(int i10, String str, String str2, String str3, List<String> list) {
        try {
            C4134a.m17967b("hanldeEmulatorData13===" + i10 + ";" + str + ";" + str2 + ";" + str3);
            if (i10 == 0) {
                String[] strArrSplit = str3.split("\\|");
                if (1 == m18541a(str, strArrSplit[0], strArrSplit.length == 2 ? strArrSplit[1].replace("$", "#") : null)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m18561f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String strM43094a = C8158a.m43094a(str);
            C4134a.m17967b("GH getFileInode===" + strM43094a);
            return !"-1".equals(new JSONObject(strM43094a).optString("0"));
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18550b(int i10, String str, String str2, String str3, List<String> list) {
        BufferedReader bufferedReader;
        String line;
        try {
            if (i10 == 1) {
                if (!m18561f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 == 2) {
                if (m18561f(str) || list.contains(str2)) {
                    return;
                }
                list.add(str2);
                return;
            }
            if (i10 != 3 || TextUtils.isEmpty(str3)) {
                return;
            }
            FileReader fileReader = null;
            try {
                FileReader fileReader2 = new FileReader(new File(str));
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(fileReader2);
                    do {
                        try {
                            line = bufferedReader2.readLine();
                            if (line != null) {
                            }
                            fileReader2.close();
                            bufferedReader2.close();
                        } catch (Throwable th2) {
                            bufferedReader = bufferedReader2;
                            th = th2;
                            fileReader = fileReader2;
                            try {
                                C4223f.m18642b(th);
                                if (bufferedReader != null) {
                                    return;
                                } else {
                                    return;
                                }
                            } finally {
                                if (fileReader != null) {
                                    fileReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                            }
                        }
                    } while (!line.contains(str3));
                    if (!list.contains(str2)) {
                        list.add(str2);
                    }
                    fileReader2.close();
                    bufferedReader2.close();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            C4223f.m18642b(th5);
        }
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* JADX INFO: renamed from: b */
    public static String m18548b(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: b */
    public static void m18551b(int i10, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4134a.m17967b("hanldeEmulatorData12 item=" + str);
            C4134a.m17967b("hanldeEmulatorData12 value=" + str3);
            if (i10 == 0) {
                String str4 = (String) C8158a.m43092a(23, str, Integer.valueOf(Integer.parseInt(str3)), (Object) null);
                jSONObject.put(str2, str4);
                C4134a.m17967b("hanldeEmulatorData12 pat=0, jniRet=" + str4);
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static String m18542a(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m18545a(int i10, String str, String str2, String str3, List<String> list) {
        try {
            if (i10 == 1) {
                if (str.contains(WatchConstant.FAT_FS_ROOT)) {
                    try {
                        Class.forName(str.replace(WatchConstant.FAT_FS_ROOT, "."), false, ClassLoader.getSystemClassLoader());
                        list.add(str2);
                        return;
                    } catch (ClassNotFoundException e10) {
                        C4223f.m18642b(e10);
                        return;
                    }
                }
                return;
            }
            if (i10 == 2) {
                try {
                    Class.forName(str.replace(WatchConstant.FAT_FS_ROOT, "."), false, ClassLoader.getSystemClassLoader());
                    return;
                } catch (ClassNotFoundException e11) {
                    C4223f.m18642b(e11);
                    list.add(str2);
                    return;
                }
            }
            return;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
        C4223f.m18642b(th2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18547a(String str, String str2, int i10) {
        int i11 = i10 - 1;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strReplaceAll = str.replaceAll("\\?", "");
                File[] fileArrListFiles = new File(strReplaceAll).listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        if (name != null && name.contains(str2)) {
                            return true;
                        }
                        if ((name == null || !name.equals(".")) && ((name == null || !name.equals("..")) && i10 > 0)) {
                            File file2 = new File(strReplaceAll, file.getName());
                            if (file2.isDirectory()) {
                                return m18547a(file2.getAbsolutePath(), str2, i11);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m18543a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(?i)" + str2 + "\t*: (.*)").matcher(str);
            if (matcher.matches()) {
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m18541a(String str, String str2, String str3) {
        Method declaredMethod;
        String[] strArrSplit;
        C4134a.m17967b("getAPH===" + str + ";" + str2 + ";" + str3);
        try {
            Class<?> cls = Class.forName(str);
            if (!TextUtils.isEmpty(str3) && (strArrSplit = str3.split("#")) != null && strArrSplit.length > 0) {
                Class<?>[] clsArr = new Class[strArrSplit.length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    clsArr[i10] = Class.forName(strArrSplit[i10]);
                }
                declaredMethod = cls.getDeclaredMethod(str2, clsArr);
            } else {
                declaredMethod = cls.getDeclaredMethod(str2, null);
            }
            if (declaredMethod != null && Modifier.isNative(declaredMethod.getModifiers())) {
                return 1;
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
        try {
            Field declaredField = Class.forName("de.robv.android.xposed.XposedHelpers", true, ClassLoader.getSystemClassLoader()).getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            HashMap map = (HashMap) declaredField.get(null);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("#");
            stringBuffer.append(str2);
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (((String) it.next()).contains(stringBuffer.toString())) {
                    return 1;
                }
            }
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
            C4134a.m17967b("getAPH exe===" + th3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m18546a(int i10, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            C4134a.m17967b("hanldeEmulatorData11 item=" + str);
            if (i10 == 0) {
                String str4 = (String) C8158a.m43092a(21, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                C4134a.m17967b("hanldeEmulatorData11 pat=0, jniRet=" + str4);
                return;
            }
            if (i10 == 1) {
                String str5 = (String) C8158a.m43092a(22, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                C4134a.m17967b("hanldeEmulatorData11 pat=1, jniRet=" + str5);
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
