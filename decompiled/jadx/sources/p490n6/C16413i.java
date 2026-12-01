package p490n6;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.C15526s;
import p348g7.C13884g0;
import to.C18912h;

/* JADX INFO: renamed from: n6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C16413i implements InterfaceC16420n {

    /* JADX INFO: renamed from: a */
    public final Drawable f85767a;

    /* JADX INFO: renamed from: b */
    public final boolean f85768b;

    /* JADX INFO: renamed from: n6.i$a */
    public interface a {
        long getSize();
    }

    public C16413i(Drawable drawable, boolean z10) {
        this.f85767a = drawable;
        this.f85768b = z10;
    }

    @Override // p490n6.InterfaceC16420n
    /* JADX INFO: renamed from: a */
    public boolean mo82557a() {
        return this.f85768b;
    }

    @Override // p490n6.InterfaceC16420n
    /* JADX INFO: renamed from: b */
    public void mo82558b(Canvas canvas) {
        this.f85767a.draw(canvas);
    }

    /* JADX INFO: renamed from: c */
    public final Drawable m82601c() {
        return this.f85767a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16413i)) {
            return false;
        }
        C16413i c16413i = (C16413i) obj;
        return C15526s.m79938b(this.f85767a, c16413i.f85767a) && this.f85768b == c16413i.f85768b;
    }

    @Override // p490n6.InterfaceC16420n
    public int getHeight() {
        return C13884g0.m73650b(this.f85767a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p490n6.InterfaceC16420n
    public long getSize() {
        Drawable drawable = this.f85767a;
        return C18912h.m91893e(drawable instanceof a ? ((a) drawable).getSize() : ((long) C13884g0.m73655g(drawable)) * 4 * ((long) C13884g0.m73650b(this.f85767a)), 0L);
    }

    @Override // p490n6.InterfaceC16420n
    public int getWidth() {
        return C13884g0.m73655g(this.f85767a);
    }

    public int hashCode() {
        return (this.f85767a.hashCode() * 31) + Boolean.hashCode(this.f85768b);
    }

    public String toString() {
        return "DrawableImage(drawable=" + this.f85767a + ", shareable=" + this.f85768b + ')';
    }
}
