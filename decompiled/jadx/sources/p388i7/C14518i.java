package p388i7;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import p739xn.C20221e0;

/* JADX INFO: renamed from: i7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C14518i {
    /* JADX INFO: renamed from: a */
    public static final Bitmap m75863a(MediaMetadataRetriever mediaMetadataRetriever, int i10, Bitmap.Config config) {
        MediaMetadataRetriever.BitmapParams bitmapParamsM75857a = C14512c.m75857a();
        bitmapParamsM75857a.setPreferredConfig(config);
        C20221e0 c20221e0 = C20221e0.f100007a;
        return mediaMetadataRetriever.getFrameAtIndex(i10, bitmapParamsM75857a);
    }

    /* JADX INFO: renamed from: b */
    public static final Bitmap m75864b(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getFrameAtTime(j10, i10);
        }
        MediaMetadataRetriever.BitmapParams bitmapParamsM75857a = C14512c.m75857a();
        bitmapParamsM75857a.setPreferredConfig(config);
        return mediaMetadataRetriever.getFrameAtTime(j10, i10, bitmapParamsM75857a);
    }

    /* JADX INFO: renamed from: c */
    public static final Bitmap m75865c(MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, i11, i12);
        }
        MediaMetadataRetriever.BitmapParams bitmapParamsM75857a = C14512c.m75857a();
        bitmapParamsM75857a.setPreferredConfig(config);
        return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, i11, i12, bitmapParamsM75857a);
    }
}
