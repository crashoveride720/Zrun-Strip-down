package com.baidu.navisdk.framework.message;

import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4752b {

    /* JADX INFO: renamed from: a */
    protected final Map<Class<?>, CopyOnWriteArraySet<C4751a.a>> f22404a = new HashMap();

    /* JADX INFO: renamed from: b */
    protected final Map<Class<?>, Object> f22405b = new HashMap();

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b$a */
    public class a extends AbstractC7421f<CopyOnWriteArraySet<C4751a.a>, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f22406a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, CopyOnWriteArraySet copyOnWriteArraySet, Object obj) {
            super(str, copyOnWriteArraySet);
            this.f22406a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            K k10 = this.inData;
            if (k10 == 0) {
                return null;
            }
            Iterator it = ((CopyOnWriteArraySet) k10).iterator();
            while (it.hasNext()) {
                AbstractC4752b.this.m21401a((C4751a.a) it.next(), this.f22406a);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f22408a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Object obj) {
            super(str, str2);
            this.f22408a = obj;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC4752b.this.m21403a(this.f22408a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b$c */
    public class c extends AbstractC7421f<CopyOnWriteArraySet<C4751a.a>, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f22410a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, CopyOnWriteArraySet copyOnWriteArraySet, Object obj) {
            super(str, copyOnWriteArraySet);
            this.f22410a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            K k10 = this.inData;
            if (k10 == 0) {
                return null;
            }
            Iterator it = ((CopyOnWriteArraySet) k10).iterator();
            while (it.hasNext()) {
                AbstractC4752b.this.m21401a((C4751a.a) it.next(), this.f22410a);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b$d */
    public class d extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f22412a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, Object obj) {
            super(str, str2);
            this.f22412a = obj;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            AbstractC4752b.this.m21406b(this.f22412a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.b$e */
    public class e {

        /* JADX INFO: renamed from: a */
        private final C4751a.a f22414a;

        public e(AbstractC4752b abstractC4752b, C4751a.a aVar) {
            this.f22414a = aVar;
        }

        public boolean equals(Object obj) {
            return obj instanceof C4751a.a ? this.f22414a.equals(obj) : super.equals(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21397a(C4751a.a aVar, Class<?> cls, boolean z10) {
        Object obj;
        if (this.f22404a.containsKey(cls)) {
            this.f22404a.get(cls).add(aVar);
        } else {
            CopyOnWriteArraySet<C4751a.a> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            copyOnWriteArraySet.add(aVar);
            this.f22404a.put(cls, copyOnWriteArraySet);
        }
        if (z10) {
            synchronized (this.f22405b) {
                obj = this.f22405b.get(cls);
            }
            if (obj != null) {
                m21401a(aVar, obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21406b(Object obj) {
        CopyOnWriteArraySet<C4751a.a> copyOnWriteArraySet;
        if (this.f22404a.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f22404a.get(obj.getClass());
            }
            C7418c.m39119a().mo39126c(new c("BNMsgCt-postInThread", copyOnWriteArraySet, obj), new C7420e(200, 0));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m21408c(Object obj) {
        synchronized (this.f22405b) {
            this.f22405b.put(obj.getClass(), obj);
        }
        m21403a(obj);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m21405b(C4751a.a aVar, Class<?> cls, Class<?>... clsArr) {
        m21397a(aVar, cls, true);
        if (clsArr != null) {
            for (Class<?> cls2 : clsArr) {
                m21397a(aVar, cls2, true);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21400a(C4751a.a aVar, Class<?> cls, Class<?>... clsArr) {
        m21397a(aVar, cls, false);
        if (clsArr != null) {
            for (Class<?> cls2 : clsArr) {
                m21397a(aVar, cls2, false);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m21407b(Object obj, int i10) {
        C7418c.m39119a().mo39125b(new d("BNMsgCt-postDelayInThread", null, obj), new C7420e(200, 0), i10);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21399a(C4751a.a aVar) {
        Iterator<Class<?>> it = this.f22404a.keySet().iterator();
        while (it.hasNext()) {
            m21402a(it.next(), aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m21402a(Class<?> cls, C4751a.a aVar) {
        if (this.f22404a.containsKey(cls)) {
            this.f22404a.get(cls).remove(new e(this, aVar));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21403a(Object obj) {
        CopyOnWriteArraySet<C4751a.a> copyOnWriteArraySet;
        if (this.f22404a.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f22404a.get(obj.getClass());
            }
            C7418c.m39119a().mo18732a((AbstractC7421f) new a("BNMsgCt-post", copyOnWriteArraySet, obj), new C7420e(200, 0));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m21404a(Object obj, int i10) {
        C7418c.m39119a().mo39124a(new b("BNMsgCt-postDelay", null, obj), new C7420e(200, 0), i10);
    }

    /* JADX INFO: renamed from: a */
    public Object m21398a(Class<?> cls) {
        Object objRemove;
        synchronized (this.f22405b) {
            objRemove = this.f22405b.remove(cls);
        }
        return objRemove;
    }

    /* JADX INFO: renamed from: a */
    public void m21401a(C4751a.a aVar, Object obj) {
        aVar.onEvent(obj);
    }
}
