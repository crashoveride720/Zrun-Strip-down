package p490n6;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: n6.o */
/* JADX INFO: loaded from: classes.dex */
public final class C16421o extends Drawable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n f85780a;

    public C16421o(InterfaceC16420n interfaceC16420n) {
        this.f85780a = interfaceC16420n;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f85780a.mo82558b(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
