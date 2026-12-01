package com.google.android.material.badge;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.ParcelableSparseArray;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.google.android.material.badge.b */
/* JADX INFO: loaded from: classes4.dex */
public class C10281b {

    /* JADX INFO: renamed from: a */
    public static final boolean f62346a = false;

    /* JADX INFO: renamed from: a */
    public static void m59701a(C10280a c10280a, View view, FrameLayout frameLayout) {
        m59705e(c10280a, view, frameLayout);
        if (c10280a.m59684j() != null) {
            c10280a.m59684j().setForeground(c10280a);
        } else if (f62346a) {
            C16412h0.m82600a("Trying to reference null customBadgeParent");
        } else {
            view.getOverlay().add(c10280a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static SparseArray<C10280a> m59702b(Context context, ParcelableSparseArray parcelableSparseArray) {
        SparseArray<C10280a> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        for (int i10 = 0; i10 < parcelableSparseArray.size(); i10++) {
            int iKeyAt = parcelableSparseArray.keyAt(i10);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i10);
            sparseArray.put(iKeyAt, state != null ? C10280a.m59658e(context, state) : null);
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: c */
    public static ParcelableSparseArray m59703c(SparseArray<C10280a> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            C10280a c10280aValueAt = sparseArray.valueAt(i10);
            parcelableSparseArray.put(iKeyAt, c10280aValueAt != null ? c10280aValueAt.m59694t() : null);
        }
        return parcelableSparseArray;
    }

    /* JADX INFO: renamed from: d */
    public static void m59704d(C10280a c10280a, View view) {
        if (c10280a == null) {
            return;
        }
        if (f62346a || c10280a.m59684j() != null) {
            c10280a.m59684j().setForeground(null);
        } else {
            view.getOverlay().remove(c10280a);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m59705e(C10280a c10280a, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c10280a.setBounds(rect);
        c10280a.m59674Q(view, frameLayout);
    }

    /* JADX INFO: renamed from: f */
    public static void m59706f(Rect rect, float f10, float f11, float f12, float f13) {
        rect.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
    }
}
