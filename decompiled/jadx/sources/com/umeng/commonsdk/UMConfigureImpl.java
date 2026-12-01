package com.umeng.commonsdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.utils.onMessageSendListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class UMConfigureImpl {

    /* JADX INFO: renamed from: e */
    private static final int f67919e = 1000;

    /* JADX INFO: renamed from: f */
    private static ScheduledExecutorService f67920f;

    /* JADX INFO: renamed from: g */
    private static Context f67921g;

    /* JADX INFO: renamed from: a */
    private static String f67915a = C11791bd.m64668b().m64671b(C11791bd.f66942o);

    /* JADX INFO: renamed from: b */
    private static CopyOnWriteArrayList<onMessageSendListener> f67916b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    private static int f67917c = 0;

    /* JADX INFO: renamed from: d */
    private static boolean f67918d = false;

    /* JADX INFO: renamed from: h */
    private static int f67922h = 0;

    /* JADX INFO: renamed from: i */
    private static Runnable f67923i = new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (UMConfigureImpl.f67917c == 0 || UMConfigureImpl.f67922h >= 10) {
                    if (!UMConfigureImpl.f67918d) {
                        boolean unused = UMConfigureImpl.f67918d = true;
                        UMConfigureImpl.m65345b(UMConfigureImpl.f67921g);
                    }
                    if (UMConfigureImpl.f67920f != null) {
                        UMConfigureImpl.f67920f.shutdown();
                        ScheduledExecutorService unused2 = UMConfigureImpl.f67920f = null;
                    }
                }
                UMConfigureImpl.m65351f();
            } catch (Exception unused3) {
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static synchronized void m65345b(Context context) {
        try {
            UMEnvelopeBuild.setTransmissionSendFlag(true);
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f67916b;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                Iterator<onMessageSendListener> it = f67916b.iterator();
                while (it.hasNext()) {
                    it.next().onMessageSend();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m65346c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f67915a, 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(f67915a, true);
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m65349d(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f67915a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean(f67915a, false);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m65351f() {
        int i10 = f67922h;
        f67922h = i10 + 1;
        return i10;
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        f67921g = context;
        try {
            if (f67917c < 1) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                return;
            }
            if (m65349d(context)) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                return;
            }
            UMEnvelopeBuild.setTransmissionSendFlag(false);
            m65346c(context);
            if (f67920f == null) {
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                f67920f = scheduledExecutorServiceNewScheduledThreadPool;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(f67923i, 0L, 100L, TimeUnit.MILLISECONDS);
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerInterruptFlag() {
        try {
            f67917c++;
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerMessageSendListener(onMessageSendListener onmessagesendlistener) {
        CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList;
        try {
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList2 = f67916b;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.add(onmessagesendlistener);
            }
            if (UMEnvelopeBuild.getTransmissionSendFlag() && (copyOnWriteArrayList = f67916b) != null && copyOnWriteArrayList.size() > 0) {
                Iterator<onMessageSendListener> it = f67916b.iterator();
                while (it.hasNext()) {
                    it.next().onMessageSend();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeInterruptFlag() {
        try {
            f67917c--;
        } catch (Exception unused) {
        }
    }

    public static synchronized void removeMessageSendListener(onMessageSendListener onmessagesendlistener) {
        try {
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f67916b;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(onmessagesendlistener);
            }
        } catch (Exception unused) {
        }
    }
}
