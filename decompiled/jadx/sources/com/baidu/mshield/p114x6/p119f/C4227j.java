package com.baidu.mshield.p114x6.p119f;

import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.mshield.x6.f.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4227j {
    /* JADX INFO: renamed from: a */
    public static Object[] m18663a(String str, String str2) {
        Object[] objArr = new Object[2];
        try {
            if ("byte".equals(str)) {
                objArr[0] = Byte.TYPE;
                objArr[1] = Byte.valueOf(Byte.parseByte(str2));
                return objArr;
            }
            if ("short".equals(str)) {
                objArr[0] = Short.TYPE;
                objArr[1] = Short.valueOf(Short.parseShort(str2));
                return objArr;
            }
            if ("int".equalsIgnoreCase(str)) {
                objArr[0] = Integer.TYPE;
                objArr[1] = Integer.valueOf(Integer.parseInt(str2));
                return objArr;
            }
            if ("long".equalsIgnoreCase(str)) {
                objArr[0] = Long.TYPE;
                objArr[1] = Long.valueOf(Long.parseLong(str2));
                return objArr;
            }
            if ("float".equalsIgnoreCase(str)) {
                objArr[0] = Float.TYPE;
                objArr[1] = Float.valueOf(Float.parseFloat(str2));
                return objArr;
            }
            if ("double".equalsIgnoreCase(str)) {
                objArr[0] = Double.TYPE;
                objArr[1] = Double.valueOf(Double.parseDouble(str2));
                return objArr;
            }
            if ("char".equalsIgnoreCase(str)) {
                objArr[0] = Character.TYPE;
                objArr[1] = Character.valueOf(str2.charAt(0));
                return objArr;
            }
            if ("boolean".equalsIgnoreCase(str)) {
                objArr[0] = Boolean.TYPE;
                objArr[1] = Boolean.valueOf(Boolean.parseBoolean(str2));
                return objArr;
            }
            if (!"java.lang.String".equalsIgnoreCase(str)) {
                Class.forName(str).newInstance();
                return objArr;
            }
            objArr[0] = String.class;
            objArr[1] = str2;
            return objArr;
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return objArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m18664b(String str, String str2, String str3, String str4) {
        try {
            return m18661a(str, str2, str3, str4, true);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18661a(String str, String str2, String str3, String str4, boolean z10) {
        try {
            C4134a.m17965a("doExecMethod cn :" + str + ",mn : " + str2 + ", paramTypes : " + str3 + ", paramValues : " + str4 + ", isStaticMethod " + z10);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                String[] strArrSplit = str3.split("#");
                String[] strArrSplit2 = str4.split("#", -1);
                if (strArrSplit.length > 0 && strArrSplit.length == strArrSplit2.length) {
                    Class[] clsArr = new Class[strArrSplit.length];
                    Object[] objArr = new Object[strArrSplit.length];
                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                        Object[] objArrM18663a = m18663a(strArrSplit[i10], strArrSplit2[i10]);
                        clsArr[i10] = (Class) objArrM18663a[0];
                        objArr[i10] = objArrM18663a[1];
                    }
                    return m18662a(str, str2, clsArr, objArr, z10);
                }
                C4134a.m17965a("doExecMethod types values length error");
                return "#doExecMethod types values length error";
            }
            return m18662a(str, str2, new Class[0], new Object[0], false);
        } catch (Throwable th2) {
            try {
                C4223f.m18642b(th2);
                return "#" + th2.toString();
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18662a(String str, String str2, Class[] clsArr, Object[] objArr, boolean z10) {
        Method method;
        Object objInvoke;
        try {
            C4134a.m17965a("doExecMethod cn :" + str + ",mn : " + str2 + ", at : " + clsArr + ", ao : " + objArr + ", isStaticMethod " + z10);
            Class<?> cls = Class.forName(str);
            try {
                method = cls.getDeclaredMethod(str2, clsArr);
            } catch (NoSuchMethodException unused) {
                method = cls.getSuperclass().getMethod(str2, clsArr);
            }
            if (method == null) {
                return "";
            }
            C4134a.m17965a("doExecMethod method exist ");
            if (z10) {
                objInvoke = method.invoke(null, objArr);
            } else {
                objInvoke = method.invoke(cls.newInstance(), objArr);
            }
            return objInvoke != null ? objInvoke.toString() : "";
        } catch (Throwable th2) {
            try {
                C4223f.m18642b(th2);
                return "#" + th2.toString();
            } catch (Throwable th3) {
                C4223f.m18642b(th3);
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18660a(String str, String str2, String str3, String str4) {
        try {
            return m18661a(str, str2, str3, str4, false);
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
            return "";
        }
    }
}
