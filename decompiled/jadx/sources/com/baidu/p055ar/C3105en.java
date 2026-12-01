package com.baidu.p055ar;

import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.en */
/* JADX INFO: loaded from: classes.dex */
class C3105en implements InterfaceRunnableC3114ew {
    private Object mLock;

    /* JADX INFO: renamed from: oe */
    private IProgressCallback f14803oe;

    /* JADX INFO: renamed from: rC */
    private C3109er f14804rC;

    /* JADX INFO: renamed from: rD */
    private HttpURLConnection f14805rD;

    /* JADX INFO: renamed from: rE */
    private C3111et f14806rE;

    /* JADX INFO: renamed from: rx */
    private InterfaceC3120fa f14807rx;

    /* JADX INFO: renamed from: rz */
    private volatile boolean f14808rz;

    public C3105en(C3109er c3109er, InterfaceC3120fa interfaceC3120fa) {
        this.mLock = new Object();
        this.f14808rz = false;
        this.f14804rC = c3109er;
        this.f14807rx = interfaceC3120fa;
        this.f14805rD = null;
        this.f14806rE = null;
    }

    @Override // com.baidu.p055ar.InterfaceRunnableC3114ew
    public void cancel() {
        if (this.f14808rz) {
            return;
        }
        this.f14807rx = null;
        this.f14803oe = null;
        synchronized (this.mLock) {
            this.f14808rz = true;
        }
    }

    @Override // com.baidu.p055ar.InterfaceRunnableC3114ew
    /* JADX INFO: renamed from: dH */
    public C3111et mo13662dH() {
        return this.f14806rE;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x0104  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107 A[LOOP:4: B:64:0x0105->B:65:0x0107, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: dJ */
    public C3111et m13666dJ() throws Throwable {
        int length;
        InputStream[] inputStreamArrMo13664dI;
        InterfaceC3113ev interfaceC3113ev;
        synchronized (this.mLock) {
            try {
                ?? r10 = 0;
                r10 = 0;
                r10 = 0;
                if (this.f14808rz) {
                    return null;
                }
                int i10 = 0;
                try {
                    try {
                        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f14804rC.url.openConnection();
                        this.f14805rD = httpURLConnection;
                        httpURLConnection.setConnectTimeout(this.f14804rC.f14824rT.f14828rX);
                        this.f14805rD.setReadTimeout(this.f14804rC.f14824rT.f14829rY);
                        this.f14805rD.setUseCaches(this.f14804rC.f14824rT.f14830rZ);
                        this.f14805rD.setRequestMethod(this.f14804rC.method);
                        Map<String, String> map = this.f14804rC.f14825rU;
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                this.f14805rD.setRequestProperty(entry.getKey(), entry.getValue());
                            }
                        }
                        if (!"POST".equals(this.f14804rC.method) || (interfaceC3113ev = this.f14804rC.f14826rV) == null) {
                            inputStreamArrMo13664dI = null;
                        } else {
                            int size = interfaceC3113ev.getSize();
                            inputStreamArrMo13664dI = this.f14804rC.f14826rV.mo13664dI();
                            if (inputStreamArrMo13664dI != null) {
                                try {
                                    if (inputStreamArrMo13664dI.length > 0) {
                                        this.f14805rD.setDoOutput(true);
                                        OutputStream outputStream = this.f14805rD.getOutputStream();
                                        byte[] bArr = new byte[1024];
                                        int i11 = 0;
                                        for (InputStream inputStream : inputStreamArrMo13664dI) {
                                            while (true) {
                                                int i12 = inputStream.read(bArr);
                                                if (i12 != -1) {
                                                    outputStream.write(bArr, 0, i12);
                                                    IProgressCallback iProgressCallback = this.f14803oe;
                                                    if (iProgressCallback != null) {
                                                        i11 += i12;
                                                        iProgressCallback.onProgress(i11, size);
                                                    }
                                                }
                                            }
                                        }
                                        outputStream.flush();
                                        r10 = outputStream;
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    HttpURLConnection httpURLConnection2 = this.f14805rD;
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    throw new HttpException(e);
                                }
                            }
                        }
                        C3111et c3111et = new C3111et(this.f14805rD, this.f14804rC.f14823rS);
                        this.f14806rE = c3111et;
                        if (r10 != 0) {
                            C3112eu.closeQuietly(r10);
                        }
                        if (inputStreamArrMo13664dI != null) {
                            int length2 = inputStreamArrMo13664dI.length;
                            while (i10 < length2) {
                                C3112eu.closeQuietly(inputStreamArrMo13664dI[i10]);
                                i10++;
                            }
                        }
                        return c3111et;
                    } catch (Throwable th2) {
                        th = th2;
                        if (0 != 0) {
                            C3112eu.closeQuietly(null);
                        }
                        if (0 != 0) {
                            length = r10.length;
                            while (i10 < length) {
                                C3112eu.closeQuietly(r10[i10]);
                                i10++;
                            }
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        C3112eu.closeQuietly(null);
                    }
                    if (0 != 0) {
                        length = r10.length;
                        while (i10 < length) {
                            C3112eu.closeQuietly(r10[i10]);
                            i10++;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z10;
        HttpException e10;
        boolean z11;
        HttpURLConnection httpURLConnection;
        InterfaceC3120fa interfaceC3120fa;
        InterfaceC3120fa interfaceC3120fa2;
        try {
            try {
                C3111et c3111etM13666dJ = m13666dJ();
                try {
                    try {
                        synchronized (this.mLock) {
                            try {
                                z10 = this.f14808rz;
                                if (!z10 && (interfaceC3120fa2 = this.f14807rx) != null) {
                                    try {
                                        interfaceC3120fa2.mo13235a(c3111etM13666dJ);
                                    } catch (HttpException e11) {
                                        e10 = e11;
                                        z11 = true;
                                        if (!z10 && !z11 && (interfaceC3120fa = this.f14807rx) != null) {
                                            interfaceC3120fa.mo13234a(e10);
                                        }
                                        httpURLConnection = this.f14805rD;
                                        if (httpURLConnection == null) {
                                            return;
                                        }
                                    }
                                }
                                httpURLConnection = this.f14805rD;
                                if (httpURLConnection == null) {
                                    return;
                                }
                                httpURLConnection.disconnect();
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                    } catch (HttpException e12) {
                        z11 = false;
                        e10 = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (HttpException e13) {
                z10 = false;
                e10 = e13;
                z11 = false;
            }
        } catch (Throwable th4) {
            HttpURLConnection httpURLConnection2 = this.f14805rD;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th4;
        }
    }

    public void setProgressCallback(IProgressCallback iProgressCallback) {
        this.f14803oe = iProgressCallback;
    }

    public C3105en(C3109er c3109er) {
        this(c3109er, null);
    }
}
