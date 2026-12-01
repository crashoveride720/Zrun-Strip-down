package com.baidu.navisdk.util.listener;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioManager$OnModeChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.util.common.C7254b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.jieli.component.audio.AudioConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7354a {

    /* JADX INFO: renamed from: a */
    private static final List<Handler> f35091a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private static Context f35092b = null;

    /* JADX INFO: renamed from: c */
    private static volatile boolean f35093c = false;

    /* JADX INFO: renamed from: d */
    private static AudioManager f35094d;

    /* JADX INFO: renamed from: e */
    private static Object f35095e;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a$a */
    public class a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f35096a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context) {
            super(str);
            this.f35096a = context;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C7354a.m38628c(this.f35096a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a$b */
    public class b extends AbstractRunnableC7425b {
        public b(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C7354a.m38631f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a$c */
    public class c implements AudioManager$OnModeChangedListener {
        public void onModeChanged(int i10) {
            C7354a.m38624b(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a$d */
    public class d implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.util.listener.a$d$a */
        public class a extends AbstractRunnableC7425b {
            public a(d dVar, String str) {
                super(str);
            }

            @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
            public void run() {
                Context context = C7354a.f35092b;
                if (C7354a.f35094d == null && context != null) {
                    AudioManager unused = C7354a.f35094d = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
                }
                AudioManager audioManager = C7354a.f35094d;
                int mode = -2;
                if (audioManager != null) {
                    try {
                        mode = audioManager.getMode();
                    } catch (Throwable th2) {
                        if (EnumC7268i.TTS.m38120d()) {
                            EnumC7268i.TTS.m38122e(AbstractCallableC7422g.TAG, "isCalling --> t = " + th2);
                        }
                    }
                }
                EnumC7268i enumC7268i = EnumC7268i.TTS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "isCalling --> mode = " + mode);
                }
                C7354a.m38624b(mode);
            }
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i10) {
            C7424a.m39133a((AbstractRunnableC7425b) new a(this, "PhoneStatusReceiver:onAudioFocusChange"), 10002, 1000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m38622a(Handler handler) {
        if (handler == null) {
            return;
        }
        List<Handler> list = f35091a;
        synchronized (list) {
            try {
                if (!list.contains(handler)) {
                    list.add(handler);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m38624b(int i10) {
        ArrayList<Handler> arrayList;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("PhoneStatusReceiver", "dispatchPhoneState mode = " + i10);
        }
        int i11 = i10 == 1 ? 1 : (i10 == -2 || i10 == -1 || i10 == 0 || i10 == 3) ? 4 : 3;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("PhoneStatusReceiver", "onAudioFocusChange type = " + i11);
        }
        if (i11 == 1) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("PhoneStatusReceiver", "phone state change to CALL_STATE_RINGING");
            }
            C7254b.m37981b().m37983a(1);
        } else if (i11 == 3) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("PhoneStatusReceiver", "phone state change to CALL_STATE_OFFHOOK");
            }
            C7254b.m37981b().m37983a(2);
        } else if (i11 == 4) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("PhoneStatusReceiver", "phone state change to CALL_STATE_IDLE");
            }
            C7254b.m37981b().m37983a(0);
        }
        List<Handler> list = f35091a;
        synchronized (list) {
            try {
                arrayList = !list.isEmpty() ? new ArrayList(list) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        for (Handler handler : arrayList) {
            if (handler != null) {
                Message.obtain(handler, 5556, i11, 0, null).sendToTarget();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static synchronized void m38628c(Context context) {
        try {
            f35092b = context;
            if (f35093c) {
                return;
            }
            if (context == null) {
                return;
            }
            AudioManager audioManager = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
            f35094d = audioManager;
            if (audioManager != null && !audioManager.isMusicActive()) {
                f35095e = m38629d();
                if (Build.VERSION.SDK_INT < 31) {
                    Object obj = f35095e;
                    if (obj instanceof AudioManager.OnAudioFocusChangeListener) {
                        if (audioManager.requestAudioFocus((AudioManager.OnAudioFocusChangeListener) obj, 3, 3) == 1) {
                            EnumC7268i enumC7268i = EnumC7268i.COMMON;
                            if (enumC7268i.m38120d()) {
                                enumC7268i.m38122e("PhoneStatusReceiver", "registerCallingStateListener requestAudioFocus success");
                            }
                        } else {
                            EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e("PhoneStatusReceiver", "registerCallingStateListener requestAudioFocus failed");
                            }
                        }
                    }
                } else if (C7355b.m38632a(f35095e)) {
                    audioManager.addOnModeChangedListener(context.getMainExecutor(), C7356c.m38633a(f35095e));
                    EnumC7268i enumC7268i3 = EnumC7268i.COMMON;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("PhoneStatusReceiver", "registerCallingStateListener addOnModeChangedListener");
                    }
                }
            }
            f35093c = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Object m38629d() {
        return Build.VERSION.SDK_INT >= 31 ? new c() : new d();
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m38630e() {
        C7424a.m39136b(new b("PhoneStatusReceiver::registerCallingStateListener"), ErrorCode.ERROR_NO_NETWORK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static synchronized void m38631f() {
        try {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("PhoneStatusReceiver", "unregisterCallingStateListener isRegister = " + f35093c);
            }
            if (f35093c) {
                Context context = f35092b;
                if (f35094d == null && context != null) {
                    f35094d = (AudioManager) context.getSystemService(AudioConfig.DIR_AUDIO);
                }
                AudioManager audioManager = f35094d;
                if (audioManager != null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        Object obj = f35095e;
                        if (C7355b.m38632a(obj)) {
                            audioManager.removeOnModeChangedListener(C7356c.m38633a(obj));
                        }
                    } else {
                        Object obj2 = f35095e;
                        if (obj2 instanceof AudioManager.OnAudioFocusChangeListener) {
                            audioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) obj2);
                        }
                    }
                }
                f35093c = false;
                f35092b = null;
                f35095e = null;
                f35094d = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38626b(Handler handler) {
        if (handler == null) {
            return;
        }
        List<Handler> list = f35091a;
        synchronized (list) {
            list.remove(handler);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38625b(Context context) {
        C7424a.m39136b(new a("PhoneStatusReceiver::registerCallingStateListener", context), ErrorCode.ERROR_NO_NETWORK);
    }
}
