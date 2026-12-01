package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.command.watch.ReceiveHealthDataCmd;
import com.jieli.jl_rcsp.model.command.watch.RequestHealthDataCmd;
import com.jieli.jl_rcsp.model.command.watch.SensorLogCmd;
import com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.health.AirPressure;
import com.jieli.jl_rcsp.model.device.health.Altitude;
import com.jieli.jl_rcsp.model.device.health.ExerciseRecoveryTime;
import com.jieli.jl_rcsp.model.device.health.HealthData;
import com.jieli.jl_rcsp.model.device.health.HeartRate;
import com.jieli.jl_rcsp.model.device.health.MaxOxygenUptake;
import com.jieli.jl_rcsp.model.device.health.OxygenSaturation;
import com.jieli.jl_rcsp.model.device.health.PressureDetection;
import com.jieli.jl_rcsp.model.device.health.SportsInfo;
import com.jieli.jl_rcsp.model.device.health.SportsSteps;
import com.jieli.jl_rcsp.model.device.health.TrainingLoad;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class HealthDataParseHelper {

    /* JADX INFO: renamed from: d */
    public static final String f65287d = "HealthDataParseHelper";

    /* JADX INFO: renamed from: a */
    public final RcspEventListenerManager f65288a;

    /* JADX INFO: renamed from: b */
    public final RcspOpImpl f65289b;

    /* JADX INFO: renamed from: c */
    public RecombineHealthDataBuffer f65290c;

    public static class RecombineHealthDataBuffer {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<ReceiveHealthDataCmd.Param>> f65291a;

        public RecombineHealthDataBuffer() {
            this.f65291a = new HashMap();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public byte[] pushAndReturnResult(String str, ReceiveHealthDataCmd receiveHealthDataCmd) {
            ReceiveHealthDataCmd.Param param = (ReceiveHealthDataCmd.Param) receiveHealthDataCmd.getParam();
            List<ReceiveHealthDataCmd.Param> arrayList = this.f65291a.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f65291a.put(str, arrayList);
            } else if (param.packageId == 0) {
                arrayList.clear();
            }
            arrayList.add(param);
            int i10 = param.packageId + 1;
            byte b10 = param.packageCount;
            if (i10 != b10) {
                return null;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(b10 * 512);
            byte b11 = -1;
            for (ReceiveHealthDataCmd.Param param2 : arrayList) {
                byteBufferAllocate.put(param2.data);
                byte b12 = param2.packageId;
                if (b12 != b11 + 1) {
                    arrayList.clear();
                    JL_Log.m62994w(RecombineHealthDataBuffer.class.getSimpleName(), "pushAndReturnResult", "数据异常:packageId不连续");
                    return null;
                }
                b11 = b12;
            }
            byte[] bArr = new byte[byteBufferAllocate.position()];
            byteBufferAllocate.flip();
            byteBufferAllocate.get(bArr);
            arrayList.clear();
            return bArr;
        }
    }

    public HealthDataParseHelper(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager) {
        this.f65288a = rcspEventListenerManager;
        this.f65289b = rcspOpImpl;
    }

    /* JADX INFO: renamed from: a */
    public final void m62723a(BluetoothDevice bluetoothDevice, SportsInfoStatusSyncCmd sportsInfoStatusSyncCmd) {
        boolean z10;
        DeviceInfo deviceInfo = this.f65289b.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        SportsInfoStatusSyncCmd.Param param = sportsInfoStatusSyncCmd.getParam();
        SportsInfo sportsInfo = deviceInfo.getSportsInfo();
        if (sportsInfo == null) {
            sportsInfo = new SportsInfo();
            deviceInfo.setSportsInfo(sportsInfo);
        }
        byte op2 = param.getOp();
        if (op2 == 0) {
            SportsInfoStatusSyncCmd.ReadSportsInfoResponse readSportsInfoResponse = (SportsInfoStatusSyncCmd.ReadSportsInfoResponse) sportsInfoStatusSyncCmd.getResponse();
            if (readSportsInfoResponse == null) {
                return;
            }
            sportsInfo.setId(readSportsInfoResponse.f65103id).setMode(readSportsInfoResponse.type).setState(readSportsInfoResponse.status).setNeedAppGPS(readSportsInfoResponse.hasGps).setHeartRateMode(readSportsInfoResponse.heartRateMode).setReadRealTimeDataInterval(readSportsInfoResponse.readReadDataInterval);
            RcspEventListenerManager rcspEventListenerManager = this.f65288a;
            if (rcspEventListenerManager != null) {
                rcspEventListenerManager.onSportInfoChange(bluetoothDevice, sportsInfo);
                return;
            }
            return;
        }
        if (op2 == 1) {
            SportsInfoStatusSyncCmd.StartSportsParam startSportsParam = (SportsInfoStatusSyncCmd.StartSportsParam) sportsInfoStatusSyncCmd.getParam();
            if (startSportsParam == null) {
                return;
            }
            sportsInfo.setMode(startSportsParam.type).setState(1);
            RcspEventListenerManager rcspEventListenerManager2 = this.f65288a;
            if (rcspEventListenerManager2 != null) {
                rcspEventListenerManager2.onSportsState(bluetoothDevice, sportsInfo.getState());
                return;
            }
            return;
        }
        if (op2 == 2) {
            SportsInfoStatusSyncCmd.AppStopSportsResponse appStopSportsResponse = (SportsInfoStatusSyncCmd.AppStopSportsResponse) sportsInfoStatusSyncCmd.getResponse();
            if (appStopSportsResponse == null) {
                return;
            }
            z10 = sportsInfo.getState() != 0;
            sportsInfo.setState(0).setEndTime(appStopSportsResponse.stopTime).setRecoveryTime(appStopSportsResponse.restoreTime).setRecordFileId(appStopSportsResponse.fileId).setRecordFileSize(appStopSportsResponse.fileSize).setExerciseIntensityState(m62724a(appStopSportsResponse.strengthIntervalTimer));
            RcspEventListenerManager rcspEventListenerManager3 = this.f65288a;
            if (rcspEventListenerManager3 != null) {
                if (z10) {
                    rcspEventListenerManager3.onSportsState(bluetoothDevice, sportsInfo.getState());
                }
                this.f65288a.onSportInfoChange(bluetoothDevice, sportsInfo);
                return;
            }
            return;
        }
        if (op2 == 3) {
            SportsInfoStatusSyncCmd.FirmwareStopSportsParam firmwareStopSportsParam = (SportsInfoStatusSyncCmd.FirmwareStopSportsParam) sportsInfoStatusSyncCmd.getParam();
            if (firmwareStopSportsParam == null) {
                return;
            }
            z10 = sportsInfo.getState() != 0;
            sportsInfo.setState(0).setEndTime(firmwareStopSportsParam.stopTime).setRecoveryTime(firmwareStopSportsParam.restoreTime).setRecordFileId(firmwareStopSportsParam.fileId).setRecordFileSize(firmwareStopSportsParam.fileSize).setExerciseIntensityState(m62724a(firmwareStopSportsParam.strengthIntervalTimer));
            RcspEventListenerManager rcspEventListenerManager4 = this.f65288a;
            if (rcspEventListenerManager4 != null) {
                if (z10) {
                    rcspEventListenerManager4.onSportsState(bluetoothDevice, sportsInfo.getState());
                }
                this.f65288a.onSportInfoChange(bluetoothDevice, sportsInfo);
                return;
            }
            return;
        }
        if (op2 == 4) {
            z10 = sportsInfo.getState() != 2;
            sportsInfo.setState(2);
            RcspEventListenerManager rcspEventListenerManager5 = this.f65288a;
            if (rcspEventListenerManager5 == null || !z10) {
                return;
            }
            rcspEventListenerManager5.onSportsState(bluetoothDevice, sportsInfo.getState());
            return;
        }
        if (op2 != 5) {
            return;
        }
        z10 = sportsInfo.getState() != 3;
        sportsInfo.setState(3);
        RcspEventListenerManager rcspEventListenerManager6 = this.f65288a;
        if (rcspEventListenerManager6 == null || !z10) {
            return;
        }
        rcspEventListenerManager6.onSportsState(bluetoothDevice, sportsInfo.getState());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void receiveCmdFromDevice(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        byte b10;
        if (commandBase == null || commandBase.getStatus() != 0) {
            return;
        }
        int id2 = commandBase.getId();
        if (id2 == 160) {
            RequestHealthDataCmd requestHealthDataCmd = (RequestHealthDataCmd) commandBase;
            RequestHealthDataCmd.Response response = requestHealthDataCmd.getResponse();
            RequestHealthDataCmd.Param param = requestHealthDataCmd.getParam();
            b10 = param != null ? param.version : (byte) 0;
            if (response == null || response.ret != 0 || response.flag == 0) {
                return;
            }
            m62722a(bluetoothDevice, b10, response.data);
            return;
        }
        if (id2 == 166) {
            m62723a(bluetoothDevice, (SportsInfoStatusSyncCmd) commandBase);
            return;
        }
        if (id2 != 162) {
            if (id2 != 163) {
                return;
            }
            SensorLogCmd sensorLogCmd = (SensorLogCmd) commandBase;
            this.f65288a.onSensorLogDataChange(bluetoothDevice, ((SensorLogCmd.Param) sensorLogCmd.getParam()).type, ((SensorLogCmd.Param) sensorLogCmd.getParam()).data);
            return;
        }
        ReceiveHealthDataCmd receiveHealthDataCmd = (ReceiveHealthDataCmd) commandBase;
        ReceiveHealthDataCmd.Param param2 = (ReceiveHealthDataCmd.Param) receiveHealthDataCmd.getParam();
        b10 = param2 != null ? param2.version : (byte) 0;
        if (this.f65290c == null) {
            this.f65290c = new RecombineHealthDataBuffer();
        }
        byte[] bArrPushAndReturnResult = this.f65290c.pushAndReturnResult(bluetoothDevice.getAddress(), receiveHealthDataCmd);
        if (bArrPushAndReturnResult == null || bArrPushAndReturnResult.length == 0) {
            return;
        }
        m62722a(bluetoothDevice, b10, bArrPushAndReturnResult);
    }

    /* JADX INFO: renamed from: a */
    public final HealthData m62721a(int i10, int i11, byte b10, byte[] bArr) {
        switch (i11) {
            case 0:
                return new HeartRate(i10, b10, bArr);
            case 1:
                return new AirPressure(i10, b10, bArr);
            case 2:
                return new Altitude(i10, b10, bArr);
            case 3:
                return new SportsSteps(i10, b10, bArr);
            case 4:
                return new PressureDetection(i10, b10, bArr);
            case 5:
                return new OxygenSaturation(i10, b10, bArr);
            case 6:
                return new TrainingLoad(i10, b10, bArr);
            case 7:
                return new MaxOxygenUptake(i10, b10, bArr);
            case 8:
                return new ExerciseRecoveryTime(i10, b10, bArr);
            default:
                return new HealthData(i11, b10, bArr, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62722a(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        if (i10 != 0) {
            JL_Log.m62994w(f65287d, "handleHealthData", "no implement parse version = " + i10 + " health data");
            return;
        }
        int i11 = 0;
        while (true) {
            int i12 = i11 + 4;
            if (i12 > bArr.length) {
                return;
            }
            int iBytesToInt = CHexConver.bytesToInt(bArr[i11], bArr[i11 + 1]);
            byte b10 = bArr[i11 + 2];
            byte b11 = bArr[i11 + 3];
            int i13 = iBytesToInt - 2;
            if (i13 <= 0) {
                JL_Log.m62994w(f65287d, "handleHealthData", "missing health sensor data.");
                i11 = i12;
            } else {
                int i14 = i12 + i13;
                if (i14 > bArr.length) {
                    JL_Log.m62994w(f65287d, "handleHealthData", "health sensor data length error.");
                    return;
                }
                byte[] bArr2 = new byte[i13];
                System.arraycopy(bArr, i12, bArr2, 0, i13);
                RcspEventListenerManager rcspEventListenerManager = this.f65288a;
                if (rcspEventListenerManager != null) {
                    rcspEventListenerManager.onHealthDataChange(bluetoothDevice, m62721a(i10, b10, b11, bArr2));
                }
                i11 = i14;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int[] m62724a(byte[] bArr) {
        if (bArr == null || bArr.length < 20) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            int i11 = i10 + 4;
            if (i11 > bArr.length) {
                break;
            }
            arrayList.add(Integer.valueOf(CHexConver.bytesToInt(bArr, i10, 4)));
            i10 = i11;
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i12 = 0; i12 < size; i12++) {
            iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
        }
        return iArr;
    }
}
