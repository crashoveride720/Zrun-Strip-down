package p370he;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.s12;
import com.google.android.gms.internal.ads.zzcch;
import com.umeng.analytics.pro.C11869f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p680vd.C19327a0;

/* JADX INFO: renamed from: he.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14268f0 {

    /* JADX INFO: renamed from: a */
    public final String f78816a;

    /* JADX INFO: renamed from: b */
    public String f78817b;

    /* JADX INFO: renamed from: c */
    public zzcch f78818c;

    /* JADX INFO: renamed from: d */
    public Bundle f78819d = new Bundle();

    /* JADX INFO: renamed from: e */
    public long f78820e;

    /* JADX INFO: renamed from: f */
    public long f78821f;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C14268f0(JsonReader jsonReader, zzcch zzcchVar) throws IOException {
        Bundle bundle;
        this.f78820e = -1L;
        this.f78821f = -1L;
        this.f78818c = zzcchVar;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            switch (strNextName.hashCode()) {
                case -1573145462:
                    if (strNextName.equals(C11869f.f67455p)) {
                        this.f78820e = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -995427962:
                    if (strNextName.equals("params")) {
                        strNextString = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case -271442291:
                    if (strNextName.equals("signal_dictionary")) {
                        map = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            map.put(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                case 1725551537:
                    if (strNextName.equals(C11869f.f67456q)) {
                        this.f78821f = jsonReader.nextLong();
                    } else {
                        jsonReader.skipValue();
                    }
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        this.f78816a = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f78819d.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() || zzcchVar == null || (bundle = zzcchVar.zzm) == null) {
            return;
        }
        bundle.putLong(s12.GET_SIGNALS_SDKCORE_START.m55406a(), this.f78820e);
        zzcchVar.zzm.putLong(s12.GET_SIGNALS_SDKCORE_END.m55406a(), this.f78821f);
    }
}
