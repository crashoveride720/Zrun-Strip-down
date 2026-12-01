package com.baidu.navisdk.apicenter;

import com.baidu.navisdk.util.common.C7267h0;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p743y0.C20363a;

/* JADX INFO: renamed from: com.baidu.navisdk.apicenter.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4323a {

    /* JADX INFO: renamed from: k */
    private static final Object f21234k = new Object();

    /* JADX INFO: renamed from: l */
    private static int f21235l;

    /* JADX INFO: renamed from: m */
    private static C4323a f21236m;

    /* JADX INFO: renamed from: a */
    private String f21237a;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f21238b;

    /* JADX INFO: renamed from: c */
    private int f21239c;

    /* JADX INFO: renamed from: d */
    private Object f21240d;

    /* JADX INFO: renamed from: e */
    private Object f21241e;

    /* JADX INFO: renamed from: f */
    private Object f21242f;

    /* JADX INFO: renamed from: g */
    private Object f21243g;

    /* JADX INFO: renamed from: h */
    private C20363a<String, Object> f21244h;

    /* JADX INFO: renamed from: i */
    C4323a f21245i;

    /* JADX INFO: renamed from: j */
    InterfaceC4329g f21246j;

    /* JADX INFO: renamed from: g */
    public static C4323a m19121g() {
        synchronized (f21234k) {
            try {
                C4323a c4323a = f21236m;
                if (c4323a == null) {
                    return new C4323a();
                }
                f21236m = c4323a.f21245i;
                c4323a.f21245i = null;
                f21235l--;
                return c4323a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public <T> T m19128a(String str, T t10) {
        T t11;
        str.getClass();
        switch (str) {
            case "paramA":
                t11 = (T) this.f21240d;
                break;
            case "paramB":
                t11 = (T) this.f21241e;
                break;
            case "paramC":
                t11 = (T) this.f21242f;
                break;
            case "paramD":
                t11 = (T) this.f21243g;
                break;
            default:
                C20363a<String, Object> c20363a = this.f21244h;
                if (c20363a != null) {
                    t11 = (T) c20363a.get(str);
                    break;
                } else {
                    t11 = null;
                    break;
                }
                break;
        }
        return t11 == null ? t10 : t11;
    }

    /* JADX INFO: renamed from: b */
    public C4323a m19132b(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "paramA":
                this.f21240d = obj;
                break;
            case "paramB":
                this.f21241e = obj;
                break;
            case "paramC":
                this.f21242f = obj;
                break;
            case "paramD":
                this.f21243g = obj;
                break;
            default:
                if (this.f21244h == null) {
                    this.f21244h = new C20363a<>();
                }
                this.f21244h.put(str, obj);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m19137c() {
        C20363a<String, Object> c20363a = this.f21244h;
        if (c20363a != null) {
            c20363a.clear();
        }
        this.f21239c = 0;
        this.f21240d = null;
        this.f21241e = null;
        this.f21242f = null;
        this.f21243g = null;
        this.f21245i = null;
        this.f21246j = null;
        this.f21237a = null;
        this.f21238b = null;
        synchronized (f21234k) {
            try {
                int i10 = f21235l;
                if (i10 < 50) {
                    this.f21245i = f21236m;
                    f21236m = this;
                    f21235l = i10 + 1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C4323a m19138d(Object obj) {
        return m19132b("paramD", obj);
    }

    /* JADX INFO: renamed from: e */
    public C4323a m19141e(String str) {
        this.f21237a = str;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public int m19143f() {
        return this.f21239c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Api{target=");
        sb2.append(this.f21237a);
        if (this.f21238b != null) {
            sb2.append("targets=");
            sb2.append(Arrays.toString(this.f21238b.toArray()));
        }
        sb2.append(", what=");
        sb2.append(this.f21239c);
        sb2.append(", apiCenter=");
        sb2.append(this.f21246j);
        sb2.append(", paramA=");
        sb2.append(this.f21240d);
        sb2.append(", paramB=");
        sb2.append(this.f21241e);
        sb2.append(", paramC=");
        sb2.append(this.f21242f);
        sb2.append(", paramD=");
        sb2.append(this.f21243g);
        sb2.append(", moreParams=");
        C20363a<String, Object> c20363a = this.f21244h;
        sb2.append(c20363a == null ? "null" : c20363a.toString());
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<String> m19142e() {
        return this.f21238b;
    }

    /* JADX INFO: renamed from: d */
    public String m19139d() {
        return this.f21237a;
    }

    /* JADX INFO: renamed from: d */
    public String m19140d(String str) {
        return m19129a(str, (String) null);
    }

    /* JADX INFO: renamed from: c */
    public int m19135c(String str) {
        return m19122a(str, 0);
    }

    /* JADX INFO: renamed from: c */
    public C4323a m19136c(Object obj) {
        return m19132b("paramC", obj);
    }

    /* JADX INFO: renamed from: a */
    public C4323a m19123a(int i10) {
        this.f21239c = i10;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4323a m19124a(Object obj) {
        return m19132b("paramA", obj);
    }

    /* JADX INFO: renamed from: a */
    public <T> T m19127a(String str) {
        return (T) m19128a(str, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public C4323a m19125a(String... strArr) {
        if (strArr != null) {
            if (this.f21238b == null) {
                this.f21238b = new ArrayList<>(strArr.length);
            }
            Collections.addAll(this.f21238b, strArr);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4323a m19131b(Object obj) {
        return m19132b("paramB", obj);
    }

    /* JADX INFO: renamed from: b */
    public boolean m19134b(String str) {
        return m19130a(str, false);
    }

    /* JADX INFO: renamed from: a */
    public int m19122a(String str, int i10) {
        return ((Integer) m19128a(str, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: b */
    public void m19133b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Api", "post --> api = " + this + ", mApiCenter = " + this.f21246j);
            C7267h0.m38095a(this.f21246j, "mApiCenter could not be null!");
        }
        InterfaceC4329g interfaceC4329g = this.f21246j;
        if (interfaceC4329g != null) {
            interfaceC4329g.mo19147a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public String m19129a(String str, String str2) {
        return (String) m19128a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m19130a(String str, boolean z10) {
        return ((Boolean) m19128a(str, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static C4323a m19120a(InterfaceC4329g interfaceC4329g) {
        C4323a c4323aM19121g = m19121g();
        c4323aM19121g.f21246j = interfaceC4329g;
        return c4323aM19121g;
    }

    /* JADX INFO: renamed from: a */
    public C4330h m19126a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Api", "call --> api = " + this + ", mApiCenter = " + this.f21246j);
            C7267h0.m38095a(this.f21246j, "mApiCenter could not be null!");
        }
        InterfaceC4329g interfaceC4329g = this.f21246j;
        if (interfaceC4329g == null) {
            return null;
        }
        return interfaceC4329g.mo19151b(this);
    }
}
