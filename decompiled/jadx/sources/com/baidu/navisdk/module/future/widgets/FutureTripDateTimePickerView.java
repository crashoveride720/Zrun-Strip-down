package com.baidu.navisdk.module.future.widgets;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.future.C5078a;
import com.baidu.navisdk.module.future.controller.C5079a;
import com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FutureTripDateTimePickerView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private View f24545a;

    /* JADX INFO: renamed from: b */
    private BNRRNumberPickerView f24546b;

    /* JADX INFO: renamed from: c */
    private BNRRNumberPickerView f24547c;

    /* JADX INFO: renamed from: d */
    private BNRRNumberPickerView f24548d;

    /* JADX INFO: renamed from: e */
    private TextView f24549e;

    /* JADX INFO: renamed from: f */
    private TextView f24550f;

    /* JADX INFO: renamed from: g */
    private String[] f24551g;

    /* JADX INFO: renamed from: h */
    private InterfaceC5094h f24552h;

    /* JADX INFO: renamed from: i */
    private Object f24553i;

    /* JADX INFO: renamed from: j */
    private int f24554j;

    /* JADX INFO: renamed from: k */
    private int f24555k;

    /* JADX INFO: renamed from: l */
    private int f24556l;

    /* JADX INFO: renamed from: m */
    private TextView f24557m;

    /* JADX INFO: renamed from: n */
    private int f24558n;

    /* JADX INFO: renamed from: o */
    private Date f24559o;

    /* JADX INFO: renamed from: p */
    private Date f24560p;

    /* JADX INFO: renamed from: q */
    private int f24561q;

    /* JADX INFO: renamed from: r */
    private BNRRNumberPickerView.OnValueChangeListener f24562r;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$a */
    public class C5087a implements BNRRNumberPickerView.OnValueChangeListener {
        public C5087a() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListener
        public void onValueChange(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            int i12;
            synchronized (FutureTripDateTimePickerView.this.f24553i) {
                try {
                    int id2 = bNRRNumberPickerView.getId();
                    if (id2 == C4662R.id.bus_np_date) {
                        FutureTripDateTimePickerView.this.f24554j = i11;
                        i12 = 0;
                    } else if (id2 == C4662R.id.bus_np_hour) {
                        FutureTripDateTimePickerView.this.f24555k = i11;
                        i12 = 1;
                    } else if (id2 == C4662R.id.bus_np_minute) {
                        FutureTripDateTimePickerView.this.f24556l = i11;
                        i12 = 2;
                    } else {
                        i12 = -1;
                    }
                    FutureTripDateTimePickerView.this.m23406b();
                    FutureTripDateTimePickerView.this.m23401a(i12, true);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$b */
    public class ViewOnTouchListenerC5088b implements View.OnTouchListener {
        public ViewOnTouchListenerC5088b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$c */
    public class ViewOnClickListenerC5089c implements View.OnClickListener {
        public ViewOnClickListenerC5089c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FutureTripDateTimePickerView.this.f24552h != null) {
                Date curSelectTime = FutureTripDateTimePickerView.this.getCurSelectTime();
                FutureTripDateTimePickerView.this.f24552h.m23418a(FutureTripDateTimePickerView.this.m23398a(curSelectTime), curSelectTime, FutureTripDateTimePickerView.this.f24558n, FutureTripDateTimePickerView.this.f24554j, FutureTripDateTimePickerView.this.f24555k, FutureTripDateTimePickerView.this.f24556l);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$d */
    public class ViewOnClickListenerC5090d implements View.OnClickListener {
        public ViewOnClickListenerC5090d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FutureTripDateTimePickerView.this.f24552h != null) {
                Date curSelectTime = FutureTripDateTimePickerView.this.getCurSelectTime();
                FutureTripDateTimePickerView.this.f24552h.m23419b(FutureTripDateTimePickerView.this.m23398a(curSelectTime), curSelectTime, FutureTripDateTimePickerView.this.f24558n, FutureTripDateTimePickerView.this.f24554j, FutureTripDateTimePickerView.this.f24555k, FutureTripDateTimePickerView.this.f24556l);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$e */
    public class C5091e implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5091e() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            boolean z10 = LogUtil.LOGGABLE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$f */
    public class C5092f implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5092f() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            boolean z10 = LogUtil.LOGGABLE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$g */
    public class C5093g implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5093g() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            boolean z10 = LogUtil.LOGGABLE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.future.widgets.FutureTripDateTimePickerView$h */
    public interface InterfaceC5094h {
        /* JADX INFO: renamed from: a */
        void m23418a(String str, Date date, int... iArr);

        /* JADX INFO: renamed from: b */
        void m23419b(String str, Date date, int... iArr);
    }

    public FutureTripDateTimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24553i = new Object();
        this.f24555k = -1;
        this.f24556l = -1;
        this.f24562r = new C5087a();
        m23399a();
    }

    /* JADX INFO: renamed from: a */
    private void m23399a() {
        this.f24545a = LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        m23417a((View) this);
        this.f24545a.setOnTouchListener(new ViewOnTouchListenerC5088b());
        this.f24557m = (TextView) this.f24545a.findViewById(C4662R.id.title);
        BNRRNumberPickerView bNRRNumberPickerView = (BNRRNumberPickerView) this.f24545a.findViewById(C4662R.id.bus_np_date);
        this.f24546b = bNRRNumberPickerView;
        bNRRNumberPickerView.setTag("-date-");
        BNRRNumberPickerView bNRRNumberPickerView2 = (BNRRNumberPickerView) this.f24545a.findViewById(C4662R.id.bus_np_hour);
        this.f24547c = bNRRNumberPickerView2;
        bNRRNumberPickerView2.setTag("-hour-");
        BNRRNumberPickerView bNRRNumberPickerView3 = (BNRRNumberPickerView) this.f24545a.findViewById(C4662R.id.bus_np_minute);
        this.f24548d = bNRRNumberPickerView3;
        bNRRNumberPickerView3.setTag("-minute-");
        this.f24549e = (TextView) this.f24545a.findViewById(C4662R.id.bus_tv_time_cancel_btn);
        this.f24550f = (TextView) this.f24545a.findViewById(C4662R.id.bus_tv_time_ok_btn);
        this.f24549e.setOnClickListener(new ViewOnClickListenerC5089c());
        this.f24550f.setOnClickListener(new ViewOnClickListenerC5090d());
        this.f24546b.setOnValueChangedListener(this.f24562r);
        this.f24546b.setOnValueChangeListenerInScrolling(new C5091e());
        this.f24547c.setOnValueChangedListener(this.f24562r);
        this.f24547c.setOnValueChangeListenerInScrolling(new C5092f());
        this.f24551g = new String[4];
        this.f24548d.setOnValueChangedListener(this.f24562r);
        this.f24548d.setOnValueChangeListenerInScrolling(new C5093g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m23406b() {
        int iM23369a = C5079a.m23369a(new Date(), this.f24559o);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "setIgnoreStartIndex,mDefaultValidDate:" + C5079a.m23370a(this.f24559o));
            LogUtil.m37974e("DateTimePickerView", "setIgnoreStartIndex,cur:" + C5079a.m23370a(new Date()));
            LogUtil.m37974e("DateTimePickerView", "setIgnoreStartIndex,mCurSelDateIndex:" + this.f24554j + ",targetDateIndex:" + iM23369a);
        }
        this.f24546b.setIgnoreStartIndex(iM23369a);
        if (this.f24554j > iM23369a) {
            this.f24548d.setIgnoreStartIndex(-1);
            this.f24547c.setIgnoreStartIndex(-1);
        } else {
            m23409c();
        }
        this.f24546b.invalidate();
        this.f24547c.invalidate();
        this.f24548d.invalidate();
    }

    /* JADX INFO: renamed from: c */
    private void m23409c() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.f24559o);
        int i10 = calendar.get(11);
        int i11 = calendar.get(12) / 15;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "setIgnoreStartIndexSpecial,hourIndex:" + i10 + ",minuteIndex:" + i11);
        }
        this.f24547c.setIgnoreStartIndex(i10);
        int i12 = this.f24555k;
        BNRRNumberPickerView bNRRNumberPickerView = this.f24548d;
        if (i12 > i10) {
            bNRRNumberPickerView.setIgnoreStartIndex(-1);
        } else {
            bNRRNumberPickerView.setIgnoreStartIndex(i11);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m23411d() {
        this.f24551g = new String[4];
        for (int i10 = 0; i10 < 4; i10++) {
            this.f24551g[i10] = m23396a(i10 * 15);
        }
        this.f24548d.resetDisplayValues();
        this.f24548d.setMinValue(0);
        this.f24548d.setDisplayedValues(this.f24551g);
        this.f24548d.setMaxValue(3);
        this.f24548d.postInvalidate();
    }

    /* JADX INFO: renamed from: e */
    private void m23412e() {
        int iM23371b = C5079a.m23371b(this.f24560p);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(m23396a(i10 * 15));
        }
        arrayList.add((iM23371b / 15) + 1, m23396a(iM23371b));
        this.f24551g = new String[5];
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            this.f24551g[i11] = (String) arrayList.get(i11);
        }
        this.f24548d.resetDisplayValues();
        this.f24548d.setMinValue(0);
        this.f24548d.setDisplayedValues(this.f24551g);
        this.f24548d.setMaxValue(4);
        this.f24548d.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Date getCurSelectTime() {
        int i10 = this.f24554j;
        if (i10 < 0) {
            return new Date();
        }
        if (i10 < 0 || i10 >= 24) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, this.f24554j);
        int i11 = this.f24555k;
        int i12 = 0;
        if (i11 < 0) {
            i11 = 0;
        }
        calendar.set(11, i11);
        calendar.set(13, 0);
        calendar.set(14, 0);
        int i13 = this.f24556l;
        if (i13 >= 0) {
            String[] strArr = this.f24551g;
            if (strArr.length > i13) {
                i12 = Integer.parseInt(strArr[i13]);
            }
        }
        calendar.set(12, i12);
        return calendar.getTime();
    }

    /* JADX INFO: renamed from: a */
    public abstract View m23417a(View view);

    public abstract int getLayoutId();

    public void setCurShowingDate(Date date) {
        if (LogUtil.LOGGABLE && C5078a.f24529a) {
            LogUtil.m37974e("DateTimePickerView", "setCurShowingDate,date:" + C5079a.m23370a(date));
        }
        this.f24560p = date;
    }

    public void setDefaultValidDate(Date date) {
        if (LogUtil.LOGGABLE && C5078a.f24529a) {
            LogUtil.m37974e("DateTimePickerView", "setDefaultValidDate,date:" + C5079a.m23370a(date));
        }
        this.f24559o = date;
    }

    public void setEntryType(int i10) {
        this.f24558n = i10;
    }

    public void setFunctionBtnListener(InterfaceC5094h interfaceC5094h) {
        this.f24552h = interfaceC5094h;
    }

    public FutureTripDateTimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f24553i = new Object();
        this.f24555k = -1;
        this.f24556l = -1;
        this.f24562r = new C5087a();
        m23399a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m23398a(Date date) {
        return date != null ? (String) DateFormat.format("yyyy年MM月dd日 HH:mm", date.getTime()) : "";
    }

    /* JADX INFO: renamed from: a */
    private String m23396a(int i10) {
        if (i10 < 10) {
            return "0" + i10;
        }
        return "" + i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23401a(int i10, boolean z10) {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        if (this.f24561q == 0) {
            m23403a(z10, calendar, this.f24559o);
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(this.f24560p);
        int i11 = calendar2.get(11);
        int i12 = (calendar2.get(12) / 15) + 1;
        if (calendar2.get(6) - calendar.get(6) == this.f24554j && i11 == this.f24555k) {
            if (this.f24551g.length == 4) {
                m23412e();
                if (i10 != 2) {
                    BNRRNumberPickerView bNRRNumberPickerView = this.f24548d;
                    bNRRNumberPickerView.smoothScrollToValueQuick(bNRRNumberPickerView.getValue(), i12, false, true);
                }
            }
            m23403a(z10, calendar, this.f24559o);
            return;
        }
        if (this.f24551g.length > 4) {
            m23411d();
            m23400a(this.f24554j, this.f24555k, 0);
        }
        m23403a(z10, calendar, this.f24559o);
    }

    /* JADX INFO: renamed from: a */
    private void m23403a(boolean z10, Calendar calendar, Date date) {
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        int i10 = calendar2.get(11);
        int i11 = calendar2.get(12) / 15;
        int i12 = calendar2.get(6) - calendar.get(6);
        if (this.f24554j < i12) {
            BNRRNumberPickerView bNRRNumberPickerView = this.f24546b;
            bNRRNumberPickerView.smoothScrollToValueQuick(bNRRNumberPickerView.getValue(), i12, z10, true);
        }
        if (this.f24554j <= i12 && this.f24555k < i10) {
            BNRRNumberPickerView bNRRNumberPickerView2 = this.f24547c;
            bNRRNumberPickerView2.smoothScrollToValueQuick(bNRRNumberPickerView2.getValue(), i10, z10, true);
        }
        if (this.f24554j > i12 || this.f24555k > i10 || this.f24556l >= i11) {
            return;
        }
        BNRRNumberPickerView bNRRNumberPickerView3 = this.f24548d;
        bNRRNumberPickerView3.smoothScrollToValueQuick(bNRRNumberPickerView3.getValue(), i11, z10, true);
    }

    /* JADX INFO: renamed from: a */
    private void m23400a(int i10, int i11, int i12) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "selectIndexDirectly,dateIndex:" + i10 + ",hourIndex:" + i11 + ",minuteIndex:" + i12);
        }
        this.f24546b.setValue(i10);
        this.f24547c.setValue(i11);
        this.f24548d.setValue(i12);
        this.f24554j = i10;
        this.f24555k = i11;
        this.f24556l = i12;
        this.f24546b.postInvalidate();
        this.f24547c.postInvalidate();
        this.f24548d.postInvalidate();
    }
}
