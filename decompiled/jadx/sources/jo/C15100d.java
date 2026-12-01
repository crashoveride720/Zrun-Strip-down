package jo;

import java.io.File;

/* JADX INFO: renamed from: jo.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15100d {
    /* JADX INFO: renamed from: b */
    public static final String m78095b(File file, File file2, String str) {
        StringBuilder sb2 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb2.append(" -> " + file2);
        }
        if (str != null) {
            sb2.append(": ".concat(str));
        }
        return sb2.toString();
    }
}
