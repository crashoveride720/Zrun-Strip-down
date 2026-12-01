package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class p32 {

    /* JADX INFO: renamed from: a */
    public final long f54196a;

    /* JADX INFO: renamed from: b */
    public final int[] f54197b;

    public p32(long j10, int[] iArr) {
        this.f54196a = j10;
        this.f54197b = iArr;
    }

    /* JADX INFO: renamed from: a */
    public static m94 m54100a(JsonReader jsonReader) throws IOException {
        dc4 dc4Var = m94.f52503b;
        i94 i94Var = new i94();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            m94 m94VarM52735r = m94.m52735r();
            jsonReader.beginObject();
            p32 p32Var = null;
            Long lValueOf = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (Objects.equals(strNextName, "id")) {
                    lValueOf = Long.valueOf(jsonReader.nextLong());
                } else if (Objects.equals(strNextName, "event_types")) {
                    i94 i94Var2 = new i94();
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        i94Var2.m50653g(Integer.valueOf(jsonReader.nextInt()));
                    }
                    jsonReader.endArray();
                    m94VarM52735r = i94Var2.m50656j();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            if (lValueOf != null && !m94VarM52735r.isEmpty()) {
                long jLongValue = lValueOf.longValue();
                int[] iArr = new int[m94VarM52735r.size()];
                for (int i10 = 0; i10 < m94VarM52735r.size(); i10++) {
                    iArr[i10] = ((Integer) m94VarM52735r.get(i10)).intValue();
                }
                p32Var = new p32(jLongValue, iArr);
            }
            if (p32Var != null) {
                i94Var.m50653g(p32Var);
            }
        }
        jsonReader.endArray();
        return i94Var.m50656j();
    }
}
