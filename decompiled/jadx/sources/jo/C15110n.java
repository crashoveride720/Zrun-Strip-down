package jo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p687vo.C19614g0;

/* JADX INFO: renamed from: jo.n */
/* JADX INFO: loaded from: classes5.dex */
public class C15110n extends C15109m {
    /* JADX INFO: renamed from: A */
    public static File m78129A(File file, String str) {
        file.getClass();
        str.getClass();
        return m78135z(file, new File(str));
    }

    /* JADX INFO: renamed from: u */
    public static final File m78130u(File file, File file2, boolean z10, int i10) throws IllegalAccessException, IOException, InvocationTargetException {
        file.getClass();
        file2.getClass();
        if (!file.exists()) {
            throw new C15112p(file, null, "The source file doesn't exist.", 2, null);
        }
        if (file2.exists()) {
            if (!z10) {
                throw new C15102f(file, file2, "The destination file already exists.");
            }
            if (!file2.delete()) {
                throw new C15102f(file, file2, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (file2.mkdirs()) {
                return file2;
            }
            throw new C15103g(file, file2, "Failed to create target directory.");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                C15098b.m78090a(fileInputStream, fileOutputStream, i10);
                C15099c.m78093a(fileOutputStream, null);
                C15099c.m78093a(fileInputStream, null);
                return file2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C15099c.m78093a(fileInputStream, th4);
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ File m78131v(File file, File file2, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 8192;
        }
        return m78130u(file, file2, z10, i10);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m78132w(File file) {
        file.getClass();
        while (true) {
            boolean z10 = true;
            for (File file2 : C15109m.m78128t(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z10) {
                    }
                }
                z10 = false;
            }
            return z10;
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m78133x(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return C19614g0.m93894Z0(name, '.', "");
    }

    /* JADX INFO: renamed from: y */
    public static String m78134y(File file) {
        file.getClass();
        String name = file.getName();
        name.getClass();
        return C19614g0.m93916k1(name, ".", null, 2, null);
    }

    /* JADX INFO: renamed from: z */
    public static final File m78135z(File file, File file2) {
        file.getClass();
        file2.getClass();
        if (C15106j.m78110b(file2)) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() != 0) {
            char c10 = File.separatorChar;
            if (!C19614g0.m93901d0(string, c10, false, 2, null)) {
                return new File(string + c10 + file2);
            }
        }
        return new File(string + file2);
    }
}
