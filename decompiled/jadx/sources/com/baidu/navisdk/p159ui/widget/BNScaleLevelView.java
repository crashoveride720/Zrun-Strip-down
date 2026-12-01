package com.baidu.navisdk.p159ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;

/* JADX INFO: loaded from: classes3.dex */
public class BNScaleLevelView {
    private static final String TAG = "BNScaleLevelView";
    private BNScaleLevelViewPlugin mBNScaleLevelViewPlugin;
    private View mContentView;
    private Context mContext;
    private boolean visibility;
    private TextView mScaleTitle = null;
    private TextView mScaleIndicator = null;
    private ImageView mScaleLogo = null;
    private View mAppNameIV = null;
    private View mScaleView = null;
    private View mScaleInnerView = null;

    private View inflateView(Context context, int i10, boolean z10) {
        return z10 ? C7080b.m37782a(context, i10, (ViewGroup) null) : JarUtils.inflate(context, i10, null);
    }

    private boolean init(Context context, View view) {
        if (view == null || context == null) {
            return false;
        }
        this.mContentView = view;
        this.mContext = context;
        this.mScaleTitle = (TextView) view.findViewById(C4662R.id.scale_title);
        this.mScaleIndicator = (TextView) view.findViewById(C4662R.id.scale_indicator);
        this.mAppNameIV = view.findViewById(C4662R.id.app_name);
        this.mScaleLogo = (ImageView) view.findViewById(C4662R.id.baidu_map_logo);
        this.mScaleInnerView = view.findViewById(C4662R.id.scale_inner_container);
        this.mScaleView = view.findViewById(C4662R.id.map_scale_level_layout);
        if (this.mAppNameIV == null || !C4820j.m21710e()) {
            return true;
        }
        this.mAppNameIV.setVisibility(8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSwitchMode(int i10) {
        View view = this.mScaleInnerView;
        if (i10 == 1) {
            view.setVisibility(8);
            this.mScaleLogo.setVisibility(0);
        } else {
            view.setVisibility(0);
            this.mScaleLogo.setVisibility(8);
        }
    }

    public View getContentView() {
        return this.mContentView;
    }

    public void hide() {
        this.mScaleView.setVisibility(8);
        this.visibility = false;
    }

    public void initView(Context context, View view) {
        if (init(context, view)) {
            this.mBNScaleLevelViewPlugin = new BNScaleLevelViewPlugin(new BNScaleLevelViewPlugin.SwitchModeCallback() { // from class: com.baidu.navisdk.ui.widget.BNScaleLevelView.1
                @Override // com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.SwitchModeCallback
                public void switchMode(int i10) {
                    BNScaleLevelView.this.onSwitchMode(i10);
                }
            });
        }
    }

    public boolean isShown() {
        View view = this.mContentView;
        return view != null && view.isShown();
    }

    public View onCreateView(Context context) {
        View viewM37782a = C7080b.m37782a(context, C4662R.layout.nsdk_layout_scale_level, (ViewGroup) null);
        initView(context, viewM37782a);
        return viewM37782a;
    }

    @SuppressLint({"NewApi"})
    public void onUpdateStyle(boolean z10) {
        TextView textView = this.mScaleTitle;
        if (textView != null) {
            textView.setTextColor(z10 ? -13223362 : -1052432);
        }
        TextView textView2 = this.mScaleIndicator;
        if (textView2 != null) {
            textView2.setBackgroundDrawable(C7080b.m37802c(C4662R.drawable.nsdk_common_ic_scale_indicator, z10));
        }
    }

    public void release() {
        BNScaleLevelViewPlugin bNScaleLevelViewPlugin = this.mBNScaleLevelViewPlugin;
        if (bNScaleLevelViewPlugin != null) {
            bNScaleLevelViewPlugin.release();
        }
    }

    public void setLogoMargin(int i10, int i11, int i12, int i13) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mScaleLogo.getLayoutParams();
        layoutParams.leftMargin = i10;
        layoutParams.rightMargin = i11;
        layoutParams.topMargin = i12;
        layoutParams.bottomMargin = i13;
        this.mScaleLogo.setLayoutParams(layoutParams);
    }

    public void show() {
        this.mScaleView.setVisibility(0);
        this.visibility = true;
    }

    public boolean updateScaleView() {
        int i10;
        String str;
        int screenWidth = BNMapController.getInstance().getScreenWidth();
        if (screenWidth <= 0) {
            LogUtil.m37974e(TAG, "updateScaleView,scrWidth-0=" + screenWidth);
            screenWidth = ScreenUtil.getInstance().getWidthPixels();
        }
        if (screenWidth <= 0) {
            LogUtil.m37974e(TAG, "updateScaleView,scrWidth-1=" + screenWidth);
            return false;
        }
        int zoomLevel = BNMapController.getInstance().getZoomLevel();
        double zoomUnitsInMeter = BNMapController.getInstance().getZoomUnitsInMeter();
        int iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
        LogUtil.m37974e(TAG, "updateScaleView,dis=" + iM40014n + " level=" + zoomLevel + " scrWidht=" + screenWidth + " u=" + zoomUnitsInMeter);
        double dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        while (true) {
            i10 = (int) dCeil;
            if (i10 <= screenWidth / 2 || zoomLevel < 4 || zoomLevel > 21) {
                break;
            }
            zoomLevel++;
            iM40014n = ViewOnKeyListenerC7547l.m40014n(zoomLevel);
            dCeil = Math.ceil(((double) iM40014n) / zoomUnitsInMeter);
        }
        if (iM40014n >= 1000) {
            str = (iM40014n / 1000) + JarUtils.getResources().getString(C4662R.string.nsdk_string_mapcontrol_panel_kilometer);
        } else {
            str = iM40014n + JarUtils.getResources().getString(C4662R.string.nsdk_string_mapcontrol_panel_meter);
        }
        updateScaleView(str, i10);
        return true;
    }

    public void updateScaleViewMode(int i10) {
        this.mBNScaleLevelViewPlugin.switchScaleViewMode(i10);
    }

    public View onCreateView(Context context, boolean z10) {
        View viewInflateView = inflateView(context, C4662R.layout.nsdk_layout_scale_level, z10);
        initView(context, viewInflateView);
        return viewInflateView;
    }

    public void initView(Context context, View view, long j10) {
        if (init(context, view)) {
            this.mBNScaleLevelViewPlugin = new BNScaleLevelViewPlugin(new BNScaleLevelViewPlugin.SwitchModeCallback() { // from class: com.baidu.navisdk.ui.widget.BNScaleLevelView.2
                @Override // com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.SwitchModeCallback
                public void switchMode(int i10) {
                    BNScaleLevelView.this.onSwitchMode(i10);
                }
            }, j10);
        }
    }

    public void updateScaleView(String str, int i10) {
        this.mScaleTitle.setText(str);
        this.mScaleIndicator.setWidth(i10);
    }
}
