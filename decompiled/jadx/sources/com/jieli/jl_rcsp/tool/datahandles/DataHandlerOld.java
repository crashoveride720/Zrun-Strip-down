package com.jieli.jl_rcsp.tool.datahandles;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.DataInfo;
import com.jieli.jl_rcsp.model.ReceivedDataInfo;
import com.jieli.jl_rcsp.model.SendDataInfo;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.BasePacket;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.tool.CommandHelper;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class DataHandlerOld implements DataHandler {

    /* JADX INFO: renamed from: h */
    public static final String f65506h = "jl_rcsp";

    /* JADX INFO: renamed from: a */
    public final IBluetoothProxy f65507a;

    /* JADX INFO: renamed from: b */
    public final OnRcspHandlerListener f65508b;

    /* JADX INFO: renamed from: c */
    public final Handler f65509c;

    /* JADX INFO: renamed from: d */
    public WorkThread f65510d;

    /* JADX INFO: renamed from: e */
    public DataHandlerThread f65511e;

    /* JADX INFO: renamed from: f */
    public volatile byte[] f65512f;

    /* JADX INFO: renamed from: g */
    public volatile int f65513g = 0;

    public class WorkThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: c */
        public static final int f65527c = 1;

        /* JADX INFO: renamed from: d */
        public static final int f65528d = 2;

        /* JADX INFO: renamed from: a */
        public Handler f65529a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f65529a == null) {
                this.f65529a = new Handler(getLooper(), this);
            }
            return this.f65529a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message == null) {
                return false;
            }
            int i10 = message.what;
            if (i10 == 1) {
                SendDataInfo sendDataInfo = (SendDataInfo) message.obj;
                if (DataHandlerOld.this.f65511e != null) {
                    DataHandlerOld.this.f65511e.tryToAddSendData(sendDataInfo);
                }
            } else if (i10 == 2) {
                ReceivedDataInfo receivedDataInfo = (ReceivedDataInfo) message.obj;
                if (DataHandlerOld.this.f65511e != null && receivedDataInfo != null) {
                    DataHandlerOld.this.f65511e.tryToAddRecvData(receivedDataInfo);
                }
            }
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f65529a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(ReceivedDataInfo receivedDataInfo) {
            if (this.f65529a == null) {
                this.f65529a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f65529a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = receivedDataInfo;
            this.f65529a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(SendDataInfo sendDataInfo) {
            if (this.f65529a == null) {
                this.f65529a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f65529a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = sendDataInfo;
            this.f65529a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandlerOld(IBluetoothProxy iBluetoothProxy, OnRcspHandlerListener onRcspHandlerListener) throws NullPointerException {
        if (iBluetoothProxy == null) {
            C3582i.m15514a("IBluetoothProxy can not be null.");
            throw null;
        }
        this.f65507a = iBluetoothProxy;
        this.f65508b = onRcspHandlerListener;
        this.f65509c = new Handler(Looper.getMainLooper());
        m62912b();
    }

    /* JADX INFO: renamed from: a */
    public static BasePacket m62897a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return null;
        }
        byte[] booleanArrayBig = CHexConver.getBooleanArrayBig(bArr[0]);
        int iByteToInt = CHexConver.byteToInt(bArr[1]);
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, 2, bArr2, 0, 2);
        int iBytesToInt = CHexConver.bytesToInt(bArr2[0], bArr2[1]);
        BasePacket basePacket = new BasePacket();
        int i10 = 7;
        int iByteToInt2 = CHexConver.byteToInt(booleanArrayBig[7]);
        int iByteToInt3 = CHexConver.byteToInt(booleanArrayBig[6]);
        basePacket.setType(iByteToInt2);
        basePacket.setHasResponse(iByteToInt3);
        basePacket.setOpCode(iByteToInt);
        basePacket.setParamLen(iBytesToInt);
        if (iBytesToInt > 0) {
            if (iByteToInt2 == 0) {
                byte[] bArr3 = new byte[1];
                System.arraycopy(bArr, 4, bArr3, 0, 1);
                basePacket.setStatus(CHexConver.byteToInt(bArr3[0]));
                byte[] bArr4 = new byte[1];
                System.arraycopy(bArr, 5, bArr4, 0, 1);
                basePacket.setOpCodeSn(CHexConver.byteToInt(bArr4[0]));
                if (iByteToInt == 1) {
                    byte[] bArr5 = new byte[1];
                    System.arraycopy(bArr, 6, bArr5, 0, 1);
                    basePacket.setXmOpCode(CHexConver.byteToInt(bArr5[0]));
                } else {
                    i10 = 6;
                }
            } else {
                byte[] bArr6 = new byte[1];
                System.arraycopy(bArr, 4, bArr6, 0, 1);
                basePacket.setOpCodeSn(CHexConver.byteToInt(bArr6[0]));
                if (iByteToInt == 1) {
                    byte[] bArr7 = new byte[1];
                    System.arraycopy(bArr, 5, bArr7, 0, 1);
                    basePacket.setXmOpCode(CHexConver.byteToInt(bArr7[0]));
                    i10 = 6;
                } else {
                    i10 = 5;
                }
            }
            int i11 = iBytesToInt - (i10 - 4);
            byte[] bArr8 = new byte[i11];
            System.arraycopy(bArr, i10, bArr8, 0, i11);
            basePacket.setParamData(bArr8);
            JL_Log.m62984d("jl_rcsp", "parsePacketData", RcspUtil.formatString("packet type : %d, opCode : %d, sn :%d, device : %s", Integer.valueOf(basePacket.getType()), Integer.valueOf(basePacket.getOpCode()), Integer.valueOf(basePacket.getOpCodeSn()), bluetoothDevice));
        }
        return basePacket;
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addRecvData(ReceivedDataInfo receivedDataInfo) {
        if (this.f65510d == null) {
            m62912b();
        }
        WorkThread workThread = this.f65510d;
        if (workThread != null) {
            workThread.tryToAddRecvData(receivedDataInfo);
        }
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addSendData(SendDataInfo sendDataInfo) {
        if (this.f65510d == null) {
            m62912b();
        }
        WorkThread workThread = this.f65510d;
        if (workThread != null) {
            workThread.tryToAddSendData(sendDataInfo);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62912b() {
        if (this.f65511e == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f65511e = dataHandlerThread;
            dataHandlerThread.start();
            m62913c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62913c() {
        if (this.f65510d == null) {
            this.f65510d = new WorkThread("Work_Thread");
        }
        this.f65510d.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m62914d() {
        DataHandlerThread dataHandlerThread = this.f65511e;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        m62915e();
    }

    /* JADX INFO: renamed from: e */
    public final void m62915e() {
        WorkThread workThread = this.f65510d;
        if (workThread != null) {
            workThread.quitSafely();
            this.f65510d = null;
        }
    }

    public ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        ArrayList<BasePacket> arrayList;
        byte[] bArr2;
        if (bArr != null && bArr.length > 0) {
            int length = bArr.length;
            if (this.f65513g > 0) {
                bArr2 = new byte[this.f65513g + length];
                System.arraycopy(this.f65512f, 0, bArr2, 0, this.f65513g);
                System.arraycopy(bArr, 0, bArr2, this.f65513g, length);
                length += this.f65513g;
                this.f65513g = 0;
            } else {
                bArr2 = (byte[]) bArr.clone();
            }
            arrayList = new ArrayList<>();
            int i10 = 0;
            int i11 = -1;
            while (i10 < length) {
                for (int i12 = i10; i12 < length; i12++) {
                    if (bArr2[i12] == -2) {
                        int i13 = i12 + 1;
                        if (i13 >= length) {
                            m62911a(bArr2, i12, length - i12);
                            break;
                        }
                        if (bArr2[i13] == -36) {
                            int i14 = i12 + 2;
                            if (i14 >= length) {
                                m62911a(bArr2, i12, length - i12);
                                break;
                            }
                            if (bArr2[i14] == -70) {
                                int i15 = i12 + 3;
                                if (i15 >= length) {
                                    m62911a(bArr2, i12, length - i12);
                                    break;
                                }
                                i11 = i15;
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (i11 <= 0) {
                    JL_Log.m62994w("jl_rcsp", "findPacketData", "No header data found.");
                    break;
                }
                int i16 = i11 + 4;
                if (i16 <= length) {
                    byte[] bArr3 = new byte[2];
                    System.arraycopy(bArr2, i11 + 2, bArr3, 0, 2);
                    int iBytesToInt = CHexConver.bytesToInt(bArr3[0], bArr3[1]);
                    int iM62903b = m62903b(bluetoothDevice);
                    if (iBytesToInt > iM62903b) {
                        JL_Log.m62987e("jl_rcsp", "findPacketData", RcspUtil.formatString("data length[%d] over communicationMtu[%d], cast away", Integer.valueOf(iBytesToInt), Integer.valueOf(iM62903b)));
                        i10 += i11;
                    } else {
                        int i17 = i16 + iBytesToInt;
                        int i18 = i17 + 1;
                        if (i18 > length) {
                            int i19 = i11 - 3;
                            m62911a(bArr2, i19, length - i19);
                        } else if (bArr2[i17] == -17) {
                            int i20 = iBytesToInt + 4;
                            byte[] bArr4 = new byte[i20];
                            System.arraycopy(bArr2, i11, bArr4, 0, i20);
                            BasePacket basePacketM62897a = m62897a(bluetoothDevice, bArr4);
                            if (basePacketM62897a != null) {
                                arrayList.add(basePacketM62897a);
                            }
                            if (i18 == length) {
                                break;
                            }
                            i11 = -1;
                            i10 = i18;
                        } else {
                            i10++;
                        }
                    }
                } else {
                    int i21 = i11 - 3;
                    m62911a(bArr2, i21, length - i21);
                }
                i10 = length;
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void release() {
        JL_Log.m62990i("jl_rcsp", "release", "=====>>>");
        this.f65509c.removeCallbacksAndMessages(null);
        CommandHelper.getInstance().release();
        m62914d();
    }

    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a */
        public final long f65523a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f65524b;

        /* JADX INFO: renamed from: c */
        public final ThreadStateListener f65525c;

        public TimerThread(long j10, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f65523a = j10;
            this.f65525c = threadStateListener;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m62935a() {
            this.f65524b = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f65524b) {
                try {
                    Thread.sleep(this.f65523a);
                    if (DataHandlerOld.this.f65511e == null) {
                        break;
                    } else {
                        DataHandlerOld.this.f65511e.m62932f();
                    }
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            this.f65524b = false;
            JL_Log.m62994w("jl_rcsp", "TimerThread", "end. thread id : " + getId());
            ThreadStateListener threadStateListener = this.f65525c;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f65524b = true;
            super.start();
            JL_Log.m62994w("jl_rcsp", "TimerThread", "start. thread id : " + getId());
            ThreadStateListener threadStateListener = this.f65525c;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m62903b(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }

    /* JADX INFO: renamed from: c */
    public static int m62905c(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxReceiveMtu(bluetoothDevice);
    }

    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: a */
        public volatile boolean f65514a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f65515b;

        /* JADX INFO: renamed from: c */
        public final List<ReceivedDataInfo> f65516c;

        /* JADX INFO: renamed from: d */
        public final LinkedBlockingQueue<DataInfo> f65517d;

        /* JADX INFO: renamed from: e */
        public final List<SendDataInfo> f65518e;

        /* JADX INFO: renamed from: f */
        public final List<SendDataInfo> f65519f;

        /* JADX INFO: renamed from: g */
        public TimerThread f65520g;

        public DataHandlerThread() {
            super("DataHandlerThread");
            this.f65516c = Collections.synchronizedList(new ArrayList());
            this.f65517d = new LinkedBlockingQueue<>();
            this.f65518e = Collections.synchronizedList(new ArrayList());
            this.f65519f = Collections.synchronizedList(new ArrayList());
        }

        /* JADX INFO: renamed from: a */
        public final void m62920a() {
            int i10 = 1;
            if (!this.f65516c.isEmpty()) {
                JL_Log.m62984d("jl_rcsp", "checkResponseListModify", "start --> size = " + this.f65516c.size());
                ArrayList arrayList = new ArrayList(this.f65516c);
                this.f65516c.clear();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ReceivedDataInfo receivedDataInfo = (ReceivedDataInfo) obj;
                    BluetoothDevice device = receivedDataInfo.getDevice();
                    ArrayList<BasePacket> arrayListFindPacketData = DataHandlerOld.this.findPacketData(device, receivedDataInfo.getData());
                    if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
                        int size2 = arrayListFindPacketData.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            BasePacket basePacket = arrayListFindPacketData.get(i12);
                            i12++;
                            BasePacket basePacket2 = basePacket;
                            if (basePacket2 != null) {
                                if (basePacket2.getType() == i10) {
                                    m62922a(device, ParseHelper.convert2Command(device, basePacket2));
                                } else {
                                    SendDataInfo sendDataInfoM62919a = m62919a(device, basePacket2);
                                    if (sendDataInfoM62919a == null) {
                                        JL_Log.m62994w("jl_rcsp", "checkResponseListModify", "No cached command found.");
                                    } else {
                                        this.f65519f.remove(sendDataInfoM62919a);
                                        CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(device, basePacket2);
                                        if (commandBaseConvert2Command == null) {
                                            DataHandlerOld.this.m62909a(sendDataInfoM62919a, new BaseError(12289));
                                        } else {
                                            m62922a(device, commandBaseConvert2Command);
                                            DataHandlerOld.this.m62910a(sendDataInfoM62919a, commandBaseConvert2Command);
                                        }
                                        CommandHelper.getInstance().removeCommandBase(sendDataInfoM62919a.getDevice(), basePacket2);
                                    }
                                }
                                i10 = i10;
                            } else {
                                i10 = i10;
                            }
                            i10 = i10;
                        }
                    }
                    i10 = i10;
                }
            }
            if (!this.f65519f.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(this.f65519f);
                int size3 = arrayList2.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj2 = arrayList2.get(i13);
                    i13++;
                    SendDataInfo sendDataInfo = (SendDataInfo) obj2;
                    if (sendDataInfo.isSend()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - sendDataInfo.getSendTime();
                        if (sendDataInfo.getTimeoutMs() < 500) {
                            sendDataInfo.setTimeoutMs(500);
                        }
                        if (jCurrentTimeMillis >= sendDataInfo.getTimeoutMs()) {
                            if (sendDataInfo.getReSendCount() > 3) {
                                JL_Log.m62987e("jl_rcsp", "checkResponseListModify", "Command timeout --> " + sendDataInfo);
                                m62923a(sendDataInfo);
                                this.f65519f.remove(sendDataInfo);
                            } else {
                                sendDataInfo.setReSendCount(sendDataInfo.getReSendCount() + 1);
                                sendDataInfo.setSend(false);
                            }
                        }
                    }
                }
            }
            JL_Log.m62984d("jl_rcsp", "checkResponseListModify", "end --> size = " + this.f65516c.size());
        }

        /* JADX INFO: renamed from: b */
        public final void m62926b(DataInfo dataInfo) {
            if (dataInfo != null) {
                if (dataInfo.getType() == 1) {
                    this.f65516c.add((ReceivedDataInfo) dataInfo);
                    m62932f();
                    return;
                }
                SendDataInfo sendDataInfo = (SendDataInfo) dataInfo;
                if (sendDataInfo.getBasePacket() != null) {
                    if (sendDataInfo.getBasePacket().getHasResponse() == 1) {
                        if (this.f65519f.size() < 30) {
                            this.f65519f.add(sendDataInfo);
                            return;
                        } else {
                            JL_Log.m62990i("jl_rcsp", "handlerQueue", "haveResponseDataList is busy. ");
                            DataHandlerOld.this.m62909a(sendDataInfo, new BaseError(12291));
                            return;
                        }
                    }
                    if (this.f65518e.size() < 60) {
                        this.f65518e.add(sendDataInfo);
                    } else {
                        JL_Log.m62990i("jl_rcsp", "handlerQueue", "noResponseDataList is busy. ");
                        DataHandlerOld.this.m62909a(sendDataInfo, new BaseError(12291));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m62929c(SendDataInfo sendDataInfo) {
            if (sendDataInfo == null) {
                return;
            }
            byte[] sendData = sendDataInfo.getSendData();
            if (sendData == null || sendData.length == 0) {
                JL_Log.m62990i("jl_rcsp", "sendData", "pack data error.");
                m62927b(sendDataInfo);
                return;
            }
            BluetoothDevice device = sendDataInfo.getDevice();
            int iM62905c = DataHandlerOld.m62905c(device);
            if (sendData.length > iM62905c) {
                JL_Log.m62987e("jl_rcsp", "sendData", "The length of the sent data exceeds the limit[" + iM62905c + "].");
                m62927b(sendDataInfo);
                return;
            }
            boolean zSendDataToDevice = false;
            for (int i10 = 0; i10 < 3 && !(zSendDataToDevice = DataHandlerOld.this.f65507a.sendDataToDevice(device, sendData)); i10++) {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            JL_Log.m62984d("jl_rcsp", "sendData", RcspUtil.formatString("result : %s, data : [%s]", Boolean.valueOf(zSendDataToDevice), CHexConver.byte2HexStr(sendData)));
            if (!zSendDataToDevice) {
                m62927b(sendDataInfo);
                return;
            }
            JL_Log.m62984d("jl_rcsp", "TX", "device : " + device + ", " + sendDataInfo.getCommand());
            if (sendDataInfo.getBasePacket().getHasResponse() == 1) {
                sendDataInfo.setSend(true);
                sendDataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                DataHandlerOld.this.m62910a(sendDataInfo, sendDataInfo.getCommand());
                this.f65518e.remove(sendDataInfo);
            }
        }

        /* JADX INFO: renamed from: d */
        public final SendDataInfo m62930d() {
            int i10 = 0;
            if (!this.f65518e.isEmpty()) {
                while (i10 < this.f65518e.size()) {
                    SendDataInfo sendDataInfo = this.f65518e.get(i10);
                    if (!sendDataInfo.isSend()) {
                        return sendDataInfo;
                    }
                    i10++;
                }
                return null;
            }
            if (this.f65519f.isEmpty()) {
                return null;
            }
            while (i10 < this.f65519f.size()) {
                SendDataInfo sendDataInfo2 = this.f65519f.get(i10);
                if (!sendDataInfo2.isSend()) {
                    return sendDataInfo2;
                }
                i10++;
            }
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final void m62931e() {
            TimerThread timerThread = this.f65520g;
            if (timerThread == null || !timerThread.f65524b) {
                return;
            }
            JL_Log.m62990i("jl_rcsp", "stopTimer", "");
            this.f65520g.m62935a();
        }

        /* JADX INFO: renamed from: f */
        public final void m62932f() {
            if (this.f65515b) {
                synchronized (this.f65517d) {
                    this.f65517d.notify();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f65517d) {
                while (this.f65514a) {
                    if (this.f65517d.isEmpty()) {
                        this.f65515b = true;
                        m62928c();
                        try {
                            this.f65517d.wait();
                        } catch (InterruptedException e10) {
                            e10.printStackTrace();
                        }
                    } else {
                        this.f65515b = false;
                        m62926b(this.f65517d.poll());
                        m62928c();
                    }
                }
            }
            this.f65518e.clear();
            this.f65519f.clear();
            this.f65517d.clear();
            this.f65514a = false;
            m62931e();
            DataHandlerOld.this.f65511e = null;
            JL_Log.m62987e("jl_rcsp", "DataHandlerThread", "exit");
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f65514a = true;
            super.start();
            JL_Log.m62990i("jl_rcsp", "DataHandlerThread", "start");
        }

        public void stopThread() {
            JL_Log.m62994w("jl_rcsp", "DataHandlerThread", "stopThread");
            this.f65514a = false;
            m62932f();
        }

        public void tryToAddRecvData(ReceivedDataInfo receivedDataInfo) {
            JL_Log.m62984d("jl_rcsp", "tryToAddRecvData", m62924a(receivedDataInfo) + ", isWaiting : " + this.f65515b);
        }

        public void tryToAddSendData(SendDataInfo sendDataInfo) {
            JL_Log.m62984d("jl_rcsp", "tryToAddSendData", m62924a((DataInfo) sendDataInfo) + ", isWaiting : " + this.f65515b);
        }

        /* JADX INFO: renamed from: b */
        public final void m62927b(SendDataInfo sendDataInfo) {
            BasePacket basePacket = sendDataInfo.getBasePacket();
            if (basePacket == null) {
                return;
            }
            if (basePacket.getHasResponse() == 1) {
                this.f65519f.remove(sendDataInfo);
            } else {
                this.f65518e.remove(sendDataInfo);
            }
            DataHandlerOld.this.m62909a(sendDataInfo, new BaseError(12288).setOpCode(basePacket.getOpCode()).setSn(sendDataInfo.getSn()));
        }

        /* JADX INFO: renamed from: b */
        public final ArrayList<SendDataInfo> m62925b() {
            if (this.f65519f.isEmpty()) {
                return null;
            }
            ArrayList<SendDataInfo> arrayList = new ArrayList<>();
            for (SendDataInfo sendDataInfo : this.f65519f) {
                if (sendDataInfo.isSend()) {
                    arrayList.add(sendDataInfo);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: c */
        public final void m62928c() {
            m62920a();
            SendDataInfo sendDataInfoM62930d = m62930d();
            if (sendDataInfoM62930d == null) {
                if (this.f65519f.isEmpty() && this.f65518e.isEmpty()) {
                    m62931e();
                    return;
                } else {
                    m62921a(500);
                    return;
                }
            }
            m62929c(sendDataInfoM62930d);
        }

        /* JADX INFO: renamed from: a */
        public final void m62921a(int i10) {
            TimerThread timerThread = this.f65520g;
            if (timerThread != null) {
                if (timerThread.f65524b) {
                    return;
                }
                this.f65520g.f65524b = true;
            } else {
                TimerThread timerThread2 = DataHandlerOld.this.new TimerThread(i10, new ThreadStateListener() { // from class: com.jieli.jl_rcsp.tool.datahandles.DataHandlerOld.DataHandlerThread.1
                    @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                    public void onFinish(long j10) {
                        if (DataHandlerThread.this.f65520g == null || DataHandlerThread.this.f65520g.getId() != j10) {
                            return;
                        }
                        DataHandlerThread.this.f65520g = null;
                    }

                    @Override // com.jieli.jl_rcsp.interfaces.listener.ThreadStateListener
                    public void onStart(long j10) {
                    }
                });
                this.f65520g = timerThread2;
                timerThread2.start();
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m62924a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f65517d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                m62932f();
            }
            return zOffer;
        }

        /* JADX INFO: renamed from: a */
        public final SendDataInfo m62919a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
            if (basePacket == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(this.f65519f);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                SendDataInfo sendDataInfo = (SendDataInfo) obj;
                BasePacket basePacket2 = sendDataInfo.getBasePacket();
                if (basePacket2 != null && basePacket.getOpCode() == basePacket2.getOpCode() && basePacket.getOpCodeSn() == basePacket2.getOpCodeSn() && RcspUtil.deviceEquals(bluetoothDevice, sendDataInfo.getDevice())) {
                    return sendDataInfo;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final void m62923a(SendDataInfo sendDataInfo) {
            CommandHelper.getInstance().removeCommandBase(sendDataInfo.getDevice(), sendDataInfo.getBasePacket());
            BaseError baseError = new BaseError(12290);
            if (sendDataInfo.getBasePacket() != null) {
                baseError.setOpCode(sendDataInfo.getBasePacket().getOpCode());
            }
            DataHandlerOld.this.m62909a(sendDataInfo, baseError);
        }

        /* JADX INFO: renamed from: a */
        public final void m62922a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            if (bluetoothDevice == null || commandBase == null) {
                return;
            }
            JL_Log.m62984d("jl_rcsp", "RX", "device : " + bluetoothDevice + ", " + commandBase);
            if (DataHandlerOld.this.f65508b != null) {
                DataHandlerOld.this.f65508b.onReceivedCommand(bluetoothDevice, commandBase);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62911a(byte[] bArr, int i10, int i11) {
        if (bArr == null || bArr.length <= 0 || i10 < 0 || i11 <= 0 || i10 + i11 > bArr.length) {
            return;
        }
        this.f65512f = new byte[i11];
        System.arraycopy(bArr, i10, this.f65512f, 0, i11);
        this.f65513g = i11;
    }

    /* JADX INFO: renamed from: a */
    public final long m62907a() {
        return Calendar.getInstance().getTimeInMillis();
    }

    /* JADX INFO: renamed from: a */
    public final void m62909a(final SendDataInfo sendDataInfo, final BaseError baseError) {
        if (sendDataInfo == null || baseError == null) {
            return;
        }
        final BluetoothDevice device = sendDataInfo.getDevice();
        baseError.setOpCode(sendDataInfo.getOpCode()).setSn(sendDataInfo.getSn());
        this.f65509c.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f65548a.m62908a(sendDataInfo, device, baseError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62908a(SendDataInfo sendDataInfo, BluetoothDevice bluetoothDevice, BaseError baseError) {
        RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        if (rcspCmdCallback != null) {
            rcspCmdCallback.onErrCode(bluetoothDevice, baseError);
        }
        OnRcspHandlerListener onRcspHandlerListener = this.f65508b;
        if (onRcspHandlerListener != null) {
            onRcspHandlerListener.onError(bluetoothDevice, baseError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62910a(final SendDataInfo sendDataInfo, final CommandBase commandBase) {
        final RcspCommandCallback rcspCmdCallback;
        if (sendDataInfo == null || commandBase == null || (rcspCmdCallback = sendDataInfo.getRcspCmdCallback()) == null) {
            return;
        }
        this.f65509c.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.a
            @Override // java.lang.Runnable
            public final void run() {
                rcspCmdCallback.onCommandResponse(sendDataInfo.getDevice(), commandBase);
            }
        });
    }
}
