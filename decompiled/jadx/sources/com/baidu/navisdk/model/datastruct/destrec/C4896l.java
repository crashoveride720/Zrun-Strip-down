package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.SubParkingInfo;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C4896l {

    /* JADX INFO: renamed from: e */
    public static final a f23320e = new a(null);

    /* JADX INFO: renamed from: a */
    private String f23321a = "";

    /* JADX INFO: renamed from: b */
    private int f23322b;

    /* JADX INFO: renamed from: c */
    private int f23323c;

    /* JADX INFO: renamed from: d */
    private int f23324d;

    /* JADX INFO: renamed from: a */
    public final void m22345a(String str) {
        str.getClass();
        this.f23321a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4896l)) {
            return false;
        }
        C4896l c4896l = (C4896l) obj;
        return C15526s.m79938b(this.f23321a, c4896l.f23321a) && this.f23322b == c4896l.f23322b && this.f23323c == c4896l.f23323c && this.f23324d == c4896l.f23324d;
    }

    public int hashCode() {
        return (((((this.f23321a.hashCode() * 31) + this.f23322b) * 31) + this.f23323c) * 31) + this.f23324d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.l$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4896l m22347a(SubParkingInfo subParkingInfo) {
            C4896l c4896l = new C4896l();
            if (subParkingInfo != null) {
                String stringUtf8 = subParkingInfo.getName().toStringUtf8();
                stringUtf8.getClass();
                c4896l.f23321a = stringUtf8;
                c4896l.f23322b = subParkingInfo.getParkTotal();
                c4896l.f23323c = subParkingInfo.getParkLeft();
                c4896l.f23324d = subParkingInfo.getStatus();
            }
            return c4896l;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22346b(int i10) {
        this.f23322b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m22344a(int i10) {
        this.f23323c = i10;
    }
}
