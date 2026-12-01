package p309ej;

import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: ej.e */
/* JADX INFO: loaded from: classes2.dex */
public class C13391e {

    /* JADX INFO: renamed from: a */
    public ViewPager f75297a;

    /* JADX INFO: renamed from: b */
    public C13390d f75298b;

    public C13391e(ViewPager viewPager) {
        this.f75297a = viewPager;
        m71920b();
    }

    /* JADX INFO: renamed from: a */
    public C13390d m71919a() {
        return this.f75298b;
    }

    /* JADX INFO: renamed from: b */
    public final void m71920b() {
        this.f75298b = new C13390d(this.f75297a.getContext());
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(this.f75297a, this.f75298b);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
