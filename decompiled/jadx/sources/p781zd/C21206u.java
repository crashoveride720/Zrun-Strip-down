package p781zd;

import ae.C0195o;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.kq0;
import com.google.android.gms.internal.ads.o52;
import com.google.android.gms.internal.ads.t52;
import com.google.android.gms.internal.ads.tf4;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C21206u {

    /* JADX INFO: renamed from: a */
    public final Context f102909a;

    /* JADX INFO: renamed from: b */
    public final t52 f102910b;

    /* JADX INFO: renamed from: c */
    public String f102911c;

    /* JADX INFO: renamed from: d */
    public String f102912d;

    /* JADX INFO: renamed from: e */
    public String f102913e;

    /* JADX INFO: renamed from: f */
    public String f102914f;

    /* JADX INFO: renamed from: g */
    public int f102915g;

    /* JADX INFO: renamed from: h */
    public int f102916h;

    /* JADX INFO: renamed from: i */
    public PointF f102917i;

    /* JADX INFO: renamed from: j */
    public PointF f102918j;

    /* JADX INFO: renamed from: k */
    public Handler f102919k;

    /* JADX INFO: renamed from: l */
    public Runnable f102920l;

    public C21206u(Context context) {
        this.f102915g = 0;
        this.f102920l = new Runnable() { // from class: zd.t
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f102906a.m98993g();
            }
        };
        this.f102909a = context;
        this.f102916h = ViewConfiguration.get(context).getScaledTouchSlop();
        C19070s.m92457w().m98966a();
        this.f102919k = C19070s.m92457w().m98967b();
        this.f102910b = C19070s.m92453s().m99013b();
    }

    /* JADX INFO: renamed from: u */
    public static final int m98986u(List list, String str, boolean z10) {
        if (!z10) {
            return -1;
        }
        list.add(str);
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m98987a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.f102915g = 0;
            this.f102917i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i10 = this.f102915g;
        if (i10 == -1) {
            return;
        }
        if (i10 == 0) {
            if (actionMasked == 5) {
                this.f102915g = 5;
                this.f102918j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                this.f102919k.postDelayed(this.f102920l, ((Long) C19327a0.m93451c().m58502d(b40.f43925h6)).longValue());
                return;
            }
            return;
        }
        if (i10 == 5) {
            if (pointerCount == 2) {
                if (actionMasked != 2) {
                    return;
                }
                boolean z10 = false;
                for (int i11 = 0; i11 < historySize; i11++) {
                    z10 |= !m99005s(motionEvent.getHistoricalX(0, i11), motionEvent.getHistoricalY(0, i11), motionEvent.getHistoricalX(1, i11), motionEvent.getHistoricalY(1, i11));
                }
                if (m99005s(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z10) {
                    return;
                }
            }
            this.f102915g = -1;
            this.f102919k.removeCallbacks(this.f102920l);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m98988b() {
        try {
            Context context = this.f102909a;
            if (!(context instanceof Activity)) {
                int i10 = C21183m1.f102850b;
                C0195o.m906e("Can not create dialog without Activity Context");
                return;
            }
            String str = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(C19070s.m92453s().m99020i())) {
                str = "Creative preview";
            }
            String str2 = true != C19070s.m92453s().m99024m() ? "Troubleshooting" : "Troubleshooting (enabled)";
            ArrayList arrayList = new ArrayList();
            final int iM98986u = m98986u(arrayList, "Ad information", true);
            final int iM98986u2 = m98986u(arrayList, str, true);
            final int iM98986u3 = m98986u(arrayList, str2, true);
            boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43667Sa)).booleanValue();
            final int iM98986u4 = m98986u(arrayList, "Open ad inspector", zBooleanValue);
            final int iM98986u5 = m98986u(arrayList, "Ad inspector settings", zBooleanValue);
            C19070s.m92441g();
            AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
            builderM98836n.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: zd.e
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i11) {
                    this.f102788a.m98994h(iM98986u, iM98986u2, iM98986u3, iM98986u4, iM98986u5, dialogInterface, i11);
                }
            });
            builderM98836n.create().show();
        } catch (WindowManager.BadTokenException e10) {
            C21183m1.m98903l("", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m98989c(String str) {
        this.f102912d = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m98990d(String str) {
        this.f102913e = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m98991e(String str) {
        this.f102911c = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m98992f(String str) {
        this.f102914f = str;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m98993g() {
        this.f102915g = 4;
        m98988b();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m98994h(int i10, int i11, int i12, int i13, int i14, DialogInterface dialogInterface, int i15) {
        if (i15 != i10) {
            if (i15 == i11) {
                int i16 = C21183m1.f102850b;
                C0195o.m902a("Debug mode [Creative Preview] selected.");
                kq0.f51517a.execute(new Runnable() { // from class: zd.g
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f102806a.m99001o();
                    }
                });
                return;
            }
            if (i15 == i12) {
                int i17 = C21183m1.f102850b;
                C0195o.m902a("Debug mode [Troubleshooting] selected.");
                kq0.f51517a.execute(new Runnable() { // from class: zd.h
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f102814a.m99002p();
                    }
                });
                return;
            }
            if (i15 == i13) {
                t52 t52Var = this.f102910b;
                final tf4 tf4Var = kq0.f51522f;
                tf4 tf4Var2 = kq0.f51517a;
                if (t52Var.m56009t()) {
                    tf4Var.execute(new Runnable() { // from class: zd.r
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f102861a.m98998l();
                        }
                    });
                    return;
                } else {
                    tf4Var2.execute(new Runnable() { // from class: zd.q
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f102856a.m98997k(tf4Var);
                        }
                    });
                    return;
                }
            }
            if (i15 == i14) {
                t52 t52Var2 = this.f102910b;
                final tf4 tf4Var3 = kq0.f51522f;
                tf4 tf4Var4 = kq0.f51517a;
                if (t52Var2.m56009t()) {
                    tf4Var3.execute(new Runnable() { // from class: zd.f
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f102800a.m99000n();
                        }
                    });
                    return;
                } else {
                    tf4Var4.execute(new Runnable() { // from class: zd.s
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f102899a.m98999m(tf4Var3);
                        }
                    });
                    return;
                }
            }
            return;
        }
        Context context = this.f102909a;
        if (!(context instanceof Activity)) {
            int i18 = C21183m1.f102850b;
            C0195o.m906e("Can not create dialog without Activity Context");
            return;
        }
        String str = this.f102911c;
        final String str2 = "No debug information";
        if (!TextUtils.isEmpty(str)) {
            Uri uriBuild = new Uri.Builder().encodedQuery(str.replaceAll("\\+", "%20")).build();
            StringBuilder sb2 = new StringBuilder();
            C19070s.m92441g();
            Map mapM98842t = C21148d2.m98842t(uriBuild);
            for (String str3 : mapM98842t.keySet()) {
                sb2.append(str3);
                sb2.append(" = ");
                sb2.append((String) mapM98842t.get(str3));
                sb2.append("\n\n");
            }
            String strTrim = sb2.toString().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                str2 = strTrim;
            }
        }
        C19070s.m92441g();
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
        builderM98836n.setMessage(str2);
        builderM98836n.setTitle("Ad Information");
        builderM98836n.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: zd.o
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface2, int i19) {
                this.f102852a.m98996j(str2, dialogInterface2, i19);
            }
        });
        builderM98836n.setNegativeButton("Close", new DialogInterface.OnClickListener() { // from class: zd.p
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface2, int i19) {
            }
        });
        builderM98836n.create().show();
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ void m98995i(AtomicInteger atomicInteger, int i10, int i11, int i12, DialogInterface dialogInterface, int i13) {
        if (atomicInteger.get() != i10) {
            if (atomicInteger.get() == i11) {
                this.f102910b.m55995f(o52.SHAKE);
            } else {
                int i14 = atomicInteger.get();
                t52 t52Var = this.f102910b;
                if (i14 == i12) {
                    t52Var.m55995f(o52.FLICK);
                } else {
                    t52Var.m55995f(o52.NONE);
                }
            }
        }
        m98988b();
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m98996j(String str, DialogInterface dialogInterface, int i10) {
        C19070s.m92441g();
        C21148d2.m98847y(this.f102909a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m98997k(tf4 tf4Var) {
        C21218y c21218yM92453s = C19070s.m92453s();
        Context context = this.f102909a;
        if (c21218yM92453s.m99016e(context, this.f102912d, this.f102913e)) {
            tf4Var.execute(new Runnable() { // from class: zd.j
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f102828a.m99004r();
                }
            });
        } else {
            C19070s.m92453s().m99017f(context, this.f102912d, this.f102913e);
        }
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m98998l() {
        C19070s.m92453s().m99014c(this.f102909a);
    }

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ void m98999m(tf4 tf4Var) {
        C21218y c21218yM92453s = C19070s.m92453s();
        Context context = this.f102909a;
        if (c21218yM92453s.m99016e(context, this.f102912d, this.f102913e)) {
            tf4Var.execute(new Runnable() { // from class: zd.i
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f102819a.m99003q();
                }
            });
        } else {
            C19070s.m92453s().m99017f(context, this.f102912d, this.f102913e);
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m99000n() {
        m99006t(this.f102909a);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m99001o() {
        C21218y c21218yM92453s = C19070s.m92453s();
        Context context = this.f102909a;
        String str = this.f102912d;
        String str2 = this.f102913e;
        if (!c21218yM92453s.m99015d(context, str, str2)) {
            c21218yM92453s.m99025n(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
            return;
        }
        String str3 = c21218yM92453s.f102948f;
        if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str3)) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("Creative is not pushed for this device.");
            c21218yM92453s.m99025n(context, "There was no creative pushed from DFP to the device.", false, false);
        } else if ("1".equals(str3)) {
            int i11 = C21183m1.f102850b;
            C0195o.m902a("The app is not linked for creative preview.");
            c21218yM92453s.m99017f(context, str, str2);
        } else if ("0".equals(str3)) {
            int i12 = C21183m1.f102850b;
            C0195o.m902a("Device is linked for in app preview.");
            c21218yM92453s.m99025n(context, "The device is successfully linked for creative preview.", false, true);
        }
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m99002p() {
        C21218y c21218yM92453s = C19070s.m92453s();
        String str = this.f102912d;
        String str2 = this.f102913e;
        String str3 = this.f102914f;
        boolean zM99024m = c21218yM92453s.m99024m();
        Context context = this.f102909a;
        c21218yM92453s.m99023l(c21218yM92453s.m99016e(context, str, str2));
        if (!c21218yM92453s.m99024m()) {
            c21218yM92453s.m99017f(context, str, str2);
            return;
        }
        if (!zM99024m && !TextUtils.isEmpty(str3)) {
            c21218yM92453s.m99019h(context, str2, str3, str);
        }
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Device is linked for debug signals.");
        c21218yM92453s.m99025n(context, "The device is successfully linked for troubleshooting.", false, true);
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m99003q() {
        m99006t(this.f102909a);
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ void m99004r() {
        C19070s.m92453s().m99014c(this.f102909a);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m99005s(float f10, float f11, float f12, float f13) {
        return Math.abs(this.f102917i.x - f10) < ((float) this.f102916h) && Math.abs(this.f102917i.y - f11) < ((float) this.f102916h) && Math.abs(this.f102918j.x - f12) < ((float) this.f102916h) && Math.abs(this.f102918j.y - f13) < ((float) this.f102916h);
    }

    /* JADX INFO: renamed from: t */
    public final void m99006t(Context context) {
        final int i10;
        ArrayList arrayList = new ArrayList();
        int iM98986u = m98986u(arrayList, "None", true);
        final int iM98986u2 = m98986u(arrayList, "Shake", true);
        final int iM98986u3 = m98986u(arrayList, "Flick", true);
        int iOrdinal = this.f102910b.m55996g().ordinal();
        if (iOrdinal != 1) {
            i10 = iOrdinal != 2 ? iM98986u : iM98986u3;
        } else {
            i10 = iM98986u2;
        }
        C19070s.m92441g();
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i10);
        builderM98836n.setTitle("Setup gesture");
        builderM98836n.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i10, new DialogInterface.OnClickListener() { // from class: zd.k
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i11) {
                atomicInteger.set(i11);
            }
        });
        builderM98836n.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() { // from class: zd.l
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i11) {
                this.f102840a.m98988b();
            }
        });
        builderM98836n.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: zd.m
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i11) {
                this.f102843a.m98995i(atomicInteger, i10, iM98986u2, iM98986u3, dialogInterface, i11);
            }
        });
        builderM98836n.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: zd.n
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                this.f102851a.m98988b();
            }
        });
        builderM98836n.create().show();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("{Dialog: ");
        sb2.append(this.f102911c);
        sb2.append(",DebugSignal: ");
        sb2.append(this.f102914f);
        sb2.append(",AFMA Version: ");
        sb2.append(this.f102913e);
        sb2.append(",Ad Unit ID: ");
        sb2.append(this.f102912d);
        sb2.append("}");
        return sb2.toString();
    }

    public C21206u(Context context, String str) {
        this(context);
        this.f102911c = str;
    }
}
