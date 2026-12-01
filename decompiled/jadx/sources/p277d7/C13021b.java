package p277d7;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: d7.b */
/* JADX INFO: loaded from: classes.dex */
public class C13021b extends AbstractC13020a<ImageView> {

    /* JADX INFO: renamed from: b */
    public final ImageView f73491b;

    public C13021b(ImageView imageView) {
        this.f73491b = imageView;
    }

    @Override // p277d7.AbstractC13020a, p325f7.InterfaceC13587e
    /* JADX INFO: renamed from: e */
    public Drawable mo70168e() {
        return getView().getDrawable();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13021b) && C15526s.m79938b(this.f73491b, ((C13021b) obj).f73491b);
    }

    @Override // p277d7.AbstractC13020a
    /* JADX INFO: renamed from: f */
    public void mo70169f(Drawable drawable) {
        getView().setImageDrawable(drawable);
    }

    public int hashCode() {
        return this.f73491b.hashCode();
    }

    @Override // p277d7.InterfaceC13023d, p325f7.InterfaceC13587e
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ImageView getView() {
        return this.f73491b;
    }

    public String toString() {
        return "ImageViewTarget(view=" + this.f73491b + ')';
    }
}
