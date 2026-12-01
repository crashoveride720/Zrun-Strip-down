package com.qix.library.legacysdk.internal.transfer;

import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_rcsp.task.TaskListener;
import com.qix.library.legacysdk.internal.LegacyLog;
import com.qix.library.legacysdk.internal.callback.LegacyTransferListener;
import com.qix.library.legacysdk.internal.connection.LegacyConnection;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class LegacyFileTransfer {
    private static final byte ACK_FILE_TYPE = -36;
    private static final long ACK_TIMEOUT_MS = 5000;
    private static final long PROGRESS_TIMEOUT_MS = 20000;
    private static final int REASON_USER_CANCEL = 0;
    private Runnable ackTimeout;
    private LegacyConnection.AckListener ackWaiter;
    private final LegacyConnection connection;
    private LegacyTransferListener currentListener;
    private Runnable progressTimeout;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final JieLiFileOperate operate = JieLiFileOperate.getInstance();
    private final AtomicBoolean transferring = new AtomicBoolean(false);
    private final AtomicBoolean finished = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.qix.library.legacysdk.internal.transfer.LegacyFileTransfer$1 */
    public class C116571 implements TaskListener {
        final /* synthetic */ LegacyTransferListener val$listener;

        public C116571(LegacyTransferListener legacyTransferListener) {
            this.val$listener = legacyTransferListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBegin$0(LegacyTransferListener legacyTransferListener) {
            LegacyFileTransfer.this.resetProgressTimeout(legacyTransferListener);
            legacyTransferListener.onBegin();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCancel$4(LegacyTransferListener legacyTransferListener, int i10) {
            if (LegacyFileTransfer.this.finished.compareAndSet(false, true)) {
                LegacyFileTransfer.this.clearProgressTimeout();
                LegacyFileTransfer.this.releaseTransfer();
                legacyTransferListener.onCancel(i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$3(int i10, String str, LegacyTransferListener legacyTransferListener) {
            if (LegacyFileTransfer.this.finished.compareAndSet(false, true)) {
                LegacyLog.m63736w("transfer error " + i10 + ": " + str);
                LegacyFileTransfer.this.clearProgressTimeout();
                LegacyFileTransfer.this.releaseTransfer();
                if (str == null) {
                    str = "transfer error " + i10;
                }
                legacyTransferListener.onError(1008, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFinish$2(LegacyTransferListener legacyTransferListener) {
            if (LegacyFileTransfer.this.finished.compareAndSet(false, true)) {
                LegacyLog.m63734d("transfer finished");
                LegacyFileTransfer.this.clearProgressTimeout();
                LegacyFileTransfer.this.releaseTransfer();
                legacyTransferListener.onSuccess();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onProgress$1(LegacyTransferListener legacyTransferListener, int i10) {
            LegacyFileTransfer.this.resetProgressTimeout(legacyTransferListener);
            legacyTransferListener.onProgress(i10);
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onBegin() {
            Handler handler = LegacyFileTransfer.this.main;
            final LegacyTransferListener legacyTransferListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66267a.lambda$onBegin$0(legacyTransferListener);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onCancel(final int i10) {
            Handler handler = LegacyFileTransfer.this.main;
            final LegacyTransferListener legacyTransferListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66269a.lambda$onCancel$4(legacyTransferListener, i10);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onError(final int i10, final String str) {
            Handler handler = LegacyFileTransfer.this.main;
            final LegacyTransferListener legacyTransferListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66274a.lambda$onError$3(i10, str, legacyTransferListener);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onFinish() {
            Handler handler = LegacyFileTransfer.this.main;
            final LegacyTransferListener legacyTransferListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66272a.lambda$onFinish$2(legacyTransferListener);
                }
            });
        }

        @Override // com.jieli.jl_rcsp.task.TaskListener
        public void onProgress(final int i10) {
            Handler handler = LegacyFileTransfer.this.main;
            final LegacyTransferListener legacyTransferListener = this.val$listener;
            handler.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66278a.lambda$onProgress$1(legacyTransferListener, i10);
                }
            });
        }
    }

    public LegacyFileTransfer(LegacyConnection legacyConnection) {
        this.connection = legacyConnection;
    }

    private void clearAckWaiter() {
        LegacyConnection.AckListener ackListener = this.ackWaiter;
        if (ackListener != null) {
            this.connection.removeAckListener(ackListener);
            this.ackWaiter = null;
        }
        Runnable runnable = this.ackTimeout;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
            this.ackTimeout = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProgressTimeout() {
        Runnable runnable = this.progressTimeout;
        if (runnable != null) {
            this.main.removeCallbacks(runnable);
            this.progressTimeout = null;
        }
    }

    private void finishWithError(LegacyTransferListener legacyTransferListener, int i10, String str) {
        if (this.finished.compareAndSet(false, true)) {
            LegacyLog.m63736w("transfer failed(" + i10 + "): " + str);
            releaseTransfer();
            legacyTransferListener.onError(i10, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancel$8() {
        clearAckWaiter();
        clearProgressTimeout();
        if (!this.transferring.get() || !this.finished.compareAndSet(false, true)) {
            releaseTransfer();
            return;
        }
        LegacyTransferListener legacyTransferListener = this.currentListener;
        releaseTransfer();
        if (legacyTransferListener != null) {
            legacyTransferListener.onCancel(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetProgressTimeout$9(LegacyTransferListener legacyTransferListener) {
        if (this.finished.compareAndSet(false, true)) {
            try {
                this.operate.stopSendFile();
            } catch (Exception unused) {
            }
            releaseTransfer();
            legacyTransferListener.onError(1007, "no progress in 20000ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendFile$4(LegacyTransferListener legacyTransferListener, File file, String str, Integer num) {
        if (num == null) {
            finishWithError(legacyTransferListener, 1010, "refresh device memory timeout");
            return;
        }
        if (MemoryCheck.hasEnoughMemory(file.length(), num.intValue())) {
            startFileTypeHandshake(str, legacyTransferListener);
            return;
        }
        finishWithError(legacyTransferListener, 1006, "file " + file.length() + "B exceeds device memory " + num + "KB");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFileTypeHandshake$5(byte b10, String str, LegacyTransferListener legacyTransferListener) {
        if (b10 == -36) {
            clearAckWaiter();
            startTransfer(str, legacyTransferListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFileTypeHandshake$6(final String str, final LegacyTransferListener legacyTransferListener, final byte b10) {
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f66258a.lambda$startFileTypeHandshake$5(b10, str, legacyTransferListener);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFileTypeHandshake$7(LegacyTransferListener legacyTransferListener) {
        clearAckWaiter();
        finishWithError(legacyTransferListener, 1007, "wait file-type ACK(0xDC) timeout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseTransfer() {
        this.transferring.set(false);
        this.currentListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetProgressTimeout(final LegacyTransferListener legacyTransferListener) {
        clearProgressTimeout();
        Runnable runnable = new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f66256a.lambda$resetProgressTimeout$9(legacyTransferListener);
            }
        };
        this.progressTimeout = runnable;
        this.main.postDelayed(runnable, PROGRESS_TIMEOUT_MS);
    }

    private void startFileTypeHandshake(final String str, final LegacyTransferListener legacyTransferListener) {
        LegacyConnection.AckListener ackListener = new LegacyConnection.AckListener() { // from class: com.qix.library.legacysdk.internal.transfer.i
            @Override // com.qix.library.legacysdk.internal.connection.LegacyConnection.AckListener
            public final void onAck(byte b10) {
                this.f66262a.lambda$startFileTypeHandshake$6(str, legacyTransferListener, b10);
            }
        };
        this.ackWaiter = ackListener;
        this.connection.addAckListener(ackListener);
        Runnable runnable = new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f66265a.lambda$startFileTypeHandshake$7(legacyTransferListener);
            }
        };
        this.ackTimeout = runnable;
        this.main.postDelayed(runnable, ACK_TIMEOUT_MS);
        this.connection.sendFileType(FileType.BADGE.value);
    }

    private void startTransfer(String str, LegacyTransferListener legacyTransferListener) {
        this.operate.startSendFile1(str, new C116571(legacyTransferListener));
    }

    public void cancel() {
        LegacyLog.m63734d("cancel transfer requested");
        try {
            this.operate.stopSendFile();
        } catch (Exception unused) {
        }
        this.connection.cancelPendingRefresh();
        this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f66245a.lambda$cancel$8();
            }
        });
    }

    public void sendFile(final String str, final LegacyTransferListener legacyTransferListener) {
        if (!this.connection.isTransferReady()) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.b
                @Override // java.lang.Runnable
                public final void run() {
                    legacyTransferListener.onError(1005, "device not bound or transfer channel not ready");
                }
            });
            return;
        }
        final File file = new File(str);
        if (!file.exists() || !file.isFile()) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.c
                @Override // java.lang.Runnable
                public final void run() {
                    legacyTransferListener.onError(1009, "file not found: " + str);
                }
            });
            return;
        }
        FileFormatCheck.Format formatDetect = FileFormatCheck.detect(file);
        if (formatDetect == null) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.d
                @Override // java.lang.Runnable
                public final void run() {
                    legacyTransferListener.onError(1011, "unsupported file format (only AVI/JPEG): " + str);
                }
            });
            return;
        }
        if (!this.transferring.compareAndSet(false, true)) {
            this.main.post(new Runnable() { // from class: com.qix.library.legacysdk.internal.transfer.e
                @Override // java.lang.Runnable
                public final void run() {
                    legacyTransferListener.onError(1008, "another transfer in progress");
                }
            });
            return;
        }
        this.finished.set(false);
        this.currentListener = legacyTransferListener;
        LegacyLog.m63734d("sendFile start: " + str + " (" + file.length() + "B, " + formatDetect + ")");
        this.connection.refreshMemoryInfo(new LegacyConnection.MemoryInfoCallback() { // from class: com.qix.library.legacysdk.internal.transfer.f
            @Override // com.qix.library.legacysdk.internal.connection.LegacyConnection.MemoryInfoCallback
            public final void onResult(Integer num) {
                this.f66252a.lambda$sendFile$4(legacyTransferListener, file, str, num);
            }
        });
    }
}
