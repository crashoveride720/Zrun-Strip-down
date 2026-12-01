package com.google.android.material.button;

import ag.C0207a;
import ag.C0218l;
import ag.InterfaceC0210d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.core.view.C0842w;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import eg.C13368a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k */
    public static final int f62532k = R$style.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* JADX INFO: renamed from: a */
    public final List<C10317c> f62533a;

    /* JADX INFO: renamed from: b */
    public final C10319e f62534b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet<InterfaceC10318d> f62535c;

    /* JADX INFO: renamed from: d */
    public final Comparator<MaterialButton> f62536d;

    /* JADX INFO: renamed from: e */
    public Integer[] f62537e;

    /* JADX INFO: renamed from: f */
    public boolean f62538f;

    /* JADX INFO: renamed from: g */
    public boolean f62539g;

    /* JADX INFO: renamed from: h */
    public boolean f62540h;

    /* JADX INFO: renamed from: i */
    public final int f62541i;

    /* JADX INFO: renamed from: j */
    public Set<Integer> f62542j;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    public class C10315a implements Comparator<MaterialButton> {
        public C10315a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    public class C10316b extends C0750a {
        public C10316b() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91991j0(C18939t.f.m92037a(0, 1, MaterialButtonToggleGroup.this.m59919i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    public static class C10317c {

        /* JADX INFO: renamed from: e */
        public static final InterfaceC0210d f62545e = new C0207a(LlmConfig.TEMPERATURE_MIN);

        /* JADX INFO: renamed from: a */
        public InterfaceC0210d f62546a;

        /* JADX INFO: renamed from: b */
        public InterfaceC0210d f62547b;

        /* JADX INFO: renamed from: c */
        public InterfaceC0210d f62548c;

        /* JADX INFO: renamed from: d */
        public InterfaceC0210d f62549d;

        public C10317c(InterfaceC0210d interfaceC0210d, InterfaceC0210d interfaceC0210d2, InterfaceC0210d interfaceC0210d3, InterfaceC0210d interfaceC0210d4) {
            this.f62546a = interfaceC0210d;
            this.f62547b = interfaceC0210d3;
            this.f62548c = interfaceC0210d4;
            this.f62549d = interfaceC0210d2;
        }

        /* JADX INFO: renamed from: a */
        public static C10317c m59931a(C10317c c10317c) {
            InterfaceC0210d interfaceC0210d = f62545e;
            return new C10317c(interfaceC0210d, c10317c.f62549d, interfaceC0210d, c10317c.f62548c);
        }

        /* JADX INFO: renamed from: b */
        public static C10317c m59932b(C10317c c10317c, View view) {
            return C10412w.m60789h(view) ? m59933c(c10317c) : m59934d(c10317c);
        }

        /* JADX INFO: renamed from: c */
        public static C10317c m59933c(C10317c c10317c) {
            InterfaceC0210d interfaceC0210d = c10317c.f62546a;
            InterfaceC0210d interfaceC0210d2 = c10317c.f62549d;
            InterfaceC0210d interfaceC0210d3 = f62545e;
            return new C10317c(interfaceC0210d, interfaceC0210d2, interfaceC0210d3, interfaceC0210d3);
        }

        /* JADX INFO: renamed from: d */
        public static C10317c m59934d(C10317c c10317c) {
            InterfaceC0210d interfaceC0210d = f62545e;
            return new C10317c(interfaceC0210d, interfaceC0210d, c10317c.f62547b, c10317c.f62548c);
        }

        /* JADX INFO: renamed from: e */
        public static C10317c m59935e(C10317c c10317c, View view) {
            return C10412w.m60789h(view) ? m59934d(c10317c) : m59933c(c10317c);
        }

        /* JADX INFO: renamed from: f */
        public static C10317c m59936f(C10317c c10317c) {
            InterfaceC0210d interfaceC0210d = c10317c.f62546a;
            InterfaceC0210d interfaceC0210d2 = f62545e;
            return new C10317c(interfaceC0210d, interfaceC0210d2, c10317c.f62547b, interfaceC0210d2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    public interface InterfaceC10318d {
        /* JADX INFO: renamed from: a */
        void mo59937a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f62532k;
        super(C13368a.m71801c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f62533a = new ArrayList();
        this.f62534b = new C10319e(this, null);
        this.f62535c = new LinkedHashSet<>();
        this.f62536d = new C10315a();
        this.f62538f = false;
        this.f62542j = new HashSet();
        TypedArray typedArrayM60772i = C10409t.m60772i(getContext(), attributeSet, R$styleable.MaterialButtonToggleGroup, i10, i11, new int[0]);
        setSingleSelection(typedArrayM60772i.getBoolean(R$styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.f62541i = typedArrayM60772i.getResourceId(R$styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.f62540h = typedArrayM60772i.getBoolean(R$styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM60772i.getBoolean(R$styleable.MaterialButtonToggleGroup_android_enabled, true));
        typedArrayM60772i.recycle();
        C0762c1.m4037x0(this, 1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m59921k(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m59921k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && m59921k(i11)) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: p */
    public static void m59911p(C0218l.b bVar, C10317c c10317c) {
        if (c10317c == null) {
            bVar.m1054o(LlmConfig.TEMPERATURE_MIN);
        } else {
            bVar.m1048B(c10317c.f62546a).m1059t(c10317c.f62549d).m1052F(c10317c.f62547b).m1063x(c10317c.f62548c);
        }
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C0762c1.m4012l());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f62534b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m59915e(materialButton.getId(), materialButton.isChecked());
        C0218l shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f62533a.add(new C10317c(shapeAppearanceModel.m1026r(), shapeAppearanceModel.m1019j(), shapeAppearanceModel.m1028t(), shapeAppearanceModel.m1021l()));
        materialButton.setEnabled(isEnabled());
        C0762c1.m4019o0(materialButton, new C10316b());
    }

    /* JADX INFO: renamed from: b */
    public void m59912b(InterfaceC10318d interfaceC10318d) {
        this.f62535c.add(interfaceC10318d);
    }

    /* JADX INFO: renamed from: c */
    public final void m59913c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonM59918h = m59918h(i10);
            int iMin = Math.min(materialButtonM59918h.getStrokeWidth(), m59918h(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM59914d = m59914d(materialButtonM59918h);
            if (getOrientation() == 0) {
                C0842w.m4319c(layoutParamsM59914d, 0);
                C0842w.m4320d(layoutParamsM59914d, -iMin);
                layoutParamsM59914d.topMargin = 0;
            } else {
                layoutParamsM59914d.bottomMargin = 0;
                layoutParamsM59914d.topMargin = -iMin;
                C0842w.m4320d(layoutParamsM59914d, 0);
            }
            materialButtonM59918h.setLayoutParams(layoutParamsM59914d);
        }
        m59924n(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: d */
    public final LinearLayout.LayoutParams m59914d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m59927r();
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m59915e(int i10, boolean z10) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f62542j);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f62539g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f62540h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        m59926q(hashSet);
    }

    /* JADX INFO: renamed from: f */
    public void m59916f() {
        m59926q(new HashSet());
    }

    /* JADX INFO: renamed from: g */
    public final void m59917g(int i10, boolean z10) {
        Iterator<InterfaceC10318d> it = this.f62535c.iterator();
        while (it.hasNext()) {
            it.next().mo59937a(this, i10, z10);
        }
    }

    public int getCheckedButtonId() {
        if (!this.f62539g || this.f62542j.isEmpty()) {
            return -1;
        }
        return this.f62542j.iterator().next().intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = m59918h(i10).getId();
            if (this.f62542j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f62537e;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public final MaterialButton m59918h(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* JADX INFO: renamed from: i */
    public final int m59919i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && m59921k(i11)) {
                i10++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final C10317c m59920j(int i10, int i11, int i12) {
        C10317c c10317c = this.f62533a.get(i10);
        if (i11 == i12) {
            return c10317c;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? C10317c.m59935e(c10317c, this) : C10317c.m59936f(c10317c);
        }
        if (i10 == i12) {
            return z10 ? C10317c.m59932b(c10317c, this) : C10317c.m59931a(c10317c);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m59921k(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: l */
    public boolean m59922l() {
        return this.f62539g;
    }

    /* JADX INFO: renamed from: m */
    public void m59923m(MaterialButton materialButton, boolean z10) {
        if (this.f62538f) {
            return;
        }
        m59915e(materialButton.getId(), z10);
    }

    /* JADX INFO: renamed from: n */
    public final void m59924n(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m59918h(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            C0842w.m4319c(layoutParams, 0);
            C0842w.m4320d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m59925o(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f62538f = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f62538f = false;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f62541i;
        if (i10 != -1) {
            m59926q(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C18939t.m91935J0(accessibilityNodeInfo).m91989i0(C18939t.e.m92036b(1, getVisibleButtonCount(), false, m59922l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        m59928s();
        m59913c();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f62533a.remove(iIndexOfChild);
        }
        m59928s();
        m59913c();
    }

    /* JADX INFO: renamed from: q */
    public final void m59926q(Set<Integer> set) {
        Set<Integer> set2 = this.f62542j;
        this.f62542j = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = m59918h(i10).getId();
            m59925o(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                m59917g(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: r */
    public final void m59927r() {
        TreeMap treeMap = new TreeMap(this.f62536d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(m59918h(i10), Integer.valueOf(i10));
        }
        this.f62537e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* JADX INFO: renamed from: s */
    public void m59928s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonM59918h = m59918h(i10);
            if (materialButtonM59918h.getVisibility() != 8) {
                C0218l.b bVarM1030v = materialButtonM59918h.getShapeAppearanceModel().m1030v();
                m59911p(bVarM1030v, m59920j(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM59918h.setShapeAppearanceModel(bVarM1030v.m1053m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m59918h(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f62540h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f62539g != z10) {
            this.f62539g = z10;
            m59916f();
        }
        m59929t();
    }

    /* JADX INFO: renamed from: t */
    public final void m59929t() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m59918h(i10).setA11yClassName((this.f62539g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    public class C10319e implements MaterialButton.InterfaceC10314b {
        public C10319e() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC10314b
        /* JADX INFO: renamed from: a */
        public void mo59909a(MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ C10319e(MaterialButtonToggleGroup materialButtonToggleGroup, C10315a c10315a) {
            this();
        }
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonToggleGroupStyle);
    }
}
