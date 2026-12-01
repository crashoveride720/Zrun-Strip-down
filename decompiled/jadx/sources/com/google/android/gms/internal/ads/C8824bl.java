package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bl */
/* JADX INFO: loaded from: classes4.dex */
public final class C8824bl implements InterfaceC9305oj {

    /* JADX INFO: renamed from: a */
    public final Map f44513a;

    /* JADX INFO: renamed from: b */
    public long f44514b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8786al f44515c;

    /* JADX INFO: renamed from: d */
    public final int f44516d;

    public C8824bl(File file, int i10) {
        this.f44513a = new LinkedHashMap(16, 0.75f, true);
        this.f44514b = 0L;
        this.f44515c = new C9642xk(this, file);
        this.f44516d = 20971520;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m47042e(C9716zk c9716zk, long j10) throws IOException {
        long jM58719g = c9716zk.m58719g();
        if (j10 >= 0 && j10 <= jM58719g) {
            int i10 = (int) j10;
            if (i10 == j10) {
                byte[] bArr = new byte[i10];
                new DataInputStream(c9716zk).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 33 + String.valueOf(jM58719g).length());
        sb2.append("streamToBytes length=");
        sb2.append(j10);
        sb2.append(", maxLength=");
        sb2.append(jM58719g);
        throw new IOException(sb2.toString());
    }

    /* JADX INFO: renamed from: f */
    public static void m47043f(OutputStream outputStream, int i10) throws IOException {
        outputStream.write(i10 & 255);
        outputStream.write((i10 >> 8) & 255);
        outputStream.write((i10 >> 16) & 255);
        outputStream.write((i10 >> 24) & 255);
    }

    /* JADX INFO: renamed from: g */
    public static int m47044g(InputStream inputStream) throws IOException {
        return (m47049o(inputStream) << 24) | m47049o(inputStream) | (m47049o(inputStream) << 8) | (m47049o(inputStream) << 16);
    }

    /* JADX INFO: renamed from: i */
    public static void m47045i(OutputStream outputStream, long j10) throws IOException {
        outputStream.write((byte) j10);
        outputStream.write((byte) (j10 >>> 8));
        outputStream.write((byte) (j10 >>> 16));
        outputStream.write((byte) (j10 >>> 24));
        outputStream.write((byte) (j10 >>> 32));
        outputStream.write((byte) (j10 >>> 40));
        outputStream.write((byte) (j10 >>> 48));
        outputStream.write((byte) (j10 >>> 56));
    }

    /* JADX INFO: renamed from: j */
    public static long m47046j(InputStream inputStream) throws IOException {
        return (((long) m47049o(inputStream)) & 255) | ((((long) m47049o(inputStream)) & 255) << 8) | ((((long) m47049o(inputStream)) & 255) << 16) | ((((long) m47049o(inputStream)) & 255) << 24) | ((((long) m47049o(inputStream)) & 255) << 32) | ((((long) m47049o(inputStream)) & 255) << 40) | ((((long) m47049o(inputStream)) & 255) << 48) | ((((long) m47049o(inputStream)) & 255) << 56);
    }

    /* JADX INFO: renamed from: k */
    public static void m47047k(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        int length = bytes.length;
        m47045i(outputStream, length);
        outputStream.write(bytes, 0, length);
    }

    /* JADX INFO: renamed from: l */
    public static String m47048l(C9716zk c9716zk) throws IOException {
        return new String(m47042e(c9716zk, m47046j(c9716zk)), "UTF-8");
    }

    /* JADX INFO: renamed from: o */
    public static int m47049o(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        if (i10 != -1) {
            return i10;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public static final String m47050p(String str) {
        int length = str.length() >> 1;
        return String.valueOf(String.valueOf(str.substring(0, length).hashCode())).concat(String.valueOf(String.valueOf(str.substring(length).hashCode())));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9305oj
    /* JADX INFO: renamed from: a */
    public final synchronized void mo47051a(String str, C9268nj c9268nj) {
        try {
            long j10 = this.f44514b;
            int length = c9268nj.f53356a.length;
            long j11 = j10 + ((long) length);
            int i10 = this.f44516d;
            float f10 = 0.9f;
            if (j11 <= i10 || length <= i10 * 0.9f) {
                File fileM47054d = m47054d(str);
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileM47054d));
                    C9679yk c9679yk = new C9679yk(str, c9268nj);
                    try {
                        m47043f(bufferedOutputStream, 538247942);
                        m47047k(bufferedOutputStream, c9679yk.f60311b);
                        String str2 = c9679yk.f60312c;
                        if (str2 == null) {
                            str2 = "";
                        }
                        m47047k(bufferedOutputStream, str2);
                        m47045i(bufferedOutputStream, c9679yk.f60313d);
                        m47045i(bufferedOutputStream, c9679yk.f60314e);
                        m47045i(bufferedOutputStream, c9679yk.f60315f);
                        m47045i(bufferedOutputStream, c9679yk.f60316g);
                        List<C9604wj> list = c9679yk.f60317h;
                        if (list != null) {
                            m47043f(bufferedOutputStream, list.size());
                            for (C9604wj c9604wj : list) {
                                m47047k(bufferedOutputStream, c9604wj.m57436a());
                                m47047k(bufferedOutputStream, c9604wj.m57437b());
                            }
                        } else {
                            m47043f(bufferedOutputStream, 0);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.write(c9268nj.f53356a);
                        bufferedOutputStream.close();
                        c9679yk.f60310a = fileM47054d.length();
                        m47056m(str, c9679yk);
                        long j12 = this.f44514b;
                        int i11 = this.f44516d;
                        if (j12 >= i11) {
                            boolean z10 = C9418rk.f55661b;
                            if (z10) {
                                C9418rk.m55136a("Pruning old cache entries.", new Object[0]);
                            }
                            long j13 = this.f44514b;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            Iterator it = this.f44513a.entrySet().iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                C9679yk c9679yk2 = (C9679yk) ((Map.Entry) it.next()).getValue();
                                String str3 = c9679yk2.f60311b;
                                if (m47054d(str3).delete()) {
                                    this.f44514b -= c9679yk2.f60310a;
                                } else {
                                    C9418rk.m55137b("Could not delete cache entry for key=%s, filename=%s", str3, m47050p(str3));
                                }
                                it.remove();
                                i12++;
                                if (this.f44514b < i11 * f10) {
                                    break;
                                } else {
                                    f10 = f10;
                                }
                            }
                            if (z10) {
                                C9418rk.m55136a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i12), Long.valueOf(this.f44514b - j13), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            }
                        }
                    } catch (IOException e10) {
                        C9418rk.m55137b("%s", e10.toString());
                        bufferedOutputStream.close();
                        C9418rk.m55137b("Failed to write header for %s", fileM47054d.getAbsolutePath());
                        throw new IOException();
                    }
                } catch (IOException unused) {
                    if (!fileM47054d.delete()) {
                        C9418rk.m55137b("Could not clean up file %s", fileM47054d.getAbsolutePath());
                    }
                    if (!this.f44515c.mo46322k().exists()) {
                        C9418rk.m55137b("Re-initializing cache after external clearing.", new Object[0]);
                        this.f44513a.clear();
                        this.f44514b = 0L;
                        zzc();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9305oj
    /* JADX INFO: renamed from: b */
    public final synchronized void mo47052b(String str, boolean z10) {
        C9268nj c9268njMo47055h = mo47055h(str);
        if (c9268njMo47055h != null) {
            c9268njMo47055h.f53361f = 0L;
            c9268njMo47055h.f53360e = 0L;
            mo47051a(str, c9268njMo47055h);
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m47053c(String str) {
        boolean zDelete = m47054d(str).delete();
        m47057n(str);
        if (zDelete) {
            return;
        }
        C9418rk.m55137b("Could not delete cache entry for key=%s, filename=%s", str, m47050p(str));
    }

    /* JADX INFO: renamed from: d */
    public final File m47054d(String str) {
        return new File(this.f44515c.mo46322k(), m47050p(str));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9305oj
    /* JADX INFO: renamed from: h */
    public final synchronized C9268nj mo47055h(String str) {
        C9679yk c9679yk = (C9679yk) this.f44513a.get(str);
        if (c9679yk == null) {
            return null;
        }
        File fileM47054d = m47054d(str);
        try {
            C9716zk c9716zk = new C9716zk(new BufferedInputStream(new FileInputStream(fileM47054d)), fileM47054d.length());
            try {
                String str2 = C9679yk.m58266a(c9716zk).f60311b;
                if (!TextUtils.equals(str, str2)) {
                    C9418rk.m55137b("%s: key=%s, found=%s", fileM47054d.getAbsolutePath(), str, str2);
                    m47057n(str);
                    c9716zk.close();
                    return null;
                }
                byte[] bArrM47042e = m47042e(c9716zk, c9716zk.m58719g());
                C9268nj c9268nj = new C9268nj();
                c9268nj.f53356a = bArrM47042e;
                c9268nj.f53357b = c9679yk.f60312c;
                c9268nj.f53358c = c9679yk.f60313d;
                c9268nj.f53359d = c9679yk.f60314e;
                c9268nj.f53360e = c9679yk.f60315f;
                c9268nj.f53361f = c9679yk.f60316g;
                List<C9604wj> list = c9679yk.f60317h;
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                for (C9604wj c9604wj : list) {
                    treeMap.put(c9604wj.m57436a(), c9604wj.m57437b());
                }
                c9268nj.f53362g = treeMap;
                c9268nj.f53363h = Collections.unmodifiableList(list);
                c9716zk.close();
                return c9268nj;
            } catch (Throwable th2) {
                c9716zk.close();
                throw th2;
            }
        } catch (IOException e10) {
            C9418rk.m55137b("%s: %s", fileM47054d.getAbsolutePath(), e10.toString());
            m47053c(str);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m47056m(String str, C9679yk c9679yk) {
        Map map = this.f44513a;
        if (map.containsKey(str)) {
            this.f44514b += c9679yk.f60310a - ((C9679yk) map.get(str)).f60310a;
        } else {
            this.f44514b += c9679yk.f60310a;
        }
        map.put(str, c9679yk);
    }

    /* JADX INFO: renamed from: n */
    public final void m47057n(String str) {
        C9679yk c9679yk = (C9679yk) this.f44513a.remove(str);
        if (c9679yk != null) {
            this.f44514b -= c9679yk.f60310a;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9305oj
    public final synchronized void zzc() {
        File fileMo46322k = this.f44515c.mo46322k();
        if (fileMo46322k.exists()) {
            File[] fileArrListFiles = fileMo46322k.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    try {
                        long length = file.length();
                        C9716zk c9716zk = new C9716zk(new BufferedInputStream(new FileInputStream(file)), length);
                        try {
                            C9679yk c9679ykM58266a = C9679yk.m58266a(c9716zk);
                            c9679ykM58266a.f60310a = length;
                            m47056m(c9679ykM58266a.f60311b, c9679ykM58266a);
                            c9716zk.close();
                        } catch (Throwable th2) {
                            c9716zk.close();
                            throw th2;
                        }
                    } catch (IOException unused) {
                        file.delete();
                    }
                }
            }
        } else if (!fileMo46322k.mkdirs()) {
            C9418rk.m55138c("Unable to create cache dir %s", fileMo46322k.getAbsolutePath());
        }
    }

    public C8824bl(InterfaceC8786al interfaceC8786al, int i10) {
        this.f44513a = new LinkedHashMap(16, 0.75f, true);
        this.f44514b = 0L;
        this.f44515c = interfaceC8786al;
        this.f44516d = BmLocated.ALIGN_LEFT_TOP;
    }
}
