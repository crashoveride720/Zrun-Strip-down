package com.jieli.jl_rcsp.model.command.file_op;

import android.text.TextUtils;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes4.dex */
public class LargeFileTransferGetNameCmd extends CommandWithParamAndResponse<Param, CommonResponse> {
    private static final String TAG = "LargeFileTransferGetNameCmd";

    public static class Param extends BaseParameter {
        private String encodeType = StandardCharsets.UTF_16LE.name();
        private boolean isOtherEncode;
        public final String name;
        public final int renameTime;

        public Param(String str, int i10) {
            this.name = str;
            this.renameTime = i10;
        }

        private byte[] getNameData(String str, int i10) {
            return this.isOtherEncode ? getNameDataByOther(str, i10) : getNameDataByDefault(str, i10);
        }

        private byte[] getNameDataByDefault(String str, int i10) {
            byte[] bytes;
            byte[] bytes2;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i10 > 0) {
                String str2 = "000" + i10;
                strSubstring = str2.substring(str2.length() - 3);
            }
            String strConcat = strSubstring2.concat(strSubstring);
            try {
                bytes = strConcat.getBytes("gbk");
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                bytes = strConcat.getBytes();
            }
            if (bytes.length < 9 && strSubstring3.length() < 5) {
                String strConcat2 = strConcat.concat(strSubstring3);
                try {
                    bytes2 = strConcat2.getBytes("gbk");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                    bytes2 = strConcat2.getBytes();
                }
                JL_Log.m62990i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "获取文件名称 \tretryName = " + i10 + "\tname = " + strReplaceAll + "\tshortName = " + strConcat2);
                byte[] bArr = new byte[bytes2.length + 2];
                System.arraycopy(bytes2, 0, bArr, 0, bytes2.length);
                return bArr;
            }
            String str3 = strSubstring2 + strSubstring + strSubstring3;
            JL_Log.m62990i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "获取文件名称 \tretryName = " + i10 + "\tname = " + strReplaceAll + "\tlenName = " + str3);
            byte[] bytes3 = "\\U".getBytes();
            byte[] bytes4 = str3.getBytes(StandardCharsets.UTF_16LE);
            byte[] bArr2 = new byte[bytes3.length + bytes4.length + 2];
            System.arraycopy(bytes3, 0, bArr2, 0, bytes3.length);
            System.arraycopy(bytes4, 0, bArr2, bytes3.length, bytes4.length);
            JL_Log.m62990i(LargeFileTransferGetNameCmd.TAG, "getNameDataByDefault", "data : " + CHexConver.byte2HexStr(bArr2));
            return bArr2;
        }

        private byte[] getNameDataByOther(String str, int i10) {
            String strName = TextUtils.isEmpty(this.encodeType) ? StandardCharsets.UTF_16LE.name() : this.encodeType;
            String strSubstring = "";
            String strReplaceAll = str.replaceAll("[\\x00-\\x1f\\x2f\\x3a\\x3c\\x3e\\x5c\\x22]", "");
            int iLastIndexOf = strReplaceAll.lastIndexOf(46);
            String strSubstring2 = iLastIndexOf != -1 ? strReplaceAll.substring(0, iLastIndexOf) : strReplaceAll;
            String strSubstring3 = iLastIndexOf != -1 ? strReplaceAll.substring(iLastIndexOf) : "";
            if (i10 > 0) {
                String str2 = "000" + i10;
                strSubstring = str2.substring(str2.length() - 3);
            }
            try {
                String str3 = strSubstring2 + strSubstring + strSubstring3;
                JL_Log.m62990i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "获取文件名称 \tretryName = " + i10 + "\tname = " + strReplaceAll + "\tlenName = " + str3);
                byte[] bytes = "\\U".getBytes();
                byte[] bytes2 = str3.getBytes(strName);
                byte[] bArr = new byte[bytes.length + bytes2.length + 2];
                System.arraycopy(bytes, 0, bArr, 0, bytes.length);
                System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
                JL_Log.m62990i(LargeFileTransferGetNameCmd.TAG, "getNameDataByOther", "data : " + CHexConver.byte2HexStr(bArr));
                return bArr;
            } catch (UnsupportedEncodingException e10) {
                e10.printStackTrace();
                return new byte[0];
            }
        }

        public String getEncodeType() {
            return this.encodeType;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            String str = this.name;
            return (str == null || str.isEmpty()) ? super.getParamData() : getNameData(this.name, this.renameTime);
        }

        public boolean isOtherEncode() {
            return this.isOtherEncode;
        }

        public Param setEncodeType(String str) {
            this.encodeType = str;
            return this;
        }

        public Param setOtherEncode(boolean z10) {
            this.isOtherEncode = z10;
            return this;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "Param{name='" + this.name + "', renameTime=" + this.renameTime + ", isOtherEncode=" + this.isOtherEncode + ", encodeType='" + this.encodeType + "'}";
        }
    }

    public LargeFileTransferGetNameCmd(Param param) {
        super(32, LargeFileTransferGetNameCmd.class.getSimpleName(), param);
    }
}
