package com.zijun.zrun.core.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.sport.C12841a;
import com.zijun.zrun.p266ui.sport.SportActivity;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import no.InterfaceC16573r;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p382i1.C14448n;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p710wl.C19740k;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.C20237s;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;
import p789zl.C21295i;

/* JADX INFO: loaded from: classes5.dex */
public final class SportForegroundService extends Service {

    /* JADX INFO: renamed from: e */
    public static final C12360a f69716e = new C12360a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f69717a = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97805c()));

    /* JADX INFO: renamed from: b */
    public PowerManager.WakeLock f69718b;

    /* JADX INFO: renamed from: c */
    public MediaPlayer f69719c;

    /* JADX INFO: renamed from: d */
    public long f69720d;

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.SportForegroundService$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.SportForegroundService$observeTrackingData$1", m71961f = "SportForegroundService.kt", m71962l = {184}, m71963m = "invokeSuspend")
    public static final class C12361b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69721h;

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.SportForegroundService$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.services.SportForegroundService$observeTrackingData$1$1", m71961f = "SportForegroundService.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16573r<Double, Long, Integer, InterfaceC2014e<? super C20237s<? extends Double, ? extends Long, ? extends Integer>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69723h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ double f69724i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ long f69725j;

            /* JADX INFO: renamed from: k */
            public /* synthetic */ int f69726k;

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(4, interfaceC2014e);
            }

            @Override // no.InterfaceC16573r
            /* JADX INFO: renamed from: a */
            public /* bridge */ /* synthetic */ Object mo10289a(Double d10, Long l10, Integer num, InterfaceC2014e<? super C20237s<? extends Double, ? extends Long, ? extends Integer>> interfaceC2014e) {
                return m67071j(d10.doubleValue(), l10.longValue(), num.intValue(), interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                double d10 = this.f69724i;
                long j10 = this.f69725j;
                int i10 = this.f69726k;
                C2524c.m10689f();
                if (this.f69723h == 0) {
                    C20234p.m95621b(obj);
                    return new C20237s(C13431b.m71956c(d10), C13431b.m71959f(j10), C13431b.m71958e(i10));
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }

            /* JADX INFO: renamed from: j */
            public final Object m67071j(double d10, long j10, int i10, InterfaceC2014e<? super C20237s<Double, Long, Integer>> interfaceC2014e) {
                a aVar = new a(interfaceC2014e);
                aVar.f69724i = d10;
                aVar.f69725j = j10;
                aVar.f69726k = i10;
                return aVar.invokeSuspend(C20221e0.f100007a);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.core.services.SportForegroundService$b$b */
        public static final class b<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SportForegroundService f69727a;

            public b(SportForegroundService sportForegroundService) {
                this.f69727a = sportForegroundService;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C20237s<Double, Long, Integer> c20237s, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                double dDoubleValue = c20237s.m95622a().doubleValue();
                long jLongValue = c20237s.m95623b().longValue();
                int iIntValue = c20237s.m95624c().intValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f69727a.f69720d < 5000) {
                    return C20221e0.f100007a;
                }
                this.f69727a.f69720d = jCurrentTimeMillis;
                String string = this.f69727a.getString(R.string.sport_notify_content, C19740k.m94248c(dDoubleValue), C19740k.m94249d(jLongValue), C13431b.m71958e(iIntValue));
                string.getClass();
                SportForegroundService sportForegroundService = this.f69727a;
                String string2 = sportForegroundService.getString(R.string.sport_notify_running);
                string2.getClass();
                sportForegroundService.m67064f(string2, string);
                return C20221e0.f100007a;
            }
        }

        public C12361b(InterfaceC2014e<? super C12361b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SportForegroundService.this.new C12361b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12361b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69721h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12841a c12841a = C12841a.f72396a;
                InterfaceC2026d interfaceC2026dM8703i = C2030f.m8703i(c12841a.m69373w(), c12841a.m69374x(), c12841a.m69371u(), new a(null));
                b bVar = new b(SportForegroundService.this);
                this.f69721h = 1;
                if (interfaceC2026dM8703i.mo1397a(bVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Notification m67062d(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) SportActivity.class);
        intent.addFlags(603979776);
        C20221e0 c20221e0 = C20221e0.f100007a;
        Notification notificationM75453b = new C14448n.e(this, "sport_tracking").m75471u(R.mipmap.ic_launcher).m75460j(str).m75459i(str2).m75458h(PendingIntent.getActivity(this, 0, intent, 201326592)).m75468r(true).m75470t(true).m75456f("workout").m75453b();
        notificationM75453b.getClass();
        return notificationM75453b;
    }

    /* JADX INFO: renamed from: e */
    public final void m67063e() {
        NotificationChannel notificationChannel = new NotificationChannel("sport_tracking", getString(R.string.sport_notify_channel_name), 2);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
    }

    /* JADX INFO: renamed from: f */
    public final void m67064f(String str, String str2) {
        ((NotificationManager) getSystemService(NotificationManager.class)).notify(4207, m67062d(str, str2));
    }

    /* JADX INFO: renamed from: g */
    public final void m67065g() {
        C20852i.m97865d(this.f69717a, null, null, new C12361b(null), 3, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m67066h() {
        m67063e();
        String string = getString(R.string.sport_notify_running);
        string.getClass();
        Notification notificationM67062d = m67062d(string, "");
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(4207, notificationM67062d, 8);
        } else {
            startForeground(4207, notificationM67062d);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m67067i() {
        try {
            Object systemService = getSystemService("power");
            systemService.getClass();
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, "zrun:sport_keepalive");
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire();
            this.f69718b = wakeLockNewWakeLock;
            C15836a.f84054a.m80962q("SportFgs").mo80953a("保活唤醒锁已持有", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportFgs").mo80955c(e10, "唤醒锁获取失败", new Object[0]);
        }
        try {
            boolean zM93815H = C19606c0.m93815H(Build.MANUFACTURER, "HUAWEI", true);
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, zM93815H ? R.raw.lock : R.raw.novioce);
            if (mediaPlayerCreate != null) {
                if (zM93815H) {
                    mediaPlayerCreate.setVolume(0.1f, 0.1f);
                } else {
                    mediaPlayerCreate.setVolume(1.0E-4f, 1.0E-4f);
                }
                mediaPlayerCreate.setWakeMode(this, 1);
                mediaPlayerCreate.setLooping(true);
                mediaPlayerCreate.start();
            } else {
                mediaPlayerCreate = null;
            }
            this.f69719c = mediaPlayerCreate;
            C15836a.f84054a.m80962q("SportFgs").mo80953a("无声循环音乐已启动（huawei=" + zM93815H + "）", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("SportFgs").mo80955c(e11, "无声音乐启动失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m67068j() {
        try {
            MediaPlayer mediaPlayer = this.f69719c;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.f69719c;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("SportFgs").mo80960o(e10, "无声音乐释放异常", new Object[0]);
        }
        this.f69719c = null;
        try {
            PowerManager.WakeLock wakeLock = this.f69718b;
            if (wakeLock != null) {
                if (!wakeLock.isHeld()) {
                    wakeLock = null;
                }
                if (wakeLock != null) {
                    wakeLock.release();
                }
            }
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("SportFgs").mo80960o(e11, "唤醒锁释放异常", new Object[0]);
        }
        this.f69718b = null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m67068j();
        C20881o0.m98020d(this.f69717a, null, 1, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        if (!C21295i.f103124a.m99216b()) {
            stopSelf();
            return 2;
        }
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -2000472721) {
                if (iHashCode == -1885125515 && action.equals("com.zijun.zrun.action.SPORT_START")) {
                    m67066h();
                    m67065g();
                    m67067i();
                }
            } else if (action.equals("com.zijun.zrun.action.SPORT_STOP")) {
                m67068j();
                stopForeground(1);
                stopSelf();
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (C12841a.f72396a.m69353G()) {
            m67066h();
        }
        super.onTaskRemoved(intent);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.core.services.SportForegroundService$a */
    public static final class C12360a {
        public /* synthetic */ C12360a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m67069a(Context context) {
            context.getClass();
            if (C21295i.f103124a.m99216b()) {
                Intent action = new Intent(context, (Class<?>) SportForegroundService.class).setAction("com.zijun.zrun.action.SPORT_START");
                action.getClass();
                context.startForegroundService(action);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m67070b(Context context) {
            context.getClass();
            if (C21295i.f103124a.m99216b()) {
                context.startService(new Intent(context, (Class<?>) SportForegroundService.class).setAction("com.zijun.zrun.action.SPORT_STOP"));
            }
        }

        public C12360a() {
        }
    }
}
