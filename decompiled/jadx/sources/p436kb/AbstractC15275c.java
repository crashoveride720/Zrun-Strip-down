package p436kb;

import android.graphics.Color;
import com.github.mikephil.charting.data.Entry;
import java.util.List;
import p513ob.InterfaceC16734b;

/* JADX INFO: renamed from: kb.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC15275c<T extends Entry> extends AbstractC15279g<T> implements InterfaceC16734b<T> {

    /* JADX INFO: renamed from: w */
    public int f82622w;

    public AbstractC15275c(List<T> list, String str) {
        super(list, str);
        this.f82622w = Color.rgb(255, 187, 115);
    }

    @Override // p513ob.InterfaceC16734b
    /* JADX INFO: renamed from: t0 */
    public int mo79041t0() {
        return this.f82622w;
    }
}
