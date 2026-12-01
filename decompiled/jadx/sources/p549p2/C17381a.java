package p549p2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: p2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17381a {

    /* JADX INFO: renamed from: f */
    public static final Object f88771f = new Object();

    /* JADX INFO: renamed from: g */
    public static C17381a f88772g;

    /* JADX INFO: renamed from: a */
    public final Context f88773a;

    /* JADX INFO: renamed from: b */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f88774b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, ArrayList<c>> f88775c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public final ArrayList<b> f88776d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    public final Handler f88777e;

    /* JADX INFO: renamed from: p2.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C17381a.this.m84983a();
            }
        }
    }

    /* JADX INFO: renamed from: p2.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Intent f88779a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<c> f88780b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f88779a = intent;
            this.f88780b = arrayList;
        }
    }

    /* JADX INFO: renamed from: p2.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final IntentFilter f88781a;

        /* JADX INFO: renamed from: b */
        public final BroadcastReceiver f88782b;

        /* JADX INFO: renamed from: c */
        public boolean f88783c;

        /* JADX INFO: renamed from: d */
        public boolean f88784d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f88781a = intentFilter;
            this.f88782b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f88782b);
            sb2.append(" filter=");
            sb2.append(this.f88781a);
            if (this.f88784d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public C17381a(Context context) {
        this.f88773a = context;
        this.f88777e = new a(context.getMainLooper());
    }

    /* JADX INFO: renamed from: b */
    public static C17381a m84982b(Context context) {
        C17381a c17381a;
        synchronized (f88771f) {
            try {
                if (f88772g == null) {
                    f88772g = new C17381a(context.getApplicationContext());
                }
                c17381a = f88772g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c17381a;
    }

    /* JADX INFO: renamed from: a */
    public void m84983a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f88774b) {
                try {
                    size = this.f88776d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f88776d.toArray(bVarArr);
                    this.f88776d.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f88780b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = bVar.f88780b.get(i11);
                    if (!cVar.f88784d) {
                        cVar.f88782b.onReceive(this.f88773a, bVar.f88779a);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m84984c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f88774b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f88774b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f88774b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList<c> arrayList2 = this.f88775c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f88775c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m84985d(Intent intent) {
        String str;
        synchronized (this.f88774b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f88773a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c> arrayList = this.f88775c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i10 = 0;
                    while (i10 < arrayList.size()) {
                        c cVar = arrayList.get(i10);
                        if (z10) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f88781a);
                        }
                        if (cVar.f88783c) {
                            if (z10) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList;
                        } else {
                            int iMatch = cVar.f88781a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z10) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f88783c = true;
                            } else {
                                arrayList = arrayList;
                                if (z10) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = C11902a.f67838w;
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : "type";
                                    } else {
                                        str = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i10++;
                        arrayList = arrayList;
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f88783c = false;
                        }
                        this.f88776d.add(new b(intent, arrayList2));
                        if (!this.f88777e.hasMessages(1)) {
                            this.f88777e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
