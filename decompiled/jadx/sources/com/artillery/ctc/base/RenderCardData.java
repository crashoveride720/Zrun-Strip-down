package com.artillery.ctc.base;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class RenderCardData {
    private final List<DcsItem> dcs;
    private final TtsData tts;

    public RenderCardData(List<DcsItem> list, TtsData ttsData) {
        list.getClass();
        ttsData.getClass();
        this.dcs = list;
        this.tts = ttsData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RenderCardData copy$default(RenderCardData renderCardData, List list, TtsData ttsData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = renderCardData.dcs;
        }
        if ((i10 & 2) != 0) {
            ttsData = renderCardData.tts;
        }
        return renderCardData.copy(list, ttsData);
    }

    public final List<DcsItem> component1() {
        return this.dcs;
    }

    public final TtsData component2() {
        return this.tts;
    }

    public final RenderCardData copy(List<DcsItem> list, TtsData ttsData) {
        list.getClass();
        ttsData.getClass();
        return new RenderCardData(list, ttsData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderCardData)) {
            return false;
        }
        RenderCardData renderCardData = (RenderCardData) obj;
        return C15526s.m79938b(this.dcs, renderCardData.dcs) && C15526s.m79938b(this.tts, renderCardData.tts);
    }

    public final List<DcsItem> getDcs() {
        return this.dcs;
    }

    public final TtsData getTts() {
        return this.tts;
    }

    public int hashCode() {
        return (this.dcs.hashCode() * 31) + this.tts.hashCode();
    }

    public String toString() {
        return "RenderCardData(dcs=" + this.dcs + ", tts=" + this.tts + ')';
    }
}
