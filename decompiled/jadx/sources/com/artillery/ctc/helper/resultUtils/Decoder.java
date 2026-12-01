package com.artillery.ctc.helper.resultUtils;

import androidx.annotation.Keep;
import com.artillery.ctc.base.Text;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p765yn.C20796n;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class Decoder {
    private int defc = 10;
    private List<Text> texts = C20796n.m97697m0(new Text[10]);

    public final synchronized void decode(Text text) {
        List<Integer> rg2;
        int iIntValue;
        int iIntValue2;
        try {
            text.getClass();
            Integer sn2 = text.getSn();
            if ((sn2 != null ? sn2.intValue() : 0) >= this.defc) {
                resize();
            }
            if (C15526s.m79938b("rpl", text.getPgs()) && (rg2 = text.getRg()) != null && (iIntValue = rg2.get(0).intValue()) <= (iIntValue2 = rg2.get(1).intValue())) {
                while (true) {
                    List<Text> list = this.texts;
                    Text text2 = list.get(iIntValue);
                    list.set(iIntValue, text2 != null ? Text.copy$default(text2, null, 0, 0, null, null, null, true, false, null, 447, null) : null);
                    if (iIntValue == iIntValue2) {
                        break;
                    } else {
                        iIntValue++;
                    }
                }
            }
            List<Text> list2 = this.texts;
            Integer sn3 = text.getSn();
            list2.set(sn3 != null ? sn3.intValue() : 0, text);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void discard() {
        int size = this.texts.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.texts.set(i10, null);
        }
    }

    public final void resize() {
        int i10 = this.defc;
        int i11 = i10 << 1;
        this.defc = i11;
        List<Text> list = this.texts;
        this.texts = C20796n.m97697m0(new Text[i11]);
        for (int i12 = 0; i12 < i10; i12++) {
            this.texts.set(i12, list.get(i12));
        }
    }

    public final String toResultString() {
        StringBuilder sb2 = new StringBuilder();
        for (Text text : this.texts) {
            if (text != null && !text.getDeleted()) {
                sb2.append(text.getText());
            }
        }
        return sb2.toString();
    }
}
