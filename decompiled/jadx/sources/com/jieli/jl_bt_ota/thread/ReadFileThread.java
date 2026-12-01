package com.jieli.jl_bt_ota.thread;

import android.os.Handler;
import android.os.Looper;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.util.FileUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ReadFileThread extends Thread {

    /* JADX INFO: renamed from: d */
    private static final String f64604d = "ReadFileThread";

    /* JADX INFO: renamed from: a */
    private final String f64605a;

    /* JADX INFO: renamed from: b */
    private final IActionCallback<byte[]> f64606b;

    /* JADX INFO: renamed from: c */
    private final Handler f64607c;

    public ReadFileThread(String str, IActionCallback<byte[]> iActionCallback) {
        super(f64604d);
        this.f64607c = new Handler(Looper.getMainLooper());
        this.f64605a = str;
        this.f64606b = iActionCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62123a(byte[] bArr) {
        IActionCallback<byte[]> iActionCallback = this.f64606b;
        if (iActionCallback != null) {
            iActionCallback.onSuccess(bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m62124b(final BaseError baseError) {
        if (baseError == null) {
            return;
        }
        this.f64607c.post(new Runnable() { // from class: com.jieli.jl_bt_ota.thread.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f64615a.m62121a(baseError);
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.f64607c.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        ?? r10;
        Throwable th2;
        FileInputStream fileInputStream;
        FileNotFoundException e10;
        String str = f64604d;
        JL_Log.m62334d(str, str, "file path : " + this.f64605a);
        if (!FileUtil.checkFileExist(this.f64605a)) {
            m62124b(OTAError.buildError(4097, "File path does not exist."));
            return;
        }
        ?? e11 = 0;
        e11 = 0;
        try {
            try {
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(this.f64605a);
                    try {
                        byte[] bArr = new byte[fileInputStream2.available()];
                        int i10 = fileInputStream2.read(bArr);
                        if (i10 >= 0) {
                            byte[] bArr2 = new byte[i10];
                            System.arraycopy(bArr, 0, bArr2, 0, i10);
                            m62126b(bArr2);
                        } else {
                            m62124b(OTAError.buildError(ErrorCode.SUB_ERR_DATA_NOT_FOUND));
                        }
                        fileInputStream2.close();
                    } catch (FileNotFoundException e12) {
                        e10 = e12;
                        fileInputStream = fileInputStream2;
                        try {
                            e10.printStackTrace();
                            BaseError baseErrorBuildError = OTAError.buildError(ErrorCode.SUB_ERR_FILE_NOT_FOUND);
                            m62124b(baseErrorBuildError);
                            if (fileInputStream != null) {
                                fileInputStream.close();
                                e11 = baseErrorBuildError;
                            }
                        } catch (Throwable th3) {
                            FileInputStream fileInputStream3 = fileInputStream;
                            th = th3;
                            e11 = fileInputStream3;
                            Throwable th4 = th;
                            r10 = e11;
                            th2 = th4;
                            if (r10 != 0) {
                                throw th2;
                            }
                            try {
                                r10.close();
                                throw th2;
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                throw th2;
                            }
                        }
                    } catch (IOException e14) {
                        e = e14;
                        e11 = fileInputStream2;
                        e.printStackTrace();
                        m62124b(OTAError.buildError(ErrorCode.SUB_ERR_IO_EXCEPTION, e.getMessage()));
                        if (e11 != 0) {
                            e11.close();
                            e11 = e11;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        r10 = fileInputStream2;
                        if (r10 != 0) {
                            throw th2;
                        }
                        r10.close();
                        throw th2;
                    }
                } catch (IOException e15) {
                    e11 = e15;
                    e11.printStackTrace();
                }
            } catch (FileNotFoundException e16) {
                fileInputStream = null;
                e10 = e16;
            } catch (IOException e17) {
                e = e17;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m62121a(BaseError baseError) {
        IActionCallback<byte[]> iActionCallback = this.f64606b;
        if (iActionCallback != null) {
            iActionCallback.onError(baseError);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m62126b(final byte[] bArr) {
        this.f64607c.post(new Runnable() { // from class: com.jieli.jl_bt_ota.thread.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f64617a.m62123a(bArr);
            }
        });
    }
}
