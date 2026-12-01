package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.widget.C0872i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p355h.C14083a;
import p447l1.C15616k;
import p617s1.C18335p;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {
    private final C0605d mBackgroundTintHelper;
    private C0623l mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<C18335p> mPrecomputedTextFuture;
    private InterfaceC0572a mSuperCaller;
    private final C0647x mTextClassifierHelper;
    private final C0649y mTextHelper;

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextView$a */
    public interface InterfaceC0572a {
        /* JADX INFO: renamed from: a */
        void mo2347a(int[] iArr, int i10);

        /* JADX INFO: renamed from: b */
        void mo2348b(int i10);

        /* JADX INFO: renamed from: c */
        int mo2349c();

        /* JADX INFO: renamed from: d */
        int mo2350d();

        /* JADX INFO: renamed from: e */
        void mo2351e(int i10, float f10);

        /* JADX INFO: renamed from: f */
        int[] mo2352f();

        /* JADX INFO: renamed from: g */
        TextClassifier mo2353g();

        /* JADX INFO: renamed from: h */
        int mo2354h();

        /* JADX INFO: renamed from: i */
        void mo2355i(TextClassifier textClassifier);

        /* JADX INFO: renamed from: j */
        void mo2356j(int i10, int i11, int i12, int i13);

        /* JADX INFO: renamed from: k */
        void mo2357k(int i10);

        /* JADX INFO: renamed from: l */
        int mo2358l();

        /* JADX INFO: renamed from: m */
        void mo2359m(int i10);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextView$b */
    public class C0573b implements InterfaceC0572a {
        public C0573b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: a */
        public void mo2347a(int[] iArr, int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: b */
        public void mo2348b(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: c */
        public int mo2349c() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: d */
        public int mo2350d() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: e */
        public void mo2351e(int i10, float f10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: f */
        public int[] mo2352f() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: g */
        public TextClassifier mo2353g() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: h */
        public int mo2354h() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: i */
        public void mo2355i(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: j */
        public void mo2356j(int i10, int i11, int i12, int i13) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: k */
        public void mo2357k(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: l */
        public int mo2358l() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: m */
        public void mo2359m(int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextView$c */
    public class C0574c extends C0573b {
        public C0574c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0573b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: b */
        public void mo2348b(int i10) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0573b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: k */
        public void mo2357k(int i10) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatTextView$d */
    public class C0575d extends C0574c {
        public C0575d() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0573b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0572a
        /* JADX INFO: renamed from: e */
        public void mo2351e(int i10, float f10) {
            AppCompatTextView.super.setLineHeight(i10, f10);
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i10) {
        super(C0640t0.m2761b(context), attributeSet, i10);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        C0636r0.m2754a(this, getContext());
        C0605d c0605d = new C0605d(this);
        this.mBackgroundTintHelper = c0605d;
        c0605d.m2525e(attributeSet, i10);
        C0649y c0649y = new C0649y(this);
        this.mTextHelper = c0649y;
        c0649y.m2815m(attributeSet, i10);
        c0649y.m2805b();
        this.mTextClassifierHelper = new C0647x(this);
        getEmojiTextViewHelper().m2656c(attributeSet, i10);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<C18335p> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                C0872i.m4434o(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    private C0623l getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C0623l(this);
        }
        return this.mEmojiTextViewHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            c0605d.m2522b();
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2805b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (C0607d1.f2530c) {
            return getSuperCaller().mo2354h();
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            return c0649y.m2807e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (C0607d1.f2530c) {
            return getSuperCaller().mo2350d();
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            return c0649y.m2808f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (C0607d1.f2530c) {
            return getSuperCaller().mo2358l();
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            return c0649y.m2809g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (C0607d1.f2530c) {
            return getSuperCaller().mo2352f();
        }
        C0649y c0649y = this.mTextHelper;
        return c0649y != null ? c0649y.m2810h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (C0607d1.f2530c) {
            return getSuperCaller().mo2349c() == 1 ? 1 : 0;
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            return c0649y.m2811i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C0872i.m4437r(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0872i.m4421b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0872i.m4422c(this);
    }

    public InterfaceC0572a getSuperCaller() {
        if (this.mSuperCaller == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.mSuperCaller = new C0575d();
            } else if (i10 >= 28) {
                this.mSuperCaller = new C0574c();
            } else {
                this.mSuperCaller = new C0573b();
            }
        }
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.m2812j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.m2813k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0647x c0647x;
        return (Build.VERSION.SDK_INT >= 28 || (c0647x = this.mTextClassifierHelper) == null) ? getSuperCaller().mo2353g() : c0647x.m2797a();
    }

    public C18335p.a getTextMetricsParamsCompat() {
        return C0872i.m4426g(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().m2655b();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.m2820r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return C0625m.m2666a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2817o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        C0649y c0649y = this.mTextHelper;
        if (c0649y == null || C0607d1.f2530c || !c0649y.m2814l()) {
            return;
        }
        this.mTextHelper.m2806c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().m2657d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (C0607d1.f2530c) {
            getSuperCaller().mo2356j(i10, i11, i12, i13);
            return;
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2822t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        if (C0607d1.f2530c) {
            getSuperCaller().mo2347a(iArr, i10);
            return;
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2823u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (C0607d1.f2530c) {
            getSuperCaller().mo2359m(i10);
            return;
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2824v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? C14083a.m74069b(context, i10) : null, i11 != 0 ? C14083a.m74069b(context, i11) : null, i12 != 0 ? C14083a.m74069b(context, i12) : null, i13 != 0 ? C14083a.m74069b(context, i13) : null);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? C14083a.m74069b(context, i10) : null, i11 != 0 ? C14083a.m74069b(context, i11) : null, i12 != 0 ? C14083a.m74069b(context, i12) : null, i13 != 0 ? C14083a.m74069b(context, i13) : null);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0872i.m4438s(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().m2658e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2654a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo2357k(i10);
        } else {
            C0872i.m4430k(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo2348b(i10);
        } else {
            C0872i.m4431l(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo2351e(i10, f10);
        } else {
            C0872i.m4433n(this, i10, f10);
        }
    }

    public void setPrecomputedText(C18335p c18335p) {
        C0872i.m4434o(this, c18335p);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.mBackgroundTintHelper;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.m2825w(colorStateList);
        this.mTextHelper.m2805b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.m2826x(mode);
        this.mTextHelper.m2805b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2819q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0647x c0647x;
        if (Build.VERSION.SDK_INT >= 28 || (c0647x = this.mTextClassifierHelper) == null) {
            getSuperCaller().mo2355i(textClassifier);
        } else {
            c0647x.m2798b(textClassifier);
        }
    }

    public void setTextFuture(Future<C18335p> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C18335p.a aVar) {
        C0872i.m4436q(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (C0607d1.f2530c) {
            super.setTextSize(i10, f10);
            return;
        }
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2801A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typefaceM80164a = (typeface == null || i10 <= 0) ? null : C15616k.m80164a(getContext(), typeface, i10);
        this.mIsSetTypefaceProcessing = true;
        if (typefaceM80164a != null) {
            typeface = typefaceM80164a;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        C0872i.m4432m(this, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0649y c0649y = this.mTextHelper;
        if (c0649y != null) {
            c0649y.m2818p();
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }
}
