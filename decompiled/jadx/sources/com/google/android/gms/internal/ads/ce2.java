package com.google.android.gms.internal.ads;

import ae.C0195o;
import ae.C0201u;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.impl.R$id;
import com.google.android.gms.ads.impl.R$layout;
import com.google.android.gms.ads.impl.R$string;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import com.hjq.permissions.Permission;
import com.umeng.ccg.C11902a;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import p382i1.C14448n;
import p382i1.C14452r;
import p657ud.C19070s;
import p658ue.BinderC19072b;
import p658ue.InterfaceC19071a;
import p680vd.C19327a0;
import p756yd.BinderC20655x;
import p781zd.C21148d2;
import p781zd.C21183m1;
import p781zd.InterfaceC21192p0;

/* JADX INFO: loaded from: classes4.dex */
public final class ce2 extends tj0 {

    /* JADX INFO: renamed from: a */
    public final Map f45266a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final Context f45267b;

    /* JADX INFO: renamed from: c */
    public final j22 f45268c;

    /* JADX INFO: renamed from: d */
    public final C0201u f45269d;

    /* JADX INFO: renamed from: e */
    public final qd2 f45270e;

    /* JADX INFO: renamed from: f */
    public String f45271f;

    /* JADX INFO: renamed from: g */
    public String f45272g;

    public ce2(Context context, qd2 qd2Var, C0201u c0201u, j22 j22Var) {
        this.f45267b = context;
        this.f45268c = j22Var;
        this.f45269d = c0201u;
        this.f45270e = qd2Var;
    }

    /* JADX INFO: renamed from: c6 */
    public static void m47740c6(Context context, j22 j22Var, qd2 qd2Var, String str, String str2) {
        m47741d6(context, j22Var, qd2Var, str, str2, new HashMap());
    }

    /* JADX INFO: renamed from: d6 */
    public static void m47741d6(Context context, j22 j22Var, qd2 qd2Var, String str, String str2, Map map) {
        String strM50574g;
        String str3 = true != C19070s.m92446l().m57523x(context) ? "offline" : "online";
        if (j22Var != null) {
            i22 i22VarM51083a = j22Var.m51083a();
            i22VarM51083a.m50570c("gqi", str);
            i22VarM51083a.m50570c(C11902a.f67838w, str2);
            i22VarM51083a.m50570c("device_connectivity", str3);
            i22VarM51083a.m50570c("event_timestamp", String.valueOf(C19070s.m92449o().mo89628b()));
            for (Map.Entry entry : map.entrySet()) {
                i22VarM51083a.m50570c((String) entry.getKey(), (String) entry.getValue());
            }
            strM50574g = i22VarM51083a.m50574g();
        } else {
            strM50574g = "";
        }
        qd2Var.m54671j(new sd2(C19070s.m92449o().mo89628b(), str, strM50574g, 2));
    }

    /* JADX INFO: renamed from: f */
    private final void m47742f() {
        boolean zZzg;
        boolean zZze;
        try {
            C19070s.m92441g();
            Context context = this.f45267b;
            InterfaceC21192p0 interfaceC21192p0M98816c = C21148d2.m98816c(context);
            InterfaceC19071a interfaceC19071aM92462n1 = BinderC19072b.m92462n1(context);
            String str = this.f45272g;
            String str2 = this.f45271f;
            id2 id2Var = (id2) this.f45266a.get(str2);
            zZzg = interfaceC21192p0M98816c.zzg(interfaceC19071aM92462n1, new zza(str, str2, id2Var == null ? "" : id2Var.mo49192b()));
            if (zZzg) {
                zZze = true;
            } else {
                try {
                    zZze = interfaceC21192p0M98816c.zze(BinderC19072b.m92462n1(context), this.f45272g, this.f45271f);
                } catch (RemoteException e10) {
                    e = e10;
                    int i10 = C21183m1.f102850b;
                    C0195o.m905d("Failed to schedule offline notification poster.", e);
                    zZze = zZzg;
                }
            }
        } catch (RemoteException e11) {
            e = e11;
            zZzg = false;
        }
        if (zZze) {
            return;
        }
        this.f45270e.m54670g(this.f45271f);
        m47762o6(this.f45271f, "offline_notification_worker_not_scheduled", p94.m54186a());
    }

    /* JADX INFO: renamed from: k6 */
    public static final PendingIntent m47743k6(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        intent.setData(new Uri.Builder().scheme("offline").authority(str2).build());
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return c34.m47572b(context, 0, intent, 1140850688, 0);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return c34.m47571a(context, 0, intent, 201326592, 0);
    }

    /* JADX INFO: renamed from: p6 */
    public static String m47744p6(int i10, String str) {
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        if (resourcesM57510k == null) {
            return str;
        }
        try {
            return resourcesM57510k.getString(i10);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: q6 */
    public static XmlResourceParser m47745q6(int i10) {
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        if (resourcesM57510k == null) {
            return null;
        }
        try {
            return resourcesM57510k.getLayout(i10);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: B0 */
    public final void mo47746B0(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                Context context = this.f45267b;
                boolean zM57523x = C19070s.m92446l().m57523x(context);
                HashMap map = new HashMap();
                char c10 = 2;
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c10 = true == zM57523x ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP)));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                m47762o6(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = this.f45270e.getWritableDatabase();
                    if (c10 == 1) {
                        this.f45270e.m54668d(writableDatabase, this.f45269d, stringExtra2);
                    } else {
                        qd2.m54666n(writableDatabase, stringExtra2);
                    }
                } catch (SQLiteException e10) {
                    String strConcat = "Failed to get writable offline buffering database: ".concat(e10.toString());
                    int i10 = C21183m1.f102850b;
                    C0195o.m904c(strConcat);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: T */
    public final void mo47747T(InterfaceC19071a interfaceC19071a) {
        ee2 ee2Var = (ee2) BinderC19072b.m92463z0(interfaceC19071a);
        final Activity activityMo48697a = ee2Var.mo48697a();
        final BinderC20655x binderC20655xMo48698b = ee2Var.mo48698b();
        this.f45271f = ee2Var.mo48699c();
        this.f45272g = ee2Var.mo48700d();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43768Y9)).booleanValue()) {
            m47759l6(activityMo48697a, binderC20655xMo48698b);
            return;
        }
        m47762o6(this.f45271f, "dialog_impression", p94.m54186a());
        C19070s.m92441g();
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(activityMo48697a);
        builderM98836n.setTitle(m47744p6(R$string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(m47744p6(R$string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(m47744p6(R$string.offline_opt_in_confirm, "OK"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.be2
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i10) {
                this.f44414a.m47753e6(activityMo48697a, binderC20655xMo48698b, dialogInterface, i10);
            }
        }).setNegativeButton(m47744p6(R$string.offline_opt_in_decline, "No thanks"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.ud2
            @Override // android.content.DialogInterface.OnClickListener
            public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i10) {
                this.f57894a.m47754f6(binderC20655xMo48698b, dialogInterface, i10);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.vd2
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                this.f58422a.m47755g6(binderC20655xMo48698b, dialogInterface);
            }
        });
        builderM98836n.create().show();
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: T2 */
    public final void mo47748T2(String[] strArr, int[] iArr, InterfaceC19071a interfaceC19071a) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equals(Permission.POST_NOTIFICATIONS)) {
                ee2 ee2Var = (ee2) BinderC19072b.m92463z0(interfaceC19071a);
                Activity activityMo48697a = ee2Var.mo48697a();
                BinderC20655x binderC20655xMo48698b = ee2Var.mo48698b();
                HashMap map = new HashMap();
                if (iArr[i10] == 0) {
                    map.put("dialog_action", "confirm");
                    m47742f();
                    m47760m6(activityMo48697a, binderC20655xMo48698b);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (binderC20655xMo48698b != null) {
                        binderC20655xMo48698b.m97248k();
                    }
                }
                m47762o6(this.f45271f, "asnpdc", map);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: Y5 */
    public final void mo47749Y5(InterfaceC19071a interfaceC19071a, zza zzaVar) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) BinderC19072b.m92463z0(interfaceC19071a);
        String str2 = zzaVar.zza;
        String str3 = zzaVar.zzb;
        String str4 = zzaVar.zzc;
        String strM47763r6 = m47763r6();
        C19070s.m92444j().mo98874e(context, "offline_notification_channel", "AdMob Offline Notifications");
        PendingIntent pendingIntentM47743k6 = m47743k6(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentM47743k7 = m47743k6(context, "offline_notification_dismissed", str3, str2);
        C14448n.e eVar = new C14448n.e(context, "offline_notification_channel");
        if (TextUtils.isEmpty(strM47763r6)) {
            eVar.m75460j(m47744p6(R$string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            eVar.m75460j(String.format(m47744p6(R$string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), strM47763r6));
        }
        eVar.m75455e(true).m75462l(pendingIntentM47743k7).m75458h(pendingIntentM47743k6).m75471u(context.getApplicationInfo().icon).m75469s(((Integer) C19327a0.m93451c().m58502d(b40.f43785Z9)).intValue());
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43821ba)).booleanValue() || str4.isEmpty()) {
            bitmapDecodeStream = null;
        } else {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                eVar.m75466p(bitmapDecodeStream).m75472v(new C14448n.b().m75443i(bitmapDecodeStream).m75442h(null));
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, eVar.m75453b());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e10) {
            map.put("notification_not_shown_reason", e10.getMessage());
            str = "offline_notification_failed";
        }
        m47762o6(str3, str, map);
    }

    /* JADX INFO: renamed from: b6 */
    public final void m47750b6(String str, gs1 gs1Var) {
        String strM49923q = gs1Var.m49923q();
        String strM49896b = gs1Var.m49896b();
        String string = "";
        if (TextUtils.isEmpty(strM49923q)) {
            strM49923q = strM49896b != null ? strM49896b : "";
        }
        t70 t70VarM49900d = gs1Var.m49900d();
        if (t70VarM49900d != null) {
            try {
                string = t70VarM49900d.mo48580p().toString();
            } catch (RemoteException unused) {
            }
        }
        t70 t70VarM49922p = gs1Var.m49922p();
        Drawable drawable = null;
        if (t70VarM49922p != null) {
            try {
                InterfaceC19071a interfaceC19071aMo48579k = t70VarM49922p.mo48579k();
                if (interfaceC19071aMo48579k != null) {
                    drawable = (Drawable) BinderC19072b.m92463z0(interfaceC19071aMo48579k);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.f45266a.put(str, new fd2(strM49923q, string, drawable));
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: c3 */
    public final void mo47751c3(InterfaceC19071a interfaceC19071a, String str, String str2) {
        mo47749Y5(interfaceC19071a, new zza(str, str2, ""));
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: e */
    public final void mo47752e() {
        final C0201u c0201u = this.f45269d;
        this.f45270e.m54667c(new h93() { // from class: com.google.android.gms.internal.ads.od2
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) throws Throwable {
                qd2.m54664k(c0201u, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    /* JADX INFO: renamed from: e6 */
    public final /* synthetic */ void m47753e6(Activity activity, BinderC20655x binderC20655x, DialogInterface dialogInterface, int i10) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        m47762o6(this.f45271f, "dialog_click", map);
        m47759l6(activity, binderC20655x);
    }

    /* JADX INFO: renamed from: f6 */
    public final /* synthetic */ void m47754f6(BinderC20655x binderC20655x, DialogInterface dialogInterface, int i10) {
        this.f45270e.m54670g(this.f45271f);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m47762o6(this.f45271f, "dialog_click", map);
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }

    /* JADX INFO: renamed from: g6 */
    public final /* synthetic */ void m47755g6(BinderC20655x binderC20655x, DialogInterface dialogInterface) {
        this.f45270e.m54670g(this.f45271f);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m47762o6(this.f45271f, "dialog_click", map);
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }

    /* JADX INFO: renamed from: h6 */
    public final /* synthetic */ void m47756h6(Activity activity, BinderC20655x binderC20655x, DialogInterface dialogInterface, int i10) {
        HashMap map = new HashMap();
        map.put("dialog_action", "confirm");
        m47762o6(this.f45271f, "rtsdc", map);
        activity.startActivity(C19070s.m92444j().mo98876g(activity));
        m47742f();
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }

    /* JADX INFO: renamed from: i6 */
    public final /* synthetic */ void m47757i6(BinderC20655x binderC20655x, DialogInterface dialogInterface, int i10) {
        this.f45270e.m54670g(this.f45271f);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m47762o6(this.f45271f, "rtsdc", map);
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }

    /* JADX INFO: renamed from: j6 */
    public final /* synthetic */ void m47758j6(BinderC20655x binderC20655x, DialogInterface dialogInterface) {
        this.f45270e.m54670g(this.f45271f);
        HashMap map = new HashMap();
        map.put("dialog_action", "dismiss");
        m47762o6(this.f45271f, "rtsdc", map);
        if (binderC20655x != null) {
            binderC20655x.m97248k();
        }
    }

    /* JADX INFO: renamed from: l6 */
    public final void m47759l6(final Activity activity, final BinderC20655x binderC20655x) {
        C19070s.m92441g();
        if (C14452r.m75546b(activity).m75547a()) {
            m47742f();
            m47760m6(activity, binderC20655x);
        } else {
            if (Build.VERSION.SDK_INT >= 33) {
                activity.requestPermissions(new String[]{Permission.POST_NOTIFICATIONS}, 12345);
                m47762o6(this.f45271f, "asnpdi", p94.m54186a());
                return;
            }
            C19070s.m92441g();
            AlertDialog.Builder builderM98836n = C21148d2.m98836n(activity);
            builderM98836n.setTitle(m47744p6(R$string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(m47744p6(R$string.notifications_permission_confirm, "Allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.wd2
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i10) {
                    this.f59037a.m47756h6(activity, binderC20655x, dialogInterface, i10);
                }
            }).setNegativeButton(m47744p6(R$string.notifications_permission_decline, "Don't allow"), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.ads.xd2
                @Override // android.content.DialogInterface.OnClickListener
                public final /* synthetic */ void onClick(DialogInterface dialogInterface, int i10) {
                    this.f59693a.m47757i6(binderC20655x, dialogInterface, i10);
                }
            }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.yd2
                @Override // android.content.DialogInterface.OnCancelListener
                public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                    this.f60194a.m47758j6(binderC20655x, dialogInterface);
                }
            });
            builderM98836n.create().show();
            m47762o6(this.f45271f, "rtsdi", p94.m54186a());
        }
    }

    /* JADX INFO: renamed from: m6 */
    public final void m47760m6(Activity activity, BinderC20655x binderC20655x) {
        AlertDialog alertDialogM47761n6 = m47761n6(activity, binderC20655x);
        alertDialogM47761n6.show();
        Timer timer = new Timer();
        timer.schedule(new td2(this, alertDialogM47761n6, timer, binderC20655x), 3000L);
    }

    /* JADX INFO: renamed from: n6 */
    public final AlertDialog m47761n6(Activity activity, final BinderC20655x binderC20655x) {
        C19070s.m92441g();
        AlertDialog.Builder onCancelListener = C21148d2.m98836n(activity).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.google.android.gms.internal.ads.ae2
            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                BinderC20655x binderC20655x2 = binderC20655x;
                if (binderC20655x2 != null) {
                    binderC20655x2.m97248k();
                }
            }
        });
        XmlResourceParser xmlResourceParserM47745q6 = m47745q6(R$layout.offline_ads_dialog);
        if (xmlResourceParserM47745q6 == null) {
            onCancelListener.setMessage(m47744p6(R$string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
        try {
            View viewInflate = activity.getLayoutInflater().inflate(xmlResourceParserM47745q6, (ViewGroup) null);
            onCancelListener.setView(viewInflate);
            String strM47763r6 = m47763r6();
            if (!TextUtils.isEmpty(strM47763r6)) {
                TextView textView = (TextView) viewInflate.findViewById(R$id.offline_dialog_advertiser_name);
                textView.setVisibility(0);
                textView.setText(strM47763r6);
            }
            id2 id2Var = (id2) this.f45266a.get(this.f45271f);
            Drawable drawableMo49193c = id2Var != null ? id2Var.mo49193c() : null;
            if (drawableMo49193c != null) {
                ((ImageView) viewInflate.findViewById(R$id.offline_dialog_image)).setImageDrawable(drawableMo49193c);
            }
            AlertDialog alertDialogCreate = onCancelListener.create();
            alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            return alertDialogCreate;
        } catch (Resources.NotFoundException unused) {
            onCancelListener.setMessage(m47744p6(R$string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            return onCancelListener.create();
        }
    }

    /* JADX INFO: renamed from: o6 */
    public final void m47762o6(String str, String str2, Map map) {
        m47741d6(this.f45267b, this.f45268c, this.f45270e, str, str2, map);
    }

    /* JADX INFO: renamed from: r6 */
    public final String m47763r6() {
        id2 id2Var = (id2) this.f45266a.get(this.f45271f);
        return id2Var == null ? "" : id2Var.mo49191a();
    }
}
