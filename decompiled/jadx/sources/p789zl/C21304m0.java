package p789zl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: zl.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21304m0 {

    /* JADX INFO: renamed from: a */
    public static final C21304m0 f103168a = new C21304m0();

    /* JADX INFO: renamed from: a */
    public final void m99246a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    /* JADX INFO: renamed from: b */
    public final File m99247b(Context context) {
        context.getClass();
        File file = new File(m99249d(context), "bracelet_ota.ufw");
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m99249d(context), "bracelet_ui.ufw");
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final File m99248c(Context context, String str) {
        context.getClass();
        str.getClass();
        return new File(m99249d(context), C15526s.m79938b(str, "UI") ? "bracelet_ui.ufw" : "bracelet_ota.ufw");
    }

    /* JADX INFO: renamed from: d */
    public final File m99249d(Context context) {
        context.getClass();
        File file = new File(context.getFilesDir(), "upgrade");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
