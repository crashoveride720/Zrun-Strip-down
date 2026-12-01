package p433k8;

import android.annotation.TargetApi;
import android.os.StrictMode;
import com.baidu.p055ar.C2923a0;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: k8.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15266a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final File f82538a;

    /* JADX INFO: renamed from: b */
    public final File f82539b;

    /* JADX INFO: renamed from: c */
    public final File f82540c;

    /* JADX INFO: renamed from: d */
    public final File f82541d;

    /* JADX INFO: renamed from: e */
    public final int f82542e;

    /* JADX INFO: renamed from: f */
    public long f82543f;

    /* JADX INFO: renamed from: g */
    public final int f82544g;

    /* JADX INFO: renamed from: i */
    public Writer f82546i;

    /* JADX INFO: renamed from: k */
    public int f82548k;

    /* JADX INFO: renamed from: h */
    public long f82545h = 0;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap<String, d> f82547j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l */
    public long f82549l = 0;

    /* JADX INFO: renamed from: m */
    public final ThreadPoolExecutor f82550m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: n */
    public final Callable<Void> f82551n = new a();

    /* JADX INFO: renamed from: k8.a$a */
    public class a implements Callable<Void> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (C15266a.this) {
                try {
                    if (C15266a.this.f82546i == null) {
                        return null;
                    }
                    C15266a.this.m78953E0();
                    if (C15266a.this.m78959f0()) {
                        C15266a.this.m78964q0();
                        C15266a.this.f82548k = 0;
                    }
                    return null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C15266a(File file, int i10, int i11, long j10) {
        this.f82538a = file;
        this.f82542e = i10;
        this.f82539b = new File(file, "journal");
        this.f82540c = new File(file, "journal.tmp");
        this.f82541d = new File(file, "journal.bkp");
        this.f82544g = i11;
        this.f82543f = j10;
    }

    /* JADX INFO: renamed from: A0 */
    public static void m78940A0(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            m78942W(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: D */
    public static void m78941D(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: W */
    public static void m78942W(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: c0 */
    public static void m78944c0(Writer writer) throws IOException {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static C15266a m78948h0(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            C16412h0.m82600a("maxSize <= 0");
            return null;
        }
        if (i11 <= 0) {
            C16412h0.m82600a("valueCount <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m78940A0(file2, file3, false);
            }
        }
        C15266a c15266a = new C15266a(file, i10, i11, j10);
        if (c15266a.f82539b.exists()) {
            try {
                c15266a.m78962o0();
                c15266a.m78960i0();
                return c15266a;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                c15266a.m78955P();
            }
        }
        file.mkdirs();
        C15266a c15266a2 = new C15266a(file, i10, i11, j10);
        c15266a2.m78964q0();
        return c15266a2;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m78953E0() throws IOException {
        while (this.f82545h > this.f82543f) {
            m78965x0(this.f82547j.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: renamed from: F */
    public final synchronized void m78954F(c cVar, boolean z10) throws IOException {
        d dVar = cVar.f82553a;
        if (dVar.f82562f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f82561e) {
            for (int i10 = 0; i10 < this.f82544g; i10++) {
                if (!cVar.f82554b[i10]) {
                    cVar.m78969a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.m78983k(i10).exists()) {
                    cVar.m78969a();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f82544g; i11++) {
            File fileM78983k = dVar.m78983k(i11);
            if (!z10) {
                m78942W(fileM78983k);
            } else if (fileM78983k.exists()) {
                File fileM78982j = dVar.m78982j(i11);
                fileM78983k.renameTo(fileM78982j);
                long j10 = dVar.f82558b[i11];
                long length = fileM78982j.length();
                dVar.f82558b[i11] = length;
                this.f82545h = (this.f82545h - j10) + length;
            }
        }
        this.f82548k++;
        dVar.f82562f = null;
        if (dVar.f82561e || z10) {
            dVar.f82561e = true;
            this.f82546i.append((CharSequence) "CLEAN");
            this.f82546i.append(' ');
            this.f82546i.append((CharSequence) dVar.f82557a);
            this.f82546i.append((CharSequence) dVar.m78984l());
            this.f82546i.append('\n');
            if (z10) {
                long j11 = this.f82549l;
                this.f82549l = 1 + j11;
                dVar.f82563g = j11;
            }
        } else {
            this.f82547j.remove(dVar.f82557a);
            this.f82546i.append((CharSequence) "REMOVE");
            this.f82546i.append(' ');
            this.f82546i.append((CharSequence) dVar.f82557a);
            this.f82546i.append('\n');
        }
        m78944c0(this.f82546i);
        if (this.f82545h > this.f82543f || m78959f0()) {
            this.f82550m.submit(this.f82551n);
        }
    }

    /* JADX INFO: renamed from: P */
    public void m78955P() throws IOException {
        close();
        C15268c.m78993b(this.f82538a);
    }

    /* JADX INFO: renamed from: Z */
    public c m78956Z(String str) throws IOException {
        return m78957a0(str, -1L);
    }

    /* JADX INFO: renamed from: a0 */
    public final synchronized c m78957a0(String str, long j10) throws IOException {
        m78961n();
        d dVar = this.f82547j.get(str);
        a aVar = null;
        if (j10 != -1 && (dVar == null || dVar.f82563g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f82547j.put(str, dVar);
        } else if (dVar.f82562f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f82562f = cVar;
        this.f82546i.append((CharSequence) "DIRTY");
        this.f82546i.append(' ');
        this.f82546i.append((CharSequence) str);
        this.f82546i.append('\n');
        m78944c0(this.f82546i);
        return cVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f82546i == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f82547j.values())) {
                if (dVar.f82562f != null) {
                    dVar.f82562f.m78969a();
                }
            }
            m78953E0();
            m78941D(this.f82546i);
            this.f82546i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public synchronized e m78958e0(String str) throws IOException {
        Throwable th2;
        try {
            try {
                m78961n();
                d dVar = this.f82547j.get(str);
                if (dVar == null) {
                    return null;
                }
                if (!dVar.f82561e) {
                    return null;
                }
                for (File file : dVar.f82559c) {
                    try {
                        if (!file.exists()) {
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                this.f82548k++;
                this.f82546i.append((CharSequence) "READ");
                this.f82546i.append(' ');
                this.f82546i.append((CharSequence) str);
                this.f82546i.append('\n');
                if (m78959f0()) {
                    this.f82550m.submit(this.f82551n);
                }
                return new e(this, str, dVar.f82563g, dVar.f82559c, dVar.f82558b, null);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m78959f0() {
        int i10 = this.f82548k;
        return i10 >= 2000 && i10 >= this.f82547j.size();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m78960i0() throws IOException {
        m78942W(this.f82540c);
        Iterator<d> it = this.f82547j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i10 = 0;
            if (next.f82562f == null) {
                while (i10 < this.f82544g) {
                    this.f82545h += next.f82558b[i10];
                    i10++;
                }
            } else {
                next.f82562f = null;
                while (i10 < this.f82544g) {
                    m78942W(next.m78982j(i10));
                    m78942W(next.m78983k(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m78961n() {
        if (this.f82546i != null) {
            return;
        }
        C18248r0.m88772a("cache is closed");
    }

    /* JADX INFO: renamed from: o0 */
    public final void m78962o0() throws IOException {
        C15267b c15267b = new C15267b(new FileInputStream(this.f82539b), C15268c.f82576a);
        try {
            String strM78991k = c15267b.m78991k();
            String strM78991k2 = c15267b.m78991k();
            String strM78991k3 = c15267b.m78991k();
            String strM78991k4 = c15267b.m78991k();
            String strM78991k5 = c15267b.m78991k();
            if (!"libcore.io.DiskLruCache".equals(strM78991k) || !"1".equals(strM78991k2) || !Integer.toString(this.f82542e).equals(strM78991k3) || !Integer.toString(this.f82544g).equals(strM78991k4) || !"".equals(strM78991k5)) {
                throw new IOException("unexpected journal header: [" + strM78991k + ", " + strM78991k2 + ", " + strM78991k4 + ", " + strM78991k5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    m78963p0(c15267b.m78991k());
                    i10++;
                } catch (EOFException unused) {
                    this.f82548k = i10 - this.f82547j.size();
                    if (c15267b.m78990j()) {
                        m78964q0();
                    } else {
                        this.f82546i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f82539b, true), C15268c.f82576a));
                    }
                    C15268c.m78992a(c15267b);
                    return;
                }
            }
        } catch (Throwable th2) {
            C15268c.m78992a(c15267b);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m78963p0(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            C2923a0.m12816a("unexpected journal line: ".concat(str));
            return;
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f82547j.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = this.f82547j.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f82547j.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f82561e = true;
            dVar.f82562f = null;
            dVar.m78986n(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f82562f = new c(this, dVar, aVar);
        } else {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            C2923a0.m12816a("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final synchronized void m78964q0() throws IOException {
        try {
            Writer writer = this.f82546i;
            if (writer != null) {
                m78941D(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f82540c), C15268c.f82576a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f82542e));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f82544g));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f82547j.values()) {
                    if (dVar.f82562f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f82557a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f82557a + dVar.m78984l() + '\n');
                    }
                }
                m78941D(bufferedWriter);
                if (this.f82539b.exists()) {
                    m78940A0(this.f82539b, this.f82541d, true);
                }
                m78940A0(this.f82540c, this.f82539b, false);
                this.f82541d.delete();
                this.f82546i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f82539b, true), C15268c.f82576a));
            } catch (Throwable th2) {
                m78941D(bufferedWriter);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public synchronized boolean m78965x0(String str) throws IOException {
        try {
            m78961n();
            d dVar = this.f82547j.get(str);
            if (dVar != null && dVar.f82562f == null) {
                for (int i10 = 0; i10 < this.f82544g; i10++) {
                    File fileM78982j = dVar.m78982j(i10);
                    if (fileM78982j.exists() && !fileM78982j.delete()) {
                        throw new IOException("failed to delete " + fileM78982j);
                    }
                    this.f82545h -= dVar.f82558b[i10];
                    dVar.f82558b[i10] = 0;
                }
                this.f82548k++;
                this.f82546i.append((CharSequence) "REMOVE");
                this.f82546i.append(' ');
                this.f82546i.append((CharSequence) str);
                this.f82546i.append('\n');
                this.f82547j.remove(str);
                if (m78959f0()) {
                    this.f82550m.submit(this.f82551n);
                }
                return true;
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k8.a$b */
    public static final class b implements ThreadFactory {
        public b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: k8.a$e */
    public final class e {

        /* JADX INFO: renamed from: a */
        public final String f82565a;

        /* JADX INFO: renamed from: b */
        public final long f82566b;

        /* JADX INFO: renamed from: c */
        public final long[] f82567c;

        /* JADX INFO: renamed from: d */
        public final File[] f82568d;

        public e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f82565a = str;
            this.f82566b = j10;
            this.f82568d = fileArr;
            this.f82567c = jArr;
        }

        /* JADX INFO: renamed from: a */
        public File m78987a(int i10) {
            return this.f82568d[i10];
        }

        public /* synthetic */ e(C15266a c15266a, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }
    }

    /* JADX INFO: renamed from: k8.a$c */
    public final class c {

        /* JADX INFO: renamed from: a */
        public final d f82553a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f82554b;

        /* JADX INFO: renamed from: c */
        public boolean f82555c;

        public c(d dVar) {
            this.f82553a = dVar;
            this.f82554b = dVar.f82561e ? null : new boolean[C15266a.this.f82544g];
        }

        /* JADX INFO: renamed from: a */
        public void m78969a() throws IOException {
            C15266a.this.m78954F(this, false);
        }

        /* JADX INFO: renamed from: b */
        public void m78970b() {
            if (this.f82555c) {
                return;
            }
            try {
                m78969a();
            } catch (IOException unused) {
            }
        }

        /* JADX INFO: renamed from: e */
        public void m78971e() throws IOException {
            C15266a.this.m78954F(this, true);
            this.f82555c = true;
        }

        /* JADX INFO: renamed from: f */
        public File m78972f(int i10) throws IOException {
            File fileM78983k;
            synchronized (C15266a.this) {
                try {
                    if (this.f82553a.f82562f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f82553a.f82561e) {
                        this.f82554b[i10] = true;
                    }
                    fileM78983k = this.f82553a.m78983k(i10);
                    C15266a.this.f82538a.mkdirs();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return fileM78983k;
        }

        public /* synthetic */ c(C15266a c15266a, d dVar, a aVar) {
            this(dVar);
        }
    }

    /* JADX INFO: renamed from: k8.a$d */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final String f82557a;

        /* JADX INFO: renamed from: b */
        public final long[] f82558b;

        /* JADX INFO: renamed from: c */
        public File[] f82559c;

        /* JADX INFO: renamed from: d */
        public File[] f82560d;

        /* JADX INFO: renamed from: e */
        public boolean f82561e;

        /* JADX INFO: renamed from: f */
        public c f82562f;

        /* JADX INFO: renamed from: g */
        public long f82563g;

        public d(String str) {
            this.f82557a = str;
            this.f82558b = new long[C15266a.this.f82544g];
            this.f82559c = new File[C15266a.this.f82544g];
            this.f82560d = new File[C15266a.this.f82544g];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < C15266a.this.f82544g; i10++) {
                sb2.append(i10);
                this.f82559c[i10] = new File(C15266a.this.f82538a, sb2.toString());
                sb2.append(".tmp");
                this.f82560d[i10] = new File(C15266a.this.f82538a, sb2.toString());
                sb2.setLength(length);
            }
        }

        /* JADX INFO: renamed from: j */
        public File m78982j(int i10) {
            return this.f82559c[i10];
        }

        /* JADX INFO: renamed from: k */
        public File m78983k(int i10) {
            return this.f82560d[i10];
        }

        /* JADX INFO: renamed from: l */
        public String m78984l() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f82558b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        /* JADX INFO: renamed from: m */
        public final IOException m78985m(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: n */
        public final void m78986n(String[] strArr) throws IOException {
            if (strArr.length != C15266a.this.f82544g) {
                throw m78985m(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f82558b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw m78985m(strArr);
                }
            }
        }

        public /* synthetic */ d(C15266a c15266a, String str, a aVar) {
            this(str);
        }
    }
}
