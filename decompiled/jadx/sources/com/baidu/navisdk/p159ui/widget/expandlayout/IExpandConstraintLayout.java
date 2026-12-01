package com.baidu.navisdk.p159ui.widget.expandlayout;

import p614rp.C18237m;

/* JADX INFO: loaded from: classes3.dex */
public interface IExpandConstraintLayout {

    public static final class DefaultImpls {
        public static /* synthetic */ void onUpdateAllDynamicItem$default(IExpandConstraintLayout iExpandConstraintLayout, boolean z10, int i10, Object obj) {
            if (obj != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: onUpdateAllDynamicItem");
                return;
            }
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            iExpandConstraintLayout.onUpdateAllDynamicItem(z10);
        }
    }

    void onUpdateAllDynamicItem(boolean z10);

    void onUpdateBottomFixedView();

    void onUpdateDynamicItem(String str, int i10);
}
