package com.jieli.jl_bt_ota.tool.ble;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.jieli.jl_bt_ota.constant.BluetoothConstant;
import com.jieli.jl_bt_ota.interfaces.p256bt.OnBleSendDataCallback;
import com.jieli.jl_bt_ota.model.base.ThreadState;
import com.jieli.jl_bt_ota.model.ble.BleSendParam;
import com.jieli.jl_bt_ota.model.ble.BleSendTask;
import com.jieli.jl_bt_ota.tool.ble.SendBleDataThread;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.concurrent.LinkedBlockingQueue;
import p630t1.InterfaceC18587a;

/* JADX INFO: loaded from: classes4.dex */
public class SendBleDataThread extends Thread {

    /* JADX INFO: renamed from: j */
    private static final String f64657j = "SendBleDataThread";

    /* JADX INFO: renamed from: k */
    private static final long f64658k = 50;

    /* JADX INFO: renamed from: l */
    private static final int f64659l = 26433;

    /* JADX INFO: renamed from: a */
    private final IBleOperation f64660a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC18587a<ThreadState> f64661b;

    /* JADX INFO: renamed from: c */
    private final LinkedBlockingQueue<BleSendTask> f64662c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f64663d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f64664e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f64665f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f64666g;

    /* JADX INFO: renamed from: h */
    private volatile BleSendTask f64667h;

    /* JADX INFO: renamed from: i */
    private final Handler f64668i;

    public interface IBleOperation {
        int getBleMtu(BluetoothDevice bluetoothDevice);

        boolean writeBleData(BleSendParam bleSendParam);
    }

    public SendBleDataThread(IBleOperation iBleOperation, InterfaceC18587a<ThreadState> interfaceC18587a) {
        super(f64657j);
        this.f64662c = new LinkedBlockingQueue<>();
        this.f64663d = false;
        this.f64664e = false;
        this.f64665f = true;
        this.f64666g = false;
        this.f64668i = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: xh.u
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f99921a.m62201a(message);
            }
        });
        this.f64660a = iBleOperation;
        this.f64661b = interfaceC18587a;
    }

    /* JADX INFO: renamed from: a */
    private void m62197a(long j10) {
        synchronized (this.f64662c) {
            if (this.f64664e) {
                return;
            }
            try {
                m62200a("lock", "try to lock, timeout = " + j10);
                if (j10 > 0) {
                    this.f64664e = true;
                    this.f64662c.wait(j10);
                } else if (!this.f64662c.isEmpty()) {
                    JL_Log.m62334d(f64657j, "lock", "Continue working because the task queue is not empty");
                    return;
                } else {
                    this.f64664e = true;
                    this.f64662c.wait();
                }
            } catch (InterruptedException e10) {
                JL_Log.m62342w(f64657j, "lock", "occurred exception : " + e10.getMessage());
            }
            this.f64664e = false;
            m62200a("lock", "release lock.");
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m62205b(BleSendTask bleSendTask) throws InterruptedException {
        if (bleSendTask == null) {
            return true;
        }
        this.f64667h = bleSendTask;
        m62200a("handleTask", "" + bleSendTask);
        this.f64667h.setStatus(BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED);
        this.f64666g = this.f64660a.writeBleData(this.f64667h.getSendParam());
        m62200a("handleTask", "writeDataByBleSync : " + this.f64666g);
        if (this.f64666g && this.f64667h.getStatus() == 257) {
            m62197a(6000L);
        }
        int status = this.f64667h.getStatus();
        StringBuilder sb2 = new StringBuilder("send data status : ");
        sb2.append(status);
        sb2.append(", ");
        sb2.append(status == 0 ? "success" : "fail");
        m62200a("handleTask", sb2.toString());
        BleSendTask bleSendTask2 = this.f64667h;
        if (status == 0) {
            m62199a(bleSendTask2, true);
        } else {
            if (!bleSendTask2.isSendFailedOverLimit()) {
                Thread.sleep(10L);
                return false;
            }
            m62199a(this.f64667h, false);
        }
        return true;
    }

    public boolean addSendTask(BleSendTask bleSendTask) {
        BluetoothDevice device;
        int bleMtu;
        if (!this.f64663d) {
            return false;
        }
        byte[] data = bleSendTask.getData();
        if (data.length == 0 || (bleMtu = this.f64660a.getBleMtu((device = bleSendTask.getDevice()))) <= 0) {
            return false;
        }
        int i10 = 0;
        while (i10 < data.length) {
            int iMin = Math.min(data.length - i10, bleMtu);
            byte[] bArr = new byte[iMin];
            System.arraycopy(data, i10, bArr, 0, iMin);
            if (!m62202a(new BleSendTask(device, bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), bleSendTask.getWriteType(), bArr, bleSendTask.getCallback()))) {
                JL_Log.m62338i(f64657j, "addSendTask", CommonUtil.formatString("loss data, data = [ %s ]", CHexConver.byte2HexStr(bArr)));
                return false;
            }
            i10 += iMin;
        }
        return true;
    }

    public boolean isRunning() {
        return this.f64663d;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JL_Log.m62334d(f64657j, "run", "start");
        InterfaceC18587a<ThreadState> interfaceC18587a = this.f64661b;
        if (interfaceC18587a != null) {
            interfaceC18587a.accept(new ThreadState(getId(), getName()).setState(1));
        }
        while (this.f64663d) {
            this.f64667h = null;
            this.f64666g = false;
            this.f64665f = this.f64662c.isEmpty();
            if (this.f64665f) {
                JL_Log.m62334d(f64657j, "run", "queue is empty, so waiting for data");
                m62197a(0L);
            } else {
                try {
                    if (m62205b(this.f64662c.peek())) {
                        this.f64662c.poll();
                    }
                } catch (InterruptedException e10) {
                    JL_Log.m62342w(f64657j, "run", "exception : " + e10.getMessage());
                }
            }
        }
        this.f64663d = false;
        this.f64664e = false;
        this.f64666g = false;
        this.f64662c.clear();
        this.f64665f = true;
        this.f64668i.removeCallbacksAndMessages(null);
        InterfaceC18587a<ThreadState> interfaceC18587a2 = this.f64661b;
        if (interfaceC18587a2 != null) {
            interfaceC18587a2.accept(new ThreadState(getId(), getName()).setState(0));
        }
        JL_Log.m62334d(f64657j, "run", "exit");
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.f64663d = true;
        super.start();
    }

    public synchronized void stopThread() {
        JL_Log.m62334d(f64657j, "stopThread", "");
        this.f64663d = false;
        m62196a();
    }

    public void wakeupSendThread(BleSendTask bleSendTask) {
        BleSendTask bleSendTask2;
        if (!this.f64663d || bleSendTask == null || (bleSendTask2 = this.f64667h) == null || !bleSendTask2.equals(bleSendTask)) {
            return;
        }
        bleSendTask.setCallback(bleSendTask2.getCallback());
        this.f64667h = bleSendTask;
        m62200a("wakeupSendThread", "status = " + bleSendTask.getStatus());
        m62196a();
    }

    /* JADX INFO: renamed from: a */
    private void m62199a(final BleSendTask bleSendTask, final boolean z10) {
        final OnBleSendDataCallback callback;
        if (bleSendTask == null || bleSendTask.getCallback() == null || (callback = bleSendTask.getCallback()) == null) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: xh.t
            @Override // java.lang.Runnable
            public final void run() {
                SendBleDataThread.m62198a(callback, bleSendTask, z10);
            }
        };
        if (BluetoothConstant.IS_CALLBACK_IN_MAIN) {
            this.f64668i.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62198a(OnBleSendDataCallback onBleSendDataCallback, BleSendTask bleSendTask, boolean z10) {
        onBleSendDataCallback.onResult(bleSendTask.getDevice(), bleSendTask.getServiceUUID(), bleSendTask.getCharacteristicUUID(), z10, bleSendTask.getData());
    }

    /* JADX INFO: renamed from: a */
    private boolean m62202a(BleSendTask bleSendTask) {
        boolean z10;
        if (!this.f64663d) {
            return false;
        }
        synchronized (this.f64662c) {
            try {
                this.f64662c.put(bleSendTask);
                z10 = true;
            } catch (InterruptedException e10) {
                e10.printStackTrace();
                z10 = false;
            }
            m62200a("addTask", "result : " + z10 + ", " + bleSendTask + "\n size : " + this.f64662c.size() + ", isQueueEmpty : " + this.f64665f + ", isWaitingForResult : " + this.f64666g);
            if (z10 && this.f64665f && !this.f64666g) {
                this.f64665f = false;
                m62196a();
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m62201a(Message message) {
        if (f64659l != message.what || !this.f64664e || this.f64662c.isEmpty()) {
            return true;
        }
        JL_Log.m62334d(f64657j, "MSG_CHECK_QUEUE", "size ---> " + this.f64662c.size());
        m62196a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m62196a() {
        boolean zM62204b = m62204b();
        m62200a("tryToUnlock", "unlock : " + zM62204b);
        if (zM62204b) {
            return;
        }
        this.f64668i.removeMessages(f64659l);
        this.f64668i.sendEmptyMessageDelayed(f64659l, f64658k);
    }

    /* JADX INFO: renamed from: a */
    private void m62200a(String str, String str2) {
        if (BluetoothConstant.IS_LOG_BLE_SEND) {
            JL_Log.m62334d(f64657j, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m62204b() {
        synchronized (this.f64662c) {
            m62200a("unlock", "isLocked : " + this.f64664e);
            if (!this.f64664e) {
                return false;
            }
            try {
                m62200a("unlock", "try to unlock");
                this.f64662c.notifyAll();
                this.f64668i.removeMessages(f64659l);
                return true;
            } catch (Exception e10) {
                JL_Log.m62342w(f64657j, "unlock", "occurred exception : " + e10.getMessage());
                return false;
            }
        }
    }
}
