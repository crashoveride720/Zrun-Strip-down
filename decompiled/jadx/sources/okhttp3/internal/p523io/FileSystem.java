package okhttp3.internal.p523io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p614rp.C18217d1;
import p614rp.C18219e0;
import p614rp.C18222f0;
import p614rp.InterfaceC18258w0;
import p614rp.InterfaceC18262y0;

/* JADX INFO: loaded from: classes5.dex */
public interface FileSystem {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class SystemFileSystem implements FileSystem {
            @Override // okhttp3.internal.p523io.FileSystem
            public InterfaceC18258w0 appendingSink(File file) throws FileNotFoundException {
                file.getClass();
                try {
                    return C18219e0.m88558a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C18219e0.m88558a(file);
                }
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public void delete(File file) throws IOException {
                file.getClass();
                if (file.delete() || !file.exists()) {
                    return;
                }
                C18217d1.m88556a("failed to delete ", file);
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public void deleteContents(File file) throws IOException {
                file.getClass();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    C18217d1.m88556a("not a readable directory: ", file);
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        deleteContents(file2);
                    }
                    if (!file2.delete()) {
                        C18217d1.m88556a("failed to delete ", file2);
                        return;
                    }
                }
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public boolean exists(File file) {
                file.getClass();
                return file.exists();
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public void rename(File file, File file2) throws IOException {
                file.getClass();
                file2.getClass();
                delete(file2);
                if (file.renameTo(file2)) {
                    return;
                }
                throw new IOException("failed to rename " + file + " to " + file2);
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public InterfaceC18258w0 sink(File file) throws FileNotFoundException {
                file.getClass();
                try {
                    return C18222f0.m88581h(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C18222f0.m88581h(file, false, 1, null);
                }
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public long size(File file) {
                file.getClass();
                return file.length();
            }

            @Override // okhttp3.internal.p523io.FileSystem
            public InterfaceC18262y0 source(File file) throws FileNotFoundException {
                file.getClass();
                return C18219e0.m88569l(file);
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private Companion() {
        }
    }

    InterfaceC18258w0 appendingSink(File file) throws FileNotFoundException;

    void delete(File file) throws IOException;

    void deleteContents(File file) throws IOException;

    boolean exists(File file);

    void rename(File file, File file2) throws IOException;

    InterfaceC18258w0 sink(File file) throws FileNotFoundException;

    long size(File file);

    InterfaceC18262y0 source(File file) throws FileNotFoundException;
}
