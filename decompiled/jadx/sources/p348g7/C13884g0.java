package p348g7;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Looper;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.C1242f;
import kotlin.jvm.internal.C15526s;
import p045c7.EnumC2141f;
import p490n6.C16397a;
import p490n6.C16410g0;
import p490n6.C16414i0;
import p490n6.InterfaceC16420n;
import p765yn.C20771a0;

/* JADX INFO: renamed from: g7.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13884g0 {

    /* JADX INFO: renamed from: a */
    public static final ColorSpace f77192a = null;

    /* JADX INFO: renamed from: b */
    public static final Bitmap.Config[] f77193b = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};

    /* JADX INFO: renamed from: c */
    public static final Bitmap.Config f77194c = Bitmap.Config.HARDWARE;

    /* JADX INFO: renamed from: g7.g0$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77195a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f77196b;

        static {
            int[] iArr = new int[InterfaceC13897t.a.values().length];
            try {
                iArr[InterfaceC13897t.a.Verbose.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC13897t.a.Debug.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC13897t.a.Info.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InterfaceC13897t.a.Warn.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InterfaceC13897t.a.Error.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f77195a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            try {
                iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f77196b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Bitmap.Config m73649a() {
        return f77194c;
    }

    /* JADX INFO: renamed from: b */
    public static final int m73650b(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    /* JADX INFO: renamed from: c */
    public static final ColorSpace m73651c() {
        return f77192a;
    }

    /* JADX INFO: renamed from: d */
    public static final int m73652d(Configuration configuration) {
        return configuration.uiMode & 48;
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC2141f m73653e(ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i10 = scaleType == null ? -1 : a.f77196b[scaleType.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? EnumC2141f.FIT : EnumC2141f.FILL;
    }

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config[] m73654f() {
        return f77193b;
    }

    /* JADX INFO: renamed from: g */
    public static final int m73655g(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m73656h(C16410g0 c16410g0) {
        return C15526s.m79938b(c16410g0.m82573c(), "file") && C15526s.m79938b(C20771a0.m97534Z(C16414i0.m82607f(c16410g0)), "android_asset");
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m73657i() {
        return C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m73658j(Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof C1242f);
    }

    /* JADX INFO: renamed from: k */
    public static final void m73659k(InterfaceC16420n interfaceC16420n) {
        if (interfaceC16420n instanceof C16397a) {
            ((C16397a) interfaceC16420n).m82559c().prepareToDraw();
        }
    }
}
