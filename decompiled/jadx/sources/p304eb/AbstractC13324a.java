package p304eb;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.github.gzuliyujiang.wheelpicker.R$attr;
import com.github.gzuliyujiang.wheelpicker.R$style;
import com.github.gzuliyujiang.wheelpicker.R$styleable;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p329fb.InterfaceC13635a;

/* JADX INFO: renamed from: eb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13324a extends LinearLayout implements InterfaceC13635a {

    /* JADX INFO: renamed from: a */
    public final List<WheelView> f75099a;

    public AbstractC13324a(Context context) {
        super(context);
        this.f75099a = new ArrayList();
        m71719e(context, null, R$attr.WheelStyle, R$style.WheelDefault);
    }

    @Override // p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: a */
    public void mo71717a(WheelView wheelView) {
    }

    /* JADX INFO: renamed from: b */
    public void mo44940b(WheelView wheelView, int i10) {
    }

    @Override // p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: c */
    public void mo71718c(WheelView wheelView, int i10) {
    }

    /* JADX INFO: renamed from: e */
    public final void m71719e(Context context, AttributeSet attributeSet, int i10, int i11) {
        setOrientation(1);
        View.inflate(context, mo44944i(), this);
        mo44943h(context);
        this.f75099a.clear();
        this.f75099a.addAll(mo44945j());
        m71720f(context, attributeSet, i10, i11);
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setOnWheelChangedListener(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m71720f(Context context, AttributeSet attributeSet, int i10, int i11) {
        float f10 = context.getResources().getDisplayMetrics().density;
        float f11 = context.getResources().getDisplayMetrics().scaledDensity;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BaseWheelLayout, i10, i11);
        setVisibleItemCount(typedArrayObtainStyledAttributes.getInt(R$styleable.BaseWheelLayout_wheel_visibleItemCount, 5));
        setSameWidthEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_sameWidthEnabled, false));
        setMaxWidthText(typedArrayObtainStyledAttributes.getString(R$styleable.BaseWheelLayout_wheel_maxWidthText));
        setTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.BaseWheelLayout_wheel_itemTextColor, -7829368));
        setSelectedTextColor(typedArrayObtainStyledAttributes.getColor(R$styleable.BaseWheelLayout_wheel_itemTextColorSelected, -16777216));
        float f12 = f11 * 15.0f;
        setTextSize(typedArrayObtainStyledAttributes.getDimension(R$styleable.BaseWheelLayout_wheel_itemTextSize, f12));
        setSelectedTextSize(typedArrayObtainStyledAttributes.getDimension(R$styleable.BaseWheelLayout_wheel_itemTextSizeSelected, f12));
        setSelectedTextBold(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_itemTextBoldSelected, false));
        setTextAlign(typedArrayObtainStyledAttributes.getInt(R$styleable.BaseWheelLayout_wheel_itemTextAlign, 0));
        setItemSpace(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BaseWheelLayout_wheel_itemSpace, (int) (20.0f * f10)));
        setCyclicEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_cyclicEnabled, false));
        setIndicatorEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_indicatorEnabled, false));
        setIndicatorColor(typedArrayObtainStyledAttributes.getColor(R$styleable.BaseWheelLayout_wheel_indicatorColor, -3552823));
        float f13 = f10 * 1.0f;
        setIndicatorSize(typedArrayObtainStyledAttributes.getDimension(R$styleable.BaseWheelLayout_wheel_indicatorSize, f13));
        setCurvedIndicatorSpace(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BaseWheelLayout_wheel_curvedIndicatorSpace, (int) f13));
        setCurtainEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_curtainEnabled, false));
        setCurtainColor(typedArrayObtainStyledAttributes.getColor(R$styleable.BaseWheelLayout_wheel_curtainColor, -1996488705));
        setCurtainCorner(typedArrayObtainStyledAttributes.getInt(R$styleable.BaseWheelLayout_wheel_curtainCorner, 0));
        setCurtainRadius(typedArrayObtainStyledAttributes.getDimension(R$styleable.BaseWheelLayout_wheel_curtainRadius, LlmConfig.TEMPERATURE_MIN));
        setAtmosphericEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_atmosphericEnabled, false));
        setCurvedEnabled(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BaseWheelLayout_wheel_curvedEnabled, false));
        setCurvedMaxAngle(typedArrayObtainStyledAttributes.getInteger(R$styleable.BaseWheelLayout_wheel_curvedMaxAngle, 90));
        typedArrayObtainStyledAttributes.recycle();
        mo44942g(context, attributeSet);
    }

    /* JADX INFO: renamed from: g */
    public void mo44942g(Context context, AttributeSet attributeSet) {
    }

    /* JADX INFO: renamed from: h */
    public void mo44943h(Context context) {
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo44944i();

    /* JADX INFO: renamed from: j */
    public abstract List<WheelView> mo44945j();

    public void setAtmosphericEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setAtmosphericEnabled(z10);
        }
    }

    public void setCurtainColor(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurtainColor(i10);
        }
    }

    public void setCurtainCorner(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurtainCorner(i10);
        }
    }

    public void setCurtainEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurtainEnabled(z10);
        }
    }

    public void setCurtainRadius(float f10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurtainRadius(f10);
        }
    }

    public void setCurvedEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurvedEnabled(z10);
        }
    }

    public void setCurvedIndicatorSpace(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurvedIndicatorSpace(i10);
        }
    }

    public void setCurvedMaxAngle(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCurvedMaxAngle(i10);
        }
    }

    public void setCyclicEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setCyclicEnabled(z10);
        }
    }

    public void setDefaultItemPosition(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setDefaultPosition(i10);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setEnabled(z10);
        }
    }

    public void setIndicatorColor(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setIndicatorColor(i10);
        }
    }

    public void setIndicatorEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setIndicatorEnabled(z10);
        }
    }

    public void setIndicatorSize(float f10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setIndicatorSize(f10);
        }
    }

    public void setItemSpace(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setItemSpace(i10);
        }
    }

    public void setMaxWidthText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setMaxWidthText(str);
        }
    }

    public void setSameWidthEnabled(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setSameWidthEnabled(z10);
        }
    }

    public void setSelectedTextBold(boolean z10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setSelectedTextBold(z10);
        }
    }

    public void setSelectedTextColor(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setSelectedTextColor(i10);
        }
    }

    public void setSelectedTextSize(float f10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setSelectedTextSize(f10);
        }
    }

    public void setStyle(int i10) {
        m71720f(getContext(), null, R$attr.WheelStyle, i10);
        requestLayout();
        invalidate();
    }

    public void setTextAlign(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setTextAlign(i10);
        }
    }

    public void setTextColor(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setTextColor(i10);
        }
    }

    public void setTextSize(float f10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setTextSize(f10);
        }
    }

    public void setVisibleItemCount(int i10) {
        Iterator<WheelView> it = this.f75099a.iterator();
        while (it.hasNext()) {
            it.next().setVisibleItemCount(i10);
        }
    }

    public AbstractC13324a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f75099a = new ArrayList();
        m71719e(context, attributeSet, R$attr.WheelStyle, R$style.WheelDefault);
    }
}
