package com.jieli.jl_fatfs.tool;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.jieli.jl_fatfs.interfaces.OnFatFsOpResultListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ReadFileThread extends Thread {

    /* JADX INFO: renamed from: d */
    public static final String f64821d = "ReadFileThread";

    /* JADX INFO: renamed from: a */
    public final String f64822a;

    /* JADX INFO: renamed from: b */
    public final OnFatFsOpResultListener<byte[]> f64823b;

    /* JADX INFO: renamed from: c */
    public final Handler f64824c = new Handler(Looper.getMainLooper());

    public ReadFileThread(String str, OnFatFsOpResultListener<byte[]> onFatFsOpResultListener) {
        this.f64822a = str;
        this.f64823b = onFatFsOpResultListener;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m62381a(byte[] bArr) {
        OnFatFsOpResultListener<byte[]> onFatFsOpResultListener = this.f64823b;
        if (onFatFsOpResultListener != null) {
            onFatFsOpResultListener.onResult(bArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62382b(final byte[] bArr) {
        this.f64824c.post(new Runnable() { // from class: zh.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f103006a.m62381a(bArr);
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        this.f64824c.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileInputStream] */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        IOException e10;
        FileInputStream fileInputStream;
        Log.d("ReadFileThread", "mUpgradeFilePath : " + this.f64822a);
        File file = new File(this.f64822a);
        FileInputStream fileInputStream2 = null;
        if (file.exists()) {
            ?? IsFile = file.isFile();
            try {
                try {
                    if (IsFile != 0) {
                        try {
                            fileInputStream = new FileInputStream(this.f64822a);
                            try {
                                byte[] bArr = new byte[fileInputStream.available()];
                                int i10 = fileInputStream.read(bArr);
                                if (i10 > 0) {
                                    byte[] bArr2 = new byte[i10];
                                    System.arraycopy(bArr, 0, bArr2, 0, i10);
                                    m62382b(bArr2);
                                }
                                fileInputStream.close();
                                return;
                            } catch (FileNotFoundException e11) {
                                e = e11;
                                try {
                                    e.printStackTrace();
                                    Log.w(f64821d, "file not found");
                                    m62382b(null);
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream2 = fileInputStream;
                                    IsFile = fileInputStream2;
                                    if (IsFile != 0) {
                                        try {
                                            IsFile.close();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                    throw th;
                                }
                            } catch (IOException e13) {
                                e10 = e13;
                                e10.printStackTrace();
                                Log.w(f64821d, "error : " + e10.getMessage());
                                m62382b(null);
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                    return;
                                }
                                return;
                            }
                        } catch (FileNotFoundException e14) {
                            e = e14;
                            fileInputStream = null;
                        } catch (IOException e15) {
                            e10 = e15;
                            fileInputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            IsFile = fileInputStream2;
                            if (IsFile != 0) {
                                IsFile.close();
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (IOException e16) {
                e16.printStackTrace();
                return;
            }
        }
        Log.w(f64821d, "file path not exist.");
        m62382b(null);
    }
}
