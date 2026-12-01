package com.baidu.platform.comapi.util;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7686a {

    /* JADX INFO: renamed from: a */
    public static final C7686a f37246a = new C7686a();

    /* JADX INFO: renamed from: b */
    private final Map<Class<?>, CopyOnWriteArraySet<b>> f37247b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map<Class<?>, Object> f37248c = new HashMap();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f37249a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f37250b;

        public a(b bVar, Object obj) {
            this.f37249a = bVar;
            this.f37250b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7686a.this.m40964a(this.f37249a, this.f37250b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$b */
    public class b implements c {

        /* JADX INFO: renamed from: a */
        private final c f37252a;

        @Override // com.baidu.platform.comapi.util.C7686a.c
        /* JADX INFO: renamed from: a */
        public void mo40967a(Object obj) {
            this.f37252a.mo40967a(obj);
        }

        public boolean equals(Object obj) {
            return this.f37252a.equals(obj);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.util.a$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo40967a(Object obj);
    }

    private C7686a() {
    }

    /* JADX INFO: renamed from: a */
    public void m40966a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.f37247b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f37247b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                MapTaskManager.postToMainThread(new a(it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7686a m40963a() {
        return f37246a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40964a(c cVar, Object obj) {
        cVar.mo40967a(obj);
    }
}
