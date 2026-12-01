package com.baidu.navisdk.module.brule.matchpage;

import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.InterfaceC4480n;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5002f {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.f$b */
    public static class b implements InterfaceC4480n {
        private b() {
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo19800a(List<String> list) {
            return C5369b.m25766i().mo21372e() ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_RESETVALUE;
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: e */
        public String mo19801e() {
            return "car";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.f$c */
    public static class c implements InterfaceC4480n {
        private c() {
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo19800a(List<String> list) {
            return C5369b.m25766i().mo21371d() ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_RESETVALUE;
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: e */
        public String mo19801e() {
            return "motor";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.f$d */
    public static class d implements InterfaceC4480n {
        private d() {
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo19800a(List<String> list) {
            return C5369b.m25766i().mo21374g() ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_RESETVALUE;
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: e */
        public String mo19801e() {
            return "newEng";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.matchpage.f$e */
    public static class e implements InterfaceC4480n {
        private e() {
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: a */
        public EnumC4482d mo19800a(List<String> list) {
            return C5369b.m25766i().mo21375h() ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_RESETVALUE;
        }

        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4480n
        /* JADX INFO: renamed from: e */
        public String mo19801e() {
            return "truck";
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4480n m22861a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4480n m22862b() {
        return new c();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4480n m22863c() {
        return new d();
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC4480n m22864d() {
        return new e();
    }
}
