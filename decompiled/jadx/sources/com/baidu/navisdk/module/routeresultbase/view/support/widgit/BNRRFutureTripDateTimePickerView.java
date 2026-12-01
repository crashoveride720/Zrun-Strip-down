package com.baidu.navisdk.module.routeresultbase.view.support.widgit;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
public class BNRRFutureTripDateTimePickerView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private View f26002a;

    /* JADX INFO: renamed from: b */
    private BNRRNumberPickerView f26003b;

    /* JADX INFO: renamed from: c */
    private BNRRNumberPickerView f26004c;

    /* JADX INFO: renamed from: d */
    private BNRRNumberPickerView f26005d;

    /* JADX INFO: renamed from: e */
    private TextView f26006e;

    /* JADX INFO: renamed from: f */
    private TextView f26007f;

    /* JADX INFO: renamed from: g */
    private String[] f26008g;

    /* JADX INFO: renamed from: h */
    private String[] f26009h;

    /* JADX INFO: renamed from: i */
    private String[] f26010i;

    /* JADX INFO: renamed from: j */
    private InterfaceC5330h f26011j;

    /* JADX INFO: renamed from: k */
    private Object f26012k;

    /* JADX INFO: renamed from: l */
    private int f26013l;

    /* JADX INFO: renamed from: m */
    private int f26014m;

    /* JADX INFO: renamed from: n */
    private int f26015n;

    /* JADX INFO: renamed from: o */
    private BNRRNumberPickerView.OnValueChangeListener f26016o;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$a */
    public class C5323a implements BNRRNumberPickerView.OnValueChangeListener {
        public C5323a() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListener
        public void onValueChange(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            synchronized (BNRRFutureTripDateTimePickerView.this.f26012k) {
                try {
                    int id2 = bNRRNumberPickerView.getId();
                    if (id2 == C4662R.id.bus_np_date) {
                        BNRRFutureTripDateTimePickerView.this.f26013l = i11;
                    } else if (id2 == C4662R.id.bus_np_hour) {
                        BNRRFutureTripDateTimePickerView.this.f26014m = i11;
                    } else if (id2 == C4662R.id.bus_np_minute) {
                        BNRRFutureTripDateTimePickerView.this.f26015n = i11;
                    }
                    BNRRFutureTripDateTimePickerView.this.m25422d();
                    BNRRFutureTripDateTimePickerView.this.m25414a(true);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$b */
    public class ViewOnTouchListenerC5324b implements View.OnTouchListener {
        public ViewOnTouchListenerC5324b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$c */
    public class ViewOnClickListenerC5325c implements View.OnClickListener {
        public ViewOnClickListenerC5325c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BNRRFutureTripDateTimePickerView.this.f26011j != null) {
                String timeStr = BNRRFutureTripDateTimePickerView.this.getTimeStr();
                BNRRFutureTripDateTimePickerView.this.f26011j.m25432a(timeStr, BNRRFutureTripDateTimePickerView.m25409a(timeStr), BNRRFutureTripDateTimePickerView.this.f26013l, BNRRFutureTripDateTimePickerView.this.f26014m, BNRRFutureTripDateTimePickerView.this.f26015n);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$d */
    public class ViewOnClickListenerC5326d implements View.OnClickListener {
        public ViewOnClickListenerC5326d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BNRRFutureTripDateTimePickerView.this.f26011j != null) {
                String timeStr = BNRRFutureTripDateTimePickerView.this.getTimeStr();
                BNRRFutureTripDateTimePickerView.this.f26011j.m25433b(timeStr, BNRRFutureTripDateTimePickerView.m25409a(timeStr), BNRRFutureTripDateTimePickerView.this.f26013l, BNRRFutureTripDateTimePickerView.this.f26014m, BNRRFutureTripDateTimePickerView.this.f26015n);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$e */
    public class C5327e implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5327e() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DateTimePickerView", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$f */
    public class C5328f implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5328f() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DateTimePickerView", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$g */
    public class C5329g implements BNRRNumberPickerView.OnValueChangeListenerInScrolling {
        public C5329g() {
        }

        @Override // com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView.OnValueChangeListenerInScrolling
        public void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("DateTimePickerView", "");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.widgit.BNRRFutureTripDateTimePickerView$h */
    public interface InterfaceC5330h {
        /* JADX INFO: renamed from: a */
        void m25432a(String str, Date date, int... iArr);

        /* JADX INFO: renamed from: b */
        void m25433b(String str, Date date, int... iArr);
    }

    public BNRRFutureTripDateTimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26012k = new Object();
        this.f26014m = -1;
        this.f26015n = -1;
        this.f26016o = new C5323a();
        m25420c();
    }

    /* JADX INFO: renamed from: b */
    private void m25417b() {
        m25431a(false, false, false);
    }

    /* JADX INFO: renamed from: c */
    private void m25420c() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_future_trip_date_time_picker_layout, this);
        this.f26002a = viewInflate;
        viewInflate.setOnTouchListener(new ViewOnTouchListenerC5324b());
        BNRRNumberPickerView bNRRNumberPickerView = (BNRRNumberPickerView) this.f26002a.findViewById(C4662R.id.bus_np_date);
        this.f26003b = bNRRNumberPickerView;
        bNRRNumberPickerView.setTag("-date-");
        BNRRNumberPickerView bNRRNumberPickerView2 = (BNRRNumberPickerView) this.f26002a.findViewById(C4662R.id.bus_np_hour);
        this.f26004c = bNRRNumberPickerView2;
        bNRRNumberPickerView2.setTag("-hour-");
        BNRRNumberPickerView bNRRNumberPickerView3 = (BNRRNumberPickerView) this.f26002a.findViewById(C4662R.id.bus_np_minute);
        this.f26005d = bNRRNumberPickerView3;
        bNRRNumberPickerView3.setTag("-minute-");
        this.f26006e = (TextView) this.f26002a.findViewById(C4662R.id.bus_tv_time_cancel_btn);
        this.f26007f = (TextView) this.f26002a.findViewById(C4662R.id.bus_tv_time_ok_btn);
        this.f26006e.setOnClickListener(new ViewOnClickListenerC5325c());
        this.f26007f.setOnClickListener(new ViewOnClickListenerC5326d());
        this.f26008g = new String[7];
        this.f26003b.setOnValueChangedListener(this.f26016o);
        this.f26003b.setOnValueChangeListenerInScrolling(new C5327e());
        this.f26009h = new String[24];
        this.f26004c.setOnValueChangedListener(this.f26016o);
        this.f26004c.setOnValueChangeListenerInScrolling(new C5328f());
        this.f26010i = new String[4];
        this.f26005d.setOnValueChangedListener(this.f26016o);
        this.f26005d.setOnValueChangeListenerInScrolling(new C5329g());
        m25430a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m25422d() {
        if (this.f26008g[this.f26013l].contains("今天")) {
            m25423e();
            this.f26004c.invalidate();
            this.f26005d.invalidate();
            this.f26003b.invalidate();
            return;
        }
        this.f26004c.setIgnoreStartIndex(-1);
        this.f26005d.setIgnoreStartIndex(-1);
        this.f26004c.invalidate();
        this.f26005d.invalidate();
    }

    /* JADX INFO: renamed from: e */
    private void m25423e() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Date dateM25410a = m25410a(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(dateM25410a);
        int i10 = calendar2.get(6) - calendar.get(6);
        int i11 = calendar2.get(11);
        int i12 = calendar2.get(12) / 15;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "setIgnoreStartIndex,dateIndex:" + i10 + ",hourIndex:" + i11 + ",minuteIndex:" + i12);
        }
        this.f26003b.setIgnoreStartIndex(i10);
        this.f26004c.setIgnoreStartIndex(i11);
        int i13 = this.f26014m;
        BNRRNumberPickerView bNRRNumberPickerView = this.f26005d;
        if (i13 > i11) {
            bNRRNumberPickerView.setIgnoreStartIndex(-1);
        } else {
            bNRRNumberPickerView.setIgnoreStartIndex(i12);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m25426f() {
        Calendar calendar = Calendar.getInstance();
        String str = (String) DateFormat.format("MM月dd日 E", calendar.getTimeInMillis());
        Date date = new Date();
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(date);
        gregorianCalendar.add(5, 1);
        String str2 = (String) DateFormat.format("MM月dd日 E", gregorianCalendar.getTimeInMillis());
        for (int i10 = 0; i10 < 7; i10++) {
            String str3 = (String) DateFormat.format("MM月dd日 E", calendar);
            if (TextUtils.equals(str3, str)) {
                String str4 = (String) DateFormat.format("E", calendar);
                this.f26008g[i10] = "今天 " + str4;
            } else if (TextUtils.equals(str3, str2)) {
                String str5 = (String) DateFormat.format("E", calendar);
                this.f26008g[i10] = "明天 " + str5;
            } else {
                this.f26008g[i10] = str3;
            }
            calendar.add(6, 1);
        }
        this.f26003b.setDisplayedValues(this.f26008g);
        this.f26003b.setMinValue(0);
        this.f26003b.setMaxValue(6);
        this.f26003b.postInvalidate();
    }

    /* JADX INFO: renamed from: g */
    private void m25428g() {
        for (int i10 = 0; i10 < 24; i10++) {
            this.f26009h[i10] = m25408a(i10);
        }
        this.f26004c.setDisplayedValues(this.f26009h);
        this.f26004c.setMinValue(0);
        this.f26004c.setMaxValue(23);
        this.f26004c.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getTimeStr() {
        int i10 = this.f26013l;
        if (i10 < 0) {
            return (String) DateFormat.format("yyyy年MM月dd日 HH:mm", System.currentTimeMillis());
        }
        if (i10 < 0 || i10 >= 24) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, this.f26013l);
        String str = (String) DateFormat.format("yyyy年MM月dd日", calendar.getTimeInMillis());
        int i11 = this.f26014m;
        String strM25408a = i11 < 0 ? "00" : m25408a(i11);
        int i12 = this.f26015n;
        String str2 = str + " " + strM25408a + SystemInfoUtil.COLON + (i12 >= 0 ? m25408a(i12 * 15) : "00");
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "getTimeStr,finalStr:".concat(str2));
        }
        return str2;
    }

    /* JADX INFO: renamed from: h */
    private void m25429h() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f26010i[i10] = m25408a(i10 * 15);
        }
        this.f26005d.setDisplayedValues(this.f26010i);
        this.f26005d.setMinValue(0);
        this.f26005d.setMaxValue(3);
        this.f26005d.postInvalidate();
    }

    /* JADX INFO: renamed from: a */
    public void m25431a(boolean z10, boolean z11, boolean z12) {
        Calendar calendar = Calendar.getInstance();
        int i10 = calendar.get(11);
        int i11 = calendar.get(12);
        int i12 = (this.f26014m * 60) + (this.f26015n * 15);
        int i13 = (i10 * 60) + i11;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("DateTimePickerView", "setCurTimeOnTodaySelected，curHour:" + i10 + ",curMinute:" + i11);
            LogUtil.m37974e("DateTimePickerView", "setCurTimeOnTodaySelected，mCurSelHourIndex:" + this.f26014m + ",mCurSelMinuteIndex:" + this.f26015n);
            LogUtil.m37974e("DateTimePickerView", "setCurTimeOnTodaySelected，realMinutesCount:" + i13 + ",panelMinutesCount:" + i12);
        }
        if (z12) {
            if (i12 >= i13 && i12 - i13 < 15 && this.f26013l == 0) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("DateTimePickerView", "setCurTimeOnTodaySelected，time valid,just return ");
                    return;
                }
                return;
            }
        } else if (i12 > i13 && this.f26014m >= 0 && this.f26015n >= 0) {
            return;
        }
        int i14 = 1;
        int i15 = 0;
        if (i11 > 15) {
            if (i11 <= 30) {
                i14 = 2;
            } else if (i11 <= 45) {
                i14 = 3;
            } else if (this.f26009h[i10].equalsIgnoreCase("23")) {
                i10 = 0;
            } else {
                i10++;
                i14 = 0;
            }
            i15 = i14;
            i14 = 0;
        } else {
            i15 = i14;
            i14 = 0;
        }
        if (z11) {
            m25411a(i14, i10, i15);
        } else {
            m25412a(i14, i10, i15, z10);
        }
    }

    public void setFunctionBtnListener(InterfaceC5330h interfaceC5330h) {
        this.f26011j = interfaceC5330h;
    }

    public BNRRFutureTripDateTimePickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26012k = new Object();
        this.f26014m = -1;
        this.f26015n = -1;
        this.f26016o = new C5323a();
        m25420c();
    }

    /* JADX INFO: renamed from: a */
    public static Date m25409a(String str) {
        return new SimpleDateFormat("yyyy年MM月dd日 HH:mm").parse(str, new ParsePosition(0));
    }

    /* JADX WARN: Code duplicated, block: B:5:0x002d A[PHI: r5
      0x002d: PHI (r5v3 int) = (r5v2 int), (r5v1 int) binds: [B:12:0x003b, B:4:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static Date m25410a(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.get(1);
        calendar.get(2);
        calendar.get(5);
        calendar.get(11);
        int i10 = calendar.get(12);
        calendar.get(13);
        int i11 = 0;
        calendar.set(13, 0);
        int i12 = 15;
        if (i10 >= 0 && i10 < 15) {
            i11 = i12;
        } else if (i10 < 15 || i10 >= 30) {
            if (i10 >= 30) {
                i12 = 45;
                if (i10 < 45) {
                    i11 = i12;
                }
            }
            calendar.add(11, 1);
        } else {
            i11 = 30;
        }
        calendar.set(12, i11);
        Date date2 = new Date(calendar.getTimeInMillis());
        if (LogUtil.LOGGABLE) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            LogUtil.m37974e("DateTimePickerView", "change,dateIn:" + simpleDateFormat.format(date) + ",dateOut:" + simpleDateFormat.format(date2));
        }
        return date2;
    }

    /* JADX INFO: renamed from: a */
    private String m25408a(int i10) {
        if (i10 < 10) {
            return "0" + i10;
        }
        return "" + i10;
    }

    /* JADX INFO: renamed from: a */
    public void m25430a() {
        m25426f();
        m25429h();
        m25428g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25414a(boolean z10) {
        if (this.f26013l <= 0) {
            m25417b();
            return;
        }
        if (this.f26014m < 0) {
            BNRRNumberPickerView bNRRNumberPickerView = this.f26004c;
            bNRRNumberPickerView.smoothScrollToValueQuick(bNRRNumberPickerView.getValue(), 0, z10, true);
        }
        if (this.f26015n < 0) {
            BNRRNumberPickerView bNRRNumberPickerView2 = this.f26005d;
            bNRRNumberPickerView2.smoothScrollToValueQuick(bNRRNumberPickerView2.getValue(), 0, z10, true);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25411a(int i10, int i11, int i12) {
        this.f26003b.setValue(i10);
        this.f26004c.setValue(i11);
        this.f26005d.setValue(i12);
        this.f26013l = i10;
        this.f26014m = i11;
        this.f26015n = i12;
        this.f26003b.postInvalidate();
        this.f26004c.postInvalidate();
        this.f26005d.postInvalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m25412a(int i10, int i11, int i12, boolean z10) {
        BNRRNumberPickerView bNRRNumberPickerView = this.f26003b;
        bNRRNumberPickerView.smoothScrollToValueQuick(bNRRNumberPickerView.getValue(), i10, z10, true);
        BNRRNumberPickerView bNRRNumberPickerView2 = this.f26004c;
        bNRRNumberPickerView2.smoothScrollToValueQuick(bNRRNumberPickerView2.getValue(), i11, z10, true);
        BNRRNumberPickerView bNRRNumberPickerView3 = this.f26005d;
        bNRRNumberPickerView3.smoothScrollToValueQuick(bNRRNumberPickerView3.getValue(), i12, z10, true);
        if (z10) {
            return;
        }
        this.f26013l = i10;
        this.f26014m = i11;
        this.f26015n = i12;
    }
}
