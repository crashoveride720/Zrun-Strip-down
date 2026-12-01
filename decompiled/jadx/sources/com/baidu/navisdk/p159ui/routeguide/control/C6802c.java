package com.baidu.navisdk.p159ui.routeguide.control;

import com.baidu.entity.pb.UgcEventPanelButtonConfig;
import com.baidu.entity.pb.UgcEventPanelConfig;
import com.baidu.entity.pb.UgcEventVoiceConfig;
import java.util.ArrayList;
import java.util.List;
import p765yn.C20804s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6802c {
    /* JADX INFO: renamed from: a */
    public static final String m34412a(UgcEventPanelConfig ugcEventPanelConfig) {
        ugcEventPanelConfig.getClass();
        StringBuilder sb2 = new StringBuilder("UgcEventPanelConfig(pattern=");
        sb2.append(ugcEventPanelConfig.getPattern());
        sb2.append(", content=");
        sb2.append(ugcEventPanelConfig.getContent());
        sb2.append(", subContent=");
        sb2.append(ugcEventPanelConfig.getSubContent());
        sb2.append(", displayDuration=");
        sb2.append(ugcEventPanelConfig.getDisplayDuration());
        sb2.append(", buttons=");
        List<UgcEventPanelButtonConfig> buttonsList = ugcEventPanelConfig.getButtonsList();
        ArrayList arrayList = null;
        if (buttonsList != null) {
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(buttonsList, 10));
            for (UgcEventPanelButtonConfig ugcEventPanelButtonConfig : buttonsList) {
                arrayList2.add(ugcEventPanelButtonConfig != null ? m34411a(ugcEventPanelButtonConfig) : null);
            }
            arrayList = arrayList2;
        }
        sb2.append(arrayList);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final String m34413a(UgcEventVoiceConfig ugcEventVoiceConfig) {
        ugcEventVoiceConfig.getClass();
        return "UgcEventVoiceConfig(voicePriority=" + ugcEventVoiceConfig.getVoicePriority() + ", content=" + ugcEventVoiceConfig.getContent() + ", voiceRecogitionOpt=" + ugcEventVoiceConfig.getVoiceRecogitionOpt() + ')';
    }

    /* JADX INFO: renamed from: a */
    public static final String m34411a(UgcEventPanelButtonConfig ugcEventPanelButtonConfig) {
        ugcEventPanelButtonConfig.getClass();
        return "UgcEventPanelButtonConfig(text=" + ugcEventPanelButtonConfig.getText() + ", icon=" + ugcEventPanelButtonConfig.getIcon() + ", action=" + ugcEventPanelButtonConfig.getAction() + ')';
    }
}
