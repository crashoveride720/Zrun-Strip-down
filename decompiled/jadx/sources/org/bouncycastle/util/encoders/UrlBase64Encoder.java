package org.bouncycastle.util.encoders;

import com.qix.library.command.CommandCode;

/* JADX INFO: loaded from: classes6.dex */
public class UrlBase64Encoder extends Base64Encoder {
    public UrlBase64Encoder() {
        byte[] bArr = this.encodingTable;
        bArr[bArr.length - 2] = CommandCode.COMMAND_REQ_SPORT_DATA;
        bArr[bArr.length - 1] = 95;
        this.padding = (byte) 46;
        initialiseDecodingTable();
    }
}
