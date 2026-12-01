package om;

import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.qix.library.bean.MassiveDialInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p467lq.C15836a;
import p585ql.C17762r;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p765yn.C20771a0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: om.i1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16935i1 {

    /* JADX INFO: renamed from: a */
    public static final C16935i1 f87367a = new C16935i1();

    /* JADX INFO: renamed from: a */
    public final Set<Integer> m84333a() {
        MassiveDialInfo value = C17762r.f90892k1.m86958a().m86852Z1().getValue();
        List<Integer> serials = value != null ? value.getSerials() : null;
        if (serials != null) {
            return C20771a0.m97519H0(serials);
        }
        String strM99174n = C21275b0.f103086a.m99174n("massive_dial_id", "");
        List listM93878O0 = C19614g0.m93878O0(strM99174n == null ? "" : strM99174n, new char[]{','}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM93878O0.iterator();
        while (it.hasNext()) {
            Integer numM93802v = C19604b0.m93802v(C19614g0.m93920m1((String) it.next()).toString());
            if (numM93802v != null) {
                arrayList.add(numM93802v);
            }
        }
        return C20771a0.m97519H0(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m84334b(String str, int i10) {
        str.getClass();
        Set<Integer> setM84333a = m84333a();
        Integer numM93802v = i10 == 2 ? C19604b0.m93802v(C19614g0.m93900c1(str, JNISearchConst.LAYER_ID_DIVIDER, null, 2, null)) : C19604b0.m93802v(str);
        if (numM93802v == null) {
            C15836a.f84054a.m80962q("MassiveDial").mo80959n("安装状态: dialId='" + str + "' 无法解析为数字, platform=" + i10 + ", 设备序列号=" + setM84333a, new Object[0]);
            return false;
        }
        int iIntValue = i10 == 2 ? numM93802v.intValue() + 10000 : numM93802v.intValue();
        boolean zContains = setM84333a.contains(Integer.valueOf(iIntValue));
        C15836a.f84054a.m80962q("MassiveDial").mo80953a("安装状态: dialId=" + str + ", platform=" + i10 + ", serial=" + iIntValue + ", installed=" + zContains + ", 设备序列号=" + setM84333a, new Object[0]);
        return zContains;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m84335c() {
        return C17762r.f90892k1.m86958a().m86800K2();
    }

    /* JADX INFO: renamed from: d */
    public final String m84336d(String str) {
        str.getClass();
        return C19614g0.m93914j1(C19614g0.m93898b1(str, '/', null, 2, null), '.', null, 2, null);
    }
}
