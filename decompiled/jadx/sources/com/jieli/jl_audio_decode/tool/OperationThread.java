package com.jieli.jl_audio_decode.tool;

import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_audio_decode.callback.OnStateCallback;
import com.jieli.jl_audio_decode.callback.OnThreadFinishListener;
import com.jieli.jl_audio_decode.constant.ErrorCode;

/* JADX INFO: loaded from: classes4.dex */
abstract class OperationThread extends Thread {
    public static final int OP_ADD_STREAM_DATA = 3;
    public static final int OP_DECODE_FILE = 1;
    public static final int OP_ENCODE_FILE = 2;
    protected final OnStateCallback callback;
    protected final OnThreadFinishListener listener;
    protected final BaseManager manager;
    protected final Handler uiHandler;

    public OperationThread(String str, BaseManager baseManager, OnStateCallback onStateCallback, OnThreadFinishListener onThreadFinishListener) {
        super(str);
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.manager = baseManager;
        this.callback = onStateCallback;
        this.listener = onThreadFinishListener;
    }

    public void callbackError(final int i10, final String str) {
        final OnStateCallback onStateCallback = this.callback;
        if (onStateCallback != null) {
            this.uiHandler.post(new Runnable() { // from class: com.jieli.jl_audio_decode.tool.b
                @Override // java.lang.Runnable
                public final void run() {
                    onStateCallback.onError(i10, str);
                }
            });
        }
    }

    public void onThreadFinish() {
        final OnThreadFinishListener onThreadFinishListener = this.listener;
        if (onThreadFinishListener == null) {
            return;
        }
        this.uiHandler.post(new Runnable() { // from class: com.jieli.jl_audio_decode.tool.a
            @Override // java.lang.Runnable
            public final void run() {
                onThreadFinishListener.onThreadFinish(this.f64418a.getId());
            }
        });
    }

    public abstract int operation();

    public void callbackError(int i10) {
        callbackError(i10, ErrorCode.getErrorMsg(i10));
    }

    public OperationThread(BaseManager baseManager, OnStateCallback onStateCallback, OnThreadFinishListener onThreadFinishListener) {
        this(null, baseManager, onStateCallback, onThreadFinishListener);
    }
}
