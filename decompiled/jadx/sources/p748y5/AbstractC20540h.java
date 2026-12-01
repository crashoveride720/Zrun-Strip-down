package p748y5;

import androidx.work.C1285b;
import java.util.List;

/* JADX INFO: renamed from: y5.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20540h {

    /* JADX INFO: renamed from: a */
    public static final String f101178a = AbstractC20542j.m96938f("InputMerger");

    /* JADX INFO: renamed from: a */
    public static AbstractC20540h m96932a(String str) {
        try {
            return (AbstractC20540h) Class.forName(str).newInstance();
        } catch (Exception e10) {
            AbstractC20542j.m96936c().mo96940b(f101178a, "Trouble instantiating + " + str, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract C1285b mo6794b(List<C1285b> list);
}
