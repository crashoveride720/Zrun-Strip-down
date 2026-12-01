package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ASettingAddView extends ConstraintLayout {

    /* JADX INFO: renamed from: a */
    private int f26252a;

    /* JADX INFO: renamed from: b */
    private View f26253b;

    /* JADX INFO: renamed from: c */
    private View f26254c;

    /* JADX INFO: renamed from: d */
    private boolean f26255d;

    /* JADX INFO: renamed from: e */
    protected TextView f26256e;

    /* JADX INFO: renamed from: f */
    protected TextView f26257f;

    public ASettingAddView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26252a = 0;
        this.f26253b = null;
        this.f26255d = false;
        m25768a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m25768a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        int resourceId;
        if (context == null) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("MotorSettingLayoutAAddView", "init: context == null");
                return;
            }
            return;
        }
        this.f26255d = false;
        if (attributeSet != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.ASettingAddView);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_explain_item_day_night)) {
                this.f26255d = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.ASettingAddView_nsdk_explain_item_day_night, false);
            }
        } else {
            typedArrayObtainStyledAttributes = null;
        }
        mo25772a(context, attributeSet, this.f26255d);
        if (typedArrayObtainStyledAttributes != null) {
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_view_margin_left)) {
                this.f26252a = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.ASettingAddView_nsdk_add_view_margin_left, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_view_rightOfTitle)) {
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.ASettingAddView_nsdk_add_view_rightOfTitle, 0);
                if (resourceId2 > 0) {
                    m25771a(resourceId2);
                }
            } else if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_view_rightTopOfTitle) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.ASettingAddView_nsdk_add_view_rightTopOfTitle, 0)) > 0) {
                m25774b(resourceId);
            }
            Resources resources = context.getResources();
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_view_title_textSize) && this.f26256e != null) {
                this.f26256e.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.ASettingAddView_nsdk_add_view_title_textSize, resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_18dp)));
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_view_tip_textSize) && this.f26257f != null) {
                this.f26257f.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.ASettingAddView_nsdk_add_view_tip_textSize, resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_14dp)));
            }
            if (this.f26257f != null && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_txt)) {
                String string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_txt);
                int dimensionPixelSize = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_12dp);
                if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_size)) {
                    dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_size, dimensionPixelSize);
                }
                int color = resources.getColor(C4662R.color.nsdk_cl_click_b);
                if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_color)) {
                    color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_color, color);
                }
                int resourceId3 = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_bg) ? typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.ASettingAddView_nsdk_add_tip_tag_bg, 0) : 0;
                TextView textView = new TextView(context);
                textView.setTextColor(color);
                textView.setText(string);
                textView.setTextSize(0, dimensionPixelSize);
                if (resourceId3 != 0) {
                    textView.setBackgroundResource(resourceId3);
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_4dp);
                    textView.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                }
                m25773a(textView);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo25772a(Context context, AttributeSet attributeSet, boolean z10);

    /* JADX INFO: renamed from: b */
    public void m25775b(View view) {
        if (view == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutAAddView", "addViewToRightOfTitle view == null");
                return;
            }
            return;
        }
        this.f26253b = view;
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) view.getLayoutParams();
        if (c0718b == null) {
            c0718b = new ConstraintLayout.C0718b(-2, -2);
        }
        ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = this.f26252a;
        c0718b.f3387s = getTitleId();
        c0718b.f3373l = getTitleId();
        c0718b.f3367i = getTitleId();
        addView(view, c0718b);
    }

    /* JADX INFO: renamed from: c */
    public void m25776c(View view) {
        if (view == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutAAddView", "addViewToRightOfTitle view == null");
                return;
            }
            return;
        }
        this.f26253b = view;
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) view.getLayoutParams();
        if (c0718b == null) {
            c0718b = new ConstraintLayout.C0718b(-2, -2);
        }
        ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = this.f26252a;
        c0718b.f3387s = getTitleId();
        c0718b.f3367i = getTitleId();
        addView(view, c0718b);
    }

    public abstract int getTitleId();

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f26256e;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public ASettingAddView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ASettingAddView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    public void m25774b(int i10) {
        m25776c(LayoutInflater.from(getContext()).inflate(i10, (ViewGroup) this, false));
    }

    /* JADX INFO: renamed from: a */
    public void m25771a(int i10) {
        m25775b(m25769a(getContext(), i10, this, false, this.f26255d));
    }

    /* JADX INFO: renamed from: a */
    public void m25770a() {
        View view = this.f26253b;
        if (view != null) {
            removeView(view);
            this.f26253b = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25773a(View view) {
        if (view != null && this.f26257f != null) {
            this.f26254c = view;
            ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) view.getLayoutParams();
            if (c0718b == null) {
                c0718b = new ConstraintLayout.C0718b(-2, -2);
            }
            ((ViewGroup.MarginLayoutParams) c0718b).leftMargin = this.f26252a;
            c0718b.f3387s = this.f26257f.getId();
            c0718b.f3367i = this.f26257f.getId();
            c0718b.f3373l = this.f26257f.getId();
            addView(view, c0718b);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("MotorSettingLayoutAAddView", "addViewToRightOfTitle view:" + view + ", tipView:" + this.f26257f);
        }
    }

    /* JADX INFO: renamed from: a */
    public View m25769a(Context context, int i10, ViewGroup viewGroup, boolean z10, boolean z11) {
        if (z11) {
            return C7080b.m37783a(context, i10, viewGroup, z10);
        }
        return LayoutInflater.from(context).inflate(i10, viewGroup, z10);
    }
}
