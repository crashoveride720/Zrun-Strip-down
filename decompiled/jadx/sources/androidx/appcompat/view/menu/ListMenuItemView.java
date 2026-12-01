package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.C0646w0;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC0541j.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a */
    public C0538g f2011a;

    /* JADX INFO: renamed from: b */
    public ImageView f2012b;

    /* JADX INFO: renamed from: c */
    public RadioButton f2013c;

    /* JADX INFO: renamed from: d */
    public TextView f2014d;

    /* JADX INFO: renamed from: e */
    public CheckBox f2015e;

    /* JADX INFO: renamed from: f */
    public TextView f2016f;

    /* JADX INFO: renamed from: g */
    public ImageView f2017g;

    /* JADX INFO: renamed from: h */
    public ImageView f2018h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f2019i;

    /* JADX INFO: renamed from: j */
    public Drawable f2020j;

    /* JADX INFO: renamed from: k */
    public int f2021k;

    /* JADX INFO: renamed from: l */
    public Context f2022l;

    /* JADX INFO: renamed from: m */
    public boolean f2023m;

    /* JADX INFO: renamed from: n */
    public Drawable f2024n;

    /* JADX INFO: renamed from: o */
    public boolean f2025o;

    /* JADX INFO: renamed from: p */
    public LayoutInflater f2026p;

    /* JADX INFO: renamed from: q */
    public boolean f2027q;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        C0646w0 c0646w0M2775v = C0646w0.m2775v(getContext(), attributeSet, R$styleable.MenuView, i10, 0);
        this.f2020j = c0646w0M2775v.m2782g(R$styleable.MenuView_android_itemBackground);
        this.f2021k = c0646w0M2775v.m2789n(R$styleable.MenuView_android_itemTextAppearance, -1);
        this.f2023m = c0646w0M2775v.m2776a(R$styleable.MenuView_preserveIconSpacing, false);
        this.f2022l = context;
        this.f2024n = c0646w0M2775v.m2782g(R$styleable.MenuView_subMenuArrow);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, R$attr.dropDownListViewStyle, 0);
        this.f2025o = typedArrayObtainStyledAttributes.hasValue(0);
        c0646w0M2775v.m2796x();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f2026p == null) {
            this.f2026p = LayoutInflater.from(getContext());
        }
        return this.f2026p;
    }

    private void setSubMenuArrowVisible(boolean z10) {
        ImageView imageView = this.f2017g;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2084a(View view) {
        m2085b(view, -1);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2018h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2018h.getLayoutParams();
        rect.top += this.f2018h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    public final void m2085b(View view, int i10) {
        LinearLayout linearLayout = this.f2019i;
        if (linearLayout != null) {
            linearLayout.addView(view, i10);
        } else {
            addView(view, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m2086c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R$layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f2015e = checkBox;
        m2084a(checkBox);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: d */
    public void mo2075d(C0538g c0538g, int i10) {
        this.f2011a = c0538g;
        setVisibility(c0538g.isVisible() ? 0 : 8);
        setTitle(c0538g.m2214i(this));
        setCheckable(c0538g.isCheckable());
        m2089h(c0538g.m2205A(), c0538g.m2212g());
        setIcon(c0538g.getIcon());
        setEnabled(c0538g.isEnabled());
        setSubMenuArrowVisible(c0538g.hasSubMenu());
        setContentDescription(c0538g.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: e */
    public boolean mo2076e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m2087f() {
        ImageView imageView = (ImageView) getInflater().inflate(R$layout.abc_list_menu_item_icon, (ViewGroup) this, false);
        this.f2012b = imageView;
        m2085b(imageView, 0);
    }

    /* JADX INFO: renamed from: g */
    public final void m2088g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R$layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f2013c = radioButton;
        m2084a(radioButton);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    public C0538g getItemData() {
        return this.f2011a;
    }

    /* JADX INFO: renamed from: h */
    public void m2089h(boolean z10, char c10) {
        int i10 = (z10 && this.f2011a.m2205A()) ? 0 : 8;
        if (i10 == 0) {
            this.f2016f.setText(this.f2011a.m2213h());
        }
        if (this.f2016f.getVisibility() != i10) {
            this.f2016f.setVisibility(i10);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f2020j);
        TextView textView = (TextView) findViewById(R$id.title);
        this.f2014d = textView;
        int i10 = this.f2021k;
        if (i10 != -1) {
            textView.setTextAppearance(this.f2022l, i10);
        }
        this.f2016f = (TextView) findViewById(R$id.shortcut);
        ImageView imageView = (ImageView) findViewById(R$id.submenuarrow);
        this.f2017g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2024n);
        }
        this.f2018h = (ImageView) findViewById(R$id.group_divider);
        this.f2019i = (LinearLayout) findViewById(R$id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f2012b != null && this.f2023m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2012b.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z10) {
        CompoundButton compoundButton;
        View view;
        if (!z10 && this.f2013c == null && this.f2015e == null) {
            return;
        }
        if (this.f2011a.m2218m()) {
            if (this.f2013c == null) {
                m2088g();
            }
            compoundButton = this.f2013c;
            view = this.f2015e;
        } else {
            if (this.f2015e == null) {
                m2086c();
            }
            compoundButton = this.f2015e;
            view = this.f2013c;
        }
        if (z10) {
            compoundButton.setChecked(this.f2011a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f2015e;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f2013c;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z10) {
        CompoundButton compoundButton;
        if (this.f2011a.m2218m()) {
            if (this.f2013c == null) {
                m2088g();
            }
            compoundButton = this.f2013c;
        } else {
            if (this.f2015e == null) {
                m2086c();
            }
            compoundButton = this.f2015e;
        }
        compoundButton.setChecked(z10);
    }

    public void setForceShowIcon(boolean z10) {
        this.f2027q = z10;
        this.f2023m = z10;
    }

    public void setGroupDividerEnabled(boolean z10) {
        ImageView imageView = this.f2018h;
        if (imageView != null) {
            imageView.setVisibility((this.f2025o || !z10) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z10 = this.f2011a.m2231z() || this.f2027q;
        if (z10 || this.f2023m) {
            ImageView imageView = this.f2012b;
            if (imageView == null && drawable == null && !this.f2023m) {
                return;
            }
            if (imageView == null) {
                m2087f();
            }
            if (drawable == null && !this.f2023m) {
                this.f2012b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f2012b;
            if (!z10) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f2012b.getVisibility() != 0) {
                this.f2012b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f2014d;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.f2014d.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.f2014d.getVisibility() != 0) {
                this.f2014d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.listMenuViewStyle);
    }
}
