package com.baidu.navisdk.adapter.struct;

import android.graphics.drawable.Drawable;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.routeguide.model.RGLineItem;

/* JADX INFO: loaded from: classes2.dex */
public class BNavLineItem {
    private final Drawable drawable;
    private final String resName;

    public BNavLineItem(RGLineItem rGLineItem) {
        this.resName = rGLineItem.getResName();
        this.drawable = rGLineItem.getDrawable(C4665a.m20958c().m20959a());
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    public String getResName() {
        return this.resName;
    }
}
