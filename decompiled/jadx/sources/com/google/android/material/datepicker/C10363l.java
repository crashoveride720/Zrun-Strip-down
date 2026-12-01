package com.google.android.material.datepicker;

import ag.C0214h;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0795k0;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10393d;
import com.google.android.material.internal.C10412w;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p355h.C14083a;
import p731xf.C20155b;
import pf.ViewOnTouchListenerC17458a;

/* JADX INFO: renamed from: com.google.android.material.datepicker.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C10363l<S> extends DialogInterfaceOnCancelListenerC0987n {

    /* JADX INFO: renamed from: H */
    public static final Object f62854H = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: I */
    public static final Object f62855I = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: J */
    public static final Object f62856J = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: A */
    public TextView f62857A;

    /* JADX INFO: renamed from: B */
    public CheckableImageButton f62858B;

    /* JADX INFO: renamed from: C */
    public C0214h f62859C;

    /* JADX INFO: renamed from: D */
    public Button f62860D;

    /* JADX INFO: renamed from: E */
    public boolean f62861E;

    /* JADX INFO: renamed from: F */
    public CharSequence f62862F;

    /* JADX INFO: renamed from: G */
    public CharSequence f62863G;

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet<InterfaceC10364m<? super S>> f62864d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e */
    public final LinkedHashSet<View.OnClickListener> f62865e = new LinkedHashSet<>();

    /* JADX INFO: renamed from: f */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f62866f = new LinkedHashSet<>();

    /* JADX INFO: renamed from: g */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f62867g = new LinkedHashSet<>();

    /* JADX INFO: renamed from: h */
    public int f62868h;

    /* JADX INFO: renamed from: i */
    public DateSelector<S> f62869i;

    /* JADX INFO: renamed from: j */
    public AbstractC10369r<S> f62870j;

    /* JADX INFO: renamed from: k */
    public CalendarConstraints f62871k;

    /* JADX INFO: renamed from: l */
    public DayViewDecorator f62872l;

    /* JADX INFO: renamed from: m */
    public C10361j<S> f62873m;

    /* JADX INFO: renamed from: n */
    public int f62874n;

    /* JADX INFO: renamed from: o */
    public CharSequence f62875o;

    /* JADX INFO: renamed from: p */
    public boolean f62876p;

    /* JADX INFO: renamed from: q */
    public int f62877q;

    /* JADX INFO: renamed from: r */
    public int f62878r;

    /* JADX INFO: renamed from: s */
    public CharSequence f62879s;

    /* JADX INFO: renamed from: t */
    public int f62880t;

    /* JADX INFO: renamed from: u */
    public CharSequence f62881u;

    /* JADX INFO: renamed from: v */
    public int f62882v;

    /* JADX INFO: renamed from: w */
    public CharSequence f62883w;

    /* JADX INFO: renamed from: x */
    public int f62884x;

    /* JADX INFO: renamed from: y */
    public CharSequence f62885y;

    /* JADX INFO: renamed from: z */
    public TextView f62886z;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C10363l.this.f62864d.iterator();
            while (it.hasNext()) {
                ((InterfaceC10364m) it.next()).m60404a(C10363l.this.m60399w());
            }
            C10363l.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.l$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C10363l.this.f62865e.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C10363l.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.l$c */
    public class c implements InterfaceC0795k0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f62889a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f62890b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f62891c;

        public c(int i10, View view, int i11) {
            this.f62889a = i10;
            this.f62890b = view;
            this.f62891c = i11;
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            int i10 = c0758b2.m3866f(C0758b2.l.m3928g()).f83545b;
            if (this.f62889a >= 0) {
                this.f62890b.getLayoutParams().height = this.f62889a + i10;
                View view2 = this.f62890b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f62890b;
            view3.setPadding(view3.getPaddingLeft(), this.f62891c + i10, this.f62890b.getPaddingRight(), this.f62890b.getPaddingBottom());
            return c0758b2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.l$d */
    public class d extends AbstractC10368q<S> {
        public d() {
        }

        @Override // com.google.android.material.datepicker.AbstractC10368q
        /* JADX INFO: renamed from: a */
        public void mo60402a() {
            C10363l.this.f62860D.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.AbstractC10368q
        /* JADX INFO: renamed from: b */
        public void mo60403b(S s10) {
            C10363l c10363l = C10363l.this;
            c10363l.m60393E(c10363l.m60398u());
            C10363l.this.f62860D.setEnabled(C10363l.this.m60388r().isSelectionComplete());
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m60379A() {
        return getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m60380B(Context context) {
        return m60381C(context, R$attr.nestedScrollable);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m60381C(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C20155b.m95358d(context, R$attr.materialCalendarStyle, C10361j.class.getCanonicalName()), new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m60382k(C10363l c10363l, View view) {
        c10363l.f62860D.setEnabled(c10363l.m60388r().isSelectionComplete());
        c10363l.f62858B.toggle();
        c10363l.f62877q = c10363l.f62877q == 1 ? 0 : 1;
        c10363l.m60395G(c10363l.f62858B);
        c10363l.m60392D();
    }

    /* JADX INFO: renamed from: p */
    public static Drawable m60387p(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C14083a.m74069b(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], C14083a.m74069b(context, R$drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public DateSelector<S> m60388r() {
        if (this.f62869i == null) {
            this.f62869i = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f62869i;
    }

    /* JADX INFO: renamed from: s */
    public static CharSequence m60389s(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* JADX INFO: renamed from: v */
    public static int m60390v(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        int i10 = Month.m60309f().f62767d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding));
    }

    /* JADX INFO: renamed from: z */
    public static boolean m60391z(Context context) {
        return m60381C(context, R.attr.windowFullscreen);
    }

    /* JADX INFO: renamed from: D */
    public final void m60392D() {
        int iM60400x = m60400x(requireContext());
        C10365n c10365nM60356C = C10361j.m60356C(m60388r(), iM60400x, this.f62871k, this.f62872l);
        this.f62873m = c10365nM60356C;
        if (this.f62877q == 1) {
            c10365nM60356C = C10365n.m60405m(m60388r(), iM60400x, this.f62871k);
        }
        this.f62870j = c10365nM60356C;
        m60394F();
        m60393E(m60398u());
        AbstractC0994q0 abstractC0994q0M4873p = getChildFragmentManager().m4873p();
        abstractC0994q0M4873p.m5120q(R$id.mtrl_calendar_frame, this.f62870j);
        abstractC0994q0M4873p.mo4965j();
        this.f62870j.mo60371k(new d());
    }

    /* JADX INFO: renamed from: E */
    public void m60393E(String str) {
        this.f62857A.setContentDescription(m60397t());
        this.f62857A.setText(str);
    }

    /* JADX INFO: renamed from: F */
    public final void m60394F() {
        this.f62886z.setText((this.f62877q == 1 && m60379A()) ? this.f62863G : this.f62862F);
    }

    /* JADX INFO: renamed from: G */
    public final void m60395G(CheckableImageButton checkableImageButton) {
        this.f62858B.setContentDescription(this.f62877q == 1 ? checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f62866f.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62868h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f62869i = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f62871k = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f62872l = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f62874n = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f62875o = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f62877q = bundle.getInt("INPUT_MODE_KEY");
        this.f62878r = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f62879s = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f62880t = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f62881u = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f62882v = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f62883w = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f62884x = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f62885y = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f62875o;
        if (text == null) {
            text = requireContext().getResources().getText(this.f62874n);
        }
        this.f62862F = text;
        this.f62863G = m60389s(text);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), m60400x(requireContext()));
        Context context = dialog.getContext();
        this.f62876p = m60391z(context);
        this.f62859C = new C0214h(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.MaterialCalendar, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.MaterialCalendar_backgroundTint, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f62859C.m956Q(context);
        this.f62859C.m966b0(ColorStateList.valueOf(color));
        this.f62859C.m965a0(C0762c1.m4032v(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f62876p ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.f62872l;
        if (dayViewDecorator != null) {
            dayViewDecorator.initialize(context);
        }
        if (this.f62876p) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m60390v(context), -2));
        } else {
            viewInflate.findViewById(R$id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m60390v(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.f62857A = textView;
        C0762c1.m4023q0(textView, 1);
        this.f62858B = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        this.f62886z = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        m60401y(context);
        this.f62860D = (Button) viewInflate.findViewById(R$id.confirm_button);
        boolean zIsSelectionComplete = m60388r().isSelectionComplete();
        Button button = this.f62860D;
        if (zIsSelectionComplete) {
            button.setEnabled(true);
        } else {
            button.setEnabled(false);
        }
        this.f62860D.setTag(f62854H);
        CharSequence charSequence = this.f62879s;
        if (charSequence != null) {
            this.f62860D.setText(charSequence);
        } else {
            int i10 = this.f62878r;
            if (i10 != 0) {
                this.f62860D.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f62881u;
        if (charSequence2 != null) {
            this.f62860D.setContentDescription(charSequence2);
        } else if (this.f62880t != 0) {
            this.f62860D.setContentDescription(getContext().getResources().getText(this.f62880t));
        }
        this.f62860D.setOnClickListener(new a());
        Button button2 = (Button) viewInflate.findViewById(R$id.cancel_button);
        button2.setTag(f62855I);
        CharSequence charSequence3 = this.f62883w;
        if (charSequence3 != null) {
            button2.setText(charSequence3);
        } else {
            int i11 = this.f62882v;
            if (i11 != 0) {
                button2.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f62885y;
        if (charSequence4 != null) {
            button2.setContentDescription(charSequence4);
        } else if (this.f62884x != 0) {
            button2.setContentDescription(getContext().getResources().getText(this.f62884x));
        }
        button2.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f62867g.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f62868h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f62869i);
        CalendarConstraints.C10338b c10338b = new CalendarConstraints.C10338b(this.f62871k);
        C10361j<S> c10361j = this.f62873m;
        Month monthM60376x = c10361j == null ? null : c10361j.m60376x();
        if (monthM60376x != null) {
            c10338b.m60292b(monthM60376x.f62769f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c10338b.m60291a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f62872l);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f62874n);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f62875o);
        bundle.putInt("INPUT_MODE_KEY", this.f62877q);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f62878r);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f62879s);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f62880t);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f62881u);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f62882v);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f62883w);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f62884x);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f62885y);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f62876p) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f62859C);
            m60396q(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f62859C, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC17458a(requireDialog(), rect));
        }
        m60392D();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0987n, androidx.fragment.app.Fragment
    public void onStop() {
        this.f62870j.m60430l();
        super.onStop();
    }

    /* JADX INFO: renamed from: q */
    public final void m60396q(Window window) {
        if (this.f62861E) {
            return;
        }
        View viewFindViewById = requireView().findViewById(R$id.fullscreen_header);
        C10393d.m60658a(window, true, C10412w.m60785d(viewFindViewById), null);
        C0762c1.m3955B0(viewFindViewById, new c(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f62861E = true;
    }

    /* JADX INFO: renamed from: t */
    public final String m60397t() {
        return m60388r().getSelectionContentDescription(requireContext());
    }

    /* JADX INFO: renamed from: u */
    public String m60398u() {
        return m60388r().getSelectionDisplayString(getContext());
    }

    /* JADX INFO: renamed from: w */
    public final S m60399w() {
        return m60388r().getSelection();
    }

    /* JADX INFO: renamed from: x */
    public final int m60400x(Context context) {
        int i10 = this.f62868h;
        return i10 != 0 ? i10 : m60388r().getDefaultThemeResId(context);
    }

    /* JADX INFO: renamed from: y */
    public final void m60401y(Context context) {
        this.f62858B.setTag(f62856J);
        this.f62858B.setImageDrawable(m60387p(context));
        this.f62858B.setChecked(this.f62877q != 0);
        C0762c1.m4019o0(this.f62858B, null);
        m60395G(this.f62858B);
        this.f62858B.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10363l.m60382k(this.f62853a, view);
            }
        });
    }
}
