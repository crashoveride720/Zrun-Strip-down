package com.jieli.jl_bt_ota.tool.data_handler;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.interfaces.command.OnDataHandlerListener;
import com.jieli.jl_bt_ota.interfaces.p256bt.IBtProxy;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.BaseParameter;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.model.base.CommonResponse;
import com.jieli.jl_bt_ota.model.data.DataInfo;
import com.jieli.jl_bt_ota.model.data.ReceivedDataInfo;
import com.jieli.jl_bt_ota.model.data.SendDataInfo;
import com.jieli.jl_bt_ota.tool.ParseHelper;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class DataHandler implements IDataHandler {

    /* JADX INFO: renamed from: g */
    private static final String f64709g = "DataHandler";

    /* JADX INFO: renamed from: a */
    private final IBtProxy f64710a;

    /* JADX INFO: renamed from: b */
    private final OnDataHandlerListener f64711b;

    /* JADX INFO: renamed from: c */
    private final CommandCache f64712c = new CommandCache();

    /* JADX INFO: renamed from: d */
    private final Handler f64713d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    private WorkThread f64714e;

    /* JADX INFO: renamed from: f */
    private DataHandlerThread f64715f;

    public interface ThreadStateListener {
        void onFinish(long j10);

        void onStart(long j10);
    }

    public class WorkThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: c */
        private static final int f64730c = 1;

        /* JADX INFO: renamed from: d */
        private static final int f64731d = 2;

        /* JADX INFO: renamed from: a */
        private Handler f64732a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f64732a == null) {
                this.f64732a = new Handler(getLooper(), this);
            }
            return this.f64732a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                DataInfo dataInfo = (DataInfo) message.obj;
                if (DataHandler.this.f64715f == null) {
                    return false;
                }
                DataHandler.this.f64715f.tryToAddSendData(dataInfo);
                return false;
            }
            if (i10 != 2) {
                return false;
            }
            DataInfo dataInfo2 = (DataInfo) message.obj;
            if (DataHandler.this.f64715f == null || dataInfo2 == null) {
                return false;
            }
            DataHandler.this.f64715f.tryToAddRecvData(dataInfo2);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f64732a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            if (this.f64732a == null) {
                this.f64732a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f64732a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = dataInfo;
            this.f64732a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            if (this.f64732a == null) {
                this.f64732a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f64732a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = dataInfo;
            this.f64732a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandler(IBtProxy iBtProxy, OnDataHandlerListener onDataHandlerListener) {
        this.f64710a = (IBtProxy) CommonUtil.checkNotNull(iBtProxy, "IBtProxy can not be null.");
        this.f64711b = onDataHandlerListener;
        m62244a();
    }

    /* JADX INFO: renamed from: a */
    private void m62244a() {
        if (this.f64715f == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f64715f = dataHandlerThread;
            dataHandlerThread.start();
            m62246b();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m62246b() {
        if (this.f64714e == null) {
            this.f64714e = new WorkThread("Work_Thread");
        }
        this.f64714e.start();
    }

    /* JADX INFO: renamed from: c */
    private void m62248c() {
        DataHandlerThread dataHandlerThread = this.f64715f;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        m62250d();
    }

    /* JADX INFO: renamed from: d */
    private void m62250d() {
        WorkThread workThread = this.f64714e;
        if (workThread != null) {
            workThread.quitSafely();
            this.f64714e = null;
        }
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void addRecvData(ReceivedDataInfo receivedDataInfo) {
        if (this.f64714e == null) {
            m62244a();
        }
        this.f64714e.tryToAddRecvData(receivedDataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void addSendData(SendDataInfo<?> sendDataInfo) {
        if (this.f64714e == null) {
            m62244a();
        }
        this.f64714e.tryToAddSendData(sendDataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void release() {
        JL_Log.m62336e(f64709g, "release", "");
        m62248c();
    }

    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a */
        private final String f64725a;

        /* JADX INFO: renamed from: b */
        private final long f64726b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f64727c;

        /* JADX INFO: renamed from: d */
        private final ThreadStateListener f64728d;

        public TimerThread(long j10, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f64725a = "TimerThread";
            this.f64726b = j10;
            this.f64728d = threadStateListener;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m62283a() {
            this.f64727c = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f64727c) {
                try {
                    Thread.sleep(this.f64726b);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
                if (DataHandler.this.f64715f == null) {
                    break;
                } else {
                    DataHandler.this.f64715f.m62280f();
                }
            }
            this.f64727c = false;
            JL_Log.m62342w(DataHandler.f64709g, "TimerThread", "end....id : " + getId());
            ThreadStateListener threadStateListener = this.f64728d;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f64727c = true;
            super.start();
            JL_Log.m62342w(DataHandler.f64709g, "TimerThread", " start.... id : " + getId());
            ThreadStateListener threadStateListener = this.f64728d;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }
    }

    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: a */
        private final String f64716a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f64717b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f64718c;

        /* JADX INFO: renamed from: d */
        private final LinkedBlockingQueue<DataInfo> f64719d;

        /* JADX INFO: renamed from: e */
        private final CopyOnWriteArrayList<ReceivedDataInfo> f64720e;

        /* JADX INFO: renamed from: f */
        private final CopyOnWriteArrayList<SendDataInfo<?>> f64721f;

        /* JADX INFO: renamed from: g */
        private TimerThread f64722g;

        public DataHandlerThread() {
            super("DataHandlerThread");
            this.f64716a = DataHandlerThread.class.getSimpleName();
            this.f64719d = new LinkedBlockingQueue<>();
            this.f64720e = new CopyOnWriteArrayList<>();
            this.f64721f = new CopyOnWriteArrayList<>();
        }

        /* JADX INFO: renamed from: a */
        private void m62263a(ArrayList<BasePacket> arrayList) {
            ArrayList<BasePacket> arrayList2 = arrayList;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                return;
            }
            ArrayList<SendDataInfo<?>> arrayListM62265b = m62265b();
            if (arrayListM62265b.isEmpty()) {
                return;
            }
            JL_Log.m62334d(DataHandler.f64709g, "checkHaveResponseList", "waitList size : " + arrayListM62265b.size());
            ArrayList arrayList3 = new ArrayList();
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                BasePacket basePacket = arrayList2.get(i10);
                i10++;
                BasePacket basePacket2 = basePacket;
                if (basePacket2 != null) {
                    int size2 = arrayListM62265b.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        SendDataInfo<?> sendDataInfo = arrayListM62265b.get(i11);
                        i11++;
                        final SendDataInfo<?> sendDataInfo2 = sendDataInfo;
                        if (sendDataInfo2.getOpCode() == basePacket2.getOpCode() && sendDataInfo2.getSn() == basePacket2.getOpCodeSn()) {
                            CommandBase<?, ?> commandBaseConvert2Command = ParseHelper.convert2Command(basePacket2, m62252a(sendDataInfo2.getDevice(), basePacket2));
                            final CommandCallback<C> callback = sendDataInfo2.getCallback();
                            JL_Log.m62334d(DataHandler.f64709g, "checkHaveResponseList", "callback command -> " + commandBaseConvert2Command);
                            m62257a(sendDataInfo2.getDevice(), sendDataInfo2.getOpCode(), sendDataInfo2.getSn());
                            if (commandBaseConvert2Command == null) {
                                DataHandler.this.f64713d.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DataHandler.DataHandlerThread.m62267b(callback, sendDataInfo2);
                                    }
                                });
                            } else {
                                sendDataInfo2.setCommand(commandBaseConvert2Command);
                                m62260a((SendDataInfo) sendDataInfo2);
                            }
                            arrayList3.add(sendDataInfo2);
                            break;
                        }
                        if (sendDataInfo2.getTimeoutMs() < 500) {
                            sendDataInfo2.setTimeoutMs(500);
                        }
                        ArrayList<SendDataInfo<?>> arrayList4 = arrayListM62265b;
                        if (timeInMillis - sendDataInfo2.getSendTime() > sendDataInfo2.getTimeoutMs()) {
                            int reSendCount = sendDataInfo2.getReSendCount();
                            JL_Log.m62336e(DataHandler.f64709g, "checkHaveResponseList", "wait for response timeout !!! reSend count : " + reSendCount + ", data : " + sendDataInfo2);
                            if (reSendCount >= 3) {
                                JL_Log.m62336e(DataHandler.f64709g, "checkHaveResponseList", "retry count over time, callbackTimeOutError.");
                                m62269b(sendDataInfo2);
                                arrayList3.add(sendDataInfo2);
                            } else {
                                sendDataInfo2.setReSendCount(reSendCount + 1);
                                sendDataInfo2.setSend(false);
                            }
                        }
                        arrayListM62265b = arrayList4;
                    }
                }
                arrayList2 = arrayList;
                arrayListM62265b = arrayListM62265b;
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            this.f64721f.removeAll(arrayList3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m62270b(SendDataInfo sendDataInfo, CommandCallback commandCallback) {
            BaseError cmdSn = OTAError.buildError(12290).setOpCode(sendDataInfo.getOpCode()).setCmdSn(sendDataInfo.getSn());
            if (commandCallback != null) {
                commandCallback.onErrCode(cmdSn);
            }
            if (DataHandler.this.f64711b != null) {
                DataHandler.this.f64711b.onRCSPError(sendDataInfo.getDevice(), cmdSn);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m62272c() {
            m62255a();
            SendDataInfo<?> sendDataInfoM62275d = m62275d();
            if (sendDataInfoM62275d != null) {
                m62277d(sendDataInfoM62275d);
            } else if (m62265b().isEmpty()) {
                m62278e();
            } else {
                m62256a(500);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m62277d(SendDataInfo<?> sendDataInfo) {
            byte[] sendData = sendDataInfo.getSendData();
            if (sendData == null || sendData.length == 0) {
                JL_Log.m62338i(DataHandler.f64709g, "sendData", "pack data error.");
                m62274c(sendDataInfo);
                return;
            }
            int deviceReceiveMtu = sendDataInfo.getDeviceReceiveMtu();
            JL_Log.m62338i(DataHandler.f64709g, "sendData", "data : [" + CHexConver.byte2HexStr(sendData) + "], sendMtu = " + deviceReceiveMtu);
            if (sendData.length > deviceReceiveMtu + 8) {
                JL_Log.m62336e(DataHandler.f64709g, "sendData", "data over communication mtu [" + deviceReceiveMtu + "] limit.");
                m62274c(sendDataInfo);
                return;
            }
            boolean zWriteData = false;
            for (int i10 = 0; i10 < 3 && !(zWriteData = DataHandler.this.f64710a.writeData(sendDataInfo.getDevice(), sendData)); i10++) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            JL_Log.m62338i(DataHandler.f64709g, "sendData", "" + zWriteData);
            if (!zWriteData) {
                m62274c(sendDataInfo);
                return;
            }
            if (sendDataInfo.getBasePacket().getHasResponse() == 1) {
                sendDataInfo.setSend(true);
                sendDataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                final CommandCallback<C> callback = sendDataInfo.getCallback();
                if (callback != 0) {
                    DataHandler.this.f64713d.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onCommandResponse(null);
                        }
                    });
                }
                this.f64721f.remove(sendDataInfo);
            }
        }

        /* JADX INFO: renamed from: e */
        private void m62278e() {
            TimerThread timerThread = this.f64722g;
            if (timerThread == null || !timerThread.f64727c) {
                return;
            }
            JL_Log.m62338i(DataHandler.f64709g, "stopTimer", "");
            timerThread.m62283a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public void m62280f() {
            if (this.f64718c) {
                synchronized (this.f64719d) {
                    try {
                        if (this.f64718c) {
                            JL_Log.m62338i(DataHandler.f64709g, "wakeUpThread", "notifyAll");
                            this.f64719d.notifyAll();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f64719d) {
                while (this.f64717b) {
                    if (this.f64719d.isEmpty()) {
                        this.f64718c = true;
                        m62272c();
                        JL_Log.m62334d(DataHandler.f64709g, this.f64716a, "Thread is waiting...");
                        try {
                            this.f64719d.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.f64718c = false;
                        m62268b(this.f64719d.poll());
                        m62272c();
                    }
                }
            }
            JL_Log.m62336e(DataHandler.f64709g, this.f64716a, "exit...");
            this.f64720e.clear();
            this.f64721f.clear();
            this.f64719d.clear();
            this.f64717b = false;
            m62278e();
            DataHandler.this.f64715f = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f64717b = true;
            super.start();
            JL_Log.m62338i(DataHandler.f64709g, this.f64716a, "start....");
        }

        public void stopThread() {
            JL_Log.m62342w(DataHandler.f64709g, this.f64716a, "stopThread");
            this.f64717b = false;
            m62280f();
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            JL_Log.m62334d(DataHandler.f64709g, "tryToAddRecvData", m62264a(dataInfo) + ",isWaiting = " + this.f64718c);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            JL_Log.m62334d(DataHandler.f64709g, "tryToAddSendData", m62264a(dataInfo) + ",isWaiting = " + this.f64718c);
        }

        /* JADX INFO: renamed from: c */
        private void m62274c(final SendDataInfo<?> sendDataInfo) {
            if (sendDataInfo == null) {
                return;
            }
            this.f64721f.remove(sendDataInfo);
            final CommandCallback<C> callback = sendDataInfo.getCallback();
            DataHandler.this.f64713d.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64754a.m62270b(sendDataInfo, callback);
                }
            });
        }

        /* JADX INFO: renamed from: b */
        private void m62268b(DataInfo dataInfo) {
            if (dataInfo == null) {
                return;
            }
            if (dataInfo.getType() == 1) {
                this.f64720e.add((ReceivedDataInfo) dataInfo);
                m62280f();
            } else {
                this.f64721f.add((SendDataInfo) dataInfo);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m62267b(CommandCallback commandCallback, SendDataInfo sendDataInfo) {
            if (commandCallback != null) {
                commandCallback.onErrCode(OTAError.buildError(12293).setOpCode(sendDataInfo.getOpCode()).setCmdSn(sendDataInfo.getSn()));
            }
        }

        /* JADX INFO: renamed from: b */
        private ArrayList<SendDataInfo<?>> m62265b() {
            if (this.f64721f.isEmpty()) {
                return new ArrayList<>();
            }
            ArrayList<SendDataInfo<?>> arrayList = new ArrayList<>();
            for (SendDataInfo<?> sendDataInfo : this.f64721f) {
                if (sendDataInfo.isSend()) {
                    arrayList.add(sendDataInfo);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        private void m62269b(final SendDataInfo<?> sendDataInfo) {
            if (sendDataInfo == null) {
                return;
            }
            final CommandCallback<C> callback = sendDataInfo.getCallback();
            m62257a(sendDataInfo.getDevice(), sendDataInfo.getOpCode(), sendDataInfo.getSn());
            DataHandler.this.f64713d.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64751a.m62261a(sendDataInfo, callback);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        private SendDataInfo<?> m62275d() {
            if (this.f64721f.isEmpty()) {
                return null;
            }
            for (SendDataInfo<?> sendDataInfo : this.f64721f) {
                if (!sendDataInfo.isSend()) {
                    return sendDataInfo;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        private void m62256a(int i10) {
            TimerThread timerThread = this.f64722g;
            if (timerThread != null) {
                if (timerThread.f64727c) {
                    return;
                }
                timerThread.f64727c = true;
            } else {
                TimerThread timerThread2 = DataHandler.this.new TimerThread(i10, new ThreadStateListener() { // from class: com.jieli.jl_bt_ota.tool.data_handler.DataHandler.DataHandlerThread.1
                    @Override // com.jieli.jl_bt_ota.tool.data_handler.DataHandler.ThreadStateListener
                    public void onFinish(long j10) {
                        if (DataHandlerThread.this.f64722g == null || DataHandlerThread.this.f64722g.getId() != j10) {
                            return;
                        }
                        DataHandlerThread.this.f64722g = null;
                    }

                    @Override // com.jieli.jl_bt_ota.tool.data_handler.DataHandler.ThreadStateListener
                    public void onStart(long j10) {
                    }
                });
                this.f64722g = timerThread2;
                timerThread2.start();
            }
        }

        /* JADX INFO: renamed from: a */
        private CommandBase<?, ?> m62252a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
            if (basePacket == null) {
                return null;
            }
            return DataHandler.this.f64712c.getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
        }

        /* JADX INFO: renamed from: a */
        private void m62257a(BluetoothDevice bluetoothDevice, int i10, int i11) {
            DataHandler.this.f64712c.removeCommandBase(bluetoothDevice, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        private boolean m62264a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f64719d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                m62280f();
            }
            return zOffer;
        }

        /* JADX INFO: renamed from: a */
        private void m62255a() {
            ArrayList<BasePacket> arrayList = new ArrayList<>();
            if (!this.f64720e.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (ReceivedDataInfo receivedDataInfo : this.f64720e) {
                    BluetoothDevice device = receivedDataInfo.getDevice();
                    ArrayList<BasePacket> arrayListFindPacketData = ParseHelper.findPacketData(device, receivedDataInfo.getDeviceSendMtu(), receivedDataInfo.getData());
                    if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
                        arrayList2.add(receivedDataInfo);
                        int size = arrayListFindPacketData.size();
                        int i10 = 0;
                        while (i10 < size) {
                            BasePacket basePacket = arrayListFindPacketData.get(i10);
                            i10++;
                            BasePacket basePacket2 = basePacket;
                            if (basePacket2.getType() == 1) {
                                CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket2, m62252a(device, basePacket2));
                                if (commandBaseConvert2Command != null && DataHandler.this.f64711b != null) {
                                    DataHandler.this.f64711b.onReceivedCmd(device, commandBaseConvert2Command);
                                }
                            } else {
                                arrayList.add(basePacket2);
                            }
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    this.f64720e.removeAll(arrayList2);
                }
                m62263a(arrayList);
                return;
            }
            m62263a((ArrayList<BasePacket>) null);
        }

        /* JADX INFO: renamed from: a */
        private <C extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void m62260a(final SendDataInfo<C> sendDataInfo) {
            final CommandCallback<C> callback;
            if (sendDataInfo == null || (callback = sendDataInfo.getCallback()) == null) {
                return;
            }
            DataHandler.this.f64713d.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.a
                @Override // java.lang.Runnable
                public final void run() {
                    DataHandler.DataHandlerThread.m62259a(callback, sendDataInfo);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m62259a(CommandCallback commandCallback, SendDataInfo sendDataInfo) {
            commandCallback.onCommandResponse(sendDataInfo.getCommand());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m62261a(SendDataInfo sendDataInfo, CommandCallback commandCallback) {
            BaseError cmdSn = OTAError.buildError(ErrorCode.SUB_ERR_SEND_TIMEOUT).setOpCode(sendDataInfo.getOpCode()).setCmdSn(sendDataInfo.getSn());
            if (commandCallback != null) {
                commandCallback.onErrCode(cmdSn);
            }
            if (DataHandler.this.f64711b != null) {
                DataHandler.this.f64711b.onRCSPError(sendDataInfo.getDevice(), cmdSn);
            }
        }
    }
}
