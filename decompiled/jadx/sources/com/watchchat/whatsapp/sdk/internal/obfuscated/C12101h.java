package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.AtomicFile;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p055ar.C3007c0;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import java.util.Objects;
import p015ak.C0315s1;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C12101h implements InterfaceC12071J {

    /* JADX INFO: renamed from: a */
    public final Context f69100a;

    /* JADX INFO: renamed from: b */
    public final File f69101b;

    /* JADX INFO: renamed from: c */
    public final byte[] f69102c;

    /* JADX INFO: renamed from: d */
    public final String f69103d;

    public C12101h(Context context, WaEnvironment waEnvironment, String str, String str2, String str3, String str4) {
        if (!"journal".equals(str4) && !"reports".equals(str4) && !"admission_v2".equals(str4)) {
            C16412h0.m82600a("store purpose");
            throw null;
        }
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f69100a = context;
        String str5 = waEnvironment.origin() + "\n" + str + "\n" + str2 + "\n" + str3 + "\n" + str4;
        String strM66521a = m66521a(str5);
        this.f69101b = new File(context.getNoBackupFilesDir(), "watchchat-wa-independent-v1/" + strM66521a + ".bin");
        StringBuilder sb2 = new StringBuilder("watchchat.wa.independent.v1.");
        sb2.append(strM66521a);
        this.f69103d = sb2.toString();
        this.f69102c = str5.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: a */
    public final Object m66525a(InterfaceC12099g interfaceC12099g) {
        FileLock fileLockTryLock;
        Object objRun;
        try {
            File parentFile = this.f69101b.getParentFile();
            if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                throw new IOException("journal directory");
            }
            synchronized (this.f69101b.getCanonicalPath().intern()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(new File(parentFile, this.f69101b.getName() + ".lock"), "rw");
                try {
                    try {
                        fileLockTryLock = randomAccessFile.getChannel().tryLock();
                    } catch (OverlappingFileLockException unused) {
                        fileLockTryLock = null;
                    }
                    FileLock fileLock = fileLockTryLock;
                    if (fileLock == null) {
                        throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_BUSY", true, 3000L, null);
                    }
                    try {
                        objRun = interfaceC12099g.run();
                        fileLock.release();
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        fileLock.release();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        randomAccessFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
                throw th;
            }
            return objRun;
        } catch (WaException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_STORAGE", true, 3000L, e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final JsonObject m66527b() throws Throwable {
        Exception exc;
        byte[] bArrM66479a;
        AtomicFile atomicFile = new AtomicFile(this.f69101b);
        byte[] bArr = null;
        if (!this.f69101b.exists()) {
            if (!new File(this.f69101b.getPath() + ".bak").exists()) {
                return null;
            }
        }
        try {
            try {
                FileInputStream fileInputStreamOpenRead = atomicFile.openRead();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[2048];
                    while (true) {
                        int i10 = fileInputStreamOpenRead.read(bArr2);
                        if (i10 == -1) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            if (byteArray.length < 2) {
                                throw new IOException("empty journal");
                            }
                            byte b10 = byteArray[0];
                            if (b10 == 2) {
                                bArrM66479a = AbstractC12082V.m66477a(byteArray, this.f69102c, new C12081U(this.f69103d + ".rsa21", this.f69100a));
                            } else {
                                if (b10 != 1) {
                                    throw new IOException("journal version");
                                }
                                bArrM66479a = AbstractC12083W.m66479a(this.f69103d, Arrays.copyOfRange(byteArray, 1, byteArray.length), this.f69102c);
                            }
                            bArr = bArrM66479a;
                            JsonObject asJsonObject = JsonParser.parseString(new String(bArr, StandardCharsets.UTF_8)).getAsJsonObject();
                            fileInputStreamOpenRead.close();
                            if (bArr != null) {
                                Arrays.fill(bArr, (byte) 0);
                            }
                            return asJsonObject;
                        }
                        if (byteArrayOutputStream.size() > RouteGuideParams.EnlargeMapHideType.HIDE_FRONT - i10) {
                            throw new IOException("journal limit");
                        }
                        byteArrayOutputStream.write(bArr2, 0, i10);
                        throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_STORAGE", true, 3000L, exc);
                    }
                } catch (Throwable th2) {
                    if (fileInputStreamOpenRead == null) {
                        throw th2;
                    }
                    try {
                        fileInputStreamOpenRead.close();
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            th2.addSuppressed(th3);
                            throw th2;
                        } catch (Exception e10) {
                            exc = e10;
                            bArr = null;
                        } catch (Throwable th4) {
                            th = th4;
                            bArr = null;
                            if (bArr != null) {
                                Arrays.fill(bArr, (byte) 0);
                            }
                            throw th;
                        }
                    }
                }
            } catch (Exception e11) {
                exc = e11;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m66530c(JsonObject jsonObject) {
        byte[] bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
        try {
            try {
                if (bytes.length > 261120) {
                    throw new IOException("journal limit");
                }
                File parentFile = this.f69101b.getParentFile();
                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                    throw new IOException("journal directory");
                }
                byte[] bArrM66480b = AbstractC12083W.m66480b(this.f69103d, bytes, this.f69102c);
                byte[] bArr = new byte[bArrM66480b.length + 1];
                bArr[0] = 1;
                System.arraycopy(bArrM66480b, 0, bArr, 1, bArrM66480b.length);
                AtomicFile atomicFile = new AtomicFile(this.f69101b);
                FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                try {
                    fileOutputStreamStartWrite.write(bArr);
                    atomicFile.finishWrite(fileOutputStreamStartWrite);
                    m66522a(parentFile);
                    Arrays.fill(bytes, (byte) 0);
                } catch (Exception e10) {
                    atomicFile.failWrite(fileOutputStreamStartWrite);
                    throw e10;
                }
            } catch (Exception e11) {
                throw new WaException(WaErrorCode.NOT_READY, "E_INDEPENDENT_AUTHORIZATION_STORAGE", true, 3000L, e11);
            }
        } catch (Throwable th2) {
            Arrays.fill(bytes, (byte) 0);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object m66524a(JsonObject jsonObject) {
        m66530c(jsonObject);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m66526a(final JsonObject jsonObject, final JsonObject jsonObject2) {
        m66525a(new InterfaceC12099g() { // from class: dk.d
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12099g
            public final Object run() {
                return this.f73829a.m66528b(jsonObject, jsonObject2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final JsonObject m66523a() {
        return (JsonObject) m66525a(new InterfaceC12099g() { // from class: dk.f
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12099g
            public final Object run() {
                return this.f73834a.m66527b();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static String m66521a(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            return sb2.toString();
        } catch (GeneralSecurityException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m66522a(File file) throws IOException {
        FileDescriptor fileDescriptorOpen = null;
        try {
            try {
                fileDescriptorOpen = Os.open(file.getPath(), OsConstants.O_RDONLY, 0);
                Os.fsync(fileDescriptorOpen);
                if (fileDescriptorOpen != null) {
                    try {
                        Os.close(fileDescriptorOpen);
                    } catch (ErrnoException e10) {
                        throw new IOException("journal directory close", e10);
                    }
                }
            } catch (ErrnoException e11) {
                throw new IOException("journal directory sync", e11);
            }
        } catch (Throwable th2) {
            if (fileDescriptorOpen != null) {
                try {
                    Os.close(fileDescriptorOpen);
                } catch (ErrnoException e12) {
                    throw new IOException("journal directory close", e12);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object m66528b(JsonObject jsonObject, JsonObject jsonObject2) {
        if (Objects.equals(jsonObject, m66527b())) {
            m66530c(jsonObject2);
            return null;
        }
        C0315s1.m1252a(WaErrorCode.CLOSED, "E_INDEPENDENT_AUTHORIZATION_CHANGED");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m66529b(final JsonObject jsonObject) {
        m66525a(new InterfaceC12099g() { // from class: dk.e
            @Override // com.watchchat.whatsapp.sdk.internal.obfuscated.InterfaceC12099g
            public final Object run() {
                return this.f73832a.m66524a(jsonObject);
            }
        });
    }
}
