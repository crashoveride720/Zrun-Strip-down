package com.baidu.tts.tools;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class SqlTool {
    /* JADX INFO: renamed from: a */
    public static String m43038a(Method method, Method method2, Object obj) {
        String strM43037a;
        String strM43037a2 = m43037a(method, obj);
        if (strM43037a2 == null || (strM43037a = m43037a(method2, obj)) == null) {
            return null;
        }
        return strM43037a2 + " " + strM43037a;
    }

    public static String addPlaceholders(int i10) {
        if (i10 < 1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("?");
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(",?");
        }
        return sb2.toString();
    }

    public static String buildConditions(String str, String... strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (!StringTool.isEmpty(str2)) {
                arrayList.add(str2);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            sb2.append((String) it.next());
        }
        while (it.hasNext()) {
            String str3 = (String) it.next();
            sb2.append(" " + str + " ");
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public static String buildInCondition(String str, String[] strArr) {
        if (strArr == null || strArr.length == 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        return str + " in (" + addPlaceholders(strArr.length) + ")";
    }

    public static String[] getSQLformat(String str, String[] strArr, String[] strArr2, String[] strArr3) {
        String[] strArr4 = new String[strArr.length + 1 + strArr2.length + strArr3.length];
        strArr4[0] = str;
        System.arraycopy(strArr, 0, strArr4, 1, strArr.length);
        System.arraycopy(strArr2, 0, strArr4, strArr.length + 1, strArr2.length);
        System.arraycopy(strArr3, 0, strArr4, strArr.length + 1 + strArr2.length, strArr3.length);
        return strArr4;
    }

    public static String sqlCreateTable(String str, Object[] objArr) {
        if (str != null && objArr != null) {
            Object obj = objArr[0];
            Class<?> cls = obj.getClass();
            try {
                Method supportedMethod = ReflectTool.getSupportedMethod(cls, "getColumnName", null);
                Method supportedMethod2 = ReflectTool.getSupportedMethod(cls, "getDataType", null);
                StringBuilder sb2 = new StringBuilder("create Table ".concat(str));
                String strM43038a = m43038a(supportedMethod, supportedMethod2, obj);
                if (strM43038a != null) {
                    sb2.append(" (".concat(strM43038a));
                    int length = objArr.length;
                    for (int i10 = 1; i10 < length; i10++) {
                        sb2.append(SystemInfoUtil.COMMA);
                        sb2.append(m43038a(supportedMethod, supportedMethod2, objArr[i10]));
                    }
                    sb2.append(")");
                    return sb2.toString();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    public static String sqlDropTable(String str) {
        return "drop table if exists " + str;
    }

    /* JADX INFO: renamed from: a */
    public static String m43037a(Method method, Object obj) {
        try {
            return (String) method.invoke(obj, null);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
            return null;
        } catch (IllegalArgumentException e11) {
            e11.printStackTrace();
            return null;
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
