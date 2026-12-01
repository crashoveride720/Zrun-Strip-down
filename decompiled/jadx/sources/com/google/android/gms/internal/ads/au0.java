package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0192l;
import ae.C0195o;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.C2923a0;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;
import p781zd.C21210v0;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class au0 extends xt0 {

    /* JADX INFO: renamed from: f */
    public static final Set f43025f = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: g */
    public static final DecimalFormat f43026g = new DecimalFormat("#,###");

    /* JADX INFO: renamed from: d */
    public File f43027d;

    /* JADX INFO: renamed from: e */
    public boolean f43028e;

    public au0(is0 is0Var) {
        super(is0Var);
        File cacheDir = this.f59879a.getCacheDir();
        if (cacheDir == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Context.getCacheDir() returned null");
            return;
        }
        File file = new File(xl3.m57895a().m58281b(cacheDir, "admobVideoStreams"));
        this.f43027d = file;
        if (!file.isDirectory() && !this.f43027d.mkdirs()) {
            String strValueOf = String.valueOf(this.f43027d.getAbsolutePath());
            int i11 = C21183m1.f102850b;
            C0195o.m907f("Could not create preload cache directory at ".concat(strValueOf));
            this.f43027d = null;
            return;
        }
        if (this.f43027d.setReadable(true, false) && this.f43027d.setExecutable(true, false)) {
            return;
        }
        String strValueOf2 = String.valueOf(this.f43027d.getAbsolutePath());
        int i12 = C21183m1.f102850b;
        C0195o.m907f("Could not set cache file permissions at ".concat(strValueOf2));
        this.f43027d = null;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0448  */
    /* JADX WARN: Code duplicated, block: B:165:0x045a  */
    /* JADX WARN: Code duplicated, block: B:166:0x047e  */
    /* JADX WARN: Code duplicated, block: B:169:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:18:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r33v0, types: [com.google.android.gms.internal.ads.au0, com.google.android.gms.internal.ads.xt0] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v38 */
    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: d */
    public final boolean mo46577d(final String str) {
        int i10;
        Object obj;
        File file;
        Object obj2;
        String str2;
        FileOutputStream fileOutputStream;
        ?? r11;
        ?? r10;
        Object obj3;
        ?? r12;
        int i11;
        ByteBuffer byteBuffer;
        int responseCode;
        boolean zDelete;
        String str3 = "Preloaded ";
        if (this.f43027d == null) {
            m57971t(str, null, "noCacheDir", null);
            return false;
        }
        while (true) {
            File file2 = this.f43027d;
            if (file2 == null) {
                i10 = 0;
            } else {
                File[] fileArrListFiles = file2.listFiles();
                int length = fileArrListFiles.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length) {
                    int i14 = i12;
                    int i15 = length;
                    if (!fileArrListFiles[i12].getName().endsWith(".done")) {
                        i13++;
                    }
                    i12 = i14 + 1;
                    length = i15;
                }
                i10 = i13;
            }
            String str4 = str3;
            if (i10 > ((Integer) C19327a0.m93451c().m58502d(b40.f44223y)).intValue()) {
                File file3 = this.f43027d;
                if (file3 == null) {
                    zDelete = false;
                } else {
                    File[] fileArrListFiles2 = file3.listFiles();
                    int length2 = fileArrListFiles2.length;
                    int i16 = 0;
                    long j10 = Long.MAX_VALUE;
                    File file4 = null;
                    while (i16 < length2) {
                        File file5 = fileArrListFiles2[i16];
                        int i17 = length2;
                        int i18 = i16;
                        if (!file5.getName().endsWith(".done")) {
                            long jLastModified = file5.lastModified();
                            if (jLastModified < j10) {
                                j10 = jLastModified;
                                file4 = file5;
                            }
                        }
                        i16 = i18 + 1;
                        length2 = i17;
                    }
                    if (file4 != null) {
                        zDelete = file4.delete();
                        File fileM46579v = m46579v(file4);
                        if (fileM46579v.isFile()) {
                            zDelete = fileM46579v.delete() & zDelete;
                        }
                    } else {
                        zDelete = false;
                    }
                }
                if (!zDelete) {
                    int i19 = C21183m1.f102850b;
                    C0195o.m907f("Unable to expire stream cache");
                    m57971t(str, null, "expireFailed", null);
                    return false;
                }
                str3 = str4;
            } else {
                File file6 = new File(xl3.m57895a().m58281b(this.f43027d, C0186f.m861r(str)));
                File fileM46579v2 = m46579v(file6);
                if (file6.isFile() && fileM46579v2.isFile()) {
                    int length3 = (int) file6.length();
                    String strValueOf = String.valueOf(str);
                    int i20 = C21183m1.f102850b;
                    C0195o.m902a("Stream cache hit at ".concat(strValueOf));
                    m57969r(str, file6.getAbsolutePath(), length3);
                    return true;
                }
                String strValueOf2 = String.valueOf(this.f43027d.getAbsolutePath());
                String strValueOf3 = String.valueOf(str);
                Set set = f43025f;
                String strConcat = strValueOf2.concat(strValueOf3);
                synchronized (set) {
                    try {
                        if (set.contains(strConcat)) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
                            sb2.append("Stream cache already in progress at ");
                            sb2.append(str);
                            String string = sb2.toString();
                            int i21 = C21183m1.f102850b;
                            C0195o.m907f(string);
                            m57971t(str, file6.getAbsolutePath(), "inProgress", null);
                            return false;
                        }
                        set.add(strConcat);
                        try {
                            om3 om3VarM49784g = gm3.m49784g();
                            obj = C11869f.f67394U;
                            try {
                                try {
                                    HttpURLConnection httpURLConnectionM53942l = om3VarM49784g.m53942l(new im3() { // from class: com.google.android.gms.internal.ads.zt0
                                        @Override // com.google.android.gms.internal.ads.im3
                                        /* JADX INFO: renamed from: k */
                                        public final /* synthetic */ URLConnection mo50761k() throws IOException {
                                            Set set2 = au0.f43025f;
                                            C19070s.m92455u();
                                            int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f44134t0)).intValue();
                                            URL url = new URL(str);
                                            int i22 = 0;
                                            while (true) {
                                                i22++;
                                                if (i22 > 20) {
                                                    C2923a0.m12816a("Too many redirects (20)");
                                                    return null;
                                                }
                                                int i23 = dm3.f46057a;
                                                URLConnection uRLConnectionOpenConnection = url.openConnection();
                                                uRLConnectionOpenConnection.setConnectTimeout(iIntValue);
                                                uRLConnectionOpenConnection.setReadTimeout(iIntValue);
                                                if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                                                    C2923a0.m12816a("Invalid protocol.");
                                                    return null;
                                                }
                                                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                                                C0192l c0192l = new C0192l(null);
                                                c0192l.m885a(httpURLConnection, null);
                                                httpURLConnection.setInstanceFollowRedirects(false);
                                                int responseCode2 = httpURLConnection.getResponseCode();
                                                c0192l.m887c(httpURLConnection, responseCode2);
                                                if (responseCode2 / 100 != 3) {
                                                    return httpURLConnection;
                                                }
                                                String headerField = httpURLConnection.getHeaderField("Location");
                                                if (headerField == null) {
                                                    C2923a0.m12816a("Missing Location header in redirect");
                                                    return null;
                                                }
                                                URL url2 = new URL(url, headerField);
                                                String protocol = url2.getProtocol();
                                                if (protocol == null) {
                                                    C2923a0.m12816a("Protocol is null");
                                                    return null;
                                                }
                                                if (!protocol.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) && !protocol.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS)) {
                                                    C2923a0.m12816a("Unsupported scheme: ".concat(protocol));
                                                    return null;
                                                }
                                                String strConcat2 = "Redirecting to ".concat(headerField);
                                                int i24 = C21183m1.f102850b;
                                                C0195o.m902a(strConcat2);
                                                httpURLConnection.disconnect();
                                                url = url2;
                                            }
                                        }
                                    }, BNMapObserver.EventMapView.EVENT_CLICKED_POI_BKG_LAYER, -1);
                                    if (httpURLConnectionM53942l != null && (responseCode = httpURLConnectionM53942l.getResponseCode()) >= 400) {
                                        try {
                                            String string2 = Integer.toString(responseCode);
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(string2).length() + 27);
                                            sb3.append("HTTP request failed. Code: ");
                                            sb3.append(string2);
                                            String string3 = sb3.toString();
                                            try {
                                                StringBuilder sb4 = new StringBuilder(String.valueOf(responseCode).length() + 21 + String.valueOf(str).length());
                                                sb4.append("HTTP status code ");
                                                sb4.append(responseCode);
                                                sb4.append(" at ");
                                                sb4.append(str);
                                                throw new IOException(sb4.toString());
                                            } catch (IOException | RuntimeException e10) {
                                                e = e10;
                                                obj3 = "badUrl";
                                                file = file6;
                                                str2 = string3;
                                                fileOutputStream = null;
                                                r10 = str2;
                                                r11 = obj3;
                                                if (e instanceof RuntimeException) {
                                                    C19070s.m92446l().m57511l(e, "VideoStreamFullFileCache.preload");
                                                }
                                                try {
                                                    fileOutputStream.close();
                                                } catch (IOException | NullPointerException unused) {
                                                }
                                                if (this.f43028e) {
                                                    StringBuilder sb5 = new StringBuilder(String.valueOf(str).length() + 26);
                                                    sb5.append("Preload aborted for URL \"");
                                                    sb5.append(str);
                                                    sb5.append("\"");
                                                    String string4 = sb5.toString();
                                                    int i22 = C21183m1.f102850b;
                                                    C0195o.m906e(string4);
                                                } else {
                                                    StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 25);
                                                    sb6.append("Preload failed for URL \"");
                                                    sb6.append(str);
                                                    sb6.append("\"");
                                                    String string5 = sb6.toString();
                                                    int i23 = C21183m1.f102850b;
                                                    C0195o.m908g(string5, e);
                                                }
                                                if (file.exists()) {
                                                    C0195o.m907f("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                                }
                                                m57971t(str, file.getAbsolutePath(), r11, r10);
                                                f43025f.remove(strConcat);
                                                return false;
                                            }
                                        } catch (IOException | RuntimeException e11) {
                                            e = e11;
                                            obj2 = "badUrl";
                                            file = file6;
                                            str2 = null;
                                            obj3 = obj2;
                                            fileOutputStream = null;
                                            r10 = str2;
                                            r11 = obj3;
                                            if (e instanceof RuntimeException) {
                                                C19070s.m92446l().m57511l(e, "VideoStreamFullFileCache.preload");
                                            }
                                            fileOutputStream.close();
                                            if (this.f43028e) {
                                                StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 26);
                                                sb7.append("Preload aborted for URL \"");
                                                sb7.append(str);
                                                sb7.append("\"");
                                                String string6 = sb7.toString();
                                                int i24 = C21183m1.f102850b;
                                                C0195o.m906e(string6);
                                            } else {
                                                StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 25);
                                                sb8.append("Preload failed for URL \"");
                                                sb8.append(str);
                                                sb8.append("\"");
                                                String string7 = sb8.toString();
                                                int i25 = C21183m1.f102850b;
                                                C0195o.m908g(string7, e);
                                            }
                                            if (file.exists()) {
                                                C0195o.m907f("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                            }
                                            m57971t(str, file.getAbsolutePath(), r11, r10);
                                            f43025f.remove(strConcat);
                                            return false;
                                        }
                                    }
                                    int contentLength = httpURLConnectionM53942l.getContentLength();
                                    if (contentLength < 0) {
                                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 55);
                                        sb9.append("Stream cache aborted, missing content-length header at ");
                                        sb9.append(str);
                                        String string8 = sb9.toString();
                                        int i26 = C21183m1.f102850b;
                                        C0195o.m907f(string8);
                                        m57971t(str, file6.getAbsolutePath(), "contentLengthMissing", null);
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    DecimalFormat decimalFormat = f43026g;
                                    String str5 = decimalFormat.format(contentLength);
                                    int iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f44241z)).intValue();
                                    if (contentLength > iIntValue) {
                                        StringBuilder sb10 = new StringBuilder(String.valueOf(str5).length() + 33 + String.valueOf(str).length());
                                        sb10.append("Content length ");
                                        sb10.append(str5);
                                        sb10.append(" exceeds limit at ");
                                        sb10.append(str);
                                        String string9 = sb10.toString();
                                        int i27 = C21183m1.f102850b;
                                        C0195o.m907f(string9);
                                        StringBuilder sb11 = new StringBuilder(String.valueOf(str5).length() + 40);
                                        sb11.append("File too big for full file cache. Size: ");
                                        sb11.append(str5);
                                        m57971t(str, file6.getAbsolutePath(), "sizeExceeded", sb11.toString());
                                        set.remove(strConcat);
                                        return false;
                                    }
                                    StringBuilder sb12 = new StringBuilder(String.valueOf(str5).length() + 20 + String.valueOf(str).length());
                                    sb12.append("Caching ");
                                    sb12.append(str5);
                                    sb12.append(" bytes from ");
                                    sb12.append(str);
                                    String string10 = sb12.toString();
                                    int i28 = C21183m1.f102850b;
                                    C0195o.m902a(string10);
                                    ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(httpURLConnectionM53942l.getInputStream());
                                    file = file6;
                                    try {
                                        fileOutputStream = new FileOutputStream(file);
                                        try {
                                            try {
                                                FileChannel channel = fileOutputStream.getChannel();
                                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                                                InterfaceC18466e interfaceC18466eM92449o = C19070s.m92449o();
                                                long jMo89628b = interfaceC18466eM92449o.mo89628b();
                                                C21210v0 c21210v0 = new C21210v0(((Long) C19327a0.m93451c().m58502d(b40.f44116s0)).longValue());
                                                long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f44098r0)).longValue();
                                                int i29 = 0;
                                                while (true) {
                                                    int i30 = readableByteChannelNewChannel.read(byteBufferAllocate);
                                                    if (i30 < 0) {
                                                        fileOutputStream.close();
                                                        if (C0195o.m911j(3)) {
                                                            String str6 = decimalFormat.format(i29);
                                                            StringBuilder sb13 = new StringBuilder(String.valueOf(str6).length() + 22 + String.valueOf(str).length());
                                                            sb13.append(str4);
                                                            sb13.append(str6);
                                                            sb13.append(" bytes from ");
                                                            sb13.append(str);
                                                            C0195o.m902a(sb13.toString());
                                                        }
                                                        file.setReadable(true, false);
                                                        if (fileM46579v2.isFile()) {
                                                            fileM46579v2.setLastModified(System.currentTimeMillis());
                                                        } else {
                                                            try {
                                                                fileM46579v2.createNewFile();
                                                            } catch (IOException unused2) {
                                                            }
                                                        }
                                                        m57969r(str, file.getAbsolutePath(), i29);
                                                        f43025f.remove(strConcat);
                                                        return true;
                                                    }
                                                    i29 += i30;
                                                    try {
                                                        try {
                                                            if (i29 > iIntValue) {
                                                                String string11 = Integer.toString(i29);
                                                                StringBuilder sb14 = new StringBuilder(String.valueOf(string11).length() + 40);
                                                                sb14.append("File too big for full file cache. Size: ");
                                                                sb14.append(string11);
                                                                sb14.toString();
                                                                throw new IOException("stream cache file size limit exceeded");
                                                            }
                                                            byteBufferAllocate.flip();
                                                            while (channel.write(byteBufferAllocate) > 0) {
                                                            }
                                                            byteBufferAllocate.clear();
                                                            if (interfaceC18466eM92449o.mo89628b() - jMo89628b > 1000 * jLongValue) {
                                                                String string12 = Long.toString(jLongValue);
                                                                StringBuilder sb15 = new StringBuilder(String.valueOf(string12).length() + 29);
                                                                sb15.append("Timeout exceeded. Limit: ");
                                                                sb15.append(string12);
                                                                sb15.append(" sec");
                                                                sb15.toString();
                                                                throw new IOException("stream cache time limit exceeded");
                                                            }
                                                            if (this.f43028e) {
                                                                throw new IOException("abort requested");
                                                            }
                                                            if (c21210v0.m99007a()) {
                                                                byteBuffer = byteBufferAllocate;
                                                                i11 = contentLength;
                                                                C0186f.f763b.post(new qt0(this, str, file.getAbsolutePath(), i29, i11, false));
                                                            } else {
                                                                i11 = contentLength;
                                                                byteBuffer = byteBufferAllocate;
                                                            }
                                                            contentLength = i11;
                                                            c21210v0 = c21210v0;
                                                            byteBufferAllocate = byteBuffer;
                                                            readableByteChannelNewChannel = readableByteChannelNewChannel;
                                                        } catch (IOException | RuntimeException e12) {
                                                            e = e12;
                                                            r10 = channel;
                                                            fileOutputStream = fileOutputStream;
                                                            r11 = iIntValue;
                                                        }
                                                    } catch (IOException | RuntimeException e13) {
                                                        e = e13;
                                                        r12 = iIntValue;
                                                    }
                                                    r10 = 0;
                                                    r11 = r12;
                                                    if (e instanceof RuntimeException) {
                                                        C19070s.m92446l().m57511l(e, "VideoStreamFullFileCache.preload");
                                                    }
                                                    fileOutputStream.close();
                                                    if (this.f43028e) {
                                                        StringBuilder sb16 = new StringBuilder(String.valueOf(str).length() + 26);
                                                        sb16.append("Preload aborted for URL \"");
                                                        sb16.append(str);
                                                        sb16.append("\"");
                                                        String string13 = sb16.toString();
                                                        int i210 = C21183m1.f102850b;
                                                        C0195o.m906e(string13);
                                                    } else {
                                                        StringBuilder sb17 = new StringBuilder(String.valueOf(str).length() + 25);
                                                        sb17.append("Preload failed for URL \"");
                                                        sb17.append(str);
                                                        sb17.append("\"");
                                                        String string14 = sb17.toString();
                                                        int i211 = C21183m1.f102850b;
                                                        C0195o.m908g(string14, e);
                                                    }
                                                    if (file.exists() && !file.delete()) {
                                                        C0195o.m907f("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                                    }
                                                    m57971t(str, file.getAbsolutePath(), r11, r10);
                                                    f43025f.remove(strConcat);
                                                    return false;
                                                }
                                            } catch (IOException e14) {
                                                e = e14;
                                                r12 = obj;
                                            }
                                        } catch (RuntimeException e15) {
                                            e = e15;
                                            r12 = obj;
                                        }
                                    } catch (IOException e16) {
                                        e = e16;
                                        obj2 = obj;
                                        str2 = null;
                                        obj3 = obj2;
                                        fileOutputStream = null;
                                        r10 = str2;
                                        r11 = obj3;
                                    } catch (RuntimeException e17) {
                                        e = e17;
                                        obj2 = obj;
                                        str2 = null;
                                        obj3 = obj2;
                                        fileOutputStream = null;
                                        r10 = str2;
                                        r11 = obj3;
                                    }
                                } catch (IOException | RuntimeException e18) {
                                    e = e18;
                                    file = file6;
                                }
                            } catch (IOException e19) {
                                e = e19;
                                file = file6;
                                obj2 = obj;
                                str2 = null;
                                obj3 = obj2;
                                fileOutputStream = null;
                                r10 = str2;
                                r11 = obj3;
                                if (e instanceof RuntimeException) {
                                    C19070s.m92446l().m57511l(e, "VideoStreamFullFileCache.preload");
                                }
                                fileOutputStream.close();
                                if (this.f43028e) {
                                    StringBuilder sb18 = new StringBuilder(String.valueOf(str).length() + 26);
                                    sb18.append("Preload aborted for URL \"");
                                    sb18.append(str);
                                    sb18.append("\"");
                                    String string15 = sb18.toString();
                                    int i212 = C21183m1.f102850b;
                                    C0195o.m906e(string15);
                                } else {
                                    StringBuilder sb19 = new StringBuilder(String.valueOf(str).length() + 25);
                                    sb19.append("Preload failed for URL \"");
                                    sb19.append(str);
                                    sb19.append("\"");
                                    String string16 = sb19.toString();
                                    int i213 = C21183m1.f102850b;
                                    C0195o.m908g(string16, e);
                                }
                                if (file.exists()) {
                                    C0195o.m907f("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                }
                                m57971t(str, file.getAbsolutePath(), r11, r10);
                                f43025f.remove(strConcat);
                                return false;
                            } catch (RuntimeException e20) {
                                e = e20;
                                file = file6;
                                obj2 = obj;
                                str2 = null;
                                obj3 = obj2;
                                fileOutputStream = null;
                                r10 = str2;
                                r11 = obj3;
                                if (e instanceof RuntimeException) {
                                    C19070s.m92446l().m57511l(e, "VideoStreamFullFileCache.preload");
                                }
                                fileOutputStream.close();
                                if (this.f43028e) {
                                    StringBuilder sb110 = new StringBuilder(String.valueOf(str).length() + 26);
                                    sb110.append("Preload aborted for URL \"");
                                    sb110.append(str);
                                    sb110.append("\"");
                                    String string17 = sb110.toString();
                                    int i214 = C21183m1.f102850b;
                                    C0195o.m906e(string17);
                                } else {
                                    StringBuilder sb111 = new StringBuilder(String.valueOf(str).length() + 25);
                                    sb111.append("Preload failed for URL \"");
                                    sb111.append(str);
                                    sb111.append("\"");
                                    String string18 = sb111.toString();
                                    int i215 = C21183m1.f102850b;
                                    C0195o.m908g(string18, e);
                                }
                                if (file.exists()) {
                                    C0195o.m907f("Could not delete partial cache file at ".concat(String.valueOf(file.getAbsolutePath())));
                                }
                                m57971t(str, file.getAbsolutePath(), r11, r10);
                                f43025f.remove(strConcat);
                                return false;
                            }
                        } catch (IOException | RuntimeException e21) {
                            e = e21;
                            obj = C11869f.f67394U;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xt0
    /* JADX INFO: renamed from: l */
    public final void mo46578l() {
        this.f43028e = true;
    }

    /* JADX INFO: renamed from: v */
    public final File m46579v(File file) {
        return new File(xl3.m57895a().m58281b(this.f43027d, String.valueOf(file.getName()).concat(".done")));
    }
}
