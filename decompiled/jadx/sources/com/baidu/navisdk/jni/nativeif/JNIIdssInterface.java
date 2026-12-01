package com.baidu.navisdk.jni.nativeif;

import android.os.Bundle;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class JNIIdssInterface extends JniInterface {
    public static final Companion Companion = new Companion(null);
    public static final int PAGE_INVALID = 0;
    public static final int TYPE_AI_SEARCH = 1;
    public static final int TYPE_COMMON = 2;
    public static final int TYPE_IDSS = 0;
    public static final int TYPE_PARK = 3;
    private boolean inited;
    private final Object lock;
    private final HashMap<Integer, IdssResponseCallback> responseCallbacks;

    public interface IdssResponseCallback {
        void onFail(int i10);

        void onSuccess(int i10, byte[] bArr);
    }

    public JNIIdssInterface(long j10) {
        super(j10);
        this.responseCallbacks = new HashMap<>();
        this.lock = new Object();
        initIfNeeded();
    }

    private final native void init(long j10);

    private final boolean initIfNeeded() {
        if (!C5098a.m23421a() || getJniEngineAddr() == 0) {
            return false;
        }
        synchronized (this.lock) {
            try {
                if (!this.inited) {
                    init(getJniEngineAddr());
                    this.inited = true;
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    private final native boolean register(long j10, int i10);

    private final native boolean request(long j10, int i10, int i11, Bundle bundle);

    private final native boolean unRegister(long j10, int i10);

    public final void dispatchResponse(int i10, int i11, byte[] bArr) {
        bArr.getClass();
        EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("JNIIdssControl", "JNIIdssControl.dispatchResponse, status=" + i11 + " length=" + bArr.length);
        }
        if (this.responseCallbacks.containsKey(Integer.valueOf(i10))) {
            IdssResponseCallback idssResponseCallback = this.responseCallbacks.get(Integer.valueOf(i10));
            if (i11 == 0) {
                if (idssResponseCallback != null) {
                    idssResponseCallback.onSuccess(i10, bArr);
                }
            } else if (idssResponseCallback != null) {
                idssResponseCallback.onFail(i10);
            }
        }
    }

    public final void registerCallback(int i10, IdssResponseCallback idssResponseCallback) {
        idssResponseCallback.getClass();
        if (initIfNeeded()) {
            register(getJniEngineAddr(), i10);
            this.responseCallbacks.put(Integer.valueOf(i10), idssResponseCallback);
        }
    }

    public final boolean request(int i10, int i11, Bundle bundle) {
        bundle.getClass();
        if (initIfNeeded()) {
            return request(getJniEngineAddr(), i10, i11, bundle);
        }
        return false;
    }

    public final void unRegisterCallback(int i10) {
        if (initIfNeeded()) {
            unRegister(getJniEngineAddr(), i10);
            this.responseCallbacks.remove(Integer.valueOf(i10));
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }
}
