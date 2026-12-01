package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import bb.InterfaceC1575d;
import bb.InterfaceC1576e;
import bb.InterfaceC1577f;
import com.github.gzuliyujiang.wheelpicker.R$id;
import com.github.gzuliyujiang.wheelpicker.R$layout;
import com.github.gzuliyujiang.wheelpicker.R$styleable;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;
import p048cb.C2161b;
import p281db.C13052b;
import p304eb.AbstractC13324a;
import p329fb.InterfaceC13637c;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class TimeWheelLayout extends AbstractC13324a {

    /* JADX INFO: renamed from: b */
    public NumberWheelView f41566b;

    /* JADX INFO: renamed from: c */
    public NumberWheelView f41567c;

    /* JADX INFO: renamed from: d */
    public NumberWheelView f41568d;

    /* JADX INFO: renamed from: e */
    public TextView f41569e;

    /* JADX INFO: renamed from: f */
    public TextView f41570f;

    /* JADX INFO: renamed from: g */
    public TextView f41571g;

    /* JADX INFO: renamed from: h */
    public WheelView f41572h;

    /* JADX INFO: renamed from: i */
    public C2161b f41573i;

    /* JADX INFO: renamed from: j */
    public C2161b f41574j;

    /* JADX INFO: renamed from: k */
    public C2161b f41575k;

    /* JADX INFO: renamed from: l */
    public Integer f41576l;

    /* JADX INFO: renamed from: m */
    public Integer f41577m;

    /* JADX INFO: renamed from: n */
    public Integer f41578n;

    /* JADX INFO: renamed from: o */
    public boolean f41579o;

    /* JADX INFO: renamed from: p */
    public int f41580p;

    /* JADX INFO: renamed from: q */
    public int f41581q;

    /* JADX INFO: renamed from: r */
    public int f41582r;

    /* JADX INFO: renamed from: s */
    public int f41583s;

    /* JADX INFO: renamed from: t */
    public boolean f41584t;

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout$a */
    public class C8521a implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1577f f41585a;

        public C8521a(InterfaceC1577f interfaceC1577f) {
            this.f41585a = interfaceC1577f;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41585a.mo8238b(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout$b */
    public class C8522b implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1577f f41587a;

        public C8522b(InterfaceC1577f interfaceC1577f) {
            this.f41587a = interfaceC1577f;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41587a.mo8237a(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout$c */
    public class C8523c implements InterfaceC13637c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC1577f f41589a;

        public C8523c(InterfaceC1577f interfaceC1577f) {
            this.f41589a = interfaceC1577f;
        }

        @Override // p329fb.InterfaceC13637c
        /* JADX INFO: renamed from: a */
        public String mo44954a(Object obj) {
            return this.f41589a.mo8239c(((Integer) obj).intValue());
        }
    }

    public TimeWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41581q = 1;
        this.f41582r = 1;
        this.f41583s = 1;
        this.f41584t = true;
    }

    @Override // p304eb.AbstractC13324a, p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: b */
    public void mo44940b(WheelView wheelView, int i10) {
        int id2 = wheelView.getId();
        if (id2 == R$id.wheel_picker_time_hour_wheel) {
            this.f41567c.setEnabled(i10 == 0);
            this.f41568d.setEnabled(i10 == 0);
        } else if (id2 == R$id.wheel_picker_time_minute_wheel) {
            this.f41566b.setEnabled(i10 == 0);
            this.f41568d.setEnabled(i10 == 0);
        } else if (id2 == R$id.wheel_picker_time_second_wheel) {
            this.f41566b.setEnabled(i10 == 0);
            this.f41567c.setEnabled(i10 == 0);
        }
    }

    @Override // p329fb.InterfaceC13635a
    /* JADX INFO: renamed from: d */
    public void mo44941d(WheelView wheelView, int i10) {
        int id2 = wheelView.getId();
        if (id2 == R$id.wheel_picker_time_hour_wheel) {
            Integer num = (Integer) this.f41566b.getItem(i10);
            this.f41576l = num;
            if (this.f41584t) {
                this.f41577m = null;
                this.f41578n = null;
            }
            m44957m(num.intValue());
            m44963s();
            return;
        }
        if (id2 == R$id.wheel_picker_time_minute_wheel) {
            this.f41577m = (Integer) this.f41567c.getItem(i10);
            if (this.f41584t) {
                this.f41578n = null;
            }
            m44958n();
            m44963s();
            return;
        }
        if (id2 == R$id.wheel_picker_time_second_wheel) {
            this.f41578n = (Integer) this.f41568d.getItem(i10);
            m44963s();
        } else if (id2 == R$id.wheel_picker_time_meridiem_wheel) {
            this.f41579o = "AM".equalsIgnoreCase((String) this.f41572h.getItem(i10));
            m44963s();
        }
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: g */
    public void mo44942g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TimeWheelLayout);
        setTimeMode(typedArrayObtainStyledAttributes.getInt(R$styleable.TimeWheelLayout_wheel_timeMode, 0));
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.TimeWheelLayout_wheel_hourLabel);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.TimeWheelLayout_wheel_minuteLabel);
        String string3 = typedArrayObtainStyledAttributes.getString(R$styleable.TimeWheelLayout_wheel_secondLabel);
        typedArrayObtainStyledAttributes.recycle();
        m44962r(string, string2, string3);
        setTimeFormatter(new C13052b(this));
    }

    public final C2161b getEndValue() {
        return this.f41574j;
    }

    public final TextView getHourLabelView() {
        return this.f41569e;
    }

    public final NumberWheelView getHourWheelView() {
        return this.f41566b;
    }

    @Deprecated
    public final TextView getMeridiemLabelView() {
        throw new UnsupportedOperationException("Use getMeridiemWheelView instead");
    }

    public final WheelView getMeridiemWheelView() {
        return this.f41572h;
    }

    public final TextView getMinuteLabelView() {
        return this.f41570f;
    }

    public final NumberWheelView getMinuteWheelView() {
        return this.f41567c;
    }

    public final TextView getSecondLabelView() {
        return this.f41571g;
    }

    public final NumberWheelView getSecondWheelView() {
        return this.f41568d;
    }

    public final int getSelectedHour() {
        return m44959o(((Integer) this.f41566b.getCurrentItem()).intValue());
    }

    public final int getSelectedMinute() {
        return ((Integer) this.f41567c.getCurrentItem()).intValue();
    }

    public final int getSelectedSecond() {
        int i10 = this.f41580p;
        if (i10 == 2 || i10 == 0) {
            return 0;
        }
        return ((Integer) this.f41568d.getCurrentItem()).intValue();
    }

    public final C2161b getStartValue() {
        return this.f41573i;
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: h */
    public void mo44943h(Context context) {
        this.f41566b = (NumberWheelView) findViewById(R$id.wheel_picker_time_hour_wheel);
        this.f41567c = (NumberWheelView) findViewById(R$id.wheel_picker_time_minute_wheel);
        this.f41568d = (NumberWheelView) findViewById(R$id.wheel_picker_time_second_wheel);
        this.f41569e = (TextView) findViewById(R$id.wheel_picker_time_hour_label);
        this.f41570f = (TextView) findViewById(R$id.wheel_picker_time_minute_label);
        this.f41571g = (TextView) findViewById(R$id.wheel_picker_time_second_label);
        this.f41572h = (WheelView) findViewById(R$id.wheel_picker_time_meridiem_wheel);
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: i */
    public int mo44944i() {
        return R$layout.wheel_picker_time;
    }

    @Override // p304eb.AbstractC13324a
    /* JADX INFO: renamed from: j */
    public List<WheelView> mo44945j() {
        return Arrays.asList(this.f41566b, this.f41567c, this.f41568d, this.f41572h);
    }

    /* JADX INFO: renamed from: k */
    public final void m44955k() {
        this.f41572h.setDefaultValue(this.f41579o ? "AM" : "PM");
    }

    /* JADX INFO: renamed from: l */
    public final void m44956l() {
        int iMin = Math.min(this.f41573i.m9194a(), this.f41574j.m9194a());
        int iMax = Math.max(this.f41573i.m9194a(), this.f41574j.m9194a());
        boolean zM44960p = m44960p();
        int i10 = m44960p() ? 12 : 23;
        int iMax2 = Math.max(zM44960p ? 1 : 0, iMin);
        int iMin2 = Math.min(i10, iMax);
        Integer num = this.f41576l;
        if (num == null) {
            this.f41576l = Integer.valueOf(iMax2);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iMax2));
            this.f41576l = numValueOf;
            this.f41576l = Integer.valueOf(Math.min(numValueOf.intValue(), iMin2));
        }
        this.f41566b.m44964L(iMax2, iMin2, this.f41581q);
        this.f41566b.setDefaultValue(this.f41576l);
        m44957m(this.f41576l.intValue());
    }

    /* JADX INFO: renamed from: m */
    public final void m44957m(int i10) {
        int iM9195b;
        int iM9195b2;
        if (i10 == this.f41573i.m9194a() && i10 == this.f41574j.m9194a()) {
            iM9195b2 = this.f41573i.m9195b();
            iM9195b = this.f41574j.m9195b();
        } else if (i10 == this.f41573i.m9194a()) {
            iM9195b2 = this.f41573i.m9195b();
            iM9195b = 59;
        } else {
            iM9195b = i10 == this.f41574j.m9194a() ? this.f41574j.m9195b() : 59;
            iM9195b2 = 0;
        }
        Integer num = this.f41577m;
        if (num == null) {
            this.f41577m = Integer.valueOf(iM9195b2);
        } else {
            Integer numValueOf = Integer.valueOf(Math.max(num.intValue(), iM9195b2));
            this.f41577m = numValueOf;
            this.f41577m = Integer.valueOf(Math.min(numValueOf.intValue(), iM9195b));
        }
        this.f41567c.m44964L(iM9195b2, iM9195b, this.f41582r);
        this.f41567c.setDefaultValue(this.f41577m);
        m44958n();
    }

    /* JADX INFO: renamed from: n */
    public final void m44958n() {
        if (this.f41578n == null) {
            this.f41578n = 0;
        }
        this.f41568d.m44964L(0, 59, this.f41583s);
        this.f41568d.setDefaultValue(this.f41578n);
    }

    /* JADX INFO: renamed from: o */
    public final int m44959o(int i10) {
        if (!m44960p()) {
            return i10;
        }
        if (i10 == 0) {
            i10 = 24;
        }
        return i10 > 12 ? i10 - 12 : i10;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 == 0 && this.f41573i == null && this.f41574j == null) {
            m44961q(C2161b.m9192h(0, 0, 0), C2161b.m9192h(23, 59, 59), C2161b.m9191d());
        }
    }

    /* JADX INFO: renamed from: p */
    public boolean m44960p() {
        int i10 = this.f41580p;
        return i10 == 2 || i10 == 3;
    }

    /* JADX INFO: renamed from: q */
    public void m44961q(C2161b c2161b, C2161b c2161b2, C2161b c2161b3) {
        if (c2161b == null) {
            c2161b = C2161b.m9192h(m44960p() ? 1 : 0, 0, 0);
        }
        if (c2161b2 == null) {
            c2161b2 = C2161b.m9192h(m44960p() ? 12 : 23, 59, 59);
        }
        if (c2161b2.m9200j() < c2161b.m9200j()) {
            C16412h0.m82600a("Ensure the start time is less than the time date");
            return;
        }
        this.f41573i = c2161b;
        this.f41574j = c2161b2;
        if (c2161b3 == null) {
            c2161b3 = c2161b;
        }
        this.f41575k = c2161b3;
        this.f41579o = c2161b3.m9194a() < 12 || c2161b3.m9194a() == 24;
        this.f41576l = Integer.valueOf(m44959o(c2161b3.m9194a()));
        this.f41577m = Integer.valueOf(c2161b3.m9195b());
        this.f41578n = Integer.valueOf(c2161b3.m9196c());
        m44956l();
        m44955k();
    }

    /* JADX INFO: renamed from: r */
    public void m44962r(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.f41569e.setText(charSequence);
        this.f41570f.setText(charSequence2);
        this.f41571g.setText(charSequence3);
    }

    /* JADX INFO: renamed from: s */
    public final void m44963s() {
    }

    public void setDefaultValue(C2161b c2161b) {
        m44961q(this.f41573i, this.f41574j, c2161b);
    }

    public void setOnTimeMeridiemSelectedListener(InterfaceC1575d interfaceC1575d) {
    }

    public void setOnTimeSelectedListener(InterfaceC1576e interfaceC1576e) {
    }

    public void setResetWhenLinkage(boolean z10) {
        this.f41584t = z10;
    }

    public void setTimeFormatter(InterfaceC1577f interfaceC1577f) {
        if (interfaceC1577f == null) {
            return;
        }
        this.f41566b.setFormatter(new C8521a(interfaceC1577f));
        this.f41567c.setFormatter(new C8522b(interfaceC1577f));
        this.f41568d.setFormatter(new C8523c(interfaceC1577f));
    }

    public void setTimeMode(int i10) {
        this.f41580p = i10;
        this.f41566b.setVisibility(0);
        this.f41569e.setVisibility(0);
        this.f41567c.setVisibility(0);
        this.f41570f.setVisibility(0);
        this.f41568d.setVisibility(0);
        this.f41571g.setVisibility(0);
        this.f41572h.setVisibility(8);
        if (i10 == -1) {
            this.f41566b.setVisibility(8);
            this.f41569e.setVisibility(8);
            this.f41567c.setVisibility(8);
            this.f41570f.setVisibility(8);
            this.f41568d.setVisibility(8);
            this.f41571g.setVisibility(8);
            this.f41580p = i10;
            return;
        }
        if (i10 == 2 || i10 == 0) {
            this.f41568d.setVisibility(8);
            this.f41571g.setVisibility(8);
        }
        if (m44960p()) {
            this.f41572h.setVisibility(0);
            this.f41572h.setData(Arrays.asList("AM", "PM"));
        }
    }
}
