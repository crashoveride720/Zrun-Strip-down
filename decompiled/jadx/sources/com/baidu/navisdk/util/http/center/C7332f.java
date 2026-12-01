package com.baidu.navisdk.util.http.center;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C7332f {

    /* JADX INFO: renamed from: a */
    private final String f35027a;

    /* JADX INFO: renamed from: b */
    private boolean f35028b;

    /* JADX INFO: renamed from: c */
    private EnumC7342p f35029c;

    /* JADX INFO: renamed from: d */
    private boolean f35030d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7340n f35031e;

    /* JADX INFO: renamed from: f */
    private final HashMap<String, String> f35032f;

    /* JADX INFO: renamed from: g */
    private final HashMap<String, String> f35033g;

    /* JADX INFO: renamed from: h */
    private JSONObject f35034h;

    /* JADX INFO: renamed from: i */
    private final HashMap<String, File> f35035i;

    /* JADX INFO: renamed from: j */
    private boolean f35036j;

    /* JADX INFO: renamed from: k */
    private InterfaceC7338l f35037k;

    private C7332f(String str) {
        this.f35027a = str;
        this.f35029c = EnumC7342p.JAVA;
        this.f35032f = new HashMap<>();
        this.f35033g = new HashMap<>();
        this.f35034h = new JSONObject();
        this.f35035i = new HashMap<>();
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC7338l m38555d() {
        return this.f35037k;
    }

    /* JADX INFO: renamed from: e */
    public final HashMap<String, String> m38556e() {
        return this.f35032f;
    }

    /* JADX INFO: renamed from: f */
    public final HashMap<String, String> m38557f() {
        return this.f35033g;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m38558g() {
        return this.f35030d;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC7340n m38559h() {
        return this.f35031e;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m38560i() {
        return this.f35028b;
    }

    /* JADX INFO: renamed from: j */
    public final String m38561j() {
        return this.f35027a;
    }

    public String toString() {
        return "BNHttpRequest(url='" + this.f35027a + "', sync=" + this.f35028b + ", encodeType=" + this.f35029c + ", removeBackslash=" + this.f35030d + ", sign=" + this.f35031e + ", paramGetMap=" + this.f35032f + ", paramPostMap=" + this.f35033g + ", json=" + this.f35034h + ", fileMap=" + this.f35035i + ", fromJsonBuilder=" + this.f35036j + ", handler=" + this.f35037k + ')';
    }

    /* JADX INFO: renamed from: b */
    public final HashMap<String, File> m38553b() {
        return this.f35035i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m38554c() {
        return this.f35036j;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC7342p m38552a() {
        return this.f35029c;
    }

    public /* synthetic */ C7332f(String str, C15509j c15509j) {
        this(str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.f$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f35038a;

        /* JADX INFO: renamed from: b */
        private EnumC7342p f35039b;

        /* JADX INFO: renamed from: c */
        private InterfaceC7340n f35040c;

        /* JADX INFO: renamed from: d */
        private boolean f35041d;

        /* JADX INFO: renamed from: e */
        private final HashMap<String, String> f35042e;

        /* JADX INFO: renamed from: f */
        private final HashMap<String, String> f35043f;

        /* JADX INFO: renamed from: g */
        private final HashMap<String, File> f35044g;

        /* JADX INFO: renamed from: h */
        private InterfaceC7338l f35045h;

        /* JADX INFO: renamed from: i */
        private boolean f35046i;

        public a(String str) {
            str.getClass();
            this.f35038a = str;
            this.f35039b = EnumC7342p.JAVA;
            this.f35042e = new HashMap<>();
            this.f35043f = new HashMap<>();
            this.f35044g = new HashMap<>();
        }

        /* JADX INFO: renamed from: a */
        public final C7332f m38568a() {
            C7332f c7332f = new C7332f(this.f35038a, null);
            c7332f.f35029c = this.f35039b;
            c7332f.f35031e = this.f35040c;
            c7332f.f35028b = this.f35041d;
            c7332f.m38556e().putAll(this.f35042e);
            c7332f.m38557f().putAll(this.f35043f);
            c7332f.m38553b().putAll(this.f35044g);
            c7332f.f35037k = this.f35045h;
            c7332f.f35030d = this.f35046i;
            c7332f.f35036j = false;
            return c7332f;
        }

        /* JADX INFO: renamed from: b */
        public final a m38569b(Map<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    HashMap<String, String> map2 = this.f35042e;
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m38571c(Map<String, String> map) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    HashMap<String, String> map2 = this.f35043f;
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    map2.put(key, value);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m38570b(boolean z10) {
            this.f35041d = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38567a(boolean z10) {
            this.f35046i = z10;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38563a(InterfaceC7340n interfaceC7340n) {
            this.f35040c = interfaceC7340n;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38565a(String str, File file) {
            if (file != null) {
                if (str != null && str.length() != 0) {
                    this.f35044g.put(str, file);
                    return this;
                }
                this.f35044g.put("default", file);
            }
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38562a(InterfaceC7338l interfaceC7338l) {
            this.f35045h = interfaceC7338l;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38564a(EnumC7342p enumC7342p) {
            enumC7342p.getClass();
            this.f35039b = enumC7342p;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m38566a(Map<String, ? extends File> map) {
            if (map != null) {
                for (Map.Entry<String, ? extends File> entry : map.entrySet()) {
                    m38565a(entry.getKey(), entry.getValue());
                }
            }
            return this;
        }
    }
}
