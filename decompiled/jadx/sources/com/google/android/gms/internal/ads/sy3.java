package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class sy3 implements gy3 {

    /* JADX INFO: renamed from: a */
    public final ll3 f56696a;

    /* JADX INFO: renamed from: b */
    public final i04 f56697b;

    /* JADX INFO: renamed from: c */
    public final k14 f56698c;

    /* JADX INFO: renamed from: d */
    public final a34 f56699d;

    /* JADX INFO: renamed from: e */
    public final ExecutorService f56700e;

    /* JADX INFO: renamed from: f */
    public final Executor f56701f;

    /* JADX INFO: renamed from: g */
    public final boolean f56702g;

    /* JADX INFO: renamed from: h */
    public final AtomicReference f56703h = new AtomicReference("2.960507516.-1");

    public sy3(ll3 ll3Var, i04 i04Var, k14 k14Var, a34 a34Var, ExecutorService executorService, np3 np3Var) {
        this.f56696a = ll3Var;
        this.f56697b = i04Var;
        this.f56698c = k14Var;
        this.f56699d = a34Var;
        this.f56700e = executorService;
        boolean zM53563U0 = np3Var.m53563U0();
        this.f56702g = zM53563U0;
        this.f56701f = zM53563U0 ? ag4.m46227b(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo50101a(final Context context) {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.my3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f52925a.m55925i(context);
            }
        }, this.f56700e);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo50102b(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return jf4.m51321d(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.ny3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f53581b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ View f53582c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ Activity f53583d;

            {
                this.f53582c = view;
                this.f53583d = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f53580a.m55926j(this.f53581b, null, this.f53582c, this.f53583d);
            }
        }, this.f56700e);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo50103c(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return jf4.m51321d(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.oy3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Context f54115b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ String f54116c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ View f54117d;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f54114a.m55927l(this.f54115b, this.f54116c, this.f54117d, null);
            }
        }, this.f56701f);
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: d */
    public final void mo50104d(InputEvent inputEvent) {
        final yj3 yj3VarM52348b = this.f56696a.m52348b();
        if (yj3VarM52348b == null) {
            this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_TAIR_INITFAIL);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.f56702g) {
                final MotionEvent motionEventObtain = MotionEvent.obtain((MotionEvent) inputEvent);
                this.f56701f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.py3
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f54709a.m55928m(yj3VarM52348b, motionEventObtain);
                    }
                });
            } else {
                try {
                    yj3VarM52348b.mo47832a(null, (MotionEvent) inputEvent);
                } catch (kl3 e10) {
                    this.f56699d.m46008d(15005, e10);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: e */
    public final int mo50105e() {
        return 3;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean m55922f(es3 es3Var) {
        if (this.f56698c.mo51587a(es3Var) && es3Var != null) {
            return true;
        }
        this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_NETDSS_INITFAIL);
        throw new hy3(1);
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceFutureC16850n m55923g(Boolean bool) {
        return this.f56697b.mo50545i();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean m55924h(final dl3 dl3Var) {
        if (dl3Var == null) {
            throw new hy3(3);
        }
        File fileM48270b = dl3Var.m48270b();
        if (Build.VERSION.SDK_INT >= 34) {
            fileM48270b.setReadOnly();
        }
        this.f56699d.m46010f(ErrorCode.MSP_ERROR_MMP_REDIS_INITFAIL, new Runnable() { // from class: com.google.android.gms.internal.ads.qy3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f55254a.m55929n(dl3Var);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String m55925i(Context context) {
        yj3 yj3VarM52348b = this.f56696a.m52348b();
        if (yj3VarM52348b == null) {
            this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_TAIR_INITFAIL);
            return "";
        }
        String strMo47833b = yj3VarM52348b.mo47833b(context, null);
        if (strMo47833b != null) {
            return strMo47833b;
        }
        this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_MAIL_SESSION_FAIL);
        return "";
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String m55926j(Context context, String str, View view, Activity activity) {
        yj3 yj3VarM52348b = this.f56696a.m52348b();
        if (yj3VarM52348b == null) {
            this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_TAIR_INITFAIL);
            return "";
        }
        String strMo47834c = yj3VarM52348b.mo47834c(context, null, view, activity);
        if (strMo47834c != null) {
            return strMo47834c;
        }
        this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_MAIL_LOGON_FAIL);
        return "";
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: k */
    public final String mo50106k() {
        return (String) this.f56703h.get();
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String m55927l(Context context, String str, View view, Activity activity) {
        yj3 yj3VarM52348b = this.f56696a.m52348b();
        if (yj3VarM52348b == null) {
            this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_TAIR_INITFAIL);
            return "";
        }
        String strMo47835d = yj3VarM52348b.mo47835d(context, null, str, view, null);
        if (strMo47835d != null) {
            return strMo47835d;
        }
        this.f56699d.m46006b(ErrorCode.MSP_ERROR_MMP_MAIL_USER_ILLEGAL);
        return "";
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m55928m(yj3 yj3Var, MotionEvent motionEvent) {
        try {
            try {
                yj3Var.mo47832a(null, motionEvent);
            } catch (kl3 e10) {
                this.f56699d.m46008d(15005, e10);
            }
        } finally {
            motionEvent.recycle();
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m55929n(dl3 dl3Var) {
        if (!this.f56696a.m52347a(dl3Var)) {
            throw new hy3(2);
        }
        this.f56703h.set("2.960507516.".concat(String.valueOf(dl3Var.m48269a().m46646f0())));
    }

    @Override // com.google.android.gms.internal.ads.gy3
    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n mo50107p() {
        return (ze4) jf4.m51328k((ze4) jf4.m51328k((ze4) jf4.m51327j((ze4) jf4.m51328k((ze4) jf4.m51324g(ze4.m58686C(this.f56697b.mo50140p()), Throwable.class, new x54() { // from class: com.google.android.gms.internal.ads.ry3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, ag4.m46226a()), new x54() { // from class: com.google.android.gms.internal.ads.iy3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                this.f50139a.m55922f((es3) obj);
                return new Boolean(true);
            }
        }, ag4.m46226a()), new pe4() { // from class: com.google.android.gms.internal.ads.jy3
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f51033a.m55923g((Boolean) obj);
            }
        }, ag4.m46226a()), new x54() { // from class: com.google.android.gms.internal.ads.ky3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                this.f51726a.m55924h((dl3) obj);
                return new Boolean(true);
            }
        }, ag4.m46226a()), new x54() { // from class: com.google.android.gms.internal.ads.ly3
            @Override // com.google.android.gms.internal.ads.x54
            public final /* synthetic */ Object apply(Object obj) {
                return null;
            }
        }, ag4.m46226a());
    }
}
