package com.jieli.jl_bt_ota.thread;

import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.BluetoothOTAConfigure;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.FileUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class OtaDataCache {

    /* JADX INFO: renamed from: a */
    private final String f64598a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    private ExecutorService f64599b;

    /* JADX INFO: renamed from: c */
    private byte[] f64600c;

    /* JADX INFO: renamed from: d */
    private RandomAccessFile f64601d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62115a(int i10, int i11, IActionCallback iActionCallback) {
        try {
            byte[] bArr = new byte[i10];
            this.f64601d.seek(i11);
            int i12 = this.f64601d.read(bArr);
            if (i12 != i10) {
                CommonUtil.callbackError(this.f64598a, "readOtaData", iActionCallback, OTAError.buildError(16388, CommonUtil.formatString("Can not read file data by RandomAccessFile. offset = %d, len = %d, read data size = %d, file data length = %d.", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i12), Long.valueOf(this.f64601d.length()))));
            } else if (iActionCallback != null) {
                iActionCallback.onSuccess(Arrays.copyOfRange(bArr, 0, i12));
            }
        } catch (IOException e10) {
            CommonUtil.callbackError(this.f64598a, "readOtaData", iActionCallback, OTAError.buildError(ErrorCode.SUB_ERR_IO_EXCEPTION, "Failed to read data. " + e10.getMessage()));
        }
    }

    public void init(BluetoothOTAConfigure bluetoothOTAConfigure, IActionCallback<Boolean> iActionCallback) {
        if (bluetoothOTAConfigure == null) {
            CommonUtil.callbackError(this.f64598a, "init", iActionCallback, OTAError.buildError(4097, "BluetoothOTAConfigure is null."));
            return;
        }
        String firmwareFilePath = bluetoothOTAConfigure.getFirmwareFilePath();
        JL_Log.m62334d(this.f64598a, "init", "ota file path : " + firmwareFilePath);
        if (FileUtil.checkFileExist(firmwareFilePath)) {
            m62118a(firmwareFilePath, iActionCallback);
            return;
        }
        byte[] firmwareFileData = bluetoothOTAConfigure.getFirmwareFileData();
        if (firmwareFileData == null || firmwareFileData.length <= 0) {
            CommonUtil.callbackError(this.f64598a, "init", iActionCallback, OTAError.buildError(ErrorCode.SUB_ERR_DATA_NOT_FOUND));
            return;
        }
        this.f64600c = firmwareFileData;
        JL_Log.m62334d(this.f64598a, "init", "ota data size : " + firmwareFileData.length);
        if (iActionCallback != null) {
            iActionCallback.onSuccess(Boolean.TRUE);
        }
    }

    public void readOtaData(final int i10, final int i11, final IActionCallback<byte[]> iActionCallback) {
        ExecutorService executorService;
        if (i10 >= 0 && i11 >= 0) {
            byte[] bArr = this.f64600c;
            if (bArr != null && bArr.length > 0) {
                byte[] bArr2 = new byte[i11];
                if (i10 + i11 > bArr.length) {
                    CommonUtil.callbackError(this.f64598a, "readOtaData", iActionCallback, OTAError.buildError(16388, CommonUtil.formatString("Can not read file data by Buffer. offset = %d, len = %d, file data length = %d.", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(this.f64600c.length))));
                    return;
                }
                System.arraycopy(bArr, i10, bArr2, 0, i11);
                if (iActionCallback != null) {
                    iActionCallback.onSuccess(bArr2);
                    return;
                }
                return;
            }
            if (this.f64601d != null && (executorService = this.f64599b) != null && !executorService.isShutdown()) {
                this.f64599b.execute(new Runnable() { // from class: com.jieli.jl_bt_ota.thread.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f64608a.m62115a(i11, i10, iActionCallback);
                    }
                });
                return;
            }
        }
        CommonUtil.callbackError(this.f64598a, "readOtaData", iActionCallback, OTAError.buildError(4097, CommonUtil.formatString("Can not read file data. offset = %d, len = %d.", Integer.valueOf(i10), Integer.valueOf(i11))));
    }

    public void release() {
        ExecutorService executorService = this.f64599b;
        if (executorService != null && !executorService.isShutdown()) {
            this.f64599b.shutdownNow();
            this.f64599b = null;
        }
        if (this.f64600c != null) {
            this.f64600c = null;
            System.gc();
        }
        RandomAccessFile randomAccessFile = this.f64601d;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            } finally {
                this.f64601d = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m62118a(String str, final IActionCallback<Boolean> iActionCallback) {
        final File file = new File(str);
        if (file.exists() && file.isFile()) {
            ExecutorService executorService = this.f64599b;
            if (executorService == null || executorService.isShutdown()) {
                this.f64599b = Executors.newSingleThreadExecutor();
            }
            long length = file.length();
            long j10 = BluetoothOTAManager.FILE_CACHE_DATA_LIMIT;
            ExecutorService executorService2 = this.f64599b;
            if (length <= j10) {
                executorService2.execute(new ReadFileThread(str, new IActionCallback<byte[]>() { // from class: com.jieli.jl_bt_ota.thread.OtaDataCache.1
                    @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                    public void onError(BaseError baseError) {
                        CommonUtil.callbackError(OtaDataCache.this.f64598a, "readFile", iActionCallback, baseError);
                    }

                    @Override // com.jieli.jl_bt_ota.interfaces.IActionCallback
                    public void onSuccess(byte[] bArr) {
                        OtaDataCache.this.f64600c = bArr;
                        String str2 = OtaDataCache.this.f64598a;
                        StringBuilder sb2 = new StringBuilder("onSuccess, length = ");
                        sb2.append(bArr == null ? 0 : bArr.length);
                        JL_Log.m62338i(str2, "readFile", sb2.toString());
                        IActionCallback iActionCallback2 = iActionCallback;
                        if (iActionCallback2 != null) {
                            iActionCallback2.onSuccess(Boolean.TRUE);
                        }
                    }
                }));
                return;
            } else {
                executorService2.execute(new Runnable() { // from class: com.jieli.jl_bt_ota.thread.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f64612a.m62117a(file, iActionCallback);
                    }
                });
                return;
            }
        }
        CommonUtil.callbackError(this.f64598a, "readFile", iActionCallback, OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62117a(File file, IActionCallback iActionCallback) {
        try {
            this.f64601d = new RandomAccessFile(file, "r");
            if (iActionCallback != null) {
                iActionCallback.onSuccess(Boolean.TRUE);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            CommonUtil.callbackError(this.f64598a, "readFile", iActionCallback, OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND));
        }
    }
}
