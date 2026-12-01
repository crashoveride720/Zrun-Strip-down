package p382i1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p402j1.C14715a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: i1.z */
/* JADX INFO: loaded from: classes.dex */
public final class C14460z implements Iterable<Intent> {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Intent> f79405a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final Context f79406b;

    /* JADX INFO: renamed from: i1.z$a */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    public C14460z(Context context) {
        this.f79406b = context;
    }

    /* JADX INFO: renamed from: i */
    public static C14460z m75583i(Context context) {
        return new C14460z(context);
    }

    /* JADX INFO: renamed from: e */
    public C14460z m75584e(Intent intent) {
        this.f79405a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public C14460z m75585g(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = C14446l.m75419a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f79406b.getPackageManager());
            }
            m75586h(component);
            m75584e(supportParentActivityIntent);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C14460z m75586h(ComponentName componentName) {
        int size = this.f79405a.size();
        try {
            Intent intentM75420b = C14446l.m75420b(this.f79406b, componentName);
            while (intentM75420b != null) {
                this.f79405a.add(size, intentM75420b);
                intentM75420b = C14446l.m75420b(this.f79406b, intentM75420b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f79405a.iterator();
    }

    /* JADX INFO: renamed from: j */
    public void m75587j() {
        m75588m(null);
    }

    /* JADX INFO: renamed from: m */
    public void m75588m(Bundle bundle) {
        if (this.f79405a.isEmpty()) {
            C18248r0.m88772a("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) this.f79405a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (C14715a.m76428i(this.f79406b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f79406b.startActivity(intent);
    }
}
