package com.artillery.wechat.helper;

import com.artillery.wechat.exts.SerializationExtsKt;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16597j;
import np.C16583c;
import np.C16590f0;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p765yn.C20793l0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2793n {
    /* JADX INFO: renamed from: a */
    public static final C2795o m12349a(String str, String str2) {
        Integer numM93802v;
        AbstractC16597j abstractC16597j;
        str.getClass();
        str2.getClass();
        AbstractC16597j abstractC16597jM83168f = SerializationExtsKt.getDefaultJson().m83168f(str);
        C16590f0 c16590f0 = abstractC16597jM83168f instanceof C16590f0 ? (C16590f0) abstractC16597jM83168f : null;
        if (c16590f0 == null || (numM93802v = C19604b0.m93802v(AbstractC2787k.m12294a((AbstractC16597j) c16590f0.get("ret")))) == null || numM93802v.intValue() != 200) {
            return null;
        }
        AbstractC16597j abstractC16597j2 = (AbstractC16597j) c16590f0.get("data");
        if (abstractC16597j2 == null) {
            abstractC16597j2 = (AbstractC16597j) c16590f0.get("Data");
        }
        C16590f0 c16590f1 = abstractC16597j2 instanceof C16590f0 ? (C16590f0) abstractC16597j2 : null;
        String strM12293a = c16590f1 != null ? AbstractC2787k.m12293a(c16590f1, "chatroomId", "ChatroomId") : null;
        if (strM12293a == null) {
            strM12293a = "";
        }
        if (strM12293a.length() > 0 && !C15526s.m79938b(strM12293a, str2)) {
            return null;
        }
        C16583c c16583c = abstractC16597j2 instanceof C16583c ? (C16583c) abstractC16597j2 : null;
        if (c16583c == null) {
            if (c16590f1 == null || (abstractC16597j = (AbstractC16597j) c16590f1.get("memberList")) == null) {
                abstractC16597j = c16590f1 != null ? (AbstractC16597j) c16590f1.get("MemberList") : null;
            }
            c16583c = abstractC16597j instanceof C16583c ? (C16583c) abstractC16597j : null;
            if (c16583c == null) {
                return null;
            }
        }
        Map mapM97637c = C20793l0.m97637c();
        for (AbstractC16597j abstractC16597j3 : c16583c) {
            C16590f0 c16590f2 = abstractC16597j3 instanceof C16590f0 ? (C16590f0) abstractC16597j3 : null;
            if (c16590f2 != null) {
                String strM12293a2 = AbstractC2787k.m12293a(c16590f2, "userName", "UserName", "wxid", "Wxid");
                String strM12293a3 = AbstractC2787k.m12293a(c16590f2, "DisplayName", "displayName", "memberNickName", "Remark", "remark", "NickName", "nickName", "nickname");
                if (!C19614g0.m93923o0(strM12293a2) && !C19614g0.m93923o0(strM12293a3)) {
                    mapM97637c.put(strM12293a2, strM12293a3);
                }
            }
        }
        Map mapM97636b = C20793l0.m97636b(mapM97637c);
        String strM12293a4 = c16590f1 != null ? AbstractC2787k.m12293a(c16590f1, "nickName", "NickName") : null;
        return new C2795o(strM12293a4 != null ? strM12293a4 : "", mapM97636b);
    }
}
