package com.artillery.wechat.helper;

import com.artillery.wechat.exts.SerializationExtsKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16583c;
import np.C16590f0;
import np.C16601l;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p765yn.C20793l0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.artillery.wechat.helper.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2787k {
    /* JADX INFO: renamed from: a */
    public static final Map m12295a(String str) {
        Integer numM93802v;
        Object next;
        str.getClass();
        AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
        C16590f0 c16590f0 = abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null;
        if (c16590f0 == null || (numM93802v = C19604b0.m93802v(m12294a((AbstractC16597j) c16590f0.get("ret")))) == null || numM93802v.intValue() != 200) {
            return null;
        }
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0.get("data");
        if (abstractC16597j == null) {
            abstractC16597j = (AbstractC16597j) c16590f0.get("Data");
        }
        C16583c c16583c = abstractC16597j instanceof C16583c ? (C16583c) abstractC16597j : null;
        if (c16583c == null) {
            return null;
        }
        Map mapM97637c = C20793l0.m97637c();
        for (AbstractC16597j abstractC16597j2 : c16583c) {
            C16590f0 c16590f1 = abstractC16597j2 instanceof C16590f0 ? (C16590f0) abstractC16597j2 : null;
            if (c16590f1 != null) {
                String strM12293a = m12293a(c16590f1, "userName", "UserName", "wxid", "Wxid");
                if (!C19614g0.m93923o0(strM12293a)) {
                    Iterator it = C20803r.m97728o("remark", "Remark").iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!c16590f1.containsKey((String) next));
                    String str2 = (String) next;
                    String strM12293a2 = m12293a(c16590f1, "nickName", "NickName", "nickname");
                    String strM12294a = str2 != null ? m12294a((AbstractC16597j) c16590f1.get(str2)) : null;
                    if (strM12294a == null) {
                        strM12294a = "";
                    }
                    mapM97637c.put(strM12293a, new C2783i(strM12293a2, strM12294a, str2 != null));
                }
            }
        }
        return C20793l0.m97636b(mapM97637c);
    }

    /* JADX INFO: renamed from: a */
    public static final String m12293a(C16590f0 c16590f0, String... strArr) {
        String str;
        c16590f0.getClass();
        strArr.getClass();
        int length = strArr.length;
        int i10 = 0;
        while (true) {
            str = null;
            if (i10 >= length) {
                break;
            }
            String strM12294a = m12294a((AbstractC16597j) c16590f0.get(strArr[i10]));
            str = strM12294a.length() > 0 ? strM12294a : null;
            if (str != null) {
                break;
            }
            i10++;
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public static final String m12294a(AbstractC16597j abstractC16597j) {
        if (!(abstractC16597j instanceof AbstractC16596i0)) {
            return abstractC16597j instanceof C16590f0 ? m12294a((AbstractC16597j) ((C16590f0) abstractC16597j).get("string")) : "";
        }
        String strM83234g = C16601l.m83234g((AbstractC16596i0) abstractC16597j);
        if (strM83234g == null) {
            strM83234g = "";
        }
        String string = C19614g0.m93920m1(strM83234g).toString();
        if (C15526s.m79938b(string, "null")) {
            string = null;
        }
        return string == null ? "" : string;
    }
}
