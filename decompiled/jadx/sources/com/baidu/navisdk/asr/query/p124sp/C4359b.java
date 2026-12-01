package com.baidu.navisdk.asr.query.p124sp;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7260e;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.query.sp.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4359b {

    /* JADX INFO: renamed from: a */
    private C4358a f21352a;

    /* JADX INFO: renamed from: b */
    private C4358a f21353b;

    /* JADX INFO: renamed from: c */
    private C4358a f21354c;

    public C4359b(Context context) {
        this.f21352a = new C4358a(context, "asr_sp_week");
        this.f21353b = new C4358a(context, "asr_sp_day");
        this.f21354c = new C4358a(context, "asr_sp_navi");
    }

    /* JADX INFO: renamed from: a */
    public void m19381a(String str) {
        this.f21354c.m19378b(str, m19384d(str) + 1);
        this.f21353b.m19378b(str, m19383c(str) + 1);
        this.f21352a.m19378b(str, m19385e(str) + 1);
    }

    /* JADX INFO: renamed from: b */
    public void m19382b(String str) {
        this.f21354c.m19377a(str);
        this.f21353b.m19377a(str);
        this.f21352a.m19377a(str);
    }

    /* JADX INFO: renamed from: c */
    public int m19383c(String str) {
        String strM38036a = C7260e.m38036a();
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNAsrQuerySP", "calendar get day string" + strM38036a + " record day string = " + this.f21353b.m19375a("day_new_record_time", ""));
        }
        if (!TextUtils.equals(strM38036a, this.f21353b.m19375a("day_new_record_time", ""))) {
            this.f21353b.m19376a();
        }
        this.f21353b.m19379b("day_new_record_time", strM38036a);
        return this.f21353b.m19374a(str, 0);
    }

    /* JADX INFO: renamed from: d */
    public int m19384d(String str) {
        return this.f21354c.m19374a(str, 0);
    }

    /* JADX INFO: renamed from: e */
    public int m19385e(String str) {
        String strM38038b = C7260e.m38038b();
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNAsrQuerySP", "calendar get week string" + strM38038b + " record week string = " + this.f21352a.m19375a("week_record_time", ""));
        }
        if (!TextUtils.equals(strM38038b, this.f21352a.m19375a("week_record_time", ""))) {
            this.f21352a.m19376a();
        }
        this.f21352a.m19379b("week_record_time", strM38038b);
        return this.f21352a.m19374a(str, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m19380a() {
        this.f21354c.m19376a();
    }
}
