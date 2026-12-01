package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.InterfaceC4581e;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.offlinedownload.InterfaceC5197a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class RoutePlanObserver implements InterfaceC4581e {
    private static BNNetworkingDialog mRoutePlanAvoidTrafficJamDialog;
    private static BNMessageDialog mRoutePlanFirstCalcDialog;
    private static BNMessageDialog mRoutePlanNetworkingDialog;
    private static BNMessageDialog mRoutePlanNoNetNoDataDialog;
    private static BNMessageDialog mRoutePlanOvertimeDialog;
    private static BNCommonProgressDialog mWaitProgress;
    protected WeakReference<Activity> mActivity;
    private InterfaceC5197a mJumpToDownloadListener;
    private BNMessageDialog mNaviMessageDialog = null;

    public RoutePlanObserver(Activity activity, InterfaceC5197a interfaceC5197a) {
        this.mActivity = null;
        this.mJumpToDownloadListener = null;
        this.mActivity = new WeakReference<>(activity);
        this.mJumpToDownloadListener = interfaceC5197a;
    }

    private boolean dismissRoutePlanFirstCalcDialog() {
        BNMessageDialog bNMessageDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNMessageDialog = mRoutePlanFirstCalcDialog) != null && bNMessageDialog.isShowing()) {
            try {
                mRoutePlanFirstCalcDialog.dismiss();
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("", e10);
                }
            }
        }
        mRoutePlanFirstCalcDialog = null;
        return true;
    }

    private String getDebugToastMessage(InterfaceC4581e.c cVar) {
        if (!LogUtil.LOGGABLE) {
            return "";
        }
        return "(" + cVar.f21857a + ")";
    }

    public boolean dismissMessageDialog() {
        BNMessageDialog bNMessageDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNMessageDialog = this.mNaviMessageDialog) != null && bNMessageDialog.isShowing()) {
            try {
                this.mNaviMessageDialog.dismiss();
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("", e10);
                }
            }
        }
        this.mNaviMessageDialog = null;
        return true;
    }

    public boolean dismissRoutePlanAvoidTrafficJamDialog() {
        BNNetworkingDialog bNNetworkingDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNNetworkingDialog = mRoutePlanAvoidTrafficJamDialog) != null && bNNetworkingDialog.isShowing()) {
            try {
                mRoutePlanAvoidTrafficJamDialog.dismiss();
            } catch (Exception unused) {
            }
        }
        mRoutePlanAvoidTrafficJamDialog = null;
        return true;
    }

    public boolean dismissRoutePlanNetworkingDialog() {
        BNMessageDialog bNMessageDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNMessageDialog = mRoutePlanNetworkingDialog) != null && bNMessageDialog.isShowing()) {
            try {
                mRoutePlanNetworkingDialog.dismiss();
            } catch (Exception unused) {
            }
        }
        mRoutePlanNetworkingDialog = null;
        return true;
    }

    public boolean dismissRoutePlanNoNetNoDataDialog() {
        BNMessageDialog bNMessageDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNMessageDialog = mRoutePlanNoNetNoDataDialog) != null && bNMessageDialog.isShowing()) {
            try {
                mRoutePlanNoNetNoDataDialog.dismiss();
            } catch (Exception unused) {
            }
        }
        mRoutePlanNoNetNoDataDialog = null;
        return true;
    }

    public boolean dismissRoutePlanOvertimeDialog() {
        BNMessageDialog bNMessageDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNMessageDialog = mRoutePlanOvertimeDialog) != null && bNMessageDialog.isShowing()) {
            try {
                mRoutePlanOvertimeDialog.dismiss();
            } catch (Exception unused) {
            }
        }
        mRoutePlanOvertimeDialog = null;
        return true;
    }

    public boolean dismissWaitProgressDialog() {
        BNCommonProgressDialog bNCommonProgressDialog;
        if (this.mActivity.get() != null && !this.mActivity.get().isFinishing() && (bNCommonProgressDialog = mWaitProgress) != null && bNCommonProgressDialog.isShowing()) {
            try {
                mWaitProgress.dismiss();
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("RoutePlan", e10);
                }
            }
        }
        mWaitProgress = null;
        return true;
    }

    public InterfaceC5197a getJumpToDownloadListener() {
        return this.mJumpToDownloadListener;
    }

    public String getRoutePlanTipsMsg() {
        String strM37807g;
        int iM20371s = BNRoutePlaner.getInstance().m20371s();
        if (iM20371s == 1) {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_guide_normal);
        } else if (iM20371s != 2) {
            strM37807g = iM20371s != 4 ? C7080b.m37807g(C4662R.string.nsdk_string_rg_guide_normal) : C7080b.m37807g(C4662R.string.nsdk_string_rg_navi_recomment_park);
        } else {
            strM37807g = C7080b.m37807g(C4662R.string.nsdk_string_rg_guide_end);
        }
        BNRoutePlaner.getInstance().m20366p(1);
        return strM37807g;
    }

    public void handleRoutePlanBefore() {
        if (BNRoutePlaner.getInstance().m20494d() == 16 || BNRoutePlaner.getInstance().m20494d() == 7 || C7255b0.m38006t()) {
            return;
        }
        showWaitProgressDialog(this.mActivity.get());
    }

    public void onRouterPlanFailReasonShow(InterfaceC4581e.c cVar) {
        int i10 = cVar.f21857a;
        if (i10 == 420) {
            if (this.mActivity.get() == null || this.mActivity.get().isFinishing()) {
                return;
            }
            TipTool.onCreateToastDialog(this.mActivity.get(), "数据缺失，请检查" + getDebugToastMessage(cVar));
            return;
        }
        WeakReference<Activity> weakReference = this.mActivity;
        if (i10 == 421) {
            if (weakReference.get() == null || this.mActivity.get().isFinishing()) {
                return;
            }
            TipTool.onCreateToastDialog(this.mActivity.get(), "无网络无数据，请检查" + getDebugToastMessage(cVar));
            return;
        }
        if (weakReference.get() == null || this.mActivity.get().isFinishing()) {
            return;
        }
        TipTool.onCreateToastDialog(this.mActivity.get(), cVar.f21858b + getDebugToastMessage(cVar));
    }

    public void onRouterPlanTipShow(InterfaceC4581e.c cVar) {
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing()) {
            return;
        }
        TipTool.onCreateToastDialog(this.mActivity.get(), cVar.f21858b + getDebugToastMessage(cVar));
    }

    public void setJumpToDownloadListener(InterfaceC5197a interfaceC5197a) {
        this.mJumpToDownloadListener = interfaceC5197a;
    }

    public void showMessageDialog(Context context, String str) {
        BNMessageDialog bNMessageDialog;
        dismissMessageDialog();
        if (this.mNaviMessageDialog == null && context != null) {
            this.mNaviMessageDialog = new BNMessageDialog((Activity) context).setMessage(str).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification)).setFirstBtnEnabled(true).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_alert_iknown));
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNMessageDialog = this.mNaviMessageDialog) == null) {
            return;
        }
        try {
            bNMessageDialog.show();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
    }

    public void showReCalRouteQuitDialog() {
    }

    public void showRoutePlanAvoidTrafficJamDialog(Context context, String str, String str2, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        BNNetworkingDialog bNNetworkingDialog;
        dismissRoutePlanAvoidTrafficJamDialog();
        if (mRoutePlanAvoidTrafficJamDialog == null) {
            mRoutePlanAvoidTrafficJamDialog = new BNNetworkingDialog((Activity) context).setNetworkingContentMessage(str).setConfirmNetworkMessage(str2).setConfirmNetworkingListener(onClickListener).setCancleListener(onClickListener2).setTwoButtonMode(true);
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNNetworkingDialog = mRoutePlanAvoidTrafficJamDialog) == null) {
            return;
        }
        try {
            bNNetworkingDialog.show();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
    }

    public void showRoutePlanFirstCalcDialog(Context context, BNBaseDialog.OnNaviClickListener onNaviClickListener) {
        BNMessageDialog bNMessageDialog;
        dismissRoutePlanFirstCalcDialog();
        if (mRoutePlanFirstCalcDialog == null && this.mActivity.get() != null) {
            mRoutePlanFirstCalcDialog = new BNMessageDialog(this.mActivity.get()).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification)).setMessage(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_fist_calc_tip)).setSecondBtnEnabled(false).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_alert_iknown)).setOnFirstBtnClickListener(onNaviClickListener);
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNMessageDialog = mRoutePlanFirstCalcDialog) == null) {
            return;
        }
        try {
            bNMessageDialog.show();
        } catch (Exception e10) {
            LogUtil.m37974e("wy", e10.toString());
        }
    }

    public void showRoutePlanNetworkingDialog(Context context, String str, String str2, BNBaseDialog.OnNaviClickListener onNaviClickListener, BNBaseDialog.OnNaviClickListener onNaviClickListener2) {
        BNMessageDialog bNMessageDialog;
        dismissRoutePlanNetworkingDialog();
        if (mRoutePlanNetworkingDialog == null && this.mActivity.get() != null) {
            mRoutePlanNetworkingDialog = new BNMessageDialog(this.mActivity.get()).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification)).setMessage(str).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_down_data)).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_use_online)).setOnFirstBtnClickListener(onNaviClickListener2).setOnSecondBtnClickListener(onNaviClickListener);
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNMessageDialog = mRoutePlanNetworkingDialog) == null) {
            return;
        }
        try {
            bNMessageDialog.show();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
    }

    public void showRoutePlanNoNetNoDataDialog(Context context, String str) {
        BNMessageDialog bNMessageDialog;
        dismissRoutePlanNoNetNoDataDialog();
        if (mRoutePlanNoNetNoDataDialog == null && this.mActivity.get() != null) {
            mRoutePlanNoNetNoDataDialog = new BNMessageDialog(this.mActivity.get()).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification)).setMessage(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_no_net_no_data_tip) + "\n缺失以下数据：" + str).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_down_data)).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_open_net)).setOnFirstBtnClickListener(new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.2
                @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                public void onClick() {
                    RoutePlanObserver.this.dismissRoutePlanNoNetNoDataDialog();
                    if (RoutePlanObserver.this.mJumpToDownloadListener != null) {
                        RoutePlanObserver.this.mJumpToDownloadListener.mo18913a();
                    }
                }
            }).setOnSecondBtnClickListener(new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.1
                @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                public void onClick() {
                    RoutePlanObserver.this.dismissRoutePlanNoNetNoDataDialog();
                    if (RoutePlanObserver.this.mActivity.get() != null) {
                        RoutePlanObserver.this.mActivity.get().startActivity(new Intent("android.settings.AIRPLANE_MODE_SETTINGS"));
                    }
                }
            });
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNMessageDialog = mRoutePlanNoNetNoDataDialog) == null) {
            return;
        }
        try {
            bNMessageDialog.show();
        } catch (Exception e10) {
            LogUtil.m37974e("wy", e10.toString());
        }
    }

    public void showRoutePlanOvertimeDialog(Context context, BNBaseDialog.OnNaviClickListener onNaviClickListener, BNBaseDialog.OnNaviClickListener onNaviClickListener2) {
        BNMessageDialog bNMessageDialog;
        dismissRoutePlanOvertimeDialog();
        if (mRoutePlanOvertimeDialog == null && this.mActivity.get() != null) {
            mRoutePlanOvertimeDialog = new BNMessageDialog(this.mActivity.get()).setTitleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_alert_notification)).setMessage(JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_recalc_tip)).setFirstBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_negative)).setSecondBtnText(JarUtils.getResources().getString(C4662R.string.nsdk_string_recalc)).setOnFirstBtnClickListener(onNaviClickListener2).setOnSecondBtnClickListener(onNaviClickListener);
        }
        if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNMessageDialog = mRoutePlanOvertimeDialog) == null) {
            return;
        }
        try {
            bNMessageDialog.show();
        } catch (Exception unused) {
        }
    }

    public void showWaitProgressDialog(Context context) {
        BNCommonProgressDialog bNCommonProgressDialog;
        dismissWaitProgressDialog();
        try {
            if (mWaitProgress == null && context != null) {
                mWaitProgress = new BNCommonProgressDialog((Activity) context);
            }
            if (this.mActivity.get() == null || this.mActivity.get().isFinishing() || (bNCommonProgressDialog = mWaitProgress) == null) {
                return;
            }
            bNCommonProgressDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    LogUtil.m37974e("RoutePlan", "WaitProgress onCancel!");
                    RoutePlanObserver.this.showReCalRouteQuitDialog();
                }
            });
            mWaitProgress.setMessage(getRoutePlanTipsMsg());
            mWaitProgress.show();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("", e10);
            }
        }
    }

    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        switch (i10) {
            case 1:
                switch (i11) {
                    case 1:
                        handleRoutePlanBefore();
                        break;
                    case 2:
                    case 4:
                        dismissWaitProgressDialog();
                        break;
                    case 3:
                        if (!C7255b0.m38006t()) {
                            if (this.mActivity.get() != null && !this.mActivity.get().isFinishing()) {
                                TipTool.onCreateToastDialog(this.mActivity.get(), "抱歉，小度没找到");
                            }
                            dismissWaitProgressDialog();
                            break;
                        }
                        break;
                    case 5:
                        onRouterPlanTipShow((InterfaceC4581e.c) obj);
                        BNRoutePlaner.getInstance().m20366p(1);
                        BNRoutePlaner.getInstance().m20503h(0);
                        BNRouteGuider.getInstance().setGuideEndType(0);
                        break;
                    case 6:
                        if (!C7255b0.m38006t()) {
                            onRouterPlanTipShow((InterfaceC4581e.c) obj);
                        }
                        BNRoutePlaner.getInstance().m20366p(1);
                        BNRoutePlaner.getInstance().m20503h(0);
                        BNRouteGuider.getInstance().setGuideEndType(0);
                        break;
                    case 7:
                        dismissWaitProgressDialog();
                        if (!C7255b0.m38006t()) {
                            onRouterPlanFailReasonShow((InterfaceC4581e.c) obj);
                        }
                        BNRoutePlaner.getInstance().m20366p(1);
                        BNRoutePlaner.getInstance().m20503h(0);
                        BNRouteGuider.getInstance().setGuideEndType(0);
                        break;
                }
                break;
            case 2:
                if (8 == i11) {
                    InterfaceC4581e.b bVar = (InterfaceC4581e.b) obj;
                    showRoutePlanNetworkingDialog(this.mActivity.get(), "小度需要" + bVar.f21856b + "数据，才可以带您去这里，请选择：", JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_confirm), bVar.f21855a, new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.5
                        @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                        public void onClick() {
                            RoutePlanObserver.this.dismissRoutePlanNetworkingDialog();
                            if (RoutePlanObserver.this.mJumpToDownloadListener != null) {
                                RoutePlanObserver.this.mJumpToDownloadListener.mo18913a();
                            }
                        }
                    });
                } else if (9 == i11) {
                    dismissRoutePlanNetworkingDialog();
                }
                break;
            case 3:
                if (8 == i11) {
                    showRoutePlanAvoidTrafficJamDialog(this.mActivity.get(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_avoid_trafficjam), JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_avoid_trafficjam_iknow), ((InterfaceC4581e.a) obj).f21854a, new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            RoutePlanObserver.this.dismissRoutePlanAvoidTrafficJamDialog();
                        }
                    });
                } else if (9 == i11) {
                    dismissRoutePlanAvoidTrafficJamDialog();
                }
                break;
            case 4:
                if (8 == i11) {
                    showMessageDialog(this.mActivity.get(), JarUtils.getResources().getString(C4662R.string.nsdk_string_rp_online_network_error, ((InterfaceC4581e.d) obj).f21859a));
                } else if (9 == i11) {
                    dismissMessageDialog();
                }
                break;
            case 5:
                if (!BNRoutePlaner.getInstance().m20379z()) {
                    if (16 == i11) {
                        showRoutePlanOvertimeDialog(this.mActivity.get(), ((InterfaceC4581e.b) obj).f21855a, new BNBaseDialog.OnNaviClickListener() { // from class: com.baidu.navisdk.ui.widget.RoutePlanObserver.6
                            @Override // com.baidu.navisdk.ui.widget.BNBaseDialog.OnNaviClickListener
                            public void onClick() {
                                RoutePlanObserver.this.dismissRoutePlanOvertimeDialog();
                            }
                        });
                    } else if (17 == i11) {
                        dismissRoutePlanOvertimeDialog();
                    }
                }
                break;
            case 6:
                if (18 == i11) {
                    showRoutePlanNoNetNoDataDialog(this.mActivity.get(), (String) obj);
                } else if (19 == i11) {
                    dismissRoutePlanNoNetNoDataDialog();
                }
                break;
            case 7:
                if (8 == i11) {
                    showRoutePlanFirstCalcDialog(this.mActivity.get(), ((InterfaceC4581e.b) obj).f21855a);
                } else if (9 == i11) {
                    dismissRoutePlanNoNetNoDataDialog();
                }
                break;
        }
    }
}
