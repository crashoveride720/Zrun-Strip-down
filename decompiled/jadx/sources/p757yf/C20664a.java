package p757yf;

import ag.C0214h;
import ag.C0218l;
import ag.InterfaceC0221o;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: yf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C20664a extends Drawable implements InterfaceC0221o {

    /* JADX INFO: renamed from: a */
    public b f101533a;

    public C20664a(C0218l c0218l) {
        this(new b(new C0214h(c0218l)));
    }

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C20664a mutate() {
        this.f101533a = new b(this.f101533a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f101533a;
        if (bVar.f101535b) {
            bVar.f101534a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f101533a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f101533a.f101534a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f101533a.f101534a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f101533a.f101534a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zM97270e = C20665b.m97270e(iArr);
        b bVar = this.f101533a;
        if (bVar.f101535b == zM97270e) {
            return zOnStateChange;
        }
        bVar.f101535b = zM97270e;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f101533a.f101534a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f101533a.f101534a.setColorFilter(colorFilter);
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        this.f101533a.f101534a.setShapeAppearanceModel(c0218l);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f101533a.f101534a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f101533a.f101534a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f101533a.f101534a.setTintMode(mode);
    }

    public C20664a(b bVar) {
        this.f101533a = bVar;
    }

    /* JADX INFO: renamed from: yf.a$b */
    public static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public C0214h f101534a;

        /* JADX INFO: renamed from: b */
        public boolean f101535b;

        public b(b bVar) {
            this.f101534a = (C0214h) bVar.f101534a.getConstantState().newDrawable();
            this.f101535b = bVar.f101535b;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C20664a newDrawable() {
            return new C20664a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(C0214h c0214h) {
            this.f101534a = c0214h;
            this.f101535b = false;
        }
    }
}
