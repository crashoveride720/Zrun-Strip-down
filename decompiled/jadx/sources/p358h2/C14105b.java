package p358h2;

import android.annotation.SuppressLint;
import android.text.Editable;
import p320f2.C13494i;

/* JADX INFO: renamed from: h2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C14105b extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f77900a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile Editable.Factory f77901b;

    /* JADX INFO: renamed from: c */
    public static Class<?> f77902c;

    @SuppressLint({"PrivateApi"})
    public C14105b() {
        try {
            f77902c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C14105b.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (f77901b == null) {
            synchronized (f77900a) {
                try {
                    if (f77901b == null) {
                        f77901b = new C14105b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f77901b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        Class<?> cls = f77902c;
        return cls != null ? C13494i.m72198c(cls, charSequence) : super.newEditable(charSequence);
    }
}
