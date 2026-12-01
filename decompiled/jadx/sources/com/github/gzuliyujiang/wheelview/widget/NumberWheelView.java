package com.github.gzuliyujiang.wheelview.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;
import p614rp.C18237m;

/* JADX INFO: loaded from: classes3.dex */
public class NumberWheelView extends WheelView {
    public NumberWheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: L */
    public void m44964L(int i10, int i11, int i12) {
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        ArrayList arrayList = new ArrayList((iMax - iMin) / i12);
        while (iMin <= iMax) {
            arrayList.add(Integer.valueOf(iMin));
            iMin += i12;
        }
        super.setData(arrayList);
    }

    @Override // com.github.gzuliyujiang.wheelview.widget.WheelView
    @Deprecated
    public void setData(List<?> list) {
        if (isInEditMode()) {
            super.setData(mo44965v());
        } else {
            C18237m.m88688a("Use setRange instead");
        }
    }

    @Override // com.github.gzuliyujiang.wheelview.widget.WheelView
    /* JADX INFO: renamed from: v */
    public List<?> mo44965v() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= 10; i10++) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }
}
