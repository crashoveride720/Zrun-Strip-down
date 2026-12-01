package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import p614rp.C18248r0;
import p680vd.C19327a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cs */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC8867cs implements InterfaceC8831bs {

    /* JADX INFO: renamed from: u */
    public static volatile C9203lt f45470u;

    /* JADX INFO: renamed from: a */
    public MotionEvent f45471a;

    /* JADX INFO: renamed from: j */
    public double f45480j;

    /* JADX INFO: renamed from: k */
    public double f45481k;

    /* JADX INFO: renamed from: l */
    public double f45482l;

    /* JADX INFO: renamed from: m */
    public float f45483m;

    /* JADX INFO: renamed from: n */
    public float f45484n;

    /* JADX INFO: renamed from: o */
    public float f45485o;

    /* JADX INFO: renamed from: p */
    public float f45486p;

    /* JADX INFO: renamed from: s */
    public DisplayMetrics f45489s;

    /* JADX INFO: renamed from: t */
    public C8868ct f45490t;

    /* JADX INFO: renamed from: b */
    public final LinkedList f45472b = new LinkedList();

    /* JADX INFO: renamed from: c */
    public long f45473c = 0;

    /* JADX INFO: renamed from: d */
    public long f45474d = 0;

    /* JADX INFO: renamed from: e */
    public long f45475e = 0;

    /* JADX INFO: renamed from: f */
    public long f45476f = 0;

    /* JADX INFO: renamed from: g */
    public long f45477g = 0;

    /* JADX INFO: renamed from: h */
    public long f45478h = 0;

    /* JADX INFO: renamed from: i */
    public long f45479i = 0;

    /* JADX INFO: renamed from: q */
    public boolean f45487q = false;

    /* JADX INFO: renamed from: r */
    public boolean f45488r = false;

    public AbstractC8867cs(Context context) {
        try {
            C8940er.m48812a();
            this.f45489s = context.getResources().getDisplayMetrics();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43609P3)).booleanValue()) {
                this.f45490t = new C8868ct();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: a */
    public final synchronized void mo47241a(int i10, int i11, int i12) {
        try {
            if (this.f45471a != null) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43370B3)).booleanValue()) {
                    m47911o();
                } else {
                    this.f45471a.recycle();
                }
            }
            DisplayMetrics displayMetrics = this.f45489s;
            if (displayMetrics != null) {
                float f10 = displayMetrics.density;
                this.f45471a = MotionEvent.obtain(0L, i12, 1, i10 * f10, i11 * f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0, 0);
            } else {
                this.f45471a = null;
            }
            this.f45488r = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: b */
    public final String mo47242b(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: c */
    public final String mo47243c(Context context) {
        if (!C9315ot.m53998d()) {
            return m47912p(context, null, 1, null, null, null);
        }
        C18248r0.m88772a("The caller must not be called from the UI thread.");
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: d */
    public final String mo47244d(Context context, String str, View view) {
        return m47912p(context, str, 3, view, null, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: e */
    public final synchronized void mo47245e(MotionEvent motionEvent) {
        Long l10;
        try {
            if (this.f45487q) {
                m47911o();
                this.f45487q = false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f45480j = 0.0d;
                this.f45481k = motionEvent.getRawX();
                this.f45482l = motionEvent.getRawY();
            } else if (action == 1 || action == 2) {
                double rawX = motionEvent.getRawX();
                double rawY = motionEvent.getRawY();
                double d10 = rawX - this.f45481k;
                double d11 = rawY - this.f45482l;
                this.f45480j += Math.sqrt((d10 * d10) + (d11 * d11));
                this.f45481k = rawX;
                this.f45482l = rawY;
            }
            int action2 = motionEvent.getAction();
            if (action2 != 0) {
                try {
                    if (action2 == 1) {
                        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                        this.f45471a = motionEventObtain;
                        LinkedList linkedList = this.f45472b;
                        linkedList.add(motionEventObtain);
                        if (linkedList.size() > 6) {
                            ((MotionEvent) linkedList.remove()).recycle();
                        }
                        this.f45475e++;
                        this.f45477g = mo47910n(new Throwable().getStackTrace());
                    } else if (action2 == 2) {
                        this.f45474d += (long) (motionEvent.getHistorySize() + 1);
                        C9278nt c9278ntMo47909m = mo47909m(motionEvent);
                        Long l11 = c9278ntMo47909m.f53504e;
                        if (l11 != null && c9278ntMo47909m.f53507h != null) {
                            this.f45478h += l11.longValue() + c9278ntMo47909m.f53507h.longValue();
                        }
                        if (this.f45489s != null && (l10 = c9278ntMo47909m.f53505f) != null && c9278ntMo47909m.f53508i != null) {
                            this.f45479i += l10.longValue() + c9278ntMo47909m.f53508i.longValue();
                        }
                    } else if (action2 == 3) {
                        this.f45476f++;
                    }
                } catch (C8794at unused) {
                }
            } else {
                this.f45483m = motionEvent.getX();
                this.f45484n = motionEvent.getY();
                this.f45485o = motionEvent.getRawX();
                this.f45486p = motionEvent.getRawY();
                this.f45473c++;
            }
            this.f45488r = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: f */
    public final String mo47246f(Context context, String str, View view, Activity activity) {
        return m47912p(context, str, 3, view, activity, null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: g */
    public final void mo47247g(StackTraceElement[] stackTraceElementArr) {
        C8868ct c8868ct;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43609P3)).booleanValue() || (c8868ct = this.f45490t) == null) {
            return;
        }
        c8868ct.m47927a(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8831bs
    /* JADX INFO: renamed from: i */
    public final String mo47249i(Context context, View view, Activity activity) {
        return m47912p(context, null, 2, view, activity, null);
    }

    /* JADX INFO: renamed from: j */
    public abstract C9497to mo47906j(Context context, C8937eo c8937eo);

    /* JADX INFO: renamed from: k */
    public abstract C9497to mo47907k(Context context, View view, Activity activity);

    /* JADX INFO: renamed from: l */
    public abstract C9497to mo47908l(Context context, View view, Activity activity);

    /* JADX INFO: renamed from: m */
    public abstract C9278nt mo47909m(MotionEvent motionEvent) throws C8794at;

    /* JADX INFO: renamed from: n */
    public abstract long mo47910n(StackTraceElement[] stackTraceElementArr) throws C8794at;

    /* JADX INFO: renamed from: o */
    public final void m47911o() {
        this.f45477g = 0L;
        this.f45473c = 0L;
        this.f45474d = 0L;
        this.f45475e = 0L;
        this.f45476f = 0L;
        this.f45478h = 0L;
        this.f45479i = 0L;
        LinkedList linkedList = this.f45472b;
        if (linkedList.isEmpty()) {
            MotionEvent motionEvent = this.f45471a;
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            linkedList.clear();
        }
        this.f45471a = null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX INFO: renamed from: p */
    public final String m47912p(Context context, String str, int i10, View view, Activity activity, byte[] bArr) {
        C8793as c8793asM52449h;
        String str2;
        int i11;
        Exception exc;
        int i12;
        int i13;
        String strM48813b;
        int i14;
        int i15;
        C9497to c9497toMo47906j;
        int i16;
        int i17;
        int i18 = i10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43405D3)).booleanValue();
        C9497to c9497toMo47907k = null;
        if (zBooleanValue) {
            c8793asM52449h = f45470u != null ? f45470u.m52449h() : null;
            str2 = "be";
        } else {
            c8793asM52449h = null;
            str2 = null;
        }
        try {
            if (i18 == 3) {
                c9497toMo47907k = mo47907k(context, view, activity);
                try {
                    this.f45487q = true;
                    i17 = 1002;
                } catch (Exception e10) {
                    exc = e10;
                    i11 = 3;
                    if (zBooleanValue) {
                        if (i18 == i11) {
                            i13 = 1003;
                        } else {
                            if (i18 == 2) {
                                i13 = 1009;
                            } else {
                                i12 = 1001;
                                i18 = 1;
                            }
                            c8793asM52449h.m46502a(i12, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                        }
                        i12 = i13;
                        c8793asM52449h.m46502a(i12, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                    }
                }
            } else {
                if (i18 == 2) {
                    c9497toMo47906j = mo47908l(context, view, activity);
                    i16 = 1008;
                } else {
                    c9497toMo47906j = mo47906j(context, null);
                    i16 = 1000;
                }
                c9497toMo47907k = c9497toMo47906j;
                i17 = i16;
            }
            if (!zBooleanValue || c8793asM52449h == null) {
                i11 = 3;
            } else {
                i11 = 3;
                try {
                    c8793asM52449h.m46502a(i17, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, null);
                } catch (Exception e11) {
                    e = e11;
                    exc = e;
                    if (zBooleanValue && c8793asM52449h != null) {
                        if (i18 == i11) {
                            i13 = 1003;
                        } else {
                            if (i18 == 2) {
                                i13 = 1009;
                            } else {
                                i12 = 1001;
                                i18 = 1;
                            }
                            c8793asM52449h.m46502a(i12, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                        }
                        i12 = i13;
                        c8793asM52449h.m46502a(i12, -1, System.currentTimeMillis() - jCurrentTimeMillis, str2, exc);
                    }
                }
            }
        } catch (Exception e12) {
            e = e12;
            i11 = 3;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (c9497toMo47907k != null) {
            try {
                if (((C9572vp) c9497toMo47907k.m48133v()).mo52207g() == 0) {
                    strM48813b = Integer.toString(5);
                } else {
                    C9572vp c9572vp = (C9572vp) c9497toMo47907k.m48133v();
                    Charset charset = C8940er.f47083a;
                    strM48813b = C8940er.m48813b(c9572vp.m51687e(), str);
                    if (zBooleanValue && c8793asM52449h != null) {
                        if (i18 == i11) {
                            i14 = 1006;
                        } else {
                            i14 = i18 == 2 ? 1010 : 1004;
                        }
                        c8793asM52449h.m46502a(i14, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, null);
                    }
                }
            } catch (Exception e13) {
                strM48813b = Integer.toString(7);
                if (zBooleanValue && c8793asM52449h != null) {
                    if (i18 == i11) {
                        i15 = 1007;
                    } else {
                        i15 = i18 == 2 ? 1011 : 1005;
                    }
                    c8793asM52449h.m46502a(i15, -1, System.currentTimeMillis() - jCurrentTimeMillis2, str2, e13);
                }
            }
        } else {
            strM48813b = Integer.toString(5);
        }
        return strM48813b;
    }
}
