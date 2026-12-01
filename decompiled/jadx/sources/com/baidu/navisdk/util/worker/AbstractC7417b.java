package com.baidu.navisdk.util.worker;

import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7417b<K, T> extends AbstractCallableC7422g<K, T> {

    /* JADX INFO: renamed from: com.baidu.navisdk.util.worker.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f35591a;

        public a(Object obj) {
            this.f35591a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            AbstractC7417b.this.callback(this.f35591a);
        }
    }

    public AbstractC7417b(String str, K k10) {
        super(str, k10);
    }

    public abstract void callback(T t10);

    public boolean notifyOnMainThread() {
        return false;
    }

    @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
    public final void notifyResult(T t10) {
        if (notifyOnMainThread()) {
            new HandlerC7426a().post(new a(t10));
        } else {
            callback(t10);
        }
    }
}
