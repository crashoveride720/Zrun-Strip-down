package com.baidu.navisdk;

import com.baidu.navisdk.adapter.BNRoutePlanNode;
import com.baidu.navisdk.adapter.IBNaviViewListener;

/* JADX INFO: renamed from: com.baidu.navisdk.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4664f extends IBNaviViewListener {

    /* JADX INFO: renamed from: b */
    private static C4664f f22288b;

    /* JADX INFO: renamed from: a */
    private IBNaviViewListener f22289a = null;

    private C4664f() {
    }

    /* JADX INFO: renamed from: a */
    public static C4664f m20956a() {
        if (f22288b == null) {
            synchronized (C4664f.class) {
                try {
                    if (f22288b == null) {
                        f22288b = new C4664f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22288b;
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onBottomBarClick(IBNaviViewListener.Action action) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onBottomBarClick(action);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onFloatViewClicked() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onFloatViewClicked();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onFullViewButtonClick(boolean z10) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onFullViewButtonClick(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onFullViewWindowClick(boolean z10) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onFullViewWindowClick(z10);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onMainInfoPanCLick() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onMainInfoPanCLick();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onMapClicked(double d10, double d11) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onMapClicked(d10, d11);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onMapMoved() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onMapMoved();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onNaviBackClick() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onNaviBackClick();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onNaviSettingClick() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onNaviSettingClick();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onNaviTurnClick() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onNaviTurnClick();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onRefreshBtnClick() {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onRefreshBtnClick();
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onViaDeleteClicked(BNRoutePlanNode bNRoutePlanNode) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onViaDeleteClicked(bNRoutePlanNode);
        }
    }

    @Override // com.baidu.navisdk.adapter.IBNaviViewListener
    public void onZoomLevelChange(int i10) {
        IBNaviViewListener iBNaviViewListener = this.f22289a;
        if (iBNaviViewListener != null) {
            iBNaviViewListener.onZoomLevelChange(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20957a(IBNaviViewListener iBNaviViewListener) {
        this.f22289a = iBNaviViewListener;
    }
}
