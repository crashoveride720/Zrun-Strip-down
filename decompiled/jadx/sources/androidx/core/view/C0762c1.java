package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.R$id;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p646u1.C18939t;
import p646u1.InterfaceC18942w;

/* JADX INFO: renamed from: androidx.core.view.c1 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class C0762c1 {

    /* JADX INFO: renamed from: a */
    public static WeakHashMap<View, C0792j1> f3749a = null;

    /* JADX INFO: renamed from: b */
    public static Field f3750b = null;

    /* JADX INFO: renamed from: c */
    public static boolean f3751c = false;

    /* JADX INFO: renamed from: d */
    public static final int[] f3752d = {R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e */
    public static final InterfaceC0803m0 f3753e = new InterfaceC0803m0() { // from class: androidx.core.view.b1
        @Override // androidx.core.view.InterfaceC0803m0
        /* JADX INFO: renamed from: a */
        public final C0765d mo2608a(C0765d c0765d) {
            return C0762c1.m3990a(c0765d);
        }
    };

    /* JADX INFO: renamed from: f */
    public static final e f3754f = new e();

    /* JADX INFO: renamed from: androidx.core.view.c1$a */
    public class a extends f<Boolean> {
        public a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo4042c(View view) {
            return Boolean.valueOf(l.m4093c(view));
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo4043d(View view, Boolean bool) {
            l.m4096f(view, bool.booleanValue());
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo4044g(Boolean bool, Boolean bool2) {
            return !m4062a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$b */
    public class b extends f<CharSequence> {
        public b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo4042c(View view) {
            return l.m4091a(view);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo4043d(View view, CharSequence charSequence) {
            l.m4095e(view, charSequence);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo4044g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$c */
    public class c extends f<CharSequence> {
        public c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo4042c(View view) {
            return n.m4099a(view);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo4043d(View view, CharSequence charSequence) {
            n.m4101c(view, charSequence);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo4044g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$d */
    public class d extends f<Boolean> {
        public d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo4042c(View view) {
            return Boolean.valueOf(l.m4092b(view));
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo4043d(View view, Boolean bool) {
            l.m4094d(view, bool.booleanValue());
        }

        @Override // androidx.core.view.C0762c1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo4044g(Boolean bool, Boolean bool2) {
            return !m4062a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$e */
    public static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final WeakHashMap<View, Boolean> f3755a = new WeakHashMap<>();

        /* JADX INFO: renamed from: a */
        public void m4057a(View view) {
            this.f3755a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m4059c(view);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m4058b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                C0762c1.m3987X(key, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m4059c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: d */
        public void m4060d(View view) {
            this.f3755a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m4061e(view);
        }

        /* JADX INFO: renamed from: e */
        public final void m4061e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.f3755a.entrySet().iterator();
                while (it.hasNext()) {
                    m4058b(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m4059c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$g */
    public static class g {
        /* JADX INFO: renamed from: a */
        public static WindowInsets m4066a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        public static WindowInsets m4067b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: c */
        public static void m4068c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$h */
    public static class h {

        /* JADX INFO: renamed from: androidx.core.view.c1$h$a */
        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            public C0758b2 f3760a = null;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ View f3761b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC0795k0 f3762c;

            public a(View view, InterfaceC0795k0 interfaceC0795k0) {
                this.f3761b = view;
                this.f3762c = interfaceC0795k0;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C0758b2 c0758b2M3860y = C0758b2.m3860y(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.m4069a(windowInsets, this.f3761b);
                    if (c0758b2M3860y.equals(this.f3760a)) {
                        return this.f3762c.onApplyWindowInsets(view, c0758b2M3860y).m3882w();
                    }
                }
                this.f3760a = c0758b2M3860y;
                C0758b2 c0758b2OnApplyWindowInsets = this.f3762c.onApplyWindowInsets(view, c0758b2M3860y);
                if (i10 >= 30) {
                    return c0758b2OnApplyWindowInsets.m3882w();
                }
                C0762c1.m4013l0(view);
                return c0758b2OnApplyWindowInsets.m3882w();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m4069a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* JADX INFO: renamed from: b */
        public static C0758b2 m4070b(View view, C0758b2 c0758b2, Rect rect) {
            WindowInsets windowInsetsM3882w = c0758b2.m3882w();
            if (windowInsetsM3882w != null) {
                return C0758b2.m3860y(view.computeSystemWindowInsets(windowInsetsM3882w, rect), view);
            }
            rect.setEmpty();
            return c0758b2;
        }

        /* JADX INFO: renamed from: c */
        public static ColorStateList m4071c(View view) {
            return view.getBackgroundTintList();
        }

        /* JADX INFO: renamed from: d */
        public static PorterDuff.Mode m4072d(View view) {
            return view.getBackgroundTintMode();
        }

        /* JADX INFO: renamed from: e */
        public static float m4073e(View view) {
            return view.getElevation();
        }

        /* JADX INFO: renamed from: f */
        public static String m4074f(View view) {
            return view.getTransitionName();
        }

        /* JADX INFO: renamed from: g */
        public static float m4075g(View view) {
            return view.getTranslationZ();
        }

        /* JADX INFO: renamed from: h */
        public static float m4076h(View view) {
            return view.getZ();
        }

        /* JADX INFO: renamed from: i */
        public static boolean m4077i(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* JADX INFO: renamed from: j */
        public static void m4078j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* JADX INFO: renamed from: k */
        public static void m4079k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* JADX INFO: renamed from: l */
        public static void m4080l(View view, float f10) {
            view.setElevation(f10);
        }

        /* JADX INFO: renamed from: m */
        public static void m4081m(View view, InterfaceC0795k0 interfaceC0795k0) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R$id.tag_on_apply_window_listener, interfaceC0795k0);
            }
            if (interfaceC0795k0 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, interfaceC0795k0));
            }
        }

        /* JADX INFO: renamed from: n */
        public static void m4082n(View view, String str) {
            view.setTransitionName(str);
        }

        /* JADX INFO: renamed from: o */
        public static void m4083o(View view, float f10) {
            view.setTranslationZ(f10);
        }

        /* JADX INFO: renamed from: p */
        public static void m4084p(View view, float f10) {
            view.setZ(f10);
        }

        /* JADX INFO: renamed from: q */
        public static void m4085q(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$i */
    public static class i {
        /* JADX INFO: renamed from: a */
        public static C0758b2 m4086a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C0758b2 c0758b2M3859x = C0758b2.m3859x(rootWindowInsets);
            c0758b2M3859x.m3880u(c0758b2M3859x);
            c0758b2M3859x.m3864d(view.getRootView());
            return c0758b2M3859x;
        }

        /* JADX INFO: renamed from: b */
        public static void m4087b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$j */
    public static class j {
        /* JADX INFO: renamed from: a */
        public static void m4088a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$k */
    public static class k {
        /* JADX INFO: renamed from: a */
        public static int m4089a(View view) {
            return view.getImportantForAutofill();
        }

        /* JADX INFO: renamed from: b */
        public static void m4090b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$l */
    public static class l {
        /* JADX INFO: renamed from: a */
        public static CharSequence m4091a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m4092b(View view) {
            return view.isAccessibilityHeading();
        }

        /* JADX INFO: renamed from: c */
        public static boolean m4093c(View view) {
            return view.isScreenReaderFocusable();
        }

        /* JADX INFO: renamed from: d */
        public static void m4094d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        /* JADX INFO: renamed from: e */
        public static void m4095e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: renamed from: f */
        public static void m4096f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$m */
    public static class m {
        /* JADX INFO: renamed from: a */
        public static View.AccessibilityDelegate m4097a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* JADX INFO: renamed from: b */
        public static void m4098b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$n */
    public static class n {
        /* JADX INFO: renamed from: a */
        public static CharSequence m4099a(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: renamed from: b */
        public static C0759b3 m4100b(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C0759b3.m3930e(windowInsetsController);
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public static void m4101c(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$o */
    public static final class o {
        /* JADX INFO: renamed from: a */
        public static String[] m4102a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* JADX INFO: renamed from: b */
        public static C0765d m4103b(View view, C0765d c0765d) {
            ContentInfo contentInfoM4119f = c0765d.m4119f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM4119f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM4119f ? c0765d : C0765d.m4115g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$p */
    public interface p {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$q */
    public static class q {

        /* JADX INFO: renamed from: d */
        public static final ArrayList<WeakReference<View>> f3763d = new ArrayList<>();

        /* JADX INFO: renamed from: a */
        public WeakHashMap<View, Boolean> f3764a = null;

        /* JADX INFO: renamed from: b */
        public SparseArray<WeakReference<View>> f3765b = null;

        /* JADX INFO: renamed from: c */
        public WeakReference<KeyEvent> f3766c = null;

        /* JADX INFO: renamed from: a */
        public static q m4104a(View view) {
            q qVar = (q) view.getTag(R$id.tag_unhandled_key_event_manager);
            if (qVar != null) {
                return qVar;
            }
            q qVar2 = new q();
            view.setTag(R$id.tag_unhandled_key_event_manager, qVar2);
            return qVar2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m4105b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                m4110g();
            }
            View viewM4106c = m4106c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewM4106c != null && !KeyEvent.isModifierKey(keyCode)) {
                    m4107d().put(keyCode, new WeakReference<>(viewM4106c));
                }
            }
            return viewM4106c != null;
        }

        /* JADX INFO: renamed from: c */
        public final View m4106c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f3764a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewM4106c = m4106c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewM4106c != null) {
                            return viewM4106c;
                        }
                    }
                }
                if (m4108e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final SparseArray<WeakReference<View>> m4107d() {
            if (this.f3765b == null) {
                this.f3765b = new SparseArray<>();
            }
            return this.f3765b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m4108e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R$id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((p) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m4109f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f3766c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f3766c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayM4107d = m4107d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayM4107d.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayM4107d.valueAt(iIndexOfKey);
                sparseArrayM4107d.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayM4107d.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                m4108e(view, keyEvent);
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final void m4110g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f3764a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f3763d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f3764a == null) {
                        this.f3764a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f3763d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f3764a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f3764a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: A */
    public static int m3952A(View view) {
        return view.getLayoutDirection();
    }

    @Deprecated
    /* JADX INFO: renamed from: A0 */
    public static void m3953A0(View view, int i10) {
        view.setLabelFor(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: B */
    public static int m3954B(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: B0 */
    public static void m3955B0(View view, InterfaceC0795k0 interfaceC0795k0) {
        h.m4081m(view, interfaceC0795k0);
    }

    @Deprecated
    /* JADX INFO: renamed from: C */
    public static int m3956C(View view) {
        return view.getMinimumWidth();
    }

    @Deprecated
    /* JADX INFO: renamed from: C0 */
    public static void m3957C0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: D */
    public static String[] m3958D(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.m4102a(view) : (String[]) view.getTag(R$id.tag_on_receive_content_mime_types);
    }

    /* JADX INFO: renamed from: D0 */
    public static void m3959D0(View view, C0811o0 c0811o0) {
        j.m4088a(view, (PointerIcon) (c0811o0 != null ? c0811o0.m4236a() : null));
    }

    @Deprecated
    /* JADX INFO: renamed from: E */
    public static int m3960E(View view) {
        return view.getPaddingEnd();
    }

    /* JADX INFO: renamed from: E0 */
    public static void m3961E0(View view, boolean z10) {
        m4017n0().m4065f(view, Boolean.valueOf(z10));
    }

    @Deprecated
    /* JADX INFO: renamed from: F */
    public static int m3962F(View view) {
        return view.getPaddingStart();
    }

    /* JADX INFO: renamed from: F0 */
    public static void m3963F0(View view, int i10, int i11) {
        i.m4087b(view, i10, i11);
    }

    @Deprecated
    /* JADX INFO: renamed from: G */
    public static ViewParent m3964G(View view) {
        return view.getParentForAccessibility();
    }

    /* JADX INFO: renamed from: G0 */
    public static void m3965G0(View view, String str) {
        h.m4082n(view, str);
    }

    /* JADX INFO: renamed from: H */
    public static C0758b2 m3966H(View view) {
        return i.m4086a(view);
    }

    /* JADX INFO: renamed from: H0 */
    public static void m3967H0(View view, float f10) {
        h.m4083o(view, f10);
    }

    /* JADX INFO: renamed from: I */
    public static CharSequence m3968I(View view) {
        return m3973K0().m4064e(view);
    }

    /* JADX INFO: renamed from: I0 */
    public static void m3969I0(View view, C0812o1.b bVar) {
        C0812o1.m4238d(view, bVar);
    }

    /* JADX INFO: renamed from: J */
    public static String m3970J(View view) {
        return h.m4074f(view);
    }

    /* JADX INFO: renamed from: J0 */
    public static void m3971J0(View view, float f10) {
        h.m4084p(view, f10);
    }

    /* JADX INFO: renamed from: K */
    public static float m3972K(View view) {
        return h.m4075g(view);
    }

    /* JADX INFO: renamed from: K0 */
    public static f<CharSequence> m3973K0() {
        return new c(R$id.tag_state_description, CharSequence.class, 64, 30);
    }

    @Deprecated
    /* JADX INFO: renamed from: L */
    public static C0759b3 m3974L(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.m4100b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return C0808n1.m4222a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public static void m3975L0(View view) {
        h.m4085q(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: M */
    public static int m3976M(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* JADX INFO: renamed from: N */
    public static float m3977N(View view) {
        return h.m4076h(view);
    }

    /* JADX INFO: renamed from: O */
    public static boolean m3978O(View view) {
        return m4016n(view) != null;
    }

    @Deprecated
    /* JADX INFO: renamed from: P */
    public static boolean m3979P(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    /* JADX INFO: renamed from: Q */
    public static boolean m3980Q(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: R */
    public static boolean m3981R(View view) {
        Boolean boolM4064e = m3992b().m4064e(view);
        return boolM4064e != null && boolM4064e.booleanValue();
    }

    @Deprecated
    /* JADX INFO: renamed from: S */
    public static boolean m3982S(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    /* JADX INFO: renamed from: T */
    public static boolean m3983T(View view) {
        return view.isLaidOut();
    }

    /* JADX INFO: renamed from: U */
    public static boolean m3984U(View view) {
        return h.m4077i(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: V */
    public static boolean m3985V(View view) {
        return view.isPaddingRelative();
    }

    /* JADX INFO: renamed from: W */
    public static boolean m3986W(View view) {
        Boolean boolM4064e = m4017n0().m4064e(view);
        return boolM4064e != null && boolM4064e.booleanValue();
    }

    /* JADX INFO: renamed from: X */
    public static void m3987X(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = m4020p(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(m4020p(view));
                    m4039y0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError e10) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e10);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(m4020p(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m3988Y(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    /* JADX INFO: renamed from: Z */
    public static void m3989Z(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C0765d m3990a(C0765d c0765d) {
        return c0765d;
    }

    /* JADX INFO: renamed from: a0 */
    public static C0758b2 m3991a0(View view, C0758b2 c0758b2) {
        WindowInsets windowInsetsM3882w = c0758b2.m3882w();
        if (windowInsetsM3882w != null) {
            WindowInsets windowInsetsM4067b = g.m4067b(view, windowInsetsM3882w);
            if (!windowInsetsM4067b.equals(windowInsetsM3882w)) {
                return C0758b2.m3860y(windowInsetsM4067b, view);
            }
        }
        return c0758b2;
    }

    /* JADX INFO: renamed from: b */
    public static f<Boolean> m3992b() {
        return new d(R$id.tag_accessibility_heading, Boolean.class, 28);
    }

    @Deprecated
    /* JADX INFO: renamed from: b0 */
    public static void m3993b0(View view, C18939t c18939t) {
        view.onInitializeAccessibilityNodeInfo(c18939t.m91958I0());
    }

    /* JADX INFO: renamed from: c */
    public static int m3994c(View view, CharSequence charSequence, InterfaceC18942w interfaceC18942w) {
        int iM4024r = m4024r(view, charSequence);
        if (iM4024r != -1) {
            m3996d(view, new C18939t.a(iM4024r, charSequence, interfaceC18942w));
        }
        return iM4024r;
    }

    /* JADX INFO: renamed from: c0 */
    public static f<CharSequence> m3995c0() {
        return new b(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    /* JADX INFO: renamed from: d */
    public static void m3996d(View view, C18939t.a aVar) {
        m4010k(view);
        m4009j0(aVar.m92024b(), view);
        m4022q(view).add(aVar);
        m3987X(view, 0);
    }

    @Deprecated
    /* JADX INFO: renamed from: d0 */
    public static boolean m3997d0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    @Deprecated
    /* JADX INFO: renamed from: e */
    public static C0792j1 m3998e(View view) {
        if (f3749a == null) {
            f3749a = new WeakHashMap<>();
        }
        C0792j1 c0792j1 = f3749a.get(view);
        if (c0792j1 != null) {
            return c0792j1;
        }
        C0792j1 c0792j2 = new C0792j1(view);
        f3749a.put(view, c0792j2);
        return c0792j2;
    }

    /* JADX INFO: renamed from: e0 */
    public static C0765d m3999e0(View view, C0765d c0765d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0765d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.m4103b(view, c0765d);
        }
        InterfaceC0799l0 interfaceC0799l0 = (InterfaceC0799l0) view.getTag(R$id.tag_on_receive_content_listener);
        if (interfaceC0799l0 == null) {
            return m4034w(view).mo2608a(c0765d);
        }
        C0765d c0765dMo4215a = interfaceC0799l0.mo4215a(view, c0765d);
        if (c0765dMo4215a == null) {
            return null;
        }
        return m4034w(view).mo2608a(c0765dMo4215a);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static boolean m4000f(View view, int i10) {
        return view.canScrollVertically(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: f0 */
    public static void m4001f0(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: g */
    public static C0758b2 m4002g(View view, C0758b2 c0758b2, Rect rect) {
        return h.m4070b(view, c0758b2, rect);
    }

    @Deprecated
    /* JADX INFO: renamed from: g0 */
    public static void m4003g0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: h */
    public static C0758b2 m4004h(View view, C0758b2 c0758b2) {
        WindowInsets windowInsetsM3882w = c0758b2.m3882w();
        if (windowInsetsM3882w != null) {
            WindowInsets windowInsetsM4066a = g.m4066a(view, windowInsetsM3882w);
            if (!windowInsetsM4066a.equals(windowInsetsM3882w)) {
                return C0758b2.m3860y(windowInsetsM4066a, view);
            }
        }
        return c0758b2;
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    /* JADX INFO: renamed from: h0 */
    public static void m4005h0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m4006i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.m4104a(view).m4105b(view, keyEvent);
    }

    /* JADX INFO: renamed from: i0 */
    public static void m4007i0(View view, int i10) {
        m4009j0(i10, view);
        m3987X(view, 0);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m4008j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return q.m4104a(view).m4109f(keyEvent);
    }

    /* JADX INFO: renamed from: j0 */
    public static void m4009j0(int i10, View view) {
        List<C18939t.a> listM4022q = m4022q(view);
        for (int i11 = 0; i11 < listM4022q.size(); i11++) {
            if (listM4022q.get(i11).m92024b() == i10) {
                listM4022q.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m4010k(View view) {
        C0750a c0750aM4014m = m4014m(view);
        if (c0750aM4014m == null) {
            c0750aM4014m = new C0750a();
        }
        m4019o0(view, c0750aM4014m);
    }

    /* JADX INFO: renamed from: k0 */
    public static void m4011k0(View view, C18939t.a aVar, CharSequence charSequence, InterfaceC18942w interfaceC18942w) {
        if (interfaceC18942w == null && charSequence == null) {
            m4007i0(view, aVar.m92024b());
        } else {
            m3996d(view, aVar.m92023a(charSequence, interfaceC18942w));
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: l */
    public static int m4012l() {
        return View.generateViewId();
    }

    /* JADX INFO: renamed from: l0 */
    public static void m4013l0(View view) {
        g.m4068c(view);
    }

    /* JADX INFO: renamed from: m */
    public static C0750a m4014m(View view) {
        View.AccessibilityDelegate accessibilityDelegateM4016n = m4016n(view);
        if (accessibilityDelegateM4016n == null) {
            return null;
        }
        return accessibilityDelegateM4016n instanceof C0750a.a ? ((C0750a.a) accessibilityDelegateM4016n).f3698a : new C0750a(accessibilityDelegateM4016n);
    }

    /* JADX INFO: renamed from: m0 */
    public static void m4015m0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.m4098b(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static View.AccessibilityDelegate m4016n(View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.m4097a(view) : m4018o(view);
    }

    /* JADX INFO: renamed from: n0 */
    public static f<Boolean> m4017n0() {
        return new a(R$id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: o */
    public static View.AccessibilityDelegate m4018o(View view) {
        if (f3751c) {
            return null;
        }
        if (f3750b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3750b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3751c = true;
                return null;
            }
        }
        try {
            Object obj = f3750b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3751c = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public static void m4019o0(View view, C0750a c0750a) {
        if (c0750a == null && (m4016n(view) instanceof C0750a.a)) {
            c0750a = new C0750a();
        }
        m4039y0(view);
        view.setAccessibilityDelegate(c0750a == null ? null : c0750a.m3806d());
    }

    /* JADX INFO: renamed from: p */
    public static CharSequence m4020p(View view) {
        return m3995c0().m4064e(view);
    }

    /* JADX INFO: renamed from: p0 */
    public static void m4021p0(View view, boolean z10) {
        m3992b().m4065f(view, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: q */
    public static List<C18939t.a> m4022q(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R$id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R$id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    @Deprecated
    /* JADX INFO: renamed from: q0 */
    public static void m4023q0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    /* JADX INFO: renamed from: r */
    public static int m4024r(View view, CharSequence charSequence) {
        List<C18939t.a> listM4022q = m4022q(view);
        for (int i10 = 0; i10 < listM4022q.size(); i10++) {
            if (TextUtils.equals(charSequence, listM4022q.get(i10).m92025c())) {
                return listM4022q.get(i10).m92024b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f3752d;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listM4022q.size(); i14++) {
                z10 &= listM4022q.get(i14).m92024b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: r0 */
    public static void m4025r0(View view, CharSequence charSequence) {
        m3995c0().m4065f(view, charSequence);
        if (charSequence != null) {
            f3754f.m4057a(view);
        } else {
            f3754f.m4060d(view);
        }
    }

    /* JADX INFO: renamed from: s */
    public static ColorStateList m4026s(View view) {
        return h.m4071c(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: s0 */
    public static void m4027s0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* JADX INFO: renamed from: t */
    public static PorterDuff.Mode m4028t(View view) {
        return h.m4072d(view);
    }

    /* JADX INFO: renamed from: t0 */
    public static void m4029t0(View view, ColorStateList colorStateList) {
        h.m4078j(view, colorStateList);
    }

    @Deprecated
    /* JADX INFO: renamed from: u */
    public static Display m4030u(View view) {
        return view.getDisplay();
    }

    /* JADX INFO: renamed from: u0 */
    public static void m4031u0(View view, PorterDuff.Mode mode) {
        h.m4079k(view, mode);
    }

    /* JADX INFO: renamed from: v */
    public static float m4032v(View view) {
        return h.m4073e(view);
    }

    @Deprecated
    /* JADX INFO: renamed from: v0 */
    public static void m4033v0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public static InterfaceC0803m0 m4034w(View view) {
        return view instanceof InterfaceC0803m0 ? (InterfaceC0803m0) view : f3753e;
    }

    /* JADX INFO: renamed from: w0 */
    public static void m4035w0(View view, float f10) {
        h.m4080l(view, f10);
    }

    @Deprecated
    /* JADX INFO: renamed from: x */
    public static boolean m4036x(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    /* JADX INFO: renamed from: x0 */
    public static void m4037x0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: y */
    public static int m4038y(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: y0 */
    public static void m4039y0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: z */
    public static int m4040z(View view) {
        return k.m4089a(view);
    }

    /* JADX INFO: renamed from: z0 */
    public static void m4041z0(View view, int i10) {
        k.m4090b(view, i10);
    }

    /* JADX INFO: renamed from: androidx.core.view.c1$f */
    public static abstract class f<T> {

        /* JADX INFO: renamed from: a */
        public final int f3756a;

        /* JADX INFO: renamed from: b */
        public final Class<T> f3757b;

        /* JADX INFO: renamed from: c */
        public final int f3758c;

        /* JADX INFO: renamed from: d */
        public final int f3759d;

        public f(int i10, Class<T> cls, int i11, int i12) {
            this.f3756a = i10;
            this.f3757b = cls;
            this.f3759d = i11;
            this.f3758c = i12;
        }

        /* JADX INFO: renamed from: a */
        public boolean m4062a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* JADX INFO: renamed from: b */
        public final boolean m4063b() {
            return Build.VERSION.SDK_INT >= this.f3758c;
        }

        /* JADX INFO: renamed from: c */
        public abstract T mo4042c(View view);

        /* JADX INFO: renamed from: d */
        public abstract void mo4043d(View view, T t10);

        /* JADX INFO: renamed from: e */
        public T m4064e(View view) {
            if (m4063b()) {
                return mo4042c(view);
            }
            T t10 = (T) view.getTag(this.f3756a);
            if (this.f3757b.isInstance(t10)) {
                return t10;
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public void m4065f(View view, T t10) {
            if (m4063b()) {
                mo4043d(view, t10);
            } else if (mo4044g(m4064e(view), t10)) {
                C0762c1.m4010k(view);
                view.setTag(this.f3756a, t10);
                C0762c1.m3987X(view, this.f3759d);
            }
        }

        /* JADX INFO: renamed from: g */
        public abstract boolean mo4044g(T t10, T t11);

        public f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }
    }
}
