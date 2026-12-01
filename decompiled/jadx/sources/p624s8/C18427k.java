package p624s8;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: s8.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C18427k implements InterfaceC18425i {

    /* JADX INFO: renamed from: c */
    public final Map<String, List<InterfaceC18426j>> f93999c;

    /* JADX INFO: renamed from: d */
    public volatile Map<String, String> f94000d;

    /* JADX INFO: renamed from: s8.k$a */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final String f94001d;

        /* JADX INFO: renamed from: e */
        public static final Map<String, List<InterfaceC18426j>> f94002e;

        /* JADX INFO: renamed from: a */
        public boolean f94003a = true;

        /* JADX INFO: renamed from: b */
        public Map<String, List<InterfaceC18426j>> f94004b = f94002e;

        /* JADX INFO: renamed from: c */
        public boolean f94005c = true;

        static {
            String strM89419b = m89419b();
            f94001d = strM89419b;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strM89419b)) {
                map.put("User-Agent", Collections.singletonList(new b(strM89419b)));
            }
            f94002e = Collections.unmodifiableMap(map);
        }

        /* JADX INFO: renamed from: b */
        public static String m89419b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: a */
        public C18427k m89420a() {
            this.f94003a = true;
            return new C18427k(this.f94004b);
        }
    }

    /* JADX INFO: renamed from: s8.k$b */
    public static final class b implements InterfaceC18426j {

        /* JADX INFO: renamed from: a */
        public final String f94006a;

        public b(String str) {
            this.f94006a = str;
        }

        @Override // p624s8.InterfaceC18426j
        /* JADX INFO: renamed from: a */
        public String mo89416a() {
            return this.f94006a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f94006a.equals(((b) obj).f94006a);
            }
            return false;
        }

        public int hashCode() {
            return this.f94006a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f94006a + "'}";
        }
    }

    public C18427k(Map<String, List<InterfaceC18426j>> map) {
        this.f93999c = Collections.unmodifiableMap(map);
    }

    @Override // p624s8.InterfaceC18425i
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo89415a() {
        if (this.f94000d == null) {
            synchronized (this) {
                try {
                    if (this.f94000d == null) {
                        this.f94000d = Collections.unmodifiableMap(m89418c());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f94000d;
    }

    /* JADX INFO: renamed from: b */
    public final String m89417b(List<InterfaceC18426j> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strMo89416a = list.get(i10).mo89416a();
            if (!TextUtils.isEmpty(strMo89416a)) {
                sb2.append(strMo89416a);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, String> m89418c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<InterfaceC18426j>> entry : this.f93999c.entrySet()) {
            String strM89417b = m89417b(entry.getValue());
            if (!TextUtils.isEmpty(strM89417b)) {
                map.put(entry.getKey(), strM89417b);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18427k) {
            return this.f93999c.equals(((C18427k) obj).f93999c);
        }
        return false;
    }

    public int hashCode() {
        return this.f93999c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f93999c + '}';
    }
}
