package p406j5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import p451l5.InterfaceC15633b;
import p474m5.InterfaceC15907c;
import p507o5.C16649a;

/* JADX INFO: renamed from: j5.p */
/* JADX INFO: loaded from: classes.dex */
public final class C14772p {

    /* JADX INFO: renamed from: e */
    public static final b f80479e = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f80480a;

    /* JADX INFO: renamed from: b */
    public final Map<String, a> f80481b;

    /* JADX INFO: renamed from: c */
    public final Set<c> f80482c;

    /* JADX INFO: renamed from: d */
    public final Set<d> f80483d;

    /* JADX INFO: renamed from: j5.p$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f80492a;

        /* JADX INFO: renamed from: b */
        public final String f80493b;

        /* JADX INFO: renamed from: c */
        public final String f80494c;

        /* JADX INFO: renamed from: d */
        public final List<String> f80495d;

        /* JADX INFO: renamed from: e */
        public final List<String> f80496e;

        public c(String str, String str2, String str3, List<String> list, List<String> list2) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            list.getClass();
            list2.getClass();
            this.f80492a = str;
            this.f80493b = str2;
            this.f80494c = str3;
            this.f80495d = list;
            this.f80496e = list2;
        }

        public boolean equals(Object obj) {
            return C14773q.m76566d(this, obj);
        }

        public int hashCode() {
            return C14773q.m76571i(this);
        }

        public String toString() {
            return C14773q.m76577o(this);
        }
    }

    public C14772p(String str, Map<String, a> map, Set<c> set, Set<d> set2) {
        str.getClass();
        map.getClass();
        set.getClass();
        this.f80480a = str;
        this.f80481b = map;
        this.f80482c = set;
        this.f80483d = set2;
    }

    /* JADX INFO: renamed from: a */
    public static final C14772p m76559a(InterfaceC15907c interfaceC15907c, String str) {
        return f80479e.m76562b(interfaceC15907c, str);
    }

    public boolean equals(Object obj) {
        return C14773q.m76568f(this, obj);
    }

    public int hashCode() {
        return C14773q.m76573k(this);
    }

    public String toString() {
        return C14773q.m76579q(this);
    }

    /* JADX INFO: renamed from: j5.p$a */
    public static final class a {

        /* JADX INFO: renamed from: h */
        public static final C21723a f80484h = new C21723a(null);

        /* JADX INFO: renamed from: a */
        public final String f80485a;

        /* JADX INFO: renamed from: b */
        public final String f80486b;

        /* JADX INFO: renamed from: c */
        public final boolean f80487c;

        /* JADX INFO: renamed from: d */
        public final int f80488d;

        /* JADX INFO: renamed from: e */
        public final String f80489e;

        /* JADX INFO: renamed from: f */
        public final int f80490f;

        /* JADX INFO: renamed from: g */
        public final int f80491g;

        public a(String str, String str2, boolean z10, int i10, String str3, int i11) {
            str.getClass();
            str2.getClass();
            this.f80485a = str;
            this.f80486b = str2;
            this.f80487c = z10;
            this.f80488d = i10;
            this.f80489e = str3;
            this.f80490f = i11;
            this.f80491g = C14770n.m76550a(str2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m76560a() {
            return this.f80488d > 0;
        }

        public boolean equals(Object obj) {
            return C14773q.m76565c(this, obj);
        }

        public int hashCode() {
            return C14773q.m76570h(this);
        }

        public String toString() {
            return C14773q.m76576n(this);
        }

        /* JADX INFO: renamed from: j5.p$a$a, reason: collision with other inner class name */
        public static final class C21723a {
            public /* synthetic */ C21723a(C15509j c15509j) {
                this();
            }

            public C21723a() {
            }
        }
    }

    /* JADX INFO: renamed from: j5.p$d */
    public static final class d {

        /* JADX INFO: renamed from: e */
        public static final a f80497e = new a(null);

        /* JADX INFO: renamed from: a */
        public final String f80498a;

        /* JADX INFO: renamed from: b */
        public final boolean f80499b;

        /* JADX INFO: renamed from: c */
        public final List<String> f80500c;

        /* JADX INFO: renamed from: d */
        public List<String> f80501d;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
        public d(String str, boolean z10, List<String> list, List<String> list2) {
            str.getClass();
            list.getClass();
            list2.getClass();
            this.f80498a = str;
            this.f80499b = z10;
            this.f80500c = list;
            this.f80501d = list2;
            List<String> arrayList = list2;
            if (arrayList.isEmpty()) {
                int size = list.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add("ASC");
                }
            }
            this.f80501d = (List) arrayList;
        }

        public boolean equals(Object obj) {
            return C14773q.m76567e(this, obj);
        }

        public int hashCode() {
            return C14773q.m76572j(this);
        }

        public String toString() {
            return C14773q.m76578p(this);
        }

        /* JADX INFO: renamed from: j5.p$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }

        public d(String str, boolean z10, List<String> list) {
            str.getClass();
            list.getClass();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add("ASC");
            }
            this(str, z10, list, arrayList);
        }
    }

    /* JADX INFO: renamed from: j5.p$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C14772p m76561a(InterfaceC15633b interfaceC15633b, String str) {
            interfaceC15633b.getClass();
            str.getClass();
            return C14770n.m76556g(interfaceC15633b, str);
        }

        /* JADX INFO: renamed from: b */
        public final C14772p m76562b(InterfaceC15907c interfaceC15907c, String str) {
            interfaceC15907c.getClass();
            str.getClass();
            return m76561a(new C16649a(interfaceC15907c), str);
        }

        public b() {
        }
    }
}
