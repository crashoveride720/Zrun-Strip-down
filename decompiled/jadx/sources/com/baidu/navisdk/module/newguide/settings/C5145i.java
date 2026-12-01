package com.baidu.navisdk.module.newguide.settings;

import android.text.TextUtils;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.shortcut.repository.C5157a;
import com.baidu.navisdk.module.newguide.settings.voice.C5176c;
import com.baidu.navisdk.module.routepreference.C5271i;
import com.baidu.navisdk.module.routepreference.C5272j;
import com.baidu.navisdk.p159ui.routeguide.repository.AbstractC7027a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5145i extends AbstractC7027a {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5152e> f24859a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C5155a> f24860b;

    /* JADX INFO: renamed from: c */
    private ArrayList<C5272j> f24861c;

    /* JADX INFO: renamed from: d */
    private C1014a0<ArrayList<C5152e>> f24862d = new C1014a0<>();

    /* JADX INFO: renamed from: e */
    private C1014a0<ArrayList<C5155a>> f24863e = new C1014a0<>();

    /* JADX INFO: renamed from: f */
    private C1014a0<ArrayList<C5272j>> f24864f = new C1014a0<>();

    /* JADX INFO: renamed from: g */
    private C5143g f24865g;

    public C5145i() {
        if (C4820j.m21710e()) {
            this.f24865g = new C5143g();
        }
    }

    /* JADX INFO: renamed from: a */
    private C5152e m24008a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsRepository", "createGroupModel: " + i10);
        }
        C5152e c5152e = new C5152e();
        c5152e.f24884a = i10;
        switch (i10) {
            case 1:
                c5152e.f24885b = "快捷功能";
                return c5152e;
            case 2:
                c5152e.f24885b = "导航路线";
                return c5152e;
            case 3:
                c5152e.f24885b = "导航语音";
                return c5152e;
            case 4:
                c5152e.f24885b = "导航显示";
                return c5152e;
            case 5:
                c5152e.f24885b = "辅助功能";
                if (EnumC4802b.FUNC_ASSIST_ITEMS.m21675b()) {
                    return c5152e;
                }
                return null;
            case 6:
                c5152e.f24885b = "虚拟人设置";
                return c5152e;
            case 7:
                c5152e.f24885b = "语音包";
                return c5152e;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private static String m24009i() {
        return "1&7&2&4&3&&5";
    }

    /* JADX INFO: renamed from: j */
    private void m24010j() {
        ArrayList<C5272j> arrayList = this.f24861c;
        if (arrayList == null) {
            this.f24861c = new ArrayList<>(C5271i.m25081i().m25090c().size());
        } else {
            arrayList.clear();
        }
        this.f24861c.addAll(C5271i.m25081i().m25090c());
        for (C5272j c5272j : this.f24861c) {
            c5272j.f25761d = c5272j.m25093a();
            c5272j.f25760c = c5272j.m25095c();
        }
        m37435a(this.f24864f, this.f24861c);
    }

    /* JADX INFO: renamed from: k */
    private void m24011k() {
        C5152e c5152eM24008a;
        String proSettingGroupRank = BNCommSettingManager.getInstance().getProSettingGroupRank();
        if (TextUtils.isEmpty(proSettingGroupRank)) {
            proSettingGroupRank = m24009i();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSettingsRepository", "loadSettingGroup: " + proSettingGroupRank);
        }
        String[] strArrSplit = proSettingGroupRank.split("&");
        if (strArrSplit.length == 0) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c("RGSettingsRepository", "loadSettingGroup rankIds.length == 0");
                return;
            }
            return;
        }
        ArrayList<C5152e> arrayList = this.f24859a;
        if (arrayList == null) {
            this.f24859a = new ArrayList<>(strArrSplit.length);
        } else {
            arrayList.clear();
        }
        for (String str : strArrSplit) {
            try {
                int i10 = Integer.parseInt(str);
                if ((!C4627a.m20760i().m20768c() || i10 != 7) && ((i10 != 2 || EnumC4802b.FUNC_SETTING_ROUTE_SORT.m21675b()) && (c5152eM24008a = m24008a(i10)) != null)) {
                    this.f24859a.add(c5152eM24008a);
                }
            } catch (Exception e10) {
                if (EnumC7268i.PRO_NAV.m38117c()) {
                    EnumC7268i.PRO_NAV.m38116c("RGSettingsRepository", "loadSettingGroup: " + e10.toString());
                }
            }
        }
        m37435a(this.f24862d, this.f24859a);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1063x<C5176c> m24014b() {
        return this.f24865g.m23992a();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1063x<ArrayList<C5152e>> m24015c() {
        return this.f24862d;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC1063x<ArrayList<C5272j>> m24016d() {
        return this.f24864f;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC1063x<ArrayList<C5155a>> m24017e() {
        return this.f24863e;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1063x<ArrayList<C5176c>> m24018f() {
        return this.f24865g.m23993b();
    }

    /* JADX INFO: renamed from: g */
    public void m24019g() {
        m24011k();
        m24020h();
        m24010j();
        C5143g c5143g = this.f24865g;
        if (c5143g != null) {
            c5143g.m23995d();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m24020h() {
        ArrayList<C5155a> arrayListM24065b = new C5157a().m24065b();
        if (arrayListM24065b.equals(this.f24860b)) {
            return;
        }
        this.f24860b = arrayListM24065b;
        m37435a(this.f24863e, arrayListM24065b);
    }

    /* JADX INFO: renamed from: a */
    public void m24013a(boolean z10) {
        ArrayList<C5155a> arrayListM24065b = new C5157a().m24065b();
        if (!arrayListM24065b.equals(this.f24860b) || z10) {
            this.f24860b = arrayListM24065b;
            m37435a(this.f24863e, arrayListM24065b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24012a() {
        ArrayList<C5152e> arrayList = this.f24859a;
        if (arrayList != null) {
            arrayList.clear();
            m37435a(this.f24862d, this.f24859a);
        }
        ArrayList<C5155a> arrayList2 = this.f24860b;
        if (arrayList2 != null) {
            arrayList2.clear();
            m37435a(this.f24863e, this.f24860b);
        }
        ArrayList<C5272j> arrayList3 = this.f24861c;
        if (arrayList3 != null) {
            arrayList3.clear();
            m37435a(this.f24864f, this.f24861c);
        }
    }
}
