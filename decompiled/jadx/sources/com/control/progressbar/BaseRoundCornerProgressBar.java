package com.control.progressbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.control.mndialoglibrary.R$color;
import com.control.mndialoglibrary.R$id;
import com.control.mndialoglibrary.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoundCornerProgressBar extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public LinearLayout f39948a;

    /* JADX INFO: renamed from: b */
    public LinearLayout f39949b;

    /* JADX INFO: renamed from: c */
    public LinearLayout f39950c;

    /* JADX INFO: renamed from: d */
    public int f39951d;

    /* JADX INFO: renamed from: e */
    public int f39952e;

    /* JADX INFO: renamed from: f */
    public int f39953f;

    /* JADX INFO: renamed from: g */
    public float f39954g;

    /* JADX INFO: renamed from: h */
    public float f39955h;

    /* JADX INFO: renamed from: i */
    public float f39956i;

    /* JADX INFO: renamed from: j */
    public int f39957j;

    /* JADX INFO: renamed from: k */
    public int f39958k;

    /* JADX INFO: renamed from: l */
    public int f39959l;

    /* JADX INFO: renamed from: m */
    public boolean f39960m;

    /* JADX INFO: renamed from: com.control.progressbar.BaseRoundCornerProgressBar$a */
    public class RunnableC8245a implements Runnable {
        public RunnableC8245a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseRoundCornerProgressBar.this.m43770h();
            BaseRoundCornerProgressBar.this.m43773k();
        }
    }

    /* JADX INFO: renamed from: com.control.progressbar.BaseRoundCornerProgressBar$b */
    public interface InterfaceC8246b {
    }

    public BaseRoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            m43778p(context);
        } else {
            m43780r(context, attributeSet);
        }
    }

    private void setupReverse(LinearLayout linearLayout) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        m43779q(layoutParams);
        if (this.f39960m) {
            layoutParams.addRule(11);
            layoutParams.addRule(21);
        } else {
            layoutParams.addRule(9);
            layoutParams.addRule(20);
        }
        linearLayout.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public GradientDrawable m43765c(int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: d */
    public float m43766d(float f10) {
        return Math.round(f10 * (getContext().getResources().getDisplayMetrics().densityDpi / 160));
    }

    /* JADX INFO: renamed from: e */
    public void m43767e() {
        m43768f();
        m43769g();
        m43772j();
        m43770h();
        m43773k();
        mo43777o();
    }

    /* JADX INFO: renamed from: f */
    public final void m43768f() {
        GradientDrawable gradientDrawableM43765c = m43765c(this.f39957j);
        float f10 = this.f39951d - (this.f39952e / 2);
        gradientDrawableM43765c.setCornerRadii(new float[]{f10, f10, f10, f10, f10, f10, f10, f10});
        this.f39948a.setBackground(gradientDrawableM43765c);
    }

    /* JADX INFO: renamed from: g */
    public final void m43769g() {
        LinearLayout linearLayout = this.f39948a;
        int i10 = this.f39952e;
        linearLayout.setPadding(i10, i10, i10, i10);
    }

    public float getLayoutWidth() {
        return this.f39953f;
    }

    public float getMax() {
        return this.f39954g;
    }

    public int getPadding() {
        return this.f39952e;
    }

    public float getProgress() {
        return this.f39955h;
    }

    public int getProgressBackgroundColor() {
        return this.f39957j;
    }

    public int getProgressColor() {
        return this.f39958k;
    }

    public int getRadius() {
        return this.f39951d;
    }

    public float getSecondaryProgress() {
        return this.f39956i;
    }

    public int getSecondaryProgressColor() {
        return this.f39959l;
    }

    public float getSecondaryProgressWidth() {
        LinearLayout linearLayout = this.f39950c;
        return linearLayout != null ? linearLayout.getWidth() : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: h */
    public final void m43770h() {
        mo43771i(this.f39949b, this.f39954g, this.f39955h, this.f39953f, this.f39951d, this.f39952e, this.f39958k, this.f39960m);
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo43771i(LinearLayout linearLayout, float f10, float f11, float f12, int i10, int i11, int i12, boolean z10);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        m43767e();
    }

    /* JADX INFO: renamed from: j */
    public final void m43772j() {
        setupReverse(this.f39949b);
        setupReverse(this.f39950c);
    }

    /* JADX INFO: renamed from: k */
    public final void m43773k() {
        mo43771i(this.f39950c, this.f39954g, this.f39956i, this.f39953f, this.f39951d, this.f39952e, this.f39959l, this.f39960m);
    }

    /* JADX INFO: renamed from: l */
    public abstract int mo43774l();

    /* JADX INFO: renamed from: m */
    public abstract void mo43775m(Context context, AttributeSet attributeSet);

    /* JADX INFO: renamed from: n */
    public abstract void mo43776n();

    /* JADX INFO: renamed from: o */
    public abstract void mo43777o();

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f39951d = savedState.f39964d;
        this.f39952e = savedState.f39965e;
        this.f39957j = savedState.f39966f;
        this.f39958k = savedState.f39967g;
        this.f39959l = savedState.f39968h;
        this.f39954g = savedState.f39961a;
        this.f39955h = savedState.f39962b;
        this.f39956i = savedState.f39963c;
        this.f39960m = savedState.f39969i;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f39964d = this.f39951d;
        savedState.f39965e = this.f39952e;
        savedState.f39966f = this.f39957j;
        savedState.f39967g = this.f39958k;
        savedState.f39968h = this.f39959l;
        savedState.f39961a = this.f39954g;
        savedState.f39962b = this.f39955h;
        savedState.f39963c = this.f39956i;
        savedState.f39969i = this.f39960m;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (isInEditMode()) {
            return;
        }
        this.f39953f = i10;
        m43767e();
        postDelayed(new RunnableC8245a(), 5L);
    }

    /* JADX INFO: renamed from: p */
    public final void m43778p(Context context) {
        setGravity(17);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        textView.setGravity(17);
        textView.setText(getClass().getSimpleName());
        textView.setTextColor(-1);
        textView.setBackgroundColor(-7829368);
        addView(textView);
    }

    /* JADX INFO: renamed from: q */
    public final void m43779q(RelativeLayout.LayoutParams layoutParams) {
        layoutParams.removeRule(11);
        layoutParams.removeRule(21);
        layoutParams.removeRule(9);
        layoutParams.removeRule(20);
    }

    /* JADX INFO: renamed from: r */
    public void m43780r(Context context, AttributeSet attributeSet) {
        m43781s(context, attributeSet);
        removeAllViews();
        LayoutInflater.from(context).inflate(mo43774l(), this);
        this.f39948a = (LinearLayout) findViewById(R$id.layout_background);
        this.f39949b = (LinearLayout) findViewById(R$id.layout_progress);
        this.f39950c = (LinearLayout) findViewById(R$id.layout_secondary_progress);
        mo43776n();
    }

    /* JADX INFO: renamed from: s */
    public void m43781s(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundCornerProgress);
        this.f39951d = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundCornerProgress_rcRadius, m43766d(30.0f));
        this.f39952e = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RoundCornerProgress_rcBackgroundPadding, m43766d(LlmConfig.TEMPERATURE_MIN));
        this.f39960m = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RoundCornerProgress_rcReverse, false);
        this.f39954g = typedArrayObtainStyledAttributes.getFloat(R$styleable.RoundCornerProgress_rcMax, 100.0f);
        this.f39955h = typedArrayObtainStyledAttributes.getFloat(R$styleable.RoundCornerProgress_rcProgress, LlmConfig.TEMPERATURE_MIN);
        this.f39956i = typedArrayObtainStyledAttributes.getFloat(R$styleable.RoundCornerProgress_rcSecondaryProgress, LlmConfig.TEMPERATURE_MIN);
        this.f39957j = typedArrayObtainStyledAttributes.getColor(R$styleable.RoundCornerProgress_rcBackgroundColor, context.getResources().getColor(R$color.round_corner_progress_bar_background_default));
        this.f39958k = typedArrayObtainStyledAttributes.getColor(R$styleable.RoundCornerProgress_rcProgressColor, context.getResources().getColor(R$color.round_corner_progress_bar_progress_default));
        this.f39959l = typedArrayObtainStyledAttributes.getColor(R$styleable.RoundCornerProgress_rcSecondaryProgressColor, context.getResources().getColor(R$color.round_corner_progress_bar_secondary_progress_default));
        typedArrayObtainStyledAttributes.recycle();
        mo43775m(context, attributeSet);
    }

    public void setMax(float f10) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN) {
            this.f39954g = f10;
        }
        if (this.f39955h > f10) {
            this.f39955h = f10;
        }
        m43770h();
        m43773k();
    }

    public void setOnProgressChangedListener(InterfaceC8246b interfaceC8246b) {
    }

    public void setPadding(int i10) {
        if (i10 >= 0) {
            this.f39952e = i10;
        }
        m43769g();
        m43770h();
        m43773k();
    }

    public void setProgress(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f39955h = LlmConfig.TEMPERATURE_MIN;
        } else {
            float f11 = this.f39954g;
            if (f10 > f11) {
                this.f39955h = f11;
            } else {
                this.f39955h = f10;
            }
        }
        m43770h();
    }

    public void setProgressBackgroundColor(int i10) {
        this.f39957j = i10;
        m43768f();
    }

    public void setProgressColor(int i10) {
        this.f39958k = i10;
        m43770h();
    }

    public void setRadius(int i10) {
        if (i10 >= 0) {
            this.f39951d = i10;
        }
        m43768f();
        m43770h();
        m43773k();
    }

    public void setReverse(boolean z10) {
        this.f39960m = z10;
        m43772j();
        m43770h();
        m43773k();
    }

    public void setSecondaryProgress(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            this.f39956i = LlmConfig.TEMPERATURE_MIN;
        } else {
            float f11 = this.f39954g;
            if (f10 > f11) {
                this.f39956i = f11;
            } else {
                this.f39956i = f10;
            }
        }
        m43773k();
    }

    public void setSecondaryProgressColor(int i10) {
        this.f39959l = i10;
        m43773k();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8244a();

        /* JADX INFO: renamed from: a */
        public float f39961a;

        /* JADX INFO: renamed from: b */
        public float f39962b;

        /* JADX INFO: renamed from: c */
        public float f39963c;

        /* JADX INFO: renamed from: d */
        public int f39964d;

        /* JADX INFO: renamed from: e */
        public int f39965e;

        /* JADX INFO: renamed from: f */
        public int f39966f;

        /* JADX INFO: renamed from: g */
        public int f39967g;

        /* JADX INFO: renamed from: h */
        public int f39968h;

        /* JADX INFO: renamed from: i */
        public boolean f39969i;

        /* JADX INFO: renamed from: com.control.progressbar.BaseRoundCornerProgressBar$SavedState$a */
        public class C8244a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f39961a = parcel.readFloat();
            this.f39962b = parcel.readFloat();
            this.f39963c = parcel.readFloat();
            this.f39964d = parcel.readInt();
            this.f39965e = parcel.readInt();
            this.f39966f = parcel.readInt();
            this.f39967g = parcel.readInt();
            this.f39968h = parcel.readInt();
            this.f39969i = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f39961a);
            parcel.writeFloat(this.f39962b);
            parcel.writeFloat(this.f39963c);
            parcel.writeInt(this.f39964d);
            parcel.writeInt(this.f39965e);
            parcel.writeInt(this.f39966f);
            parcel.writeInt(this.f39967g);
            parcel.writeInt(this.f39968h);
            parcel.writeByte(this.f39969i ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
