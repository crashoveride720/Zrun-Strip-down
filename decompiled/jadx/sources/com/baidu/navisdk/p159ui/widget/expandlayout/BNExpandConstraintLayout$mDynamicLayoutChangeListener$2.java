package com.baidu.navisdk.p159ui.widget.expandlayout;

import android.view.View;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;

/* JADX INFO: loaded from: classes3.dex */
public final class BNExpandConstraintLayout$mDynamicLayoutChangeListener$2 extends AbstractC15528u implements InterfaceC16556a<View.OnLayoutChangeListener> {
    final /* synthetic */ BNExpandConstraintLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNExpandConstraintLayout$mDynamicLayoutChangeListener$2(BNExpandConstraintLayout bNExpandConstraintLayout) {
        super(0);
        this.this$0 = bNExpandConstraintLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
    public static final void m99667invoke$lambda0(BNExpandConstraintLayout bNExpandConstraintLayout, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        bNExpandConstraintLayout.getClass();
        if (i13 - i11 != i17 - i15) {
            bNExpandConstraintLayout.notifyDynamicLayoutChange();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // no.InterfaceC16556a
    public final View.OnLayoutChangeListener invoke() {
        final BNExpandConstraintLayout bNExpandConstraintLayout = this.this$0;
        return new View.OnLayoutChangeListener() { // from class: com.baidu.navisdk.ui.widget.expandlayout.i
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BNExpandConstraintLayout$mDynamicLayoutChangeListener$2.m99667invoke$lambda0(bNExpandConstraintLayout, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
    }
}
