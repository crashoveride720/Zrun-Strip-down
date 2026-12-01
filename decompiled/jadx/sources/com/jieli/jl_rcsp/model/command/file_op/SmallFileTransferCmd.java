package com.jieli.jl_rcsp.model.command.file_op;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmallFileTransferCmd extends CommandWithParamAndResponse<Param, Response> {
    public static final byte FLAG_FIRST_PACKET = 1;
    public static final byte OP_ADD_FILE = 2;
    public static final byte OP_DELETE_FILE = 4;
    public static final byte OP_QUERY_BY_TYPE = 0;
    public static final byte OP_READ_FILE = 1;
    public static final byte OP_UPDATE_FILE = 3;
    public static final byte TYPE_BLOOD_OXYGEN = 4;
    public static final byte TYPE_CALL_LOG = 8;
    public static final byte TYPE_CONTACTS = 1;
    public static final byte TYPE_HEART_RATE = 3;
    public static final byte TYPE_MESSAGE_SYNC = 6;
    public static final byte TYPE_SLEEP = 5;
    public static final byte TYPE_SPORTS_RECORD = 2;
    public static final byte TYPE_STEP = 9;
    public static final byte TYPE_WEATHER = 7;

    public static class AddFileParam extends Param {
        public AddFileParam(byte b10, short s10, short s11, byte[] bArr, short s12) {
            super((byte) 2, ByteBuffer.allocate(bArr.length + 7).put(b10).putShort(s10).putShort(s11).put(CHexConver.shortToBigBytes(s12)).put(bArr).array());
        }
    }

    public static class AddFileResponse extends ResultResponse {

        /* JADX INFO: renamed from: id */
        public short f65091id;

        public AddFileResponse(byte[] bArr) {
            super(bArr[0]);
            if (bArr.length >= 3) {
                this.f65091id = CHexConver.bytesToShort(bArr[1], bArr[2]);
            }
        }
    }

    public static class DeleteFileParam extends Param {
        public DeleteFileParam(byte b10, short s10) {
            super((byte) 4, ByteBuffer.allocate(3).put(b10).putShort(s10).array());
        }
    }

    public static class Param extends BaseParameter {
        public byte[] data;

        /* JADX INFO: renamed from: op */
        public byte f65092op;

        public Param(byte b10, byte[] bArr) {
            this.f65092op = b10;
            this.data = bArr;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return ByteBuffer.allocate(this.data.length + 1).put(this.f65092op).put(this.data).array();
        }
    }

    public static class QueryParam extends Param {
        public QueryParam(byte b10) {
            super((byte) 0, new byte[]{b10});
        }
    }

    public static class QueryResponse extends Response {
        private final List<File> files = new ArrayList();
        private final byte version;

        public static class File {

            /* JADX INFO: renamed from: id */
            public short f65093id;
            public int size;
            public byte type;

            public File(byte b10, short s10, int i10) {
                this.type = b10;
                this.f65093id = s10;
                this.size = i10;
            }
        }

        public QueryResponse(byte b10, byte[] bArr) {
            this.version = bArr[0];
            int i10 = 1;
            while (i10 < bArr.length) {
                if (this.version == 0) {
                    this.files.add(new File(b10, CHexConver.bytesToShort(bArr[i10], bArr[i10 + 1]), CHexConver.bytesToInt(bArr[i10 + 2], bArr[i10 + 3])));
                    i10 += 4;
                }
            }
        }

        public List<File> getFiles() {
            return this.files;
        }
    }

    public static class ReadFileParam extends Param {
        public ReadFileParam(byte b10, short s10, short s11, short s12, byte b11) {
            super((byte) 1, ByteBuffer.allocate(8).put(b10).putShort(s10).putShort(s11).putShort(s12).put(b11).array());
        }
    }

    public static class ReadFileResponse extends Response {
        public short crc;
        public byte[] fileData;
        public byte ret;

        public ReadFileResponse(byte[] bArr) {
            byte b10 = bArr[0];
            this.ret = b10;
            if (b10 == 0) {
                this.fileData = new byte[bArr.length - 3];
                this.crc = CHexConver.bytesToShort(bArr[1], bArr[2]);
                byte[] bArr2 = this.fileData;
                System.arraycopy(bArr, 3, bArr2, 0, bArr2.length);
            }
        }
    }

    public static class Response extends CommonResponse {
    }

    public static class ResultResponse extends Response {
        public byte ret;

        public ResultResponse(byte b10) {
            this.ret = b10;
        }
    }

    public static class UpdateFileParam extends Param {
        public UpdateFileParam(byte b10, short s10, short s11, short s12, byte[] bArr, short s13) {
            super((byte) 3, ByteBuffer.allocate(bArr.length + 9).put(b10).putShort(s10).putShort(s11).putShort(s12).putShort(s13).put(bArr).array());
        }
    }

    public SmallFileTransferCmd(Param param) {
        super(40, SmallFileTransferCmd.class.getSimpleName(), param);
    }
}
