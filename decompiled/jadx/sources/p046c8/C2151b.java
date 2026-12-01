package p046c8;

import p030b8.InterfaceC1546b;

/* JADX INFO: renamed from: c8.b */
/* JADX INFO: loaded from: classes.dex */
public class C2151b implements InterfaceC1546b {
    @Override // p030b8.InterfaceC1546b
    /* JADX INFO: renamed from: a */
    public Class<?> mo8159a(String str) {
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader.loadClass(str);
            }
        } catch (ClassNotFoundException | SecurityException unused) {
        }
        try {
            ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
            if (systemClassLoader != null) {
                return systemClassLoader.loadClass(str);
            }
        } catch (ClassNotFoundException | Error | IllegalStateException | SecurityException unused2) {
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException | LinkageError unused3) {
            return null;
        }
    }
}
