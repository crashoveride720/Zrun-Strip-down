package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaInstallationIdentity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.S */
/* JADX INFO: loaded from: classes5.dex */
public final class C12079S {

    /* JADX INFO: renamed from: e */
    public static final Pattern f69049e = Pattern.compile("[A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z][A-Za-z0-9_]*)+");

    /* JADX INFO: renamed from: f */
    public static final Pattern f69050f = Pattern.compile("\\{\\\"schema_version\\\":1,\\\"client_device_id\\\":\\\"([0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12})\\\",\\\"created_at_ms\\\":([1-9][0-9]{0,18}),\\\"app_package\\\":\\\"([A-Za-z][A-Za-z0-9_]*(?:\\.[A-Za-z][A-Za-z0-9_]*)+)\\\"\\}\\n");

    /* JADX INFO: renamed from: a */
    public final File f69051a;

    /* JADX INFO: renamed from: b */
    public final File f69052b;

    /* JADX INFO: renamed from: c */
    public final String f69053c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12075N f69054d;

    public C12079S(File file, String str, C12108k0 c12108k0) throws IOException {
        if (file == null || str == null || !f69049e.matcher(str).matches()) {
            throw new C12076O(3);
        }
        File canonicalFile = file.getCanonicalFile();
        this.f69051a = canonicalFile;
        this.f69052b = new File(canonicalFile, "watchchat-installation");
        this.f69053c = str;
        this.f69054d = c12108k0;
    }

    /* JADX INFO: renamed from: a */
    public final C12078Q m66466a(boolean z10) {
        C12078Q c12078qM66470b;
        if (!z10 && !this.f69052b.exists()) {
            return null;
        }
        synchronized (new File(this.f69052b, "installation.lock").getCanonicalPath().intern()) {
            try {
                try {
                    if (!this.f69052b.isDirectory()) {
                        if (z10) {
                            this.f69052b.mkdirs();
                        }
                        if (!this.f69052b.isDirectory()) {
                            throw new C12076O(1);
                        }
                    }
                    if (!this.f69052b.getCanonicalFile().equals(new File(this.f69051a, "watchchat-installation"))) {
                        throw new C12076O(3);
                    }
                    InterfaceC12075N interfaceC12075N = this.f69054d;
                    File file = this.f69051a;
                    ((C12108k0) interfaceC12075N).getClass();
                    WaInstallationIdentity.m66209a(file);
                    RandomAccessFile randomAccessFile = new RandomAccessFile(m66467a("installation.lock"), "rw");
                    try {
                        FileLock fileLockM66468a = m66468a(randomAccessFile);
                        try {
                            c12078qM66470b = m66470b(z10);
                            fileLockM66468a.release();
                            randomAccessFile.close();
                        } catch (Throwable th2) {
                            fileLockM66468a.release();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } catch (C12076O e10) {
                    throw e10;
                } catch (IOException e11) {
                    e = e11;
                    throw new C12076O(1, e);
                } catch (SecurityException e12) {
                    e = e12;
                    throw new C12076O(1, e);
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return c12078qM66470b;
    }

    /* JADX INFO: renamed from: b */
    public final C12078Q m66470b(boolean z10) throws IOException {
        File fileM66467a = m66467a("installation-v1.json");
        File fileM66467a2 = m66467a("installation-v1.pending");
        File fileM66467a3 = m66467a("installation-v1.committed");
        if (fileM66467a3.exists() && !Arrays.equals(m66464b(fileM66467a3), "1\n".getBytes(StandardCharsets.UTF_8))) {
            throw new C12076O(2);
        }
        if (fileM66467a.exists()) {
            C12078Q c12078qM66465a = m66465a(fileM66467a);
            if (fileM66467a2.exists() && !Arrays.equals(c12078qM66465a.m66462a(), m66465a(fileM66467a2).m66462a())) {
                throw new C12076O(2);
            }
            if (z10) {
                m66469a(fileM66467a, fileM66467a2, fileM66467a3, c12078qM66465a);
                return c12078qM66465a;
            }
            if (fileM66467a3.exists()) {
                return c12078qM66465a;
            }
            return null;
        }
        if (fileM66467a3.exists() || m66467a("installation-v1.committed.pending").exists()) {
            throw new C12076O(2);
        }
        C12078Q c12078qM66465a2 = fileM66467a2.exists() ? m66465a(fileM66467a2) : null;
        if (!z10) {
            return null;
        }
        if (c12078qM66465a2 == null) {
            String string = UUID.randomUUID().toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c12078qM66465a2 = new C12078Q(string, this.f69053c, jCurrentTimeMillis);
            if (jCurrentTimeMillis <= 0) {
                throw new C12076O(1);
            }
            m66463a(fileM66467a2, c12078qM66465a2.m66462a());
        }
        InterfaceC12075N interfaceC12075N = this.f69054d;
        File file = this.f69052b;
        ((C12108k0) interfaceC12075N).getClass();
        WaInstallationIdentity.m66209a(file);
        if (!fileM66467a2.renameTo(fileM66467a)) {
            throw new C12076O(1);
        }
        InterfaceC12075N interfaceC12075N2 = this.f69054d;
        File file2 = this.f69052b;
        ((C12108k0) interfaceC12075N2).getClass();
        WaInstallationIdentity.m66209a(file2);
        m66469a(fileM66467a, fileM66467a2, fileM66467a3, c12078qM66465a2);
        return c12078qM66465a2;
    }

    /* JADX INFO: renamed from: a */
    public final FileLock m66468a(RandomAccessFile randomAccessFile) throws IOException {
        long jNanoTime = System.nanoTime();
        while (true) {
            try {
                FileLock fileLockTryLock = randomAccessFile.getChannel().tryLock();
                if (fileLockTryLock != null) {
                    return fileLockTryLock;
                }
            } catch (IOException e10) {
                if (!((C12108k0) this.f69054d).m66543a(e10)) {
                    throw e10;
                }
            } catch (OverlappingFileLockException unused) {
            }
            if (System.nanoTime() - jNanoTime >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                throw new C12076O(4);
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e11) {
                Thread.currentThread().interrupt();
                throw new C12076O(5, e11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m66467a(String str) throws C12076O {
        File file = new File(this.f69052b, str);
        if (file.getCanonicalFile().equals(file.getAbsoluteFile())) {
            return file;
        }
        throw new C12076O(3);
    }

    /* JADX INFO: renamed from: a */
    public final void m66469a(File file, File file2, File file3, C12078Q c12078q) throws IOException {
        InterfaceC12075N interfaceC12075N = this.f69054d;
        File file4 = this.f69052b;
        ((C12108k0) interfaceC12075N).getClass();
        WaInstallationIdentity.m66209a(file4);
        File fileM66467a = m66467a("installation-v1.committed.pending");
        if (!file3.exists()) {
            m66463a(fileM66467a, "1\n".getBytes(StandardCharsets.UTF_8));
            InterfaceC12075N interfaceC12075N2 = this.f69054d;
            File file5 = this.f69052b;
            ((C12108k0) interfaceC12075N2).getClass();
            WaInstallationIdentity.m66209a(file5);
            if (!fileM66467a.renameTo(file3)) {
                throw new C12076O(1);
            }
        } else if (fileM66467a.exists() && !fileM66467a.delete()) {
            throw new C12076O(1);
        }
        if (file2.exists() && !file2.delete()) {
            throw new C12076O(1);
        }
        InterfaceC12075N interfaceC12075N3 = this.f69054d;
        File file6 = this.f69052b;
        ((C12108k0) interfaceC12075N3).getClass();
        WaInstallationIdentity.m66209a(file6);
        if (!Arrays.equals(m66465a(file).m66462a(), c12078q.m66462a())) {
            throw new C12076O(2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C12078Q m66465a(File file) throws IOException {
        byte[] bArrM66464b = m66464b(file);
        Matcher matcher = f69050f.matcher(new String(bArrM66464b, StandardCharsets.UTF_8));
        if (!matcher.matches()) {
            throw new C12076O(2);
        }
        try {
            long j10 = Long.parseLong(matcher.group(2));
            if (!this.f69053c.equals(matcher.group(3))) {
                throw new C12076O(3);
            }
            C12078Q c12078q = new C12078Q(matcher.group(1), matcher.group(3), j10);
            if (Arrays.equals(bArrM66464b, c12078q.m66462a())) {
                return c12078q;
            }
            throw new C12076O(2);
        } catch (NumberFormatException e10) {
            throw new C12076O(2, e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66463a(File file, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
            fileOutputStream.getFD().sync();
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m66464b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[256];
                while (true) {
                    int i10 = fileInputStream.read(bArr);
                    if (i10 == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        fileInputStream.close();
                        return byteArray;
                    }
                    if (byteArrayOutputStream.size() + i10 > 2048) {
                        throw new C12076O(2);
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            try {
                fileInputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }
}
