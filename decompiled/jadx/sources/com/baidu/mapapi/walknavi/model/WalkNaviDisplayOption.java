package com.baidu.mapapi.walknavi.model;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import com.baidu.mapapi.walknavi.adapter.InterfaceC3920a;

/* JADX INFO: loaded from: classes2.dex */
public class WalkNaviDisplayOption implements InterfaceC3920a {

    /* JADX INFO: renamed from: a */
    private Bitmap f19845a = null;

    /* JADX INFO: renamed from: b */
    private Bitmap f19846b = null;

    /* JADX INFO: renamed from: c */
    private Bitmap f19847c = null;

    /* JADX INFO: renamed from: d */
    private Bitmap f19848d = null;

    /* JADX INFO: renamed from: e */
    private boolean f19849e = true;

    /* JADX INFO: renamed from: f */
    private boolean f19850f = false;

    /* JADX INFO: renamed from: g */
    private boolean f19851g = false;

    /* JADX INFO: renamed from: h */
    private int f19852h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f19853i = false;

    /* JADX INFO: renamed from: j */
    private int f19854j = 0;

    /* JADX INFO: renamed from: k */
    private boolean f19855k = false;

    /* JADX INFO: renamed from: l */
    private int f19856l = 0;

    /* JADX INFO: renamed from: m */
    private Typeface f19857m = null;

    /* JADX INFO: renamed from: n */
    private boolean f19858n = true;

    /* JADX INFO: renamed from: o */
    private boolean f19859o = true;

    /* JADX INFO: renamed from: p */
    private boolean f19860p = true;

    /* JADX INFO: renamed from: q */
    private boolean f19861q = true;

    /* JADX INFO: renamed from: r */
    private boolean f19862r = true;

    /* JADX INFO: renamed from: s */
    private boolean f19863s = true;

    /* JADX INFO: renamed from: t */
    private boolean f19864t = true;

    /* JADX INFO: renamed from: u */
    private boolean f19865u = true;

    /* JADX INFO: renamed from: v */
    private boolean f19866v = true;

    /* JADX INFO: renamed from: w */
    private View f19867w = null;

    /* JADX INFO: renamed from: x */
    private int f19868x = 0;

    public int getBottomSettingLayout() {
        return this.f19856l;
    }

    public int getBottomViewHeight() {
        return this.f19868x;
    }

    public int getCalorieLayout() {
        return this.f19854j;
    }

    public boolean getCalorieLayoutEnable() {
        return this.f19859o;
    }

    public View getCustomBottomView() {
        return this.f19867w;
    }

    public Bitmap getImageArCloseIcon() {
        return this.f19847c;
    }

    public Bitmap getImageNPC() {
        return this.f19848d;
    }

    public Bitmap getImageToAR() {
        return this.f19845a;
    }

    public Bitmap getImageToNormal() {
        return this.f19846b;
    }

    public boolean getIsCustomWNaviCalorieLayout() {
        return this.f19853i;
    }

    public boolean getIsCustomWNaviGuideLayout() {
        return this.f19851g;
    }

    public boolean getIsCustomWNaviRgBarLayout() {
        return this.f19855k;
    }

    public boolean getIsShowBottomGuideLayout() {
        return this.f19862r;
    }

    public boolean getIsShowBottomSmallMapUI() {
        return this.f19863s;
    }

    public boolean getIsShowTopGuideLayout() {
        return this.f19861q;
    }

    public boolean getShowDialogEnable() {
        return this.f19865u;
    }

    public boolean getShowExitDialogEnable() {
        return this.f19866v;
    }

    public boolean getShowImageToAR() {
        return this.f19858n;
    }

    public boolean getShowImageToLocation() {
        return this.f19860p;
    }

    public int getTopGuideLayout() {
        return this.f19852h;
    }

    public Typeface getWNaviTextTypeface() {
        return this.f19857m;
    }

    public boolean isAutoChaneNaviMode() {
        return this.f19864t;
    }

    public boolean isIsRunInFragment() {
        return this.f19850f;
    }

    public boolean isShowDialogWithExitNavi() {
        return this.f19849e;
    }

    public WalkNaviDisplayOption setArNaviResources(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        this.f19847c = bitmap;
        this.f19848d = bitmap2;
        this.f19846b = bitmap3;
        return this;
    }

    public WalkNaviDisplayOption setAutoChangeNaviMode(boolean z10) {
        this.f19864t = z10;
        return this;
    }

    public WalkNaviDisplayOption setBottomSettingLayout(int i10) {
        this.f19855k = true;
        this.f19856l = i10;
        return this;
    }

    public WalkNaviDisplayOption setCalorieLayout(int i10) {
        this.f19853i = true;
        this.f19854j = i10;
        return this;
    }

    public WalkNaviDisplayOption setCustomBottomViewHeight(int i10) {
        if (i10 > 70) {
            this.f19868x = 70;
            return this;
        }
        this.f19868x = i10;
        return this;
    }

    public WalkNaviDisplayOption setTopGuideLayout(int i10) {
        this.f19851g = true;
        this.f19852h = i10;
        return this;
    }

    public WalkNaviDisplayOption showBottomSmallMapUI(boolean z10) {
        this.f19863s = z10;
        return this;
    }

    public WalkNaviDisplayOption imageToAr(Bitmap bitmap) {
        this.f19845a = bitmap;
        return this;
    }

    public WalkNaviDisplayOption imageToNormal(Bitmap bitmap) {
        this.f19846b = bitmap;
        return this;
    }

    public WalkNaviDisplayOption runInFragment(boolean z10) {
        this.f19850f = z10;
        return this;
    }

    public WalkNaviDisplayOption setCustomBottomView(View view) {
        this.f19867w = view;
        return this;
    }

    public WalkNaviDisplayOption setNaviTextTypeface(Typeface typeface) {
        this.f19857m = typeface;
        return this;
    }

    public WalkNaviDisplayOption showBottomGuideLayout(boolean z10) {
        this.f19862r = z10;
        return this;
    }

    public WalkNaviDisplayOption showCalorieLayoutEnable(boolean z10) {
        this.f19859o = z10;
        return this;
    }

    public WalkNaviDisplayOption showDialogEnable(boolean z10) {
        this.f19865u = z10;
        return this;
    }

    public WalkNaviDisplayOption showDialogWithExitNavi(boolean z10) {
        this.f19849e = z10;
        return this;
    }

    public WalkNaviDisplayOption showExitDialogEnable(boolean z10) {
        this.f19866v = z10;
        return this;
    }

    public WalkNaviDisplayOption showImageToAr(boolean z10) {
        this.f19858n = z10;
        return this;
    }

    public WalkNaviDisplayOption showLocationImage(boolean z10) {
        this.f19860p = z10;
        return this;
    }

    public WalkNaviDisplayOption showTopGuideLayout(boolean z10) {
        this.f19861q = z10;
        return this;
    }
}
