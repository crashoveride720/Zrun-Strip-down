package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0601b1;
import com.artillery.ctc.uitls.MemoryConstants;
import p424k.InterfaceC15121f;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements InterfaceC0541j.a, View.OnClickListener, ActionMenuView.InterfaceC0559a {

    /* JADX INFO: renamed from: k */
    public C0538g f1996k;

    /* JADX INFO: renamed from: l */
    public CharSequence f1997l;

    /* JADX INFO: renamed from: m */
    public Drawable f1998m;

    /* JADX INFO: renamed from: n */
    public C0536e.b f1999n;

    /* JADX INFO: renamed from: o */
    public AbstractViewOnTouchListenerC0618i0 f2000o;

    /* JADX INFO: renamed from: p */
    public AbstractC0531b f2001p;

    /* JADX INFO: renamed from: q */
    public boolean f2002q;

    /* JADX INFO: renamed from: r */
    public boolean f2003r;

    /* JADX INFO: renamed from: s */
    public int f2004s;

    /* JADX INFO: renamed from: t */
    public int f2005t;

    /* JADX INFO: renamed from: u */
    public int f2006u;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    public class C0530a extends AbstractViewOnTouchListenerC0618i0 {
        public C0530a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
        /* JADX INFO: renamed from: b */
        public InterfaceC15121f mo2079b() {
            AbstractC0531b abstractC0531b = ActionMenuItemView.this.f2001p;
            if (abstractC0531b != null) {
                return abstractC0531b.mo2081a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0618i0
        /* JADX INFO: renamed from: c */
        public boolean mo2080c() {
            InterfaceC15121f interfaceC15121fMo2079b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C0536e.b bVar = actionMenuItemView.f1999n;
            return bVar != null && bVar.mo2083b(actionMenuItemView.f1996k) && (interfaceC15121fMo2079b = mo2079b()) != null && interfaceC15121fMo2079b.mo2113a();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    public static abstract class AbstractC0531b {
        /* JADX INFO: renamed from: a */
        public abstract InterfaceC15121f mo2081a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f2002q = m2077f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionMenuItemView, i10, 0);
        this.f2004s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionMenuItemView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2006u = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2005t = -1;
        setSaveEnabled(false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m2072a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0559a
    /* JADX INFO: renamed from: b */
    public boolean mo2073b() {
        return m2072a();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0559a
    /* JADX INFO: renamed from: c */
    public boolean mo2074c() {
        return m2072a() && this.f1996k.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: d */
    public void mo2075d(C0538g c0538g, int i10) {
        this.f1996k = c0538g;
        setIcon(c0538g.getIcon());
        setTitle(c0538g.m2214i(this));
        setId(c0538g.getItemId());
        setVisibility(c0538g.isVisible() ? 0 : 8);
        setEnabled(c0538g.isEnabled());
        if (c0538g.hasSubMenu() && this.f2000o == null) {
            this.f2000o = new C0530a();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    /* JADX INFO: renamed from: e */
    public boolean mo2076e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2077f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            return (i10 >= 640 && i11 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m2078g() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1997l);
        if (this.f1998m != null && (!this.f1996k.m2206B() || (!this.f2002q && !this.f2003r))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f1997l : null);
        CharSequence contentDescription = this.f1996k.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z12 ? null : this.f1996k.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f1996k.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            C0601b1.m2515a(this, z12 ? null : this.f1996k.getTitle());
        } else {
            C0601b1.m2515a(this, tooltipText);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j.a
    public C0538g getItemData() {
        return this.f1996k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0536e.b bVar = this.f1999n;
        if (bVar != null) {
            bVar.mo2083b(this.f1996k);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2002q = m2077f();
        m2078g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        boolean zM2072a = m2072a();
        if (zM2072a && (i12 = this.f2005t) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int iMin = this.f2004s;
        if (mode == Integer.MIN_VALUE) {
            iMin = Math.min(size, iMin);
        }
        if (mode != 1073741824 && this.f2004s > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, MemoryConstants.f12967GB), i11);
        }
        if (zM2072a || this.f1998m == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1998m.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC0618i0 abstractViewOnTouchListenerC0618i0;
        if (this.f1996k.hasSubMenu() && (abstractViewOnTouchListenerC0618i0 = this.f2000o) != null && abstractViewOnTouchListenerC0618i0.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f2003r != z10) {
            this.f2003r = z10;
            C0538g c0538g = this.f1996k;
            if (c0538g != null) {
                c0538g.m2209c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1998m = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f2006u;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        m2078g();
    }

    public void setItemInvoker(C0536e.b bVar) {
        this.f1999n = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f2005t = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(AbstractC0531b abstractC0531b) {
        this.f2001p = abstractC0531b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1997l = charSequence;
        m2078g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
