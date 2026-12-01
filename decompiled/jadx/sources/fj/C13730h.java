package fj;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: fj.h */
/* JADX INFO: loaded from: classes2.dex */
public class C13730h implements InterfaceC13726d {

    /* JADX INFO: renamed from: a */
    public BitmapRegionDecoder f76585a;

    /* JADX INFO: renamed from: b */
    public final Object f76586b = new Object();

    @Override // fj.InterfaceC13726d
    /* JADX INFO: renamed from: a */
    public void mo73104a() {
        this.f76585a.recycle();
    }

    @Override // fj.InterfaceC13726d
    /* JADX INFO: renamed from: b */
    public Point mo73105b(Context context, Uri uri) throws Exception {
        int identifier;
        String string = uri.toString();
        if (string.startsWith("android.resource://")) {
            String authority = uri.getAuthority();
            Resources resources = context.getPackageName().equals(authority) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            int size = pathSegments.size();
            if (size == 2 && pathSegments.get(0).equals("drawable")) {
                identifier = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
            } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    identifier = 0;
                }
            } else {
                identifier = 0;
            }
            this.f76585a = BitmapRegionDecoder.newInstance(context.getResources().openRawResource(identifier), false);
        } else if (string.startsWith("file:///android_asset/")) {
            this.f76585a = BitmapRegionDecoder.newInstance(context.getAssets().open(string.substring(22), 1), false);
        } else if (string.startsWith("file://")) {
            this.f76585a = BitmapRegionDecoder.newInstance(string.substring(7), false);
        } else {
            InputStream inputStreamOpenInputStream = null;
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                this.f76585a = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
            } finally {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return new Point(this.f76585a.getWidth(), this.f76585a.getHeight());
    }

    @Override // fj.InterfaceC13726d
    /* JADX INFO: renamed from: c */
    public boolean mo73106c() {
        BitmapRegionDecoder bitmapRegionDecoder = this.f76585a;
        return (bitmapRegionDecoder == null || bitmapRegionDecoder.isRecycled()) ? false : true;
    }

    @Override // fj.InterfaceC13726d
    /* JADX INFO: renamed from: d */
    public Bitmap mo73107d(Rect rect, int i10) {
        Bitmap bitmapDecodeRegion;
        synchronized (this.f76586b) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = i10;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                bitmapDecodeRegion = this.f76585a.decodeRegion(rect, options);
                if (bitmapDecodeRegion == null) {
                    throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bitmapDecodeRegion;
    }
}
