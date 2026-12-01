package p677v8;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import p510o8.InterfaceC16723v;
import p555p8.C17420e;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C19260p {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC17419d f97284a = new a();

    /* JADX INFO: renamed from: v8.p$a */
    public class a extends C17420e {
        @Override // p555p8.C17420e, p555p8.InterfaceC17419d
        /* JADX INFO: renamed from: c */
        public void mo85182c(Bitmap bitmap) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16723v<Bitmap> m92994a(InterfaceC17419d interfaceC17419d, Drawable drawable, int i10, int i11) {
        Bitmap bitmapM92995b;
        Drawable current = drawable.getCurrent();
        boolean z10 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM92995b = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapM92995b = null;
        } else {
            bitmapM92995b = m92995b(interfaceC17419d, current, i10, i11);
            z10 = true;
        }
        if (!z10) {
            interfaceC17419d = f97284a;
        }
        return C19250f.m92939e(bitmapM92995b, interfaceC17419d);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m92995b(InterfaceC17419d interfaceC17419d, Drawable drawable, int i10, int i11) {
        if (i10 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i11 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i10 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i11 = drawable.getIntrinsicHeight();
        }
        Lock lockM92900h = C19245c0.m92900h();
        lockM92900h.lock();
        Bitmap bitmapMo85183d = interfaceC17419d.mo85183d(i10, i11, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo85183d);
            drawable.setBounds(0, 0, i10, i11);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo85183d;
        } finally {
            lockM92900h.unlock();
        }
    }
}
