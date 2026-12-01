package com.baidu.navisdk.p159ui.routeguide.model;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public class RGLineItem {
    public boolean bRecommend;
    public boolean bVailable;
    public boolean isAdd;
    public boolean isBack;
    public boolean isBackBright;
    public boolean isBusLaneBright;
    public boolean isBusLaneTextBright;
    public boolean isBusLine;
    public boolean isFront;
    public boolean isFrontBright;
    public boolean isHov;
    public boolean isHovBright;
    public boolean isLeft;
    public boolean isLeftBright;
    public boolean isORNLane;
    public boolean isRight;
    public boolean isRightBright;
    public boolean isSub;
    public boolean isTidalAvailable;
    public boolean isTidalAvailableBright;
    public boolean isTidalFront;
    public boolean isTidalFrontBright;
    public boolean isTidalText;
    public boolean isTidalTextBright;
    public boolean isVariable;
    public boolean isVariableBright;
    public int mAceUpdate;
    public int mDriveHabit;

    public RGLineItem(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31) {
        this.isAdd = z10;
        this.isSub = z11;
        this.isBusLine = z12;
        this.isFront = z13;
        this.isFrontBright = z14;
        this.isLeft = z15;
        this.isLeftBright = z16;
        this.isRight = z17;
        this.isRightBright = z18;
        this.isBack = z19;
        this.isBackBright = z20;
        this.isBusLaneTextBright = z21;
        this.isVariable = z22;
        this.isVariableBright = z23;
        this.isHov = z24;
        this.isHovBright = z25;
        this.isTidalText = z26;
        this.isTidalTextBright = z27;
        this.isTidalFront = z28;
        this.isTidalFrontBright = z29;
        this.isTidalAvailable = z30;
        this.isTidalAvailableBright = z31;
    }

    public Drawable getDrawable(Context context) {
        if (context == null) {
            return null;
        }
        int iM36735a = C6945p.f33752a.m36735a(this, this.mAceUpdate, this.mDriveHabit, false);
        return iM36735a == 99 ? new ColorDrawable(5149694) : context.getResources().getDrawable(iM36735a);
    }

    public String getResName() {
        return C6945p.f33752a.m36737a(this, this.mDriveHabit);
    }

    public String toString() {
        return String.format("[isORNLane=%b, isBusLine=%b, isFront=%b, isFrontBright=%b, isLeft=%b, isLeftBright=%b, isRight=%b,isRightBright=%b,isBack=%b,isBackBright=%b,isBusLaneBright=%b,isVariable=%b,isVariableBright=%b,isHov=%b,isHovBright=%b,isTidalText=%b,isTidalTextBright=%b,isTidalFront=%b,isTidalFrontBright=%b,isTidalAvailable=%b,isTidalAvailableBright=%b,bRecommend=%b,isBusLaneTextBright=%b]", Boolean.valueOf(this.isORNLane), Boolean.valueOf(this.isBusLine), Boolean.valueOf(this.isFront), Boolean.valueOf(this.isFrontBright), Boolean.valueOf(this.isLeft), Boolean.valueOf(this.isLeftBright), Boolean.valueOf(this.isRight), Boolean.valueOf(this.isRightBright), Boolean.valueOf(this.isBack), Boolean.valueOf(this.isBackBright), Boolean.valueOf(this.isBusLaneBright), Boolean.valueOf(this.isVariable), Boolean.valueOf(this.isVariableBright), Boolean.valueOf(this.isHov), Boolean.valueOf(this.isHovBright), Boolean.valueOf(this.isTidalText), Boolean.valueOf(this.isTidalTextBright), Boolean.valueOf(this.isTidalFront), Boolean.valueOf(this.isTidalFrontBright), Boolean.valueOf(this.isTidalAvailable), Boolean.valueOf(this.isTidalAvailableBright), Boolean.valueOf(this.bRecommend), Boolean.valueOf(this.isBusLaneTextBright));
    }

    public RGLineItem() {
    }
}
