package p789zl;

import android.graphics.Bitmap;
import java.util.Collection;

/* JADX INFO: renamed from: zl.w0 */
/* JADX INFO: loaded from: classes5.dex */
public class C21324w0 {
    /* JADX INFO: renamed from: a */
    public static boolean m99384a(Bitmap bitmap) {
        return bitmap == null || bitmap.isRecycled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static <T> boolean m99385b(T t10) {
        if (t10 instanceof Bitmap) {
            return m99384a((Bitmap) t10);
        }
        if (t10 instanceof String) {
            return m99386c((String) t10);
        }
        if (t10 instanceof Collection) {
            return m99387d((Collection) t10);
        }
        return t10 == 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m99386c(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: d */
    public static <T> boolean m99387d(Collection<T> collection) {
        return collection == null || collection.size() == 0;
    }
}
