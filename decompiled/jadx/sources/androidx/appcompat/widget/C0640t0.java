package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.t0 */
/* JADX INFO: loaded from: classes.dex */
public class C0640t0 extends ContextWrapper {

    /* JADX INFO: renamed from: c */
    public static final Object f2742c = new Object();

    /* JADX INFO: renamed from: d */
    public static ArrayList<WeakReference<C0640t0>> f2743d;

    /* JADX INFO: renamed from: a */
    public final Resources f2744a;

    /* JADX INFO: renamed from: b */
    public final Resources.Theme f2745b;

    public C0640t0(Context context) {
        super(context);
        if (!C0604c1.m2520d()) {
            this.f2744a = new C0644v0(this, context.getResources());
            this.f2745b = null;
            return;
        }
        C0604c1 c0604c1 = new C0604c1(this, context.getResources());
        this.f2744a = c0604c1;
        Resources.Theme themeNewTheme = c0604c1.newTheme();
        this.f2745b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2760a(Context context) {
        if ((context instanceof C0640t0) || (context.getResources() instanceof C0644v0) || (context.getResources() instanceof C0604c1)) {
            return false;
        }
        return C0604c1.m2520d();
    }

    /* JADX INFO: renamed from: b */
    public static Context m2761b(Context context) {
        if (!m2760a(context)) {
            return context;
        }
        synchronized (f2742c) {
            try {
                ArrayList<WeakReference<C0640t0>> arrayList = f2743d;
                if (arrayList == null) {
                    f2743d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<C0640t0> weakReference = f2743d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f2743d.remove(size);
                        }
                    }
                    for (int size2 = f2743d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<C0640t0> weakReference2 = f2743d.get(size2);
                        C0640t0 c0640t0 = weakReference2 != null ? weakReference2.get() : null;
                        if (c0640t0 != null && c0640t0.getBaseContext() == context) {
                            return c0640t0;
                        }
                    }
                }
                C0640t0 c0640t1 = new C0640t0(context);
                f2743d.add(new WeakReference<>(c0640t1));
                return c0640t1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f2744a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f2744a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2745b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f2745b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}
