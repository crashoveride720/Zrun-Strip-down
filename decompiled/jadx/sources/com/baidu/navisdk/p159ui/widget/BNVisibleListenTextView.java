package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BNVisibleListenTextView extends AppCompatTextView {
    private VisibleListener visibleListener;

    public interface VisibleListener {

        public static final class DefaultImpls {
            public static void onVisibilityChanged(VisibleListener visibleListener, View view, int i10) {
                view.getClass();
            }

            public static void onWindowVisibilityChanged(VisibleListener visibleListener, int i10) {
            }
        }

        void onVisibilityChanged(View view, int i10);

        void onWindowVisibilityChanged(int i10);
    }

    public /* synthetic */ BNVisibleListenTextView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i10) {
        view.getClass();
        super.onVisibilityChanged(view, i10);
        VisibleListener visibleListener = this.visibleListener;
        if (visibleListener != null) {
            visibleListener.onVisibilityChanged(view, i10);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        VisibleListener visibleListener = this.visibleListener;
        if (visibleListener != null) {
            visibleListener.onWindowVisibilityChanged(i10);
        }
    }

    public final void setVisibleListener(VisibleListener visibleListener) {
        this.visibleListener = visibleListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNVisibleListenTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNVisibleListenTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNVisibleListenTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
    }
}
