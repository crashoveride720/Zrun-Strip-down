package p781zd;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;
import p680vd.AbstractBinderC19373h2;

/* JADX INFO: renamed from: zd.v */
/* JADX INFO: loaded from: classes3.dex */
public final class BinderC21209v extends AbstractBinderC19373h2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f102927a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21218y f102928b;

    public BinderC21209v(C21218y c21218y, Context context) {
        this.f102927a = context;
        Objects.requireNonNull(c21218y);
        this.f102928b = c21218y;
    }

    @Override // p680vd.InterfaceC19379i2
    /* JADX INFO: renamed from: Y1 */
    public final void mo54116Y1(zze zzeVar) {
        if (zzeVar == null) {
            return;
        }
        this.f102928b.m99025n(this.f102927a, zzeVar.zzb, true, true);
    }
}
