package p433k8;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import p614rp.C18217d1;

/* JADX INFO: renamed from: k8.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C15268c {

    /* JADX INFO: renamed from: a */
    public static final Charset f82576a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b */
    public static final Charset f82577b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static void m78992a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m78993b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            C18217d1.m88556a("not a readable directory: ", file);
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m78993b(file2);
            }
            if (!file2.delete()) {
                C18217d1.m88556a("failed to delete file: ", file2);
                return;
            }
        }
    }
}
