package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import bb.InterfaceC1572a;
import bb.InterfaceC1574c;
import com.baidu.platform.comapi.UIMsg;
import com.github.gzuliyujiang.wheelpicker.R$id;
import com.github.gzuliyujiang.wheelpicker.R$layout;
import com.github.gzuliyujiang.wheelpicker.R$styleable;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;
import p048cb.C2160a;
import p281db.C13051a;
import p304eb.AbstractC13324a;
import p329fb.InterfaceC13637c;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class DateWheelLayout extends AbstractC13324a {

    /* JADX INFO: renamed from: b */
    public NumberWheelView f41548b;

    /* JADX INFO: renamed from: c */
    public NumberWheelView f41549c;

    /* JADX INFO: renamed from: d */
    public NumberWheelView f41550d;

    /* JADX INFO: renamed from: e */
    public TextView f41551e;

    /* JADX INFO: renamed from: f */
    public TextView f41552f;

    /* JADX INFO: renamed from: g */
    public TextView f41553g;

    /* JADX INFO: renamed from: h */
    public C2160a f41554h;

    /* JADX INFO: renamed from: i */
    public C2160a f41555i;

    /* JADX INFO: renamed from: j */
    public Integer f41556j;

    /* JADX INFO: renamed from: k */
    public Integer f41557k;

    /* JADX INFO: renamed from: l */
    public Integer f41558l;

    /* JADX INFO: renamed from: m */
    public boolean f41559m;

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout$a */
    public class C8518a implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1572a f41560a;

        public C8518a(InterfaceC1572a interfaceC1572a) {
            this.f41560a = interfaceC1572a;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41560a.mo8235c(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout$b */
    public class C8519b implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1572a f41562a;

        public C8519b(InterfaceC1572a interfaceC1572a) {
            this.f41562a = interfaceC1572a;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41562a.mo8233a(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.DateWheelLayout$c */
    public class C8520c implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1572a f41564a;

        public C8520c(InterfaceC1572a interfaceC1572a) {
            this.f41564a = interfaceC1572a;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41564a.mo8234b(((Integer) obj).intValue());
        }
    }

    public DateWheelLayout(Context context) {
        super(context);
        this.f41559m = true;
    }

    @Override // p304eb.AbstractC13324a, p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: b */
    public void mo44940b(WheelView wheelView, int i10) {
        int id2 = wheelView.getId();
        if (id2 == R$id.wheel_picker_date_year_wheel) {
            this.f41549c.setEnabled(i10 == 0);
            this.f41550d.setEnabled(i10 == 0);
        } else if (id2 == R$id.wheel_picker_date_month_wheel) {
            this.f41548b.setEnabled(i10 == 0);
            this.f41550d.setEnabled(i10 == 0);
        } else if (id2 == R$id.wheel_picker_date_day_wheel) {
            this.f41548b.setEnabled(i10 == 0);
            this.f41549c.setEnabled(i10 == 0);
        }
    }

    @Override // p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: d */
    public void mo44941d(WheelView wheelView, int i10) {
        int id2 = wheelView.getId();
        if (id2 == R$id.wheel_picker_date_year_wheel) {
            Integer num = (Integer) this.f41548b.getItem(i10);
            this.f41556j = num;
            if (this.f41559m) {
                this.f41557k = null;
                this.f41558l = null;
            }
            m44947l(num.intValue());
            m44949n();
            return;
        }
        if (id2 != R$id.wheel_picker_date_month_wheel) {
            if (id2 == R$id.wheel_picker_date_day_wheel) {
                this.f41558l = (Integer) this.f41550d.getItem(i10);
                m44949n();
                return;
            }
            return;
        }
        this.f41557k = (Integer) this.f41549c.getItem(i10);
        if (this.f41559m) {
            this.f41558l = null;
        }
        m44946k(this.f41556j.intValue(), this.f41557k.intValue());
        m44949n();
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: g */
    public void mo44942g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DateWheelLayout);
        setDateMode(typedArrayObtainStyledAttributes.getInt(R$styleable.DateWheelLayout_wheel_dateMode, 0));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.DateWheelLayout_wheel_yearLabel);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.DateWheelLayout_wheel_monthLabel);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.DateWheelLayout_wheel_dayLabel);
        typedArrayObtainStyledAttributes.recycle();
        m44951p(string, string2, string3);
        setDateFormatter(new C13051a());
    }

    public final TextView getDayLabelView() {
        return this.f41553g;
    }

    public final NumberWheelView getDayWheelView() {
        return this.f41550d;
    }

    public final C2160a getEndValue() {
        return this.f41555i;
    }

    public final TextView getMonthLabelView() {
        return this.f41552f;
    }

    public final NumberWheelView getMonthWheelView() {
        return this.f41549c;
    }

    public final int getSelectedDay() {
        return ((Integer) this.f41550d.getCurrentItem()).intValue();
    }

    public final int getSelectedMonth() {
        return ((Integer) this.f41549c.getCurrentItem()).intValue();
    }

    public final int getSelectedYear() {
        return ((Integer) this.f41548b.getCurrentItem()).intValue();
    }

    public final C2160a getStartValue() {
        return this.f41554h;
    }

    public final TextView getYearLabelView() {
        return this.f41551e;
    }

    public final NumberWheelView getYearWheelView() {
        return this.f41548b;
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: h */
    public void mo44943h(Context context) {
        this.f41548b = (NumberWheelView) findViewById(R$id.wheel_picker_date_year_wheel);
        this.f41549c = (NumberWheelView) findViewById(R$id.wheel_picker_date_month_wheel);
        this.f41550d = (NumberWheelView) findViewById(R$id.wheel_picker_date_day_wheel);
        this.f41551e = (TextView) findViewById(R$id.wheel_picker_date_year_label);
        this.f41552f = (TextView) findViewById(R$id.wheel_picker_date_month_label);
        this.f41553g = (TextView) findViewById(R$id.wheel_picker_date_day_label);
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: i */
    public int mo44944i() {
        return R$layout.wheel_picker_date;
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: j */
    public List<WheelView> mo44945j() {
        return Arrays.asList(this.f41548b, this.f41549c, this.f41550d);
    }

    /* JADX INFO: renamed from: k */
    public final void m44946k(int i10, int i11) {
        int iM9184a;
        int iM9184a2;
        if (i10 == this.f41554h.m9186c() && i11 == this.f41554h.m9185b() && i10 == this.f41555i.m9186c() && i11 == this.f41555i.m9185b()) {
            iM9184a2 = this.f41554h.m9184a();
            iM9184a = this.f41555i.m9184a();
        } else if (i10 == this.f41554h.m9186c() && i11 == this.f41554h.m9185b()) {
            int iM9184a3 = this.f41554h.m9184a();
            iM9184a = m44950o(i10, i11);
            iM9184a2 = iM9184a3;
        } else {
            iM9184a = (i10 == this.f41555i.m9186c() && i11 == this.f41555i.m9185b()) ? this.f41555i.m9184a() : m44950o(i10, i11);
            iM9184a2 = 1;
        }
        Integer num = this.f41558l;
        if (num == null) {
            this.f41558l = Integer.valueOf(iM9184a2);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iM9184a2));
            this.f41558l = numValueOf;
            this.f41558l = Integer.valueOf(Math.min(numValueOf.intValue(), iM9184a));
        }
        this.f41550d.m44964L(iM9184a2, iM9184a, 1);
        this.f41550d.setDefaultValue(this.f41558l);
    }

    /* JADX INFO: renamed from: l */
    public final void m44947l(int i10) {
        int iM9185b;
        int iM9185b2;
        int iM9186c = this.f41554h.m9186c();
        int iM9186c2 = this.f41555i.m9186c();
        C2160a c2160a = this.f41554h;
        if (iM9186c == iM9186c2) {
            iM9185b2 = Math.min(c2160a.m9185b(), this.f41555i.m9185b());
            iM9185b = Math.max(this.f41554h.m9185b(), this.f41555i.m9185b());
        } else {
            iM9185b = 12;
            if (i10 == c2160a.m9186c()) {
                iM9185b2 = this.f41554h.m9185b();
            } else {
                iM9185b = i10 == this.f41555i.m9186c() ? this.f41555i.m9185b() : 12;
                iM9185b2 = 1;
            }
        }
        Integer num = this.f41557k;
        if (num == null) {
            this.f41557k = Integer.valueOf(iM9185b2);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iM9185b2));
            this.f41557k = numValueOf;
            this.f41557k = Integer.valueOf(Math.min(numValueOf.intValue(), iM9185b));
        }
        this.f41549c.m44964L(iM9185b2, iM9185b, 1);
        this.f41549c.setDefaultValue(this.f41557k);
        m44946k(i10, this.f41557k.intValue());
    }

    /* JADX INFO: renamed from: m */
    public final void m44948m() {
        int iMin = Math.min(this.f41554h.m9186c(), this.f41555i.m9186c());
        int iMax = Math.max(this.f41554h.m9186c(), this.f41555i.m9186c());
        Integer num = this.f41556j;
        if (num == null) {
            this.f41556j = Integer.valueOf(iMin);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iMin));
            this.f41556j = numValueOf;
            this.f41556j = Integer.valueOf(Math.min(numValueOf.intValue(), iMax));
        }
        this.f41548b.m44964L(iMin, iMax, 1);
        this.f41548b.setDefaultValue(this.f41556j);
        m44947l(this.f41556j.intValue());
    }

    /* JADX INFO: renamed from: n */
    public final void m44949n() {
    }

    /* JADX INFO: renamed from: o */
    public final int m44950o(int i10, int i11) {
        if (i11 == 1) {
            return 31;
        }
        if (i11 != 2) {
            return (i11 == 3 || i11 == 5 || i11 == 10 || i11 == 12 || i11 == 7 || i11 == 8) ? 31 : 30;
        }
        if (i10 <= 0) {
            return 29;
        }
        return ((i10 % 4 != 0 || i10 % 100 == 0) && i10 % UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE != 0) ? 28 : 29;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0 && this.f41554h == null && this.f41555i == null) {
            m44953r(C2160a.m9182j(), C2160a.m9183k(30), C2160a.m9182j());
        }
    }

    /* JADX INFO: renamed from: p */
    public void m44951p(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.f41551e.setText(charSequence);
        this.f41552f.setText(charSequence2);
        this.f41553g.setText(charSequence3);
    }

    /* JADX INFO: renamed from: q */
    public void m44952q(C2160a c2160a, C2160a c2160a2) {
        m44953r(c2160a, c2160a2, null);
    }

    /* JADX INFO: renamed from: r */
    public void m44953r(C2160a c2160a, C2160a c2160a2, C2160a c2160a3) {
        if (c2160a == null) {
            c2160a = C2160a.m9182j();
        }
        if (c2160a2 == null) {
            c2160a2 = C2160a.m9183k(30);
        }
        if (c2160a2.m9190i() < c2160a.m9190i()) {
            C16412h0.m82600a("Ensure the start date is less than the end date");
            return;
        }
        this.f41554h = c2160a;
        this.f41555i = c2160a2;
        if (c2160a3 != null) {
            this.f41556j = Integer.valueOf(c2160a3.m9186c());
            this.f41557k = Integer.valueOf(c2160a3.m9185b());
            this.f41558l = Integer.valueOf(c2160a3.m9184a());
        } else {
            this.f41556j = null;
            this.f41557k = null;
            this.f41558l = null;
        }
        m44948m();
    }

    public void setDateFormatter(InterfaceC1572a interfaceC1572a) {
        if (interfaceC1572a == null) {
            return;
        }
        this.f41548b.setFormatter(new C8518a(interfaceC1572a));
        this.f41549c.setFormatter(new C8519b(interfaceC1572a));
        this.f41550d.setFormatter(new C8520c(interfaceC1572a));
    }

    public void setDateMode(int i10) {
        this.f41548b.setVisibility(0);
        this.f41551e.setVisibility(0);
        this.f41549c.setVisibility(0);
        this.f41552f.setVisibility(0);
        this.f41550d.setVisibility(0);
        this.f41553g.setVisibility(0);
        if (i10 == -1) {
            this.f41548b.setVisibility(8);
            this.f41551e.setVisibility(8);
            this.f41549c.setVisibility(8);
            this.f41552f.setVisibility(8);
            this.f41550d.setVisibility(8);
            this.f41553g.setVisibility(8);
            return;
        }
        if (i10 == 2) {
            this.f41548b.setVisibility(8);
            this.f41551e.setVisibility(8);
        } else if (i10 == 1) {
            this.f41550d.setVisibility(8);
            this.f41553g.setVisibility(8);
        }
    }

    public void setDefaultValue(C2160a c2160a) {
        m44953r(this.f41554h, this.f41555i, c2160a);
    }

    public void setOnDateSelectedListener(InterfaceC1574c interfaceC1574c) {
    }

    public void setResetWhenLinkage(boolean z10) {
        this.f41559m = z10;
    }

    public DateWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41559m = true;
    }
}
