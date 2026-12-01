package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R$id;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p646u1.C18939t;
import p646u1.C18940u;

/* JADX INFO: renamed from: androidx.core.view.a */
/* JADX INFO: loaded from: classes.dex */
public class C0750a {

    /* JADX INFO: renamed from: c */
    public static final View.AccessibilityDelegate f3695c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a */
    public final View.AccessibilityDelegate f3696a;

    /* JADX INFO: renamed from: b */
    public final View.AccessibilityDelegate f3697b;

    /* JADX INFO: renamed from: androidx.core.view.a$a */
    public static final class a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final C0750a f3698a;

        public a(C0750a c0750a) {
            this.f3698a = c0750a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3698a.mo3804a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C18940u c18940uMo3805b = this.f3698a.mo3805b(view);
            if (c18940uMo3805b != null) {
                return (AccessibilityNodeProvider) c18940uMo3805b.m92042e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3698a.mo3808f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C18939t c18939tM91935J0 = C18939t.m91935J0(accessibilityNodeInfo);
            c18939tM91935J0.m92020y0(C0762c1.m3986W(view));
            c18939tM91935J0.m92002p0(C0762c1.m3981R(view));
            c18939tM91935J0.m92012u0(C0762c1.m4020p(view));
            c18939tM91935J0.m91950E0(C0762c1.m3968I(view));
            this.f3698a.mo3809g(view, c18939tM91935J0);
            c18939tM91935J0.m91981e(accessibilityNodeInfo.getText(), view);
            List<C18939t.a> listM3803c = C0750a.m3803c(view);
            for (int i10 = 0; i10 < listM3803c.size(); i10++) {
                c18939tM91935J0.m91975b(listM3803c.get(i10));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3698a.mo3810h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3698a.mo3811i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            return this.f3698a.mo3812j(view, i10, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i10) {
            this.f3698a.mo3814l(view, i10);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3698a.mo3815m(view, accessibilityEvent);
        }
    }

    public C0750a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3696a = accessibilityDelegate;
        this.f3697b = new a(this);
    }

    /* JADX INFO: renamed from: c */
    public static List<C18939t.a> m3803c(View view) {
        List<C18939t.a> list = (List) view.getTag(R$id.tag_accessibility_actions);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo3804a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3696a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: b */
    public C18940u mo3805b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f3696a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new C18940u(accessibilityNodeProvider);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public View.AccessibilityDelegate m3806d() {
        return this.f3697b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m3807e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM91940p = C18939t.m91940p(view.createAccessibilityNodeInfo().getText());
            for (int i10 = 0; clickableSpanArrM91940p != null && i10 < clickableSpanArrM91940p.length; i10++) {
                if (clickableSpan.equals(clickableSpanArrM91940p[i10])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
        this.f3696a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: g */
    public void mo3809g(View view, C18939t c18939t) {
        this.f3696a.onInitializeAccessibilityNodeInfo(view, c18939t.m91958I0());
    }

    /* JADX INFO: renamed from: h */
    public void mo3810h(View view, AccessibilityEvent accessibilityEvent) {
        this.f3696a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: i */
    public boolean mo3811i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3696a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo3812j(View view, int i10, Bundle bundle) {
        List<C18939t.a> listM3803c = m3803c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i11 = 0; i11 < listM3803c.size(); i11++) {
            C18939t.a aVar = listM3803c.get(i11);
            if (aVar.m92024b() == i10) {
                zPerformAccessibilityAction = aVar.m92026d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f3696a.performAccessibilityAction(view, i10, bundle);
        }
        return (zPerformAccessibilityAction || i10 != R$id.accessibility_action_clickable_span || bundle == null) ? zPerformAccessibilityAction : m3813k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m3813k(int i10, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R$id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i10)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m3807e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void mo3814l(View view, int i10) {
        this.f3696a.sendAccessibilityEvent(view, i10);
    }

    /* JADX INFO: renamed from: m */
    public void mo3815m(View view, AccessibilityEvent accessibilityEvent) {
        this.f3696a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0750a() {
        this(f3695c);
    }
}
