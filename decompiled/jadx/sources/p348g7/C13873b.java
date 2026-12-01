package p348g7;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: g7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13873b {
    /* JADX INFO: renamed from: a */
    public static final int m73613a(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                return bitmap.getWidth() * bitmap.getHeight() * m73614b(bitmap.getConfig());
            }
        }
        StringBuilder sb2 = new StringBuilder("Cannot obtain size for recycled bitmap: ");
        sb2.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb2.append(" [");
        sb2.append(width);
        sb2.append(" x ");
        sb2.append(height);
        sb2.append("] + ");
        sb2.append(config);
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: b */
    public static final int m73614b(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444) {
            return 2;
        }
        return config == Bitmap.Config.RGBA_F16 ? 8 : 4;
    }

    /* JADX INFO: renamed from: c */
    public static final Bitmap.Config m73615c(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        return config == null ? Bitmap.Config.ARGB_8888 : config;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m73616d(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }

    /* JADX INFO: renamed from: e */
    public static final Bitmap.Config m73617e(Bitmap.Config config) {
        return (config == null || m73616d(config)) ? Bitmap.Config.ARGB_8888 : config;
    }
}
