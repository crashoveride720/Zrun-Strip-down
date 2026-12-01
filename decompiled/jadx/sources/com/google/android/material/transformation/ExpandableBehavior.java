package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0762c1;
import java.util.List;
import p626sf.InterfaceC18487a;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0734c<View> {

    /* JADX INFO: renamed from: a */
    public int f63920a;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    public class ViewTreeObserverOnPreDrawListenerC10539a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f63921a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f63922b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC18487a f63923c;

        public ViewTreeObserverOnPreDrawListenerC10539a(View view, int i10, InterfaceC18487a interfaceC18487a) {
            this.f63921a = view;
            this.f63922b = i10;
            this.f63923c = interfaceC18487a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f63921a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f63920a == this.f63922b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC18487a interfaceC18487a = this.f63923c;
                expandableBehavior.mo61553L((View) interfaceC18487a, this.f63921a, interfaceC18487a.mo60480a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f63920a = 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m61551J(boolean z10) {
        int i10 = this.f63920a;
        if (z10) {
            return i10 == 0 || i10 == 2;
        }
        return i10 == 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public InterfaceC18487a m61552K(CoordinatorLayout coordinatorLayout, View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = dependencies.get(i10);
            if (mo3715i(coordinatorLayout, view, view2)) {
                return (InterfaceC18487a) view2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public abstract boolean mo61553L(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: i */
    public abstract boolean mo3715i(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: l */
    public boolean mo3718l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC18487a interfaceC18487a = (InterfaceC18487a) view2;
        if (!m61551J(interfaceC18487a.mo60480a())) {
            return false;
        }
        this.f63920a = interfaceC18487a.mo60480a() ? 1 : 2;
        return mo61553L((View) interfaceC18487a, view, interfaceC18487a.mo60480a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0734c
    /* JADX INFO: renamed from: p */
    public boolean mo3722p(CoordinatorLayout coordinatorLayout, View view, int i10) {
        InterfaceC18487a interfaceC18487aM61552K;
        if (C0762c1.m3983T(view) || (interfaceC18487aM61552K = m61552K(coordinatorLayout, view)) == null || !m61551J(interfaceC18487aM61552K.mo60480a())) {
            return false;
        }
        int i11 = interfaceC18487aM61552K.mo60480a() ? 1 : 2;
        this.f63920a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC10539a(view, i11, interfaceC18487aM61552K));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f63920a = 0;
    }
}
