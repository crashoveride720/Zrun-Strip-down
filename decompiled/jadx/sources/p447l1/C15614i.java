package p447l1;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import p630t1.C18590d;

/* JADX INFO: renamed from: l1.i */
/* JADX INFO: loaded from: classes.dex */
public final class C15614i {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<C18590d<Rect, Rect>> f83548a = new ThreadLocal<>();

    /* JADX INFO: renamed from: l1.i$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m80143a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    /* JADX INFO: renamed from: l1.i$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m80144a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80141a(Paint paint, String str) {
        return a.m80143a(paint, str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80142b(Paint paint, EnumC15606a enumC15606a) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.m80144a(paint, enumC15606a != null ? C15607b.b.m80119a(enumC15606a) : null);
            return true;
        }
        if (enumC15606a == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeM80118a = C15607b.m80118a(enumC15606a);
        paint.setXfermode(modeM80118a != null ? new PorterDuffXfermode(modeM80118a) : null);
        return modeM80118a != null;
    }
}
