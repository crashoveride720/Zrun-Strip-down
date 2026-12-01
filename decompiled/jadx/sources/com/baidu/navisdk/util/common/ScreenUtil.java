package com.baidu.navisdk.util.common;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.baidu.navisdk.util.p168i.InterfaceC7346a;
import com.baidu.p055ar.constants.HttpConstants;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class ScreenUtil implements InterfaceC7346a {
    public static final int DEFAULT_HEIGHT = 1920;
    public static final int DEFAULT_WIDTH = 1080;
    public static final int DENSITY_DEFAULT = 160;
    public static final int ROTATION_BOTTOM = 2;
    public static final int ROTATION_INVALID = -1;
    public static final int ROTATION_LEFT = 3;
    public static final int ROTATION_RIGHT = 1;
    public static final int ROTATION_TOP = 0;
    public static final int SCREEN_SIZE_Y_LARGE = 640;
    private static final String TAG = "ScreenUtil";
    private static ScreenUtil mInstance;
    private DisplayMetrics mDM;
    private Display mDefaultDisplay;
    private int mDensityDpi;
    private int mOldLayoutHeight;
    private int mOldLayoutWidth;
    private float mDensity = LlmConfig.TEMPERATURE_MIN;
    private int mWidthPixels = 0;
    private int mHeightPixels = 0;
    private int mAbsoluteWidth = 0;
    private int mAbsoluteHeight = 0;
    private int mStatusBarHeight = 0;
    private int mDPI = 0;
    private boolean isNavibarShown = false;

    private ScreenUtil() {
    }

    public static int getBottomBarHeight(Context context) {
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", HttpConstants.OS_TYPE_VALUE) == 0) {
                return 0;
            }
            return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE));
        } catch (Exception e10) {
            LogUtil.m37974e(TAG, "getBottomBarHeight" + e10.getMessage());
            return 0;
        }
    }

    private Display getDefaultDisplay(Context context) {
        WindowManager windowManager;
        if (this.mDefaultDisplay == null && context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null) {
            this.mDefaultDisplay = windowManager.getDefaultDisplay();
        }
        return this.mDefaultDisplay;
    }

    public static ScreenUtil getInstance() {
        if (mInstance == null) {
            mInstance = new ScreenUtil();
        }
        return mInstance;
    }

    private int getStatusBarHeightForLowApi(Context context) {
        if (!(context instanceof Activity)) {
            return (int) Math.ceil(context.getResources().getDisplayMetrics().density * 25.0f);
        }
        Rect rect = new Rect();
        Window window = ((Activity) context).getWindow();
        if (window != null && window.getDecorView() != null) {
            window.getDecorView().getWindowVisibleDisplayFrame(rect);
        }
        return rect.top;
    }

    public static boolean isLandscape(Configuration configuration) {
        return configuration.orientation == 2;
    }

    public static boolean isTablet(Configuration configuration) {
        return (configuration.screenLayout & 15) >= 3;
    }

    public int dip2px(int i10) {
        return (int) ((this.mDensity * i10) + 0.5f);
    }

    public int getAbsoluteHeight() {
        return this.mAbsoluteHeight;
    }

    public int getAbsoluteWidth() {
        return this.mAbsoluteWidth;
    }

    public int getDPI() {
        return this.mDPI;
    }

    public int getDefaultHeight(Context context) {
        Display defaultDisplay = getDefaultDisplay(context);
        return defaultDisplay != null ? defaultDisplay.getHeight() : DEFAULT_HEIGHT;
    }

    public int getDefaultWidth(Context context) {
        Display defaultDisplay = getDefaultDisplay(context);
        return defaultDisplay != null ? defaultDisplay.getWidth() : DEFAULT_WIDTH;
    }

    public float getDensity() {
        return this.mDensity;
    }

    public int getDensityDpi() {
        return this.mDensityDpi;
    }

    public DisplayMetrics getDisplayMetrics() {
        return this.mDM;
    }

    public int getDisplayRotation(Activity activity) {
        if (activity == null) {
            return 0;
        }
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 3;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 1;
        }
        return 2;
    }

    public int getDp(Context context, int i10) {
        if (context == null || context.getResources() == null) {
            return 0;
        }
        return px2dip(context.getResources().getDimensionPixelSize(i10));
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public int getHeightPixels() {
        return this.mHeightPixels;
    }

    public int getNaviBarHeight() {
        return getAbsoluteHeight() - this.mHeightPixels;
    }

    public int getScreenOrientation(Activity activity) {
        if (activity == null) {
            return -1;
        }
        Resources resources = activity.getResources();
        Configuration configuration = resources == null ? null : resources.getConfiguration();
        if (configuration == null) {
            return -1;
        }
        return configuration.orientation;
    }

    public int getStatusBarHeight(Activity activity) {
        if (this.mStatusBarHeight == 0) {
            if (activity == null) {
                return 0;
            }
            resetStatusBarHeight(activity);
        }
        return this.mStatusBarHeight;
    }

    public int getStatusBarHeightFullScreen(Context context) {
        if (context == null) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        return dimensionPixelSize > 0 ? dimensionPixelSize : dip2px(25);
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public int getWidthPixels() {
        return this.mWidthPixels;
    }

    public void init(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.mDM = displayMetrics;
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        DisplayMetrics displayMetrics2 = this.mDM;
        int iMax = Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
        if (iMin == this.mWidthPixels && iMax == this.mHeightPixels) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "init: ");
        }
        this.mWidthPixels = iMin;
        this.mHeightPixels = iMax;
        DisplayMetrics displayMetrics3 = this.mDM;
        this.mDensity = displayMetrics3.density;
        this.mDensityDpi = displayMetrics3.densityDpi;
        DisplayMetrics displayMetrics4 = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics4);
        this.mAbsoluteWidth = Math.min(displayMetrics4.widthPixels, displayMetrics4.heightPixels);
        int iMax2 = Math.max(displayMetrics4.widthPixels, displayMetrics4.heightPixels);
        this.mAbsoluteHeight = iMax2;
        this.isNavibarShown = iMax2 > this.mHeightPixels;
        int i10 = this.mDM.densityDpi;
        this.mDPI = i10;
        if (i10 == 0) {
            this.mDPI = 160;
        }
    }

    public boolean isNaviBarShown() {
        return this.isNavibarShown;
    }

    public void keepScreenOn(boolean z10, Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (z10) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }

    public int percentHeight(float f10) {
        return (int) (f10 * getHeightPixels());
    }

    public int percentWidth(float f10) {
        return (int) (f10 * getWidthPixels());
    }

    public int px2dip(int i10) {
        return (int) ((i10 / this.mDensity) + 0.5f);
    }

    public void resetStatusBarHeight(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
            if (identifier > 0) {
                this.mStatusBarHeight = activity.getResources().getDimensionPixelSize(identifier);
                return;
            }
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            this.mStatusBarHeight = activity.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e10) {
            Log.e(TAG, "an error occurred when getField status_bar_height ", e10);
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            this.mStatusBarHeight = rect.top;
        }
    }

    public void setNavibarShown(boolean z10) {
        LogUtil.m37974e("setUIViewBound", "setNavibarShown - " + z10);
        this.isNavibarShown = z10;
    }

    public void setScreenOrientation(Activity activity, int i10) {
        if (activity != null) {
            activity.setRequestedOrientation(i10);
        }
    }

    public int dip2px(float f10) {
        return (int) ((this.mDensity * f10) + 0.5f);
    }

    public int px2dip(float f10) {
        return (int) ((f10 / this.mDensity) + 0.5f);
    }

    @Override // com.baidu.navisdk.util.p168i.InterfaceC7346a
    public void init(Activity activity, int i10) {
        init(activity);
    }
}
