package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.impl.R$string;
import java.util.Map;
import org.bouncycastle.i18n.ErrorBundle;
import org.bouncycastle.i18n.MessageBundle;
import p657ud.C19070s;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class dj0 extends mj0 {

    /* JADX INFO: renamed from: c */
    public final Map f45975c;

    /* JADX INFO: renamed from: d */
    public final Context f45976d;

    /* JADX INFO: renamed from: e */
    public final String f45977e;

    /* JADX INFO: renamed from: f */
    public final long f45978f;

    /* JADX INFO: renamed from: g */
    public final long f45979g;

    /* JADX INFO: renamed from: h */
    public final String f45980h;

    /* JADX INFO: renamed from: i */
    public final String f45981i;

    public dj0(sv0 sv0Var, Map map) {
        super(sv0Var, "createCalendarEvent");
        this.f45975c = map;
        this.f45976d = sv0Var.mo50473I0();
        this.f45977e = m48242k("description");
        this.f45980h = m48242k(ErrorBundle.SUMMARY_ENTRY);
        this.f45978f = m48243l("start_ticks");
        this.f45979g = m48243l("end_ticks");
        this.f45981i = m48242k("location");
    }

    /* JADX INFO: renamed from: h */
    public final void m48239h() {
        Context context = this.f45976d;
        if (context == null) {
            m52843b("Activity context is not available.");
            return;
        }
        C19070s.m92441g();
        if (!new h30(context).m50152b()) {
            m52843b("This feature is not available on the device.");
            return;
        }
        C19070s.m92441g();
        AlertDialog.Builder builderM98836n = C21148d2.m98836n(context);
        Resources resourcesM57510k = C19070s.m92446l().m57510k();
        builderM98836n.setTitle(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42163s5) : "Create calendar event");
        builderM98836n.setMessage(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42164s6) : "Allow Ad to create a calendar event?");
        builderM98836n.setPositiveButton(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42161s3) : "Accept", new aj0(this));
        builderM98836n.setNegativeButton(resourcesM57510k != null ? resourcesM57510k.getString(R$string.f42162s4) : "Decline", new cj0(this));
        builderM98836n.create().show();
    }

    /* JADX INFO: renamed from: i */
    public final Intent m48240i() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra(MessageBundle.TITLE_ENTRY, this.f45977e);
        data.putExtra("eventLocation", this.f45981i);
        data.putExtra("description", this.f45980h);
        long j10 = this.f45978f;
        if (j10 > -1) {
            data.putExtra("beginTime", j10);
        }
        long j11 = this.f45979g;
        if (j11 > -1) {
            data.putExtra("endTime", j11);
        }
        data.setFlags(268435456);
        return data;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context m48241j() {
        return this.f45976d;
    }

    /* JADX INFO: renamed from: k */
    public final String m48242k(String str) {
        Map map = this.f45975c;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }

    /* JADX INFO: renamed from: l */
    public final long m48243l(String str) {
        String str2 = (String) this.f45975c.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }
}
