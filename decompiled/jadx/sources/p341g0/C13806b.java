package p341g0;

import android.media.Image;
import android.media.ImageWriter;
import android.view.Surface;

/* JADX INFO: renamed from: g0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13806b {
    /* JADX INFO: renamed from: a */
    public static void m73267a(ImageWriter imageWriter) {
        imageWriter.close();
    }

    /* JADX INFO: renamed from: b */
    public static Image m73268b(ImageWriter imageWriter) {
        return imageWriter.dequeueInputImage();
    }

    /* JADX INFO: renamed from: c */
    public static ImageWriter m73269c(Surface surface, int i10) {
        return ImageWriter.newInstance(surface, i10);
    }

    /* JADX INFO: renamed from: d */
    public static void m73270d(ImageWriter imageWriter, Image image) {
        imageWriter.queueInputImage(image);
    }
}
