package p657ud;

import android.os.AsyncTask;
import java.util.Objects;

/* JADX INFO: renamed from: ud.p */
/* JADX INFO: loaded from: classes3.dex */
public final class AsyncTaskC19067p extends AsyncTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC19069r f96685a;

    public /* synthetic */ AsyncTaskC19067p(BinderC19069r binderC19069r, byte[] bArr) {
        Objects.requireNonNull(binderC19069r);
        this.f96685a = binderC19069r;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        return this.f96685a.m92426c6();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        BinderC19069r binderC19069r = this.f96685a;
        String str = (String) obj;
        if (binderC19069r.m92429f6() == null || str == null) {
            return;
        }
        binderC19069r.m92429f6().loadUrl(str);
    }
}
