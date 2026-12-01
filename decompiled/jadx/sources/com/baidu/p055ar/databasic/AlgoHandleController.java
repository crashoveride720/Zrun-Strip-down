package com.baidu.p055ar.databasic;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.arrender.IARRenderer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AlgoHandleController {

    /* JADX INFO: renamed from: om */
    private HandlerThread f14593om;

    /* JADX INFO: renamed from: on */
    private HandlerC3056a f14594on;

    /* JADX INFO: renamed from: oj */
    private final List<Long> f14590oj = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: ok */
    private boolean f14591ok = true;
    private int mType = 0;

    /* JADX INFO: renamed from: ol */
    private long f14592ol = 0;

    /* JADX INFO: renamed from: com.baidu.ar.databasic.AlgoHandleController$a */
    public static final class HandlerC3056a extends Handler {

        /* JADX INFO: renamed from: os */
        private boolean f14604os;

        public HandlerC3056a(Looper looper) {
            super(looper);
            this.f14604os = false;
        }

        /* JADX INFO: renamed from: a */
        public void m13417a(int i10, Runnable runnable) {
            if (this.f14604os) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.obj = runnable;
            sendMessage(messageObtain);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1004) {
                this.f14604os = true;
            }
            Runnable runnable = (Runnable) message.obj;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public AlgoHandleController() {
        if (this.f14593om == null) {
            HandlerThread handlerThread = new HandlerThread("HandleHandlerThread");
            this.f14593om = handlerThread;
            handlerThread.start();
        }
        if (this.f14594on == null) {
            this.f14594on = new HandlerC3056a(this.f14593om.getLooper());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cL */
    public void m13413cL() {
        this.f14591ok = false;
        if (this.f14590oj.size() > 0) {
            try {
                Iterator<Long> it = this.f14590oj.iterator();
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    if (jLongValue <= 0 || jLongValue != this.f14592ol) {
                        AlgoHandleAdapter.destroyHandle(jLongValue);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                C3264kf.m14463cl("release Exception:" + e10.getMessage());
            }
        }
        if (this.f14594on != null) {
            this.f14594on = null;
        }
        HandlerThread handlerThread = this.f14593om;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f14593om = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public int m13414d(long j10) {
        m13415e(j10);
        return AlgoHandleAdapter.destroyHandle(j10);
    }

    /* JADX INFO: renamed from: e */
    private void m13415e(long j10) {
        try {
            if (this.f14590oj.contains(Long.valueOf(j10))) {
                int iIndexOf = this.f14590oj.indexOf(Long.valueOf(j10));
                if (iIndexOf < 0) {
                    C3264kf.m14463cl("removeHandle cant find:" + j10);
                } else {
                    this.f14590oj.remove(iIndexOf);
                    if (iIndexOf >= 1) {
                        m13416s(iIndexOf);
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            C3264kf.m14463cl("removeHandle Exception:" + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: s */
    private void m13416s(int i10) {
        if (i10 > 5) {
            C3264kf.m14462ck("type:" + this.mType + " destroyIgnoreHandles current size:" + i10);
            for (int i11 = 0; i11 < i10; i11++) {
                long jLongValue = this.f14590oj.get(0).longValue();
                this.f14590oj.remove(0);
                AlgoHandleAdapter.destroyHandle(jLongValue);
            }
        }
    }

    public long createHandle() {
        HandlerC3056a handlerC3056a;
        if (!this.f14591ok) {
            return 0L;
        }
        final long jCreateHandle = AlgoHandleAdapter.createHandle();
        HandlerThread handlerThread = this.f14593om;
        if (handlerThread != null && handlerThread.isAlive() && (handlerC3056a = this.f14594on) != null) {
            handlerC3056a.m13417a(1001, new Runnable() { // from class: com.baidu.ar.databasic.AlgoHandleController.3
                @Override // java.lang.Runnable
                public void run() {
                    AlgoHandleController.this.f14590oj.add(Long.valueOf(jCreateHandle));
                }
            });
        }
        return jCreateHandle;
    }

    public int destroyHandle(final long j10) {
        HandlerC3056a handlerC3056a;
        HandlerThread handlerThread = this.f14593om;
        if (handlerThread == null || !handlerThread.isAlive() || (handlerC3056a = this.f14594on) == null) {
            return -1;
        }
        handlerC3056a.m13417a(1003, new Runnable() { // from class: com.baidu.ar.databasic.AlgoHandleController.4
            @Override // java.lang.Runnable
            public void run() {
                AlgoHandleController.this.m13414d(j10);
            }
        });
        return 0;
    }

    public byte[] getHandleMaskData(long j10) {
        return AlgoHandleAdapter.getHandleMaskData(j10);
    }

    public int getHandleReserveData(long j10, ReserveHandleData reserveHandleData) {
        return AlgoHandleAdapter.getHandleReserveData(j10, reserveHandleData);
    }

    public int getHandleType(long j10) {
        return AlgoHandleAdapter.getHandleType(j10);
    }

    public int increaseHandleReference(long j10) {
        return AlgoHandleAdapter.increaseHandleReference(j10);
    }

    public void release() {
        HandlerC3056a handlerC3056a;
        this.f14591ok = false;
        HandlerThread handlerThread = this.f14593om;
        if (handlerThread == null || !handlerThread.isAlive() || (handlerC3056a = this.f14594on) == null) {
            return;
        }
        handlerC3056a.m13417a(1004, new Runnable() { // from class: com.baidu.ar.databasic.AlgoHandleController.2
            @Override // java.lang.Runnable
            public void run() {
                AlgoHandleController.this.m13413cL();
            }
        });
    }

    public void sendHandleToRenderer(final long j10, final IARRenderer iARRenderer, final String str) {
        HandlerC3056a handlerC3056a;
        HandlerThread handlerThread = this.f14593om;
        if (handlerThread == null || !handlerThread.isAlive() || (handlerC3056a = this.f14594on) == null) {
            return;
        }
        handlerC3056a.m13417a(1002, new Runnable() { // from class: com.baidu.ar.databasic.AlgoHandleController.1
            @Override // java.lang.Runnable
            public void run() {
                IARRenderer iARRenderer2 = iARRenderer;
                if (iARRenderer2 != null) {
                    iARRenderer2.setAlgoHandleData(j10, str);
                }
            }
        });
    }

    public int setHandleFaceHandle(long j10, long j11) {
        return AlgoHandleAdapter.setHandleFaceHandle(j10, j11);
    }

    public int setHandleInput(long j10, int i10, long j11, int i11, int i12, int i13, boolean z10, int i14, boolean z11, ByteBuffer byteBuffer) {
        this.mType = i10;
        return AlgoHandleAdapter.setHandleInput(j10, i10, j11, i11, i12, i13, z10, i14, z11, byteBuffer);
    }

    public int setHandleMaskThreshold(long j10, float f10) {
        return AlgoHandleAdapter.setHandleMaskThreshold(j10, f10);
    }

    public void setUsingHandle(long j10) {
        this.f14592ol = j10;
    }
}
