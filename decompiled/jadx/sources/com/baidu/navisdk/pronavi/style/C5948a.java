package com.baidu.navisdk.pronavi.style;

import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5948a {

    /* JADX INFO: renamed from: a */
    private List<Integer> f28133a;

    /* JADX INFO: renamed from: b */
    private HashMap<String, ? super AbstractC5951d> f28134b;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m28952a(List<Integer> list) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGChangNewStyleItem", "isSupportScenes: ");
        }
        if (list != null && list.isEmpty()) {
            return true;
        }
        List<Integer> list2 = this.f28133a;
        if (list2 != null && list2.isEmpty()) {
            return true;
        }
        list.getClass();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            List<Integer> list3 = this.f28133a;
            if (list3 != null && list3.contains(Integer.valueOf(iIntValue))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.style.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final HashMap<String, ? super AbstractC5951d> m28951a() {
        return this.f28134b;
    }
}
