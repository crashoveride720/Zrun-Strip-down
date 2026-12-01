package com.artillery.wechat.helper;

import com.artillery.wechat.model.CheckOnlineLoginInfo;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2776e0 {

    /* JADX INFO: renamed from: a */
    public final Boolean f13365a;

    /* JADX INFO: renamed from: b */
    public final CheckOnlineLoginInfo f13366b;

    public /* synthetic */ C2776e0(Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo, int i10, C15509j c15509j) {
        this(bool, (i10 & 2) != 0 ? null : checkOnlineLoginInfo);
    }

    /* JADX INFO: renamed from: a */
    public final CheckOnlineLoginInfo m12229a() {
        return this.f13366b;
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m12230b() {
        return this.f13365a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2776e0)) {
            return false;
        }
        C2776e0 c2776e0 = (C2776e0) obj;
        return C15526s.m79938b(this.f13365a, c2776e0.f13365a) && C15526s.m79938b(this.f13366b, c2776e0.f13366b);
    }

    public int hashCode() {
        Boolean bool = this.f13365a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        CheckOnlineLoginInfo checkOnlineLoginInfo = this.f13366b;
        return iHashCode + (checkOnlineLoginInfo != null ? checkOnlineLoginInfo.hashCode() : 0);
    }

    public String toString() {
        return "OnlineAccountCheck(online=" + this.f13365a + ", loginInfo=" + this.f13366b + ")";
    }

    public C2776e0(Boolean bool, CheckOnlineLoginInfo checkOnlineLoginInfo) {
        this.f13365a = bool;
        this.f13366b = checkOnlineLoginInfo;
    }
}
