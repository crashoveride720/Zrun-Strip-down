package com.baidu.navisdk.comapi.routeplan.p126v2;

import android.os.Bundle;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4584a {
    private final HandlerC7426a mMainHandler = new HandlerC7426a("BNRoutePlanListenerV2");

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.routeplan.v2.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f21863a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f21864b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4587d f21865c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Bundle f21866d;

        public a(int i10, int i11, C4587d c4587d, Bundle bundle) {
            this.f21863a = i10;
            this.f21864b = i11;
            this.f21865c = c4587d;
            this.f21866d = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4584a.this.onRoutePlan(this.f21863a, this.f21864b, this.f21865c, this.f21866d);
        }
    }

    public void clearMsg() {
        this.mMainHandler.removeCallbacksAndMessages(null);
    }

    public abstract String getName();

    public boolean isPersist() {
        return false;
    }

    public boolean mustOnMainThread() {
        return false;
    }

    public final void notifyRoutePlanMsg(int i10, int i11, C4587d c4587d, Bundle bundle) {
        if (mustOnMainThread()) {
            this.mMainHandler.post(new a(i10, i11, c4587d, bundle));
        } else {
            onRoutePlan(i10, i11, c4587d, bundle);
        }
    }

    public abstract void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle);
}
