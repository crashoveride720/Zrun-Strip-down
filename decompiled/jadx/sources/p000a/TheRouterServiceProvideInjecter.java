package p000a;

import android.content.Context;
import androidx.annotation.Keep;
import com.zijun.zrun.p266ui.WebViewActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.aiChat.AiChatActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.alarmClock.AddAlarmClockActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.alarmClock.SelectRingActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.card.CardActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.card.CardPushActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.common.WeekRepeatSelectActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.dial.CustomDialActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.interpretation.InterpretationDetailsActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.monitor.MonitorSettingActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.record.RecordListActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.record.RecordSummaryActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.device.smartRemind.RemindSettingActivity__TheRouter__Autowired;
import com.zijun.zrun.p266ui.home.DetailsDataActivity__TheRouter__Autowired;
import p583qj.C17709h;
import sj.C18498b;

/* JADX INFO: loaded from: classes.dex */
public final class TheRouterServiceProvideInjecter {

    @Keep
    public static boolean asm = true;

    /* JADX INFO: renamed from: a */
    public static final void m4a(Context context, C18498b c18498b) {
        try {
            ServiceProvider__TheRouter__1592477546.addFlowTask(context, c18498b);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            ServiceProvider__TheRouter__2086722896.addFlowTask(context, c18498b);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5b(Object obj) {
        try {
            WebViewActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            AiChatActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        try {
            AddAlarmClockActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        try {
            SelectRingActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        try {
            CardActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th6) {
            th6.printStackTrace();
        }
        try {
            CardPushActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th7) {
            th7.printStackTrace();
        }
        try {
            WeekRepeatSelectActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th8) {
            th8.printStackTrace();
        }
        try {
            CustomDialActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th9) {
            th9.printStackTrace();
        }
        try {
            InterpretationDetailsActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th10) {
            th10.printStackTrace();
        }
        try {
            MonitorSettingActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th11) {
            th11.printStackTrace();
        }
        try {
            RecordListActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th12) {
            th12.printStackTrace();
        }
        try {
            RecordSummaryActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th13) {
            th13.printStackTrace();
        }
        try {
            RemindSettingActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th14) {
            th14.printStackTrace();
        }
        try {
            DetailsDataActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th15) {
            th15.printStackTrace();
        }
        try {
            com.zijun.zrun.p266ui.view.WebViewActivity__TheRouter__Autowired.autowiredInject(obj);
        } catch (Throwable th16) {
            th16.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6c() {
        try {
            RouterMap__TheRouter__1592477546.addRoute();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            RouterMap__TheRouter__2086722896.addRoute();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7d() {
        try {
            C17709h.m86340h().privateAddInterceptor(new ServiceProvider__TheRouter__1592477546());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            C17709h.m86340h().privateAddInterceptor(new ServiceProvider__TheRouter__2086722896());
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
    }
}
