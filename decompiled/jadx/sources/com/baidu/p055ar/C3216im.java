package com.baidu.p055ar;

import android.content.Context;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Scanner;

/* JADX INFO: renamed from: com.baidu.ar.im */
/* JADX INFO: loaded from: classes.dex */
public class C3216im extends ArrayList<C3213ij> {

    /* JADX INFO: renamed from: of */
    private WeakReference<Context> f15251of;

    /* JADX INFO: renamed from: tA */
    private boolean f15252tA = false;

    /* JADX INFO: renamed from: yY */
    private String f15253yY;

    /* JADX INFO: renamed from: yZ */
    private int f15254yZ;

    /* JADX INFO: renamed from: za */
    private int f15255za;

    public C3216im(Context context, String str, int i10, int i11) {
        this.f15251of = new WeakReference<>(context);
        this.f15254yZ = i10;
        this.f15253yY = str;
        this.f15255za = i11;
    }

    /* JADX INFO: renamed from: a */
    private void m14182a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: fY */
    private void m14183fY() throws Throwable {
        Context context;
        Throwable th2;
        FileInputStream fileInputStreamOpenFileInput;
        Exception e10;
        Scanner scanner;
        Exception e11;
        C3213ij c3213ijM14145bG;
        if (this.f15255za > 0 && (context = this.f15251of.get()) != null && context.getFileStreamPath(this.f15253yY).exists()) {
            Closeable closeable = null;
            try {
                fileInputStreamOpenFileInput = context.openFileInput(this.f15253yY);
                try {
                    scanner = new Scanner(fileInputStreamOpenFileInput, DataUtil.UTF8);
                    while (scanner.hasNextLine()) {
                        try {
                            try {
                                String strNextLine = scanner.nextLine();
                                if (strNextLine != null && !strNextLine.isEmpty() && (c3213ijM14145bG = C3213ij.m14145bG(strNextLine)) != null) {
                                    add(c3213ijM14145bG);
                                }
                            } catch (Exception e12) {
                                e11 = e12;
                                e11.printStackTrace();
                            }
                        } catch (Throwable th3) {
                            Closeable closeable2 = scanner;
                            th2 = th3;
                            closeable = closeable2;
                            m14182a(fileInputStreamOpenFileInput);
                            m14182a(closeable);
                            throw th2;
                        }
                    }
                } catch (Exception e13) {
                    e10 = e13;
                    Exception exc = e10;
                    scanner = null;
                    e11 = exc;
                    e11.printStackTrace();
                    m14182a(fileInputStreamOpenFileInput);
                    m14182a(scanner);
                } catch (Throwable th4) {
                    th2 = th4;
                    m14182a(fileInputStreamOpenFileInput);
                    m14182a(closeable);
                    throw th2;
                }
            } catch (Exception e14) {
                e10 = e14;
                fileInputStreamOpenFileInput = null;
            } catch (Throwable th5) {
                th2 = th5;
                fileInputStreamOpenFileInput = null;
            }
            m14182a(fileInputStreamOpenFileInput);
            m14182a(scanner);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m14184N(int i10) {
        if (i10 > 0) {
            C3213ij[] c3213ijArr = new C3213ij[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                c3213ijArr[i11] = get(i11);
            }
            removeRange(0, i10);
            C3213ij.m14143a(c3213ijArr);
        }
    }

    /* JADX INFO: renamed from: fX */
    public void m14185fX() throws Throwable {
        if (this.f15252tA) {
            return;
        }
        m14183fY();
        this.f15252tA = true;
    }

    public void flush() {
        Context context;
        if (this.f15255za > 0 && (context = this.f15251of.get()) != null) {
            int size = size();
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    fileOutputStreamOpenFileOutput = context.openFileOutput(this.f15253yY, 0);
                    if (size > 0) {
                        int i10 = this.f15255za;
                        if (size > i10) {
                            size = i10;
                        }
                        for (int i11 = 0; i11 < size; i11++) {
                            fileOutputStreamOpenFileOutput.write((C3213ij.m14144b((C3213ij) get(i11)) + "\n").getBytes(DataUtil.UTF8));
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            } finally {
                m14182a(fileOutputStreamOpenFileOutput);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m14186k(C3213ij c3213ij) {
        if (size() < this.f15254yZ) {
            add(c3213ij);
        }
    }
}
