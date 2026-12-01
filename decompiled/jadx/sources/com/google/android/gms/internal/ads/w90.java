package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import java.util.Map;
import java.util.regex.Pattern;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class w90 implements eb0 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f58971a = Pattern.compile("^[a-zA-Z]([a-zA-Z0-9]|:|-|_)*$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f58972b = Pattern.compile("^[0-9]*(,[0-9]*)*$");

    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        sv0 sv0Var = (sv0) obj;
        String str = (String) map.get(C11902a.f67838w);
        if ("tick".equals(str)) {
            String str2 = (String) map.get(AnnotatedPrivateKey.LABEL);
            String str3 = (String) map.get("start_label");
            String str4 = (String) map.get("timestamp");
            if (TextUtils.isEmpty(str2)) {
                int i10 = C21183m1.f102850b;
                C0195o.m907f("No label given for CSI tick.");
                return;
            }
            s30 s30Var = b40.f43676T2;
            if (((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() && !f58971a.matcher(str2).matches()) {
                int i11 = C21183m1.f102850b;
                C0195o.m902a("Invalid label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                return;
            }
            if (TextUtils.isEmpty(str4)) {
                int i12 = C21183m1.f102850b;
                C0195o.m907f("No timestamp given for CSI tick.");
                return;
            }
            try {
                long jMo89627a = C19070s.m92449o().mo89627a() + (Long.parseLong(str4) - C19070s.m92449o().mo89628b());
                if (true == TextUtils.isEmpty(str3)) {
                    str3 = "native:view_load";
                }
                if (!((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() || f58971a.matcher(str3).matches()) {
                    sv0Var.mo50854N0().m54105b(str2, str3, jMo89627a);
                    return;
                } else {
                    int i13 = C21183m1.f102850b;
                    C0195o.m902a("Invalid start label given for CSI tick. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
                    return;
                }
            } catch (NumberFormatException e10) {
                int i14 = C21183m1.f102850b;
                C0195o.m908g("Malformed timestamp for CSI tick.", e10);
                return;
            }
        }
        if ("experiment".equals(str)) {
            String str5 = (String) map.get("value");
            if (TextUtils.isEmpty(str5)) {
                int i15 = C21183m1.f102850b;
                C0195o.m907f("No value given for CSI experiment.");
                return;
            }
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43676T2)).booleanValue() || f58972b.matcher(str5).matches()) {
                sv0Var.mo50854N0().m54106c().m54948d("e", str5);
                return;
            } else {
                int i16 = C21183m1.f102850b;
                C0195o.m902a("Invalid value given for CSI experiment. Should be a comma separated list of numbers.");
                return;
            }
        }
        if ("extra".equals(str)) {
            String str6 = (String) map.get("name");
            String str7 = (String) map.get("value");
            if (TextUtils.isEmpty(str7)) {
                int i17 = C21183m1.f102850b;
                C0195o.m907f("No value given for CSI extra.");
                return;
            }
            if (TextUtils.isEmpty(str6)) {
                int i18 = C21183m1.f102850b;
                C0195o.m907f("No name given for CSI extra.");
                return;
            }
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43676T2)).booleanValue() || f58971a.matcher(str6).matches()) {
                sv0Var.mo50854N0().m54106c().m54948d(str6, str7);
            } else {
                int i19 = C21183m1.f102850b;
                C0195o.m902a("Invalid name given for CSI extra. Should start with a letter and only alphanumerics, :, -, _ are allowed.");
            }
        }
    }
}
