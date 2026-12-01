package com.artillery.wechat.helper;

import com.artillery.wechat.model.ProxyResult;
import com.baidu.p055ar.C2923a0;
import java.io.IOException;
import kotlin.jvm.internal.C15526s;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16601l;
import p490n6.C16412h0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.j0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2786j0 {
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0090, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final String m12291a(String str) throws IOException {
        String str2;
        AbstractC16596i0 abstractC16596i0M83240m;
        String strM83234g;
        AbstractC16596i0 abstractC16596i0M83240m2;
        Integer numM83238k;
        AbstractC16596i0 abstractC16596i0M83240m3;
        str.getClass();
        C16590f0 c16590f0M83239l = C16601l.m83239l(AbstractC16581b.f86297d.m83168f(str));
        AbstractC16597j abstractC16597j = (AbstractC16597j) c16590f0M83239l.get("success");
        boolean z10 = false;
        if ((abstractC16597j == null || (abstractC16596i0M83240m3 = C16601l.m83240m(abstractC16597j)) == null) ? false : C15526s.m79938b(C16601l.m83233f(abstractC16596i0M83240m3), Boolean.TRUE)) {
            AbstractC16597j abstractC16597j2 = (AbstractC16597j) c16590f0M83239l.get("code");
            if (((abstractC16597j2 == null || (abstractC16596i0M83240m2 = C16601l.m83240m(abstractC16597j2)) == null || (numM83238k = C16601l.m83238k(abstractC16596i0M83240m2)) == null || numM83238k.intValue() != 0) ? false : true) != false) {
                Object obj = c16590f0M83239l.get("data");
                AbstractC16596i0 abstractC16596i0 = obj instanceof AbstractC16596i0 ? (AbstractC16596i0) obj : null;
                if (abstractC16596i0 != null && abstractC16596i0.mo83175i()) {
                    z10 = true;
                }
                if (z10) {
                    return str;
                }
                C16412h0.m82600a("平台语音转写响应缺少文本 data");
                return null;
            }
        }
        AbstractC16597j abstractC16597j3 = (AbstractC16597j) c16590f0M83239l.get("message");
        if (abstractC16597j3 == null || (abstractC16596i0M83240m = C16601l.m83240m(abstractC16597j3)) == null || (strM83234g = C16601l.m83234g(abstractC16596i0M83240m)) == null) {
            str2 = "平台语音转写失败（code=" + c16590f0M83239l.get("code") + "）";
        } else {
            str2 = C19614g0.m93923o0(strM83234g) ? null : strM83234g;
            if (str2 == null) {
                str2 = "平台语音转写失败（code=" + c16590f0M83239l.get("code") + "）";
            }
        }
        C2923a0.m12816a(str2);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12292a(ProxyResult proxyResult) {
        proxyResult.getClass();
        return !C15526s.m79938b(proxyResult.getAsrMode(), "server");
    }
}
