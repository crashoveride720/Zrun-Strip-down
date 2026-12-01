package com.baidu.navisdk.util.worker.lite;

import com.baidu.navisdk.util.worker.AbstractC7421f;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.lite.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRunnableC7425b extends AbstractC7421f<String, String> implements Runnable {
    public AbstractRunnableC7425b(String str) {
        super(str, null);
    }

    public abstract void run();

    @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
    public final String execute() {
        run();
        return null;
    }
}
