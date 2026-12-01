package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10409t;
import java.util.Locale;
import p579qf.C17664d;
import p731xf.C20156c;
import p731xf.C20157d;

/* JADX INFO: loaded from: classes4.dex */
public final class BadgeState {

    /* JADX INFO: renamed from: a */
    public final State f62317a;

    /* JADX INFO: renamed from: b */
    public final State f62318b;

    /* JADX INFO: renamed from: c */
    public final float f62319c;

    /* JADX INFO: renamed from: d */
    public final float f62320d;

    /* JADX INFO: renamed from: e */
    public final float f62321e;

    /* JADX INFO: renamed from: f */
    public final float f62322f;

    /* JADX INFO: renamed from: g */
    public final float f62323g;

    /* JADX INFO: renamed from: h */
    public final float f62324h;

    /* JADX INFO: renamed from: i */
    public final int f62325i;

    /* JADX INFO: renamed from: j */
    public final int f62326j;

    /* JADX INFO: renamed from: k */
    public int f62327k;

    public BadgeState(Context context, int i10, int i11, int i12, State state) {
        State state2 = new State();
        this.f62318b = state2;
        state = state == null ? new State() : state;
        if (i10 != 0) {
            state.badgeResId = i10;
        }
        TypedArray typedArrayM59628a = m59628a(context, state.badgeResId, i11, i12);
        Resources resources = context.getResources();
        this.f62319c = typedArrayM59628a.getDimensionPixelSize(R$styleable.Badge_badgeRadius, -1);
        this.f62325i = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_horizontal_edge_offset);
        this.f62326j = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f62320d = typedArrayM59628a.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, -1);
        this.f62321e = typedArrayM59628a.getDimension(R$styleable.Badge_badgeWidth, resources.getDimension(R$dimen.m3_badge_size));
        this.f62323g = typedArrayM59628a.getDimension(R$styleable.Badge_badgeWithTextWidth, resources.getDimension(R$dimen.m3_badge_with_text_size));
        this.f62322f = typedArrayM59628a.getDimension(R$styleable.Badge_badgeHeight, resources.getDimension(R$dimen.m3_badge_size));
        this.f62324h = typedArrayM59628a.getDimension(R$styleable.Badge_badgeWithTextHeight, resources.getDimension(R$dimen.m3_badge_with_text_size));
        boolean z10 = true;
        this.f62327k = typedArrayM59628a.getInt(R$styleable.Badge_offsetAlignmentMode, 1);
        state2.alpha = state.alpha == -2 ? 255 : state.alpha;
        if (state.number != -2) {
            state2.number = state.number;
        } else if (typedArrayM59628a.hasValue(R$styleable.Badge_number)) {
            state2.number = typedArrayM59628a.getInt(R$styleable.Badge_number, 0);
        } else {
            state2.number = -1;
        }
        if (state.text != null) {
            state2.text = state.text;
        } else if (typedArrayM59628a.hasValue(R$styleable.Badge_badgeText)) {
            state2.text = typedArrayM59628a.getString(R$styleable.Badge_badgeText);
        }
        state2.contentDescriptionForText = state.contentDescriptionForText;
        state2.contentDescriptionNumberless = state.contentDescriptionNumberless == null ? context.getString(R$string.mtrl_badge_numberless_content_description) : state.contentDescriptionNumberless;
        state2.contentDescriptionQuantityStrings = state.contentDescriptionQuantityStrings == 0 ? R$plurals.mtrl_badge_content_description : state.contentDescriptionQuantityStrings;
        state2.contentDescriptionExceedsMaxBadgeNumberRes = state.contentDescriptionExceedsMaxBadgeNumberRes == 0 ? R$string.mtrl_exceed_max_badge_number_content_description : state.contentDescriptionExceedsMaxBadgeNumberRes;
        if (state.isVisible != null && !state.isVisible.booleanValue()) {
            z10 = false;
        }
        state2.isVisible = Boolean.valueOf(z10);
        state2.maxCharacterCount = state.maxCharacterCount == -2 ? typedArrayM59628a.getInt(R$styleable.Badge_maxCharacterCount, -2) : state.maxCharacterCount;
        state2.maxNumber = state.maxNumber == -2 ? typedArrayM59628a.getInt(R$styleable.Badge_maxNumber, -2) : state.maxNumber;
        state2.badgeShapeAppearanceResId = Integer.valueOf(state.badgeShapeAppearanceResId == null ? typedArrayM59628a.getResourceId(R$styleable.Badge_badgeShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.badgeShapeAppearanceResId.intValue());
        state2.badgeShapeAppearanceOverlayResId = Integer.valueOf(state.badgeShapeAppearanceOverlayResId == null ? typedArrayM59628a.getResourceId(R$styleable.Badge_badgeShapeAppearanceOverlay, 0) : state.badgeShapeAppearanceOverlayResId.intValue());
        state2.badgeWithTextShapeAppearanceResId = Integer.valueOf(state.badgeWithTextShapeAppearanceResId == null ? typedArrayM59628a.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.badgeWithTextShapeAppearanceResId.intValue());
        state2.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(state.badgeWithTextShapeAppearanceOverlayResId == null ? typedArrayM59628a.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0) : state.badgeWithTextShapeAppearanceOverlayResId.intValue());
        state2.backgroundColor = Integer.valueOf(state.backgroundColor == null ? m59619H(context, typedArrayM59628a, R$styleable.Badge_backgroundColor) : state.backgroundColor.intValue());
        state2.badgeTextAppearanceResId = Integer.valueOf(state.badgeTextAppearanceResId == null ? typedArrayM59628a.getResourceId(R$styleable.Badge_badgeTextAppearance, R$style.TextAppearance_MaterialComponents_Badge) : state.badgeTextAppearanceResId.intValue());
        if (state.badgeTextColor != null) {
            state2.badgeTextColor = state.badgeTextColor;
        } else if (typedArrayM59628a.hasValue(R$styleable.Badge_badgeTextColor)) {
            state2.badgeTextColor = Integer.valueOf(m59619H(context, typedArrayM59628a, R$styleable.Badge_badgeTextColor));
        } else {
            state2.badgeTextColor = Integer.valueOf(new C20157d(context, state2.badgeTextAppearanceResId.intValue()).m95380i().getDefaultColor());
        }
        state2.badgeGravity = Integer.valueOf(state.badgeGravity == null ? typedArrayM59628a.getInt(R$styleable.Badge_badgeGravity, 8388661) : state.badgeGravity.intValue());
        state2.badgeHorizontalPadding = Integer.valueOf(state.badgeHorizontalPadding == null ? typedArrayM59628a.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding)) : state.badgeHorizontalPadding.intValue());
        state2.badgeVerticalPadding = Integer.valueOf(state.badgeVerticalPadding == null ? typedArrayM59628a.getDimensionPixelSize(R$styleable.Badge_badgeVerticalPadding, resources.getDimensionPixelSize(R$dimen.m3_badge_with_text_vertical_padding)) : state.badgeVerticalPadding.intValue());
        state2.horizontalOffsetWithoutText = Integer.valueOf(state.horizontalOffsetWithoutText == null ? typedArrayM59628a.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0) : state.horizontalOffsetWithoutText.intValue());
        state2.verticalOffsetWithoutText = Integer.valueOf(state.verticalOffsetWithoutText == null ? typedArrayM59628a.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0) : state.verticalOffsetWithoutText.intValue());
        state2.horizontalOffsetWithText = Integer.valueOf(state.horizontalOffsetWithText == null ? typedArrayM59628a.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, state2.horizontalOffsetWithoutText.intValue()) : state.horizontalOffsetWithText.intValue());
        state2.verticalOffsetWithText = Integer.valueOf(state.verticalOffsetWithText == null ? typedArrayM59628a.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, state2.verticalOffsetWithoutText.intValue()) : state.verticalOffsetWithText.intValue());
        state2.largeFontVerticalOffsetAdjustment = Integer.valueOf(state.largeFontVerticalOffsetAdjustment == null ? typedArrayM59628a.getDimensionPixelOffset(R$styleable.Badge_largeFontVerticalOffsetAdjustment, 0) : state.largeFontVerticalOffsetAdjustment.intValue());
        state2.additionalHorizontalOffset = Integer.valueOf(state.additionalHorizontalOffset == null ? 0 : state.additionalHorizontalOffset.intValue());
        state2.additionalVerticalOffset = Integer.valueOf(state.additionalVerticalOffset == null ? 0 : state.additionalVerticalOffset.intValue());
        state2.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(state.autoAdjustToWithinGrandparentBounds == null ? typedArrayM59628a.getBoolean(R$styleable.Badge_autoAdjustToWithinGrandparentBounds, false) : state.autoAdjustToWithinGrandparentBounds.booleanValue());
        typedArrayM59628a.recycle();
        if (state.numberLocale == null) {
            state2.numberLocale = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.numberLocale = state.numberLocale;
        }
        this.f62317a = state;
    }

    /* JADX INFO: renamed from: H */
    public static int m59619H(Context context, TypedArray typedArray, int i10) {
        return C20156c.m95361a(context, typedArray, i10).getDefaultColor();
    }

    /* JADX INFO: renamed from: A */
    public int m59620A() {
        return this.f62318b.badgeTextAppearanceResId.intValue();
    }

    /* JADX INFO: renamed from: B */
    public int m59621B() {
        return this.f62318b.verticalOffsetWithText.intValue();
    }

    /* JADX INFO: renamed from: C */
    public int m59622C() {
        return this.f62318b.verticalOffsetWithoutText.intValue();
    }

    /* JADX INFO: renamed from: D */
    public boolean m59623D() {
        return this.f62318b.number != -1;
    }

    /* JADX INFO: renamed from: E */
    public boolean m59624E() {
        return this.f62318b.text != null;
    }

    /* JADX INFO: renamed from: F */
    public boolean m59625F() {
        return this.f62318b.autoAdjustToWithinGrandparentBounds.booleanValue();
    }

    /* JADX INFO: renamed from: G */
    public boolean m59626G() {
        return this.f62318b.isVisible.booleanValue();
    }

    /* JADX INFO: renamed from: I */
    public void m59627I(int i10) {
        this.f62317a.alpha = i10;
        this.f62318b.alpha = i10;
    }

    /* JADX INFO: renamed from: a */
    public final TypedArray m59628a(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSetM86216i;
        int styleAttribute;
        if (i10 != 0) {
            attributeSetM86216i = C17664d.m86216i(context, i10, "badge");
            styleAttribute = attributeSetM86216i.getStyleAttribute();
        } else {
            attributeSetM86216i = null;
            styleAttribute = 0;
        }
        return C10409t.m60772i(context, attributeSetM86216i, R$styleable.Badge, i11, styleAttribute == 0 ? i12 : styleAttribute, new int[0]);
    }

    /* JADX INFO: renamed from: b */
    public int m59629b() {
        return this.f62318b.additionalHorizontalOffset.intValue();
    }

    /* JADX INFO: renamed from: c */
    public int m59630c() {
        return this.f62318b.additionalVerticalOffset.intValue();
    }

    /* JADX INFO: renamed from: d */
    public int m59631d() {
        return this.f62318b.alpha;
    }

    /* JADX INFO: renamed from: e */
    public int m59632e() {
        return this.f62318b.backgroundColor.intValue();
    }

    /* JADX INFO: renamed from: f */
    public int m59633f() {
        return this.f62318b.badgeGravity.intValue();
    }

    /* JADX INFO: renamed from: g */
    public int m59634g() {
        return this.f62318b.badgeHorizontalPadding.intValue();
    }

    /* JADX INFO: renamed from: h */
    public int m59635h() {
        return this.f62318b.badgeShapeAppearanceOverlayResId.intValue();
    }

    /* JADX INFO: renamed from: i */
    public int m59636i() {
        return this.f62318b.badgeShapeAppearanceResId.intValue();
    }

    /* JADX INFO: renamed from: j */
    public int m59637j() {
        return this.f62318b.badgeTextColor.intValue();
    }

    /* JADX INFO: renamed from: k */
    public int m59638k() {
        return this.f62318b.badgeVerticalPadding.intValue();
    }

    /* JADX INFO: renamed from: l */
    public int m59639l() {
        return this.f62318b.badgeWithTextShapeAppearanceOverlayResId.intValue();
    }

    /* JADX INFO: renamed from: m */
    public int m59640m() {
        return this.f62318b.badgeWithTextShapeAppearanceResId.intValue();
    }

    /* JADX INFO: renamed from: n */
    public int m59641n() {
        return this.f62318b.contentDescriptionExceedsMaxBadgeNumberRes;
    }

    /* JADX INFO: renamed from: o */
    public CharSequence m59642o() {
        return this.f62318b.contentDescriptionForText;
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m59643p() {
        return this.f62318b.contentDescriptionNumberless;
    }

    /* JADX INFO: renamed from: q */
    public int m59644q() {
        return this.f62318b.contentDescriptionQuantityStrings;
    }

    /* JADX INFO: renamed from: r */
    public int m59645r() {
        return this.f62318b.horizontalOffsetWithText.intValue();
    }

    /* JADX INFO: renamed from: s */
    public int m59646s() {
        return this.f62318b.horizontalOffsetWithoutText.intValue();
    }

    /* JADX INFO: renamed from: t */
    public int m59647t() {
        return this.f62318b.largeFontVerticalOffsetAdjustment.intValue();
    }

    /* JADX INFO: renamed from: u */
    public int m59648u() {
        return this.f62318b.maxCharacterCount;
    }

    /* JADX INFO: renamed from: v */
    public int m59649v() {
        return this.f62318b.maxNumber;
    }

    /* JADX INFO: renamed from: w */
    public int m59650w() {
        return this.f62318b.number;
    }

    /* JADX INFO: renamed from: x */
    public Locale m59651x() {
        return this.f62318b.numberLocale;
    }

    /* JADX INFO: renamed from: y */
    public State m59652y() {
        return this.f62317a;
    }

    /* JADX INFO: renamed from: z */
    public String m59653z() {
        return this.f62318b.text;
    }

    public static final class State implements Parcelable {
        private static final int BADGE_NUMBER_NONE = -1;
        public static final Parcelable.Creator<State> CREATOR = new C10279a();
        private static final int NOT_SET = -2;
        private Integer additionalHorizontalOffset;
        private Integer additionalVerticalOffset;
        private int alpha;
        private Boolean autoAdjustToWithinGrandparentBounds;
        private Integer backgroundColor;
        private Integer badgeGravity;
        private Integer badgeHorizontalPadding;
        private int badgeResId;
        private Integer badgeShapeAppearanceOverlayResId;
        private Integer badgeShapeAppearanceResId;
        private Integer badgeTextAppearanceResId;
        private Integer badgeTextColor;
        private Integer badgeVerticalPadding;
        private Integer badgeWithTextShapeAppearanceOverlayResId;
        private Integer badgeWithTextShapeAppearanceResId;
        private int contentDescriptionExceedsMaxBadgeNumberRes;
        private CharSequence contentDescriptionForText;
        private CharSequence contentDescriptionNumberless;
        private int contentDescriptionQuantityStrings;
        private Integer horizontalOffsetWithText;
        private Integer horizontalOffsetWithoutText;
        private Boolean isVisible;
        private Integer largeFontVerticalOffsetAdjustment;
        private int maxCharacterCount;
        private int maxNumber;
        private int number;
        private Locale numberLocale;
        private String text;
        private Integer verticalOffsetWithText;
        private Integer verticalOffsetWithoutText;

        /* JADX INFO: renamed from: com.google.android.material.badge.BadgeState$State$a */
        public class C10279a implements Parcelable.Creator<State> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i10) {
                return new State[i10];
            }
        }

        public State(Parcel parcel) {
            this.alpha = 255;
            this.number = -2;
            this.maxCharacterCount = -2;
            this.maxNumber = -2;
            this.isVisible = Boolean.TRUE;
            this.badgeResId = parcel.readInt();
            this.backgroundColor = (Integer) parcel.readSerializable();
            this.badgeTextColor = (Integer) parcel.readSerializable();
            this.badgeTextAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeShapeAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
            this.badgeWithTextShapeAppearanceResId = (Integer) parcel.readSerializable();
            this.badgeWithTextShapeAppearanceOverlayResId = (Integer) parcel.readSerializable();
            this.alpha = parcel.readInt();
            this.text = parcel.readString();
            this.number = parcel.readInt();
            this.maxCharacterCount = parcel.readInt();
            this.maxNumber = parcel.readInt();
            this.contentDescriptionForText = parcel.readString();
            this.contentDescriptionNumberless = parcel.readString();
            this.contentDescriptionQuantityStrings = parcel.readInt();
            this.badgeGravity = (Integer) parcel.readSerializable();
            this.badgeHorizontalPadding = (Integer) parcel.readSerializable();
            this.badgeVerticalPadding = (Integer) parcel.readSerializable();
            this.horizontalOffsetWithoutText = (Integer) parcel.readSerializable();
            this.verticalOffsetWithoutText = (Integer) parcel.readSerializable();
            this.horizontalOffsetWithText = (Integer) parcel.readSerializable();
            this.verticalOffsetWithText = (Integer) parcel.readSerializable();
            this.largeFontVerticalOffsetAdjustment = (Integer) parcel.readSerializable();
            this.additionalHorizontalOffset = (Integer) parcel.readSerializable();
            this.additionalVerticalOffset = (Integer) parcel.readSerializable();
            this.isVisible = (Boolean) parcel.readSerializable();
            this.numberLocale = (Locale) parcel.readSerializable();
            this.autoAdjustToWithinGrandparentBounds = (Boolean) parcel.readSerializable();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.badgeResId);
            parcel.writeSerializable(this.backgroundColor);
            parcel.writeSerializable(this.badgeTextColor);
            parcel.writeSerializable(this.badgeTextAppearanceResId);
            parcel.writeSerializable(this.badgeShapeAppearanceResId);
            parcel.writeSerializable(this.badgeShapeAppearanceOverlayResId);
            parcel.writeSerializable(this.badgeWithTextShapeAppearanceResId);
            parcel.writeSerializable(this.badgeWithTextShapeAppearanceOverlayResId);
            parcel.writeInt(this.alpha);
            parcel.writeString(this.text);
            parcel.writeInt(this.number);
            parcel.writeInt(this.maxCharacterCount);
            parcel.writeInt(this.maxNumber);
            CharSequence charSequence = this.contentDescriptionForText;
            parcel.writeString(charSequence != null ? charSequence.toString() : null);
            CharSequence charSequence2 = this.contentDescriptionNumberless;
            parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
            parcel.writeInt(this.contentDescriptionQuantityStrings);
            parcel.writeSerializable(this.badgeGravity);
            parcel.writeSerializable(this.badgeHorizontalPadding);
            parcel.writeSerializable(this.badgeVerticalPadding);
            parcel.writeSerializable(this.horizontalOffsetWithoutText);
            parcel.writeSerializable(this.verticalOffsetWithoutText);
            parcel.writeSerializable(this.horizontalOffsetWithText);
            parcel.writeSerializable(this.verticalOffsetWithText);
            parcel.writeSerializable(this.largeFontVerticalOffsetAdjustment);
            parcel.writeSerializable(this.additionalHorizontalOffset);
            parcel.writeSerializable(this.additionalVerticalOffset);
            parcel.writeSerializable(this.isVisible);
            parcel.writeSerializable(this.numberLocale);
            parcel.writeSerializable(this.autoAdjustToWithinGrandparentBounds);
        }

        public State() {
            this.alpha = 255;
            this.number = -2;
            this.maxCharacterCount = -2;
            this.maxNumber = -2;
            this.isVisible = Boolean.TRUE;
        }
    }
}
