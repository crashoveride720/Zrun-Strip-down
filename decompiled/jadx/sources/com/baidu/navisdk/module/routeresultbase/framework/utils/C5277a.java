package com.baidu.navisdk.module.routeresultbase.framework.utils;

import android.os.Looper;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.framework.utils.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5277a {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.framework.utils.a$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f25782a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Runnable runnable) {
            super(str, str2);
            this.f25782a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            Runnable runnable = this.f25782a;
            if (runnable == null) {
                return null;
            }
            runnable.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.framework.utils.a$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f25783a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Runnable runnable) {
            super(str, str2);
            this.f25783a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            Runnable runnable = this.f25783a;
            if (runnable == null) {
                return null;
            }
            runnable.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC7421f<String, String> m25119a(String str, Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
            return null;
        }
        a aVar = new a(str, null, runnable);
        C7418c.m39119a().mo18732a((AbstractC7421f) aVar, new C7420e(1, 0));
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m25121a(String str, long j10, Runnable runnable) {
        C7418c.m39119a().mo39124a(new b(str, null, runnable), new C7420e(1, 0), j10);
    }

    /* JADX INFO: renamed from: a */
    public static void m25120a(AbstractCallableC7422g<String, String> abstractCallableC7422g, boolean z10) {
        C7418c.m39119a().mo18733a(abstractCallableC7422g, z10);
    }
}
