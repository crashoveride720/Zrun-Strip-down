package p646u1;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u1.u */
/* JADX INFO: loaded from: classes.dex */
public class C18940u {

    /* JADX INFO: renamed from: a */
    public final Object f96201a;

    /* JADX INFO: renamed from: u1.u$a */
    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a */
        public final C18940u f96202a;

        public a(C18940u c18940u) {
            this.f96202a = c18940u;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            C18939t c18939tMo92039b = this.f96202a.mo92039b(i10);
            if (c18939tMo92039b == null) {
                return null;
            }
            return c18939tMo92039b.m91958I0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            List<C18939t> listM92040c = this.f96202a.m92040c(str, i10);
            if (listM92040c == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listM92040c.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(listM92040c.get(i11).m91958I0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            C18939t c18939tMo92041d = this.f96202a.mo92041d(i10);
            if (c18939tMo92041d == null) {
                return null;
            }
            return c18939tMo92041d.m91958I0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f96202a.mo92043f(i10, i11, bundle);
        }
    }

    /* JADX INFO: renamed from: u1.u$b */
    public static class b extends a {
        public b(C18940u c18940u) {
            super(c18940u);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f96202a.m92038a(i10, C18939t.m91935J0(accessibilityNodeInfo), str, bundle);
        }
    }

    public C18940u() {
        this.f96201a = new b(this);
    }

    /* JADX INFO: renamed from: a */
    public void m92038a(int i10, C18939t c18939t, String str, Bundle bundle) {
    }

    /* JADX INFO: renamed from: b */
    public C18939t mo92039b(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List<C18939t> m92040c(String str, int i10) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public C18939t mo92041d(int i10) {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m92042e() {
        return this.f96201a;
    }

    /* JADX INFO: renamed from: f */
    public boolean mo92043f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public C18940u(Object obj) {
        this.f96201a = obj;
    }
}
