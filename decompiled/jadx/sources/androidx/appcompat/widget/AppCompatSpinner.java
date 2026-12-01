package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.DialogInterfaceC0508c;
import p355h.C14083a;
import p400j.C14704d;
import p424k.InterfaceC15121f;
import p630t1.C18589c;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    /* JADX INFO: renamed from: i */
    @SuppressLint({"ResourceType"})
    public static final int[] f2309i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    public final C0605d f2310a;

    /* JADX INFO: renamed from: b */
    public final Context f2311b;

    /* JADX INFO: renamed from: c */
    public AbstractViewOnTouchListenerC0618i0 f2312c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f2313d;

    /* JADX INFO: renamed from: e */
    public final boolean f2314e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0571g f2315f;

    /* JADX INFO: renamed from: g */
    public int f2316g;

    /* JADX INFO: renamed from: h */
    public final Rect f2317h;

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    public class C0565a extends AbstractViewOnTouchListenerC0618i0 {

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C0570f f2319j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0565a(View view, C0570f c0570f) {
            super(view);
            this.f2319j = c0570f;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
        /* JADX INFO: renamed from: b */
        public InterfaceC15121f mo2079b() {
            return this.f2319j;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
        /* JADX INFO: renamed from: c */
        public boolean mo2080c() {
            if (AppCompatSpinner.this.getInternalPopup().mo2331a()) {
                return true;
            }
            AppCompatSpinner.this.m2327b();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC0566b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC0566b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo2331a()) {
                AppCompatSpinner.this.m2327b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    public static final class C0567c {
        /* JADX INFO: renamed from: a */
        public static void m2330a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (C18589c.m89993a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    public class DialogInterfaceOnClickListenerC0568d implements InterfaceC0571g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        public DialogInterfaceC0508c f2322a;

        /* JADX INFO: renamed from: b */
        public ListAdapter f2323b;

        /* JADX INFO: renamed from: c */
        public CharSequence f2324c;

        public DialogInterfaceOnClickListenerC0568d() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: a */
        public boolean mo2331a() {
            DialogInterfaceC0508c dialogInterfaceC0508c = this.f2322a;
            if (dialogInterfaceC0508c != null) {
                return dialogInterfaceC0508c.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: b */
        public void mo2332b(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: d */
        public int mo2333d() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        public void dismiss() {
            DialogInterfaceC0508c dialogInterfaceC0508c = this.f2322a;
            if (dialogInterfaceC0508c != null) {
                dialogInterfaceC0508c.dismiss();
                this.f2322a = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: f */
        public void mo2334f(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: g */
        public CharSequence mo2335g() {
            return this.f2324c;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: h */
        public Drawable mo2336h() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: i */
        public void mo2337i(CharSequence charSequence) {
            this.f2324c = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: j */
        public void mo2338j(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: k */
        public void mo2339k(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: l */
        public void mo2340l(int i10, int i11) {
            if (this.f2323b == null) {
                return;
            }
            DialogInterfaceC0508c.a aVar = new DialogInterfaceC0508c.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f2324c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            DialogInterfaceC0508c dialogInterfaceC0508cCreate = aVar.m1956h(this.f2323b, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f2322a = dialogInterfaceC0508cCreate;
            ListView listViewM1948i = dialogInterfaceC0508cCreate.m1948i();
            listViewM1948i.setTextDirection(i10);
            listViewM1948i.setTextAlignment(i11);
            this.f2322a.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: m */
        public int mo2341m() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: n */
        public void mo2342n(ListAdapter listAdapter) {
            this.f2323b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            AppCompatSpinner.this.setSelection(i10);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i10, this.f2323b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    public static class C0569e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a */
        public SpinnerAdapter f2326a;

        /* JADX INFO: renamed from: b */
        public ListAdapter f2327b;

        public C0569e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f2326a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f2327b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    C0567c.m2330a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof InterfaceC0638s0) {
                    InterfaceC0638s0 interfaceC0638s0 = (InterfaceC0638s0) spinnerAdapter;
                    if (interfaceC0638s0.getDropDownViewTheme() == null) {
                        interfaceC0638s0.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f2327b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f2327b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f2326a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    public class C0570f extends C0620j0 implements InterfaceC0571g {

        /* JADX INFO: renamed from: I */
        public CharSequence f2328I;

        /* JADX INFO: renamed from: J */
        public ListAdapter f2329J;

        /* JADX INFO: renamed from: K */
        public final Rect f2330K;

        /* JADX INFO: renamed from: L */
        public int f2331L;

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$f$a */
        public class a implements AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AppCompatSpinner f2333a;

            public a(AppCompatSpinner appCompatSpinner) {
                this.f2333a = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                AppCompatSpinner.this.setSelection(i10);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C0570f c0570f = C0570f.this;
                    AppCompatSpinner.this.performItemClick(view, i10, c0570f.f2329J.getItemId(i10));
                }
                C0570f.this.dismiss();
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$f$b */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C0570f c0570f = C0570f.this;
                boolean zM2346V = c0570f.m2346V(AppCompatSpinner.this);
                C0570f c0570f2 = C0570f.this;
                if (!zM2346V) {
                    c0570f2.dismiss();
                } else {
                    c0570f2.m2344T();
                    C0570f.super.mo2114c();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$f$c */
        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2336a;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f2336a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f2336a);
                }
            }
        }

        public C0570f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f2330K = new Rect();
            m2615D(AppCompatSpinner.this);
            m2621J(true);
            m2627P(0);
            m2623L(new a(AppCompatSpinner.this));
        }

        /* JADX INFO: renamed from: T */
        public void m2344T() {
            int i10;
            Drawable drawableM2633h = m2633h();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            if (drawableM2633h != null) {
                drawableM2633h.getPadding(appCompatSpinner.f2317h);
                boolean zM2533b = C0607d1.m2533b(AppCompatSpinner.this);
                AppCompatSpinner appCompatSpinner2 = AppCompatSpinner.this;
                i10 = zM2533b ? appCompatSpinner2.f2317h.right : -appCompatSpinner2.f2317h.left;
            } else {
                Rect rect = appCompatSpinner.f2317h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner3 = AppCompatSpinner.this;
            int i11 = appCompatSpinner3.f2316g;
            if (i11 == -2) {
                int iM2326a = appCompatSpinner3.m2326a((SpinnerAdapter) this.f2329J, m2633h());
                int i12 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.f2317h;
                int i13 = (i12 - rect2.left) - rect2.right;
                if (iM2326a > i13) {
                    iM2326a = i13;
                }
                m2617F(Math.max(iM2326a, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                m2617F((width - paddingLeft) - paddingRight);
            } else {
                m2617F(i11);
            }
            m2632f(C0607d1.m2533b(AppCompatSpinner.this) ? i10 + (((width - paddingRight) - m2645z()) - m2345U()) : i10 + paddingLeft + m2345U());
        }

        /* JADX INFO: renamed from: U */
        public int m2345U() {
            return this.f2331L;
        }

        /* JADX INFO: renamed from: V */
        public boolean m2346V(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f2330K);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: g */
        public CharSequence mo2335g() {
            return this.f2328I;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: i */
        public void mo2337i(CharSequence charSequence) {
            this.f2328I = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: k */
        public void mo2339k(int i10) {
            this.f2331L = i10;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: l */
        public void mo2340l(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo2113a = mo2113a();
            m2344T();
            m2620I(2);
            super.mo2114c();
            ListView listViewMo2120p = mo2120p();
            listViewMo2120p.setChoiceMode(1);
            listViewMo2120p.setTextDirection(i10);
            listViewMo2120p.setTextAlignment(i11);
            m2628Q(AppCompatSpinner.this.getSelectedItemPosition());
            if (zMo2113a || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m2622K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.C0620j0, androidx.appcompat.widget.AppCompatSpinner.InterfaceC0571g
        /* JADX INFO: renamed from: n */
        public void mo2342n(ListAdapter listAdapter) {
            super.mo2342n(listAdapter);
            this.f2329J = listAdapter;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$g */
    public interface InterfaceC0571g {
        /* JADX INFO: renamed from: a */
        boolean mo2331a();

        /* JADX INFO: renamed from: b */
        void mo2332b(Drawable drawable);

        /* JADX INFO: renamed from: d */
        int mo2333d();

        void dismiss();

        /* JADX INFO: renamed from: f */
        void mo2334f(int i10);

        /* JADX INFO: renamed from: g */
        CharSequence mo2335g();

        /* JADX INFO: renamed from: h */
        Drawable mo2336h();

        /* JADX INFO: renamed from: i */
        void mo2337i(CharSequence charSequence);

        /* JADX INFO: renamed from: j */
        void mo2338j(int i10);

        /* JADX INFO: renamed from: k */
        void mo2339k(int i10);

        /* JADX INFO: renamed from: l */
        void mo2340l(int i10, int i11);

        /* JADX INFO: renamed from: m */
        int mo2341m();

        /* JADX INFO: renamed from: n */
        void mo2342n(ListAdapter listAdapter);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrM2792q;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f2317h = new Rect();
        C0636r0.m2754a(this, getContext());
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, R$styleable.Spinner, i10, 0);
        this.f2310a = new C0605d(this);
        if (theme != null) {
            this.f2311b = new C14704d(context, theme);
        } else {
            int iM2789n = c0646w0M2775v.m2789n(R$styleable.Spinner_popupTheme, 0);
            if (iM2789n != 0) {
                this.f2311b = new C14704d(context, iM2789n);
            } else {
                this.f2311b = context;
            }
        }
        ?? r11 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2309i, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r11 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r11 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r11 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            DialogInterfaceOnClickListenerC0568d dialogInterfaceOnClickListenerC0568d = new DialogInterfaceOnClickListenerC0568d();
                            this.f2315f = dialogInterfaceOnClickListenerC0568d;
                            dialogInterfaceOnClickListenerC0568d.mo2337i(c0646w0M2775v.m2790o(R$styleable.Spinner_android_prompt));
                        } else if (i11 == 1) {
                            C0570f c0570f = new C0570f(this.f2311b, attributeSet, i10);
                            C0646w0 c0646w0M2775v2 = C0646w0.m2775v(this.f2311b, attributeSet, R$styleable.Spinner, i10, 0);
                            this.f2316g = c0646w0M2775v2.m2788m(R$styleable.Spinner_android_dropDownWidth, -2);
                            c0570f.m2630b(c0646w0M2775v2.m2782g(R$styleable.Spinner_android_popupBackground));
                            c0570f.mo2337i(c0646w0M2775v.m2790o(R$styleable.Spinner_android_prompt));
                            c0646w0M2775v2.m2796x();
                            this.f2315f = c0570f;
                            this.f2312c = new C0565a(this, c0570f);
                        }
                        charSequenceArrM2792q = c0646w0M2775v.m2792q(R$styleable.Spinner_android_entries);
                        if (charSequenceArrM2792q != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM2792q);
                            arrayAdapter.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        c0646w0M2775v.m2796x();
                        this.f2314e = true;
                        spinnerAdapter = this.f2313d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f2313d = null;
                        }
                        this.f2310a.m2525e(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r11.recycle();
            }
            if (i11 != 0) {
                DialogInterfaceOnClickListenerC0568d dialogInterfaceOnClickListenerC0568d2 = new DialogInterfaceOnClickListenerC0568d();
                this.f2315f = dialogInterfaceOnClickListenerC0568d2;
                dialogInterfaceOnClickListenerC0568d2.mo2337i(c0646w0M2775v.m2790o(R$styleable.Spinner_android_prompt));
            } else if (i11 == 1) {
                C0570f c0570f2 = new C0570f(this.f2311b, attributeSet, i10);
                C0646w0 c0646w0M2775v3 = C0646w0.m2775v(this.f2311b, attributeSet, R$styleable.Spinner, i10, 0);
                this.f2316g = c0646w0M2775v3.m2788m(R$styleable.Spinner_android_dropDownWidth, -2);
                c0570f2.m2630b(c0646w0M2775v3.m2782g(R$styleable.Spinner_android_popupBackground));
                c0570f2.mo2337i(c0646w0M2775v.m2790o(R$styleable.Spinner_android_prompt));
                c0646w0M2775v3.m2796x();
                this.f2315f = c0570f2;
                this.f2312c = new C0565a(this, c0570f2);
            }
            charSequenceArrM2792q = c0646w0M2775v.m2792q(R$styleable.Spinner_android_entries);
            if (charSequenceArrM2792q != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrM2792q);
                arrayAdapter2.setDropDownViewResource(R$layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            c0646w0M2775v.m2796x();
            this.f2314e = true;
            spinnerAdapter = this.f2313d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f2313d = null;
            }
            this.f2310a.m2525e(attributeSet, i10);
        } catch (Throwable th3) {
            th = th3;
            r10 = r11;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m2326a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f2317h);
        Rect rect = this.f2317h;
        return iMax2 + rect.left + rect.right;
    }

    /* JADX INFO: renamed from: b */
    public void m2327b() {
        this.f2315f.mo2340l(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            c0605d.m2522b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        return interfaceC0571g != null ? interfaceC0571g.mo2333d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        return interfaceC0571g != null ? interfaceC0571g.mo2341m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f2315f != null ? this.f2316g : super.getDropDownWidth();
    }

    public final InterfaceC0571g getInternalPopup() {
        return this.f2315f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        return interfaceC0571g != null ? interfaceC0571g.mo2336h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f2311b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        return interfaceC0571g != null ? interfaceC0571g.mo2335g() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            return c0605d.m2523c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            return c0605d.m2524d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g == null || !interfaceC0571g.mo2331a()) {
            return;
        }
        this.f2315f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f2315f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m2326a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f2318a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0566b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        InterfaceC0571g interfaceC0571g = this.f2315f;
        savedState.f2318a = interfaceC0571g != null && interfaceC0571g.mo2331a();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0618i0 abstractViewOnTouchListenerC0618i0 = this.f2312c;
        if (abstractViewOnTouchListenerC0618i0 == null || !abstractViewOnTouchListenerC0618i0.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g == null) {
            return super.performClick();
        }
        if (interfaceC0571g.mo2331a()) {
            return true;
        }
        m2327b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f2314e) {
            this.f2313d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f2315f != null) {
            Context context = this.f2311b;
            if (context == null) {
                context = getContext();
            }
            this.f2315f.mo2342n(new C0569e(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            c0605d.m2526f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            c0605d.m2527g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            interfaceC0571g.mo2339k(i10);
            this.f2315f.mo2334f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g != null) {
            interfaceC0571g.mo2338j(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f2315f != null) {
            this.f2316g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g != null) {
            interfaceC0571g.mo2332b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(C14083a.m74069b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0571g interfaceC0571g = this.f2315f;
        if (interfaceC0571g != null) {
            interfaceC0571g.mo2337i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            c0605d.m2529i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0605d c0605d = this.f2310a;
        if (c0605d != null) {
            c0605d.m2530j(mode);
        }
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C0564a();

        /* JADX INFO: renamed from: a */
        public boolean f2318a;

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$SavedState$a */
        public class C0564a implements Parcelable.Creator<SavedState> {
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
            this.f2318a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f2318a ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    public AppCompatSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.spinnerStyle);
    }
}
