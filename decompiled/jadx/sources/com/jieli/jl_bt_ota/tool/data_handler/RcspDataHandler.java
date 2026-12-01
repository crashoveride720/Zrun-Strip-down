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
import com.jieli.jl_bt_ota.model.data.ReceivedDataInfo;
import com.jieli.jl_bt_ota.model.data.SendDataInfo;
import com.jieli.jl_bt_ota.tool.ParseHelper;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class RcspDataHandler implements IDataHandler {

    /* JADX INFO: renamed from: a */
    private final String f64734a;

    /* JADX INFO: renamed from: b */
    private final IBtProxy f64735b;

    /* JADX INFO: renamed from: c */
    private final OnDataHandlerListener f64736c;

    /* JADX INFO: renamed from: d */
    private final CommandCache f64737d;

    /* JADX INFO: renamed from: e */
    private final RcspParser f64738e;

    /* JADX INFO: renamed from: f */
    private final CopyOnWriteArrayList<SendDataInfo<?>> f64739f;

    /* JADX INFO: renamed from: g */
    private final HandlerThread f64740g;

    /* JADX INFO: renamed from: h */
    private final Handler f64741h;

    /* JADX INFO: renamed from: i */
    private final Handler f64742i;

    /* JADX INFO: renamed from: j */
    private CommandBase f64743j;

    public class TimeOutCheck implements Runnable {

        /* JADX INFO: renamed from: a */
        private final SendDataInfo<?> f64744a;

        public TimeOutCheck(SendDataInfo<?> sendDataInfo) {
            this.f64744a = sendDataInfo;
            sendDataInfo.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            int opCode = this.f64744a.getOpCode();
            int sn2 = this.f64744a.getSn();
            int reSendMax = this.f64744a.getReSendMax();
            int reSendCount = this.f64744a.getReSendCount();
            JL_Log.m62342w(RcspDataHandler.this.f64734a, "COMMAND TIMEOUT", CommonUtil.formatString("Waiting for reply command timeout. opCode : %s, sn : %s, reSendMax : %d,  reSendCount : %d.", CommonUtil.formatInt(opCode), CommonUtil.formatInt(sn2), Integer.valueOf(reSendMax), Integer.valueOf(reSendCount)));
            if (reSendCount < reSendMax) {
                this.f64744a.setReSendCount(reSendCount + 1);
                RcspDataHandler.this.addSendData(this.f64744a);
            } else {
                RcspDataHandler.this.f64739f.remove(this.f64744a);
                RcspDataHandler.this.m62287a(this.f64744a.getDevice(), opCode, sn2);
                RcspDataHandler.this.m62293a(this.f64744a, OTAError.buildError(ErrorCode.SUB_ERR_SEND_TIMEOUT).setOpCode(opCode));
            }
        }
    }

    public RcspDataHandler(IBtProxy iBtProxy, OnDataHandlerListener onDataHandlerListener) {
        String simpleName = RcspDataHandler.class.getSimpleName();
        this.f64734a = simpleName;
        this.f64739f = new CopyOnWriteArrayList<>();
        HandlerThread handlerThread = new HandlerThread("RcspDataHandler");
        this.f64740g = handlerThread;
        this.f64742i = new Handler(Looper.getMainLooper());
        this.f64735b = (IBtProxy) CommonUtil.checkNotNull(iBtProxy, "IBtProxy can not be null.");
        this.f64736c = onDataHandlerListener;
        this.f64737d = new CommandCache();
        this.f64738e = new RcspParser();
        handlerThread.start();
        this.f64741h = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.jieli.jl_bt_ota.tool.data_handler.f
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return RcspDataHandler.m62297a(message);
            }
        });
        JL_Log.m62338i(simpleName, "init", "" + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62291a(ReceivedDataInfo receivedDataInfo) {
        BluetoothDevice device = receivedDataInfo.getDevice();
        byte[] data = receivedDataInfo.getData();
        ArrayList<BasePacket> arrayListFindPacketData = this.f64738e.findPacketData(receivedDataInfo.getDeviceSendMtu(), data);
        if (arrayListFindPacketData == null || arrayListFindPacketData.isEmpty()) {
            JL_Log.m62342w(this.f64734a, "addRecvData", "Not found Command. data : " + CHexConver.byte2HexStr(data));
            return;
        }
        int size = arrayListFindPacketData.size();
        int i10 = 0;
        while (i10 < size) {
            BasePacket basePacket = arrayListFindPacketData.get(i10);
            i10++;
            BasePacket basePacket2 = basePacket;
            if (basePacket2.getType() == 1) {
                m62288a(device, ParseHelper.convert2Command(basePacket2, null));
            } else {
                SendDataInfo<?> sendDataInfoM62285a = m62285a(device, basePacket2);
                if (sendDataInfoM62285a == null) {
                    JL_Log.m62342w(this.f64734a, "addRecvData", "Not found cache send data. " + basePacket2);
                } else {
                    CommandBase<?, ?> commandBaseConvert2Command = ParseHelper.convert2Command(basePacket2, m62298b(device, basePacket2));
                    if (commandBaseConvert2Command == null) {
                        m62293a(sendDataInfoM62285a, OTAError.buildError(12293).setOpCode(basePacket2.getOpCode()));
                    } else {
                        m62288a(device, commandBaseConvert2Command);
                        sendDataInfoM62285a.setCommand(commandBaseConvert2Command);
                        m62292a(sendDataInfoM62285a);
                    }
                    this.f64739f.remove(sendDataInfoM62285a);
                    this.f64741h.removeMessages(m62304d(sendDataInfoM62285a));
                    m62287a(device, basePacket2.getOpCode(), basePacket2.getOpCodeSn());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m62301b(SendDataInfo sendDataInfo) {
        if (!m62303c(sendDataInfo)) {
            m62293a((SendDataInfo<?>) sendDataInfo, OTAError.buildError(12290));
            return;
        }
        BluetoothDevice device = sendDataInfo.getDevice();
        JL_Log.m62334d(this.f64734a, "TX", "device : " + device + ", " + sendDataInfo.getCommand());
        sendDataInfo.setSendTime(m62284a());
        if (sendDataInfo.getBasePacket().getHasResponse() != 1) {
            sendDataInfo.getCommand().setStatus(0);
            m62292a(sendDataInfo);
            return;
        }
        this.f64737d.putCommandBase(device, sendDataInfo.getCommand());
        if (!this.f64739f.contains(sendDataInfo)) {
            this.f64739f.add(sendDataInfo);
        }
        int iM62304d = m62304d((SendDataInfo<?>) sendDataInfo);
        this.f64741h.removeMessages(iM62304d);
        Handler handler = this.f64741h;
        handler.sendMessageDelayed(handler.obtainMessage(iM62304d, new TimeOutCheck(sendDataInfo)), sendDataInfo.getTimeoutMs());
    }

    /* JADX INFO: renamed from: c */
    private boolean m62303c(SendDataInfo<?> sendDataInfo) {
        byte[] sendData = sendDataInfo.getSendData();
        if (sendData == null || sendData.length == 0) {
            JL_Log.m62338i(this.f64734a, "sendData", "Failed to pack data.");
            return false;
        }
        int deviceReceiveMtu = sendDataInfo.getDeviceReceiveMtu();
        if (sendData.length > deviceReceiveMtu) {
            JL_Log.m62336e(this.f64734a, "sendData", CommonUtil.formatString("Data size(%d) exceeds communication mtu(%d).", Integer.valueOf(sendData.length), Integer.valueOf(deviceReceiveMtu)));
            return false;
        }
        boolean zWriteData = false;
        for (int i10 = 0; i10 < 3 && !(zWriteData = this.f64735b.writeData(sendDataInfo.getDevice(), sendData)); i10++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
        JL_Log.m62338i(this.f64734a, "sendData", "" + zWriteData);
        return zWriteData;
    }

    /* JADX INFO: renamed from: d */
    private int m62304d(SendDataInfo<?> sendDataInfo) {
        if (sendDataInfo == null) {
            return Integer.MAX_VALUE;
        }
        return sendDataInfo.getOpCode() | (sendDataInfo.getSn() << 16);
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void addRecvData(final ReceivedDataInfo receivedDataInfo) {
        this.f64741h.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f64762a.m62291a(receivedDataInfo);
            }
        });
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void addSendData(final SendDataInfo<?> sendDataInfo) {
        this.f64741h.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f64768a.m62301b(sendDataInfo);
            }
        });
    }

    @Override // com.jieli.jl_bt_ota.tool.data_handler.IDataHandler
    public void release() {
        this.f64743j = null;
        this.f64741h.removeCallbacksAndMessages(null);
        this.f64742i.removeCallbacksAndMessages(null);
        this.f64737d.release();
        this.f64738e.release();
        this.f64739f.clear();
        if (!this.f64740g.isInterrupted()) {
            this.f64740g.quitSafely();
        }
        JL_Log.m62338i(this.f64734a, "release", "" + this);
    }

    /* JADX INFO: renamed from: b */
    private CommandBase<?, ?> m62298b(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        return this.f64737d.getCommand(bluetoothDevice, basePacket.getOpCode(), basePacket.getOpCodeSn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m62297a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private long m62284a() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62287a(BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.f64737d.removeCommandBase(bluetoothDevice, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    private SendDataInfo<?> m62285a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (!this.f64739f.isEmpty() && basePacket != null) {
            for (SendDataInfo<?> sendDataInfo : this.f64739f) {
                CommandBase command = sendDataInfo.getCommand();
                if (command != null && command.getId() == basePacket.getOpCode() && command.getOpCodeSn() == basePacket.getOpCodeSn() && BluetoothUtil.deviceEquals(bluetoothDevice, sendDataInfo.getDevice())) {
                    return sendDataInfo;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m62296a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f64742i.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m62293a(final SendDataInfo<?> sendDataInfo, final BaseError baseError) {
        if (sendDataInfo == null) {
            return;
        }
        if (baseError == null) {
            JL_Log.m62334d(this.f64734a, "callError", "error is null");
            return;
        }
        baseError.setOpCode(sendDataInfo.getOpCode()).setCmdSn(sendDataInfo.getSn());
        final CommandCallback<C> callback = sendDataInfo.getCallback();
        JL_Log.m62342w(this.f64734a, "callError", "device : " + sendDataInfo.getDevice() + ", " + baseError);
        m62296a(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f64764a.m62289a(callback, baseError, sendDataInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62289a(CommandCallback commandCallback, BaseError baseError, SendDataInfo sendDataInfo) {
        if (commandCallback != null) {
            commandCallback.onErrCode(baseError);
        }
        OnDataHandlerListener onDataHandlerListener = this.f64736c;
        if (onDataHandlerListener != null) {
            onDataHandlerListener.onRCSPError(sendDataInfo.getDevice(), baseError);
        }
    }

    /* JADX INFO: renamed from: a */
    private <C extends CommandBase<? extends BaseParameter, ? extends CommonResponse>> void m62292a(final SendDataInfo<C> sendDataInfo) {
        final CommandCallback<C> callback;
        if (sendDataInfo == null || (callback = sendDataInfo.getCallback()) == null) {
            return;
        }
        m62296a(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.data_handler.g
            @Override // java.lang.Runnable
            public final void run() {
                RcspDataHandler.m62290a(callback, sendDataInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m62290a(CommandCallback commandCallback, SendDataInfo sendDataInfo) {
        commandCallback.onCommandResponse(sendDataInfo.getCommand());
    }

    /* JADX INFO: renamed from: a */
    private void m62288a(BluetoothDevice bluetoothDevice, CommandBase<?, ?> commandBase) {
        if (commandBase == null) {
            return;
        }
        JL_Log.m62334d(this.f64734a, "RX", "device : " + bluetoothDevice + ", " + commandBase);
        if (!commandBase.isResponseCmd()) {
            if (commandBase.equals(this.f64743j)) {
                JL_Log.m62342w(this.f64734a, "RX", "Same as the previous command, skip this commands. opCode : " + CommonUtil.formatInt(commandBase.getId()) + ", sn : " + CommonUtil.formatInt(commandBase.getOpCodeSn()));
                return;
            }
            this.f64743j = commandBase;
        }
        OnDataHandlerListener onDataHandlerListener = this.f64736c;
        if (onDataHandlerListener != null) {
            onDataHandlerListener.onReceivedCmd(bluetoothDevice, commandBase);
        }
    }
}
