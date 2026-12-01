package com.baidu.navisdk.pronavi.p139hd.hdnavi;

import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.module.carlogo.C5007a;
import com.baidu.navisdk.module.carlogo.control.C5010c;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5631b {

    /* JADX INFO: renamed from: a */
    private HashMap<Integer, Boolean> f27286a;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m27478a(int i10, String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDResource", "setHDCarLogoData: " + i10 + ", " + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (m27482a(i10)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHDResource", "setHDCarLogoData: isSettingOrDone");
                return;
            }
            return;
        }
        m27479a(i10, false);
        String strM22923d = C5007a.m22923d(str, "");
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDResource", "setHDCarLogoData: " + strM22923d);
        }
        if (TextUtils.isEmpty(strM22923d)) {
            C5010c.m22980c().m23004b(Integer.MAX_VALUE - i10, str, new b(i10), false, 200, false);
        } else {
            BNMapController.getInstance().setDIYDataToMap(i10, strM22923d, null);
            m27479a(i10, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m27483b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDResource", "removeSetDiyResult: " + i10);
        }
        HashMap<Integer, Boolean> map = this.f27286a;
        if (map != null) {
            map.remove(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m27485b() {
        SparseArray<String> sparseArray = C5044f.m23195c().f24096H.f24439g;
        sparseArray.getClass();
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            String str = sparseArray.get(iKeyAt);
            str.getClass();
            m27478a(iKeyAt, str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.hd.hdnavi.b$b */
    public static final class b implements InterfaceC5021d {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f27288b;

        public b(int i10) {
            this.f27288b = i10;
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22941a(String str, String str2) {
            str.getClass();
            str2.getClass();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHDResource", "setHDCarLogoData downloadHDLogo(), filePath = " + str2 + ",url = " + str);
            }
            BNMapController.getInstance().setDIYDataToMap(this.f27288b, str2, null);
            C5631b.this.m27479a(this.f27288b, true);
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22940a(String str) {
            str.getClass();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHDResource", "setHDCarLogoData downloadHDLogo.onFailed: " + str);
            }
            C5631b.this.m27483b(this.f27288b);
        }

        @Override // com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d
        /* JADX INFO: renamed from: a */
        public void mo22938a(int i10, String str) {
            str.getClass();
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGHDResource", "setHDCarLogoData downloadHDLogo(), url =" + str + ", progress = " + i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final boolean m27482a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDResource", "isSettingOrDone: " + i10);
        }
        HashMap<Integer, Boolean> map = this.f27286a;
        return map != null && map.containsKey(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m27479a(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHDResource", "updateSetDiyResult: " + i10 + ", b:" + z10);
        }
        if (this.f27286a == null) {
            this.f27286a = new HashMap<>(8, 1.0f);
        }
        Integer numValueOf = Integer.valueOf(i10);
        Boolean boolValueOf = Boolean.valueOf(z10);
        HashMap<Integer, Boolean> map = this.f27286a;
        map.getClass();
        map.put(numValueOf, boolValueOf);
    }

    /* JADX INFO: renamed from: a */
    public final void m27484a() {
        HashMap<Integer, Boolean> map = this.f27286a;
        if (map != null) {
            map.clear();
        }
        this.f27286a = null;
    }
}
