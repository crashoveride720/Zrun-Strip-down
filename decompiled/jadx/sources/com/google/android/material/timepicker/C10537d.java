package com.google.android.material.timepicker;

import ag.C0214h;
import ag.C0216j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C0724d;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.C0762c1;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.material.timepicker.d */
/* JADX INFO: loaded from: classes4.dex */
public class C10537d extends ConstraintLayout {

    /* JADX INFO: renamed from: v */
    public final Runnable f63916v;

    /* JADX INFO: renamed from: w */
    public int f63917w;

    /* JADX INFO: renamed from: x */
    public C0214h f63918x;

    public C10537d(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R$layout.material_radial_view_group, this);
        C0762c1.m4027s0(this, m61546i());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RadialViewGroup, i10, 0);
        this.f63917w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RadialViewGroup_materialCircleRadius, 0);
        this.f63916v = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f63915a.mo61512n();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m61544m(View view) {
        return "skip".equals(view.getTag());
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            view.setId(C0762c1.m4012l());
        }
        m61549o();
    }

    /* JADX INFO: renamed from: b */
    public final void m61545b(List<View> list, C0724d c0724d, int i10) {
        Iterator<View> it = list.iterator();
        float size = LlmConfig.TEMPERATURE_MIN;
        while (it.hasNext()) {
            c0724d.m3613s(it.next().getId(), R$id.circle_center, i10, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: i */
    public final Drawable m61546i() {
        C0214h c0214h = new C0214h();
        this.f63918x = c0214h;
        c0214h.m964Z(new C0216j(0.5f));
        this.f63918x.m966b0(ColorStateList.valueOf(-1));
        return this.f63918x;
    }

    /* JADX INFO: renamed from: j */
    public int m61547j(int i10) {
        int i11 = this.f63917w;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    /* JADX INFO: renamed from: k */
    public int m61548k() {
        return this.f63917w;
    }

    /* JADX INFO: renamed from: l */
    public void mo61511l(int i10) {
        this.f63917w = i10;
        mo61512n();
    }

    /* JADX INFO: renamed from: n */
    public void mo61512n() {
        C0724d c0724d = new C0724d();
        c0724d.m3609o(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != R$id.circle_center && !m61544m(childAt)) {
                int i11 = (Integer) childAt.getTag(R$id.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m61545b((List) entry.getValue(), c0724d, m61547j(((Integer) entry.getKey()).intValue()));
        }
        c0724d.m3604i(this);
    }

    /* JADX INFO: renamed from: o */
    public final void m61549o() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f63916v);
            handler.post(this.f63916v);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        mo61512n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m61549o();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f63918x.m966b0(ColorStateList.valueOf(i10));
    }

    public C10537d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
