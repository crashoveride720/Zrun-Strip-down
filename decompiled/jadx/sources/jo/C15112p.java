package jo;

import java.io.File;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: jo.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C15112p extends C15103g {
    public /* synthetic */ C15112p(File file, File file2, String str, int i10, C15509j c15509j) {
        this(file, (i10 & 2) != 0 ? null : file2, (i10 & 4) != 0 ? null : str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15112p(File file, File file2, String str) {
        super(file, file2, str);
        file.getClass();
    }
}
