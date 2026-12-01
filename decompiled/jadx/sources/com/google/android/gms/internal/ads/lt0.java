package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Map;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class lt0 implements eb0 {
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        is0 is0Var = (is0) obj;
        bx0 bx0VarMo50849H0 = is0Var.mo50849H0();
        if (bx0VarMo50849H0 == null) {
            try {
                bx0 bx0Var = new bx0(is0Var, Float.parseFloat((String) map.get("duration")), "1".equals(map.get("customControlsAllowed")), "1".equals(map.get("clickToExpandAllowed")));
                is0Var.mo50862h0(bx0Var);
                bx0VarMo50849H0 = bx0Var;
            } catch (NullPointerException e10) {
                e = e10;
                Throwable th2 = e;
                int i10 = C21183m1.f102850b;
                C0195o.m905d("Unable to parse videoMeta message.", th2);
                C19070s.m92446l().m57511l(th2, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e11) {
                e = e11;
                Throwable th3 = e;
                int i11 = C21183m1.f102850b;
                C0195o.m905d("Unable to parse videoMeta message.", th3);
                C19070s.m92446l().m57511l(th3, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float f10 = Float.parseFloat((String) map.get("duration"));
        boolean zEquals = "1".equals(map.get("muted"));
        float f11 = Float.parseFloat((String) map.get("currentTime"));
        int i12 = Integer.parseInt((String) map.get("playbackState"));
        if (i12 < 0 || i12 > 3) {
            i12 = 0;
        }
        String str = (String) map.get("aspectRatio");
        float f12 = TextUtils.isEmpty(str) ? LlmConfig.TEMPERATURE_MIN : Float.parseFloat(str);
        if (C0195o.m911j(3)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(f11).length() + 45 + String.valueOf(f10).length() + 13 + String.valueOf(zEquals).length() + 19 + String.valueOf(i12).length() + 17 + String.valueOf(str).length());
            sb2.append("Video Meta GMSG: currentTime : ");
            sb2.append(f11);
            sb2.append(" , duration : ");
            sb2.append(f10);
            sb2.append(" , isMuted : ");
            sb2.append(zEquals);
            sb2.append(" , playbackState : ");
            sb2.append(i12);
            sb2.append(" , aspectRatio : ");
            sb2.append(str);
            C0195o.m902a(sb2.toString());
        }
        bx0VarMo50849H0.m47379d6(f11, f10, i12, zEquals, f12);
    }
}
