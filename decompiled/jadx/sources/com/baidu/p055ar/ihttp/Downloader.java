package com.baidu.p055ar.ihttp;

import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3273ko;
import com.baidu.p055ar.InterfaceC3120fa;
import com.baidu.p055ar.callback.ICallbackWith;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public final class Downloader {

    /* JADX INFO: renamed from: nS */
    private String f15221nS;

    /* JADX INFO: renamed from: sh */
    private int f15222sh = 0;

    public Downloader(String str) {
        this.f15221nS = str;
    }

    /* JADX INFO: renamed from: a */
    private static void m14137a(InputStream inputStream, String str, int i10, IProgressCallback iProgressCallback) throws Throwable {
        BufferedInputStream bufferedInputStream;
        C3271km.m14484e(new File(str));
        byte[] bArr = new byte[8192];
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "rw");
            try {
                randomAccessFile2.seek(0L);
                bufferedInputStream = new BufferedInputStream(inputStream, 8192);
                int i11 = 0;
                while (true) {
                    try {
                        int i12 = bufferedInputStream.read(bArr, 0, 8192);
                        if (i12 == -1) {
                            C3273ko.closeQuietly(bufferedInputStream);
                            C3273ko.closeQuietly(randomAccessFile2);
                            return;
                        } else {
                            randomAccessFile2.write(bArr, 0, i12);
                            i11 += i12;
                            if (iProgressCallback != null) {
                                iProgressCallback.onProgress(i11, i10);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                        C3273ko.closeQuietly(bufferedInputStream);
                        C3273ko.closeQuietly(randomAccessFile);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }

    public static int getNetFileSize(String str) {
        return HttpFactory.newRequest().setUrl(str).setMethod("HEAD").execute().getContentLength();
    }

    public int download(String str, IProgressCallback iProgressCallback) throws Throwable {
        int fileSize = getFileSize();
        IHttpResponse iHttpResponseExecute = HttpFactory.newRequest().setUrl(this.f15221nS).setMethod("GET").execute();
        if (!iHttpResponseExecute.isSuccess()) {
            throw new HttpException(4, "下载失败");
        }
        m14137a(iHttpResponseExecute.getStream(), str, fileSize, iProgressCallback);
        return fileSize;
    }

    public IHttpRequest downloadAsync(final String str, final ICallbackWith<Integer> iCallbackWith, final ICallbackWith<Exception> iCallbackWith2, final IProgressCallback iProgressCallback) {
        IHttpRequest iHttpRequestNewRequest = HttpFactory.newRequest();
        iHttpRequestNewRequest.setUrl(this.f15221nS).setMethod("HEAD").enqueue(new InterfaceC3120fa() { // from class: com.baidu.ar.ihttp.Downloader.1
            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13235a(IHttpResponse iHttpResponse) throws Throwable {
                Downloader.this.f15222sh = iHttpResponse.getContentLength();
                try {
                    Downloader.this.download(str, iProgressCallback);
                    iCallbackWith.run(Integer.valueOf(Downloader.this.f15222sh));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    iCallbackWith2.run(e10);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3120fa
            /* JADX INFO: renamed from: a */
            public void mo13234a(HttpException httpException) {
                iCallbackWith2.run(httpException);
            }
        });
        return iHttpRequestNewRequest;
    }

    public int getFileSize() {
        if (this.f15222sh == 0) {
            this.f15222sh = getNetFileSize(this.f15221nS);
        }
        return this.f15222sh;
    }

    public IHttpRequest downloadAsync(String str, ICallbackWith<Integer> iCallbackWith, ICallbackWith<Exception> iCallbackWith2) {
        return downloadAsync(str, iCallbackWith, iCallbackWith2, null);
    }
}
