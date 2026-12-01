package com.baidu.mapapi.bikenavi.model;

import android.graphics.Typeface;
import android.view.View;
import com.baidu.mapapi.bikenavi.adapter.InterfaceC3763a;

/* JADX INFO: loaded from: classes2.dex */
public class BikeNaviDisplayOption implements InterfaceC3763a {
    private int mTopGuideLayout = 0;
    private boolean useCustomTopGuideLayout = false;
    private int mSpeedLayout = 0;
    private boolean useCustomSpeedLayout = false;
    private int mBottomSettingLayout = 0;
    private boolean useCustomBottomSetting = false;
    private Typeface mBikeNaviTypeface = null;
    private boolean mShowImageToLocation = true;
    private boolean mShowTopLayout = true;
    private boolean mShowSpeedLayout = true;
    private boolean mShowBottomGuideLayout = true;
    private boolean mShowDialogEnable = true;
    private boolean mShowExitDialogEnable = true;
    private boolean mIsShowDialogWithExitNavi = true;
    private View mCustomBottomView = null;
    private int mBottomViewHeight = 0;
    private boolean mIsRunInFragment = false;

    public Typeface getBikeNaviTypeface() {
        return this.mBikeNaviTypeface;
    }

    public int getBottomSettingLayout() {
        return this.mBottomSettingLayout;
    }

    public int getBottomViewHeight() {
        return this.mBottomViewHeight;
    }

    public View getCustomBottomView() {
        return this.mCustomBottomView;
    }

    public boolean getIsShowBottomGuideLayout() {
        return this.mShowBottomGuideLayout;
    }

    public boolean getShowDialogEnable() {
        return this.mShowDialogEnable;
    }

    public boolean getShowDialogWithExitNavi() {
        return this.mIsShowDialogWithExitNavi;
    }

    public boolean getShowExitDialogEnable() {
        return this.mShowExitDialogEnable;
    }

    public boolean getShowImageToLocation() {
        return this.mShowImageToLocation;
    }

    public boolean getShowSpeedLayout() {
        return this.mShowSpeedLayout;
    }

    public boolean getShowTopLayout() {
        return this.mShowTopLayout;
    }

    public int getSpeedLayout() {
        return this.mSpeedLayout;
    }

    public int getTopGuideLayout() {
        return this.mTopGuideLayout;
    }

    public boolean isIsRunInFragment() {
        return this.mIsRunInFragment;
    }

    public boolean isUseCustomBottomSetting() {
        return this.useCustomBottomSetting;
    }

    public boolean isUseCustomSpeedLayout() {
        return this.useCustomSpeedLayout;
    }

    public boolean isUseCustomTopGuideLayout() {
        return this.useCustomTopGuideLayout;
    }

    public BikeNaviDisplayOption setBottomSettingLayout(int i10) {
        this.mBottomSettingLayout = i10;
        this.useCustomBottomSetting = true;
        return this;
    }

    public BikeNaviDisplayOption setCustomBottomViewHeight(int i10) {
        if (i10 > 70) {
            this.mBottomViewHeight = 70;
            return this;
        }
        this.mBottomViewHeight = i10;
        return this;
    }

    public BikeNaviDisplayOption setSpeedLayout(int i10) {
        this.mSpeedLayout = i10;
        this.useCustomSpeedLayout = true;
        return this;
    }

    public BikeNaviDisplayOption setTopGuideLayout(int i10) {
        this.mTopGuideLayout = i10;
        this.useCustomTopGuideLayout = true;
        return this;
    }

    public String toString() {
        return "BikeNaviDisplayOption{mTopGuideLayout=" + this.mTopGuideLayout + ", useCustomTopGuideLayout=" + this.useCustomTopGuideLayout + ", mSpeedLayout=" + this.mSpeedLayout + ", useCustomSpeedLayout=" + this.useCustomSpeedLayout + ", mBottomSettingLayout=" + this.mBottomSettingLayout + ", useCustomBottomSetting=" + this.useCustomBottomSetting + ", mBikeNaviTypeface=" + this.mBikeNaviTypeface + ", mShowImageToLocation=" + this.mShowImageToLocation + ", mShowTopLayout=" + this.mShowTopLayout + ", mShowSpeedLayout=" + this.mShowSpeedLayout + ", mShowBottomGuideLayout=" + this.mShowBottomGuideLayout + ", mShowDialogEnable=" + this.mShowDialogEnable + ", mShowExitDialogEnable=" + this.mShowDialogEnable + '}';
    }

    public BikeNaviDisplayOption runInFragment(boolean z10) {
        this.mIsRunInFragment = z10;
        return this;
    }

    public BikeNaviDisplayOption setCustomBottomView(View view) {
        this.mCustomBottomView = view;
        return this;
    }

    public BikeNaviDisplayOption setNaviTextTypeface(Typeface typeface) {
        this.mBikeNaviTypeface = typeface;
        return this;
    }

    public BikeNaviDisplayOption showBottomGuideLayout(boolean z10) {
        this.mShowBottomGuideLayout = z10;
        return this;
    }

    public BikeNaviDisplayOption showDialogEnable(boolean z10) {
        this.mShowDialogEnable = z10;
        return this;
    }

    public BikeNaviDisplayOption showDialogWithExitNavi(boolean z10) {
        this.mIsShowDialogWithExitNavi = z10;
        return this;
    }

    public BikeNaviDisplayOption showExitDialogEnable(boolean z10) {
        this.mShowExitDialogEnable = z10;
        return this;
    }

    public BikeNaviDisplayOption showLocationImage(boolean z10) {
        this.mShowImageToLocation = z10;
        return this;
    }

    public BikeNaviDisplayOption showSpeedLayout(boolean z10) {
        this.mShowSpeedLayout = z10;
        return this;
    }

    public BikeNaviDisplayOption showTopGuideLayout(boolean z10) {
        this.mShowTopLayout = z10;
        return this;
    }
}
