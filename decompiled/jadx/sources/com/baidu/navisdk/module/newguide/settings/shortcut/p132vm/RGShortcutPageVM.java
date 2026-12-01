package com.baidu.navisdk.module.newguide.settings.shortcut.p132vm;

import android.app.Application;
import android.os.Bundle;
import android.util.SparseArray;
import androidx.lifecycle.C1013a;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.abtest.model.C4932a;
import com.baidu.navisdk.module.newguide.settings.shortcut.C5153a;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.shortcut.repository.C5157a;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class RGShortcutPageVM extends C1013a {
    private static final String TAG = "RGShortcutPageVM";
    private C1014a0<SparseArray<C5155a>> mAllShortcutList;
    private C1014a0<ArrayList<C5155a>> mCustomShortcutList;
    private C5157a mRepository;
    private C1014a0<C5155a> mShortcutFuncStateChange;

    public RGShortcutPageVM(Application application, Bundle bundle) {
        super(application);
        this.mRepository = new C5157a();
        this.mCustomShortcutList = new C1014a0<>();
        this.mAllShortcutList = new C1014a0<>();
        this.mShortcutFuncStateChange = new C1014a0<>();
        ArrayList<C5155a> filterShortcutList = getFilterShortcutList();
        ArrayList<C5155a> arrayListM24065b = this.mRepository.m24065b();
        filtrationShortcutList(arrayListM24065b, filterShortcutList);
        this.mCustomShortcutList.setValue(arrayListM24065b);
        SparseArray<C5155a> sparseArrayM24063a = this.mRepository.m24063a();
        if (sparseArrayM24063a != null) {
            if (filterShortcutList != null) {
                Iterator<C5155a> it = filterShortcutList.iterator();
                while (it.hasNext()) {
                    sparseArrayM24063a.remove(it.next().f24889a);
                }
            }
            for (int i10 = 0; i10 < sparseArrayM24063a.size(); i10++) {
                C5155a c5155aValueAt = sparseArrayM24063a.valueAt(i10);
                if (c5155aValueAt != null) {
                    c5155aValueAt.f24895g = arrayListM24065b != null && arrayListM24065b.contains(c5155aValueAt);
                }
            }
        }
        this.mAllShortcutList.setValue(sparseArrayM24063a);
    }

    private void changeAllShortcutState(C5155a c5155a, boolean z10) {
        C1014a0<SparseArray<C5155a>> c1014a0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "changeAllShortcutState:" + c5155a + ", isSelected:" + z10);
        }
        if (c5155a == null || (c1014a0 = this.mAllShortcutList) == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38122e(TAG, "changeAllShortcutState null");
                return;
            }
            return;
        }
        SparseArray<C5155a> value = c1014a0.getValue();
        if (value == null || value.size() == 0) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "changeAllShortcutState funDataList null");
            }
        } else {
            C5155a c5155a2 = value.get(c5155a.f24889a);
            if (c5155a2 != null) {
                c5155a2.f24895g = z10;
            }
            this.mShortcutFuncStateChange.setValue(c5155a2);
        }
    }

    private void filtrationShortcutList(ArrayList<C5155a> arrayList, ArrayList<C5155a> arrayList2) {
        if (arrayList == null || arrayList.isEmpty() || arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        for (C5155a c5155a : arrayList2) {
            if (c5155a != null) {
                arrayList.remove(c5155a);
            }
        }
    }

    private ArrayList<C5155a> getFilterShortcutList() {
        ArrayList<C5155a> arrayList = new ArrayList<>(2);
        if (EnumC4802b.FUNC_AR.m21675b() && C4932a.m22589v()) {
            return arrayList;
        }
        arrayList.add(new C5155a(9));
        return arrayList;
    }

    public void addCustomShortcut(C5155a c5155a) {
        C1014a0<ArrayList<C5155a>> c1014a0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "addCustomShortcut:" + c5155a);
        }
        if (c5155a == null || (c1014a0 = this.mCustomShortcutList) == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "addCustomShortcut null");
                return;
            }
            return;
        }
        ArrayList<C5155a> value = c1014a0.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (value.contains(c5155a)) {
            TipTool.onCreateToastDialog(getApplication(), JarUtils.getResources().getString(C4662R.string.nsdk_custom_shortcut_added_tips, c5155a.f24890b));
            return;
        }
        if (value.size() >= 11) {
            TipTool.onCreateToastDialog(getApplication(), JarUtils.getResources().getString(C4662R.string.nsdk_custom_shortcut_add_max_tips));
            return;
        }
        C5155a c5155aM24023a = C5153a.m24023a(c5155a.f24889a);
        c5155aM24023a.f24891c = C5153a.m24026c(c5155a.f24889a);
        value.add(c5155aM24023a);
        this.mCustomShortcutList.setValue(value);
        C5157a c5157a = this.mRepository;
        if (c5157a != null) {
            c5157a.m24064a(value);
        }
        changeAllShortcutState(c5155a, true);
    }

    public void changeCustomShortcutPosition(ArrayList<C5155a> arrayList) {
        C1014a0<ArrayList<C5155a>> c1014a0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "changeCustomShortcutPosition:" + arrayList);
        }
        if (arrayList == null || (c1014a0 = this.mCustomShortcutList) == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "changeCustomShortcutPosition null");
            }
        } else {
            if (!arrayList.equals(c1014a0.getValue())) {
                this.mCustomShortcutList.setValue(arrayList);
            }
            C5157a c5157a = this.mRepository;
            if (c5157a != null) {
                c5157a.m24064a(arrayList);
            }
        }
    }

    public C1014a0<SparseArray<C5155a>> getAllShortcutLiveData() {
        return this.mAllShortcutList;
    }

    public C1014a0<ArrayList<C5155a>> getCustomShortcutLiveData() {
        return this.mCustomShortcutList;
    }

    public C1014a0<C5155a> getShortcutStateChangeLiveData() {
        return this.mShortcutFuncStateChange;
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38117c()) {
            enumC7268i.m38122e(TAG, "onCleared");
        }
    }

    public boolean removeCustomShortcut(int i10) {
        C5155a next;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "removeCustomShortcut: " + i10);
        }
        if (i10 <= 0) {
            return false;
        }
        C1014a0<ArrayList<C5155a>> c1014a0 = this.mCustomShortcutList;
        if (c1014a0 == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "removeCustomShortcut mCustomShortcutList is null ");
            }
            return false;
        }
        ArrayList<C5155a> value = c1014a0.getValue();
        if (value == null || value.isEmpty()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "removeCustomShortcut funDataList is null ");
            }
            return false;
        }
        Iterator<C5155a> it = value.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (next != null && next.f24889a == i10) {
                return removeCustomShortcut(next);
            }
        }
        next = null;
        return removeCustomShortcut(next);
    }

    public void restoreDefaultCustom() {
        ArrayList<C5155a> arrayListM24066c;
        BNCommSettingManager.getInstance().saveProCustomShortcutFun("");
        C5157a c5157a = this.mRepository;
        if (c5157a != null) {
            arrayListM24066c = c5157a.m24066c();
            this.mCustomShortcutList.setValue(arrayListM24066c);
        } else {
            arrayListM24066c = null;
        }
        SparseArray<C5155a> value = this.mAllShortcutList.getValue();
        if (arrayListM24066c != null && value != null) {
            int size = value.size();
            for (int i10 = 0; i10 < size; i10++) {
                C5155a c5155aValueAt = value.valueAt(i10);
                if (c5155aValueAt != null) {
                    c5155aValueAt.f24895g = arrayListM24066c.contains(c5155aValueAt);
                }
            }
        }
        this.mAllShortcutList.setValue(value);
    }

    private boolean removeCustomShortcut(C5155a c5155a) {
        C1014a0<ArrayList<C5155a>> c1014a0;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "removeCustomShortcut:" + c5155a);
        }
        if (c5155a != null && (c1014a0 = this.mCustomShortcutList) != null) {
            ArrayList<C5155a> value = c1014a0.getValue();
            if (value == null) {
                return false;
            }
            value.remove(c5155a);
            this.mCustomShortcutList.setValue(value);
            C5157a c5157a = this.mRepository;
            if (c5157a != null) {
                c5157a.m24064a(value);
            }
            changeAllShortcutState(c5155a, false);
            return true;
        }
        if (enumC7268i.m38117c()) {
            enumC7268i.m38116c(TAG, "delCustomShortcut null");
        }
        return false;
    }

    public void addCustomShortcut(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "addCustomShortcut shortcutId:" + i10);
        }
        if (i10 <= 0) {
            return;
        }
        C1014a0<SparseArray<C5155a>> c1014a0 = this.mAllShortcutList;
        if (c1014a0 == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "addCustomShortcut null");
                return;
            }
            return;
        }
        SparseArray<C5155a> value = c1014a0.getValue();
        if (value != null && value.size() != 0) {
            addCustomShortcut(value.get(i10));
        } else if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "addCustomShortcut funDataList is null ");
        }
    }
}
