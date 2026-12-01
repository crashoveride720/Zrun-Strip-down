package p566q1;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: q1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C17543m implements InterfaceC17542l {

    /* JADX INFO: renamed from: a */
    public final LocaleList f89357a;

    public C17543m(Object obj) {
        this.f89357a = (LocaleList) obj;
    }

    @Override // p566q1.InterfaceC17542l
    /* JADX INFO: renamed from: a */
    public String mo85593a() {
        return this.f89357a.toLanguageTags();
    }

    @Override // p566q1.InterfaceC17542l
    /* JADX INFO: renamed from: b */
    public Object mo85594b() {
        return this.f89357a;
    }

    public boolean equals(Object obj) {
        return this.f89357a.equals(((InterfaceC17542l) obj).mo85594b());
    }

    @Override // p566q1.InterfaceC17542l
    public Locale get(int i10) {
        return this.f89357a.get(i10);
    }

    public int hashCode() {
        return this.f89357a.hashCode();
    }

    @Override // p566q1.InterfaceC17542l
    public boolean isEmpty() {
        return this.f89357a.isEmpty();
    }

    @Override // p566q1.InterfaceC17542l
    public int size() {
        return this.f89357a.size();
    }

    public String toString() {
        return this.f89357a.toString();
    }
}
