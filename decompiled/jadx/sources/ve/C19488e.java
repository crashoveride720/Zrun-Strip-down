package ve;

import dalvik.system.PathClassLoader;

/* JADX INFO: renamed from: ve.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19488e extends PathClassLoader {
    public C19488e(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z10) throws ClassNotFoundException {
        if (!str.startsWith("java.") && !str.startsWith("android.")) {
            try {
                return findClass(str);
            } catch (ClassNotFoundException unused) {
            }
        }
        return super.loadClass(str, z10);
    }
}
