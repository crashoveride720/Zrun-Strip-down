package com.baidu.navisdk.util.task;

import com.baidu.navisdk.util.worker.AbstractC7421f;

/* JADX INFO: renamed from: com.baidu.navisdk.util.task.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7414b<K, T> extends AbstractC7421f<K, T> {

    /* JADX INFO: renamed from: a */
    public int f35572a;

    /* JADX INFO: renamed from: b */
    private a f35573b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.task.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo39099a(AbstractC7414b<?, ?> abstractC7414b);
    }

    public AbstractC7414b(String str, K k10, int i10) {
        super(str, k10);
        this.f35572a = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo37231a();

    /* JADX INFO: renamed from: a */
    public void m39103a(a aVar) {
        this.f35573b = aVar;
    }

    @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
    public T execute() {
        mo37231a();
        a aVar = this.f35573b;
        if (aVar == null) {
            return null;
        }
        aVar.mo39099a(this);
        return null;
    }
}
