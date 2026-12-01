package p382i1;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: renamed from: i1.q */
/* JADX INFO: loaded from: classes.dex */
public class C14451q {

    /* JADX INFO: renamed from: a */
    public static final Object f79382a = new Object();

    /* JADX INFO: renamed from: b */
    public static final Object f79383b = new Object();

    /* JADX INFO: renamed from: a */
    public static Bundle m75543a(C14448n.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM75431d = aVar.m75431d();
        bundle.putInt("icon", iconCompatM75431d != null ? iconCompatM75431d.m3782f() : 0);
        bundle.putCharSequence(MessageBundle.TITLE_ENTRY, aVar.m75435h());
        bundle.putParcelable("actionIntent", aVar.m75428a());
        Bundle bundle2 = aVar.m75430c() != null ? new Bundle(aVar.m75430c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.m75429b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m75545c(aVar.m75432e()));
        bundle.putBoolean("showsUserInterface", aVar.m75434g());
        bundle.putInt("semanticAction", aVar.m75433f());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m75544b(C14458x c14458x) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", c14458x.m75570i());
        bundle.putCharSequence(AnnotatedPrivateKey.LABEL, c14458x.m75569h());
        bundle.putCharSequenceArray("choices", c14458x.m75566e());
        bundle.putBoolean("allowFreeFormInput", c14458x.m75564c());
        bundle.putBundle("extras", c14458x.m75568g());
        Set<String> setM75565d = c14458x.m75565d();
        if (setM75565d != null && !setM75565d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM75565d.size());
            Iterator<String> it = setM75565d.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle[] m75545c(C14458x[] c14458xArr) {
        if (c14458xArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c14458xArr.length];
        for (int i10 = 0; i10 < c14458xArr.length; i10++) {
            bundleArr[i10] = m75544b(c14458xArr[i10]);
        }
        return bundleArr;
    }
}
