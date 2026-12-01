package com.baidu.navisdk.module.carlogo.views;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.carlogo.datas.C5012a;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class ThreeDColorLayout extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private C5012a[] f24019a;

    /* JADX INFO: renamed from: b */
    private int f24020b;

    /* JADX INFO: renamed from: c */
    private SparseArray<ThreeDColorView> f24021c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5029a f24022d;

    /* JADX INFO: renamed from: e */
    private int f24023e;

    /* JADX INFO: renamed from: f */
    private int f24024f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.ThreeDColorLayout$a */
    public interface InterfaceC5029a {
        /* JADX INFO: renamed from: a */
        void mo23065a(C5012a c5012a, int i10);
    }

    public ThreeDColorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m23084a(context);
    }

    /* JADX INFO: renamed from: b */
    private void m23085b() {
        SparseArray<ThreeDColorView> sparseArray = this.f24021c;
        if (sparseArray == null || sparseArray.size() <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int size = this.f24021c.size();
            SparseArray<ThreeDColorView> sparseArray2 = this.f24021c;
            if (i10 >= size) {
                sparseArray2.clear();
                return;
            }
            ThreeDColorView threeDColorViewValueAt = sparseArray2.valueAt(i10);
            if (threeDColorViewValueAt != null) {
                threeDColorViewValueAt.m23091a();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23087a(C5012a[] c5012aArr, int i10, int i11) {
        removeAllViews();
        m23085b();
        this.f24019a = c5012aArr;
        this.f24020b = i10;
        this.f24023e = i11;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateColor(), gifModelArray = ");
            sb2.append(c5012aArr == null ? "null" : Arrays.toString(c5012aArr));
            sb2.append(" selectedColor = ");
            sb2.append(i10);
            LogUtil.m37974e("ThreeDColorLayout", sb2.toString());
        }
        if (c5012aArr == null || c5012aArr.length <= 0) {
            setVisibility(8);
            this.f24021c = null;
            return;
        }
        setVisibility(0);
        this.f24021c = new SparseArray<>(c5012aArr.length);
        for (int i12 = 0; i12 < c5012aArr.length; i12++) {
            C5012a c5012a = c5012aArr[i12];
            if (c5012a != null) {
                int i13 = c5012a.f23971c;
                this.f24021c.put(c5012aArr[i12].f23971c, m23083a(i13, i12, i10 == i13));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDColorLayout", "onClick clickColor: " + iIntValue + ", mCurrentColor:" + this.f24020b);
        }
        if (iIntValue == this.f24020b) {
            return;
        }
        ThreeDColorView threeDColorView = this.f24021c.get(iIntValue);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDColorLayout", "onClick clickColor: " + threeDColorView);
        }
        threeDColorView.setSelected(true);
        ThreeDColorView threeDColorView2 = this.f24021c.get(this.f24020b);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDColorLayout", "onClick mCurrentColor: " + threeDColorView2);
        }
        threeDColorView2.setSelected(false);
        this.f24020b = iIntValue;
        InterfaceC5029a interfaceC5029a = this.f24022d;
        if (interfaceC5029a != null) {
            interfaceC5029a.mo23065a(m23082a(iIntValue), this.f24023e);
        }
    }

    public void setOnColorChangeListener(InterfaceC5029a interfaceC5029a) {
        this.f24022d = interfaceC5029a;
    }

    public ThreeDColorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThreeDColorLayout(Context context) {
        this(context, null);
    }

    public ThreeDColorLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        m23084a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m23084a(Context context) {
        setOrientation(0);
        setGravity(17);
        this.f24024f = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
    }

    /* JADX INFO: renamed from: a */
    private ThreeDColorView m23083a(int i10, int i11, boolean z10) {
        ThreeDColorView threeDColorView = new ThreeDColorView(getContext());
        threeDColorView.m23092a(m23081a(0.2f, i10), i10, m23081a(0.7f, i10), z10);
        threeDColorView.setTag(Integer.valueOf(i10));
        threeDColorView.setOnClickListener(this);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        if (i11 != 0) {
            marginLayoutParams.leftMargin = this.f24024f;
        }
        addView(threeDColorView, i11, marginLayoutParams);
        return threeDColorView;
    }

    /* JADX INFO: renamed from: a */
    private int m23081a(float f10, int i10) {
        return (Math.min(255, Math.max(0, (int) (f10 * 255.0f))) << 24) + (i10 & 16777215);
    }

    /* JADX INFO: renamed from: a */
    private C5012a m23082a(int i10) {
        C5012a[] c5012aArr = this.f24019a;
        if (c5012aArr != null && c5012aArr.length > 0) {
            for (C5012a c5012a : c5012aArr) {
                if (c5012a != null && c5012a.f23971c == i10) {
                    return c5012a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m23086a() {
        removeAllViews();
        m23085b();
        this.f24021c = null;
        this.f24019a = null;
        this.f24022d = null;
    }
}
