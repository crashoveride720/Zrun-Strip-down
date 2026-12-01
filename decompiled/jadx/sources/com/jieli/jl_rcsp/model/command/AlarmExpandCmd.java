package com.jieli.jl_rcsp.model.command;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlarmExpandCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class BellArg {
        private int count;
        private int duration;
        private int index;
        private int interval;
        private boolean isCanSetCount;
        private boolean isCanSetDuration;
        private boolean isCanSetInterval;

        public BellArg(byte[] bArr) {
            parseData(bArr);
        }

        private void parseData(byte[] bArr) {
            if (bArr == null || bArr.length < 5) {
                return;
            }
            CHexConver.byteToInt(bArr[0]);
            this.index = CHexConver.byteToInt(bArr[1]);
            byte b10 = bArr[2];
            this.isCanSetCount = CHexConver.checkBitValue(b10, 7);
            this.count = b10 & 15;
            byte b11 = bArr[3];
            this.isCanSetInterval = CHexConver.checkBitValue(b11, 7);
            this.interval = b11 & 15;
            byte b12 = bArr[4];
            this.isCanSetDuration = CHexConver.checkBitValue(b12, 7);
            this.duration = b12 & 15;
        }

        public int getAlarmBellTime() {
            return this.duration;
        }

        public int getCount() {
            return this.count;
        }

        public byte[] getData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(4);
            byteArrayOutputStream.write(this.index);
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.count), 7, this.isCanSetCount));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.interval), 7, this.isCanSetInterval));
            byteArrayOutputStream.write(CHexConver.setBitValue(CHexConver.intToByte(this.duration), 7, this.isCanSetDuration));
            return byteArrayOutputStream.toByteArray();
        }

        public int getIndex() {
            return this.index;
        }

        public int getInterval() {
            return this.interval;
        }

        public boolean isCanSetAlarmBellTime() {
            return this.isCanSetDuration;
        }

        public boolean isCanSetCount() {
            return this.isCanSetCount;
        }

        public boolean isCanSetInterval() {
            return this.isCanSetInterval;
        }

        public BellArg setAlarmBellTime(byte b10) {
            this.duration = b10;
            return this;
        }

        public BellArg setCanSetAlarmTime(boolean z10) {
            this.isCanSetDuration = z10;
            return this;
        }

        public BellArg setCanSetCount(boolean z10) {
            this.isCanSetCount = z10;
            return this;
        }

        public BellArg setCanSetInterval(boolean z10) {
            this.isCanSetInterval = z10;
            return this;
        }

        public BellArg setCount(byte b10) {
            this.count = b10;
            return this;
        }

        public BellArg setInterval(byte b10) {
            this.interval = b10;
            return this;
        }

        public String toString() {
            return "BellArg{index=" + this.index + ", isCanSetCount=" + this.isCanSetCount + ", count=" + this.count + ", isCanSetInterval=" + this.isCanSetInterval + ", interval=" + this.interval + ", isCanSetDuration=" + this.isCanSetDuration + ", duration=" + this.duration + '}';
        }
    }

    public static class Param extends BaseParameter {
        private final byte[] data;

        /* JADX INFO: renamed from: op */
        private final byte f65079op;

        public Param(byte b10, byte[] bArr) {
            this.f65079op = b10;
            this.data = bArr;
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getOp() {
            return this.f65079op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            byte[] bArr = this.data;
            int length = bArr == null ? 0 : bArr.length;
            byte[] bArr2 = new byte[length + 1];
            bArr2[0] = this.f65079op;
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, 1, length);
            }
            return bArr2;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{op=" + ((int) this.f65079op) + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
        }
    }

    public static class ReadRtcBellArgsParams extends Param {
        private final byte mask;

        public ReadRtcBellArgsParams(byte b10) {
            super((byte) 0, new byte[]{b10});
            this.mask = b10;
        }

        public byte getMask() {
            return this.mask;
        }
    }

    public static class ReadRtcBellArgsResponse extends Response {
        private final List<BellArg> bellArgs;

        public ReadRtcBellArgsResponse(byte b10, byte[] bArr) {
            super(b10);
            this.bellArgs = fromBytes(bArr);
        }

        public static List<BellArg> fromBytes(byte[] bArr) {
            int i10;
            int i11;
            ArrayList arrayList = new ArrayList();
            if (bArr != null && bArr.length >= 1) {
                int i12 = 0;
                while (i12 < bArr.length && (i11 = (i10 = bArr[i12] + 1) + i12) <= bArr.length && i10 > 1) {
                    byte[] bArr2 = new byte[i10];
                    System.arraycopy(bArr, i12, bArr2, 0, i10);
                    arrayList.add(new BellArg(bArr2));
                    i12 = i11;
                }
            }
            return arrayList;
        }

        public List<BellArg> getBellArg() {
            return this.bellArgs;
        }

        @Override // com.jieli.jl_rcsp.model.command.AlarmExpandCmd.Response, com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            List<BellArg> list = this.bellArgs;
            if (list != null) {
                Iterator<BellArg> it = list.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().toString());
                    sb2.append("\t");
                }
            }
            return "ReadRtcBellArgsResponse{bellArgs=" + ((Object) sb2) + '}';
        }
    }

    public static class Response extends CommonResponse {

        /* JADX INFO: renamed from: op */
        private final byte f65080op;

        public Response(byte b10) {
            this.f65080op = b10;
        }

        public byte getOp() {
            return this.f65080op;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "Response{op=" + ((int) this.f65080op) + '}';
        }
    }

    public static class SetRtcBellArgsParams extends Param {
        private final BellArg bellArg;

        public SetRtcBellArgsParams(BellArg bellArg) {
            super((byte) 1, bellArg.getData());
            this.bellArg = bellArg;
        }

        public BellArg getBellArg() {
            return this.bellArg;
        }
    }

    public AlarmExpandCmd(Param param) {
        super(37, AlarmExpandCmd.class.getSimpleName(), param);
    }
}
