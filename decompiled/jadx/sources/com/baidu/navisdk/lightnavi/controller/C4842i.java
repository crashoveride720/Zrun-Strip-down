package com.baidu.navisdk.lightnavi.controller;

import android.os.Bundle;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4842i {

    /* JADX INFO: renamed from: a */
    private static int f22840a;

    /* JADX INFO: renamed from: a */
    public static void m21858a(int i10, boolean z10, int i11, Bundle bundle) {
        c cVarM21857a;
        c cVarM21857a2;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LightNaviPageStateController", "changeState, from " + f22840a + "-to-" + i10 + ",bundle:" + bundle);
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (i10 == -1 || (cVarM21857a = m21857a(i10)) == null) {
            return;
        }
        if (cVarM21857a.mo21861a(z10)) {
            int i12 = f22840a;
            if (i12 != -1 && i12 != i10 && (cVarM21857a2 = m21857a(i12)) != null) {
                cVarM21857a2.mo21862b();
            }
            f22840a = i10;
            cVarM21857a.mo21860a(i10, i11, bundle);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LightNaviPageStateController", "changeState,can not switch from " + f22840a + "-to-" + i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i$f */
    public static class f extends c {
        private f() {
            super();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public void mo21860a(int i10, int i11, Bundle bundle) {
            super.mo21860a(i10, i11, bundle);
            C4839f.m21826n().m21837c(i10, i11);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: b */
        public void mo21862b() {
            super.mo21862b();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public boolean mo21861a(boolean z10) {
            return false;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public String mo21859a() {
            return "NearbySearchState";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i$d */
    public static class d extends c {
        private d() {
            super();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public boolean mo21861a(boolean z10) {
            if (C4839f.m21826n().m21838d() != 2) {
                return true;
            }
            LogUtil.m37974e("LightNaviPageStateController", "toNearbySearchState again");
            return true;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: b */
        public void mo21862b() {
            super.mo21862b();
            C4839f.m21826n().m21842h();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public void mo21860a(int i10, int i11, Bundle bundle) {
            super.mo21860a(i10, i11, bundle);
            C4839f.m21826n().m21830a(i10, i11, bundle);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public String mo21859a() {
            return "NearbySearchState";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i$c */
    public static class c {
        private c() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo21861a(boolean z10) {
            LogUtil.m37974e("LightNaviPageStateController", getClass().getSimpleName().concat(":canSwitch"));
            return true;
        }

        /* JADX INFO: renamed from: b */
        public void mo21862b() {
            LogUtil.m37974e("LightNaviPageStateController", getClass().getSimpleName().concat(":onExit"));
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof c)) {
                return ((c) obj).mo21859a().equalsIgnoreCase(mo21859a());
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        public void mo21860a(int i10, int i11, Bundle bundle) {
            LogUtil.m37974e("LightNaviPageStateController", getClass().getSimpleName().concat(":onEnter"));
        }

        /* JADX INFO: renamed from: a */
        public String mo21859a() {
            String simpleName = getClass().getSimpleName();
            LogUtil.m37974e("LightNaviPageStateController", simpleName.concat(":getName"));
            return simpleName;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i$b */
    public static class b extends c {
        private b() {
            super();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public boolean mo21861a(boolean z10) {
            if (z10 || C4839f.m21826n().m21838d() == 1 || C4839f.m21826n().m21838d() != 2) {
                return true;
            }
            LogUtil.m37974e("LightNaviPageStateController", "during nearby search state,just wait");
            return false;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public void mo21860a(int i10, int i11, Bundle bundle) {
            super.mo21860a(i10, i11, bundle);
            C4839f.m21826n().m21829a(i10, i11);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public String mo21859a() {
            return "BrowserState";
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.i$e */
    public static class e extends c {
        private e() {
            super();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public boolean mo21861a(boolean z10) {
            if (C4839f.m21826n().m21841g()) {
                LogUtil.m37974e("LightNaviPageStateController", "yaw ing,just wait");
                return false;
            }
            if (C4839f.m21826n().m21839e()) {
                LogUtil.m37974e("LightNaviPageStateController", "cal ing,just wait");
                return false;
            }
            if (C4839f.m21826n().m21840f()) {
                LogUtil.m37974e("LightNaviPageStateController", "yaw cal fail,just wait");
                return false;
            }
            if (z10) {
                return true;
            }
            if (C4839f.m21826n().m21838d() == 2) {
                LogUtil.m37974e("LightNaviPageStateController", "during nearby search state,just wait");
                return false;
            }
            if (C4839f.m21826n().m21838d() != 0) {
                return true;
            }
            C4839f.m21826n().m21844j();
            return false;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: b */
        public void mo21862b() {
            super.mo21862b();
            C4839f.m21826n().m21843i();
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public void mo21860a(int i10, int i11, Bundle bundle) {
            super.mo21860a(i10, i11, bundle);
            C4839f.m21826n().m21835b(i10, i11);
            throw null;
        }

        @Override // com.baidu.navisdk.lightnavi.controller.C4842i.c
        /* JADX INFO: renamed from: a */
        public String mo21859a() {
            return "OperateState";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m21856a() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("LightNaviPageStateController", "getCurPageStateType mCurPageStateType = " + f22840a);
        }
        return f22840a;
    }

    /* JADX INFO: renamed from: a */
    public static c m21857a(int i10) {
        if (i10 == 0) {
            return new e();
        }
        if (i10 == 1) {
            return new b();
        }
        if (i10 == 2) {
            return new d();
        }
        if (i10 != 3) {
            return new e();
        }
        return new f();
    }
}
