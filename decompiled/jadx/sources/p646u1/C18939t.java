package p646u1;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u1.t */
/* JADX INFO: loaded from: classes.dex */
public class C18939t {

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeInfo f96148a;

    /* JADX INFO: renamed from: b */
    public int f96149b = -1;

    /* JADX INFO: renamed from: c */
    public int f96150c = -1;

    /* JADX INFO: renamed from: u1.t$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static CharSequence m92027a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* JADX INFO: renamed from: b */
        public static void m92028b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: u1.t$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static String m92029a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m92030b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: renamed from: u1.t$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m92031a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        /* JADX INFO: renamed from: b */
        public static void m92032b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m92033c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m92034d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: renamed from: u1.t$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final Object f96199a;

        public e(Object obj) {
            this.f96199a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static e m92035a(int i10, int i11, boolean z10) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        /* JADX INFO: renamed from: b */
        public static e m92036b(int i10, int i11, boolean z10, int i12) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: renamed from: u1.t$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final Object f96200a;

        public f(Object obj) {
            this.f96200a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static f m92037a(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public C18939t(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f96148a = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: J0 */
    public static C18939t m91935J0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C18939t(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: U */
    public static C18939t m91936U() {
        return m91935J0(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: V */
    public static C18939t m91937V(View view) {
        return m91935J0(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: W */
    public static C18939t m91938W(C18939t c18939t) {
        return m91935J0(AccessibilityNodeInfo.obtain(c18939t.f96148a));
    }

    /* JADX INFO: renamed from: h */
    public static String m91939h(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case RouteGuideParams.EnlargeMapHideType.HIDE_FRONT /* 262144 */:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case BmLocated.ALIGN_BOTTOM /* 2097152 */:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: p */
    public static ClickableSpan[] m91940p(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public String m91941A() {
        return this.f96148a.getViewIdResourceName();
    }

    /* JADX INFO: renamed from: A0 */
    public void m91942A0(boolean z10) {
        this.f96148a.setSelected(z10);
    }

    /* JADX INFO: renamed from: B */
    public final boolean m91943B() {
        return !m91983f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: B0 */
    public void m91944B0(boolean z10) {
        this.f96148a.setShowingHintText(z10);
    }

    /* JADX INFO: renamed from: C */
    public boolean m91945C() {
        return Build.VERSION.SDK_INT >= 34 ? d.m92034d(this.f96148a) : m91990j(64);
    }

    /* JADX INFO: renamed from: C0 */
    public void m91946C0(View view) {
        this.f96150c = -1;
        this.f96148a.setSource(view);
    }

    /* JADX INFO: renamed from: D */
    public boolean m91947D() {
        return this.f96148a.isAccessibilityFocused();
    }

    /* JADX INFO: renamed from: D0 */
    public void m91948D0(View view, int i10) {
        this.f96150c = i10;
        this.f96148a.setSource(view, i10);
    }

    /* JADX INFO: renamed from: E */
    public boolean m91949E() {
        return this.f96148a.isCheckable();
    }

    /* JADX INFO: renamed from: E0 */
    public void m91950E0(CharSequence charSequence) {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        if (i10 >= 30) {
            b.m92028b(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m91951F() {
        return this.f96148a.isChecked();
    }

    /* JADX INFO: renamed from: F0 */
    public void m91952F0(CharSequence charSequence) {
        this.f96148a.setText(charSequence);
    }

    /* JADX INFO: renamed from: G */
    public boolean m91953G() {
        return this.f96148a.isClickable();
    }

    /* JADX INFO: renamed from: G0 */
    public void m91954G0(View view) {
        this.f96148a.setTraversalAfter(view);
    }

    /* JADX INFO: renamed from: H */
    public boolean m91955H() {
        return this.f96148a.isContextClickable();
    }

    /* JADX INFO: renamed from: H0 */
    public void m91956H0(boolean z10) {
        this.f96148a.setVisibleToUser(z10);
    }

    /* JADX INFO: renamed from: I */
    public boolean m91957I() {
        return this.f96148a.isEnabled();
    }

    /* JADX INFO: renamed from: I0 */
    public AccessibilityNodeInfo m91958I0() {
        return this.f96148a;
    }

    /* JADX INFO: renamed from: J */
    public boolean m91959J() {
        return this.f96148a.isFocusable();
    }

    /* JADX INFO: renamed from: K */
    public boolean m91960K() {
        return this.f96148a.isFocused();
    }

    /* JADX INFO: renamed from: L */
    public boolean m91961L() {
        return m91990j(67108864);
    }

    /* JADX INFO: renamed from: M */
    public boolean m91962M() {
        return this.f96148a.isImportantForAccessibility();
    }

    /* JADX INFO: renamed from: N */
    public boolean m91963N() {
        return this.f96148a.isLongClickable();
    }

    /* JADX INFO: renamed from: O */
    public boolean m91964O() {
        return this.f96148a.isPassword();
    }

    /* JADX INFO: renamed from: P */
    public boolean m91965P() {
        return this.f96148a.isScrollable();
    }

    /* JADX INFO: renamed from: Q */
    public boolean m91966Q() {
        return this.f96148a.isSelected();
    }

    /* JADX INFO: renamed from: R */
    public boolean m91967R() {
        return this.f96148a.isShowingHintText();
    }

    /* JADX INFO: renamed from: S */
    public boolean m91968S() {
        return Build.VERSION.SDK_INT >= 33 ? c.m92030b(this.f96148a) : m91990j(BmLocated.ALIGN_RIGHT);
    }

    /* JADX INFO: renamed from: T */
    public boolean m91969T() {
        return this.f96148a.isVisibleToUser();
    }

    /* JADX INFO: renamed from: X */
    public boolean m91970X(int i10, Bundle bundle) {
        return this.f96148a.performAction(i10, bundle);
    }

    @Deprecated
    /* JADX INFO: renamed from: Y */
    public void m91971Y() {
    }

    /* JADX INFO: renamed from: Z */
    public boolean m91972Z(a aVar) {
        return this.f96148a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f96195a);
    }

    /* JADX INFO: renamed from: a */
    public void m91973a(int i10) {
        this.f96148a.addAction(i10);
    }

    /* JADX INFO: renamed from: a0 */
    public void m91974a0(boolean z10) {
        this.f96148a.setAccessibilityFocused(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m91975b(a aVar) {
        this.f96148a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f96195a);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m91976b0(int i10, boolean z10) {
        Bundle bundleM92009t = m92009t();
        if (bundleM92009t != null) {
            int i11 = bundleM92009t.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleM92009t.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m91977c(View view) {
        this.f96148a.addChild(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: c0 */
    public void m91978c0(Rect rect) {
        this.f96148a.setBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: d */
    public void m91979d(View view, int i10) {
        this.f96148a.addChild(view, i10);
    }

    /* JADX INFO: renamed from: d0 */
    public void m91980d0(Rect rect) {
        this.f96148a.setBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: e */
    public void m91981e(CharSequence charSequence, View view) {
    }

    /* JADX INFO: renamed from: e0 */
    public void m91982e0(boolean z10) {
        this.f96148a.setCheckable(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C18939t)) {
            return false;
        }
        C18939t c18939t = (C18939t) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = c18939t.f96148a;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfo2 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfo2)) {
            return false;
        }
        return this.f96150c == c18939t.f96150c && this.f96149b == c18939t.f96149b;
    }

    /* JADX INFO: renamed from: f */
    public final List<Integer> m91983f(String str) {
        ArrayList<Integer> integerArrayList = this.f96148a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f96148a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public void m91984f0(boolean z10) {
        this.f96148a.setChecked(z10);
    }

    /* JADX INFO: renamed from: g */
    public List<a> m91985g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f96148a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g0 */
    public void m91986g0(CharSequence charSequence) {
        this.f96148a.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: h0 */
    public void m91987h0(boolean z10) {
        this.f96148a.setClickable(z10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    /* JADX INFO: renamed from: i */
    public int m91988i() {
        return this.f96148a.getActions();
    }

    /* JADX INFO: renamed from: i0 */
    public void m91989i0(Object obj) {
        this.f96148a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f96199a);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m91990j(int i10) {
        Bundle bundleM92009t = m92009t();
        return bundleM92009t != null && (bundleM92009t.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    /* JADX INFO: renamed from: j0 */
    public void m91991j0(Object obj) {
        this.f96148a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f96200a);
    }

    @Deprecated
    /* JADX INFO: renamed from: k */
    public void m91992k(Rect rect) {
        this.f96148a.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: k0 */
    public void m91993k0(CharSequence charSequence) {
        this.f96148a.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: l */
    public void m91994l(Rect rect) {
        this.f96148a.getBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: l0 */
    public void m91995l0(boolean z10) {
        this.f96148a.setEnabled(z10);
    }

    /* JADX INFO: renamed from: m */
    public void m91996m(Rect rect) {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        if (i10 >= 34) {
            d.m92032b(accessibilityNodeInfo, rect);
            return;
        }
        Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m91997m0(CharSequence charSequence) {
        this.f96148a.setError(charSequence);
    }

    /* JADX INFO: renamed from: n */
    public int m91998n() {
        return this.f96148a.getChildCount();
    }

    /* JADX INFO: renamed from: n0 */
    public void m91999n0(boolean z10) {
        this.f96148a.setFocusable(z10);
    }

    /* JADX INFO: renamed from: o */
    public CharSequence m92000o() {
        return this.f96148a.getClassName();
    }

    /* JADX INFO: renamed from: o0 */
    public void m92001o0(boolean z10) {
        this.f96148a.setFocused(z10);
    }

    /* JADX INFO: renamed from: p0 */
    public void m92002p0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f96148a.setHeading(z10);
        } else {
            m91976b0(2, z10);
        }
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m92003q() {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        return i10 >= 34 ? d.m92033c(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* JADX INFO: renamed from: q0 */
    public void m92004q0(CharSequence charSequence) {
        this.f96148a.setHintText(charSequence);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m92005r() {
        return this.f96148a.getContentDescription();
    }

    /* JADX INFO: renamed from: r0 */
    public void m92006r0(View view) {
        this.f96148a.setLabelFor(view);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m92007s() {
        return this.f96148a.getError();
    }

    /* JADX INFO: renamed from: s0 */
    public void m92008s0(int i10) {
        this.f96148a.setMaxTextLength(i10);
    }

    /* JADX INFO: renamed from: t */
    public Bundle m92009t() {
        return this.f96148a.getExtras();
    }

    /* JADX INFO: renamed from: t0 */
    public void m92010t0(CharSequence charSequence) {
        this.f96148a.setPackageName(charSequence);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m91992k(rect);
        sb2.append("; boundsInParent: " + rect);
        m91994l(rect);
        sb2.append("; boundsInScreen: " + rect);
        m91996m(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(m92013v());
        sb2.append("; className: ");
        sb2.append(m92000o());
        sb2.append("; text: ");
        sb2.append(m92017x());
        sb2.append("; error: ");
        sb2.append(m92007s());
        sb2.append("; maxTextLength: ");
        sb2.append(m92011u());
        sb2.append("; stateDescription: ");
        sb2.append(m92015w());
        sb2.append("; contentDescription: ");
        sb2.append(m92005r());
        sb2.append("; tooltipText: ");
        sb2.append(m92019y());
        sb2.append("; viewIdResName: ");
        sb2.append(m91941A());
        sb2.append("; uniqueId: ");
        sb2.append(m92021z());
        sb2.append("; checkable: ");
        sb2.append(m91949E());
        sb2.append("; checked: ");
        sb2.append(m91951F());
        sb2.append("; focusable: ");
        sb2.append(m91959J());
        sb2.append("; focused: ");
        sb2.append(m91960K());
        sb2.append("; selected: ");
        sb2.append(m91966Q());
        sb2.append("; clickable: ");
        sb2.append(m91953G());
        sb2.append("; longClickable: ");
        sb2.append(m91963N());
        sb2.append("; contextClickable: ");
        sb2.append(m91955H());
        sb2.append("; enabled: ");
        sb2.append(m91957I());
        sb2.append("; password: ");
        sb2.append(m91964O());
        sb2.append("; scrollable: " + m91965P());
        sb2.append("; containerTitle: ");
        sb2.append(m92003q());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(m91961L());
        sb2.append("; importantForAccessibility: ");
        sb2.append(m91962M());
        sb2.append("; visible: ");
        sb2.append(m91969T());
        sb2.append("; isTextSelectable: ");
        sb2.append(m91968S());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(m91945C());
        sb2.append("; [");
        List<a> listM91985g = m91985g();
        for (int i10 = 0; i10 < listM91985g.size(); i10++) {
            a aVar = listM91985g.get(i10);
            String strM91939h = m91939h(aVar.m92024b());
            if (strM91939h.equals("ACTION_UNKNOWN") && aVar.m92025c() != null) {
                strM91939h = aVar.m92025c().toString();
            }
            sb2.append(strM91939h);
            if (i10 != listM91985g.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public int m92011u() {
        return this.f96148a.getMaxTextLength();
    }

    /* JADX INFO: renamed from: u0 */
    public void m92012u0(CharSequence charSequence) {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        if (i10 >= 28) {
            accessibilityNodeInfo.setPaneTitle(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: v */
    public CharSequence m92013v() {
        return this.f96148a.getPackageName();
    }

    /* JADX INFO: renamed from: v0 */
    public void m92014v0(View view) {
        this.f96149b = -1;
        this.f96148a.setParent(view);
    }

    /* JADX INFO: renamed from: w */
    public CharSequence m92015w() {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        return i10 >= 30 ? b.m92027a(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: w0 */
    public void m92016w0(View view, int i10) {
        this.f96149b = i10;
        this.f96148a.setParent(view, i10);
    }

    /* JADX INFO: renamed from: x */
    public CharSequence m92017x() {
        if (!m91943B()) {
            return this.f96148a.getText();
        }
        List<Integer> listM91983f = m91983f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listM91983f2 = m91983f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listM91983f3 = m91983f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listM91983f4 = m91983f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f96148a.getText(), 0, this.f96148a.getText().length()));
        for (int i10 = 0; i10 < listM91983f.size(); i10++) {
            spannableString.setSpan(new C18920a(listM91983f4.get(i10).intValue(), this, m92009t().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listM91983f.get(i10).intValue(), listM91983f2.get(i10).intValue(), listM91983f3.get(i10).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: x0 */
    public void m92018x0(CharSequence charSequence) {
        this.f96148a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* JADX INFO: renamed from: y */
    public CharSequence m92019y() {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        return i10 >= 28 ? accessibilityNodeInfo.getTooltipText() : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    /* JADX INFO: renamed from: y0 */
    public void m92020y0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f96148a.setScreenReaderFocusable(z10);
        } else {
            m91976b0(1, z10);
        }
    }

    /* JADX INFO: renamed from: z */
    public String m92021z() {
        int i10 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f96148a;
        return i10 >= 33 ? c.m92029a(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* JADX INFO: renamed from: z0 */
    public void m92022z0(boolean z10) {
        this.f96148a.setScrollable(z10);
    }

    /* JADX INFO: renamed from: u1.t$a */
    public static class a {

        /* JADX INFO: renamed from: G */
        public static final a f96157G;

        /* JADX INFO: renamed from: H */
        public static final a f96158H;

        /* JADX INFO: renamed from: I */
        public static final a f96159I;

        /* JADX INFO: renamed from: J */
        public static final a f96160J;

        /* JADX INFO: renamed from: K */
        public static final a f96161K;

        /* JADX INFO: renamed from: L */
        public static final a f96162L;

        /* JADX INFO: renamed from: M */
        public static final a f96163M;

        /* JADX INFO: renamed from: N */
        public static final a f96164N;

        /* JADX INFO: renamed from: O */
        public static final a f96165O;

        /* JADX INFO: renamed from: P */
        public static final a f96166P;

        /* JADX INFO: renamed from: Q */
        public static final a f96167Q;

        /* JADX INFO: renamed from: R */
        public static final a f96168R;

        /* JADX INFO: renamed from: S */
        public static final a f96169S;

        /* JADX INFO: renamed from: T */
        public static final a f96170T;

        /* JADX INFO: renamed from: U */
        public static final a f96171U;

        /* JADX INFO: renamed from: V */
        public static final a f96172V;

        /* JADX INFO: renamed from: a */
        public final Object f96195a;

        /* JADX INFO: renamed from: b */
        public final int f96196b;

        /* JADX INFO: renamed from: c */
        public final Class<? extends InterfaceC18942w.a> f96197c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18942w f96198d;

        /* JADX INFO: renamed from: e */
        public static final a f96173e = new a(1, null);

        /* JADX INFO: renamed from: f */
        public static final a f96174f = new a(2, null);

        /* JADX INFO: renamed from: g */
        public static final a f96175g = new a(4, null);

        /* JADX INFO: renamed from: h */
        public static final a f96176h = new a(8, null);

        /* JADX INFO: renamed from: i */
        public static final a f96177i = new a(16, null);

        /* JADX INFO: renamed from: j */
        public static final a f96178j = new a(32, null);

        /* JADX INFO: renamed from: k */
        public static final a f96179k = new a(64, null);

        /* JADX INFO: renamed from: l */
        public static final a f96180l = new a(128, null);

        /* JADX INFO: renamed from: m */
        public static final a f96181m = new a(256, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.b.class);

        /* JADX INFO: renamed from: n */
        public static final a f96182n = new a(512, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.b.class);

        /* JADX INFO: renamed from: o */
        public static final a f96183o = new a(1024, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.c.class);

        /* JADX INFO: renamed from: p */
        public static final a f96184p = new a(2048, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.c.class);

        /* JADX INFO: renamed from: q */
        public static final a f96185q = new a(4096, null);

        /* JADX INFO: renamed from: r */
        public static final a f96186r = new a(8192, null);

        /* JADX INFO: renamed from: s */
        public static final a f96187s = new a(16384, null);

        /* JADX INFO: renamed from: t */
        public static final a f96188t = new a(32768, null);

        /* JADX INFO: renamed from: u */
        public static final a f96189u = new a(65536, null);

        /* JADX INFO: renamed from: v */
        public static final a f96190v = new a(131072, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.g.class);

        /* JADX INFO: renamed from: w */
        public static final a f96191w = new a(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT, null);

        /* JADX INFO: renamed from: x */
        public static final a f96192x = new a(524288, null);

        /* JADX INFO: renamed from: y */
        public static final a f96193y = new a(1048576, null);

        /* JADX INFO: renamed from: z */
        public static final a f96194z = new a(BmLocated.ALIGN_BOTTOM, (CharSequence) null, (Class<? extends InterfaceC18942w.a>) InterfaceC18942w.h.class);

        /* JADX INFO: renamed from: A */
        public static final a f96151A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);

        /* JADX INFO: renamed from: B */
        public static final a f96152B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC18942w.e.class);

        /* JADX INFO: renamed from: C */
        public static final a f96153C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);

        /* JADX INFO: renamed from: D */
        public static final a f96154D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);

        /* JADX INFO: renamed from: E */
        public static final a f96155E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);

        /* JADX INFO: renamed from: F */
        public static final a f96156F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);

        static {
            int i10 = Build.VERSION.SDK_INT;
            f96157G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f96158H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f96159I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f96160J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f96161K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f96162L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, InterfaceC18942w.f.class);
            f96163M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, InterfaceC18942w.d.class);
            f96164N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f96165O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f96166P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f96167Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f96168R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f96169S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f96170T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f96171U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f96172V = new a(i10 >= 34 ? d.m92031a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(Object obj, int i10, CharSequence charSequence, InterfaceC18942w interfaceC18942w, Class<? extends InterfaceC18942w.a> cls) {
            this.f96196b = i10;
            this.f96198d = interfaceC18942w;
            if (obj == null) {
                this.f96195a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f96195a = obj;
            }
            this.f96197c = cls;
        }

        /* JADX INFO: renamed from: a */
        public a m92023a(CharSequence charSequence, InterfaceC18942w interfaceC18942w) {
            return new a(null, this.f96196b, charSequence, interfaceC18942w, this.f96197c);
        }

        /* JADX INFO: renamed from: b */
        public int m92024b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f96195a).getId();
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m92025c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f96195a).getLabel();
        }

        /* JADX INFO: renamed from: d */
        public boolean m92026d(View view, Bundle bundle) {
            if (this.f96198d == null) {
                return false;
            }
            Class<? extends InterfaceC18942w.a> cls = this.f96197c;
            InterfaceC18942w.a aVar = null;
            if (cls != null) {
                try {
                    InterfaceC18942w.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.m92047a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e10) {
                        e = e10;
                        aVar = aVarNewInstance;
                        Class<? extends InterfaceC18942w.a> cls2 = this.f96197c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return this.f96198d.mo4625a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f96195a;
            Object obj3 = ((a) obj).f96195a;
            if (obj2 == null) {
                return obj3 == null;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f96195a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("AccessibilityActionCompat: ");
            String strM91939h = C18939t.m91939h(this.f96196b);
            if (strM91939h.equals("ACTION_UNKNOWN") && m92025c() != null) {
                strM91939h = m92025c().toString();
            }
            sb2.append(strM91939h);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, InterfaceC18942w interfaceC18942w) {
            this(null, i10, charSequence, interfaceC18942w, null);
        }

        public a(Object obj) {
            this(obj, 0, null, null, null);
        }

        public a(int i10, CharSequence charSequence, Class<? extends InterfaceC18942w.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }
    }
}
