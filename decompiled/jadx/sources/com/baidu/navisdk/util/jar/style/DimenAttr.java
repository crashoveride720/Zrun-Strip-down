package com.baidu.navisdk.util.jar.style;

import android.content.res.Resources;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes3.dex */
public final class DimenAttr {
    public static final String DIMEN_GONE_MARGIN_BOTTOM = "layout_goneMarginBottom";
    public static final String DIMEN_GONE_MARGIN_END = "layout_goneMarginEnd";
    public static final String DIMEN_GONE_MARGIN_LEFT = "layout_goneMarginLeft";
    public static final String DIMEN_GONE_MARGIN_RIGHT = "layout_goneMarginRight";
    public static final String DIMEN_GONE_MARGIN_START = "layout_goneMarginStart";
    public static final String DIMEN_GONE_MARGIN_TOP = "layout_goneMarginTop";
    public static final String DIMEN_HEIGHT = "layout_height";
    public static final String DIMEN_MARGIN_BOTTOM = "layout_marginBottom";
    public static final String DIMEN_MARGIN_END = "layout_marginEnd";
    public static final String DIMEN_MARGIN_HORIZON = "layout_marginHorizon";
    public static final String DIMEN_MARGIN_LEFT = "layout_marginLeft";
    public static final String DIMEN_MARGIN_RIGHT = "layout_marginRight";
    public static final String DIMEN_MARGIN_START = "layout_marginStart";
    public static final String DIMEN_MARGIN_TOP = "layout_marginTop";
    public static final String DIMEN_MARGIN_VERTICAL = "layout_marginVertical";
    public static final String DIMEN_MIN_HEIGHT = "minHeight";
    public static final String DIMEN_MIN_WIDTH = "minWidth";
    public static final String DIMEN_PADDING_BOTTOM = "paddingBottom";
    public static final String DIMEN_PADDING_END = "paddingEnd";
    public static final String DIMEN_PADDING_HORIZON = "paddingHorizon";
    public static final String DIMEN_PADDING_LEFT = "paddingLeft";
    public static final String DIMEN_PADDING_RIGHT = "paddingRight";
    public static final String DIMEN_PADDING_START = "paddingStart";
    public static final String DIMEN_PADDING_TOP = "paddingTop";
    public static final String DIMEN_PADDING_VERTICAL = "paddingVertical";
    public static final String DIMEN_TEXT_SIZE = "textSize";
    public static final String DIMEN_WIDTH = "layout_width";
    private String mAttrName;
    private String mAttrValue;
    private String mEntryName;
    private String mEntryType;
    private int mId;
    private float mSize;
    private int mValueType;
    public static final Companion Companion = new Companion(null);
    public static final String DIMEN_TYPE_DP = "dip";
    public static final String DIMEN_TYPE_PX = "px";
    public static final String DIMEN_TYPE_SP = "sp";
    private static final String[] typeArr = {DIMEN_TYPE_DP, DIMEN_TYPE_PX, DIMEN_TYPE_SP};

    public DimenAttr(int i10, String str, String str2) {
        this.mId = i10;
        this.mAttrName = str;
        setMAttrValue(str2);
    }

    private final void setDimenType(String str, String str2) {
        int iM93919m0;
        if (!C19606c0.m93814G(str, str2, false, 2, null) || (iM93919m0 = C19614g0.m93919m0(str, str2, 0, false, 6, null)) <= 0) {
            return;
        }
        try {
            this.mSize = Float.parseFloat(str.substring(0, iM93919m0));
            this.mValueType = typeConvert(str2);
        } catch (Exception unused) {
        }
    }

    private final int typeConvert(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == 3592) {
            str.equals(DIMEN_TYPE_PX);
            return 0;
        }
        if (iHashCode != 3677) {
            return (iHashCode == 99467 && str.equals(DIMEN_TYPE_DP)) ? 1 : 0;
        }
        return !str.equals(DIMEN_TYPE_SP) ? 0 : 2;
    }

    public final String getMAttrName() {
        return this.mAttrName;
    }

    public final String getMAttrValue() {
        return this.mAttrValue;
    }

    public final String getMEntryName() {
        return this.mEntryName;
    }

    public final String getMEntryType() {
        return this.mEntryType;
    }

    public final int getMId() {
        return this.mId;
    }

    public final float getMSize() {
        return this.mSize;
    }

    public final int getMValueType() {
        return this.mValueType;
    }

    public final void setMAttrName(String str) {
        this.mAttrName = str;
    }

    public final void setMAttrValue(String str) {
        if (str != null) {
            for (String str2 : typeArr) {
                setDimenType(str, str2);
            }
        }
        this.mAttrValue = str;
    }

    public final void setMEntryName(String str) {
        this.mEntryName = str;
    }

    public final void setMEntryType(String str) {
        this.mEntryType = str;
    }

    public final void setMId(int i10) {
        this.mId = i10;
    }

    public final void setMSize(float f10) {
        this.mSize = f10;
    }

    public final void setMValueType(int i10) {
        this.mValueType = i10;
    }

    public String toString() {
        return "DimenAttr(mAttrName=" + this.mAttrName + ", mAttrValue=" + this.mAttrValue + ", mId=" + this.mId + ", mValueType=" + this.mValueType + ", mSize=" + this.mSize + ", mEntryName=" + this.mEntryName + ", mEntryType=" + this.mEntryType + ')';
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public static /* synthetic */ DimenAttr createDimenAttr$default(Companion companion, String str, String str2, Resources resources, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                resources = null;
            }
            return companion.createDimenAttr(str, str2, resources);
        }

        public final DimenAttr createDimenAttr(String str, String str2, Resources resources) {
            str.getClass();
            DimenAttr dimenAttr = null;
            if (str2 != null && str2.length() > 0) {
                if (!C19606c0.m93828U(str2, "0", false, 2, null) && !C15526s.m79938b(str2, "-1") && !C15526s.m79938b(str2, "-2")) {
                    int i10 = C19606c0.m93828U(str2, "@", false, 2, null) ? Integer.parseInt(str2.substring(1)) : 0;
                    dimenAttr = new DimenAttr(i10, str, str2);
                    if (i10 > 0 && resources != null) {
                        String resourceEntryName = resources.getResourceEntryName(i10);
                        String resourceTypeName = resources.getResourceTypeName(i10);
                        dimenAttr.setMEntryName(resourceEntryName);
                        dimenAttr.setMEntryType(resourceTypeName);
                    }
                }
            }
            return dimenAttr;
        }

        private Companion() {
        }
    }

    public DimenAttr() {
    }
}
