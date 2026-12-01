package p372hg;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.google.android.play.core.hsdp.R$color;
import com.google.android.play.core.hsdp.R$dimen;
import com.google.android.play.core.hsdp.R$drawable;
import com.google.android.play.core.hsdp.R$id;
import com.google.android.play.core.hsdp.R$layout;
import com.google.android.play.core.hsdp.service.HsdpLoadingPanelContainer;
import com.zijun.voicelib.llm.LlmConfig;
import p355h.C14083a;
import p402j1.C14715a;
import p470m1.C15846a;

/* JADX INFO: renamed from: hg.t */
/* JADX INFO: loaded from: classes4.dex */
public final class C14354t {

    /* JADX INFO: renamed from: a */
    public final Activity f79024a;

    /* JADX INFO: renamed from: b */
    public final WindowManager f79025b;

    /* JADX INFO: renamed from: c */
    public View f79026c = null;

    public C14354t(Activity activity) {
        this.f79024a = activity;
        this.f79025b = (WindowManager) activity.getSystemService("window");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m75120a(C14354t c14354t, View view) {
        Log.i("HsdpLoadingPanel", "hideLoading");
        try {
            if (view.getParent() != null) {
                c14354t.f79025b.removeView(view);
            }
        } catch (RuntimeException e10) {
            Log.e("HsdpLoadingPanel", "Error removing view from WindowManager", e10);
        }
        c14354t.f79026c = null;
    }

    /* JADX INFO: renamed from: b */
    public final void m75121b() {
        Log.i("HsdpLoadingPanel", "try to hideLoading");
        final View view = this.f79026c;
        if (view == null) {
            return;
        }
        this.f79024a.runOnUiThread(new Runnable() { // from class: hg.q
            @Override // java.lang.Runnable
            public final void run() {
                C14354t.m75120a(this.f79019a, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:90:0x008e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: c */
    public final void m75122c() throws PackageManager.NameNotFoundException {
        Resources resourcesForApplication;
        Drawable drawable;
        boolean z10;
        Log.i("HsdpLoadingPanel", "try to showLoading");
        if (this.f79026c != null) {
            return;
        }
        Log.i("HsdpLoadingPanel", "showLoading");
        Activity activity = this.f79024a;
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.sdk_loading_panel, (ViewGroup) null);
        if (viewInflate == null) {
            Log.e("HsdpLoadingPanel", "Failed to inflate loading panel layout.");
            return;
        }
        this.f79026c = viewInflate;
        ((HsdpLoadingPanelContainer) viewInflate).setOnConfigurationChangedListener(new Runnable() { // from class: hg.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f79021a.m75123d();
            }
        });
        View viewFindViewById = viewInflate.findViewById(R$id.hsdp_service_prism_with_loading_indicator);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        try {
            resourcesForApplication = activity.getPackageManager().getResourcesForApplication("com.android.vending");
        } catch (Exception e10) {
            Log.e("HsdpLoadingPanel", "Error getting resources for com.android.vending", e10);
            resourcesForApplication = null;
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.play_prism);
        if (imageView != null) {
            if (resourcesForApplication != null) {
                try {
                    int identifier = resourcesForApplication.getIdentifier("product_logo_play_prism_color_24", "drawable", "com.android.vending");
                    if (identifier != 0) {
                        imageView.setImageDrawable(resourcesForApplication.getDrawable(identifier, this.f79024a.getTheme()));
                        Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon as drawable from com.android.vending.");
                    } else {
                        try {
                            imageView.setImageResource(R$drawable.logo_play_prism_24dp);
                            Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
                        } catch (RuntimeException e11) {
                            Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from local resources.", e11);
                            Log.e("HsdpLoadingPanel", "Failed to load Play Prism icon.");
                            this.f79026c = null;
                            return;
                        }
                    }
                } catch (RuntimeException e12) {
                    Log.e("HsdpLoadingPanel", "Error loading Play Prism icon from com.android.vending.", e12);
                }
            } else {
                imageView.setImageResource(R$drawable.logo_play_prism_24dp);
                Log.i("HsdpLoadingPanel", "Successfully loaded Play Prism icon from local resources.");
            }
        }
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(R$id.sdk_dismiss_button);
        if (imageButton != null) {
            Activity activity2 = this.f79024a;
            int iM76421b = C14715a.m76421b(activity2, m75124e() ? R$color.dismiss_icon_grey_500 : R$color.dismiss_icon_grey_700);
            if (resourcesForApplication != null) {
                try {
                    int identifier2 = resourcesForApplication.getIdentifier(m75124e() ? "grey_500" : "grey_700", "color", "com.android.vending");
                    if (identifier2 != 0) {
                        iM76421b = resourcesForApplication.getColor(identifier2, activity2.getTheme());
                    } else {
                        Log.w("HsdpLoadingPanel", "Could not load grey_500/grey_700 color from com.android.vending, falling back to local resources.");
                    }
                    int identifier3 = resourcesForApplication.getIdentifier("gs_close_rond100_vd_theme_24", "drawable", "com.android.vending");
                    if (identifier3 != 0) {
                        drawable = resourcesForApplication.getDrawable(identifier3, activity2.getTheme());
                        z10 = true;
                    } else {
                        Log.w("HsdpLoadingPanel", "Drawable resource 'gs_close_rond100_vd_theme_24' not found in com.android.vending");
                        z10 = false;
                        drawable = null;
                    }
                } catch (RuntimeException e13) {
                    Log.e("HsdpLoadingPanel", "Error loading dismiss icon from com.android.vending.", e13);
                }
            } else {
                z10 = false;
                drawable = null;
            }
            if (drawable == null) {
                drawable = C14083a.m74069b(this.f79024a, R.drawable.ic_menu_close_clear_cancel);
                z10 = false;
            }
            if (drawable == null) {
                Log.e("HsdpLoadingPanel", "Failed to load dismiss button.");
                this.f79026c = null;
                return;
            } else {
                Drawable drawableM81062r = C15846a.m81062r(drawable);
                C15846a.m81058n(drawableM81062r, iM76421b);
                imageButton.setImageDrawable(drawableM81062r);
                imageButton.setOnClickListener(new ViewOnClickListenerC14352s(this));
                Log.i("HsdpLoadingPanel", "Successfully loaded and tinted dismiss icon from ".concat(true != z10 ? "local resources." : "com.android.vending."));
            }
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.content_frame);
        if (frameLayout == null) {
            Log.e("HsdpLoadingPanel", "content_frame not found in the layout.");
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            Activity activity3 = this.f79024a;
            gradientDrawable.setCornerRadii(new float[]{C14320c.m75092a(activity3, 28), C14320c.m75092a(activity3, 28), C14320c.m75092a(activity3, 28), C14320c.m75092a(activity3, 28), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
            gradientDrawable.setColor(C14715a.m76421b(activity3, m75124e() ? R$color.background_dark : R$color.background_light));
            frameLayout.setBackground(gradientDrawable);
            frameLayout.setClipToOutline(true);
        }
        View viewFindViewById2 = viewInflate.findViewById(R$id.placeholder_loading);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
        try {
            Activity activity4 = this.f79024a;
            int iM75093b = C14320c.m75093b(activity4);
            int dimensionPixelSize = activity4.getResources().getDimensionPixelSize(R$dimen.sdk_hsdp_loading_ui_height);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2, 40, -3);
            layoutParams.height = Math.min(activity4.getResources().getDimensionPixelSize(R$dimen.sdk_hsdp_loading_ui_height), (int) (C14320c.m75093b(activity4) * 0.6f));
            if (activity4.getResources().getConfiguration().screenWidthDp > 640) {
                layoutParams.width = C14320c.m75092a(activity4, ScreenUtil.SCREEN_SIZE_Y_LARGE);
            }
            layoutParams.gravity = 81;
            Log.i("HsdpLoadingPanel", "screenHeight: " + iM75093b + ", loadingUiHeight: " + dimensionPixelSize + ", wmParams.y: " + layoutParams.y);
            this.f79025b.addView(viewInflate, layoutParams);
            Log.i("HsdpLoadingPanel", "Successfully added view to WindowManager. loadingView size: " + viewInflate.getWidth() + "x" + viewInflate.getHeight());
            FrameLayout frameLayout2 = (FrameLayout) viewInflate.findViewById(R$id.content_frame);
            if (frameLayout2 != null) {
                Log.i("HsdpLoadingPanel", "contentFrame size: " + frameLayout2.getWidth() + "x" + frameLayout2.getHeight());
            }
        } catch (RuntimeException e14) {
            Log.e("HsdpLoadingPanel", "Error adding view to WindowManager", e14);
            this.f79026c = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m75123d() {
        View view = this.f79026c;
        if (view == null) {
            return;
        }
        if (this.f79024a.isInPictureInPictureMode()) {
            m75121b();
            return;
        }
        try {
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
            if (layoutParams != null) {
                Activity activity = this.f79024a;
                layoutParams.height = Math.min(activity.getResources().getDimensionPixelSize(R$dimen.sdk_hsdp_loading_ui_height), (int) (C14320c.m75093b(activity) * 0.6f));
                if (activity.getResources().getConfiguration().screenWidthDp > 640) {
                    layoutParams.width = C14320c.m75092a(activity, ScreenUtil.SCREEN_SIZE_Y_LARGE);
                } else {
                    layoutParams.width = -1;
                }
                this.f79025b.updateViewLayout(view, layoutParams);
                Log.i("HsdpLoadingPanel", "updateLoadingView: updated window size.");
            }
        } catch (RuntimeException e10) {
            Log.e("HsdpLoadingPanel", "updateLoadingView: error updating window size.", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m75124e() {
        return (this.f79024a.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
