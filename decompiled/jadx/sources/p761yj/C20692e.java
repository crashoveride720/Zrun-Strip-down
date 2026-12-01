package p761yj;

import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;

/* JADX INFO: renamed from: yj.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C20692e {
    /* JADX INFO: renamed from: d */
    public static final Class<?> m97288d(String str) {
        if (!C19614g0.m93893Z(str, '.', false, 2, null)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            int iM93927r0 = C19614g0.m93927r0(str, '.', 0, false, 6, null);
            return m97288d(new StringBuilder(str).replace(iM93927r0, iM93927r0 + 1, "$").toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m97289e(String str, String str2) {
        return C15526s.m79938b(m97290f(str), m97290f(str2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca A[RETURN] */
    /* JADX INFO: renamed from: f */
    public static final String m97290f(String str) {
        switch (str) {
            case "java.lang.Integer":
                return "kotlin.Int";
            case "double":
                return "kotlin.Double";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Long":
                return "kotlin.Long";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.String":
                return "kotlin.String";
            default:
                return str;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: g */
    public static final Object m97291g(String str, String str2) {
        switch (str.hashCode()) {
            case -2133280414:
                if (str.equals("kotlin.Int")) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                return null;
            case -1707381259:
                if (str.equals("kotlin.Byte")) {
                    return Byte.valueOf(Byte.parseByte(str2));
                }
                return null;
            case -1707368381:
                if (str.equals("kotlin.Char") && str2.length() > 0) {
                    return Character.valueOf(str2.charAt(0));
                }
                return null;
            case -1707093143:
                if (str.equals("kotlin.Long")) {
                    return Long.valueOf(Long.parseLong(str2));
                }
                return null;
            case -1385909489:
                if (str.equals("kotlin.Float")) {
                    return Float.valueOf(Float.parseFloat(str2));
                }
                return null;
            case -1374022353:
                if (str.equals("kotlin.Short")) {
                    return Short.valueOf(Short.parseShort(str2));
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return Double.valueOf(Double.parseDouble(str2));
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return Float.valueOf(Float.parseFloat(str2));
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return Short.valueOf(Short.parseShort(str2));
                }
                return null;
            case -67829378:
                if (str.equals("kotlin.Double")) {
                    return Double.valueOf(Double.parseDouble(str2));
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return Integer.valueOf(Integer.parseInt(str2));
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return Byte.valueOf(Byte.parseByte(str2));
                }
                return null;
            case 3052374:
                if (str.equals("char") && str2.length() > 0) {
                    return Character.valueOf(str2.charAt(0));
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return Long.valueOf(Long.parseLong(str2));
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return Boolean.valueOf(Boolean.parseBoolean(str2));
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return Float.valueOf(Float.parseFloat(str2));
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return Short.valueOf(Short.parseShort(str2));
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character") && str2.length() > 0) {
                    return Character.valueOf(str2.charAt(0));
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return Boolean.valueOf(Boolean.parseBoolean(str2));
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return Byte.valueOf(Byte.parseByte(str2));
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return Long.valueOf(Long.parseLong(str2));
                }
                return null;
            case 411999259:
                if (str.equals("kotlin.Boolean")) {
                    return Boolean.valueOf(Boolean.parseBoolean(str2));
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return Double.valueOf(Double.parseDouble(str2));
                }
                return null;
            default:
                return null;
        }
    }
}
