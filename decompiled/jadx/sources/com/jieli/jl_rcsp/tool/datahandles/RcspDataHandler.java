package com.jieli.jl_rcsp.tool.datahandles;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.baidu.p057b.C3582i;
import com.jieli.jl_rcsp.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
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
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class RcspDataHandler implements DataHandler {

    /* JADX INFO: renamed from: a */
    public final String f65533a = RcspDataHandler.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final IBluetoothProxy f65534b;

    /* JADX INFO: renamed from: c */
    public final OnRcspHandlerListener f65535c;

    /* JADX INFO: renamed from: d */
    public final DeviceStatusManager f65536d;

    /* JADX INFO: renamed from: e */
    public final BasePacketParse f65537e;

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArrayList<SendDataInfo> f65538f;

    /* JADX INFO: renamed from: g */
    public final HandlerThread f65539g;

    /* JADX INFO: renamed from: h */
    public final Handler f65540h;

    /* JADX INFO: renamed from: i */
    public final Handler f65541i;

    /* JADX INFO: renamed from: j */
    public CommandBase f65542j;

    public class TimeOutCheck implements Runnable {

        /* JADX INFO: renamed from: a */
        public final SendDataInfo f65543a;

        public TimeOutCheck(SendDataInfo sendDataInfo) {
            this.f65543a = sendDataInfo;
            sendDataInfo.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePacket basePacket;
            SendDataInfo sendDataInfo = this.f65543a;
            if (sendDataInfo == null || (basePacket = sendDataInfo.getBasePacket()) == null) {
                return;
            }
            BluetoothDevice device = this.f65543a.getDevice();
            int opCode = basePacket.getOpCode();
            int opCodeSn = basePacket.getOpCodeSn();
            int reSendCount = this.f65543a.getReSendCount();
            JL_Log.m62994w(RcspDataHandler.this.f65533a, "TimeOutCheck", RcspUtil.formatString("Waiting for reply command timeout.\ndevice : %s, op : %s, sn : %s, reSendCount : %d.", device, RcspUtil.formatInt(opCode), RcspUtil.formatInt(opCodeSn), Integer.valueOf(reSendCount)));
            if (reSendCount < 3) {
                this.f65543a.setReSendCount(reSendCount + 1);
                RcspDataHandler.this.addSendData(this.f65543a);
            } else {
                RcspDataHandler.this.f65538f.remove(this.f65543a);
                CommandHelper.getInstance().removeCommandBase(device, basePacket);
                RcspDataHandler.this.m62953a(this.f65543a, new BaseError(12290));
            }
        }
    }

    public RcspDataHandler(IBluetoothProxy iBluetoothProxy, OnRcspHandlerListener onRcspHandlerListener) throws NullPointerException {
        HandlerThread handlerThread = new HandlerThread("DataHandlerModify");
        this.f65539g = handlerThread;
        if (iBluetoothProxy == null) {
            C3582i.m15514a("IBluetoothProxy can not be null.");
            throw null;
        }
        this.f65534b = iBluetoothProxy;
        this.f65535c = onRcspHandlerListener;
        this.f65536d = DeviceStatusManager.getInstance();
        this.f65537e = new BasePacketParse();
        this.f65538f = new CopyOnWriteArrayList<>();
        this.f65541i = new Handler(Looper.getMainLooper());
        handlerThread.start();
        this.f65540h = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.tool.datahandles.c
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return RcspDataHandler.m62945a(message);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62950a(ReceivedDataInfo receivedDataInfo) {
        BluetoothDevice device = receivedDataInfo.getDevice();
        ArrayList<BasePacket> arrayListFindPacketData = this.f65537e.findPacketData(m62940a(device), receivedDataInfo.getData());
        if (arrayListFindPacketData == null || arrayListFindPacketData.isEmpty()) {
            JL_Log.m62994w(this.f65533a, "addRecvData", "Not found command.");
            return;
        }
        int size = arrayListFindPacketData.size();
        int i10 = 0;
        while (i10 < size) {
            BasePacket basePacket = arrayListFindPacketData.get(i10);
            i10++;
            BasePacket basePacket2 = basePacket;
            if (basePacket2.getType() == 1) {
                m62949a(device, ParseHelper.convert2Command(device, basePacket2));
            } else {
                SendDataInfo sendDataInfoM62948a = m62948a(device, basePacket2);
                if (sendDataInfoM62948a == null) {
                    JL_Log.m62994w(this.f65533a, "addRecvData", "No cached command found. " + basePacket2);
                } else {
                    CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(device, basePacket2);
                    if (commandBaseConvert2Command == null) {
                        m62953a(sendDataInfoM62948a, new BaseError(12289));
                    } else {
                        m62949a(device, commandBaseConvert2Command);
                        m62943a(sendDataInfoM62948a, commandBaseConvert2Command);
                    }
                    this.f65538f.remove(sendDataInfoM62948a);
                    this.f65540h.removeMessages(m62957c(sendDataInfoM62948a));
                    CommandHelper.getInstance().removeCommandBase(sendDataInfoM62948a.getDevice(), basePacket2);
                }
            }
        }
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addRecvData(final ReceivedDataInfo receivedDataInfo) {
        this.f65540h.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f65552a.m62950a(receivedDataInfo);
            }
        });
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void addSendData(final SendDataInfo sendDataInfo) {
        JL_Log.m62984d(this.f65533a, "addSendData", RcspUtil.formatString("SendDataInfo ---> device : %s, op : %s, sn : %s.", sendDataInfo.getDevice(), RcspUtil.formatInt(sendDataInfo.getOpCode()), RcspUtil.formatInt(sendDataInfo.getSn())));
        this.f65540h.post(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f65561a.m62951a(sendDataInfo);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final boolean m62956b(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return false;
        }
        byte[] sendData = sendDataInfo.getSendData();
        if (sendData == null || sendData.length == 0) {
            JL_Log.m62990i(this.f65533a, "sendData", "Packing data failed.");
            return false;
        }
        int iM62955b = m62955b(sendDataInfo.getDevice());
        if (sendData.length > iM62955b) {
            JL_Log.m62987e(this.f65533a, "sendData", "The length of the sent data exceeds the limit[" + iM62955b + "].");
            return false;
        }
        boolean zSendDataToDevice = false;
        for (int i10 = 0; i10 < 3 && !(zSendDataToDevice = this.f65534b.sendDataToDevice(sendDataInfo.getDevice(), sendData)); i10++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        JL_Log.m62984d(this.f65533a, "sendData", RcspUtil.formatString("result : %s, data : [%s]", Boolean.valueOf(zSendDataToDevice), CHexConver.byte2HexStr(sendData)));
        return zSendDataToDevice;
    }

    /* JADX INFO: renamed from: c */
    public final int m62957c(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return Integer.MAX_VALUE;
        }
        return sendDataInfo.getOpCode() | (sendDataInfo.getSn() << 16);
    }

    @Override // com.jieli.jl_rcsp.tool.datahandles.DataHandler
    public void release() {
        JL_Log.m62990i(this.f65533a, "release", "=====>>>");
        this.f65542j = null;
        this.f65541i.removeCallbacksAndMessages(null);
        this.f65540h.removeCallbacksAndMessages(null);
        this.f65537e.release();
        CommandHelper.getInstance().release();
        if (!this.f65538f.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f65538f);
            this.f65538f.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                SendDataInfo sendDataInfo = (SendDataInfo) obj;
                RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
                if (rcspCmdCallback != null) {
                    rcspCmdCallback.onErrCode(sendDataInfo.getDevice(), new BaseError(8192));
                }
            }
        }
        this.f65539g.quitSafely();
    }

    /* JADX INFO: renamed from: b */
    public final int m62955b(BluetoothDevice bluetoothDevice) {
        return this.f65536d.getMaxReceiveMtu(bluetoothDevice);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62945a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62951a(SendDataInfo sendDataInfo) {
        if (!m62956b(sendDataInfo)) {
            m62953a(sendDataInfo, new BaseError(12288));
            return;
        }
        BluetoothDevice device = sendDataInfo.getDevice();
        JL_Log.m62984d(this.f65533a, "TX", "device : " + device + ", " + sendDataInfo.getCommand());
        sendDataInfo.setSendTime(m62947a());
        if (sendDataInfo.getBasePacket().getHasResponse() == 1) {
            if (!this.f65538f.contains(sendDataInfo)) {
                this.f65538f.add(sendDataInfo);
            }
            int iM62957c = m62957c(sendDataInfo);
            this.f65540h.removeMessages(iM62957c);
            Handler handler = this.f65540h;
            handler.sendMessageDelayed(handler.obtainMessage(iM62957c, new TimeOutCheck(sendDataInfo)), sendDataInfo.getTimeoutMs());
            return;
        }
        m62943a(sendDataInfo, sendDataInfo.getCommand());
    }

    /* JADX INFO: renamed from: a */
    public final long m62947a() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    private int m62940a(BluetoothDevice bluetoothDevice) {
        return this.f65536d.getMaxCommunicationMtu(bluetoothDevice);
    }

    /* JADX INFO: renamed from: a */
    public final SendDataInfo m62948a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket != null && !this.f65538f.isEmpty()) {
            for (SendDataInfo sendDataInfo : this.f65538f) {
                if (sendDataInfo.getOpCode() == basePacket.getOpCode() && sendDataInfo.getSn() == basePacket.getOpCodeSn() && RcspUtil.deviceEquals(sendDataInfo.getDevice(), bluetoothDevice)) {
                    return sendDataInfo;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m62954a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            runnable.run();
        } else {
            this.f65541i.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62949a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null) {
            return;
        }
        JL_Log.m62984d(this.f65533a, "RX", "device : " + bluetoothDevice + ", " + commandBase);
        if (!commandBase.isResponseCmd()) {
            if (commandBase.equals(this.f65542j)) {
                JL_Log.m62994w(this.f65533a, "RX", "Same as the previous command, skip this commands. opCode : " + RcspUtil.formatInt(commandBase.getId()) + ", sn : " + RcspUtil.formatInt(commandBase.getOpCodeSn()));
                return;
            }
            this.f65542j = commandBase;
        }
        OnRcspHandlerListener onRcspHandlerListener = this.f65535c;
        if (onRcspHandlerListener != null) {
            onRcspHandlerListener.onReceivedCommand(bluetoothDevice, commandBase);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62953a(final SendDataInfo sendDataInfo, final BaseError baseError) {
        if (sendDataInfo == null || baseError == null) {
            return;
        }
        final BluetoothDevice device = sendDataInfo.getDevice();
        baseError.setOpCode(sendDataInfo.getOpCode()).setSn(sendDataInfo.getSn());
        JL_Log.m62994w(this.f65533a, "callError", "device : " + device + ", " + baseError);
        m62954a(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f65554a.m62952a(sendDataInfo, device, baseError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62952a(SendDataInfo sendDataInfo, BluetoothDevice bluetoothDevice, BaseError baseError) {
        RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        if (rcspCmdCallback != null) {
            rcspCmdCallback.onErrCode(bluetoothDevice, baseError);
        }
        OnRcspHandlerListener onRcspHandlerListener = this.f65535c;
        if (onRcspHandlerListener != null) {
            onRcspHandlerListener.onError(bluetoothDevice, baseError);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62943a(final SendDataInfo sendDataInfo, final CommandBase commandBase) {
        final RcspCommandCallback rcspCmdCallback;
        if (sendDataInfo == null || commandBase == null || (rcspCmdCallback = sendDataInfo.getRcspCmdCallback()) == null) {
            return;
        }
        m62954a(new Runnable() { // from class: com.jieli.jl_rcsp.tool.datahandles.f
            @Override // java.lang.Runnable
            public final void run() {
                rcspCmdCallback.onCommandResponse(sendDataInfo.getDevice(), commandBase);
            }
        });
    }
}
