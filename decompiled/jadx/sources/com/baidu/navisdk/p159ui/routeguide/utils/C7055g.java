package com.baidu.navisdk.p159ui.routeguide.utils;

import com.baidu.entity.p068pb.UgcEventDynamicInfo;
import com.baidu.navisdk.ugc.utils.C6616g;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.utils.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7055g {

    /* JADX INFO: renamed from: a */
    public static final C7055g f34367a = new C7055g();

    private C7055g() {
    }

    /* JADX INFO: renamed from: a */
    public final C6616g m37685a(String str, Integer num, UgcEventDynamicInfo ugcEventDynamicInfo) {
        String strValueOf = String.valueOf(ugcEventDynamicInfo != null ? ugcEventDynamicInfo.getSubType() : 0);
        if (str == null) {
            str = "";
        }
        return new C6616g(str, String.valueOf(num), strValueOf);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37686a(int i10) {
        return i10 == 4 || i10 == 5;
    }
}
