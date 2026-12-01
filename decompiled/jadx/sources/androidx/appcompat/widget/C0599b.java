package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.b */
/* JADX INFO: loaded from: classes.dex */
public class C0599b extends Drawable {

    /* JADX INFO: renamed from: a */
    public final ActionBarContainer f2512a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m2513a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public C0599b(ActionBarContainer actionBarContainer) {
        this.f2512a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f2512a;
        if (actionBarContainer.f2201h) {
            Drawable drawable = actionBarContainer.f2200g;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f2198e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f2512a;
        Drawable drawable3 = actionBarContainer2.f2199f;
        if (drawable3 == null || !actionBarContainer2.f2202i) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f2512a;
        if (actionBarContainer.f2201h) {
            if (actionBarContainer.f2200g != null) {
                a.m2513a(actionBarContainer.f2198e, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f2198e;
            if (drawable != null) {
                a.m2513a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
