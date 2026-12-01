package com.google.android.gms.internal.ads;

import com.baidu.p055ar.arplay.core.message.ARPMessageType;

/* JADX INFO: loaded from: classes4.dex */
public final class fv5 implements iv5 {
    @Override // com.google.android.gms.internal.ads.iv5
    /* JADX INFO: renamed from: a */
    public final int mo49461a(lv5 lv5Var) {
        return lv5Var.f52285t != null ? 1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.iv5
    /* JADX INFO: renamed from: b */
    public final bv5 mo49462b(dv5 dv5Var, lv5 lv5Var) {
        if (lv5Var.f52285t == null) {
            return null;
        }
        return new jv5(new av5(new kv5(1), ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS));
    }
}
