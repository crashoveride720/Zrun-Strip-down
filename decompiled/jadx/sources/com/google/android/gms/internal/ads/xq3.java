package com.google.android.gms.internal.ads;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import p002a1.C0064c;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class xq3 implements qq3 {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f59847a;

    /* JADX INFO: renamed from: b */
    public final String f59848b;

    /* JADX INFO: renamed from: c */
    public final long f59849c;

    public xq3(ExecutorService executorService, String str, long j10) {
        this.f59847a = executorService;
        this.f59848b = str;
        this.f59849c = j10;
    }

    @Override // com.google.android.gms.internal.ads.qq3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo54795a(String str, byte[] bArr, String str2) {
        return m57944d(str, true, bArr, "application/x-protobuf");
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object m57942b(final String str, final boolean z10, final String str2, final byte[] bArr, final C0064c.a aVar) {
        this.f59847a.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.tq3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f57135a.m57943c(str, aVar, z10, str2, bArr);
            }
        });
        return "";
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceFutureC16850n m57944d(final String str, final boolean z10, final byte[] bArr, final String str2) {
        return C0064c.m261a(new C0064c.c() { // from class: com.google.android.gms.internal.ads.uq3
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo138a(C0064c.a aVar) {
                return this.f58043a.m57942b(str, z10, str2, bArr, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final /* synthetic */ void m57943c(String str, C0064c.a aVar, boolean z10, String str2, byte[] bArr) {
        Throwable th2;
        SocketTimeoutException e10;
        final HttpURLConnection httpURLConnection;
        byte[] byteArray;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
                try {
                    Objects.requireNonNull(httpURLConnection);
                    aVar.m262a(new Runnable() { // from class: com.google.android.gms.internal.ads.vq3
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            httpURLConnection.disconnect();
                        }
                    }, this.f59847a);
                    httpURLConnection.setRequestProperty("User-Agent", this.f59848b);
                    int i10 = (int) this.f59849c;
                    httpURLConnection.setConnectTimeout(i10);
                    httpURLConnection.setReadTimeout(i10);
                    if (z10) {
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestMethod("POST");
                        if (str2 != null) {
                            httpURLConnection.setRequestProperty("Content-Type", str2);
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                        try {
                            bufferedOutputStream.write(bArr);
                            bufferedOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                bufferedOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    InputStream inputStream = responseCode < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            if (inputStream == null) {
                                byteArray = new byte[0];
                                byteArrayOutputStream.close();
                            } else {
                                byte[] bArr2 = new byte[4096];
                                while (true) {
                                    int i11 = inputStream.read(bArr2);
                                    if (i11 == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr2, 0, i11);
                                    }
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                inputStream.close();
                            }
                            aVar.m264c(new wq3(responseCode, byteArray));
                        } catch (Throwable th5) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                            throw th5;
                        }
                    } catch (Throwable th7) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th8) {
                                th7.addSuppressed(th8);
                            }
                        }
                        throw th7;
                    }
                } catch (SocketTimeoutException e11) {
                    e10 = e11;
                    httpURLConnection2 = httpURLConnection;
                    String message = e10.getMessage();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 9);
                    sb2.append("Timeout: ");
                    sb2.append(message);
                    aVar.m267f(new TimeoutException(sb2.toString()));
                    httpURLConnection = httpURLConnection2;
                } catch (Throwable th9) {
                    th2 = th9;
                    httpURLConnection2 = httpURLConnection;
                    aVar.m267f(th2);
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th10) {
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th10;
            }
        } catch (SocketTimeoutException e12) {
            e10 = e12;
        } catch (Throwable th11) {
            th2 = th11;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.google.android.gms.internal.ads.qq3
    /* JADX INFO: renamed from: h */
    public final InterfaceFutureC16850n mo54796h(String str) {
        return m57944d(str, false, new byte[0], null);
    }
}
