package p372hg;

import android.os.IBinder;
import java.util.Map;

/* JADX INFO: renamed from: hg.k0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C14337k0 extends AbstractC14318b {

    /* JADX INFO: renamed from: a */
    public final String f78995a;

    /* JADX INFO: renamed from: b */
    public final String f78996b;

    /* JADX INFO: renamed from: c */
    public final Map f78997c;

    /* JADX INFO: renamed from: d */
    public final IBinder f78998d;

    public /* synthetic */ C14337k0(String str, String str2, Map map, IBinder iBinder, C14335j0 c14335j0) {
        this.f78995a = str;
        this.f78996b = str2;
        this.f78997c = map;
        this.f78998d = iBinder;
    }

    @Override // p372hg.AbstractC14318b
    /* JADX INFO: renamed from: b */
    public final Map<String, String> mo75083b() {
        return this.f78997c;
    }

    @Override // p372hg.AbstractC14318b
    /* JADX INFO: renamed from: c */
    public final String mo75084c() {
        return this.f78996b;
    }

    @Override // p372hg.AbstractC14318b
    /* JADX INFO: renamed from: d */
    public final String mo75085d() {
        return this.f78995a;
    }

    @Override // p372hg.AbstractC14318b
    /* JADX INFO: renamed from: e */
    public final IBinder mo75086e() {
        return this.f78998d;
    }

    public final boolean equals(Object obj) {
        IBinder iBinder;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC14318b) {
            AbstractC14318b abstractC14318b = (AbstractC14318b) obj;
            if (this.f78995a.equals(abstractC14318b.mo75085d()) && this.f78996b.equals(abstractC14318b.mo75084c()) && this.f78997c.equals(abstractC14318b.mo75083b()) && ((iBinder = this.f78998d) != null ? iBinder.equals(abstractC14318b.mo75086e()) : abstractC14318b.mo75086e() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f78995a.hashCode() ^ 1000003) * 1000003) ^ this.f78996b.hashCode()) * 1000003) ^ this.f78997c.hashCode();
        IBinder iBinder = this.f78998d;
        return (iHashCode * 1000003) ^ (iBinder == null ? 0 : iBinder.hashCode());
    }

    public final String toString() {
        IBinder iBinder = this.f78998d;
        return "HsdpPrewarmRequest{targetAppPackageName=" + this.f78995a + ", referrer=" + this.f78996b + ", extraQueryParams=" + this.f78997c.toString() + ", windowToken=" + String.valueOf(iBinder) + "}";
    }
}
