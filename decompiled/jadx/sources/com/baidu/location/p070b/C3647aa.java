package com.baidu.location.p070b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.baidu.location.p071c.C3718f;
import com.baidu.location.p071c.C3723k;
import com.baidu.location.p075e.C3746h;

/* JADX INFO: renamed from: com.baidu.location.b.aa */
/* JADX INFO: loaded from: classes2.dex */
public class C3647aa {

    /* JADX INFO: renamed from: a */
    private static Object f16745a = new Object();

    /* JADX INFO: renamed from: b */
    private static C3647aa f16746b;

    /* JADX INFO: renamed from: c */
    private HandlerThread f16747c;

    /* JADX INFO: renamed from: d */
    private Handler f16748d;

    /* JADX INFO: renamed from: e */
    private boolean f16749e = false;

    /* JADX INFO: renamed from: a */
    public void m15760a(Location location, int i10) {
        if (!this.f16749e || location == null) {
            return;
        }
        try {
            Handler handler = this.f16748d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i10);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m15761b() {
        if (this.f16749e) {
            try {
                Handler handler = this.f16748d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m15762c() {
        if (this.f16749e) {
            try {
                Handler handler = this.f16748d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m15763d() {
        if (this.f16749e) {
            try {
                Handler handler = this.f16748d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m15764e() {
        if (this.f16749e) {
            return;
        }
        this.f16749e = true;
        if (this.f16747c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.f16747c = handlerThread;
            handlerThread.start();
            if (this.f16747c != null) {
                this.f16748d = new Handler(this.f16747c.getLooper()) { // from class: com.baidu.location.b.aa.1
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        int i10 = message.what;
                        if (i10 == 1) {
                            Bundle data = message.getData();
                            try {
                                Location location = (Location) data.getParcelable("loc");
                                data.getInt("satnum");
                                if (location != null) {
                                    C3656i.m15882a().m15909a(location);
                                    return;
                                }
                                return;
                            } catch (Exception e10) {
                                e10.printStackTrace();
                                return;
                            }
                        }
                        if (i10 == 2) {
                            C3673z.m16096a(C3669v.m16077c(), C3718f.m16318a().m16368r(), C3669v.m16078d(), C3669v.m16070a(), C3669v.m16079e());
                            return;
                        }
                        if (i10 == 3) {
                            C3673z.m16096a(C3669v.m16077c(), (C3723k) null, C3669v.m16078d(), C3649b.m15771a().m15785c(), C3669v.m16079e());
                            return;
                        }
                        if (i10 == 4) {
                            boolean zM16362l = C3718f.m16318a().m16362l();
                            if (C3746h.m16480b()) {
                                zM16362l = false;
                            }
                            if (zM16362l) {
                                C3658k.m15917a().m15928d();
                            }
                            try {
                                if (C3647aa.this.f16748d != null) {
                                    C3647aa.this.f16748d.sendEmptyMessageDelayed(4, C3746h.f17810Q);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            C3672y.m16086a().m16088b();
                            return;
                        }
                        if (i10 == 7) {
                            C3673z.m16093a().m16111c();
                            return;
                        }
                        if (i10 == 8) {
                            message.getData();
                            return;
                        }
                        if (i10 == 9) {
                            message.getData();
                            return;
                        }
                        if (i10 != 11) {
                            return;
                        }
                        Bundle data2 = message.getData();
                        try {
                            C3672y.m16086a().m16087a((GnssNavigationMessage) data2.getParcelable("gnss_navigation_message"), data2.getLong("gps_time"));
                        } catch (Exception unused) {
                        }
                    }
                };
            }
        }
        try {
            Handler handler = this.f16748d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        try {
            Handler handler2 = this.f16748d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, C3746h.f17810Q);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m15765f() {
        if (this.f16749e) {
            C3656i.m15882a().m15910b();
            try {
                Handler handler = this.f16748d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            this.f16748d = null;
            try {
                HandlerThread handlerThread = this.f16747c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.f16747c.interrupt();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f16747c = null;
            this.f16749e = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3647aa m15758a() {
        C3647aa c3647aa;
        synchronized (f16745a) {
            try {
                if (f16746b == null) {
                    f16746b = new C3647aa();
                }
                c3647aa = f16746b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3647aa;
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: a */
    public void m15759a(GnssNavigationMessage gnssNavigationMessage, long j10) {
        if (!this.f16749e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.f16748d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j10);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
