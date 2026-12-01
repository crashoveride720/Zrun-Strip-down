package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class RGExitServiceAreaTextView extends TextView {

    /* JADX INFO: renamed from: a */
    private int f34276a;

    /* JADX INFO: renamed from: b */
    private Paint f34277b;

    /* JADX INFO: renamed from: c */
    private boolean f34278c;

    public RGExitServiceAreaTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34278c = false;
        this.f34277b = getPaint();
        this.f34276a = getMaxWidth();
    }

    /* JADX INFO: renamed from: b */
    private String m37520b(String str) {
        String strTrim = str.trim();
        if (!C7283p0.m38228d(strTrim)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGExitServiceAreaTextView", "subExitDrName-> maxWidth= " + this.f34276a + "measureText= " + this.f34277b.measureText(strTrim));
            }
            if (this.f34276a < this.f34277b.measureText(strTrim) && strTrim.contains(" ")) {
                strTrim = m37520b(strTrim.substring(0, strTrim.lastIndexOf(" ")));
            }
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGExitServiceAreaTextView", "subExitDrName-> text= " + str + ", newText= " + strTrim);
        }
        return strTrim;
    }

    /* JADX INFO: renamed from: a */
    public void m37521a(String str) {
        if (C7283p0.m38228d(str) || !str.contains(" ")) {
            return;
        }
        String strM37520b = m37520b(str);
        if (str.equals(strM37520b)) {
            this.f34278c = true;
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGExitServiceAreaTextView", "handleExitDrNameText-> subExitDrName - text= " + str + ", newText= " + strM37520b);
        }
        setText(strM37520b);
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f34278c) {
            return;
        }
        if (this.f34276a <= 0) {
            this.f34276a = getMeasuredWidth();
        }
        m37521a(getText().toString());
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        this.f34276a = i10;
        super.setMaxWidth(i10);
    }

    public void setSrcText(String str) {
        if (str != null) {
            this.f34278c = false;
            setText(str);
        }
    }

    public RGExitServiceAreaTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
