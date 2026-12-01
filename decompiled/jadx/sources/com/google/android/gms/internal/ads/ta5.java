package com.google.android.gms.internal.ads;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ta5 {

    /* JADX INFO: renamed from: a */
    public static final char[] f56914a;

    static {
        char[] cArr = new char[80];
        f56914a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static String m56063a(ra5 ra5Var, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m56065c(ra5Var, sb2, 0);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m56064b(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m56064b(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m56064b(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m56066d(i10, sb2);
        if (!str.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Character.toLowerCase(str.charAt(0)));
            for (int i11 = 1; i11 < str.length(); i11++) {
                char cCharAt = str.charAt(i11);
                if (Character.isUpperCase(cCharAt)) {
                    sb3.append(JNISearchConst.LAYER_ID_DIVIDER);
                }
                sb3.append(Character.toLowerCase(cCharAt));
            }
            str = sb3.toString();
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(pb5.m54212b((String) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof c85) {
            sb2.append(": \"");
            String[] strArr = pb5.f54372a;
            sb2.append(pb5.m54211a(((c85) obj).m47695e()));
            sb2.append('\"');
            return;
        }
        if (obj instanceof l95) {
            sb2.append(" {");
            m56065c((l95) obj, sb2, i10 + 2);
            sb2.append("\n");
            m56066d(i10, sb2);
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj);
            return;
        }
        int i12 = i10 + 2;
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        m56064b(sb2, i12, "key", entry.getKey());
        m56064b(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        m56066d(i10, sb2);
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX INFO: renamed from: c */
    public static void m56065c(ra5 ra5Var, StringBuilder sb2, int i10) {
        int i11;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = ra5Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i12 = 0;
        while (true) {
            i11 = 3;
            if (i12 >= length) {
                break;
            }
            Method method3 = declaredMethods[i12];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i12++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i11);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                m56064b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), l95.m52185s(method2, ra5Var, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m56064b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), l95.m52185s(method, ra5Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM52185s = l95.m52185s(method4, ra5Var, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) l95.m52185s(method5, ra5Var, new Object[0])).booleanValue();
                    } else if (objM52185s instanceof Boolean) {
                        if (((Boolean) objM52185s).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objM52185s instanceof Integer) {
                        if (((Integer) objM52185s).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objM52185s instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objM52185s).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objM52185s instanceof Double)) {
                        if (objM52185s instanceof String) {
                            zEquals = objM52185s.equals("");
                        } else if (objM52185s instanceof c85) {
                            zEquals = objM52185s.equals(c85.f45180b);
                        } else if (!(objM52185s instanceof ra5) ? !((objM52185s instanceof Enum) && ((Enum) objM52185s).ordinal() == 0) : objM52185s != ((ra5) objM52185s).mo52208h()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objM52185s).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        m56064b(sb2, i10, strSubstring, objM52185s);
                    }
                }
            }
            i11 = 3;
        }
        if (ra5Var instanceof f95) {
            Iterator itM58172c = ((f95) ra5Var).zza.m58172c();
            while (itM58172c.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itM58172c.next();
                int i13 = ((g95) entry2.getKey()).f48232a;
                StringBuilder sb3 = new StringBuilder(String.valueOf(i13).length() + 2);
                sb3.append("[");
                sb3.append(i13);
                sb3.append("]");
                m56064b(sb2, i10, sb3.toString(), entry2.getValue());
            }
        }
        ub5 ub5Var = ((l95) ra5Var).zzt;
        if (ub5Var != null) {
            ub5Var.m56507j(sb2, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m56066d(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f56914a, 0, i11);
            i10 -= i11;
        }
    }
}
