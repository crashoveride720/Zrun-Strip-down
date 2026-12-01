package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.jieli.jl_rcsp.constant.WatchConstant;
import com.watchchat.whatsapp.sdk.WaTypes;
import com.watchchat.whatsapp.sdk.internal.obfuscated.AbstractC12068G;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.G */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12068G {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f69036a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f69037b = new ThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new ArrayBlockingQueue(64), new ThreadFactory() { // from class: dk.b
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return AbstractC12068G.m66438a(runnable);
        }
    }, new ThreadPoolExecutor.AbortPolicy());

    /* JADX INFO: renamed from: a */
    public static void m66439a(WaTypes.AccountSlot accountSlot, final String str, final String str2) {
        if (Arrays.asList("native_authorized", "platform_start", "qr_observed", "local_cleanup", "platform_logout", "cleanup_ack").contains(str) && Arrays.asList("started", "succeeded", "failed", "pending", "not_confirmed").contains(str2)) {
            synchronized (AbstractC12068G.class) {
                try {
                    LinkedHashMap linkedHashMap = f69036a;
                    C12066E c12066e = (C12066E) linkedHashMap.get(accountSlot);
                    if (c12066e != null) {
                        final InterfaceC12067F interfaceC12067F = (InterfaceC12067F) c12066e.f69034a.get();
                        if (interfaceC12067F == null) {
                            linkedHashMap.remove(accountSlot);
                        } else {
                            if (c12066e.f69035b.add(str + WatchConstant.FAT_FS_ROOT + str2)) {
                                try {
                                    f69037b.execute(new Runnable() { // from class: dk.c
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            interfaceC12067F.mo1257a(str, str2);
                                        }
                                    });
                                } catch (RejectedExecutionException unused) {
                                    synchronized (AbstractC12068G.class) {
                                        try {
                                            C12066E c12066e2 = (C12066E) f69036a.get(accountSlot);
                                            if (c12066e2 != null) {
                                                c12066e2.f69035b.remove(str + WatchConstant.FAT_FS_ROOT + str2);
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m66438a(Runnable runnable) {
        Thread thread = new Thread(runnable, "watchchat-wa-operation-observer");
        thread.setDaemon(true);
        return thread;
    }
}
