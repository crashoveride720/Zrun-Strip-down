package com.baidu.navisdk.util.jar.style;

import android.view.View;
import com.baidu.navisdk.p159ui.util.C7080b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class StyleCommonView {
    private static final String TAG = "StyleCommonView";
    public StyleAttr mBackGroundAttr;
    public int mKey;
    public WeakReference<View> mView;

    public StyleCommonView(View view) {
        this.mView = new WeakReference<>(view);
        this.mKey = view.hashCode();
    }

    private void updateBackground(View view) {
        StyleAttr styleAttr = this.mBackGroundAttr;
        if (styleAttr != null) {
            boolean zEquals = "color".equals(styleAttr.mEntryType);
            StyleAttr styleAttr2 = this.mBackGroundAttr;
            if (zEquals) {
                view.setBackgroundColor(C7080b.m37796b(styleAttr2.mId));
            } else if ("drawable".equals(styleAttr2.mEntryType)) {
                view.setBackgroundDrawable(C7080b.m37806f(this.mBackGroundAttr.mId));
            }
        }
    }

    public void updateStyle() {
        View view = this.mView.get();
        if (view == null) {
            return;
        }
        updateBackground(view);
    }
}
