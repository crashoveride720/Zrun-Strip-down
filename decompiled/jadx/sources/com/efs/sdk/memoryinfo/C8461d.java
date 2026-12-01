package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: renamed from: com.efs.sdk.memoryinfo.d */
/* JADX INFO: loaded from: classes3.dex */
final class C8461d implements UMMemoryMonitorApi {

    /* JADX INFO: renamed from: A */
    private boolean f41206A;

    /* JADX INFO: renamed from: u */
    private boolean f41207u;

    /* JADX INFO: renamed from: v */
    private boolean f41208v = true;

    /* JADX INFO: renamed from: w */
    private C8459b f41209w;

    /* JADX INFO: renamed from: x */
    private WeakReference<Activity> f41210x;

    /* JADX INFO: renamed from: y */
    private boolean f41211y;

    /* JADX INFO: renamed from: z */
    private int f41212z;

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final String getCurrentActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f41210x;
        return (weakReference == null || (activity = weakReference.get()) == null) ? "" : activity.getClass().getName();
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isEnable() {
        C8459b c8459b;
        return this.f41208v && (c8459b = this.f41209w) != null && c8459b.f41183b;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isForeground() {
        return this.f41211y;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityResumed(Activity activity) {
        if (this.f41208v) {
            this.f41210x = new WeakReference<>(activity);
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStarted(Activity activity) {
        if (this.f41208v && activity != null) {
            if (this.f41206A) {
                this.f41206A = false;
                return;
            }
            int i10 = this.f41212z + 1;
            this.f41212z = i10;
            if (i10 == 1) {
                this.f41211y = true;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStopped(Activity activity) {
        if (this.f41208v && activity != null) {
            if (activity.isChangingConfigurations()) {
                this.f41206A = true;
                return;
            }
            int i10 = this.f41212z - 1;
            this.f41212z = i10;
            if (i10 == 0) {
                this.f41211y = false;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void setEnable(boolean z10) {
        this.f41208v = z10;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void start(Context context, EfsReporter efsReporter) {
        if ((this.f41208v || IntegrationTestingUtil.isIntegrationTestingInPeriod()) && !this.f41207u) {
            this.f41207u = true;
            final C8459b c8459b = new C8459b(context, efsReporter);
            this.f41209w = c8459b;
            c8459b.f41182a.getAllSdkConfig(new String[]{"apm_memperf_sampling_rate", "apm_memperf_collect_interval", "apm_memperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.efs.sdk.memoryinfo.b.1

                /* JADX INFO: renamed from: com.efs.sdk.memoryinfo.b$1$1 */
                public class HandlerC215561 extends Handler {

                    /* JADX INFO: renamed from: d */
                    final /* synthetic */ HandlerThread f41185d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public HandlerC215561(Looper looper) {
                        super(looper);
                        handlerThread = handlerThread;
                    }

                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        super.handleMessage(message);
                        if (message.what == 1) {
                            try {
                                handlerThread.quit();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }

                /* JADX INFO: renamed from: com.efs.sdk.memoryinfo.b$1$2 */
                public class AnonymousClass2 implements Runnable {

                    /* JADX INFO: renamed from: f */
                    final /* synthetic */ Handler f41188f;

                    /* JADX INFO: renamed from: g */
                    final /* synthetic */ int f41189g;

                    /* JADX INFO: renamed from: h */
                    final /* synthetic */ int f41190h;

                    public AnonymousClass2() {
                        handler = handler;
                        i = i;
                        i = i;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            String string = UUID.randomUUID().toString();
                            String lowerCase = UMUtils.MD5(Process.myPid() + string).toLowerCase();
                            C8459b c8459b = C8459b.this;
                            Handler handler = handler;
                            handler.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2

                                /* JADX INFO: renamed from: f */
                                final /* synthetic */ Handler f41192f;

                                /* JADX INFO: renamed from: i */
                                final /* synthetic */ long f41193i;

                                /* JADX INFO: renamed from: j */
                                final /* synthetic */ int f41194j;

                                /* JADX INFO: renamed from: k */
                                final /* synthetic */ C8462e f41195k;

                                /* JADX INFO: renamed from: l */
                                final /* synthetic */ String f41196l;

                                /* JADX INFO: renamed from: m */
                                final /* synthetic */ int f41197m;

                                public AnonymousClass2() {
                                    j = j;
                                    i = i;
                                    handler = handler;
                                    c8462e = c8462e;
                                    str = lowerCase;
                                    i = i;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (SystemClock.elapsedRealtime() - j > i * 1000) {
                                        handler.sendEmptyMessage(1);
                                        return;
                                    }
                                    try {
                                        C8459b.m44727a(C8459b.this, c8462e, str);
                                    } catch (Throwable th2) {
                                        C8463f.m44735a("collect ", th2);
                                    }
                                    handler.postDelayed(this, i * 1000);
                                }
                            });
                        } catch (Throwable unused) {
                            handler.sendEmptyMessage(1);
                        }
                    }
                }

                public AnonymousClass1() {
                }

                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    Object obj;
                    Object obj2;
                    try {
                        if (!C8459b.this.f41183b && (obj = map.get("apm_memperf_sampling_rate")) != null) {
                            int i10 = Integer.parseInt(obj.toString());
                            if ((i10 == 0 || (i10 != 100 && !SamplingWhiteListUtil.isHitWL() && new Random().nextInt(100) > i10)) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                                return;
                            }
                            Object obj3 = map.get("apm_memperf_collect_interval");
                            if (obj3 == null || (obj2 = map.get("apm_memperf_collect_max_period_sec")) == null) {
                                return;
                            }
                            int i11 = Integer.parseInt(obj3.toString());
                            int i12 = Integer.parseInt(obj2.toString());
                            HandlerThread handlerThread = new HandlerThread("mem-info");
                            handlerThread.start();
                            HandlerC215561 handlerC215561 = new Handler(handlerThread.getLooper()) { // from class: com.efs.sdk.memoryinfo.b.1.1

                                /* JADX INFO: renamed from: d */
                                final /* synthetic */ HandlerThread f41185d;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public HandlerC215561(Looper looper) {
                                    super(looper);
                                    handlerThread = handlerThread;
                                }

                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    super.handleMessage(message);
                                    if (message.what == 1) {
                                        try {
                                            handlerThread.quit();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            };
                            handlerC215561.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.1.2

                                /* JADX INFO: renamed from: f */
                                final /* synthetic */ Handler f41188f;

                                /* JADX INFO: renamed from: g */
                                final /* synthetic */ int f41189g;

                                /* JADX INFO: renamed from: h */
                                final /* synthetic */ int f41190h;

                                public AnonymousClass2() {
                                    handler = handlerC215561;
                                    i = i11;
                                    i = i12;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        String string = UUID.randomUUID().toString();
                                        String lowerCase = UMUtils.MD5(Process.myPid() + string).toLowerCase();
                                        C8459b c8459b2 = C8459b.this;
                                        Handler handler = handler;
                                        handler.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2

                                            /* JADX INFO: renamed from: f */
                                            final /* synthetic */ Handler f41192f;

                                            /* JADX INFO: renamed from: i */
                                            final /* synthetic */ long f41193i;

                                            /* JADX INFO: renamed from: j */
                                            final /* synthetic */ int f41194j;

                                            /* JADX INFO: renamed from: k */
                                            final /* synthetic */ C8462e f41195k;

                                            /* JADX INFO: renamed from: l */
                                            final /* synthetic */ String f41196l;

                                            /* JADX INFO: renamed from: m */
                                            final /* synthetic */ int f41197m;

                                            public AnonymousClass2() {
                                                j = j;
                                                i = i;
                                                handler = handler;
                                                c8462e = c8462e;
                                                str = lowerCase;
                                                i = i;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (SystemClock.elapsedRealtime() - j > i * 1000) {
                                                    handler.sendEmptyMessage(1);
                                                    return;
                                                }
                                                try {
                                                    C8459b.m44727a(C8459b.this, c8462e, str);
                                                } catch (Throwable th2) {
                                                    C8463f.m44735a("collect ", th2);
                                                }
                                                handler.postDelayed(this, i * 1000);
                                            }
                                        });
                                    } catch (Throwable unused) {
                                        handler.sendEmptyMessage(1);
                                    }
                                }
                            });
                            C8459b.this.f41183b = true;
                        }
                    } catch (Throwable th2) {
                        C8463f.m44735a("collect ", th2);
                    }
                }
            });
        }
    }
}
