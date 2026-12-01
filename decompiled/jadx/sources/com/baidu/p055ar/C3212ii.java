package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.ii */
/* JADX INFO: loaded from: classes.dex */
public class C3212ii implements InterfaceC3141ft {
    private Context mContext;

    /* JADX INFO: renamed from: yG */
    private C3209ig.a f15231yG;

    public C3212ii(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static void m14140c(float f10, float f11, float f12, float f13) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 10000);
        map.put("max_acc", Float.valueOf(f13));
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: a */
    public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
        if (i10 != 1901 || map == null) {
            return;
        }
        int iM13014a = C2956as.m13014a(map.get("id"), -1);
        if (iM13014a == 10001) {
            C3210ih.m14132j(this.mContext).m14134b(this.f15231yG);
        } else if (iM13014a == 10002) {
            C3210ih.m14132j(this.mContext).stop();
        } else {
            if (iM13014a != 10004) {
                return;
            }
            C3210ih.m14132j(this.mContext).m14133Q(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m14141b(C3140fs c3140fs) {
        this.f15231yG = new C3209ig.a() { // from class: com.baidu.ar.ii.1
            @Override // com.baidu.p055ar.C3209ig.a
            /* JADX INFO: renamed from: b */
            public void mo14131b(float f10, float f11, float f12, float f13) {
                C3264kf.m14463cl("acc  x " + f10 + " , y : " + f11 + " , z " + f12);
                StatisticApi.onEvent(StatisticConstants.MODEL_PHONE_SHAKE);
                C3212ii.m14140c(f10, f11, f12, f13);
            }

            @Override // com.baidu.p055ar.C3209ig.a
            public void destroy() {
            }
        };
        c3140fs.m13746c(this);
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: q */
    public List<Integer> mo13284q() {
        return Arrays.asList(1901);
    }

    public void release() {
        C3210ih.m14132j(this.mContext).destroy();
        this.f15231yG = null;
        this.mContext = null;
    }

    public void reset() {
        Context context = this.mContext;
        if (context != null) {
            try {
                C3210ih.m14132j(context).stop();
            } catch (Throwable unused) {
            }
        }
    }
}
