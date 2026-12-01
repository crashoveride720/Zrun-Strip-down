package com.baidu.navisdk.apicenter;

import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;

/* JADX INFO: renamed from: com.baidu.navisdk.apicenter.f */
/* JADX INFO: loaded from: classes2.dex */
class C4328f implements InterfaceC4326d {

    /* JADX INFO: renamed from: com.baidu.navisdk.apicenter.f$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC4327e f21257a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC4331i f21258b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C4328f c4328f, String str, AbstractC4327e abstractC4327e, InterfaceC4331i interfaceC4331i) {
            super(str);
            this.f21257a = abstractC4327e;
            this.f21258b = interfaceC4331i;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "ApiScheduler::post::run --> task = " + this.f21257a);
            }
            this.f21258b.mo19153a(this.f21257a.mo19152a());
        }
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4326d
    /* JADX INFO: renamed from: a */
    public void mo19156a(AbstractC4327e abstractC4327e, boolean z10, InterfaceC4331i interfaceC4331i) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DefaultApiScheduler", "ApiScheduler::post --> task = " + abstractC4327e + ", isInMainThread = " + z10 + ", listener = " + interfaceC4331i);
        }
        a aVar = new a(this, abstractC4327e.f21256a, abstractC4327e, interfaceC4331i);
        if (z10) {
            C7424a.m39137c(aVar);
        } else {
            C7424a.m39131a((AbstractRunnableC7425b) aVar, 10002);
        }
    }

    @Override // com.baidu.navisdk.apicenter.InterfaceC4326d
    /* JADX INFO: renamed from: a */
    public C4330h mo19155a(AbstractC4327e abstractC4327e) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DefaultApiScheduler", "ApiScheduler::call --> task = " + abstractC4327e);
        }
        return abstractC4327e.mo19152a();
    }
}
