package com.baidu.navisdk.apicenter;

import com.baidu.navisdk.crash.C4644c;
import com.baidu.navisdk.util.common.C7267h0;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.apicenter.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4324b implements InterfaceC4329g {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap<String, InterfaceC4325c> f21247a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4326d f21248b;

    /* JADX INFO: renamed from: com.baidu.navisdk.apicenter.b$a */
    public class a extends AbstractC4327e {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4325c f21249b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4323a f21250c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f21251d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4324b c4324b, String str, InterfaceC4325c interfaceC4325c, C4323a c4323a, ArrayList arrayList) {
            super(str);
            this.f21249b = interfaceC4325c;
            this.f21250c = c4323a;
            this.f21251d = arrayList;
        }

        @Override // com.baidu.navisdk.apicenter.AbstractC4327e
        /* JADX INFO: renamed from: a */
        public C4330h mo19152a() {
            InterfaceC4325c interfaceC4325c = this.f21249b;
            C4330h c4330hMo19154a = interfaceC4325c != null ? interfaceC4325c.mo19154a(this.f21250c) : null;
            ArrayList<InterfaceC4325c> arrayList = this.f21251d;
            if (arrayList != null) {
                for (InterfaceC4325c interfaceC4325c2 : arrayList) {
                    if (interfaceC4325c2 != null) {
                        try {
                            c4330hMo19154a = interfaceC4325c2.mo19154a(this.f21250c);
                        } catch (Throwable th2) {
                            C4644c.f22156c.m20819a().m20817a(Thread.currentThread(), th2);
                        }
                    }
                }
            }
            this.f21250c.m19137c();
            return c4330hMo19154a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apicenter.b$b */
    public class b extends AbstractC4327e {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4325c f21252b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4323a f21253c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ArrayList f21254d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4324b c4324b, String str, InterfaceC4325c interfaceC4325c, C4323a c4323a, ArrayList arrayList) {
            super(str);
            this.f21252b = interfaceC4325c;
            this.f21253c = c4323a;
            this.f21254d = arrayList;
        }

        @Override // com.baidu.navisdk.apicenter.AbstractC4327e
        /* JADX INFO: renamed from: a */
        public C4330h mo19152a() {
            InterfaceC4325c interfaceC4325c = this.f21252b;
            C4330h c4330hMo19154a = interfaceC4325c != null ? interfaceC4325c.mo19154a(this.f21253c) : null;
            ArrayList<InterfaceC4325c> arrayList = this.f21254d;
            if (arrayList != null) {
                for (InterfaceC4325c interfaceC4325c2 : arrayList) {
                    if (interfaceC4325c2 != null) {
                        c4330hMo19154a = interfaceC4325c2.mo19154a(this.f21253c);
                    }
                }
            }
            return c4330hMo19154a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.apicenter.b$c */
    public class c implements InterfaceC4331i {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4331i f21255a;

        public c(C4324b c4324b, InterfaceC4331i interfaceC4331i) {
            this.f21255a = interfaceC4331i;
        }

        @Override // com.baidu.navisdk.apicenter.InterfaceC4331i
        /* JADX INFO: renamed from: a */
        public void mo19153a(C4330h c4330h) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ApiCenter", "post::onResult --> listener = " + this.f21255a);
            }
            InterfaceC4331i interfaceC4331i = this.f21255a;
            if (interfaceC4331i != null) {
                interfaceC4331i.mo19153a(c4330h);
            }
        }
    }

    public C4324b(InterfaceC4326d interfaceC4326d) {
        this.f21247a = new ConcurrentHashMap<>();
        this.f21248b = interfaceC4326d;
        if (interfaceC4326d == null) {
            this.f21248b = new C4328f();
        }
    }

    /* JADX INFO: renamed from: c */
    private String m19144c(C4323a c4323a) {
        if (c4323a == null) {
            return "ApiCenter";
        }
        StringBuilder sb2 = new StringBuilder("ApiCenter::");
        sb2.append(c4323a.m19139d() == null ? Integer.valueOf(c4323a.m19143f()) : c4323a.m19139d());
        sb2.append("::");
        sb2.append(c4323a.m19143f());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    private InterfaceC4325c m19145d(C4323a c4323a) {
        if (c4323a == null) {
            return null;
        }
        if (this.f21247a.isEmpty()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ApiCenter", "getApiExecutor --> mApiExecutorMap is empty!");
            }
            return null;
        }
        if (c4323a.m19139d() != null) {
            return this.f21247a.get(c4323a.m19139d());
        }
        if (LogUtil.LOGGABLE && c4323a.m19142e() == null) {
            C7267h0.m38095a(c4323a.m19139d(), "target could not be null, api = " + c4323a);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private ArrayList<InterfaceC4325c> m19146e(C4323a c4323a) {
        if (c4323a == null) {
            return null;
        }
        if (this.f21247a.isEmpty()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ApiCenter", "getApiExecutor --> mApiExecutorMap is empty!");
            }
            return null;
        }
        ArrayList<String> arrayListM19142e = c4323a.m19142e();
        if (arrayListM19142e == null || arrayListM19142e.isEmpty()) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ApiCenter", "getApiExecutor --> targets is null");
            }
            return null;
        }
        ArrayList<InterfaceC4325c> arrayList = new ArrayList<>(arrayListM19142e.size());
        Iterator<String> it = arrayListM19142e.iterator();
        while (it.hasNext()) {
            InterfaceC4325c interfaceC4325c = this.f21247a.get(it.next());
            if (interfaceC4325c != null) {
                arrayList.add(interfaceC4325c);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m19148a(C4323a c4323a, boolean z10, InterfaceC4331i interfaceC4331i) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ApiCenter", "post --> api = " + c4323a + ", isInMainThread = " + z10 + ", listener = " + interfaceC4331i);
        }
        if (c4323a != null) {
            c4323a.f21246j = this;
        }
        InterfaceC4325c interfaceC4325cM19145d = m19145d(c4323a);
        ArrayList<InterfaceC4325c> arrayListM19146e = m19146e(c4323a);
        if (c4323a != null && (interfaceC4325cM19145d != null || arrayListM19146e != null)) {
            this.f21248b.mo19156a(new b(this, m19144c(c4323a), interfaceC4325cM19145d, c4323a, arrayListM19146e), z10, new c(this, interfaceC4331i));
            return;
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("post --> mApiExecutorMap is not contains this module ");
            sb2.append(c4323a == null ? "null" : c4323a.m19139d());
            LogUtil.m37974e("ApiCenter", sb2.toString());
        }
        if (c4323a != null) {
            c4323a.m19137c();
        }
        if (interfaceC4331i != null) {
            interfaceC4331i.mo19153a(null);
        }
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4329g
    /* JADX INFO: renamed from: b */
    public C4330h mo19151b(C4323a c4323a) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ApiCenter", "call --> api = " + c4323a);
        }
        if (c4323a != null) {
            c4323a.f21246j = this;
        }
        InterfaceC4325c interfaceC4325cM19145d = m19145d(c4323a);
        ArrayList<InterfaceC4325c> arrayListM19146e = m19146e(c4323a);
        if (c4323a != null && (interfaceC4325cM19145d != null || arrayListM19146e != null)) {
            return this.f21248b.mo19155a(new a(this, m19144c(c4323a), interfaceC4325cM19145d, c4323a, arrayListM19146e));
        }
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("call --> mApiExecutorMap is not contains this module ");
            sb2.append(c4323a == null ? "null" : c4323a.m19139d());
            LogUtil.m37974e("ApiCenter", sb2.toString());
        }
        if (c4323a == null) {
            return null;
        }
        c4323a.m19137c();
        return null;
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4329g
    public void clear() {
        this.f21247a.clear();
    }

    public C4324b() {
        this(null);
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4329g
    /* JADX INFO: renamed from: a */
    public void mo19149a(String str) {
        if (str == null) {
            return;
        }
        this.f21247a.remove(str);
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4329g
    /* JADX INFO: renamed from: a */
    public void mo19147a(C4323a c4323a) {
        m19148a(c4323a, true, null);
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4329g
    /* JADX INFO: renamed from: a */
    public void mo19150a(String str, InterfaceC4325c interfaceC4325c) {
        if (str == null || interfaceC4325c == null) {
            return;
        }
        this.f21247a.put(str, interfaceC4325c);
    }
}
