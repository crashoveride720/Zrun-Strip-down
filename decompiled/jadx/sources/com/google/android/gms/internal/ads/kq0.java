package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p680vd.C19327a0;
import se.C18465d;

/* JADX INFO: loaded from: classes4.dex */
public final class kq0 {

    /* JADX INFO: renamed from: a */
    public static final tf4 f51517a;

    /* JADX INFO: renamed from: b */
    public static final tf4 f51518b;

    /* JADX INFO: renamed from: c */
    public static final tf4 f51519c;

    /* JADX INFO: renamed from: d */
    public static final ScheduledExecutorService f51520d;

    /* JADX INFO: renamed from: e */
    public static final uf4 f51521e;

    /* JADX INFO: renamed from: f */
    public static final tf4 f51522f;

    /* JADX INFO: renamed from: g */
    public static final ExecutorService f51523g;

    /* JADX INFO: renamed from: h */
    public static final tf4 f51524h;

    /* JADX WARN: Code duplicated, block: B:14:0x0090  */
    static {
        ExecutorService threadPoolExecutor;
        ExecutorService executorServiceMo54330d;
        ExecutorService executorServiceMo54328b;
        if (C18465d.m89626a()) {
            sm3.m55744a();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new hq0("Default")));
        } else {
            s30 s30Var = b40.f43878ed;
            if (C19327a0.m93451c().m58503e(s30Var) == null || !((Boolean) C19327a0.m93451c().m58503e(s30Var)).booleanValue()) {
                threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new hq0("Default"));
            } else {
                s30 s30Var2 = b40.f43896fd;
                if (C19327a0.m93451c().m58503e(s30Var2) != null) {
                    s30 s30Var3 = b40.f43914gd;
                    if (C19327a0.m93451c().m58503e(s30Var3) != null) {
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(((Integer) C19327a0.m93451c().m58503e(s30Var2)).intValue(), ((Integer) C19327a0.m93451c().m58503e(s30Var2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new hq0("Default"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(((Boolean) C19327a0.m93451c().m58503e(s30Var3)).booleanValue());
                        threadPoolExecutor = threadPoolExecutor2;
                    } else {
                        threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new hq0("Default"));
                    }
                } else {
                    threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new hq0("Default"));
                }
            }
        }
        byte[] bArr = null;
        f51517a = new jq0(threadPoolExecutor, bArr);
        if (C18465d.m89626a()) {
            executorServiceMo54330d = sm3.m55744a().mo54330d(5, new hq0("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new hq0("Loader"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorServiceMo54330d = threadPoolExecutor3;
        }
        f51518b = new jq0(executorServiceMo54330d, bArr);
        if (C18465d.m89626a()) {
            executorServiceMo54328b = sm3.m55744a().mo54328b(new hq0("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new hq0("Activeview"));
            threadPoolExecutor4.allowCoreThreadTimeOut(true);
            executorServiceMo54328b = threadPoolExecutor4;
        }
        f51519c = new jq0(executorServiceMo54328b, bArr);
        gq0 gq0Var = new gq0(3, new hq0("Schedule"));
        f51520d = gq0Var;
        f51521e = ag4.m46229d(gq0Var);
        f51522f = new jq0(new iq0(), bArr);
        f51523g = Executors.newSingleThreadExecutor(new hq0("AdQualityMetrics"));
        f51524h = new jq0(ag4.m46226a(), bArr);
    }
}
