package com.jieli.jl_rcsp.impl;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_rcsp.constant.RcspErrorCode;
import com.jieli.jl_rcsp.constant.StateCode;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.alarm.IRTCOp;
import com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.model.LtvBean;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.AlarmExpandCmd;
import com.jieli.jl_rcsp.model.device.AlarmBean;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.AuditionParam;
import com.jieli.jl_rcsp.model.device.DefaultAlarmBell;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.tool.BooleanRcspActionCallback;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.DataUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RTCOpImpl extends BasicFunction implements IRTCOp {
    public static final int WAY_NOTIFY = 1;
    public static final int WAY_REPLY = 0;

    /* JADX INFO: renamed from: e */
    public static final String f64967e = "RTCOpImpl";

    /* JADX INFO: renamed from: f */
    public static final int f64968f = 6000;

    /* JADX INFO: renamed from: g */
    public static final int f64969g = 41216;

    /* JADX INFO: renamed from: a */
    public final DataTransferOpImpl f64970a;

    /* JADX INFO: renamed from: b */
    public OnOperationCallback<Boolean> f64971b;

    /* JADX INFO: renamed from: c */
    public final Handler f64972c;

    /* JADX INFO: renamed from: d */
    public final OnDataTransferListener f64973d;

    public static class BigRTCData {

        /* JADX INFO: renamed from: a */
        public int f64976a;

        /* JADX INFO: renamed from: b */
        public int f64977b;

        /* JADX INFO: renamed from: c */
        public byte[] f64978c;

        public BigRTCData(byte[] bArr) {
            m62503a(bArr);
        }

        /* JADX INFO: renamed from: a */
        public void m62503a(byte[] bArr) {
            int iByteToInt = CHexConver.byteToInt(bArr[0]);
            this.f64976a = iByteToInt;
            if (iByteToInt == 0) {
                this.f64977b = CHexConver.byteToInt(bArr[1]);
                int iMin = Math.min(CHexConver.bytesToInt(bArr, 2, 2), bArr.length - 4);
                byte[] bArr2 = new byte[iMin];
                this.f64978c = bArr2;
                System.arraycopy(bArr, 4, bArr2, 0, iMin);
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("BigRTCData{version=");
            sb2.append(this.f64976a);
            sb2.append(", way=");
            sb2.append(this.f64977b);
            sb2.append(", len=");
            byte[] bArr = this.f64978c;
            sb2.append(bArr == null ? 0 : bArr.length);
            sb2.append(", payload=");
            sb2.append(CHexConver.byte2HexStr(this.f64978c));
            sb2.append('}');
            return sb2.toString();
        }
    }

    public class ReadAlarmRcspCallback implements RcspCommandCallback<CommandBase> {

        /* JADX INFO: renamed from: a */
        public final OnOperationCallback<Boolean> f64979a;

        public ReadAlarmRcspCallback(OnOperationCallback<Boolean> onOperationCallback) {
            this.f64979a = onOperationCallback;
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
            int status = commandBase.getStatus();
            if (status == 0) {
                OnOperationCallback<Boolean> onOperationCallback = this.f64979a;
                if (onOperationCallback != null) {
                    onOperationCallback.onSuccess(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (status != 8) {
                if (status == 2) {
                    onErrCode(bluetoothDevice, new BaseError(4353).setOpCode(commandBase.getId()).setSn(commandBase.getOpCodeSn()));
                    return;
                } else {
                    onErrCode(bluetoothDevice, RcspErrorCode.buildJsonError(commandBase.getId(), commandBase.getOpCodeSn(), 12292, status, StateCode.printResponseStatus(status)));
                    return;
                }
            }
            JL_Log.m62994w(RTCOpImpl.f64967e, "STATUS_RESPONSE_DATA_OVER_LIMIT", "start .... MSG_WAIT_ALARM_DATA >> ");
            RTCOpImpl.this.f64971b = this.f64979a;
            RTCOpImpl.this.f64972c.removeMessages(RTCOpImpl.f64969g);
            RTCOpImpl.this.f64972c.sendEmptyMessageDelayed(RTCOpImpl.f64969g, 6000L);
        }

        @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
        public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            OnOperationCallback<Boolean> onOperationCallback = this.f64979a;
            if (onOperationCallback != null) {
                onOperationCallback.onFailed(baseError);
            }
        }
    }

    public RTCOpImpl(RcspOpImpl rcspOpImpl) throws RuntimeException {
        super(rcspOpImpl);
        this.f64972c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.jieli.jl_rcsp.impl.k
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f65057a.m62497a(message);
            }
        });
        OnDataTransferListener onDataTransferListener = new OnDataTransferListener() { // from class: com.jieli.jl_rcsp.impl.RTCOpImpl.2
            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
            }

            @Override // com.jieli.jl_rcsp.interfaces.data.OnDataTransferListener
            public void onReceiveData(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
                if (i10 == 2) {
                    BigRTCData bigRTCData = new BigRTCData(bArr);
                    if (RTCOpImpl.this.m62502b() && bigRTCData.f64977b == 0) {
                        if (RTCOpImpl.this.f64971b != null) {
                            RTCOpImpl.this.f64971b.onSuccess(Boolean.TRUE);
                            RTCOpImpl.this.f64971b = null;
                        }
                        RTCOpImpl.this.f64972c.removeMessages(RTCOpImpl.f64969g);
                    }
                }
            }
        };
        this.f64973d = onDataTransferListener;
        DataTransferOpImpl dataTransferOpImplInstance = DataTransferOpImpl.instance(rcspOpImpl);
        this.f64970a = dataTransferOpImplInstance;
        dataTransferOpImplInstance.addListener(onDataTransferListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static void m62496a(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager, byte[] bArr) {
        BluetoothDevice connectedDevice;
        DeviceInfo deviceInfo;
        AlarmBean alarmBean;
        List<AlarmBean> alarmBeans;
        Iterator<LtvBean> it;
        int i10;
        String str;
        String str2;
        int i11;
        byte b10;
        byte b11;
        int iBytesToInt;
        List<LtvBean> lTVData2 = DataUtil.parseLTVData2(bArr);
        if (lTVData2.isEmpty() || (deviceInfo = rcspOpImpl.getDeviceInfo((connectedDevice = rcspOpImpl.getConnectedDevice()))) == null) {
            return;
        }
        int iM62493a = m62493a(lTVData2);
        Iterator<LtvBean> it2 = lTVData2.iterator();
        while (it2.hasNext()) {
            LtvBean next = it2.next();
            byte[] data = next.getData();
            int type = next.getType();
            int i12 = 5;
            int i13 = 1;
            boolean z10 = false;
            if (type == 1) {
                int iByteToInt = CHexConver.byteToInt(data[0]);
                ArrayList arrayList = new ArrayList();
                if (iByteToInt > 0) {
                    int i14 = 1;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= iByteToInt || data.length - i14 <= i12) {
                            i10 = iM62493a;
                            break;
                        }
                        byte b12 = data[i14];
                        int i16 = i14 + 2;
                        boolean z11 = CHexConver.byteToInt(data[i14 + 1]) == i13 ? i13 : z10;
                        byte b13 = data[i16];
                        byte b14 = data[i14 + 3];
                        byte b15 = data[i14 + 4];
                        int i17 = i14 + 6;
                        int iByteToInt2 = CHexConver.byteToInt(data[i14 + 5]);
                        i10 = iM62493a;
                        if (iByteToInt2 > data.length - i17) {
                            break;
                        }
                        if (iByteToInt2 > 0) {
                            try {
                                str = new String(data, i17, iByteToInt2);
                                i17 += iByteToInt2;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                        int alarmVersion = i10 == 0 ? deviceInfo.getAlarmVersion() : i10;
                        int length = data.length - i17;
                        int i18 = iByteToInt;
                        if (alarmVersion != 1 || length <= 6) {
                            str2 = "";
                            i11 = i17;
                            b10 = 0;
                            b11 = 0;
                            iBytesToInt = 0;
                            data = data;
                        } else {
                            byte b16 = data[i17];
                            int i19 = i17 + 2;
                            b10 = data[i17 + 1];
                            int i20 = i17;
                            byte[] bArr2 = new byte[4];
                            System.arraycopy(data, i19, bArr2, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr2);
                            int i21 = i20 + 7;
                            int i22 = data[i20 + 6] & 255;
                            if (i22 <= data.length - i21) {
                                try {
                                    str2 = new String(data, i21, i22);
                                    i11 = i21 + i22;
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                    str2 = "";
                                    i11 = i21;
                                }
                            } else {
                                str2 = "";
                                i11 = i21;
                            }
                            b11 = b16;
                        }
                        AlarmBean open = new AlarmBean().setVersion(alarmVersion).setIndex(b12).setRepeatMode(b13).setName(str).setDevIndex(b10).setHour(b14).setMin(b15).setBellCluster(iBytesToInt).setBellName(str2).setBellType(b11).setOpen(z11);
                        JL_Log.m62984d(f64967e, "parseRTCDataVersion0", open.toString());
                        arrayList.add(open);
                        i15++;
                        iM62493a = alarmVersion;
                        i14 = i11;
                        data = data;
                        it2 = it2;
                        iByteToInt = i18;
                        i12 = 5;
                        i13 = 1;
                        z10 = false;
                    }
                    it = it2;
                    iM62493a = i10;
                } else {
                    it = it2;
                }
                AlarmListInfo alarmListInfo = new AlarmListInfo(arrayList);
                alarmListInfo.setVersion(iM62493a);
                deviceInfo.setAlarmListInfo(alarmListInfo);
                if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmListChange(connectedDevice, alarmListInfo);
                }
                it2 = it;
            } else if (type == 2 || type == 3) {
                int iByteToInt3 = CHexConver.byteToInt(data[0]);
                if (deviceInfo.getAlarmListInfo() != null && (alarmBeans = deviceInfo.getAlarmListInfo().getAlarmBeans()) != null && !alarmBeans.isEmpty()) {
                    Iterator<AlarmBean> it3 = alarmBeans.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            alarmBean = null;
                            break;
                        }
                        AlarmBean next2 = it3.next();
                        if (iByteToInt3 == next2.getIndex()) {
                            alarmBean = next2.copy();
                            break;
                        }
                    }
                } else {
                    alarmBean = null;
                    break;
                }
                if (alarmBean == null) {
                    alarmBean = new AlarmBean();
                    alarmBean.setIndex((byte) iByteToInt3);
                    alarmBean.setName("Alarm");
                    Calendar calendar = Calendar.getInstance();
                    alarmBean.setHour((byte) calendar.get(11));
                    alarmBean.setMin((byte) calendar.get(12));
                }
                if (next.getType() == 3) {
                    if (rcspEventListenerManager != null) {
                        rcspEventListenerManager.onAlarmStop(connectedDevice, alarmBean);
                    }
                } else if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmNotify(connectedDevice, alarmBean);
                }
            } else if (type == 4) {
                deviceInfo.setAlarmVersion(iM62493a);
                if (deviceInfo.getAlarmListInfo() == null) {
                    deviceInfo.setAlarmListInfo(new AlarmListInfo(iM62493a, new ArrayList()));
                } else {
                    deviceInfo.getAlarmListInfo().setVersion(iM62493a);
                }
            } else if (type == 5) {
                int i23 = data[0] & 15;
                ArrayList arrayList2 = new ArrayList();
                while (i13 < data.length && arrayList2.size() < i23) {
                    int i24 = i13 + 1;
                    byte b17 = data[i13];
                    int i25 = i13 + 2;
                    int i26 = data[i24];
                    byte[] bArr3 = new byte[i26];
                    System.arraycopy(data, i25, bArr3, 0, i26);
                    i13 = i25 + i26;
                    arrayList2.add(new DefaultAlarmBell(b17, new String(bArr3), false));
                }
                deviceInfo.setAlarmDefaultBells(arrayList2);
                if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onAlarmDefaultBellListChange(connectedDevice, arrayList2);
                }
            } else if (type == 7) {
                deviceInfo.setAlarmExpandFlag(data[0]);
            }
        }
    }

    public static void parseRTCBigData(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager, byte[] bArr) {
        if (rcspOpImpl == null) {
            return;
        }
        BigRTCData bigRTCData = new BigRTCData(bArr);
        if (bigRTCData.f64976a == 0) {
            m62496a(rcspOpImpl, rcspEventListenerManager, bigRTCData.f64978c);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void addOrModifyAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnOperationCallback<Boolean> onOperationCallback) {
        if (alarmBean != null) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetAlarmCmd(AlarmBean.toAttrbean(alarmBean, false)), new BooleanRcspActionCallback("addOrModifyAlarm", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmBean is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void auditionAlarmBell(BluetoothDevice bluetoothDevice, AuditionParam auditionParam, OnOperationCallback<Boolean> onOperationCallback) {
        if (auditionParam != null) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildAuditionAlarmBellCmd(auditionParam.getType(), auditionParam.getDev(), auditionParam.getCluster()), new BooleanRcspActionCallback("auditionAlarmBell", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmExpandCmd.BellArg is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m62502b() {
        return this.f64972c.hasMessages(f64969g);
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void deleteAlarm(BluetoothDevice bluetoothDevice, AlarmBean alarmBean, OnOperationCallback<Boolean> onOperationCallback) {
        if (alarmBean != null) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildDelAlarmCmd(AlarmBean.toAttrbean(alarmBean, true)), new BooleanRcspActionCallback("deleteAlarm", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmBean is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public void destroy() {
        super.destroy();
        this.f64972c.removeCallbacksAndMessages(null);
        this.f64970a.removeListener(this.f64973d);
    }

    public BluetoothDevice getConnectedDevice() {
        return this.mRcspOp.getConnectedDevice();
    }

    @Override // com.jieli.jl_rcsp.impl.BasicFunction
    public /* bridge */ /* synthetic */ RcspOpImpl getRcspOp() {
        return super.getRcspOp();
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmBellArgs(BluetoothDevice bluetoothDevice, byte b10, OnOperationCallback<List<AlarmExpandCmd.BellArg>> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildReadBellArgsCmd(b10), new CustomRcspActionCallback("readAlarmBellArgs", onOperationCallback, new IHandleResult<List<AlarmExpandCmd.BellArg>, AlarmExpandCmd>() { // from class: com.jieli.jl_rcsp.impl.RTCOpImpl.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public List<AlarmExpandCmd.BellArg> handleResult(BluetoothDevice bluetoothDevice2, AlarmExpandCmd alarmExpandCmd) {
                AlarmExpandCmd.Response response = (AlarmExpandCmd.Response) alarmExpandCmd.getResponse();
                if (response != null && (response instanceof AlarmExpandCmd.ReadRtcBellArgsResponse)) {
                    return ((AlarmExpandCmd.ReadRtcBellArgsResponse) response).getBellArg();
                }
                return null;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, AlarmExpandCmd alarmExpandCmd) {
                return 0;
            }
        }));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmDefaultBellList(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (!m62502b()) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetDefaultAlarmBellsCmd(), new ReadAlarmRcspCallback(onOperationCallback));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4352, "Reading alarm data is in progress."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void readAlarmList(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        if (!m62502b()) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildGetAlarmCmd(), new ReadAlarmRcspCallback(onOperationCallback));
        } else if (onOperationCallback != null) {
            onOperationCallback.onFailed(new BaseError(4352, "Reading alarm data is in progress."));
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void setAlarmBellArg(BluetoothDevice bluetoothDevice, AlarmExpandCmd.BellArg bellArg, OnOperationCallback<Boolean> onOperationCallback) {
        if (bellArg != null) {
            this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSetBellArgsCmd(bellArg), new BooleanRcspActionCallback("setAlarmBellArg", onOperationCallback));
            return;
        }
        BaseError baseError = new BaseError(4097, "AlarmExpandCmd.BellArg is null.");
        if (onOperationCallback != null) {
            onOperationCallback.onFailed(baseError);
        }
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void stopAlarmBell(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildStopAlarmCmd(), new BooleanRcspActionCallback("stopAlarmBell", onOperationCallback));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void stopPlayAlarmBell(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildStopAuditionAlarmBellCmd(), new BooleanRcspActionCallback("stopPlayAlarmBell", onOperationCallback));
    }

    @Override // com.jieli.jl_rcsp.interfaces.alarm.IRTCOp
    public void syncTime(BluetoothDevice bluetoothDevice, OnOperationCallback<Boolean> onOperationCallback) {
        this.mRcspOp.sendRcspCommand(bluetoothDevice, CommandBuilder.buildSyncTimeCmd(Calendar.getInstance()), new BooleanRcspActionCallback("syncTime", onOperationCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean m62497a(Message message) {
        if (message.what != 41216) {
            return true;
        }
        JL_Log.m62994w(f64967e, "MSG_WAIT_ALARM_DATA", "");
        OnOperationCallback<Boolean> onOperationCallback = this.f64971b;
        if (onOperationCallback == null) {
            return true;
        }
        onOperationCallback.onFailed(new BaseError(12290, "The device replies to the alarm clock data timeout."));
        this.f64971b = null;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static int m62493a(List<LtvBean> list) {
        for (LtvBean ltvBean : list) {
            if (ltvBean.getType() == 4) {
                return ltvBean.getData()[0] & 7;
            }
        }
        return 0;
    }
}
