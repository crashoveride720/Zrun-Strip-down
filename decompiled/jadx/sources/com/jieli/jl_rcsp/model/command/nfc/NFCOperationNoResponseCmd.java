package com.jieli.jl_rcsp.model.command.nfc;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParam;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class NFCOperationNoResponseCmd extends CommandWithParam<Param> {

    public static class NotifyDefaultNfcParam extends Param {
        private final int flag;

        /* JADX INFO: renamed from: id */
        private final short f65099id;

        public NotifyDefaultNfcParam(int i10, short s10) {
            super(i10, 5);
            this.flag = 2;
            this.f65099id = s10;
        }

        public int getFlag() {
            return this.flag;
        }

        public short getId() {
            return this.f65099id;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write((byte) this.flag);
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f65099id));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class Param extends BaseParameter {
        private final int devHandler;

        /* JADX INFO: renamed from: op */
        private final int f65100op;

        public Param(int i10, int i11) {
            this.devHandler = i10;
            this.f65100op = i11;
        }

        public int getOp() {
            return this.f65100op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandler));
                byteArrayOutputStream.write((byte) this.f65100op);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class StopSyncParam extends Param {
        private final int reason;

        public StopSyncParam(int i10, int i11) {
            super(i10, 1);
            this.reason = i11;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationNoResponseCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write((byte) this.reason);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public int getReason() {
            return this.reason;
        }
    }

    public NFCOperationNoResponseCmd(Param param) {
        super(Command.CMD_NFC_OPERATION, NFCOperationNoResponseCmd.class.getSimpleName(), param);
    }
}
