package com.google.android.gms.internal.consent_sdk;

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

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.eh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9834eh {

    /* JADX INFO: renamed from: a */
    public static final char[] f61745a;

    static {
        char[] cArr = new char[80];
        f61745a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static String m58989a(InterfaceC9792ch interfaceC9792ch, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(str);
        m58992d(interfaceC9792ch, sb2, 0);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m58990b(StringBuilder sb2, int i10, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m58990b(sb2, i10, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m58990b(sb2, i10, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        m58991c(i10, sb2);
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
            AbstractC10192we abstractC10192we = AbstractC10192we.f62167b;
            sb2.append(C10215xh.m59455a(new C10152ue(((String) obj).getBytes(C9833eg.f61743a))));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC10192we) {
            sb2.append(": \"");
            sb2.append(C10215xh.m59455a((AbstractC10192we) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof AbstractC10233yf) {
            sb2.append(" {");
            m58992d((AbstractC10233yf) obj, sb2, i10 + 2);
            sb2.append("\n");
            m58991c(i10, sb2);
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
        m58990b(sb2, i12, "key", entry.getKey());
        m58990b(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        m58991c(i10, sb2);
        sb2.append("}");
    }

    /* JADX INFO: renamed from: c */
    public static void m58991c(int i10, StringBuilder sb2) {
        while (i10 > 0) {
            int i11 = 80;
            if (i10 <= 80) {
                i11 = i10;
            }
            sb2.append(f61745a, 0, i11);
            i10 -= i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    /* JADX INFO: renamed from: d */
    public static void m58992d(InterfaceC9792ch interfaceC9792ch, StringBuilder sb2, int i10) {
        int i11;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = interfaceC9792ch.getClass().getDeclaredMethods();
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
                m58990b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 4), AbstractC10233yf.m59477q(method2, interfaceC9792ch, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m58990b(sb2, i10, strSubstring.substring(0, strSubstring.length() - 3), AbstractC10233yf.m59477q(method, interfaceC9792ch, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM59477q = AbstractC10233yf.m59477q(method4, interfaceC9792ch, new Object[0]);
                    if (method5 == null) {
                        if (objM59477q instanceof Boolean) {
                            if (((Boolean) objM59477q).booleanValue()) {
                                m58990b(sb2, i10, strSubstring, objM59477q);
                            }
                        } else if (objM59477q instanceof Integer) {
                            if (((Integer) objM59477q).intValue() != 0) {
                                m58990b(sb2, i10, strSubstring, objM59477q);
                            }
                        } else if (objM59477q instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM59477q).floatValue()) != 0) {
                                m58990b(sb2, i10, strSubstring, objM59477q);
                            }
                        } else if (!(objM59477q instanceof Double)) {
                            if (objM59477q instanceof String) {
                                zEquals = objM59477q.equals("");
                            } else if (objM59477q instanceof AbstractC10192we) {
                                zEquals = objM59477q.equals(AbstractC10192we.f62167b);
                            } else if (objM59477q instanceof InterfaceC9792ch) {
                                if (objM59477q != ((InterfaceC9792ch) objM59477q).mo58958K0()) {
                                    m58990b(sb2, i10, strSubstring, objM59477q);
                                }
                            } else if (!(objM59477q instanceof Enum) || ((Enum) objM59477q).ordinal() != 0) {
                                m58990b(sb2, i10, strSubstring, objM59477q);
                            }
                            if (!zEquals) {
                                m58990b(sb2, i10, strSubstring, objM59477q);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objM59477q).doubleValue()) != 0) {
                            m58990b(sb2, i10, strSubstring, objM59477q);
                        }
                    } else if (((Boolean) AbstractC10233yf.m59477q(method5, interfaceC9792ch, new Object[0])).booleanValue()) {
                        m58990b(sb2, i10, strSubstring, objM59477q);
                    }
                }
            }
            i11 = 3;
        }
        if (interfaceC9792ch instanceof AbstractC10193wf) {
            Iterator itM59335f = ((AbstractC10193wf) interfaceC9792ch).zzb.m59335f();
            if (itM59335f.hasNext()) {
                throw null;
            }
        }
        C9814di c9814di = ((AbstractC10233yf) interfaceC9792ch).zzc;
        if (c9814di != null) {
            c9814di.m58966g(sb2, i10);
        }
    }
}
