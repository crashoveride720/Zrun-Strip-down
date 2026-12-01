package p724x8;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p365h9.C14196k;
import p510o8.InterfaceC16719r;
import p510o8.InterfaceC16723v;
import p777z8.C21105c;

/* JADX INFO: renamed from: x8.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC20101g<T extends Drawable> implements InterfaceC16723v<T>, InterfaceC16719r {

    /* JADX INFO: renamed from: a */
    public final T f99712a;

    public AbstractC20101g(T t10) {
        this.f99712a = (T) C14196k.m74656d(t10);
    }

    @Override // p510o8.InterfaceC16719r
    /* JADX INFO: renamed from: b */
    public void mo83720b() {
        T t10 = this.f99712a;
        if (t10 instanceof BitmapDrawable) {
            ((BitmapDrawable) t10).getBitmap().prepareToDraw();
        } else if (t10 instanceof C21105c) {
            ((C21105c) t10).m98588e().prepareToDraw();
        }
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final T get() {
        Drawable.ConstantState constantState = this.f99712a.getConstantState();
        return constantState == null ? this.f99712a : (T) constantState.newDrawable();
    }
}
