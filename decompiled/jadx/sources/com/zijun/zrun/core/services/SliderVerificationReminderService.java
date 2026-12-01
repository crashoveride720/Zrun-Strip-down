package com.zijun.zrun.core.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.zijun.zrun.R;
import com.zijun.zrun.core.services.SliderVerificationReminderService;
import com.zijun.zrun.p266ui.main.MainActivity;
import com.zijun.zrun.p266ui.main.badge.HomeBadgeActivity;
import com.zijun.zrun.p266ui.wechatverify.WeChatVerifyBridgeActivity;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p382i1.C14448n;
import p402j1.C14715a;
import p467lq.C15836a;
import p508o6.C16666h;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: loaded from: classes5.dex */
public final class SliderVerificationReminderService extends Service {

    /* JADX INFO: renamed from: a */
    public static final C12358a f69703a = new C12358a(null);

    /* JADX INFO: renamed from: b */
    public static final Handler f69704b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static C12358a.a f69705c = C12358a.a.STOPPED;

    /* JADX INFO: renamed from: d */
    public static boolean f69706d;

    /* JADX INFO: renamed from: e */
    public static volatile SliderVerificationReminderService f69707e;

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.SliderVerificationReminderService$b */
    public static final /* synthetic */ class C12359b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69715a;

        static {
            int[] iArr = new int[C12358a.a.values().length];
            try {
                iArr[C12358a.a.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C12358a.a.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C12358a.a.REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C12358a.a.PROGRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f69715a = iArr;
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m67023i(SliderVerificationReminderService sliderVerificationReminderService, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        sliderVerificationReminderService.m67026h(num);
    }

    /* JADX INFO: renamed from: j */
    public static final void m67024j(Context context) {
        f69703a.m67053v(context);
    }

    /* JADX INFO: renamed from: o */
    public static final void m67025o(Context context) {
        f69703a.m67057z(context);
    }

    /* JADX INFO: renamed from: h */
    public final void m67026h(Integer num) {
        if (f69707e == this) {
            f69707e = null;
        }
        stopForeground(true);
        f69703a.m67045n(this);
        if (num == null) {
            stopSelf();
        } else {
            stopSelfResult(num.intValue());
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m67027k() {
        int i10 = C12359b.f69715a[f69705c.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                m67030n();
                return;
            }
            if (i10 == 3) {
                m67029m();
            } else if (i10 == 4) {
                m67028l();
            } else {
                C16666h.m83504a();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m67028l() {
        C12358a c12358a = f69703a;
        startForeground(1206, c12358a.m67042k(this));
        c12358a.m67049r(this).cancel(1208);
    }

    /* JADX INFO: renamed from: m */
    public final void m67029m() {
        C12358a c12358a = f69703a;
        startForeground(1208, c12358a.m67043l(this));
        c12358a.m67049r(this).cancel(1206);
    }

    /* JADX INFO: renamed from: n */
    public final void m67030n() {
        C12358a c12358a = f69703a;
        startForeground(1206, c12358a.m67044m(this));
        c12358a.m67049r(this).cancel(1208);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f69707e = this;
        f69703a.m67046o(this);
        m67030n();
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (f69707e == this) {
            f69707e = null;
            f69703a.m67045n(this);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        f69707e = this;
        f69706d = false;
        if (C12359b.f69715a[f69705c.ordinal()] != 1) {
            m67027k();
            return 2;
        }
        m67030n();
        m67026h(Integer.valueOf(i11));
        return 2;
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.SliderVerificationReminderService$a */
    public static final class C12358a {

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.SliderVerificationReminderService$a$a */
        public enum a {
            STOPPED,
            WAITING,
            REQUIRED,
            PROGRESS;


            /* JADX INFO: renamed from: f */
            public static final /* synthetic */ InterfaceC13781a f69713f = C13782b.m73170a(m67058a());
        }

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.SliderVerificationReminderService$a$b */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f69714a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.REQUIRED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.PROGRESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f69714a = iArr;
            }
        }

        public /* synthetic */ C12358a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static void m67031a(InterfaceC16556a interfaceC16556a) {
            interfaceC16556a.invoke();
        }

        /* JADX INFO: renamed from: b */
        public static C20221e0 m67032b(a aVar, Context context) {
            Notification notificationM67043l;
            if (SliderVerificationReminderService.f69705c == a.STOPPED) {
                return C20221e0.f100007a;
            }
            SliderVerificationReminderService.f69705c = aVar;
            SliderVerificationReminderService sliderVerificationReminderService = SliderVerificationReminderService.f69707e;
            if (sliderVerificationReminderService != null) {
                sliderVerificationReminderService.m67027k();
            }
            if (!SliderVerificationReminderService.f69706d && SliderVerificationReminderService.f69707e == null) {
                C12358a c12358a = SliderVerificationReminderService.f69703a;
                context.getClass();
                c12358a.m67046o(context);
                c12358a.m67045n(context);
                int i10 = b.f69714a[aVar.ordinal()];
                if (i10 != 1) {
                    notificationM67043l = i10 != 2 ? c12358a.m67044m(context) : c12358a.m67042k(context);
                } else {
                    notificationM67043l = c12358a.m67043l(context);
                }
                c12358a.m67049r(context).notify(aVar == a.REQUIRED ? 1208 : 1206, notificationM67043l);
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: c */
        public static C20221e0 m67033c(Context context) {
            Object objM95611b;
            C12358a c12358a = SliderVerificationReminderService.f69703a;
            SliderVerificationReminderService.f69705c = a.WAITING;
            SliderVerificationReminderService sliderVerificationReminderService = SliderVerificationReminderService.f69707e;
            if (sliderVerificationReminderService != null) {
                sliderVerificationReminderService.m67027k();
                return C20221e0.f100007a;
            }
            if (SliderVerificationReminderService.f69706d) {
                return C20221e0.f100007a;
            }
            SliderVerificationReminderService.f69706d = true;
            try {
                C20233o.a aVar = C20233o.f100018b;
                C14715a.m76430k(context, new Intent(context, (Class<?>) SliderVerificationReminderService.class));
                objM95611b = C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
            }
            Throwable thM95614e = C20233o.m95614e(objM95611b);
            if (thM95614e != null) {
                SliderVerificationReminderService.f69706d = false;
                C15836a.f84054a.m80962q("SliderReminder").mo80954b("prepare failed: %s", thM95614e.getMessage());
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: d */
        public static C20221e0 m67034d(Context context) {
            C12358a c12358a = SliderVerificationReminderService.f69703a;
            SliderVerificationReminderService.f69705c = a.STOPPED;
            if (!SliderVerificationReminderService.f69706d) {
                SliderVerificationReminderService sliderVerificationReminderService = SliderVerificationReminderService.f69707e;
                if (sliderVerificationReminderService != null) {
                    SliderVerificationReminderService.m67023i(sliderVerificationReminderService, null, 1, null);
                }
                C12358a c12358a2 = SliderVerificationReminderService.f69703a;
                context.getClass();
                c12358a2.m67045n(context);
            }
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: A */
        public final void m67041A(Context context, final a aVar) {
            final Context applicationContext = context.getApplicationContext();
            m67050s(new InterfaceC16556a() { // from class: wl.e
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return SliderVerificationReminderService.C12358a.m67032b(aVar, applicationContext);
                }
            });
        }

        /* JADX INFO: renamed from: k */
        public final Notification m67042k(Context context) {
            Notification notificationM75453b = new C14448n.e(context, "wechat_slider_waiting").m75471u(R.mipmap.ic_launcher).m75460j(context.getString(R.string.notify_slider_progress_title)).m75459i(context.getString(R.string.notify_slider_progress_text)).m75458h(m67052u(context)).m75468r(true).m75470t(true).m75469s(-1).m75474x(0).m75453b();
            notificationM75453b.getClass();
            return notificationM75453b;
        }

        /* JADX INFO: renamed from: l */
        public final Notification m67043l(Context context) {
            Notification notificationM75453b = new C14448n.e(context, "wechat_slider_alert").m75471u(R.mipmap.ic_launcher).m75460j(context.getString(R.string.notify_slider_required_title)).m75459i(context.getString(R.string.notify_slider_required_text)).m75458h(m67052u(context)).m75465o(m67047p(context), true).m75456f("reminder").m75468r(true).m75455e(false).m75469s(1).m75461k(-1).m75464n(1).m75474x(0).m75453b();
            notificationM75453b.getClass();
            return notificationM75453b;
        }

        /* JADX INFO: renamed from: m */
        public final Notification m67044m(Context context) {
            Notification notificationM75453b = new C14448n.e(context, "wechat_slider_waiting").m75471u(R.mipmap.ic_launcher).m75460j(context.getString(R.string.notify_slider_waiting_title)).m75459i(context.getString(R.string.notify_slider_waiting_text)).m75458h(m67052u(context)).m75468r(true).m75470t(true).m75469s(-1).m75474x(0).m75453b();
            notificationM75453b.getClass();
            return notificationM75453b;
        }

        /* JADX INFO: renamed from: n */
        public final void m67045n(Context context) {
            NotificationManager notificationManagerM67049r = m67049r(context);
            notificationManagerM67049r.cancel(1206);
            notificationManagerM67049r.cancel(1208);
        }

        /* JADX INFO: renamed from: o */
        public final void m67046o(Context context) {
            NotificationManager notificationManagerM67049r = m67049r(context);
            NotificationChannel notificationChannel = new NotificationChannel("wechat_slider_waiting", context.getString(R.string.notify_channel_slider_waiting), 2);
            notificationChannel.setDescription(context.getString(R.string.notify_slider_waiting_text));
            notificationChannel.setShowBadge(false);
            notificationManagerM67049r.createNotificationChannel(notificationChannel);
            NotificationChannel notificationChannel2 = new NotificationChannel("wechat_slider_alert", context.getString(R.string.notify_channel_slider_alert), 4);
            notificationChannel2.setDescription(context.getString(R.string.notify_slider_required_text));
            notificationChannel2.enableVibration(true);
            notificationManagerM67049r.createNotificationChannel(notificationChannel2);
        }

        /* JADX INFO: renamed from: p */
        public final PendingIntent m67047p(Context context) {
            Intent intent = new Intent(context, (Class<?>) WeChatVerifyBridgeActivity.class);
            intent.setFlags(268435456);
            PendingIntent activity = PendingIntent.getActivity(context, 1209, intent, 201326592);
            activity.getClass();
            return activity;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m67048q() {
            return SliderVerificationReminderService.f69705c != a.STOPPED;
        }

        /* JADX INFO: renamed from: r */
        public final NotificationManager m67049r(Context context) {
            Object systemService = context.getSystemService((Class<Object>) NotificationManager.class);
            systemService.getClass();
            return (NotificationManager) systemService;
        }

        /* JADX INFO: renamed from: s */
        public final void m67050s(final InterfaceC16556a<C20221e0> interfaceC16556a) {
            if (C15526s.m79938b(Looper.myLooper(), Looper.getMainLooper())) {
                interfaceC16556a.invoke();
            } else {
                SliderVerificationReminderService.f69704b.post(new Runnable() { // from class: wl.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        SliderVerificationReminderService.C12358a.m67031a(interfaceC16556a);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public final Intent m67051t(Context context) {
            Intent intent = new Intent(context, (Class<?>) (C21275b0.f103086a.m99171i("device_type", EnumC17471d.WATCH.m85422c()) == EnumC17471d.BAJI.m85422c() ? HomeBadgeActivity.class : MainActivity.class));
            intent.setFlags(872415232);
            return intent;
        }

        /* JADX INFO: renamed from: u */
        public final PendingIntent m67052u(Context context) {
            PendingIntent activity = PendingIntent.getActivity(context, 1207, m67051t(context), 201326592);
            activity.getClass();
            return activity;
        }

        /* JADX INFO: renamed from: v */
        public final void m67053v(Context context) {
            context.getClass();
            final Context applicationContext = context.getApplicationContext();
            m67050s(new InterfaceC16556a() { // from class: wl.h
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return SliderVerificationReminderService.C12358a.m67033c(applicationContext);
                }
            });
        }

        /* JADX INFO: renamed from: w */
        public final void m67054w(Context context) {
            context.getClass();
            m67041A(context, a.WAITING);
        }

        /* JADX INFO: renamed from: x */
        public final void m67055x(Context context) {
            context.getClass();
            m67041A(context, a.PROGRESS);
        }

        /* JADX INFO: renamed from: y */
        public final void m67056y(Context context) {
            context.getClass();
            m67041A(context, a.REQUIRED);
        }

        /* JADX INFO: renamed from: z */
        public final void m67057z(Context context) {
            context.getClass();
            final Context applicationContext = context.getApplicationContext();
            m67050s(new InterfaceC16556a() { // from class: wl.f
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return SliderVerificationReminderService.C12358a.m67034d(applicationContext);
                }
            });
        }

        public C12358a() {
        }
    }
}
