package com.baidu.navisdk.framework.message;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.message.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4751a extends AbstractC4752b {

    /* JADX INFO: renamed from: c */
    private static C4751a f22403c;

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.message.a$a */
    public interface a {
        void onEvent(Object obj);
    }

    private C4751a() {
    }

    /* JADX INFO: renamed from: a */
    public static C4751a m21395a() {
        if (f22403c == null) {
            synchronized (C4751a.class) {
                f22403c = new C4751a();
            }
        }
        return f22403c;
    }

    /* JADX INFO: renamed from: d */
    public void m21396d(Object obj) {
        CopyOnWriteArraySet<a> copyOnWriteArraySet;
        if (this.f22404a.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f22404a.get(obj.getClass());
            }
            Iterator<a> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                m21401a(it.next(), obj);
            }
        }
    }
}
