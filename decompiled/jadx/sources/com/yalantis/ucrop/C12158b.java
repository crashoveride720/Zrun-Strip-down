package com.yalantis.ucrop;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.model.CutInfo;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.yalantis.ucrop.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12158b {

    /* JADX INFO: renamed from: a */
    public Intent f69273a = new Intent();

    /* JADX INFO: renamed from: b */
    public Bundle f69274b;

    /* JADX INFO: renamed from: com.yalantis.ucrop.b$a */
    public static class a {
        public static final String EXTRA_ALLOWED_GESTURES = "com.yalantis.ucrop.AllowedGestures";
        public static final String EXTRA_ASPECT_RATIO_OPTIONS = "com.yalantis.ucrop.AspectRatioOptions";
        public static final String EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT = "com.yalantis.ucrop.AspectRatioSelectedByDefault";
        public static final String EXTRA_CAMERA = "com.yalantis.ucrop.isCamera";
        public static final String EXTRA_CIRCLE_DIMMED_LAYER = "com.yalantis.ucrop.CircleDimmedLayer";
        public static final String EXTRA_CIRCLE_STROKE_WIDTH_LAYER = "com.yalantis.ucrop.CircleStrokeWidth";
        public static final String EXTRA_COMPRESSION_FORMAT_NAME = "com.yalantis.ucrop.CompressionFormatName";
        public static final String EXTRA_COMPRESSION_QUALITY = "com.yalantis.ucrop.CompressionQuality";
        public static final String EXTRA_CROP_FRAME_COLOR = "com.yalantis.ucrop.CropFrameColor";
        public static final String EXTRA_CROP_FRAME_STROKE_WIDTH = "com.yalantis.ucrop.CropFrameStrokeWidth";
        public static final String EXTRA_CROP_GRID_COLOR = "com.yalantis.ucrop.CropGridColor";
        public static final String EXTRA_CROP_GRID_COLUMN_COUNT = "com.yalantis.ucrop.CropGridColumnCount";
        public static final String EXTRA_CROP_GRID_ROW_COUNT = "com.yalantis.ucrop.CropGridRowCount";
        public static final String EXTRA_CROP_GRID_STROKE_WIDTH = "com.yalantis.ucrop.CropGridStrokeWidth";
        public static final String EXTRA_CUT_CROP = "com.yalantis.ucrop.cuts";
        public static final String EXTRA_DIMMED_LAYER_BORDER_COLOR = "com.yalantis.ucrop.DimmedLayerBorderColor";
        public static final String EXTRA_DIMMED_LAYER_COLOR = "com.yalantis.ucrop.DimmedLayerColor";
        public static final String EXTRA_DRAG_CROP_FRAME = "com.yalantis.ucrop.DragCropFrame";
        public static final String EXTRA_FREE_STYLE_CROP = "com.yalantis.ucrop.FreeStyleCrop";
        public static final String EXTRA_HIDE_BOTTOM_CONTROLS = "com.yalantis.ucrop.HideBottomControls";
        public static final String EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";
        public static final String EXTRA_MAX_BITMAP_SIZE = "com.yalantis.ucrop.MaxBitmapSize";
        public static final String EXTRA_MAX_SCALE_MULTIPLIER = "com.yalantis.ucrop.MaxScaleMultiplier";
        public static final String EXTRA_MULTIPLE_RECYCLERANIMATION = ".isMultipleAnimation";
        public static final String EXTRA_NAV_BAR_COLOR = "com.yalantis.ucrop.navBarColor";
        public static final String EXTRA_OUTPUT_URI_LIST = "com.yalantis.ucrop.OutputUriList";
        public static final String EXTRA_RENAME_CROP_FILENAME = "com.yalantis.ucrop.RenameCropFileName";
        public static final String EXTRA_ROTATE = "com.yalantis.ucrop.rotate";
        public static final String EXTRA_SCALE = "com.yalantis.ucrop.scale";
        public static final String EXTRA_SHOW_CROP_FRAME = "com.yalantis.ucrop.ShowCropFrame";
        public static final String EXTRA_SHOW_CROP_GRID = "com.yalantis.ucrop.ShowCropGrid";
        public static final String EXTRA_SKIP_MULTIPLE_CROP = "com.yalantis.ucrop.skip_multiple_crop";
        public static final String EXTRA_STATUS_BAR_COLOR = "com.yalantis.ucrop.StatusBarColor";
        public static final String EXTRA_TOOL_BAR_COLOR = "com.yalantis.ucrop.ToolbarColor";
        public static final String EXTRA_UCROP_COLOR_CONTROLS_WIDGET_ACTIVE = "com.yalantis.ucrop.UcropColorControlsWidgetActive";
        public static final String EXTRA_UCROP_COLOR_WIDGET_ACTIVE = "com.yalantis.ucrop.UcropColorWidgetActive";
        public static final String EXTRA_UCROP_LOGO_COLOR = "com.yalantis.ucrop.UcropLogoColor";
        public static final String EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR = "com.yalantis.ucrop.UcropRootViewBackgroundColor";
        public static final String EXTRA_UCROP_TITLE_TEXT_TOOLBAR = "com.yalantis.ucrop.UcropToolbarTitleText";
        public static final String EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE = "com.yalantis.ucrop.UcropToolbarCancelDrawable";
        public static final String EXTRA_UCROP_WIDGET_COLOR_TOOLBAR = "com.yalantis.ucrop.UcropToolbarWidgetColor";
        public static final String EXTRA_UCROP_WIDGET_CROP_DRAWABLE = "com.yalantis.ucrop.UcropToolbarCropDrawable";
        public static final String EXTRA_UCROP_WIDGET_CROP_OPEN_WHITE_STATUSBAR = "com.yalantis.ucrop.openWhiteStatusBar";
        public static final String EXTRA_WINDOW_EXIT_ANIMATION = "com.yalantis.ucrop.WindowAnimation";
        public static final String EXTRA_WITH_VIDEO_IMAGE = "com.yalantis.ucrop.isWithVideoImage";
        private final Bundle mOptionBundle = new Bundle();

        public Bundle getOptionBundle() {
            return this.mOptionBundle;
        }

        public void isCamera(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_CAMERA, z10);
        }

        public void isMultipleRecyclerAnimation(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_MULTIPLE_RECYCLERANIMATION, z10);
        }

        public void isMultipleSkipCrop(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_SKIP_MULTIPLE_CROP, z10);
        }

        public void isOpenWhiteStatusBar(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_UCROP_WIDGET_CROP_OPEN_WHITE_STATUSBAR, z10);
        }

        public void isWithVideoImage(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_WITH_VIDEO_IMAGE, z10);
        }

        public void setActiveControlsWidgetColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_COLOR_CONTROLS_WIDGET_ACTIVE, i10);
        }

        public void setActiveWidgetColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_COLOR_WIDGET_ACTIVE, i10);
        }

        public void setAllowedGestures(int i10, int i11, int i12) {
            this.mOptionBundle.putIntArray(EXTRA_ALLOWED_GESTURES, new int[]{i10, i11, i12});
        }

        public void setAspectRatioOptions(int i10, AspectRatio... aspectRatioArr) {
            if (i10 > aspectRatioArr.length) {
                C16412h0.m82600a(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i10), Integer.valueOf(aspectRatioArr.length)));
            } else {
                this.mOptionBundle.putInt(EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, i10);
                this.mOptionBundle.putParcelableArrayList(EXTRA_ASPECT_RATIO_OPTIONS, new ArrayList<>(Arrays.asList(aspectRatioArr)));
            }
        }

        public void setCircleDimmedLayer(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_CIRCLE_DIMMED_LAYER, z10);
        }

        public void setCircleStrokeWidth(int i10) {
            if (i10 > 0) {
                this.mOptionBundle.putInt(EXTRA_CIRCLE_STROKE_WIDTH_LAYER, i10);
            }
        }

        public void setCompressionFormat(Bitmap.CompressFormat compressFormat) {
            this.mOptionBundle.putString(EXTRA_COMPRESSION_FORMAT_NAME, compressFormat.name());
        }

        public void setCompressionQuality(int i10) {
            this.mOptionBundle.putInt(EXTRA_COMPRESSION_QUALITY, i10);
        }

        public void setCropExitAnimation(int i10) {
            this.mOptionBundle.putInt(EXTRA_WINDOW_EXIT_ANIMATION, i10);
        }

        public void setCropFrameColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_FRAME_COLOR, i10);
        }

        public void setCropFrameStrokeWidth(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_FRAME_STROKE_WIDTH, i10);
        }

        public void setCropGridColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_COLOR, i10);
        }

        public void setCropGridColumnCount(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_COLUMN_COUNT, i10);
        }

        public void setCropGridRowCount(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_ROW_COUNT, i10);
        }

        public void setCropGridStrokeWidth(int i10) {
            this.mOptionBundle.putInt(EXTRA_CROP_GRID_STROKE_WIDTH, i10);
        }

        public void setCutListData(ArrayList<CutInfo> arrayList) {
            this.mOptionBundle.putParcelableArrayList(EXTRA_CUT_CROP, arrayList);
        }

        public void setDimmedLayerBorderColor(int i10) {
            if (i10 != 0) {
                this.mOptionBundle.putInt(EXTRA_DIMMED_LAYER_BORDER_COLOR, i10);
            }
        }

        public void setDimmedLayerColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_DIMMED_LAYER_COLOR, i10);
        }

        public void setDragFrameEnabled(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_DRAG_CROP_FRAME, z10);
        }

        public void setFreeStyleCropEnabled(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_FREE_STYLE_CROP, z10);
        }

        public void setHideBottomControls(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_HIDE_BOTTOM_CONTROLS, z10);
        }

        public void setImageToCropBoundsAnimDuration(int i10) {
            this.mOptionBundle.putInt(EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, i10);
        }

        public void setLogoColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_LOGO_COLOR, i10);
        }

        public void setMaxBitmapSize(int i10) {
            this.mOptionBundle.putInt(EXTRA_MAX_BITMAP_SIZE, i10);
        }

        public void setMaxScaleMultiplier(float f10) {
            this.mOptionBundle.putFloat(EXTRA_MAX_SCALE_MULTIPLIER, f10);
        }

        public void setNavBarColor(int i10) {
            if (i10 != 0) {
                this.mOptionBundle.putInt(EXTRA_NAV_BAR_COLOR, i10);
            }
        }

        public void setRenameCropFileName(String str) {
            this.mOptionBundle.putString(EXTRA_RENAME_CROP_FILENAME, str);
        }

        public void setRootViewBackgroundColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR, i10);
        }

        public void setRotateEnabled(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_ROTATE, z10);
        }

        public void setScaleEnabled(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_SCALE, z10);
        }

        public void setShowCropFrame(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_SHOW_CROP_FRAME, z10);
        }

        public void setShowCropGrid(boolean z10) {
            this.mOptionBundle.putBoolean(EXTRA_SHOW_CROP_GRID, z10);
        }

        public void setStatusBarColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_STATUS_BAR_COLOR, i10);
        }

        public void setToolbarCancelDrawable(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE, i10);
        }

        public void setToolbarColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_TOOL_BAR_COLOR, i10);
        }

        public void setToolbarCropDrawable(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_CROP_DRAWABLE, i10);
        }

        public void setToolbarTitle(String str) {
            this.mOptionBundle.putString(EXTRA_UCROP_TITLE_TEXT_TOOLBAR, str);
        }

        public void setToolbarWidgetColor(int i10) {
            this.mOptionBundle.putInt(EXTRA_UCROP_WIDGET_COLOR_TOOLBAR, i10);
        }

        public void useSourceImageAspectRatio() {
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioX", LlmConfig.TEMPERATURE_MIN);
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioY", LlmConfig.TEMPERATURE_MIN);
        }

        public void withAspectRatio(float f10, float f11) {
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioX", f10);
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioY", f11);
        }

        public void withMaxResultSize(int i10, int i11) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.MaxSizeX", i10);
            this.mOptionBundle.putInt("com.yalantis.ucrop.MaxSizeY", i11);
        }
    }

    public C12158b(Uri uri, Uri uri2) {
        Bundle bundle = new Bundle();
        this.f69274b = bundle;
        bundle.putParcelable("com.yalantis.ucrop.InputUri", uri);
        this.f69274b.putParcelable("com.yalantis.ucrop.OutputUri", uri2);
    }

    /* JADX INFO: renamed from: c */
    public static List<CutInfo> m66680c(Intent intent) {
        return intent.getParcelableArrayListExtra(a.EXTRA_OUTPUT_URI_LIST);
    }

    /* JADX INFO: renamed from: d */
    public static Uri m66681d(Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    /* JADX INFO: renamed from: e */
    public static C12158b m66682e(Uri uri, Uri uri2) {
        return new C12158b(uri, uri2);
    }

    /* JADX INFO: renamed from: a */
    public Intent m66683a(Context context) {
        this.f69273a.setClass(context, UCropActivity.class);
        this.f69273a.putExtras(this.f69274b);
        return this.f69273a;
    }

    /* JADX INFO: renamed from: b */
    public Intent m66684b(Context context) {
        this.f69273a.setClass(context, PictureMultiCuttingActivity.class);
        this.f69273a.putExtras(this.f69274b);
        return this.f69273a;
    }

    /* JADX INFO: renamed from: f */
    public void m66685f(Activity activity, int i10) {
        activity.startActivityForResult(m66683a(activity), i10);
    }

    /* JADX INFO: renamed from: g */
    public void m66686g(Activity activity, int i10, int i11) {
        activity.startActivityForResult(m66683a(activity), i10);
        activity.overridePendingTransition(i11, R$anim.ucrop_anim_fade_in);
    }

    /* JADX INFO: renamed from: h */
    public void m66687h(Activity activity, int i10) {
        if (i10 != 0) {
            m66686g(activity, 69, i10);
        } else {
            m66685f(activity, 69);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m66688i(Activity activity, int i10) {
        if (i10 != 0) {
            m66690k(activity, 609, i10);
        } else {
            m66689j(activity, 609);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m66689j(Activity activity, int i10) {
        activity.startActivityForResult(m66684b(activity), i10);
    }

    /* JADX INFO: renamed from: k */
    public void m66690k(Activity activity, int i10, int i11) {
        activity.startActivityForResult(m66684b(activity), i10);
        activity.overridePendingTransition(i11, R$anim.ucrop_anim_fade_in);
    }

    /* JADX INFO: renamed from: l */
    public C12158b m66691l(a aVar) {
        this.f69274b.putAll(aVar.getOptionBundle());
        return this;
    }
}
