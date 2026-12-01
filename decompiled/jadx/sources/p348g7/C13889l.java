package p348g7;

import android.os.StatFs;
import java.io.File;
import p614rp.AbstractC18249s;
import p614rp.C18238m0;

/* JADX INFO: renamed from: g7.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13889l {
    /* JADX INFO: renamed from: a */
    public static final long m73670a(AbstractC18249s abstractC18249s, C18238m0 c18238m0) {
        File file = c18238m0.toFile();
        file.mkdir();
        StatFs statFs = new StatFs(file.getAbsolutePath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }
}
