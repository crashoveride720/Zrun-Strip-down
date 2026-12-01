package com.baidu.navisdk.p159ui.routeguide.model;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class RGLaneInfoModel {
    public static final int CURRENT_MAX_LINE = 14;
    public static final int DEFAULT_ERROR_ID = 99;
    public static final int ENLARGE_TYPE = 100;
    public static final int LANE_SOURCE = 2;
    public static final int MAX_LINE_NUMBER = 16;
    public static final int NORMAL_LANE = 101;
    public static final String TAG = "com.baidu.navisdk.ui.routeguide.model.RGLaneInfoModel";
    public static RGLaneInfoModel mInstance = new RGLaneInfoModel();
    public int mAceUpdate;
    public int needDisplay;
    public RGLineItem[] mLaneLineList = new RGLineItem[16];
    public int mLineNumber = 0;
    public int mStartDist = 0;
    public int mRemainDist = 0;
    public int mID = 0;

    /* JADX INFO: renamed from: mX */
    public double f33507mX = 0.0d;

    /* JADX INFO: renamed from: mY */
    public double f33508mY = 0.0d;
    public int mDriveHabbit = 0;
    public boolean isLaneShow = false;
    private final HashMap<String, Integer> mImageMap = new HashMap<>();
    private final HashMap<String, String> mImageNameMap = new HashMap<>();
    public boolean isShow = false;
    public ArrayList<Integer> mImageIdList = new ArrayList<>();
    private final C6947r mRGLaneInfoRightHandHelper = new C6947r();

    private int getImageID(String str) {
        if (this.mDriveHabbit == 1) {
            str = this.mRGLaneInfoRightHandHelper.m36763a(str);
        }
        HashMap<String, Integer> map = this.mImageMap;
        int iIntValue = (map == null || !map.containsKey(str)) ? 99 : this.mImageMap.get(str).intValue();
        LogUtil.m37974e(TAG, "getImageID id is " + iIntValue);
        return iIntValue;
    }

    private String getImageName(String str) {
        if (this.mDriveHabbit == 1) {
            str = this.mRGLaneInfoRightHandHelper.m36763a(str);
        }
        HashMap<String, String> map = this.mImageNameMap;
        String str2 = (map == null || !map.containsKey(str)) ? null : this.mImageNameMap.get(str);
        LogUtil.m37974e(TAG, "getImageID id is " + str2);
        return str2;
    }

    public static RGLaneInfoModel getModel(boolean z10) {
        if (z10 || mInstance == null) {
            mInstance = new RGLaneInfoModel();
        }
        return mInstance;
    }

    private void initImageNameMap() {
        this.mImageNameMap.put("011000000", "nsdk_ic_lane_turn_left_90");
        this.mImageNameMap.put("010000000", "nsdk_ic_lane_turn_left_90_gray");
        this.mImageNameMap.put("000110000", "nsdk_ic_lane_turn_right_90");
        this.mImageNameMap.put("000100000", "nsdk_ic_lane_turn_right_90_gray");
        this.mImageNameMap.put("000001100", "nsdk_ic_lane_straight");
        this.mImageNameMap.put("000001000", "nsdk_ic_lane_straight_gray");
        this.mImageNameMap.put("000000011", "nsdk_ic_lane_turn_around_left");
        this.mImageNameMap.put("000000010", "nsdk_ic_lane_turn_around_left_gray");
        this.mImageNameMap.put("010001000", "nsdk_ic_lane_2cross_left_straight_gray");
        this.mImageNameMap.put("011001000", "nsdk_ic_lane_2cross_turn_left");
        this.mImageNameMap.put("010001100", "nsdk_ic_lane_2cross_left_straight");
        this.mImageNameMap.put("000101000", "nsdk_ic_lane_2cross_right_straight_gray");
        this.mImageNameMap.put("000111000", "nsdk_ic_lane_2cross_turn_right");
        this.mImageNameMap.put("000101100", "nsdk_ic_lane_2cross_right_straight");
        this.mImageNameMap.put("010101000", "nsdk_ic_lane_3cross_gray");
        this.mImageNameMap.put("011101000", "nsdk_ic_lane_3cross_turn_left");
        this.mImageNameMap.put("010111000", "nsdk_ic_lane_3cross_turn_right");
        this.mImageNameMap.put("010101100", "nsdk_ic_lane_3cross_straight");
        this.mImageNameMap.put("010000010", "nsdk_ic_lane_around_and_left_gray");
        this.mImageNameMap.put("011000010", "nsdk_ic_lane_left_and_around");
        this.mImageNameMap.put("010000011", "nsdk_ic_lane_around_and_left");
        this.mImageNameMap.put("010100000", "nsdk_ic_lane_left_and_right_gray");
        this.mImageNameMap.put("011100000", "nsdk_ic_lane_left_and_right");
        this.mImageNameMap.put("010110000", "nsdk_ic_lane_right_and_left");
        this.mImageNameMap.put("000100010", "nsdk_ic_lane_around_and_right_gray");
        this.mImageNameMap.put("000110010", "nsdk_ic_lane_right_and_around");
        this.mImageNameMap.put("000100011", "nsdk_ic_lane_around_and_right");
        this.mImageNameMap.put("000001010", "nsdk_ic_lane_around_and_straight_gray");
        this.mImageNameMap.put("000001110", "nsdk_ic_lane_straight_and_around");
        this.mImageNameMap.put("000001011", "nsdk_ic_lane_around_and_straight");
        this.mImageNameMap.put("010100010", "nsdk_ic_lane_around_left_right_gray");
        this.mImageNameMap.put("011100010", "nsdk_ic_lane_left_around_right");
        this.mImageNameMap.put("010110010", "nsdk_ic_lane_right_around_left");
        this.mImageNameMap.put("010100011", "nsdk_ic_lane_around_left_right");
        this.mImageNameMap.put("010001010", "nsdk_ic_lane_around_left_straight_gray");
        this.mImageNameMap.put("011001010", "nsdk_ic_lane_left_around_straight");
        this.mImageNameMap.put("010001110", "nsdk_ic_lane_straight_left_around");
        this.mImageNameMap.put("010001011", "nsdk_ic_lane_around_left_straight");
        this.mImageNameMap.put("000101010", "nsdk_ic_lane_around_right_straight_gray");
        this.mImageNameMap.put("000111010", "nsdk_ic_lane_right_around_straight");
        this.mImageNameMap.put("000101110", "nsdk_ic_lane_straight_right_around");
        this.mImageNameMap.put("000101011", "nsdk_ic_lane_around_right_straight");
        this.mImageNameMap.put("010101010", "nsdk_ic_lane_around_left_right_straight_gray");
        this.mImageNameMap.put("011101010", "nsdk_ic_lane_left_around_right_straight");
        this.mImageNameMap.put("010111010", "nsdk_ic_lane_right_around_left_straight");
        this.mImageNameMap.put("010101110", "nsdk_ic_lane_straight_around_left_right");
        this.mImageNameMap.put("010101011", "nsdk_ic_lane_around_left_right_straight");
        this.mImageNameMap.put("111000000", "nsdk_ic_lane_bus_left");
        this.mImageNameMap.put("100110000", "nsdk_ic_lane_bus_right");
        this.mImageNameMap.put("100001100", "nsdk_ic_lane_bus_front");
        this.mImageNameMap.put("100000011", "nsdk_ic_lane_bus_back");
        this.mImageNameMap.put("210001000", "nsdk_ic_lane_bus_left_straight_gray");
        this.mImageNameMap.put("200101000", "nsdk_ic_lane_bus_right_straight_gray");
        this.mImageNameMap.put("210101000", "nsdk_ic_lane_bus_3cross_gray");
        this.mImageNameMap.put("210000010", "nsdk_ic_lane_bus_around_and_left_gray");
        this.mImageNameMap.put("200100010", "nsdk_ic_lane_bus_around_and_right_gray");
        this.mImageNameMap.put("200001010", "nsdk_ic_lane_bus_around_and_straight_gray");
        this.mImageNameMap.put("210100010", "nsdk_ic_lane_bus_around_left_right_gray");
        this.mImageNameMap.put("210001010", "nsdk_ic_lane_bus_around_left_straight_gray");
        this.mImageNameMap.put("200101010", "nsdk_ic_lane_bus_around_right_straight_gray");
        this.mImageNameMap.put("210100000", "nsdk_ic_lane_bus_left_and_right_gray");
        this.mImageNameMap.put("200001000", "nsdk_ic_lane_bus_straight_gray");
        this.mImageNameMap.put("200000010", "nsdk_ic_lane_bus_turn_around_left_gray");
        this.mImageNameMap.put("210000000", "nsdk_ic_lane_bus_turn_left_90_gray");
        this.mImageNameMap.put("200100000", "nsdk_ic_lane_bus_turn_right_90_gray");
    }

    private int parseSpecialLaneLine(RGLineItem rGLineItem) {
        boolean z10;
        boolean z11;
        if (rGLineItem == null) {
            LogUtil.m37974e(TAG, "parseSpecialLaneLine->item = null,return -1!");
            return -1;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "parseSpecialLaneLine->RGLineItem:" + rGLineItem.toString());
        }
        if (rGLineItem.isORNLane) {
            return C4662R.drawable.nsdk_ic_lane_winter_olympic_text;
        }
        if (rGLineItem.isBusLaneTextBright) {
            return C4662R.drawable.nsdk_ic_lane_bus_text;
        }
        if (rGLineItem.isVariableBright) {
            if (this.mAceUpdate == 0) {
                return C4662R.drawable.nsdk_ic_lane_variable_bright;
            }
            if (rGLineItem.isLeftBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_left_bright;
            }
            if (rGLineItem.isRightBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_right_bright;
            }
            if (rGLineItem.isFrontBright) {
                return C4662R.drawable.nsdk_ic_lane_changable_front_bright;
            }
            return rGLineItem.isBackBright ? C4662R.drawable.nsdk_ic_lane_changable_back_bright : C4662R.drawable.nsdk_ic_lane_variable_bright;
        }
        if (rGLineItem.isVariable) {
            if (this.mAceUpdate == 0) {
                return C4662R.drawable.nsdk_ic_lane_variable;
            }
            boolean z12 = rGLineItem.isLeft;
            if ((z12 && rGLineItem.isRight) || ((z12 && rGLineItem.isFront) || ((z12 && rGLineItem.isBack) || (((z10 = rGLineItem.isRight) && rGLineItem.isBack) || ((z10 && rGLineItem.isFront) || ((z11 = rGLineItem.isFront) && rGLineItem.isBack)))))) {
                return C4662R.drawable.nsdk_ic_lane_variable;
            }
            if (z12) {
                return C4662R.drawable.nsdk_ic_lane_changable_left;
            }
            if (z10) {
                return C4662R.drawable.nsdk_ic_lane_changable_right;
            }
            if (z11) {
                return C4662R.drawable.nsdk_ic_lane_changable_front;
            }
            return rGLineItem.isBack ? C4662R.drawable.nsdk_ic_lane_changable_back : C4662R.drawable.nsdk_ic_lane_variable;
        }
        if (rGLineItem.isHov) {
            return C4662R.drawable.nsdk_ic_lane_hov;
        }
        if (rGLineItem.isHovBright) {
            return C4662R.drawable.nsdk_ic_lane_hov_bright;
        }
        if (rGLineItem.isTidalTextBright) {
            return C4662R.drawable.nsdk_ic_lane_tidal_text_bright;
        }
        if (rGLineItem.isTidalText) {
            return C4662R.drawable.nsdk_ic_lane_tidal_text;
        }
        if (rGLineItem.isTidalAvailableBright) {
            return C4662R.drawable.nsdk_ic_lane_tidal_available_bright;
        }
        if (rGLineItem.isTidalAvailable) {
            return C4662R.drawable.nsdk_ic_lane_tidal_available;
        }
        if (rGLineItem.isTidalFrontBright) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_ic_lane_tidal_left_bright;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_ic_lane_tidal_right_bright;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_ic_lane_tidal_front_bright;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_ic_lane_tidal_back_bright;
            }
        } else if (rGLineItem.isTidalFront) {
            if (rGLineItem.isLeft) {
                return C4662R.drawable.nsdk_ic_lane_tidal_left;
            }
            if (rGLineItem.isRight) {
                return C4662R.drawable.nsdk_ic_lane_tidal_right;
            }
            if (rGLineItem.isFront) {
                return C4662R.drawable.nsdk_ic_lane_tidal_front;
            }
            if (rGLineItem.isBack) {
                return C4662R.drawable.nsdk_ic_lane_tidal_back;
            }
        }
        return -1;
    }

    private String parseSpecialLaneLineToString(RGLineItem rGLineItem) {
        if (rGLineItem == null) {
            LogUtil.m37974e(TAG, "parseSpecialLaneLine->item = null,return -1!");
            return null;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "parseSpecialLaneLine->RGLineItem:" + rGLineItem.toString());
        }
        if (rGLineItem.isORNLane) {
            return "nsdk_ic_lane_winter_olympic_text";
        }
        if (rGLineItem.isBusLaneTextBright) {
            return "nsdk_ic_lane_bus_text";
        }
        if (rGLineItem.isVariableBright) {
            return "nsdk_ic_lane_variable_bright";
        }
        if (rGLineItem.isVariable) {
            return "nsdk_ic_lane_variable";
        }
        if (rGLineItem.isHov) {
            return "nsdk_ic_lane_hov";
        }
        if (rGLineItem.isHovBright) {
            return "nsdk_ic_lane_hov_bright";
        }
        if (rGLineItem.isTidalTextBright) {
            return "nsdk_ic_lane_tidal_text_bright";
        }
        if (rGLineItem.isTidalText) {
            return "nsdk_ic_lane_tidal_text";
        }
        if (rGLineItem.isTidalAvailableBright) {
            return "nsdk_ic_lane_tidal_available_bright";
        }
        if (rGLineItem.isTidalAvailable) {
            return "nsdk_ic_lane_tidal_available";
        }
        if (rGLineItem.isTidalFrontBright) {
            if (rGLineItem.isLeft) {
                return "nsdk_ic_lane_tidal_left_bright";
            }
            if (rGLineItem.isRight) {
                return "nsdk_ic_lane_tidal_right_bright";
            }
            if (rGLineItem.isFront) {
                return "nsdk_ic_lane_tidal_front_bright";
            }
            if (rGLineItem.isBack) {
                return "nsdk_ic_lane_tidal_back_bright";
            }
        } else if (rGLineItem.isTidalFront) {
            if (rGLineItem.isLeft) {
                return "nsdk_ic_lane_tidal_left";
            }
            if (rGLineItem.isRight) {
                return "nsdk_ic_lane_tidal_right";
            }
            if (rGLineItem.isFront) {
                return "nsdk_ic_lane_tidal_front";
            }
            if (rGLineItem.isBack) {
                return "nsdk_ic_lane_tidal_back";
            }
        }
        return null;
    }

    public void cloneData(RGLineItem[] rGLineItemArr) {
        if (rGLineItemArr == null || rGLineItemArr.length <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int length = rGLineItemArr.length;
            RGLineItem[] rGLineItemArr2 = this.mLaneLineList;
            if (i10 >= length) {
                LogUtil.m37974e(TAG, "cloneData size = " + rGLineItemArr2.length);
                return;
            }
            rGLineItemArr2[i10] = rGLineItemArr[i10];
            LogUtil.m37974e(TAG, "cloneData is " + this.mLaneLineList[i10].toString());
            i10++;
        }
    }

    public int getDriveHabbit() {
        RGLaneInfoModel rGLaneInfoModel = mInstance;
        if (rGLaneInfoModel != null) {
            return rGLaneInfoModel.mDriveHabbit;
        }
        return 0;
    }

    public int getImageIDFromItem(RGLineItem rGLineItem) {
        int specialLaneLine = parseSpecialLaneLine(rGLineItem);
        return specialLaneLine > -1 ? specialLaneLine : getImageID(parseItem(rGLineItem));
    }

    public String getImageNameFromItem(RGLineItem rGLineItem) {
        String specialLaneLineToString = parseSpecialLaneLineToString(rGLineItem);
        return specialLaneLineToString != null ? specialLaneLineToString : getImageName(parseItem(rGLineItem));
    }

    public void initMap() {
        if (this.mImageMap.size() > 0) {
            return;
        }
        this.mImageMap.put("011000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_left_90));
        this.mImageMap.put("010000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_left_90_gray));
        this.mImageMap.put("000110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_right_90));
        this.mImageMap.put("000100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_right_90_gray));
        this.mImageMap.put("000001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight));
        this.mImageMap.put("000001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_gray));
        this.mImageMap.put("000000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_around_left));
        this.mImageMap.put("000000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_turn_around_left_gray));
        this.mImageMap.put("010001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight_gray));
        this.mImageMap.put("011001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_turn_left));
        this.mImageMap.put("010001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight));
        this.mImageMap.put("011001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_left_straight_bright));
        this.mImageMap.put("000101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight_gray));
        this.mImageMap.put("000111000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_turn_right));
        this.mImageMap.put("000101100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight));
        this.mImageMap.put("000111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_2cross_right_straight_bright));
        this.mImageMap.put("010101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_gray));
        this.mImageMap.put("011101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_turn_left));
        this.mImageMap.put("010111000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_turn_right));
        this.mImageMap.put("010101100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_straight));
        this.mImageMap.put("011111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_3cross_bright));
        this.mImageMap.put("010000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left_gray));
        this.mImageMap.put("011000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_around));
        this.mImageMap.put("010000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left));
        this.mImageMap.put("011000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_left_bright));
        this.mImageMap.put("010100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right_gray));
        this.mImageMap.put("011100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right));
        this.mImageMap.put("010110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_and_left));
        this.mImageMap.put("011110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_and_right_bright));
        this.mImageMap.put("000100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right_gray));
        this.mImageMap.put("000110010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_and_around));
        this.mImageMap.put("000100011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right));
        this.mImageMap.put("000110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_right_bright));
        this.mImageMap.put("000001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight_gray));
        this.mImageMap.put("000001110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_and_around));
        this.mImageMap.put("000001011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight));
        this.mImageMap.put("000001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_and_straight_bright));
        this.mImageMap.put("010100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_gray));
        this.mImageMap.put("011100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_right));
        this.mImageMap.put("010110010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_left));
        this.mImageMap.put("010100011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right));
        this.mImageMap.put("011110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_bright));
        this.mImageMap.put("010001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight_gray));
        this.mImageMap.put("011001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_straight));
        this.mImageMap.put("010001110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_left_around));
        this.mImageMap.put("010001011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight));
        this.mImageMap.put("011001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_straight_bright));
        this.mImageMap.put("000101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight_gray));
        this.mImageMap.put("000111010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_straight));
        this.mImageMap.put("000101110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_right_around));
        this.mImageMap.put("000101011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight));
        this.mImageMap.put("000111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_right_straight_bright));
        this.mImageMap.put("010101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight_gray));
        this.mImageMap.put("011101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_left_around_right_straight));
        this.mImageMap.put("010111010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_right_around_left_straight));
        this.mImageMap.put("010101110", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_straight_around_left_right));
        this.mImageMap.put("010101011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight));
        this.mImageMap.put("011111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_around_left_right_straight_bright));
        this.mImageMap.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_straight_gray));
        this.mImageMap.put("100001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_front));
        this.mImageMap.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_around_left_gray));
        this.mImageMap.put("100000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_back));
        this.mImageMap.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_left_90_gray));
        this.mImageMap.put("111000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left));
        this.mImageMap.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_right_90_gray));
        this.mImageMap.put("100110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_right));
        this.mImageMap.put("210001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_straight_gray));
        this.mImageMap.put("111001100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_2cross_left_straight_bright));
        this.mImageMap.put("200101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_right_straight_gray));
        this.mImageMap.put("100111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_2cross_right_straight_bright));
        this.mImageMap.put("210101000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_3cross_gray));
        this.mImageMap.put("111111100", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_3cross_bright));
        this.mImageMap.put("210000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_left_gray));
        this.mImageMap.put("111000011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_left_bright));
        this.mImageMap.put("200100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_right_gray));
        this.mImageMap.put("100110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_right_bright));
        this.mImageMap.put("200001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_straight_gray));
        this.mImageMap.put("100001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_and_straight_bright));
        this.mImageMap.put("210100010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_right_gray));
        this.mImageMap.put("111110011", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_right_bright));
        this.mImageMap.put("210001010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_straight_gray));
        this.mImageMap.put("111001111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_left_straight_bright));
        this.mImageMap.put("200101010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_right_straight_gray));
        this.mImageMap.put("100111111", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_around_right_straight_bright));
        this.mImageMap.put("210100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_and_right_gray));
        this.mImageMap.put("200001000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_straight_gray));
        this.mImageMap.put("200000010", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_around_left_gray));
        this.mImageMap.put("210000000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_left_90_gray));
        this.mImageMap.put("200100000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_turn_right_90_gray));
        this.mImageMap.put("111110000", Integer.valueOf(C4662R.drawable.nsdk_ic_lane_bus_left_and_right_bright));
        initImageNameMap();
    }

    public boolean isNeedDisplay(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "isNeedDisplay: " + i10);
        }
        return (this.needDisplay & i10) == i10;
    }

    public boolean isShowLaneLineView() {
        return this.isShow && this.isLaneShow;
    }

    public String parseItem(RGLineItem rGLineItem) {
        int i10;
        if (rGLineItem == null) {
            return "0";
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = rGLineItem.isBusLaneBright;
        if (z10 && rGLineItem.isBusLine) {
            i10 = 1;
        } else {
            i10 = (!rGLineItem.isBusLine || z10) ? 0 : 2;
        }
        stringBuffer.append(i10);
        stringBuffer.append(rGLineItem.isLeft ? 1 : 0);
        stringBuffer.append(rGLineItem.isLeftBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isRight ? 1 : 0);
        stringBuffer.append(rGLineItem.isRightBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isFront ? 1 : 0);
        stringBuffer.append(rGLineItem.isFrontBright ? 1 : 0);
        stringBuffer.append(rGLineItem.isBack ? 1 : 0);
        stringBuffer.append(rGLineItem.isBackBright ? 1 : 0);
        LogUtil.m37974e(TAG, "parseItemToLong long is " + stringBuffer.toString());
        return stringBuffer.toString();
    }

    public String toString() {
        return String.format("[%d,%d,%d,%b,%d]", Integer.valueOf(this.mLineNumber), Integer.valueOf(this.mStartDist), Integer.valueOf(this.mID), Boolean.valueOf(this.isLaneShow), Integer.valueOf(this.needDisplay));
    }
}
