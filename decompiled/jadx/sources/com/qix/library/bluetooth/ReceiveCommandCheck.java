package com.qix.library.bluetooth;

import android.os.Handler;
import android.util.Log;
import com.qix.library.utils.ALog;
import com.qix.library.utils.TypeConversion;

/* JADX INFO: loaded from: classes3.dex */
public class ReceiveCommandCheck {
    private static final String TAG = "ReceiveCommandCheck";
    private byte checkCode;
    private int dataLength;
    private byte[] dataValue;
    private boolean newCommand = true;
    private byte[] databuff = new byte[4096];
    private int data_i = 0;
    private final Handler handler = new Handler();
    private Runnable runnable = new Runnable() { // from class: com.qix.library.bluetooth.ReceiveCommandCheck.1
        @Override // java.lang.Runnable
        public void run() {
            ReceiveCommandCheck.this.newCommand = true;
            ReceiveCommandCheck.this.dataLength = 0;
            ReceiveCommandCheck.this.checkCode = (byte) 0;
            ReceiveCommandCheck.this.dataValue = null;
        }
    };

    private byte getCheck(byte[] bArr) {
        byte b10 = bArr[0];
        for (int i10 = 1; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 + bArr[i10]);
        }
        return b10;
    }

    private void startTimer() {
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, 1000L);
    }

    public byte[] commandCheck(byte[] bArr) {
        ALog.m63854w(TAG, "commandCheck: data = " + TypeConversion.bin2HexStr(bArr));
        if (bArr.length > 4 && -98 == bArr[0] && -1 == bArr[3]) {
            ALog.m63854w(TAG, "commandCheck: COMMAND RESPONSE ");
            byte b10 = bArr[1];
            this.dataLength = (((bArr[5] & 255) << 8) | (bArr[4] & 255)) + 6;
            int length = bArr.length - 2;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 2, bArr2, 0, length);
            byte check = getCheck(bArr2);
            this.dataLength = 0;
            this.data_i = 0;
            if (check != b10) {
                Log.d(TAG, "Single packet verification error");
                return null;
            }
            return bArr;
        }
        if (bArr.length > 4 && -98 == bArr[0] && this.newCommand) {
            if (bArr.length > 6) {
                this.checkCode = bArr[1];
                int i10 = (bArr[4] & 255) | ((bArr[5] & 255) << 8);
                int i11 = i10 + 6;
                this.dataLength = i11;
                if (i11 <= 20) {
                    int length2 = bArr.length - 2;
                    byte[] bArr3 = new byte[length2];
                    System.arraycopy(bArr, 2, bArr3, 0, length2);
                    byte check2 = getCheck(bArr3);
                    this.dataLength = 0;
                    this.data_i = 0;
                    if (check2 != this.checkCode) {
                        Log.d(TAG, "Single packet verification error");
                    }
                    return bArr;
                }
                if (bArr.length >= i11) {
                    int i12 = i10 + 4;
                    byte[] bArr4 = new byte[i12];
                    System.arraycopy(bArr, 2, bArr4, 0, i12);
                    byte check3 = getCheck(bArr4);
                    this.dataLength = 0;
                    this.data_i = 0;
                    if (check3 != this.checkCode) {
                        Log.d(TAG, "Single packet verification error");
                    }
                    return bArr;
                }
                System.arraycopy(bArr, 0, this.databuff, 0, bArr.length);
                this.data_i = bArr.length;
                this.newCommand = false;
                startTimer();
            }
        } else if (this.dataLength != 0) {
            startTimer();
            ALog.m63854w(TAG, "commandCheck: dataSplicing111  len=" + this.data_i + "  data:" + TypeConversion.bin2HexStr(bArr));
            int i13 = this.data_i;
            if (bArr.length + i13 <= this.dataLength) {
                System.arraycopy(bArr, 0, this.databuff, i13, bArr.length);
                int length3 = this.data_i + bArr.length;
                this.data_i = length3;
                if (length3 == this.dataLength) {
                    this.newCommand = true;
                    byte[] bArr5 = new byte[length3];
                    this.dataValue = bArr5;
                    System.arraycopy(this.databuff, 0, bArr5, 0, length3);
                    ALog.m63854w(TAG, "commandCheck: dataSplicing22 = " + TypeConversion.bin2HexStr(this.dataValue));
                    int i14 = this.data_i - 2;
                    byte[] bArr6 = new byte[i14];
                    System.arraycopy(this.databuff, 2, bArr6, 0, i14);
                    byte check4 = getCheck(bArr6);
                    this.dataLength = 0;
                    this.data_i = 0;
                    if (check4 == this.checkCode) {
                        ALog.m63854w(TAG, "commandCheck: dataSplicing33 = " + TypeConversion.bin2HexStr(this.dataValue));
                        return this.dataValue;
                    }
                    Log.d(TAG, "Multi-packet verification error");
                }
            } else {
                ALog.m63851e(TAG, "数据长度异常");
                this.newCommand = true;
                this.dataLength = 0;
                this.checkCode = (byte) 0;
                this.dataValue = null;
                this.data_i = 0;
                this.handler.removeCallbacks(this.runnable);
            }
        }
        return null;
    }
}
