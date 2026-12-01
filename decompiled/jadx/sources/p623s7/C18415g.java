package p623s7;

import android.util.Pair;
import com.jieli.watchtool.tool.upgrade.OTAManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p676v7.C19220e;

/* JADX INFO: renamed from: s7.g */
/* JADX INFO: loaded from: classes.dex */
public class C18415g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18413e f93954a;

    public C18415g(InterfaceC18413e interfaceC18413e) {
        this.f93954a = interfaceC18413e;
    }

    /* JADX INFO: renamed from: c */
    public static String m89351c(String str, EnumC18411c enumC18411c, boolean z10) {
        String strM89350b = z10 ? enumC18411c.m89350b() : enumC18411c.f93953a;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - strM89350b.length();
        if (strReplaceAll.length() > length) {
            strReplaceAll = m89352e(strReplaceAll, length);
        }
        return "lottie_cache_" + strReplaceAll + strM89350b;
    }

    /* JADX INFO: renamed from: e */
    public static String m89352e(String str, int i10) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            return str.substring(0, i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89353a() {
        File fileM89356f = m89356f();
        if (fileM89356f.exists()) {
            File[] fileArrListFiles = fileM89356f.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
            fileM89356f.delete();
        }
    }

    /* JADX INFO: renamed from: b */
    public Pair<EnumC18411c, InputStream> m89354b(String str) {
        EnumC18411c enumC18411c;
        try {
            File fileM89355d = m89355d(str);
            if (fileM89355d == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(fileM89355d);
            if (fileM89355d.getAbsolutePath().endsWith(OTAManager.OTA_ZIP_SUFFIX)) {
                enumC18411c = EnumC18411c.ZIP;
            } else {
                enumC18411c = fileM89355d.getAbsolutePath().endsWith(".gz") ? EnumC18411c.GZIP : EnumC18411c.JSON;
            }
            C19220e.m92796a("Cache hit for " + str + " at " + fileM89355d.getAbsolutePath());
            return new Pair<>(enumC18411c, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final File m89355d(String str) throws FileNotFoundException {
        File file = new File(m89356f(), m89351c(str, EnumC18411c.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m89356f(), m89351c(str, EnumC18411c.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        File file3 = new File(m89356f(), m89351c(str, EnumC18411c.GZIP, false));
        if (file3.exists()) {
            return file3;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final File m89356f() {
        File fileMo10720a = this.f93954a.mo10720a();
        if (fileMo10720a.isFile()) {
            fileMo10720a.delete();
        }
        if (!fileMo10720a.exists()) {
            fileMo10720a.mkdirs();
        }
        return fileMo10720a;
    }

    /* JADX INFO: renamed from: g */
    public void m89357g(String str, EnumC18411c enumC18411c) {
        File file = new File(m89356f(), m89351c(str, enumC18411c, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        C19220e.m92796a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        C19220e.m92798c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: h */
    public File m89358h(String str, InputStream inputStream, EnumC18411c enumC18411c) throws IOException {
        File file = new File(m89356f(), m89351c(str, enumC18411c, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStream.close();
            throw th3;
        }
    }
}
