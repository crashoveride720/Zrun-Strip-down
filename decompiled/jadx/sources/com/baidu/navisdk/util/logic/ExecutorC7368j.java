package com.baidu.navisdk.util.logic;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.j */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorC7368j implements Executor {

    /* JADX INFO: renamed from: a */
    private final a f35139a;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.logic.j$a */
    public static final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            try {
                super.dispatchMessage(message);
            } catch (Throwable th2) {
                C7411b.m39083r().m39089b("30.0.30.1778");
                th2.printStackTrace();
                EnumC7268i.COMMON.m38121e(th2.getMessage());
            }
        }
    }

    public ExecutorC7368j(Looper looper) {
        this.f35139a = new a(looper);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        a aVar = this.f35139a;
        runnable.getClass();
        aVar.post(runnable);
    }
}
