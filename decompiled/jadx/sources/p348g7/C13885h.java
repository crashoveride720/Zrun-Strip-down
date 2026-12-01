package p348g7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p045c7.C2144i;
import p045c7.EnumC2141f;
import p508o6.C16668i;
import p562po.C17519b;

/* JADX INFO: renamed from: g7.h */
/* JADX INFO: loaded from: classes.dex */
public final class C13885h {

    /* JADX INFO: renamed from: a */
    public static final C13885h f77197a = new C13885h();

    /* JADX INFO: renamed from: a */
    public final Bitmap m73660a(Drawable drawable, Bitmap.Config config, C2144i c2144i, EnumC2141f enumC2141f, boolean z10) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (m73661b(bitmap, config) && m73662c(z10, bitmap, c2144i, enumC2141f)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iM73655g = C13884g0.m73655g(drawableMutate);
        if (iM73655g <= 0) {
            iM73655g = 512;
        }
        int iM73650b = C13884g0.m73650b(drawableMutate);
        int i10 = iM73650b > 0 ? iM73650b : 512;
        long jM83507b = C16668i.m83507b(iM73655g, i10, c2144i, enumC2141f, C2144i.f9784d);
        double dM83509d = C16668i.m83509d(iM73655g, i10, C13894q.m73677c(jM83507b), C13894q.m73678d(jM83507b), enumC2141f);
        int iM85530a = C17519b.m85530a(((double) iM73655g) * dM83509d);
        int iM85530a2 = C17519b.m85530a(dM83509d * ((double) i10));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM85530a, iM85530a2, C13873b.m73617e(config));
        Rect bounds = drawableMutate.getBounds();
        int i11 = bounds.left;
        int i12 = bounds.top;
        int i13 = bounds.right;
        int i14 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iM85530a, iM85530a2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i11, i12, i13, i14);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m73661b(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == C13873b.m73617e(config);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m73662c(boolean z10, Bitmap bitmap, C2144i c2144i, EnumC2141f enumC2141f) {
        if (z10) {
            return true;
        }
        long jM83507b = C16668i.m83507b(bitmap.getWidth(), bitmap.getHeight(), c2144i, enumC2141f, C2144i.f9784d);
        return C16668i.m83509d(bitmap.getWidth(), bitmap.getHeight(), C13894q.m73677c(jM83507b), C13894q.m73678d(jM83507b), enumC2141f) == 1.0d;
    }
}
