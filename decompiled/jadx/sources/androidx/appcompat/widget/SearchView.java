package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$dimen;
import androidx.customview.view.AbsSavedState;
import com.artillery.ctc.uitls.MemoryConstants;
import com.jieli.component.utils.SystemUtil;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p400j.InterfaceC14703c;
import p717x1.AbstractC19822a;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC14703c {

    /* JADX INFO: renamed from: e0 */
    public static final C0584e f2367e0;

    /* JADX INFO: renamed from: A */
    public int[] f2368A;

    /* JADX INFO: renamed from: B */
    public final ImageView f2369B;

    /* JADX INFO: renamed from: C */
    public final Drawable f2370C;

    /* JADX INFO: renamed from: D */
    public final int f2371D;

    /* JADX INFO: renamed from: E */
    public final int f2372E;

    /* JADX INFO: renamed from: F */
    public final Intent f2373F;

    /* JADX INFO: renamed from: G */
    public final Intent f2374G;

    /* JADX INFO: renamed from: H */
    public final CharSequence f2375H;

    /* JADX INFO: renamed from: I */
    public View.OnFocusChangeListener f2376I;

    /* JADX INFO: renamed from: J */
    public View.OnClickListener f2377J;

    /* JADX INFO: renamed from: K */
    public boolean f2378K;

    /* JADX INFO: renamed from: L */
    public boolean f2379L;

    /* JADX INFO: renamed from: M */
    public AbstractC19822a f2380M;

    /* JADX INFO: renamed from: N */
    public boolean f2381N;

    /* JADX INFO: renamed from: O */
    public CharSequence f2382O;

    /* JADX INFO: renamed from: P */
    public boolean f2383P;

    /* JADX INFO: renamed from: Q */
    public boolean f2384Q;

    /* JADX INFO: renamed from: R */
    public int f2385R;

    /* JADX INFO: renamed from: S */
    public boolean f2386S;

    /* JADX INFO: renamed from: T */
    public CharSequence f2387T;

    /* JADX INFO: renamed from: U */
    public boolean f2388U;

    /* JADX INFO: renamed from: V */
    public int f2389V;

    /* JADX INFO: renamed from: W */
    public SearchableInfo f2390W;

    /* JADX INFO: renamed from: a0 */
    public Bundle f2391a0;

    /* JADX INFO: renamed from: b0 */
    public final Runnable f2392b0;

    /* JADX INFO: renamed from: c0 */
    public Runnable f2393c0;

    /* JADX INFO: renamed from: d0 */
    public final WeakHashMap<String, Drawable.ConstantState> f2394d0;

    /* JADX INFO: renamed from: p */
    public final SearchAutoComplete f2395p;

    /* JADX INFO: renamed from: q */
    public final View f2396q;

    /* JADX INFO: renamed from: r */
    public final View f2397r;

    /* JADX INFO: renamed from: s */
    public final ImageView f2398s;

    /* JADX INFO: renamed from: t */
    public final ImageView f2399t;

    /* JADX INFO: renamed from: u */
    public final ImageView f2400u;

    /* JADX INFO: renamed from: v */
    public final ImageView f2401v;

    /* JADX INFO: renamed from: w */
    public C0585f f2402w;

    /* JADX INFO: renamed from: x */
    public Rect f2403x;

    /* JADX INFO: renamed from: y */
    public Rect f2404y;

    /* JADX INFO: renamed from: z */
    public int[] f2405z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$a */
    public static class C0580a {
        /* JADX INFO: renamed from: a */
        public static void m2410a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* JADX INFO: renamed from: b */
        public static void m2411b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$b */
    public interface InterfaceC0581b {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$c */
    public interface InterfaceC0582c {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$d */
    public interface InterfaceC0583d {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$e */
    public static class C0584e {

        /* JADX INFO: renamed from: a */
        public Method f2412a;

        /* JADX INFO: renamed from: b */
        public Method f2413b;

        /* JADX INFO: renamed from: c */
        public Method f2414c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public C0584e() {
            this.f2412a = null;
            this.f2413b = null;
            this.f2414c = null;
            m2412d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f2412a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f2413b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f2414c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m2412d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m2413a(AutoCompleteTextView autoCompleteTextView) {
            m2412d();
            Method method = this.f2413b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m2414b(AutoCompleteTextView autoCompleteTextView) {
            m2412d();
            Method method = this.f2412a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m2415c(AutoCompleteTextView autoCompleteTextView) {
            m2412d();
            Method method = this.f2414c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$f */
    public static class C0585f extends TouchDelegate {

        /* JADX INFO: renamed from: a */
        public final View f2415a;

        /* JADX INFO: renamed from: b */
        public final Rect f2416b;

        /* JADX INFO: renamed from: c */
        public final Rect f2417c;

        /* JADX INFO: renamed from: d */
        public final Rect f2418d;

        /* JADX INFO: renamed from: e */
        public final int f2419e;

        /* JADX INFO: renamed from: f */
        public boolean f2420f;

        public C0585f(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f2419e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f2416b = new Rect();
            this.f2418d = new Rect();
            this.f2417c = new Rect();
            m2416a(rect, rect2);
            this.f2415a = view;
        }

        /* JADX INFO: renamed from: a */
        public void m2416a(Rect rect, Rect rect2) {
            this.f2416b.set(rect);
            this.f2418d.set(rect);
            Rect rect3 = this.f2418d;
            int i10 = this.f2419e;
            rect3.inset(-i10, -i10);
            this.f2417c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f2420f;
                    if (z11 && !this.f2418d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f2420f;
                    this.f2420f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f2416b.contains(x10, y10)) {
                this.f2420f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f2417c.contains(x10, y10)) {
                Rect rect = this.f2417c;
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f2415a.getWidth() / 2, this.f2415a.getHeight() / 2);
            }
            return this.f2415a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f2367e0 = Build.VERSION.SDK_INT < 29 ? new C0584e() : null;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m2381G(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R$dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f2395p.setText(charSequence);
        this.f2395p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: A */
    public final void m2382A() {
        this.f2395p.dismissDropDown();
    }

    /* JADX INFO: renamed from: B */
    public void m2383B() {
        int i10 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f2395p;
        if (i10 >= 29) {
            C0580a.m2410a(searchAutoComplete);
            return;
        }
        C0584e c0584e = f2367e0;
        c0584e.m2414b(searchAutoComplete);
        c0584e.m2413a(this.f2395p);
    }

    /* JADX INFO: renamed from: C */
    public final void m2384C(View view, Rect rect) {
        view.getLocationInWindow(this.f2405z);
        getLocationInWindow(this.f2368A);
        int[] iArr = this.f2405z;
        int i10 = iArr[1];
        int[] iArr2 = this.f2368A;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    /* JADX INFO: renamed from: D */
    public final CharSequence m2385D(CharSequence charSequence) {
        if (!this.f2378K || this.f2370C == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f2395p.getTextSize()) * 1.25d);
        this.f2370C.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f2370C), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m2386E() {
        Intent intent;
        SearchableInfo searchableInfo = this.f2390W;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f2390W.getVoiceSearchLaunchWebSearch()) {
                intent = this.f2373F;
            } else {
                intent = this.f2390W.getVoiceSearchLaunchRecognizer() ? this.f2374G : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public boolean m2387F() {
        return this.f2379L;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m2388H() {
        return (this.f2381N || this.f2386S) && !m2387F();
    }

    /* JADX INFO: renamed from: I */
    public void m2389I(int i10, String str, String str2) {
        getContext().startActivity(m2404z("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    /* JADX INFO: renamed from: J */
    public void m2390J() {
        if (!TextUtils.isEmpty(this.f2395p.getText())) {
            this.f2395p.setText("");
            this.f2395p.requestFocus();
            this.f2395p.setImeVisibility(true);
        } else if (this.f2378K) {
            clearFocus();
            m2402V(true);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m2391K(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: L */
    public void m2392L() {
        m2402V(false);
        this.f2395p.requestFocus();
        this.f2395p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f2377J;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m2393M() {
        Editable text = this.f2395p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f2390W != null) {
            m2389I(0, null, text.toString());
        }
        this.f2395p.setImeVisibility(false);
        m2382A();
    }

    /* JADX INFO: renamed from: N */
    public void m2394N() {
        m2402V(m2387F());
        m2395O();
        if (this.f2395p.hasFocus()) {
            m2383B();
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m2395O() {
        post(this.f2392b0);
    }

    /* JADX INFO: renamed from: P */
    public void m2396P(CharSequence charSequence, boolean z10) {
        this.f2395p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f2395p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f2387T = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m2393M();
    }

    /* JADX INFO: renamed from: Q */
    public final void m2397Q() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f2395p.getText());
        this.f2400u.setVisibility(!zIsEmpty || (this.f2378K && !this.f2388U) ? 0 : 8);
        Drawable drawable = this.f2400u.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m2398R() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f2395p;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(m2385D(queryHint));
    }

    /* JADX INFO: renamed from: S */
    public final void m2399S() {
        this.f2395p.setThreshold(this.f2390W.getSuggestThreshold());
        this.f2395p.setImeOptions(this.f2390W.getImeOptions());
        int inputType = this.f2390W.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f2390W.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f2395p.setInputType(inputType);
        AbstractC19822a abstractC19822a = this.f2380M;
        if (abstractC19822a != null) {
            abstractC19822a.mo2729a(null);
        }
        if (this.f2390W.getSuggestAuthority() != null) {
            ViewOnClickListenerC0634q0 viewOnClickListenerC0634q0 = new ViewOnClickListenerC0634q0(getContext(), this, this.f2390W, this.f2394d0);
            this.f2380M = viewOnClickListenerC0634q0;
            this.f2395p.setAdapter(viewOnClickListenerC0634q0);
            ((ViewOnClickListenerC0634q0) this.f2380M).m2744w(this.f2383P ? 2 : 1);
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m2400T() {
        this.f2397r.setVisibility((m2388H() && (this.f2399t.getVisibility() == 0 || this.f2401v.getVisibility() == 0)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: U */
    public final void m2401U(boolean z10) {
        this.f2399t.setVisibility((this.f2381N && m2388H() && hasFocus() && (z10 || !this.f2386S)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: V */
    public final void m2402V(boolean z10) {
        this.f2379L = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f2395p.getText());
        this.f2398s.setVisibility(i11);
        m2401U(!zIsEmpty);
        this.f2396q.setVisibility(z10 ? 8 : 0);
        if (this.f2369B.getDrawable() != null && !this.f2378K) {
            i10 = 0;
        }
        this.f2369B.setVisibility(i10);
        m2397Q();
        m2403W(zIsEmpty);
        m2400T();
    }

    /* JADX INFO: renamed from: W */
    public final void m2403W(boolean z10) {
        int i10 = 8;
        if (this.f2386S && !m2387F() && z10) {
            this.f2399t.setVisibility(8);
            i10 = 0;
        }
        this.f2401v.setVisibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f2384Q = true;
        super.clearFocus();
        this.f2395p.clearFocus();
        this.f2395p.setImeVisibility(false);
        this.f2384Q = false;
    }

    public int getImeOptions() {
        return this.f2395p.getImeOptions();
    }

    public int getInputType() {
        return this.f2395p.getInputType();
    }

    public int getMaxWidth() {
        return this.f2385R;
    }

    public CharSequence getQuery() {
        return this.f2395p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f2382O;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f2390W;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f2375H : getContext().getText(this.f2390W.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f2372E;
    }

    public int getSuggestionRowLayout() {
        return this.f2371D;
    }

    public AbstractC19822a getSuggestionsAdapter() {
        return this.f2380M;
    }

    @Override // p400j.InterfaceC14703c
    public void onActionViewCollapsed() {
        m2396P("", false);
        clearFocus();
        m2402V(true);
        this.f2395p.setImeOptions(this.f2389V);
        this.f2388U = false;
    }

    @Override // p400j.InterfaceC14703c
    public void onActionViewExpanded() {
        if (this.f2388U) {
            return;
        }
        this.f2388U = true;
        int imeOptions = this.f2395p.getImeOptions();
        this.f2389V = imeOptions;
        this.f2395p.setImeOptions(imeOptions | SystemUtil.FLAG_MUTABLE);
        this.f2395p.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f2392b0);
        post(this.f2393c0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m2384C(this.f2395p, this.f2403x);
            Rect rect = this.f2404y;
            Rect rect2 = this.f2403x;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            C0585f c0585f = this.f2402w;
            if (c0585f != null) {
                c0585f.m2416a(this.f2404y, this.f2403x);
                return;
            }
            C0585f c0585f2 = new C0585f(this.f2404y, this.f2403x, this.f2395p);
            this.f2402w = c0585f2;
            setTouchDelegate(c0585f2);
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        if (m2387F()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f2385R;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f2385R;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f2385R) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(size2, MemoryConstants.f12967GB));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        m2402V(savedState.f2406a);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f2406a = m2387F();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        m2395O();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f2384Q || !isFocusable()) {
            return false;
        }
        if (m2387F()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f2395p.requestFocus(i10, rect);
        if (zRequestFocus) {
            m2402V(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f2391a0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            m2390J();
        } else {
            m2392L();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f2378K == z10) {
            return;
        }
        this.f2378K = z10;
        m2402V(z10);
        m2398R();
    }

    public void setImeOptions(int i10) {
        this.f2395p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f2395p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f2385R = i10;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0581b interfaceC0581b) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f2376I = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC0582c interfaceC0582c) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f2377J = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC0583d interfaceC0583d) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f2382O = charSequence;
        m2398R();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f2383P = z10;
        AbstractC19822a abstractC19822a = this.f2380M;
        if (abstractC19822a instanceof ViewOnClickListenerC0634q0) {
            ((ViewOnClickListenerC0634q0) abstractC19822a).m2744w(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f2390W = searchableInfo;
        if (searchableInfo != null) {
            m2399S();
            m2398R();
        }
        boolean zM2386E = m2386E();
        this.f2386S = zM2386E;
        if (zM2386E) {
            this.f2395p.setPrivateImeOptions("nm");
        }
        m2402V(m2387F());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f2381N = z10;
        m2402V(m2387F());
    }

    public void setSuggestionsAdapter(AbstractC19822a abstractC19822a) {
        this.f2380M = abstractC19822a;
        this.f2395p.setAdapter(abstractC19822a);
    }

    /* JADX INFO: renamed from: z */
    public final Intent m2404z(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f2387T);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f2391a0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f2390W.getSearchActivity());
        return intent;
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0578a();

        /* JADX INFO: renamed from: a */
        public boolean f2406a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$SavedState$a */
        public class C0578a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2406a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f2406a + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f2406a));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class SearchAutoComplete extends C0602c {

        /* JADX INFO: renamed from: e */
        public int f2407e;

        /* JADX INFO: renamed from: f */
        public SearchView f2408f;

        /* JADX INFO: renamed from: g */
        public boolean f2409g;

        /* JADX INFO: renamed from: h */
        public final Runnable f2410h;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        public class RunnableC0579a implements Runnable {
            public RunnableC0579a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m2409c();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f2410h = new RunnableC0579a();
            this.f2407e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* JADX INFO: renamed from: b */
        public void m2408b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f2367e0.m2415c(this);
                return;
            }
            C0580a.m2411b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m2409c() {
            if (this.f2409g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f2409g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f2407e <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.C0602c, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f2409g) {
                removeCallbacks(this.f2410h);
                post(this.f2410h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f2408f.m2394N();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f2408f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f2408f.hasFocus() && getVisibility() == 0) {
                this.f2409g = true;
                if (SearchView.m2381G(getContext())) {
                    m2408b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f2409g = false;
                removeCallbacks(this.f2410h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f2409g = true;
                    return;
                }
                this.f2409g = false;
                removeCallbacks(this.f2410h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f2408f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f2407e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R$attr.autoCompleteTextViewStyle);
        }
    }
}
