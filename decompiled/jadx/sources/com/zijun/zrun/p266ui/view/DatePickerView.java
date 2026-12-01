package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.DatePickerView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes5.dex */
public final class DatePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: F */
    public static final C12868a f72739F = new C12868a(null);

    /* JADX INFO: renamed from: A */
    public final Calendar f72740A;

    /* JADX INFO: renamed from: B */
    public final SimpleDateFormat f72741B;

    /* JADX INFO: renamed from: C */
    public final SimpleDateFormat f72742C;

    /* JADX INFO: renamed from: D */
    public final SimpleDateFormat f72743D;

    /* JADX INFO: renamed from: E */
    public InterfaceC12869b f72744E;

    /* JADX INFO: renamed from: v */
    public final TextView f72745v;

    /* JADX INFO: renamed from: w */
    public final ImageView f72746w;

    /* JADX INFO: renamed from: x */
    public final ImageView f72747x;

    /* JADX INFO: renamed from: y */
    public int f72748y;

    /* JADX INFO: renamed from: z */
    public final Calendar f72749z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.DatePickerView$b */
    public interface InterfaceC12869b {
        /* JADX INFO: renamed from: a */
        void mo69610a(Date date, int i10, Date date2, Date date3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72749z = Calendar.getInstance();
        this.f72740A = Calendar.getInstance();
        this.f72741B = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        this.f72742C = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        this.f72743D = new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_date_picker, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.tv_date);
        viewFindViewById.getClass();
        TextView textView = (TextView) viewFindViewById;
        this.f72745v = textView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.iv_previous);
        viewFindViewById2.getClass();
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f72746w = imageView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.iv_next);
        viewFindViewById3.getClass();
        ImageView imageView2 = (ImageView) viewFindViewById3;
        this.f72747x = imageView2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DatePickerView, i10, 0);
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.DatePickerView_dateTextColor, getResources().getColor(R.color.font_color_2));
        setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.DatePickerView_dateBackground, getResources().getColor(R.color.card_bg_color)));
        typedArrayObtainStyledAttributes.recycle();
        textView.setTextColor(color);
        int color2 = getResources().getColor(R.color.font_color_2);
        imageView.setColorFilter(color2);
        imageView2.setColorFilter(color2);
        m69607n();
        m69609p();
    }

    /* JADX INFO: renamed from: b */
    public static void m69600b(DatePickerView datePickerView, View view) {
        datePickerView.m69604k();
    }

    /* JADX INFO: renamed from: c */
    public static void m69601c(DatePickerView datePickerView, View view) {
        datePickerView.m69605l();
    }

    public final Date getSelectedDate() {
        Date time = this.f72749z.getTime();
        time.getClass();
        return time;
    }

    public final C20232n<Date, Date> getSelectedDateRange() {
        int i10 = this.f72748y;
        if (i10 == 0) {
            return new C20232n<>(this.f72749z.getTime(), this.f72749z.getTime());
        }
        if (i10 == 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.f72749z.getTimeInMillis());
            calendar.set(7, 2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
            calendar2.add(5, 6);
            Calendar calendar3 = Calendar.getInstance();
            if (calendar2.after(calendar3)) {
                calendar2.setTimeInMillis(calendar3.getTimeInMillis());
            }
            return new C20232n<>(calendar.getTime(), calendar2.getTime());
        }
        if (i10 != 2) {
            return new C20232n<>(this.f72749z.getTime(), this.f72749z.getTime());
        }
        Calendar calendar4 = Calendar.getInstance();
        calendar4.setTimeInMillis(this.f72749z.getTimeInMillis());
        calendar4.set(5, 1);
        Calendar calendar5 = Calendar.getInstance();
        calendar5.setTimeInMillis(calendar4.getTimeInMillis());
        calendar5.add(2, 1);
        calendar5.add(5, -1);
        Calendar calendar6 = Calendar.getInstance();
        if (calendar5.after(calendar6)) {
            calendar5.setTimeInMillis(calendar6.getTimeInMillis());
        }
        return new C20232n<>(calendar4.getTime(), calendar5.getTime());
    }

    /* JADX INFO: renamed from: i */
    public final boolean m69602i() {
        boolean zM69603j;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.f72749z.getTimeInMillis());
        int i10 = this.f72748y;
        if (i10 == 0) {
            calendar.add(5, 1);
            zM69603j = m69603j(calendar);
        } else if (i10 == 1) {
            calendar.add(3, 1);
            calendar.set(7, 2);
            zM69603j = m69603j(calendar);
        } else {
            if (i10 != 2) {
                return false;
            }
            calendar.add(2, 1);
            calendar.set(5, 1);
            zM69603j = m69603j(calendar);
        }
        return !zM69603j;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m69603j(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.after(calendar2);
    }

    /* JADX INFO: renamed from: k */
    public final void m69604k() {
        if (m69602i()) {
            int i10 = this.f72748y;
            if (i10 == 0) {
                this.f72749z.add(5, 1);
            } else if (i10 == 1) {
                this.f72749z.add(3, 1);
            } else if (i10 == 2) {
                this.f72749z.add(2, 1);
            }
            m69609p();
            m69606m();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m69605l() {
        int i10 = this.f72748y;
        if (i10 == 0) {
            this.f72749z.add(5, -1);
        } else if (i10 == 1) {
            this.f72749z.add(3, -1);
        } else if (i10 == 2) {
            this.f72749z.add(2, -1);
        }
        m69609p();
        m69606m();
    }

    /* JADX INFO: renamed from: m */
    public final void m69606m() {
        InterfaceC12869b interfaceC12869b = this.f72744E;
        if (interfaceC12869b != null) {
            Date time = this.f72749z.getTime();
            time.getClass();
            interfaceC12869b.mo69610a(time, this.f72748y, getSelectedDateRange().m95608c(), getSelectedDateRange().m95609d());
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m69607n() {
        this.f72746w.setOnClickListener(new View.OnClickListener() { // from class: rn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DatePickerView.m69601c(this.f93307a, view);
            }
        });
        this.f72747x.setOnClickListener(new View.OnClickListener() { // from class: rn.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DatePickerView.m69600b(this.f93308a, view);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m69608o() {
        this.f72746w.setEnabled(true);
        this.f72746w.setAlpha(1.0f);
        this.f72747x.setEnabled(m69602i());
        this.f72747x.setAlpha(m69602i() ? 1.0f : 0.5f);
    }

    /* JADX INFO: renamed from: p */
    public final void m69609p() {
        int i10 = this.f72748y;
        if (i10 == 0) {
            this.f72745v.setText(this.f72741B.format(this.f72749z.getTime()));
        } else if (i10 == 1) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.f72749z.getTimeInMillis());
            calendar.set(7, 2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
            calendar2.add(5, 6);
            Calendar calendar3 = Calendar.getInstance();
            if (calendar2.after(calendar3)) {
                calendar2.setTimeInMillis(calendar3.getTimeInMillis());
            }
            TextView textView = this.f72745v;
            String str = this.f72742C.format(calendar.getTime());
            String str2 = this.f72742C.format(calendar2.getTime());
            str2.getClass();
            textView.setText(str + " ~ " + str2.substring(8));
        } else if (i10 == 2) {
            Calendar calendar4 = Calendar.getInstance();
            calendar4.setTimeInMillis(this.f72749z.getTimeInMillis());
            calendar4.set(5, 1);
            Calendar calendar5 = Calendar.getInstance();
            calendar5.setTimeInMillis(calendar4.getTimeInMillis());
            calendar5.add(2, 1);
            calendar5.add(5, -1);
            Calendar calendar6 = Calendar.getInstance();
            if (calendar5.after(calendar6)) {
                calendar5.setTimeInMillis(calendar6.getTimeInMillis());
            }
            this.f72745v.setText(this.f72743D.format(this.f72749z.getTime()));
        }
        m69608o();
    }

    public final void setDateTextColor(int i10) {
        this.f72745v.setTextColor(i10);
    }

    public final void setMode(int i10) {
        if (i10 < 0 || i10 >= 3) {
            return;
        }
        this.f72748y = i10;
        m69609p();
    }

    public final void setOnDateChangeListener(InterfaceC12869b interfaceC12869b) {
        interfaceC12869b.getClass();
        this.f72744E = interfaceC12869b;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.DatePickerView$a */
    public static final class C12868a {
        public /* synthetic */ C12868a(C15509j c15509j) {
            this();
        }

        public C12868a() {
        }
    }

    public /* synthetic */ DatePickerView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DatePickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
