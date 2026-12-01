package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class BNTextView extends TextView implements IVisibility {
    private static final String ANIM_VISIBLE = "anim_visible";
    private static final String DEFAULT_VISIBLE = "default_visible";
    private Map<String, Boolean> mVisibleMap;

    public BNTextView(Context context) {
        super(context);
    }

    private Map<String, Boolean> getVisibleMap() {
        if (this.mVisibleMap == null) {
            this.mVisibleMap = new HashMap();
        }
        return this.mVisibleMap;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        getVisibleMap().put(DEFAULT_VISIBLE, Boolean.valueOf(i10 == 0));
        super.setVisibility(i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisible(String str, boolean z10) {
        boolean z11;
        getVisibleMap().put(str, Boolean.valueOf(z10));
        if (!getVisibleMap().containsKey(DEFAULT_VISIBLE)) {
            getVisibleMap().put(DEFAULT_VISIBLE, Boolean.valueOf(getVisibility() == 0));
        }
        Iterator<Boolean> it = getVisibleMap().values().iterator();
        loop0: while (true) {
            z11 = true;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                Boolean next = it.next();
                if (!z11 || !next.booleanValue()) {
                    z11 = false;
                }
            }
        }
        super.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisibleByAnim(boolean z10) {
        setVisible(ANIM_VISIBLE, z10);
    }

    public BNTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BNTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.IVisibility
    public void setVisible(boolean z10) {
        setVisible(DEFAULT_VISIBLE, z10);
    }
}
