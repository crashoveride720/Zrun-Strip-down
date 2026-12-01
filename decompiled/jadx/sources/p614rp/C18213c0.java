package p614rp;

import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import p765yn.C20807v;

/* JADX INFO: renamed from: rp.c0 */
/* JADX INFO: loaded from: classes5.dex */
public class C18213c0 extends AbstractC18249s {
    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: F */
    public List<C18238m0> mo88541F(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        List<C18238m0> listM88547f0 = m88547f0(c18238m0, true);
        listM88547f0.getClass();
        return listM88547f0;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: W */
    public C18247r mo88542W(C18238m0 c18238m0) {
        c18238m0.getClass();
        File file = c18238m0.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new C18247r(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: Z */
    public AbstractC18245q mo88543Z(C18238m0 c18238m0) {
        c18238m0.getClass();
        return new C18207a0(false, new RandomAccessFile(c18238m0.toFile(), "r"));
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: c0 */
    public InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        if (z10) {
            m88548h0(c18238m0);
        }
        return C18222f0.m88581h(c18238m0.toFile(), false, 1, null);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: d */
    public InterfaceC18258w0 mo88544d(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        if (z10) {
            m88549i0(c18238m0);
        }
        return C18219e0.m88565h(c18238m0.toFile(), true);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e */
    public void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException {
        c18238m0.getClass();
        c18238m1.getClass();
        if (c18238m0.toFile().renameTo(c18238m1.toFile())) {
            return;
        }
        throw new IOException("failed to move " + c18238m0 + " to " + c18238m1);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e0 */
    public InterfaceC18262y0 mo88546e0(C18238m0 c18238m0) {
        c18238m0.getClass();
        return C18219e0.m88569l(c18238m0.toFile());
    }

    /* JADX INFO: renamed from: f0 */
    public final List<C18238m0> m88547f0(C18238m0 c18238m0, boolean z10) throws IOException {
        File file = c18238m0.toFile();
        String[] list = file.list();
        if (list == null) {
            if (!z10) {
                return null;
            }
            if (file.exists()) {
                C18217d1.m88556a("failed to list ", c18238m0);
                return null;
            }
            C18220e1.m88572a("no such file: ", c18238m0);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(c18238m0.m88698l(str));
        }
        C20807v.m97738y(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m88548h0(C18238m0 c18238m0) throws IOException {
        if (m88774D(c18238m0)) {
            C18210b0.m88530a(c18238m0, " already exists.");
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m88549i0(C18238m0 c18238m0) throws IOException {
        if (m88774D(c18238m0)) {
            return;
        }
        C18210b0.m88530a(c18238m0, " doesn't exist.");
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: k */
    public void mo88550k(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        if (c18238m0.toFile().mkdir()) {
            return;
        }
        C18247r c18247rMo88542W = mo88542W(c18238m0);
        if (c18247rMo88542W == null || !c18247rMo88542W.m88771f()) {
            C18217d1.m88556a("failed to create directory: ", c18238m0);
        } else if (z10) {
            C18210b0.m88530a(c18238m0, " already exists.");
        }
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: n */
    public void mo88551n(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = c18238m0.toFile();
        if (file.delete()) {
            return;
        }
        if (file.exists()) {
            C18217d1.m88556a("failed to delete ", c18238m0);
        } else if (z10) {
            C18220e1.m88572a("no such file: ", c18238m0);
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
