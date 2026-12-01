package com.baidu.navisdk.util.http.center;

import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7334h {
    /* JADX INFO: renamed from: a */
    public static String m38575a(HashMap<String, String> map, InterfaceC7340n interfaceC7340n, EnumC7342p enumC7342p) {
        if (interfaceC7340n == null) {
            return "";
        }
        EnumC7341o enumC7341oMo32410a = interfaceC7340n.mo32410a();
        String strM38576a = m38576a(map, enumC7342p);
        if (enumC7341oMo32410a != null) {
            if (!TextUtils.isEmpty(enumC7341oMo32410a.m38585a())) {
                strM38576a = enumC7341oMo32410a.m38585a() + strM38576a;
            }
            if (!TextUtils.isEmpty(enumC7341oMo32410a.m38586b())) {
                strM38576a = strM38576a + enumC7341oMo32410a.m38586b();
            }
        }
        String strMo32411a = interfaceC7340n.mo32411a(strM38576a);
        if (!TextUtils.isEmpty(strMo32411a)) {
            return strMo32411a;
        }
        Object objM38572a = m38572a("com.baidu.platform.comapi.util.URLEncodeUtils", "getMD5String", new Class[]{String.class}, new Object[]{strM38576a});
        return objM38572a != null ? (String) objM38572a : "";
    }

    /* JADX INFO: renamed from: b */
    public static String m38579b(HashMap<String, String> map, EnumC7342p enumC7342p) {
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append(entry.getKey());
                sb2.append("=");
                sb2.append(m38573a(enumC7342p, entry.getValue()));
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38580b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: a */
    public static String m38573a(EnumC7342p enumC7342p, String str) {
        if (enumC7342p != null) {
            if (enumC7342p.equals(EnumC7342p.JAVA)) {
                try {
                    return URLEncoder.encode(str, "UTF-8");
                } catch (UnsupportedEncodingException e10) {
                    e10.printStackTrace();
                    return str;
                }
            }
            if (enumC7342p.equals(EnumC7342p.ENGINE)) {
                Object objM38572a = m38572a("com.baidu.platform.comapi.util.URLEncodeUtils", "urlEncode", new Class[]{String.class}, new Object[]{str});
                if (objM38572a instanceof String) {
                    return (String) objM38572a;
                }
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static String m38576a(HashMap<String, String> map, EnumC7342p enumC7342p) {
        Iterator<String> it = map.keySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < arrayList.size()) {
            String str = (String) arrayList.get(i10);
            sb2.append(str);
            sb2.append("=");
            sb2.append(m38573a(enumC7342p, map.get(str)));
            i10++;
            if (i10 < arrayList.size()) {
                sb2.append("&");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static Object m38572a(String str, String str2, Class<?>[] clsArr, Object[] objArr) {
        try {
            Method method = Class.forName(str).getMethod(str2, clsArr);
            if (method != null) {
                return method.invoke(null, objArr);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m38578a() {
        if (m38580b()) {
            C3552j.m15396a("Expected to run on UI thread!");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m38577a(List<? extends InterfaceC7339m> list, boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        for (InterfaceC7339m interfaceC7339m : list) {
            String strM38574a = z10 ? m38574a(interfaceC7339m.mo38582a()) : interfaceC7339m.mo38582a();
            String strMo38583b = interfaceC7339m.mo38583b();
            if (strMo38583b == null) {
                strMo38583b = "";
            } else if (z10) {
                strMo38583b = m38574a(strMo38583b);
            }
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append(strM38574a);
            sb2.append("=");
            sb2.append(strMo38583b);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m38574a(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}
