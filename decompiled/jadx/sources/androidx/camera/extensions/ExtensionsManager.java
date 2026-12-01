package androidx.camera.extensions;

import androidx.camera.extensions.impl.InitializerImpl;
import p002a1.C0064c;
import p742y.C20303h1;
import p742y.InterfaceC20342t;

/* JADX INFO: loaded from: classes.dex */
public final class ExtensionsManager {

    /* JADX INFO: renamed from: c */
    public static final Object f2919c = new Object();

    /* JADX INFO: renamed from: d */
    public static ExtensionsManager f2920d;

    /* JADX INFO: renamed from: a */
    public final ExtensionsAvailability f2921a;

    /* JADX INFO: renamed from: b */
    public final C0674b f2922b;

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$1 */
    class C06711 implements InitializerImpl.OnExtensionsInitializedCallback {
        final /* synthetic */ InterfaceC20342t val$cameraProvider;
        final /* synthetic */ C0064c.a val$completer;

        public C06711(C0064c.a aVar, InterfaceC20342t interfaceC20342t) {
            this.val$completer = aVar;
            this.val$cameraProvider = interfaceC20342t;
        }

        public void onFailure(int i10) {
            C20303h1.m95786c("ExtensionsManager", "Failed to initialize extensions");
            this.val$completer.m264c(ExtensionsManager.m3137a(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, this.val$cameraProvider));
        }

        public void onSuccess() {
            C20303h1.m95784a("ExtensionsManager", "Successfully initialized extensions");
            this.val$completer.m264c(ExtensionsManager.m3137a(ExtensionsAvailability.LIBRARY_AVAILABLE, this.val$cameraProvider));
        }
    }

    /* JADX INFO: renamed from: androidx.camera.extensions.ExtensionsManager$2 */
    class C06722 implements InitializerImpl.OnExtensionsDeinitializedCallback {
        final /* synthetic */ C0064c.a val$completer;

        public C06722(C0064c.a aVar) {
            this.val$completer = aVar;
        }

        public void onFailure(int i10) {
            this.val$completer.m267f(new Exception("Failed to deinitialize extensions."));
        }

        public void onSuccess() {
            this.val$completer.m264c(null);
        }
    }

    public enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    public ExtensionsManager(ExtensionsAvailability extensionsAvailability, InterfaceC20342t interfaceC20342t) {
        this.f2921a = extensionsAvailability;
        this.f2922b = new C0674b(interfaceC20342t);
    }

    /* JADX INFO: renamed from: a */
    public static ExtensionsManager m3137a(ExtensionsAvailability extensionsAvailability, InterfaceC20342t interfaceC20342t) {
        synchronized (f2919c) {
            try {
                ExtensionsManager extensionsManager = f2920d;
                if (extensionsManager != null) {
                    return extensionsManager;
                }
                ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, interfaceC20342t);
                f2920d = extensionsManager2;
                return extensionsManager2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
