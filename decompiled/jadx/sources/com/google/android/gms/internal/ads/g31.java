package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class g31 implements z21 {

    /* JADX INFO: renamed from: a */
    public final t52 f48109a;

    public g31(t52 t52Var) {
        this.f48109a = t52Var;
    }

    @Override // com.google.android.gms.internal.ads.z21
    /* JADX INFO: renamed from: a */
    public final void mo46014a(Map map) {
        String str = (String) map.get("gesture");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 97520651) {
            if (iHashCode == 109399814 && str.equals(NavigationLuaField.NAVI_LUA_NPC_SHAKE)) {
                this.f48109a.m55995f(o52.SHAKE);
                return;
            }
        } else if (str.equals("flick")) {
            this.f48109a.m55995f(o52.FLICK);
            return;
        }
        this.f48109a.m55995f(o52.NONE);
    }
}
