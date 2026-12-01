package com.qix.library.sdk;

import android.util.Log;
import com.qix.library.command.CommandCode;
import com.qix.library.utils.Arith;
import com.qix.library.utils.TypeConversion;

/* JADX INFO: loaded from: classes3.dex */
public class UpdateManager {
    private static final String TAG = "UpdateManager";
    private static UpdateManager instance;
    private UpdateListener mUpdateListener;
    private int serialNumber = 0;
    private byte[] updateData = null;
    private byte[] updateHead = null;
    private int offsetPosition = 0;
    private int allowSendLength = 0;
    private int dataTotalLength = 0;
    private boolean updating = false;
    private BTBluetoothManager mBluetoothManager = BTBluetoothManager.getInstance();
    private BTCommandManager mCommandManager = BTCommandManager.getInstance();

    private UpdateManager() {
    }

    private byte getCheck(byte[] bArr) {
        byte b10 = bArr[0];
        for (int i10 = 1; i10 < bArr.length; i10++) {
            b10 = (byte) (b10 + bArr[i10]);
        }
        return b10;
    }

    private byte getFlagStatus(boolean z10) {
        byte b10;
        synchronized (this) {
            try {
                if (this.serialNumber >= 16) {
                    this.serialNumber = 0;
                }
                byte b11 = (byte) ((z10 ? 1 : 0) << 2);
                int i10 = this.serialNumber;
                b10 = (byte) (b11 | (i10 << 3) | 1);
                this.serialNumber = i10 + 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return b10;
    }

    public static UpdateManager getInstance() {
        if (instance == null) {
            synchronized (UpdateManager.class) {
                try {
                    if (instance == null) {
                        instance = new UpdateManager();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return instance;
    }

    private void responseUpdateData(byte[] bArr) {
        if ((bArr.length == 5) && (this.mUpdateListener != null)) {
            int i10 = bArr[0] & 255;
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 1, bArr2, 0, 4);
            this.offsetPosition = TypeConversion.bytes2Int(bArr2);
            try {
                Thread.sleep(5L);
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            if (i10 == 0) {
                this.mUpdateListener.onResponseUpdateProgress((float) (Arith.div(this.offsetPosition, this.dataTotalLength, 3) * 100.0d));
                sendNextPackageData(this.offsetPosition);
            } else {
                stopUpdate();
                this.mUpdateListener.onUpdateError();
            }
        }
    }

    private void responseUpdateRequest(byte[] bArr) {
        if ((bArr.length == 9) && (this.mUpdateListener != null)) {
            int i10 = bArr[0] & 255;
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 1, bArr2, 0, 4);
            System.arraycopy(bArr, 5, bArr3, 0, 4);
            this.allowSendLength = TypeConversion.bytes2Int(bArr2);
            this.offsetPosition = TypeConversion.bytes2Int(bArr3);
            this.mUpdateListener.onResponseUpdateRequest(i10);
            if (i10 == 1) {
                sendNextPackageData(this.offsetPosition);
            } else {
                stopUpdate();
            }
        }
    }

    private void responseUpdateResult(byte[] bArr) {
        boolean z10 = bArr.length == 1;
        UpdateListener updateListener = this.mUpdateListener;
        if (z10 && (updateListener != null)) {
            if ((bArr[0] & 255) != 0) {
                updateListener.onUpdateError();
            } else {
                updateListener.onResponseUpdateProgress(100.0f);
                this.mUpdateListener.onUpdateCompleted();
            }
        }
    }

    private void sendCommandData(byte b10, byte[] bArr) {
        if (this.mBluetoothManager == null) {
            Log.d(TAG, "mBluetoothManager is null ");
            return;
        }
        boolean z10 = bArr.length + 6 > 20;
        int length = bArr.length + 4;
        byte[] bArr2 = new byte[length];
        bArr2[0] = getFlagStatus(z10);
        bArr2[1] = b10;
        bArr2[2] = (byte) (bArr.length & 255);
        bArr2[3] = (byte) ((bArr.length >> 8) & 255);
        System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        byte[] bArr3 = new byte[bArr.length + 6];
        bArr3[0] = CommandCode.COMMAND_MARK;
        bArr3[1] = getCheck(bArr2);
        System.arraycopy(bArr2, 0, bArr3, 2, length);
        this.mBluetoothManager.sendCommand_a2d(bArr3);
        Log.d(TAG, "sendCommandData: sendValue = " + TypeConversion.bin2HexStr(bArr3));
    }

    private void sendNextPackageData(int i10) {
        int length = this.allowSendLength;
        int i11 = i10 + length;
        byte[] bArr = this.updateData;
        if (i11 > bArr.length) {
            length = bArr.length - i10;
        }
        if (length <= 0) {
            stopUpdate();
            this.mUpdateListener.onUpdateError();
            return;
        }
        byte[] bArr2 = new byte[length + 8];
        bArr2[0] = (byte) (length & 255);
        bArr2[1] = (byte) ((length >> 8) & 255);
        bArr2[2] = (byte) ((length >> 16) & 255);
        bArr2[3] = (byte) ((length >> 24) & 255);
        bArr2[4] = (byte) (i10 & 255);
        bArr2[5] = (byte) ((i10 >> 8) & 255);
        bArr2[6] = (byte) ((i10 >> 16) & 255);
        bArr2[7] = (byte) ((i10 >> 24) & 255);
        System.arraycopy(bArr, i10, bArr2, 8, length);
        sendCommandData((byte) -62, bArr2);
    }

    public void close() {
        this.mBluetoothManager.setUpgradeState(false);
        this.mCommandManager.setFirmwareUpdateMode(false);
        this.updating = false;
        this.updateData = null;
        this.updateHead = null;
        this.mUpdateListener = null;
    }

    public void init(UpdateListener updateListener, boolean z10) {
        this.mBluetoothManager.setUpgradeState(true);
        this.mCommandManager.setFirmwareUpdateMode(z10);
        this.mUpdateListener = updateListener;
        this.serialNumber = 0;
        this.offsetPosition = 0;
        this.allowSendLength = 0;
        this.updating = true;
    }

    public void responseDisposal(byte[] bArr) {
        if (this.updating && (bArr != null)) {
            Log.d(TAG, "responseDisposal: data = " + TypeConversion.bin2HexStr(bArr));
            if (bArr.length > 6) {
                byte b10 = bArr[3];
                int length = bArr.length - 6;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 6, bArr2, 0, length);
                if (b10 == -63) {
                    responseUpdateRequest(bArr2);
                } else if (b10 == -61) {
                    responseUpdateData(bArr2);
                } else {
                    if (b10 != -59) {
                        return;
                    }
                    responseUpdateResult(bArr2);
                }
            }
        }
    }

    public void startUpdate(byte[] bArr) {
        if (this.updating) {
            if ((bArr.length > 27) && (this.mUpdateListener != null)) {
                byte[] bArr2 = new byte[27];
                this.updateHead = bArr2;
                byte[] bArr3 = new byte[bArr.length - 27];
                this.updateData = bArr3;
                this.dataTotalLength = bArr3.length;
                System.arraycopy(bArr, 0, bArr2, 0, 27);
                byte[] bArr4 = this.updateData;
                System.arraycopy(bArr, 27, bArr4, 0, bArr4.length);
                sendCommandData(CommandCode.COMMAND_REQ_UPDATE, this.updateHead);
                byte[] bArr5 = this.updateHead;
                byte b10 = bArr5[2];
                byte[] bArr6 = new byte[10];
                System.arraycopy(bArr5, 3, bArr6, 0, 10);
                int i10 = 0;
                for (int i11 = 9; i11 >= 0 && bArr6[i11] == 0; i11--) {
                    i10++;
                }
                int i12 = 10 - i10;
                byte[] bArr7 = new byte[i12];
                System.arraycopy(bArr6, 0, bArr7, 0, i12);
                String strBytes2Chars = TypeConversion.bytes2Chars(bArr7);
                byte[] bArr8 = new byte[4];
                System.arraycopy(this.updateHead, 13, bArr8, 0, 4);
                this.mUpdateListener.onReturnNewVersionInfo(b10, strBytes2Chars, TypeConversion.bytes2Int(bArr8));
            }
        }
    }

    public void stopUpdate() {
        if (this.updating) {
            sendCommandData(CommandCode.COMMAND_REQ_UPDATE_CON, new byte[]{3});
        }
    }
}
