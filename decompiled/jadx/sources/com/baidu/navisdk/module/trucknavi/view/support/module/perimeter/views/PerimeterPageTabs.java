package com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class PerimeterPageTabs extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private int f26173a;

    /* JADX INFO: renamed from: b */
    private InterfaceC5355b f26174b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views.PerimeterPageTabs$a */
    public class ViewOnClickListenerC5354a implements View.OnClickListener {
        public ViewOnClickListenerC5354a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.view.support.module.perimeter.views.PerimeterPageTabs$b */
    public interface InterfaceC5355b {
        /* JADX INFO: renamed from: a */
        void mo25680a(int i10, int i11, boolean z10);
    }

    public PerimeterPageTabs(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25679a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25679a(Context context) {
        setOrientation(0);
        setGravity(16);
        Resources resources = context.getResources();
        resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_70dp);
        resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp);
        resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
        resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
        setOnClickListener(new ViewOnClickListenerC5354a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        boolean zIsSelected = view.isSelected();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("PerimeterPageTabs", "onClick: " + iIntValue + ", isPressed: " + zIsSelected + ", mRouteIndex: " + this.f26173a);
        }
        boolean z10 = !zIsSelected;
        view.setSelected(z10);
        InterfaceC5355b interfaceC5355b = this.f26174b;
        if (interfaceC5355b != null) {
            interfaceC5355b.mo25680a(this.f26173a, iIntValue, z10);
        }
    }

    public void setOnTabClickListener(InterfaceC5355b interfaceC5355b) {
        this.f26174b = interfaceC5355b;
    }

    public PerimeterPageTabs(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PerimeterPageTabs(Context context) {
        this(context, null);
    }
}
