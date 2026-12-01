package p731xf;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import p503o1.C16638a;

/* JADX INFO: renamed from: xf.j */
/* JADX INFO: loaded from: classes4.dex */
public class C20163j {
    /* JADX INFO: renamed from: a */
    public static Typeface m95392a(Context context, Typeface typeface) {
        return m95393b(context.getResources().getConfiguration(), typeface);
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m95393b(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, C16638a.m83414b(typeface.getWeight() + configuration.fontWeightAdjustment, 1, 1000), typeface.isItalic());
    }
}
