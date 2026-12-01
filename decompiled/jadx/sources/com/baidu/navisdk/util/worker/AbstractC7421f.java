package com.baidu.navisdk.util.worker;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7421f<K, T> extends AbstractCallableC7422g<K, T> {
    public AbstractC7421f(String str, K k10) {
        super(str, k10);
    }

    @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
    public abstract T execute();

    @Override // com.baidu.navisdk.util.worker.AbstractCallableC7422g
    public final void notifyResult(T t10) {
    }

    public AbstractC7421f(String str, K[] kArr, boolean z10) {
        super(str, (Object[]) kArr);
    }
}
