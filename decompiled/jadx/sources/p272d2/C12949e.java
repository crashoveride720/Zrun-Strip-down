package p272d2;

import android.net.Uri;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: d2.e */
/* JADX INFO: loaded from: classes.dex */
public class C12949e extends AbstractC12945a {

    /* JADX INFO: renamed from: b */
    public File f73285b;

    public C12949e(AbstractC12945a abstractC12945a, File file) {
        super(abstractC12945a);
        this.f73285b = file;
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: a */
    public AbstractC12945a mo69843a(String str) {
        File file = new File(this.f73285b, str);
        if (file.isDirectory() || file.mkdir()) {
            return new C12949e(this, file);
        }
        return null;
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: b */
    public AbstractC12945a mo69844b(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = str2 + "." + extensionFromMimeType;
        }
        File file = new File(this.f73285b, str2);
        try {
            file.createNewFile();
            return new C12949e(this, file);
        } catch (IOException e10) {
            Log.w("DocumentFile", "Failed to createFile: " + e10);
            return null;
        }
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: c */
    public boolean mo69845c() {
        return this.f73285b.exists();
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: g */
    public String mo69847g() {
        return this.f73285b.getName();
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: i */
    public Uri mo69849i() {
        return Uri.fromFile(this.f73285b);
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: j */
    public boolean mo69850j() {
        return this.f73285b.isDirectory();
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: k */
    public boolean mo69851k() {
        return this.f73285b.isFile();
    }

    @Override // p272d2.AbstractC12945a
    /* JADX INFO: renamed from: l */
    public AbstractC12945a[] mo69852l() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.f73285b.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                arrayList.add(new C12949e(this, file));
            }
        }
        return (AbstractC12945a[]) arrayList.toArray(new AbstractC12945a[arrayList.size()]);
    }
}
