package com.baidu.navisdk.behavrules.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4505a {

    /* JADX INFO: renamed from: c */
    private static C4505a f21649c;

    /* JADX INFO: renamed from: a */
    protected final Map<Class<?>, CopyOnWriteArraySet<b>> f21650a = new HashMap();

    /* JADX INFO: renamed from: b */
    protected final Map<Class<?>, Object> f21651b = new HashMap();

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CopyOnWriteArraySet f21652a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f21653b;

        public a(CopyOnWriteArraySet copyOnWriteArraySet, Object obj) {
            this.f21652a = copyOnWriteArraySet;
            this.f21653b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            CopyOnWriteArraySet copyOnWriteArraySet = this.f21652a;
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    C4505a.this.m19877a((b) it.next(), this.f21653b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.a$b */
    public interface b {
        void onEvent(Object obj);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.a$c */
    public class c {

        /* JADX INFO: renamed from: a */
        private final b f21655a;

        public c(C4505a c4505a, b bVar) {
            this.f21655a = bVar;
        }

        public boolean equals(Object obj) {
            return obj instanceof b ? this.f21655a.equals(obj) : super.equals(obj);
        }
    }

    private C4505a() {
    }

    /* JADX INFO: renamed from: a */
    private void m19874a(b bVar, Class<?> cls, boolean z10) {
        Object obj;
        if (this.f21650a.containsKey(cls)) {
            this.f21650a.get(cls).add(bVar);
        } else {
            CopyOnWriteArraySet<b> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            copyOnWriteArraySet.add(bVar);
            this.f21650a.put(cls, copyOnWriteArraySet);
        }
        if (z10) {
            synchronized (this.f21651b) {
                obj = this.f21651b.get(cls);
            }
            if (obj != null) {
                m19877a(bVar, obj);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m19876a(b bVar, Class<?> cls, Class<?>... clsArr) {
        m19874a(bVar, cls, false);
        if (clsArr != null) {
            for (Class<?> cls2 : clsArr) {
                m19874a(bVar, cls2, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4505a m19873a() {
        if (f21649c == null) {
            synchronized (C4505a.class) {
                try {
                    if (f21649c == null) {
                        f21649c = new C4505a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f21649c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m19875a(b bVar) {
        Iterator<Class<?>> it = this.f21650a.keySet().iterator();
        while (it.hasNext()) {
            m19878a(it.next(), bVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m19878a(Class<?> cls, b bVar) {
        if (this.f21650a.containsKey(cls)) {
            this.f21650a.get(cls).remove(new c(this, bVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19879a(Object obj) {
        m19880a(obj, 0L, true);
    }

    /* JADX INFO: renamed from: a */
    public void m19880a(Object obj, long j10, boolean z10) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.f21650a.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f21650a.get(obj.getClass());
            }
            a aVar = new a(copyOnWriteArraySet, obj);
            if (z10) {
                C4507c.m19886a().m19889a(aVar, j10);
            } else {
                C4507c.m19886a().m19891b(aVar, j10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19877a(b bVar, Object obj) {
        bVar.onEvent(obj);
    }
}
