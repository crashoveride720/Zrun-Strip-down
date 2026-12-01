package p646u1;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: renamed from: u1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18922c {

    /* JADX INFO: renamed from: u1.c$a */
    public interface a {
        void onTouchExplorationStateChanged(boolean z10);
    }

    /* JADX INFO: renamed from: u1.c$b */
    public static final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final a f96147a;

        public b(a aVar) {
            this.f96147a = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f96147a.equals(((b) obj).f96147a);
            }
            return false;
        }

        public int hashCode() {
            return this.f96147a.hashCode();
        }

        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public void onTouchExplorationStateChanged(boolean z10) {
            this.f96147a.onTouchExplorationStateChanged(z10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static boolean m91917a(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new b(aVar));
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static boolean m91918b(AccessibilityManager accessibilityManager, a aVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new b(aVar));
    }
}
