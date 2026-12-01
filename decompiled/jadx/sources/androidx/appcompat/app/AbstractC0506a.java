package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R$styleable;
import p400j.AbstractC14702b;

/* JADX INFO: renamed from: androidx.appcompat.app.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0506a {

    /* JADX INFO: renamed from: androidx.appcompat.app.a$b */
    public interface b {
        void onMenuVisibilityChanged(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$c */
    @Deprecated
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract CharSequence m1942a();

        /* JADX INFO: renamed from: b */
        public abstract View m1943b();

        /* JADX INFO: renamed from: c */
        public abstract Drawable m1944c();

        /* JADX INFO: renamed from: d */
        public abstract CharSequence m1945d();

        /* JADX INFO: renamed from: e */
        public abstract void m1946e();
    }

    /* JADX INFO: renamed from: f */
    public boolean mo1923f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo1924g();

    /* JADX INFO: renamed from: h */
    public abstract void mo1925h(boolean z10);

    /* JADX INFO: renamed from: i */
    public abstract int mo1926i();

    /* JADX INFO: renamed from: j */
    public abstract Context mo1927j();

    /* JADX INFO: renamed from: k */
    public boolean mo1928k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void mo1929l(Configuration configuration) {
    }

    /* JADX INFO: renamed from: m */
    public void mo1930m() {
    }

    /* JADX INFO: renamed from: n */
    public abstract boolean mo1931n(int i10, KeyEvent keyEvent);

    /* JADX INFO: renamed from: o */
    public boolean mo1932o(KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo1933p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo1934q(boolean z10);

    /* JADX INFO: renamed from: r */
    public abstract void mo1935r(boolean z10);

    /* JADX INFO: renamed from: s */
    public abstract void mo1936s(boolean z10);

    /* JADX INFO: renamed from: t */
    public abstract void mo1937t(boolean z10);

    /* JADX INFO: renamed from: u */
    public abstract void mo1938u(boolean z10);

    /* JADX INFO: renamed from: v */
    public abstract void mo1939v(CharSequence charSequence);

    /* JADX INFO: renamed from: w */
    public abstract void mo1940w(CharSequence charSequence);

    /* JADX INFO: renamed from: x */
    public AbstractC14702b mo1941x(AbstractC14702b.a aVar) {
        return null;
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a */
    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f1892a;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1892a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBarLayout);
            this.f1892a = typedArrayObtainStyledAttributes.getInt(R$styleable.ActionBarLayout_android_layout_gravity, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(int i10, int i11) {
            super(i10, i11);
            this.f1892a = 8388627;
        }

        public a(a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f1892a = 0;
            this.f1892a = aVar.f1892a;
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1892a = 0;
        }
    }
}
