package p683vj;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p687vo.C19614g0;

/* JADX INFO: renamed from: vj.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C19535i<V> extends HashMap<String, V> {
    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m93755a(String str) {
        return super.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public V m93756b(String str) {
        String strSubstring;
        if (str == null) {
            return null;
        }
        V v10 = (V) super.get(str);
        if (v10 != null) {
            return v10;
        }
        int iM93917l0 = C19614g0.m93917l0(str, '?', 0, false, 6, null);
        if (iM93917l0 > 0) {
            strSubstring = str.substring(0, iM93917l0);
            v10 = (V) super.get(strSubstring);
            if (v10 != null) {
                return v10;
            }
        } else {
            strSubstring = null;
        }
        for (String str2 : keySet()) {
            if (str2 != null && C19614g0.m93895a0(str2, "\\", false, 2, null)) {
                Pattern patternCompile = Pattern.compile(str2);
                if (patternCompile.matcher(str).find()) {
                    return (V) super.get(str2);
                }
                if (strSubstring != null && patternCompile.matcher(str).find()) {
                    return (V) super.get(str2);
                }
            }
        }
        return v10;
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ Set<Map.Entry<String, Object>> m93757c() {
        return super.entrySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return m93755a((String) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ Set<String> m93758d() {
        return super.keySet();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, V>> entrySet() {
        return (Set<Map.Entry<String, V>>) m93757c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public /* bridge */ Object m93759f(String str, Object obj) {
        return super.getOrDefault(str, obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V get(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return m93756b((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj == null ? true : obj instanceof String) ? obj2 : m93759f((String) obj, obj2);
    }

    /* JADX INFO: renamed from: i */
    public /* bridge */ int m93760i() {
        return super.size();
    }

    /* JADX INFO: renamed from: j */
    public /* bridge */ Collection<Object> m93761j() {
        return super.values();
    }

    /* JADX INFO: renamed from: k */
    public /* bridge */ Object m93762k(String str) {
        return super.remove(str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return m93758d();
    }

    /* JADX INFO: renamed from: l */
    public /* bridge */ boolean m93763l(String str, Object obj) {
        return super.remove(str, obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V remove(Object obj) {
        if (obj == null ? true : obj instanceof String) {
            return (V) m93762k((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return m93760i();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) m93761j();
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj == null ? true : obj instanceof String) {
            return m93763l((String) obj, obj2);
        }
        return false;
    }
}
