package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.support.v4.media.session.PlaybackStateCompat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.C3007c0;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.WaErrorCode;
import com.watchchat.whatsapp.sdk.WaException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.C */
/* JADX INFO: loaded from: classes5.dex */
public final class C12064C {

    /* JADX INFO: renamed from: a */
    public final File f69028a;

    /* JADX INFO: renamed from: b */
    public final File f69029b;

    /* JADX INFO: renamed from: c */
    public String f69030c;

    /* JADX INFO: renamed from: d */
    public HashMap f69031d;

    public C12064C(String str, String str2) {
        File file = new File(str, "watchchat-wa-native-poc");
        this.f69028a = new File(file, str2 + ".sends-v2");
        this.f69029b = new File(file, str2 + ".sends");
    }

    /* JADX INFO: renamed from: c */
    public static void m66428c(File file) throws IOException {
        if (file == null) {
            C2923a0.m12816a("missing send journal directory");
            return;
        }
        FileDescriptor fileDescriptorOpen = null;
        try {
            try {
                fileDescriptorOpen = Os.open(file.getAbsolutePath(), OsConstants.O_RDONLY, 0);
                Os.fsync(fileDescriptorOpen);
                if (fileDescriptorOpen != null) {
                    try {
                        Os.close(fileDescriptorOpen);
                    } catch (ErrnoException e10) {
                        throw new IOException("send journal directory close failed", e10);
                    }
                }
            } catch (ErrnoException e11) {
                throw new IOException("send journal directory sync failed", e11);
            }
        } catch (Throwable th2) {
            if (fileDescriptorOpen != null) {
                try {
                    Os.close(fileDescriptorOpen);
                } catch (ErrnoException e12) {
                    throw new IOException("send journal directory close failed", e12);
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a6, code lost:
    
        if (r9.equals(r0) != false) goto L73;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m66432a(String str) {
        try {
            if (!str.matches("[1-9][0-9]*@(s\\.whatsapp\\.net|lid)")) {
                throw new WaException(WaErrorCode.NOT_LOGGED_IN, "verified account ID required");
            }
            String str2 = this.f69030c;
            if (str2 != null && !str2.equals(str)) {
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "slot send journal belongs to another WhatsApp account");
            }
            File file = new File(this.f69028a, "owner.json");
            boolean zExists = this.f69028a.exists();
            File file2 = this.f69028a;
            if (zExists) {
                if (file2.isDirectory() && file.isFile()) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            if (file.length() <= 0 || file.length() > 512) {
                                throw new IOException("owner size");
                            }
                            int length = (int) file.length();
                            byte[] bArr = new byte[length];
                            int i10 = 0;
                            while (i10 < length) {
                                int i11 = fileInputStream.read(bArr, i10, length - i10);
                                if (i11 < 0) {
                                    throw new IOException("short owner");
                                }
                                i10 += i11;
                            }
                            JsonObject asJsonObject = JsonParser.parseString(new String(bArr, StandardCharsets.UTF_8)).getAsJsonObject();
                            if (asJsonObject.get("version").getAsInt() != 2) {
                                throw new IOException("owner version");
                            }
                            String asString = asJsonObject.get("accountId").getAsString();
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException | RuntimeException e10) {
                        throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "send journal owner cannot be verified", false, 0L, e10);
                    }
                }
                throw new WaException(WaErrorCode.ACCOUNT_MISMATCH, "slot send journal owner is missing or different");
            }
            boolean zMkdirs = file2.mkdirs();
            File file3 = null;
            try {
                if (!zMkdirs) {
                    throw m66423a((IOException) null);
                }
                try {
                    m66428c(this.f69028a.getParentFile());
                    File fileCreateTempFile = File.createTempFile("owner-", ".tmp", this.f69028a);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("version", (Number) 2);
                    jsonObject.addProperty("accountId", str);
                    FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                    try {
                        fileOutputStream.write(jsonObject.toString().getBytes(StandardCharsets.UTF_8));
                        fileOutputStream.getFD().sync();
                        fileOutputStream.close();
                        if (file.exists() || !fileCreateTempFile.renameTo(file)) {
                            throw new IOException("owner rename");
                        }
                        m66428c(this.f69028a);
                        if (fileCreateTempFile.exists()) {
                            fileCreateTempFile.delete();
                        }
                    } catch (Throwable th4) {
                        try {
                            fileOutputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (IOException e11) {
                    throw m66423a(e11);
                }
            } catch (Throwable th6) {
                if (0 == 0 || !file3.exists()) {
                    throw th6;
                }
                file3.delete();
                throw th6;
            }
            this.f69030c = str;
        } catch (Throwable th7) {
            throw th7;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C12063B m66434b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                if (file.length() <= 0 || file.length() > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                    throw new IOException("invalid send journal size");
                }
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                int i10 = 0;
                while (i10 < length) {
                    int i11 = fileInputStream.read(bArr, i10, length - i10);
                    if (i11 < 0) {
                        throw new IOException("short send journal");
                    }
                    i10 += i11;
                }
                JsonObject asJsonObject = JsonParser.parseString(new String(bArr, StandardCharsets.UTF_8)).getAsJsonObject();
                if (asJsonObject.get("version").getAsInt() != 2 || !this.f69030c.equals(asJsonObject.get("accountId").getAsString())) {
                    throw new IOException("send journal owner/version");
                }
                String asString = asJsonObject.get("clientId").getAsString();
                String asString2 = asJsonObject.get("targetId").getAsString();
                String asString3 = asJsonObject.get("fingerprint").getAsString();
                String asString4 = asJsonObject.get("remoteId").getAsString();
                if (asString.isEmpty() || asString2.isEmpty() || !asString3.matches("[0-9a-f]{64}") || !file.getName().startsWith(m66425a("send-id", asString))) {
                    throw new IOException("send journal identity");
                }
                C12063B c12063b = new C12063B(asString, asString2, asString3, asString4);
                fileInputStream.close();
                return c12063b;
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException | RuntimeException e10) {
            throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "send journal cannot establish the prior outcome", false, 0L, e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C12063B m66435b(String str) {
        if (this.f69030c != null) {
            if (new File(this.f69029b, m66425a("send-id", str).concat(".accepted")).exists() || new File(this.f69029b, m66425a("send-id", str).concat(".pending")).exists()) {
                throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "legacy send outcome is unknown; use a new client message ID");
            }
            File fileM66429a = m66429a(str, ".accepted");
            if (fileM66429a.isFile()) {
                return m66434b(fileM66429a);
            }
            File fileM66429a2 = m66429a(str, ".pending");
            return fileM66429a2.isFile() ? m66434b(fileM66429a2) : null;
        }
        throw new WaException(WaErrorCode.NOT_LOGGED_IN, "verified WhatsApp account is required for send journal access");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C12063B m66436b(String str, String str2) {
        if (this.f69030c != null) {
            List<C12063B> list = (List) ((HashMap) m66430a()).get(str);
            if (list == null) {
                return null;
            }
            C12063B c12063b = null;
            for (C12063B c12063b2 : list) {
                if (str2 == null || str2.equals(c12063b2.f69025b)) {
                    if (c12063b != null) {
                        return null;
                    }
                    c12063b = c12063b2;
                }
            }
            return c12063b;
        }
        throw new WaException(WaErrorCode.NOT_LOGGED_IN, "verified WhatsApp account is required for send journal access");
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m66437b() {
        m66426a(this.f69028a);
        m66426a(this.f69029b);
        this.f69031d = null;
        this.f69030c = null;
    }

    /* JADX INFO: renamed from: a */
    public final Map m66430a() {
        HashMap map = this.f69031d;
        if (map != null) {
            return map;
        }
        HashMap map2 = new HashMap();
        File[] fileArrListFiles = this.f69028a.listFiles(new FilenameFilter() { // from class: dk.a
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return str.endsWith(".accepted");
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                C12063B c12063bM66434b = m66434b(file);
                String str = c12063bM66434b.f69027d;
                List arrayList = (List) map2.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map2.put(str, arrayList);
                }
                arrayList.add(c12063bM66434b);
            }
        }
        this.f69031d = map2;
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static void m66426a(File file) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw m66423a((IOException) null);
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.isFile() || !file2.delete()) {
                    throw m66423a((IOException) null);
                }
            }
            if (!file.delete()) {
                throw m66423a((IOException) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m66429a(String str, String str2) {
        return new File(this.f69028a, m66425a("send-id", str).concat(str2));
    }

    /* JADX INFO: renamed from: a */
    public static String m66425a(String... strArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            for (String str : strArr) {
                byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                int length = bytes.length;
                messageDigest.update((byte) (length >>> 24));
                messageDigest.update((byte) (length >>> 16));
                messageDigest.update((byte) (length >>> 8));
                messageDigest.update((byte) length);
                messageDigest.update(bytes);
            }
            return m66424a(messageDigest.digest());
        } catch (NoSuchAlgorithmException e10) {
            C3007c0.m13286a(e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66424a(byte[] bArr) {
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = i10 * 2;
            byte b10 = bArr[i10];
            cArr[i11] = charArray[(b10 & 255) >>> 4];
            cArr[i11 + 1] = charArray[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m66433a(String str, String str2, String str3) {
        if (this.f69030c != null) {
            if (str.length() > 256) {
                throw new WaException(WaErrorCode.INVALID_ARGUMENT, "client message ID is too long");
            }
            if (m66435b(str) != null) {
                throw new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "send reservation already exists");
            }
            m66431a(m66429a(str, ".pending"), new C12063B(str, str2, str3, ""));
        } else {
            throw new WaException(WaErrorCode.NOT_LOGGED_IN, "verified WhatsApp account is required for send journal access");
        }
    }

    /* JADX INFO: renamed from: a */
    public static WaException m66423a(IOException iOException) {
        return new WaException(WaErrorCode.SEND_OUTCOME_UNKNOWN, "durable send journal is unavailable", false, 0L, iOException);
    }

    /* JADX INFO: renamed from: a */
    public final void m66431a(File file, C12063B c12063b) {
        ArrayList arrayList = new ArrayList();
        for (File parentFile = this.f69028a; parentFile != null && !parentFile.isDirectory(); parentFile = parentFile.getParentFile()) {
            arrayList.add(parentFile);
        }
        File file2 = null;
        if (!this.f69028a.isDirectory() && !this.f69028a.mkdirs()) {
            throw m66423a((IOException) null);
        }
        try {
            try {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    m66428c(((File) arrayList.get(size)).getParentFile());
                }
                m66428c(this.f69028a.getParentFile());
                File fileCreateTempFile = File.createTempFile("send-", ".tmp", this.f69028a);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("version", (Number) 2);
                jsonObject.addProperty("accountId", this.f69030c);
                jsonObject.addProperty("clientId", c12063b.f69024a);
                jsonObject.addProperty("targetId", c12063b.f69025b);
                jsonObject.addProperty("fingerprint", c12063b.f69026c);
                jsonObject.addProperty("remoteId", c12063b.f69027d);
                byte[] bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
                if (bytes.length > 4096) {
                    throw new IOException("send journal too large");
                }
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.write(bytes);
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    fileOutputStream.close();
                    if (file.exists() || !fileCreateTempFile.renameTo(file)) {
                        throw new IOException("send journal atomic rename failed");
                    }
                    m66428c(this.f69028a);
                    if (fileCreateTempFile.exists()) {
                        fileCreateTempFile.delete();
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                throw m66423a(e10);
            }
        } catch (Throwable th4) {
            if (0 != 0 && file2.exists()) {
                file2.delete();
            }
            throw th4;
        }
    }
}
