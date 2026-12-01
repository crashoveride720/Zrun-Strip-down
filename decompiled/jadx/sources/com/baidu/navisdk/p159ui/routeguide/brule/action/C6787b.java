package com.baidu.navisdk.p159ui.routeguide.brule.action;

import android.text.TextUtils;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.data.C4483a;
import com.baidu.navisdk.behavrules.data.InterfaceC4485c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.brule.action.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6787b implements InterfaceC4464b<C4360a> {
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo19393a(C4360a c4360a) {
        if (C6784b.m34169g0().m34243t() != 1 || C5369b.m25766i().mo21370c() != 1) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrSceneXDBubbleActionProcessor", "isAllMatched 气泡-->非专业驾车导航不执行");
                return;
            }
            return;
        }
        C4866b c4866bM19388a = c4360a.m19388a();
        C4338e.m19198E().m19237b(c4866bM19388a);
        if (TextUtils.isEmpty(c4866bM19388a.f22941C0.f23032a)) {
            return;
        }
        TTSPlayerControl.playXDTTSText(c4866bM19388a.f22941C0.f23032a, 1);
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public List<String> mo19392a() {
        return Arrays.asList("ballon_tip");
    }

    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo19394a(C4360a c4360a, List list) {
        return a2(c4360a, (List<InterfaceC4485c>) list);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.navisdk.behavrules.action.InterfaceC4464b
    /* JADX INFO: renamed from: a */
    public C4360a mo19391a(InterfaceC4501c interfaceC4501c) {
        return C4360a.m19386a(interfaceC4501c.mo19835i().m19765b(), interfaceC4501c.mo19835i().m19764a(), interfaceC4501c.mo19839m(), interfaceC4501c.mo19834h());
    }

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    public boolean a2(C4360a c4360a, List<InterfaceC4485c> list) {
        if (c4360a == null) {
            return false;
        }
        return c4360a.m19389a(new C4483a(list));
    }
}
