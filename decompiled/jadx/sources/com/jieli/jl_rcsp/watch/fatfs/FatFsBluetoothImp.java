package com.jieli.jl_rcsp.watch.fatfs;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_fatfs.FatFileSystem;
import com.jieli.jl_fatfs.interfaces.IBluetoothCtrl;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.interfaces.IHandleResult;
import com.jieli.jl_rcsp.interfaces.OnOperationCallback;
import com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback;
import com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.jieli.jl_rcsp.model.command.external_flash.ExternalFlashIOCtrlCmd;
import com.jieli.jl_rcsp.model.parameter.ExternalFlashIOCtrlParam;
import com.jieli.jl_rcsp.model.parameter.flash.ReadDataParam;
import com.jieli.jl_rcsp.model.parameter.flash.WriteDataParam;
import com.jieli.jl_rcsp.model.response.ExternalFlashIOCtrlResponse;
import com.jieli.jl_rcsp.model.response.ExternalFlashMsgResponse;
import com.jieli.jl_rcsp.model.response.flash.WriteDataResultResponse;
import com.jieli.jl_rcsp.tool.CustomRcspActionCallback;
import com.jieli.jl_rcsp.tool.DeviceStatusManager;
import com.jieli.jl_rcsp.tool.WatchCacheManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.CommandBuilder;
import com.jieli.jl_rcsp.util.CryptoUtil;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;

/* JADX INFO: loaded from: classes4.dex */
public class FatFsBluetoothImp implements IBluetoothCtrl {

    /* JADX INFO: renamed from: e */
    public static final String f65695e = "FatFsBluetoothImp";

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65696a;

    /* JADX INFO: renamed from: b */
    public final FatFsWatch f65697b;

    /* JADX INFO: renamed from: c */
    public final DeviceStatusManager f65698c = DeviceStatusManager.getInstance();

    /* JADX INFO: renamed from: d */
    public final WatchCacheManager f65699d = new WatchCacheManager();

    public FatFsBluetoothImp(FatFsWatch fatFsWatch) {
        this.f65697b = fatFsWatch;
        this.f65696a = fatFsWatch.getRcspOp();
    }

    /* JADX INFO: renamed from: a */
    public final void m63046a(BluetoothDevice bluetoothDevice, boolean z10, byte[] bArr) {
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            return;
        }
        String str = f65695e;
        JL_Log.m62984d(str, "updateReadResult", "device : " + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", isSuccess : " + z10);
        if (!WatchConstant.ENABLE_WRITE_DATA_CHECK || !this.f65699d.isNeedCheckReadData(bluetoothDevice)) {
            fatFileSystemM63054e.updateReadStatus(z10, bArr);
            return;
        }
        WatchCacheManager.WatchCache watchCacheRemoveWatchCacheByDevice = this.f65699d.removeWatchCacheByDevice(bluetoothDevice);
        if (z10) {
            short sCRC16 = CryptoUtil.CRC16(bArr, (short) 0);
            JL_Log.m62990i(str, "updateReadResult", "readCrc16 : " + ((int) sCRC16) + ", cacheCrc16 : " + ((int) watchCacheRemoveWatchCacheByDevice.getCrc16()) + ", cache offset = " + watchCacheRemoveWatchCacheByDevice.getWriteOffset());
            if (watchCacheRemoveWatchCacheByDevice.getCrc16() == sCRC16) {
                m63037a(bluetoothDevice, m63053d(bluetoothDevice) != 0 ? 1 : 0);
                return;
            }
        }
        JL_Log.m62994w(str, "updateReadResult", "isSuccess : " + z10 + ", crc is error. ");
        m63051b(bluetoothDevice, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m63050b(final BluetoothDevice bluetoothDevice, final int i10, final byte[] bArr) {
        byte[] bArr2;
        if (bArr == null || bArr.length == 0) {
            m63044a(bluetoothDevice, "handleWriteFatDataModify", "data is null.");
            return;
        }
        int iM63048b = m63048b(bluetoothDevice);
        if (iM63048b == 0) {
            m63044a(bluetoothDevice, "handleWriteFatDataModify", "mtu is 0.");
            return;
        }
        final FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null || fatFileSystemM63054e.writeBufferIsEmpty()) {
            m63044a(bluetoothDevice, "handleWriteFatDataModify", "fatfs is null or write buffer is empty.");
            return;
        }
        int leftDevSize = fatFileSystemM63054e.getLeftDevSize();
        JL_Log.m62990i(f65695e, "handleWriteFatDataModify", "lefDevSize = " + leftDevSize + ", mtu = " + iM63048b + ", leftData length = " + bArr.length);
        int i11 = 1;
        if (leftDevSize < iM63048b) {
            m63041a(bluetoothDevice, 1, CryptoUtil.CRC16(fatFileSystemM63054e.getNeedWriteData(), (short) 0), new OnOperationCallback<WriteDataResultResponse>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.6
                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onFailed(BaseError baseError) {
                    FatFsBluetoothImp.this.m63044a(bluetoothDevice, "handleWriteFatDataModify", "onErrCode ---> " + baseError);
                }

                @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
                public void onSuccess(WriteDataResultResponse writeDataResultResponse) {
                    int leftSize = writeDataResultResponse.getLeftSize();
                    if (leftSize > 0) {
                        fatFileSystemM63054e.setNeedWriteData(leftSize);
                        FatFsBluetoothImp.this.m63050b(bluetoothDevice, i10, bArr);
                    } else {
                        JL_Log.m62987e(FatFsBluetoothImp.f65695e, "handleWriteFatDataModify", "left size is zero. error data");
                        FatFsBluetoothImp.this.m63051b(bluetoothDevice, false);
                    }
                }
            });
            return;
        }
        if (bArr.length <= iM63048b) {
            i11 = 1 ^ (fatFileSystemM63054e.judgeWriteFinish(bArr.length) ? 1 : 0);
            bArr2 = bArr;
        } else {
            byte[] bArr3 = new byte[iM63048b];
            System.arraycopy(bArr, 0, bArr3, 0, iM63048b);
            bArr2 = bArr3;
        }
        m63049b(bluetoothDevice, i11, i10, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public final int m63052c(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.f65698c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getCluster();
    }

    /* JADX INFO: renamed from: d */
    public final int m63053d(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.f65698c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getReceiveMtu();
    }

    /* JADX INFO: renamed from: e */
    public final FatFileSystem m63054e(BluetoothDevice bluetoothDevice) {
        if (RcspUtil.deviceEquals(bluetoothDevice, this.f65696a.getTargetDevice())) {
            return this.f65697b.getWatchSystem();
        }
        return null;
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public BluetoothDevice getConnectedDevice() {
        return this.f65696a.getTargetDevice();
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void readFatDataFromDevice(BluetoothDevice bluetoothDevice, int i10, int i11) {
        String str = f65695e;
        JL_Log.m62984d(str, "readFatDataFromDevice", RcspUtil.formatString("device = %s, offset = %d, size = %d", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i10), Integer.valueOf(i11)));
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            JL_Log.m62994w(str, "readFatDataFromDevice", "No Fat File System.");
            m63046a(bluetoothDevice, false, new byte[0]);
        } else {
            fatFileSystemM63054e.createReadBuffer(i11);
            m63038a(bluetoothDevice, i10, i11);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void release() {
        this.f65699d.destroy();
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void sendWriteFlag(final BluetoothDevice bluetoothDevice, boolean z10) {
        String str = f65695e;
        JL_Log.m62984d(str, "sendWriteFlag", RcspUtil.formatString("device = %s, writeFlag = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Boolean.valueOf(z10)));
        if (m63054e(bluetoothDevice) != null) {
            this.f65697b.sendWriteProtectFlag(z10, new OnWatchOpCallback<Boolean>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.2
                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onFailed(BaseError baseError) {
                    FatFsBluetoothImp.this.m63045a(bluetoothDevice, false);
                }

                @Override // com.jieli.jl_rcsp.interfaces.watch.OnWatchOpCallback
                public void onSuccess(Boolean bool) {
                    FatFsBluetoothImp.this.m63045a(bluetoothDevice, true);
                }
            });
        } else {
            JL_Log.m62994w(str, "sendWriteFlag", "No Fat File System.");
            m63045a(bluetoothDevice, false);
        }
    }

    @Override // com.jieli.jl_fatfs.interfaces.IBluetoothCtrl
    public void writeFatDataToDevice(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        String str = f65695e;
        JL_Log.m62984d(str, "writeFatDataToDevice", RcspUtil.formatString("device = %s, offset = %d, \ndata = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i10), CHexConver.byte2HexStr(bArr)));
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            m63044a(bluetoothDevice, "writeFatDataToDevice", "No Fat File System.");
            return;
        }
        fatFileSystemM63054e.setWriteBuffer(bArr);
        if (m63047a(i10)) {
            this.f65699d.putWatchCacheByDevice(bluetoothDevice, new WatchCacheManager.WatchCache().setWriteOffset(i10).setWriteLen(bArr.length).setCrc16(CryptoUtil.CRC16(bArr, (short) 0)));
        }
        if (m63053d(bluetoothDevice) == 0) {
            m63042a(bluetoothDevice, i10, bArr);
            return;
        }
        int leftDevSize = fatFileSystemM63054e.getLeftDevSize();
        JL_Log.m62990i(str, "writeFatDataToDevice", "leftDevSize ==> " + leftDevSize);
        if (leftDevSize > 0) {
            fatFileSystemM63054e.setNeedWriteData(leftDevSize);
            bArr = fatFileSystemM63054e.getNeedSendLeftData();
        }
        m63050b(bluetoothDevice, i10, bArr);
    }

    /* JADX INFO: renamed from: b */
    public final int m63048b(BluetoothDevice bluetoothDevice) {
        ExternalFlashMsgResponse extFlashMsg = this.f65698c.getExtFlashMsg(bluetoothDevice);
        if (extFlashMsg == null) {
            return 0;
        }
        return extFlashMsg.getBlockSize();
    }

    /* JADX INFO: renamed from: b */
    public final void m63051b(BluetoothDevice bluetoothDevice, boolean z10) {
        if (RcspUtil.deviceEquals(bluetoothDevice, this.f65696a.getTargetDevice())) {
            JL_Log.m62994w(f65695e, "updateWriteResult", "device : " + bluetoothDevice + ", isSuccess : " + z10);
            if (this.f65697b.getWatchSystem() != null) {
                this.f65697b.getWatchSystem().updateWriteStatus(z10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m63049b(BluetoothDevice bluetoothDevice, int i10, int i11, byte[] bArr) {
        JL_Log.m62984d(f65695e, "writeDataToDeviceModify", "device =" + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", offset = " + i11 + ", flag = " + i10);
        this.f65696a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashWriteDataCmd(i10, i11, bArr), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.4
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                FatFileSystem fatFileSystemM63054e = FatFsBluetoothImp.this.m63054e(bluetoothDevice2);
                if (fatFileSystemM63054e == null || fatFileSystemM63054e.writeBufferIsEmpty()) {
                    FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDeviceModify", "fatFs is null or write buffer is empty.");
                    return;
                }
                ExternalFlashIOCtrlParam param = externalFlashIOCtrlCmd.getParam();
                if (!(param instanceof WriteDataParam)) {
                    FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDeviceModify", "No WriteDataParam.");
                    return;
                }
                WriteDataParam writeDataParam = (WriteDataParam) param;
                int length = writeDataParam.getData().length;
                JL_Log.m62984d(FatFsBluetoothImp.f65695e, "writeDataToDeviceModify", RcspUtil.formatString("device = %s, dataLen = %d, ctrlCmd = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), Integer.valueOf(length), externalFlashIOCtrlCmd));
                fatFileSystemM63054e.callbackProgress(length);
                int offset = writeDataParam.getOffset();
                if (!writeDataParam.isFinalData()) {
                    byte[] needSendLeftData = fatFileSystemM63054e.getNeedSendLeftData();
                    FatFsBluetoothImp.this.m63050b(bluetoothDevice2, offset + length, needSendLeftData);
                } else {
                    boolean zM63047a = FatFsBluetoothImp.this.m63047a(offset);
                    FatFsBluetoothImp fatFsBluetoothImp = FatFsBluetoothImp.this;
                    if (zM63047a) {
                        fatFsBluetoothImp.m63036a(bluetoothDevice2);
                    } else {
                        fatFsBluetoothImp.m63037a(bluetoothDevice2, 1);
                    }
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDeviceModify", "onErrCode ---> " + baseError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m63042a(BluetoothDevice bluetoothDevice, int i10, byte[] bArr) {
        int iM63048b = m63048b(bluetoothDevice);
        if (iM63048b == 0) {
            m63044a(bluetoothDevice, "handleWriteFatData", "mtu is 0.");
            return;
        }
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e != null && !fatFileSystemM63054e.writeBufferIsEmpty()) {
            int i11 = 0;
            if (bArr.length > iM63048b) {
                byte[] bArr2 = new byte[iM63048b];
                System.arraycopy(bArr, 0, bArr2, 0, iM63048b);
                i11 = 1;
                bArr = bArr2;
            }
            m63040a(bluetoothDevice, i11, i10, bArr);
            return;
        }
        m63044a(bluetoothDevice, "handleWriteFatData", "FatFs is null or write buffer is empty.");
    }

    /* JADX INFO: renamed from: a */
    public final void m63043a(BluetoothDevice bluetoothDevice, String str) {
        JL_Log.m62994w(f65695e, "updateWriteFailed", "device : " + bluetoothDevice + ", " + str);
        m63051b(bluetoothDevice, false);
    }

    /* JADX INFO: renamed from: a */
    public final void m63044a(BluetoothDevice bluetoothDevice, String str, String str2) {
        m63043a(bluetoothDevice, RcspUtil.formatString("(%s) ---> %s", str, str2));
    }

    /* JADX INFO: renamed from: a */
    public final void m63040a(BluetoothDevice bluetoothDevice, int i10, int i11, byte[] bArr) {
        JL_Log.m62984d(f65695e, "writeDataToDevice", "device =" + RcspUtil.printBtDeviceInfo(bluetoothDevice) + ", offset = " + i11 + ", flag = " + i10);
        this.f65696a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashWriteDataCmd(i10, i11, bArr), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.3
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                FatFileSystem fatFileSystemM63054e = FatFsBluetoothImp.this.m63054e(bluetoothDevice2);
                if (fatFileSystemM63054e == null || fatFileSystemM63054e.writeBufferIsEmpty()) {
                    FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDevice", "fatFs is null or write buffer is empty.");
                    return;
                }
                ExternalFlashIOCtrlParam param = externalFlashIOCtrlCmd.getParam();
                if (!(param instanceof WriteDataParam)) {
                    FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDevice", "No WriteDataParam.");
                    return;
                }
                WriteDataParam writeDataParam = (WriteDataParam) param;
                int length = writeDataParam.getData().length;
                JL_Log.m62984d(FatFsBluetoothImp.f65695e, "writeDataToDevice", RcspUtil.formatString("device = %s, ctrlCmd = %s, dataLen = %d", RcspUtil.printBtDeviceInfo(bluetoothDevice2), externalFlashIOCtrlCmd, Integer.valueOf(length)));
                fatFileSystemM63054e.callbackProgress(length);
                int offset = writeDataParam.getOffset();
                if (!writeDataParam.isFinalData()) {
                    int i12 = length + offset;
                    byte[] writeLeftData = fatFileSystemM63054e.getWriteLeftData();
                    JL_Log.m62990i(FatFsBluetoothImp.f65695e, "writeDataToDevice", RcspUtil.formatString("oldOffset = %d, offset = %d", Integer.valueOf(offset), Integer.valueOf(i12)));
                    FatFsBluetoothImp.this.m63042a(bluetoothDevice2, i12, writeLeftData);
                    return;
                }
                boolean zM63047a = FatFsBluetoothImp.this.m63047a(offset);
                FatFsBluetoothImp fatFsBluetoothImp = FatFsBluetoothImp.this;
                if (zM63047a) {
                    fatFsBluetoothImp.m63036a(bluetoothDevice2);
                } else {
                    fatFsBluetoothImp.m63037a(bluetoothDevice2, 0);
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                FatFsBluetoothImp.this.m63044a(bluetoothDevice2, "writeDataToDevice", RcspUtil.formatString("device = %s, error = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), baseError));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m63041a(BluetoothDevice bluetoothDevice, int i10, short s10, OnOperationCallback<WriteDataResultResponse> onOperationCallback) {
        this.f65696a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashQueryWriteResultCmd(i10, s10), new CustomRcspActionCallback("queryWriteDataResult", onOperationCallback, new IHandleResult<WriteDataResultResponse, ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.5
            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public WriteDataResultResponse handleResult(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd.getStatus() != 0) {
                    return null;
                }
                ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                if (response instanceof WriteDataResultResponse) {
                    return (WriteDataResultResponse) response;
                }
                return null;
            }

            @Override // com.jieli.jl_rcsp.interfaces.IHandleResult
            public int hasResult(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                if (externalFlashIOCtrlCmd.getStatus() != 0) {
                    return externalFlashIOCtrlCmd.getStatus();
                }
                ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                if (response == null) {
                    return -1;
                }
                return response.getResult();
            }
        }));
    }

    /* JADX INFO: renamed from: a */
    public final void m63037a(final BluetoothDevice bluetoothDevice, final int i10) {
        short crc16;
        final FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            m63044a(bluetoothDevice, "queryWriteDataResult", "No Fat File System.");
            return;
        }
        int i11 = 0;
        if (i10 == 1) {
            crc16 = CryptoUtil.CRC16(fatFileSystemM63054e.getNeedWriteData(), (short) 0);
            i11 = 1;
        } else {
            crc16 = fatFileSystemM63054e.getCrc16();
        }
        JL_Log.m62990i(f65695e, "queryWriteDataResult", RcspUtil.formatString("version = %d, crc16 = %d(0x%X), flag = %d.", Integer.valueOf(i10), Short.valueOf(crc16), Short.valueOf(crc16), Integer.valueOf(i11)));
        m63041a(bluetoothDevice, i11, crc16, new OnOperationCallback<WriteDataResultResponse>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.7
            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onFailed(BaseError baseError) {
                FatFsBluetoothImp.this.m63044a(bluetoothDevice, "queryWriteDataResult", "onErrCode ---> " + baseError);
            }

            @Override // com.jieli.jl_rcsp.interfaces.OnOperationCallback
            public void onSuccess(WriteDataResultResponse writeDataResultResponse) {
                if (i10 == 1) {
                    fatFileSystemM63054e.setNeedWriteData(writeDataResultResponse.getLeftSize());
                }
                FatFsBluetoothImp.this.m63051b(bluetoothDevice, true);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m63036a(BluetoothDevice bluetoothDevice) {
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            m63044a(bluetoothDevice, "checkWriteDataResult", "No Fat File System.");
            return;
        }
        WatchCacheManager.WatchCache watchCacheByDevice = this.f65699d.getWatchCacheByDevice(bluetoothDevice);
        if (watchCacheByDevice == null) {
            m63044a(bluetoothDevice, "checkWriteDataResult", "No write data cache.");
            return;
        }
        watchCacheByDevice.setNeedCheckReadData(true);
        fatFileSystemM63054e.createReadBuffer(watchCacheByDevice.getWriteLen());
        m63038a(bluetoothDevice, watchCacheByDevice.getWriteOffset(), watchCacheByDevice.getWriteLen());
    }

    /* JADX INFO: renamed from: a */
    public final void m63038a(BluetoothDevice bluetoothDevice, int i10, int i11) {
        int iM63053d = m63053d(bluetoothDevice);
        if (iM63053d == 0) {
            iM63053d = m63048b(bluetoothDevice);
        }
        if (iM63053d == 0) {
            JL_Log.m62994w(f65695e, "handleReadData", "mtu is 0.");
            m63046a(bluetoothDevice, false, new byte[0]);
            return;
        }
        JL_Log.m62984d(f65695e, "handleReadData", "offset = " + i10 + ", size = " + i11);
        if (i11 <= iM63053d) {
            m63039a(bluetoothDevice, 0, i10, i11);
        } else {
            m63039a(bluetoothDevice, 1, i10, iM63053d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m63039a(BluetoothDevice bluetoothDevice, int i10, int i11, int i12) {
        JL_Log.m62984d(f65695e, "readDataFromDevice", RcspUtil.formatString("device = %s, flag = %d, offset=%d, size=%s", RcspUtil.printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
        this.f65696a.sendRcspCommand(bluetoothDevice, CommandBuilder.buildExternalFlashReadDataCmd(i10, i11, i12), new RcspCommandCallback<ExternalFlashIOCtrlCmd>() { // from class: com.jieli.jl_rcsp.watch.fatfs.FatFsBluetoothImp.8
            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice2, ExternalFlashIOCtrlCmd externalFlashIOCtrlCmd) {
                FatFileSystem fatFileSystemM63054e = FatFsBluetoothImp.this.m63054e(bluetoothDevice2);
                if (fatFileSystemM63054e == null || fatFileSystemM63054e.readBufferIsEmpty()) {
                    String str = FatFsBluetoothImp.f65695e;
                    StringBuilder sb2 = new StringBuilder("fatfs = ");
                    sb2.append(fatFileSystemM63054e);
                    sb2.append(", readBufferIsEmpty : ");
                    sb2.append(fatFileSystemM63054e != null && fatFileSystemM63054e.readBufferIsEmpty());
                    JL_Log.m62994w(str, "readDataFromDevice", sb2.toString());
                    FatFsBluetoothImp.this.m63046a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                ExternalFlashIOCtrlResponse response = externalFlashIOCtrlCmd.getResponse();
                if (response == null) {
                    JL_Log.m62994w(FatFsBluetoothImp.f65695e, "readDataFromDevice", "No response.");
                    FatFsBluetoothImp.this.m63046a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                JL_Log.m62984d(FatFsBluetoothImp.f65695e, "readDataFromDevice", RcspUtil.formatString("device = %s, ctrlCmd = %s", RcspUtil.printBtDeviceInfo(bluetoothDevice2), externalFlashIOCtrlCmd));
                int status = externalFlashIOCtrlCmd.getStatus();
                int result = response.getResult();
                if (status != 0 || result != 0) {
                    JL_Log.m62990i(FatFsBluetoothImp.f65695e, "readDataFromDevice", RcspUtil.formatString("Device reply bad status(%d). result : %d.", Integer.valueOf(status), Integer.valueOf(result)));
                    FatFsBluetoothImp.this.m63046a(bluetoothDevice2, false, new byte[0]);
                    return;
                }
                ReadDataParam readDataParam = (ReadDataParam) externalFlashIOCtrlCmd.getParam();
                byte[] responseData = response.getResponseData();
                int offset = readDataParam.getOffset();
                if (responseData != null && responseData.length > 0) {
                    fatFileSystemM63054e.putDataInReadBuff(responseData);
                    offset += responseData.length;
                }
                if (readDataParam.isFinalData()) {
                    FatFsBluetoothImp.this.m63046a(bluetoothDevice2, true, fatFileSystemM63054e.getReadBuffer());
                } else {
                    FatFsBluetoothImp.this.m63038a(bluetoothDevice2, offset, fatFileSystemM63054e.getReadLeftSize());
                }
            }

            @Override // com.jieli.jl_rcsp.interfaces.rcsp.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                JL_Log.m62994w(FatFsBluetoothImp.f65695e, "readDataFromDevice", "onErrCode ---> " + baseError);
                FatFsBluetoothImp.this.m63046a(bluetoothDevice2, false, new byte[0]);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m63045a(BluetoothDevice bluetoothDevice, boolean z10) {
        FatFileSystem fatFileSystemM63054e = m63054e(bluetoothDevice);
        if (fatFileSystemM63054e == null) {
            return;
        }
        fatFileSystemM63054e.updateFlagStatus(z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m63047a(int i10) {
        return WatchConstant.ENABLE_WRITE_DATA_CHECK && i10 >= 8192 && i10 <= 16384;
    }
}
