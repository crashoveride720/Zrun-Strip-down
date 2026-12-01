package p722x6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: x6.n */
/* JADX INFO: loaded from: classes.dex */
public final class C20084n {

    /* JADX INFO: renamed from: b */
    public static final b f99682b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final C20084n f99683c = new a().m95229b();

    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> f99684a;

    /* JADX WARN: Multi-variable type inference failed */
    public C20084n(Map<String, ? extends List<String>> map) {
        this.f99684a = map;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, List<String>> m95225b() {
        return this.f99684a;
    }

    /* JADX INFO: renamed from: c */
    public final String m95226c(String str) {
        Map<String, List<String>> map = this.f99684a;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List<String> list = map.get(lowerCase);
        if (list != null) {
            return (String) C20771a0.m97545k0(list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final a m95227d() {
        return new a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20084n) && C15526s.m79938b(this.f99684a, ((C20084n) obj).f99684a);
    }

    public int hashCode() {
        return this.f99684a.hashCode();
    }

    public String toString() {
        return "NetworkHeaders(data=" + this.f99684a + ')';
    }

    /* JADX INFO: renamed from: x6.n$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        public b() {
        }
    }

    public /* synthetic */ C20084n(Map map, C15509j c15509j) {
        this(map);
    }

    /* JADX INFO: renamed from: x6.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<String>> f99685a;

        public a(C20084n c20084n) {
            Map map = c20084n.f99684a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), C20771a0.m97517F0((Collection) entry.getValue()));
            }
            this.f99685a = linkedHashMap;
        }

        /* JADX INFO: renamed from: a */
        public final a m95228a(String str, String str2) {
            Map<String, List<String>> map = this.f99685a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            List<String> arrayList = map.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(lowerCase, arrayList);
            }
            arrayList.add(str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C20084n m95229b() {
            return new C20084n(C20795m0.m97655u(this.f99685a), null);
        }

        /* JADX INFO: renamed from: c */
        public final a m95230c(String str, String str2) {
            Map<String, List<String>> map = this.f99685a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            map.put(lowerCase, C20803r.m97730q(str2));
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final a m95231d(String str, List<String> list) {
            Map<String, List<String>> map = this.f99685a;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            map.put(lowerCase, C20771a0.m97517F0(list));
            return this;
        }

        public a() {
            this.f99685a = new LinkedHashMap();
        }
    }
}
