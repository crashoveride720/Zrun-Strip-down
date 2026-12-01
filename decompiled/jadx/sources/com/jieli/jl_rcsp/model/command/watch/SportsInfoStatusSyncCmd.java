package com.jieli.jl_rcsp.model.command.watch;

import bi.C1606a;
import com.baidu.p057b.p065d.C3573d;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class SportsInfoStatusSyncCmd extends CommandBase<Param, Response> {
    public static final byte OP_APP_STOP_SPORTS = 2;
    public static final byte OP_FIRMWARE_STOP_SPORTS = 3;
    public static final byte OP_PAUSE_SPORTS = 4;
    public static final byte OP_READ_REAL_DATA = 6;
    public static final byte OP_READ_SPORTS_INFO = 0;
    public static final byte OP_RESUME_SPORTS = 5;
    public static final byte OP_SET_REAL_DATA_READ_INTERVAL = 7;
    public static final byte OP_START_SPORTS = 1;
    public static final byte SPORTS_STATUS_RUNNING = 1;
    public static final byte SPORTS_STATUS_STOP = 0;
    public static final byte SPORTS_TYPE_INDOOR = 2;
    public static final byte SPORTS_TYPE_OUTDOOR = 1;

    public SportsInfoStatusSyncCmd(int i10, Param param) {
        super(Command.CMD_SPORTS_INFO_STATUS_SYNC, SportsInfoStatusSyncCmd.class.getSimpleName(), i10);
        setParam(param);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getFormatValue(float f10) {
        try {
            return Float.parseFloat(RcspUtil.formatString("%.2f", Float.valueOf(f10)));
        } catch (Exception e10) {
            e10.printStackTrace();
            return f10;
        }
    }

    public static class ReadSportsInfoParam extends Param {
        public ReadSportsInfoParam() {
            super((byte) 0, new byte[0]);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 0;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "ReadSportsInfoParam{}";
        }

        public ReadSportsInfoParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class AppStopSportsParam extends Param {
        public AppStopSportsParam() {
            super((byte) 2, new byte[0]);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 2;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "AppStopSportsParam{}";
        }

        public AppStopSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class PauseSportsParam extends Param {
        public PauseSportsParam() {
            super((byte) 4, new byte[0]);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 4;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "PauseSportsParam{}";
        }

        public PauseSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class ReadRealDataParam extends Param {
        public ReadRealDataParam() {
            super((byte) 6, new byte[0]);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 6;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "ReadRealDataParam{}";
        }

        public ReadRealDataParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class ResumeSportsParam extends Param {
        public ResumeSportsParam() {
            super((byte) 5, new byte[0]);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 5;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "ResumeSportsParam{}";
        }

        public ResumeSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class SetReadRealDataIntervalParam extends Param {
        public short interval;

        public SetReadRealDataIntervalParam(short s10) {
            super((byte) 7, CHexConver.shortToBigBytes(s10));
            this.interval = s10;
        }

        public short getInterval() {
            return this.interval;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 7;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i10 = super.parse(bArr);
            if (i10 > 0 && (data = getData()) != null && data.length != 0) {
                if (data.length < 2) {
                    return -1;
                }
                this.interval = CHexConver.bytesToShort(data, 0);
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "SetReadRealDataIntervalParam{interval=" + ((int) this.interval) + '}';
        }

        public SetReadRealDataIntervalParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class StartSportsParam extends Param {
        public byte type;

        public StartSportsParam(byte b10) {
            super((byte) 1, new byte[]{b10});
            this.type = b10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 1;
        }

        public byte getType() {
            return this.type;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i10 = super.parse(bArr);
            if (i10 > 0 && (data = getData()) != null && data.length != 0) {
                this.type = data[0];
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "StartSportsParam{type=" + ((int) this.type) + '}';
        }

        public StartSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public SportsInfoStatusSyncCmd(Param param) {
        this(2, param);
    }

    public static class AppStopSportsResponse extends Response {
        public short fileId;
        public int fileSize;
        public int restoreTime;
        public int stopTime;
        public byte[] strengthIntervalTimer;

        public AppStopSportsResponse(int i10, int i11, short s10, int i12, byte[] bArr) {
            super(2, convertResponseData(i10, i11, s10, i12, bArr));
            this.stopTime = i10;
            this.restoreTime = i11;
            this.fileId = s10;
            this.fileSize = i12;
            this.strengthIntervalTimer = bArr;
        }

        private static byte[] convertResponseData(int i10, int i11, short s10, int i12, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i11));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s10));
                byteArrayOutputStream.write(CHexConver.int2byte2(i12));
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 2;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.strengthIntervalTimer = new byte[0];
            int i10 = super.parse(bArr);
            if (i10 <= 0) {
                return 0;
            }
            byte[] responseData = getResponseData();
            if (responseData != null && responseData.length != 0) {
                if (responseData.length < 12) {
                    return -1;
                }
                this.stopTime = CHexConver.bytesToInt(responseData, 0, 4);
                this.restoreTime = CHexConver.bytesToInt(responseData, 4, 4);
                this.fileId = CHexConver.bytesToShort(responseData, 8);
                this.fileSize = CHexConver.bytesToInt(responseData, 10, 2);
                if (12 < responseData.length) {
                    int length = responseData.length - 12;
                    byte[] bArr2 = new byte[length];
                    this.strengthIntervalTimer = bArr2;
                    System.arraycopy(responseData, 12, bArr2, 0, length);
                }
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "AppStopExerciseResponse{stopTime=" + this.stopTime + ", restoreTime=" + this.restoreTime + ", strengthIntervalTimer=" + CHexConver.byte2HexStr(this.strengthIntervalTimer) + '}';
        }

        public AppStopSportsResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class FirmwareStopSportsParam extends Param {
        public short fileId;
        public int fileSize;
        public int restoreTime;
        public int stopTime;
        public byte[] strengthIntervalTimer;

        public FirmwareStopSportsParam(int i10, int i11, short s10, int i12, byte[] bArr) {
            super((byte) 3, convertData(i10, i11, s10, i12, bArr));
            this.stopTime = i10;
            this.restoreTime = i11;
            this.fileId = s10;
            this.fileSize = i12;
            this.strengthIntervalTimer = bArr;
        }

        private static byte[] convertData(int i10, int i11, short s10, int i12, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i11));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s10));
                byteArrayOutputStream.write(CHexConver.int2byte2(i12));
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public short getFileId() {
            return this.fileId;
        }

        public int getFileSize() {
            return this.fileSize;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 3;
        }

        public int getRestoreTime() {
            return this.restoreTime;
        }

        public int getStopTime() {
            return this.stopTime;
        }

        public byte[] getStrengthIntervalTimer() {
            return this.strengthIntervalTimer;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            this.strengthIntervalTimer = new byte[0];
            int i10 = super.parse(bArr);
            if (i10 > 0 && (data = getData()) != null && data.length != 0) {
                if (data.length < 12) {
                    return -1;
                }
                this.stopTime = CHexConver.bytesToInt(data, 0, 4);
                this.restoreTime = CHexConver.bytesToInt(data, 4, 4);
                this.fileId = CHexConver.bytesToShort(data, 8);
                this.fileSize = CHexConver.bytesToInt(data, 10, 2);
                if (12 < data.length) {
                    int length = data.length - 12;
                    byte[] bArr2 = new byte[length];
                    this.strengthIntervalTimer = bArr2;
                    System.arraycopy(data, 12, bArr2, 0, length);
                }
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "FirmwareStopSportsParam{stopTime=" + this.stopTime + ", restoreTime=" + this.restoreTime + ", fileId=" + ((int) this.fileId) + ", fileSize=" + this.fileSize + ", strengthIntervalTimer=" + CHexConver.byte2HexStr(this.strengthIntervalTimer) + '}';
        }

        public FirmwareStopSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class ReadSportsInfoResponse extends Response {
        public boolean hasGps;
        public byte heartRateMode;

        /* JADX INFO: renamed from: id */
        public int f65103id;
        public int readReadDataInterval;
        public byte status;
        public byte type;

        public ReadSportsInfoResponse(byte b10, byte b11, int i10, boolean z10, byte b12, int i11) {
            super(0, convertResponseData(b10, b11, i10, z10, b12, i11));
            this.type = b10;
            this.status = b11;
            this.f65103id = i10;
            this.hasGps = z10;
            this.heartRateMode = b12;
            this.readReadDataInterval = i11;
        }

        private static byte[] convertResponseData(byte b10, byte b11, int i10, boolean z10, byte b12, int i11) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(b10);
                byteArrayOutputStream.write(b11);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(z10 ? 1 : 0);
                byteArrayOutputStream.write(b12);
                byteArrayOutputStream.write(CHexConver.int2byte2(i11));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 0;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] responseData;
            int i10 = super.parse(bArr);
            if (i10 > 0 && (responseData = getResponseData()) != null && responseData.length != 0) {
                if (responseData.length < 10) {
                    return -1;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.type = byteBufferWrap.get();
                this.status = byteBufferWrap.get();
                this.f65103id = byteBufferWrap.getInt();
                this.hasGps = byteBufferWrap.get() == 1;
                this.heartRateMode = byteBufferWrap.get();
                this.readReadDataInterval = byteBufferWrap.getShort();
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "ReadExerciseInfoResponse{mode=" + ((int) this.type) + ", status=" + ((int) this.status) + ", id=" + this.f65103id + ", hasGps=" + this.hasGps + ", heartRateMode=" + ((int) this.heartRateMode) + '}';
        }

        public ReadSportsInfoResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class ReadRealDataResponse extends Response {
        public float distance;
        public int duration;
        public int exerciseStatus;
        public int heartRate;
        public int kcal;
        public float pace;
        public float speed;
        public int step;
        public int stepFreq;
        public int stride;
        public byte version;

        public ReadRealDataResponse(byte b10, int i10, float f10, int i11, float f11, int i12, int i13, int i14, int i15, int i16) {
            super(6, convertResponseData(b10, i10, f10, i11, f11, i12, i13, i14, i15, i16));
            this.version = b10;
            this.step = i10;
            this.distance = f10;
            this.duration = i11;
            this.speed = f11;
            this.pace = f11 != LlmConfig.TEMPERATURE_MIN ? SportsInfoStatusSyncCmd.getFormatValue((1.0f / f11) * 3600.0f) : LlmConfig.TEMPERATURE_MIN;
            this.kcal = i12;
            this.stepFreq = i13;
            this.stride = i14;
            this.exerciseStatus = i15;
            this.heartRate = i16;
        }

        private static byte[] convertResponseData(byte b10, int i10, float f10, int i11, float f11, int i12, int i13, int i14, int i15, int i16) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(b10);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.int2byte2((int) f10));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i11));
                byteArrayOutputStream.write(CHexConver.int2byte2((int) f11));
                byteArrayOutputStream.write(CHexConver.int2byte2(i12));
                byteArrayOutputStream.write(CHexConver.int2byte2(i13));
                byteArrayOutputStream.write(CHexConver.int2byte2(i14));
                byteArrayOutputStream.write(i15);
                byteArrayOutputStream.write(i16);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 6;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i10 = super.parse(bArr);
            if (i10 <= 0) {
                return 0;
            }
            byte[] responseData = getResponseData();
            if (responseData != null && responseData.length != 0) {
                if (responseData.length < 21) {
                    return -1;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.version = byteBufferWrap.get();
                this.step = byteBufferWrap.getInt();
                this.distance = SportsInfoStatusSyncCmd.getFormatValue(byteBufferWrap.getShort() * 0.01f);
                this.duration = byteBufferWrap.getInt();
                float formatValue = SportsInfoStatusSyncCmd.getFormatValue(byteBufferWrap.getShort() * 0.01f);
                this.speed = formatValue;
                float formatValue2 = LlmConfig.TEMPERATURE_MIN;
                if (formatValue != LlmConfig.TEMPERATURE_MIN) {
                    formatValue2 = SportsInfoStatusSyncCmd.getFormatValue((1.0f / formatValue) * 3600.0f);
                }
                this.pace = formatValue2;
                this.kcal = byteBufferWrap.getShort();
                this.stepFreq = byteBufferWrap.getShort();
                this.stride = byteBufferWrap.getShort();
                this.exerciseStatus = CHexConver.byteToInt(byteBufferWrap.get());
                this.heartRate = CHexConver.byteToInt(byteBufferWrap.get());
            }
            return i10;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "UpdateRealDataParam{version=" + ((int) this.version) + ", step=" + this.step + ", distance=" + this.distance + ", duration=" + this.duration + ", speed=" + this.speed + ", pace=" + this.pace + ", kcal=" + this.kcal + ", stepFreq=" + this.stepFreq + ", stride=" + this.stride + ", exerciseStatus=" + this.exerciseStatus + ", heartRate=" + this.heartRate + '}';
        }

        public ReadRealDataResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    public static class Response extends CommonResponse implements IDataOp {

        /* JADX INFO: renamed from: op */
        public int f65104op;
        public byte[] responseData;

        public Response(byte[] bArr) throws ParseDataException {
            int responseType;
            int i10 = parse(bArr);
            if (i10 < 0) {
                C1606a.m8329a("Failure to parse data. size = ", i10, bArr);
                throw null;
            }
            if (i10 > 0 && (responseType = getResponseType()) != -1 && responseType != getOp()) {
                throw new ParseDataException(2, String.format(Locale.ENGLISH, "Operation[%d] does not match the target operation[%d].", Integer.valueOf(getOp()), Integer.valueOf(responseType)));
            }
            setRawData(bArr);
        }

        public int getOp() {
            return this.f65104op;
        }

        public byte[] getResponseData() {
            return this.responseData;
        }

        public int getResponseType() {
            return -1;
        }

        public int parse(byte[] bArr) {
            this.responseData = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.f65104op = CHexConver.byteToInt(bArr[0]);
            if (bArr.length > 1) {
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                this.responseData = bArr2;
                System.arraycopy(bArr, 1, bArr2, 0, length);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.f65104op);
            byte[] bArr = this.responseData;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "Response{op=" + this.f65104op + ", responseData=" + CHexConver.byte2HexStr(this.responseData) + '}';
        }

        public Response(int i10, byte[] bArr) {
            this.f65104op = i10;
            this.responseData = bArr;
        }
    }

    public static class Param extends BaseParameter implements IDataOp {
        private byte[] data;

        /* JADX INFO: renamed from: op */
        private byte f65102op;

        public Param(byte[] bArr) throws ParseDataException {
            int paramType;
            int i10 = parse(bArr);
            if (i10 < 0) {
                throw new ParseDataException(1, "Failure to parse data. size = " + i10, this.data);
            }
            if (i10 > 0 && (paramType = getParamType()) != -1 && getOp() != paramType) {
                throw new ParseDataException(2, String.format(Locale.ENGLISH, "Operation[%d] does not match the target operation[%d].", Byte.valueOf(getOp()), Integer.valueOf(paramType)));
            }
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getOp() {
            return this.f65102op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int getParamType() {
            return -1;
        }

        public int parse(byte[] bArr) {
            this.data = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.f65102op = bArr[0];
            if (bArr.length > 1) {
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                this.data = bArr2;
                System.arraycopy(bArr, 1, bArr2, 0, length);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.f65102op);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    C3573d.m15456a(e10);
                    return null;
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + ((int) this.f65102op) + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
        }

        public Param(byte b10, byte[] bArr) {
            this.f65102op = b10;
            this.data = bArr == null ? new byte[0] : bArr;
        }
    }
}
