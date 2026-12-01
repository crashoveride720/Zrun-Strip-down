package p621s5;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: s5.w */
/* JADX INFO: loaded from: classes.dex */
public class C18400w {

    /* JADX INFO: renamed from: b */
    @SuppressLint({"UnknownNullness"})
    public View f93929b;

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f93928a = new HashMap();

    /* JADX INFO: renamed from: c */
    public final ArrayList<AbstractC18382j> f93930c = new ArrayList<>();

    public C18400w(View view) {
        this.f93929b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18400w)) {
            return false;
        }
        C18400w c18400w = (C18400w) obj;
        return this.f93929b == c18400w.f93929b && this.f93928a.equals(c18400w.f93928a);
    }

    public int hashCode() {
        return (this.f93929b.hashCode() * 31) + this.f93928a.hashCode();
    }

    public String toString() {
        String strConcat = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f93929b + "\n").concat("    values:");
        for (String str : this.f93928a.keySet()) {
            strConcat = strConcat + "    " + str + ": " + this.f93928a.get(str) + "\n";
        }
        return strConcat;
    }

    @Deprecated
    public C18400w() {
    }
}
