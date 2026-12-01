package p272d2;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import java.util.concurrent.ExecutorService;
import p270d0.C12938c;

/* JADX INFO: renamed from: d2.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C12946b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m69853a(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            C12938c.m69831a((ExecutorService) obj);
            return;
        }
        if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
            return;
        }
        if (obj instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) obj).release();
        } else if (obj instanceof MediaDrm) {
            ((MediaDrm) obj).release();
        } else {
            C12947c.m69854a(obj);
        }
    }
}
