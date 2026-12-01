package com.baidu.navisdk.behavrules;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.condition.C4468b;
import com.baidu.navisdk.behavrules.condition.C4470d;
import com.baidu.navisdk.behavrules.condition.C4474h;
import com.baidu.navisdk.behavrules.condition.C4475i;
import com.baidu.navisdk.behavrules.condition.InterfaceC4471e;
import com.baidu.navisdk.behavrules.condition.InterfaceC4477k;
import com.baidu.navisdk.behavrules.condition.InterfaceC4478l;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.navisdk.behavrules.condition.InterfaceC4481o;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.p125sp.C4504b;
import com.baidu.navisdk.behavrules.util.C4506b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4462a {

    /* JADX INFO: renamed from: d */
    private InterfaceC4481o f21546d;

    /* JADX INFO: renamed from: i */
    private InterfaceC4471e f21551i;

    /* JADX INFO: renamed from: j */
    private C4504b f21552j;

    /* JADX INFO: renamed from: a */
    private Map<String, InterfaceC4485c> f21543a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private Map<String, InterfaceC4464b> f21544b = new HashMap();

    /* JADX INFO: renamed from: c */
    private List<InterfaceC4478l> f21545c = new ArrayList();

    /* JADX INFO: renamed from: e */
    private Map<String, InterfaceC4477k> f21547e = new HashMap();

    /* JADX INFO: renamed from: f */
    private int f21548f = -1;

    /* JADX INFO: renamed from: g */
    private String f21549g = null;

    /* JADX INFO: renamed from: h */
    private String f21550h = "invalid";

    public C4462a(Context context) {
        this.f21552j = C4504b.m19856a(context);
        m19741h();
    }

    /* JADX INFO: renamed from: h */
    private void m19741h() {
        m19751a("data", new C4468b.c());
        m19751a("userop", new C4475i.b());
        m19751a("scene_type", new C4474h.a());
        m19751a("frequency", new C4470d.a());
    }

    /* JADX INFO: renamed from: a */
    public int m19742a(String str) {
        for (InterfaceC4478l interfaceC4478l : this.f21545c) {
            if (TextUtils.equals(interfaceC4478l.mo19793e(), str)) {
                return interfaceC4478l.mo19794n();
            }
        }
        C4506b.m19883b("BNAsrSceneContext", "findFreTypeTimeDiff(),error not found key = " + str);
        return 60000;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4464b m19753b(String str) {
        return this.f21544b.get(str);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC4477k m19754c(String str) {
        return this.f21547e.get(str);
    }

    /* JADX INFO: renamed from: d */
    public EnumC4482d m19756d(String str) {
        if (this.f21546d == null) {
            C4506b.m19883b("BNAsrSceneContext", "isMatchPage(),error not set MathPageJudge");
        }
        return this.f21546d.mo19802a(str);
    }

    /* JADX INFO: renamed from: e */
    public void m19759e(String str) {
        this.f21550h = str;
    }

    /* JADX INFO: renamed from: f */
    public C4504b m19760f() {
        return this.f21552j;
    }

    /* JADX INFO: renamed from: g */
    public List<InterfaceC4478l> m19762g() {
        return this.f21545c;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC4471e m19758e() {
        return this.f21551i;
    }

    /* JADX INFO: renamed from: f */
    public void m19761f(String str) {
        this.f21549g = str;
    }

    /* JADX INFO: renamed from: b */
    public int m19752b() {
        return this.f21548f;
    }

    /* JADX INFO: renamed from: c */
    public String m19755c() {
        return this.f21550h;
    }

    /* JADX INFO: renamed from: d */
    public String m19757d() {
        return this.f21549g;
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC4485c> m19743a() {
        return new ArrayList(this.f21543a.values());
    }

    /* JADX INFO: renamed from: a */
    public void m19745a(InterfaceC4464b interfaceC4464b) {
        if (interfaceC4464b == null) {
            return;
        }
        Iterator<String> it = interfaceC4464b.mo19392a().iterator();
        while (it.hasNext()) {
            this.f21544b.put(it.next(), interfaceC4464b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19747a(InterfaceC4478l interfaceC4478l) {
        this.f21545c.add(interfaceC4478l);
    }

    /* JADX INFO: renamed from: a */
    public void m19750a(InterfaceC4485c interfaceC4485c) {
        this.f21543a.put(interfaceC4485c.mo19806a(), interfaceC4485c);
    }

    /* JADX INFO: renamed from: a */
    public void m19748a(InterfaceC4480n interfaceC4480n) {
        if (this.f21546d == null) {
            C4506b.m19883b("BNAsrSceneContext", "isMatchPage(),error not set MathPageJudge");
        }
        this.f21546d.mo19803a(interfaceC4480n);
    }

    /* JADX INFO: renamed from: a */
    public void m19749a(InterfaceC4481o interfaceC4481o) {
        this.f21546d = interfaceC4481o;
    }

    /* JADX INFO: renamed from: a */
    public void m19751a(String str, InterfaceC4477k interfaceC4477k) {
        this.f21547e.put(str, interfaceC4477k);
    }

    /* JADX INFO: renamed from: a */
    public void m19744a(int i10) {
        this.f21548f = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m19746a(InterfaceC4471e interfaceC4471e) {
        this.f21551i = interfaceC4471e;
    }
}
