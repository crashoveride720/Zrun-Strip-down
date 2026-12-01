package com.jieli.jl_rcsp.model.command.nfc;

import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class NFCOperationCmd extends CommandWithParamAndResponse<Param, Response> {

    public static class DefaultNfcParam extends Param {
        private final int flag;
        private final byte[] value;

        public DefaultNfcParam(int i10, int i11, byte[] bArr) {
            super(i10, 5);
            this.flag = i11;
            this.value = bArr;
        }

        public int getFlag() {
            return this.flag;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write((byte) this.flag);
                byte[] bArr = this.value;
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getValue() {
            return this.value;
        }
    }

    public static class DeleteMsgParam extends Param {

        /* JADX INFO: renamed from: id */
        private final short f65094id;

        public DeleteMsgParam(int i10, short s10) {
            super(i10, 3);
            this.f65094id = s10;
        }

        public short getId() {
            return this.f65094id;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f65094id));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class GetDefaultNfcParam extends DefaultNfcParam {
        public GetDefaultNfcParam(int i10) {
            super(i10, 0, null);
        }
    }

    public static class GetDefaultNfcResponse extends Response {

        /* JADX INFO: renamed from: id */
        private final short f65095id;

        public GetDefaultNfcResponse(int i10, short s10) {
            super(i10);
            this.f65095id = s10;
        }

        public short getId() {
            return this.f65095id;
        }
    }

    public static class InsertFileEndParam extends Param {
        private final String fileName;

        public InsertFileEndParam(int i10, String str) {
            super(i10, 7);
            this.fileName = str;
        }

        public String getFileName() {
            return this.fileName;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                String str = this.fileName;
                if (str != null) {
                    byteArrayOutputStream.write(str.getBytes());
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class InsertFileParam extends Param {
        private final String fileName;
        private final int fileSize;

        public InsertFileParam(int i10, int i11, String str) {
            super(i10, 6);
            this.fileSize = i11;
            this.fileName = str;
        }

        public String getFileName() {
            return this.fileName;
        }

        public int getFileSize() {
            return this.fileSize;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.fileSize));
                String str = this.fileName;
                if (str != null) {
                    byteArrayOutputStream.write(str.getBytes());
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class ModifyMsgParam extends Param {

        /* JADX INFO: renamed from: id */
        private final short f65096id;
        private final int mask;
        private final byte[] value;

        public ModifyMsgParam(int i10, short s10, int i11, byte[] bArr) {
            super(i10, 2);
            this.f65096id = s10;
            this.mask = i11;
            this.value = bArr;
        }

        public short getId() {
            return this.f65096id;
        }

        public int getMask() {
            return this.mask;
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(super.getParamData());
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(this.f65096id));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.mask));
                byte[] bArr = this.value;
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getValue() {
            return this.value;
        }
    }

    public static class NotifyNfcParam extends Param {
        public NotifyNfcParam(int i10) {
            super(i10, 4);
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return super.getParamData();
        }
    }

    public static class Param extends BaseParameter {
        private final int devHandler;

        /* JADX INFO: renamed from: op */
        private final int f65097op;

        public Param(int i10, int i11) {
            this.devHandler = i10;
            this.f65097op = i11;
        }

        public int getDevHandler() {
            return this.devHandler;
        }

        public int getOp() {
            return this.f65097op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(this.devHandler));
                byteArrayOutputStream.write((byte) getOp());
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }
    }

    public static class Response extends CommonResponse {
        private final int result;

        public Response(int i10) {
            this.result = i10;
        }

        public int getResult() {
            return this.result;
        }
    }

    public static class SetDefaultNfcParam extends DefaultNfcParam {

        /* JADX INFO: renamed from: id */
        private final short f65098id;

        public SetDefaultNfcParam(int i10, short s10) {
            super(i10, 1, CHexConver.shortToBigBytes(s10));
            this.f65098id = s10;
        }

        public short getId() {
            return this.f65098id;
        }
    }

    public static class StartSyncParam extends Param {
        public StartSyncParam(int i10) {
            super(i10, 0);
        }

        @Override // com.jieli.jl_rcsp.model.command.nfc.NFCOperationCmd.Param, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return super.getParamData();
        }
    }

    public NFCOperationCmd(Param param) {
        super(Command.CMD_NFC_OPERATION, NFCOperationCmd.class.getSimpleName(), param);
    }
}
