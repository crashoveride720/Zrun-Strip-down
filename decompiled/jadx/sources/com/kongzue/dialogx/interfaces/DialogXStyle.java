package com.kongzue.dialogx.interfaces;

import android.content.Context;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DialogXStyle {
    public static final int BUTTON_CANCEL = 2;
    public static final int BUTTON_OK = 1;
    public static final int BUTTON_OTHER = 3;
    public static final int SPACE = 4;
    public static final int SPLIT = 5;
    public static final int styleVer = 5;

    public abstract class BlurBackgroundSetting {
        public BlurBackgroundSetting() {
        }

        public boolean blurBackground() {
            return false;
        }

        public int blurBackgroundRoundRadiusPx() {
            return 0;
        }

        public int blurForwardColorRes(boolean z10) {
            return 0;
        }
    }

    public abstract class BottomDialogRes {
        public BottomDialogRes() {
        }

        public float overrideBottomDialogMaxHeight() {
            return LlmConfig.TEMPERATURE_MIN;
        }

        public int overrideDialogLayout(boolean z10) {
            return 0;
        }

        public int overrideMenuDividerDrawableRes(boolean z10) {
            return 0;
        }

        public int overrideMenuDividerHeight(boolean z10) {
            return 0;
        }

        public int overrideMenuItemLayout(boolean z10, int i10, int i11, boolean z11) {
            return 0;
        }

        public int overrideMenuTextColor(boolean z10) {
            return 0;
        }

        public int overrideMultiSelectionImage(boolean z10, boolean z11) {
            return 0;
        }

        public int overrideSelectionImage(boolean z10, boolean z11) {
            return 0;
        }

        public int overrideSelectionMenuBackgroundColor(boolean z10) {
            return 0;
        }

        public boolean selectionImageTint(boolean z10) {
            return false;
        }

        public boolean touchSlide() {
            return false;
        }
    }

    public abstract class HorizontalButtonRes {
        public HorizontalButtonRes() {
        }

        public int overrideHorizontalCancelButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }

        public int overrideHorizontalOkButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }

        public int overrideHorizontalOtherButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }
    }

    public abstract class PopMenuSettings {
        public PopMenuSettings() {
        }

        public int backgroundMaskColorRes() {
            return 0;
        }

        public BlurBackgroundSetting blurBackgroundSettings() {
            return null;
        }

        public int layout(boolean z10) {
            return 0;
        }

        public int overrideMenuDividerDrawableRes(boolean z10) {
            return 0;
        }

        public int overrideMenuDividerHeight(boolean z10) {
            return 0;
        }

        public int overrideMenuItemBackgroundRes(boolean z10, int i10, int i11, boolean z11) {
            return 0;
        }

        public int overrideMenuItemLayoutRes(boolean z10) {
            return 0;
        }

        public int overrideMenuTextColor(boolean z10) {
            return 0;
        }

        public int overrideSelectionMenuBackgroundColor(boolean z10) {
            return 0;
        }

        public int paddingVertical() {
            return 0;
        }

        public boolean selectionImageTint(boolean z10) {
            return false;
        }
    }

    public static abstract class PopNotificationSettings {

        public enum ALIGN {
            CENTER,
            TOP,
            BOTTOM,
            TOP_INSIDE,
            BOTTOM_INSIDE
        }

        public ALIGN align() {
            return ALIGN.CENTER;
        }

        public BlurBackgroundSetting blurBackgroundSettings() {
            return null;
        }

        public int defaultIconError() {
            return 0;
        }

        public int defaultIconSuccess() {
            return 0;
        }

        public int defaultIconWarning() {
            return 0;
        }

        public int enterAnimResId(boolean z10) {
            return 0;
        }

        public int exitAnimResId(boolean z10) {
            return 0;
        }

        public int layout(boolean z10) {
            return 0;
        }

        public boolean tintIcon() {
            return true;
        }
    }

    public static abstract class PopTipSettings {

        public enum ALIGN {
            CENTER,
            TOP,
            BOTTOM,
            TOP_INSIDE,
            BOTTOM_INSIDE
        }

        public ALIGN align() {
            return ALIGN.CENTER;
        }

        public int defaultIconError() {
            return 0;
        }

        public int defaultIconSuccess() {
            return 0;
        }

        public int defaultIconWarning() {
            return 0;
        }

        public int enterAnimResId(boolean z10) {
            return 0;
        }

        public int exitAnimResId(boolean z10) {
            return 0;
        }

        public int layout(boolean z10) {
            return 0;
        }

        public boolean tintIcon() {
            return true;
        }
    }

    public abstract class VerticalButtonRes {
        public VerticalButtonRes() {
        }

        public int overrideVerticalCancelButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }

        public int overrideVerticalOkButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }

        public int overrideVerticalOtherButtonBackgroundRes(int i10, boolean z10) {
            return 0;
        }
    }

    public abstract class WaitTipRes {
        public WaitTipRes() {
        }

        public boolean blurBackground() {
            return false;
        }

        public int overrideBackgroundColorRes(boolean z10) {
            return 0;
        }

        public int overrideRadiusPx() {
            return 0;
        }

        public int overrideTextColorRes(boolean z10) {
            return 0;
        }

        public int overrideWaitLayout(boolean z10) {
            return 0;
        }

        public ProgressViewInterface overrideWaitView(Context context, boolean z10) {
            return null;
        }
    }

    public int enterAnimResId() {
        return 0;
    }

    public int exitAnimResId() {
        return 0;
    }

    public int[] horizontalButtonOrder() {
        return new int[]{3, 2, 1};
    }

    public int layout(boolean z10) {
        return 0;
    }

    public BlurBackgroundSetting messageDialogBlurSettings() {
        return null;
    }

    public BottomDialogRes overrideBottomDialogRes() {
        return null;
    }

    public HorizontalButtonRes overrideHorizontalButtonRes() {
        return null;
    }

    public VerticalButtonRes overrideVerticalButtonRes() {
        return null;
    }

    public WaitTipRes overrideWaitTipRes() {
        return null;
    }

    public PopMenuSettings popMenuSettings() {
        return null;
    }

    public PopNotificationSettings popNotificationSettings() {
        return null;
    }

    public PopTipSettings popTipSettings() {
        return null;
    }

    public int splitColorRes(boolean z10) {
        return 436207616;
    }

    public int splitWidthPx() {
        return 1;
    }

    public int[] verticalButtonOrder() {
        return new int[]{3, 5, 2, 1};
    }
}
