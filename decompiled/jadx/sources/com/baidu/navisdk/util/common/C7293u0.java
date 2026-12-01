package com.baidu.navisdk.util.common;

import android.content.Context;
import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import p272d2.AbstractC12945a;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.u0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7293u0 {
    /* JADX INFO: renamed from: a */
    public static boolean m38310a(AbstractC12945a abstractC12945a, AbstractC12945a abstractC12945a2, Context context) {
        if (context == null || !abstractC12945a.mo69845c()) {
            return false;
        }
        if (!abstractC12945a2.mo69845c()) {
            abstractC12945a2.m69848h().mo69843a(abstractC12945a.mo69847g());
        }
        AbstractC12945a[] abstractC12945aArrMo69852l = abstractC12945a.mo69852l();
        if (abstractC12945aArrMo69852l == null || abstractC12945aArrMo69852l.length == 0) {
            return false;
        }
        boolean z10 = true;
        for (int i10 = 0; i10 < abstractC12945aArrMo69852l.length; i10++) {
            if (abstractC12945aArrMo69852l[i10].mo69851k()) {
                AbstractC12945a abstractC12945a3 = abstractC12945aArrMo69852l[i10];
                String strMo69847g = abstractC12945a3.mo69847g();
                AbstractC12945a abstractC12945aM69846d = abstractC12945a2.m69846d(strMo69847g);
                if (abstractC12945aM69846d == null) {
                    abstractC12945aM69846d = abstractC12945a2.mo69844b(null, strMo69847g);
                }
                z10 = z10 && m38309a(abstractC12945a3.mo69849i(), abstractC12945aM69846d.mo69849i(), context);
            }
            if (abstractC12945aArrMo69852l[i10].mo69850j()) {
                AbstractC12945a abstractC12945a4 = abstractC12945aArrMo69852l[i10];
                String strMo69847g2 = abstractC12945a4.mo69847g();
                AbstractC12945a abstractC12945aM69846d2 = abstractC12945a2.m69846d(strMo69847g2);
                if (abstractC12945aM69846d2 == null) {
                    abstractC12945aM69846d2 = abstractC12945a2.mo69843a(strMo69847g2);
                }
                z10 = z10 && m38310a(abstractC12945a4, abstractC12945aM69846d2, context);
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38309a(Uri uri, Uri uri2, Context context) throws Throwable {
        Throwable th2;
        BufferedOutputStream bufferedOutputStream;
        if (context == null) {
            return false;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(context.getContentResolver().openInputStream(uri));
            try {
                bufferedOutputStream = new BufferedOutputStream(context.getContentResolver().openOutputStream(uri2));
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i10 = bufferedInputStream2.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                    bufferedOutputStream.flush();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    try {
                        bufferedOutputStream.close();
                        return true;
                    } catch (IOException e11) {
                        e11.printStackTrace();
                        return true;
                    }
                } catch (IOException unused) {
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th2 = th3;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e14) {
                            e14.printStackTrace();
                        }
                    }
                    if (bufferedOutputStream != null) {
                        try {
                            bufferedOutputStream.close();
                            throw th2;
                        } catch (IOException e15) {
                            e15.printStackTrace();
                            throw th2;
                        }
                    }
                    throw th2;
                }
            } catch (IOException unused2) {
                bufferedOutputStream = null;
            } catch (Throwable th4) {
                th2 = th4;
                bufferedOutputStream = null;
            }
        } catch (IOException unused3) {
            bufferedOutputStream = null;
        } catch (Throwable th5) {
            th2 = th5;
            bufferedOutputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: a */
    public static String m38308a(Uri uri, Context context) throws Throwable {
        int i10;
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        if (context == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(context.getContentResolver().openInputStream(uri));
                    try {
                        char[] cArr = new char[1024];
                        while (true) {
                            i10 = inputStreamReader.read(cArr);
                            if (i10 == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, i10);
                        }
                        inputStreamReader.close();
                        r10 = i10;
                    } catch (Exception e10) {
                        e = e10;
                        r10 = inputStreamReader;
                        e.printStackTrace();
                        if (r10 != 0) {
                            r10.close();
                            r10 = r10;
                        }
                        return sb2.toString();
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = inputStreamReader;
                        if (r10 != 0) {
                            try {
                                r10.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return sb2.toString();
    }
}
