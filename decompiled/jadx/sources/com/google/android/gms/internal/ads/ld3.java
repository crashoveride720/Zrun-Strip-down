package com.google.android.gms.internal.ads;

import ae.EnumC0200t;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzt;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class ld3 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xa3 f51947a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ hb3 f51948b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ih1 f51949c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ nd3 f51950d;

    public ld3(nd3 nd3Var, xa3 xa3Var, hb3 hb3Var, ih1 ih1Var) {
        this.f51947a = xa3Var;
        this.f51948b = hb3Var;
        this.f51949c = ih1Var;
        Objects.requireNonNull(nd3Var);
        this.f51950d = nd3Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        xa3 xa3Var = this.f51947a;
        if (xa3Var == null) {
            return;
        }
        xa3Var.mo48168a(false);
        hb3 hb3Var = this.f51948b;
        if (hb3Var != null) {
            hb3Var.m50289a(xa3Var);
            hb3Var.m50296h();
        } else {
            nd3 nd3Var = this.f51950d;
            nd3Var.m53398e().m51761b(xa3Var.mo48167M0());
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        int i10;
        xa3 xa3Var = this.f51947a;
        EnumC0200t enumC0200t = (EnumC0200t) obj;
        if (xa3Var != null) {
            xa3Var.mo48168a(enumC0200t == EnumC0200t.SUCCESS);
            hb3 hb3Var = this.f51948b;
            if (hb3Var == null) {
                this.f51950d.m53398e().m51761b(xa3Var.mo48167M0());
            } else {
                hb3Var.m50289a(xa3Var);
                hb3Var.m50296h();
            }
        }
        ih1 ih1Var = this.f51949c;
        if (ih1Var != null) {
            String strM918a = this.f51950d.m53397d().m918a();
            if (TextUtils.isEmpty(strM918a)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(strM918a);
                Parcelable.Creator<zzt> creator = zzt.CREATOR;
                String strOptString = jSONObject.optString("type");
                String strOptString2 = jSONObject.optString("precision");
                String strOptString3 = jSONObject.optString("currency");
                long jOptLong = jSONObject.optLong("value", 0L);
                int iHashCode = strOptString.hashCode();
                int i11 = 3;
                if (iHashCode != 66934) {
                    if (iHashCode != 66944) {
                        if (iHashCode == 1349395245 && strOptString.equals("ONE_PIXEL")) {
                            jOptLong /= 1000;
                            i10 = 3;
                        } else {
                            i10 = 0;
                        }
                    } else if (strOptString.equals("CPM")) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                } else if (strOptString.equals("CPC")) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
                int iHashCode2 = strOptString2.hashCode();
                if (iHashCode2 != -2131980260) {
                    if (iHashCode2 != 399232571) {
                        if (iHashCode2 == 1271254246 && strOptString2.equals("PUBLISHER_PROVIDED")) {
                            i11 = 2;
                        } else {
                            i11 = 0;
                        }
                    } else if (!strOptString2.equals("PRECISE")) {
                        i11 = 0;
                    }
                } else if (strOptString2.equals("ESTIMATED")) {
                    i11 = 1;
                } else {
                    i11 = 0;
                }
                ih1Var.m50739R0(new zzt(i10, i11, strOptString3, jOptLong));
            } catch (JSONException e10) {
                C19070s.m92446l().m57511l(e10, "UrlPinger.pingUrl");
            }
        }
    }
}
