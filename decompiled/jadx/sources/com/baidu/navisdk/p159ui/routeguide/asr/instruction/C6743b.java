package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.module.asr.instructions.C4981c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6743b {
    /* JADX INFO: renamed from: a */
    public static void m33938a(C5978b c5978b, HashSet<String> hashSet) {
        C6745d.m33950c(c5978b);
        C6747f.m33962a();
        C4981c.m22801a();
        HashMap<String, AbstractC4334a> mapM19246g = C4338e.m19198E().m19246g();
        if (hashSet != null) {
            Iterator<Map.Entry<String, AbstractC4334a>> it = mapM19246g.entrySet().iterator();
            while (it.hasNext()) {
                if (hashSet.contains(it.next().getKey())) {
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33937a(C5978b c5978b) {
        m33938a(c5978b, null);
    }
}
