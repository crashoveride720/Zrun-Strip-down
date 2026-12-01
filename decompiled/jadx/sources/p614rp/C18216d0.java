package p614rp;

import com.baidu.p055ar.C2923a0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;

/* JADX INFO: renamed from: rp.d0 */
/* JADX INFO: loaded from: classes5.dex */
public class C18216d0 extends C18213c0 {
    @Override // p614rp.C18213c0, p614rp.AbstractC18249s
    /* JADX INFO: renamed from: W */
    public C18247r mo88542W(C18238m0 c18238m0) {
        c18238m0.getClass();
        return m88554o0(c18238m0.m88700o());
    }

    @Override // p614rp.C18213c0, p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e */
    public void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException {
        c18238m0.getClass();
        c18238m1.getClass();
        try {
            Files.move(c18238m0.m88700o(), c18238m1.m88700o(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            C2923a0.m12816a("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final C18247r m88554o0(Path path) {
        path.getClass();
        try {
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(path) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            C18238m0 c18238m0M88704f = symbolicLink != null ? C18238m0.a.m88704f(C18238m0.f93349b, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM88555p0 = fileTimeCreationTime != null ? m88555p0(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM88555p1 = fileTimeLastModifiedTime != null ? m88555p0(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C18247r(zIsRegularFile, zIsDirectory, c18238m0M88704f, lValueOf, lM88555p0, lM88555p1, fileTimeLastAccessTime != null ? m88555p0(fileTimeLastAccessTime) : null, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final Long m88555p0(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // p614rp.C18213c0
    public String toString() {
        return "NioSystemFileSystem";
    }
}
