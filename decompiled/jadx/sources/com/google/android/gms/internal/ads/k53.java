package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21195q0;
import se.C18472k;

/* JADX INFO: loaded from: classes4.dex */
public final class k53 {

    /* JADX INFO: renamed from: a */
    public final List f51170a;

    /* JADX INFO: renamed from: b */
    public final c53 f51171b;

    /* JADX INFO: renamed from: c */
    public final List f51172c;

    /* JADX INFO: renamed from: d */
    public final Bundle f51173d;

    public k53(JsonReader jsonReader, Bundle bundle) throws IllegalStateException, JSONException, IOException, NumberFormatException, AssertionError {
        this.f51173d = bundle;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && bundle != null) {
            bundle.putLong(s12.SERVER_RESPONSE_PARSE_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        List arrayList = Collections.EMPTY_LIST;
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        c53 c53Var = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if ("responses".equals(strNextName)) {
                jsonReader.beginArray();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if ("ad_configs".equals(strNextName2)) {
                        arrayList = new ArrayList();
                        jsonReader.beginArray();
                        while (jsonReader.hasNext()) {
                            arrayList.add(new z43(jsonReader));
                        }
                        jsonReader.endArray();
                    } else if (strNextName2.equals("common")) {
                        c53Var = new c53(jsonReader);
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43727W2)).booleanValue() && bundle != null) {
                            bundle.putLong(s12.NORMALIZATION_AD_RESPONSE_START.m55406a(), c53Var.f45134s);
                            bundle.putLong(s12.NORMALIZATION_AD_RESPONSE_END.m55406a(), c53Var.f45135t);
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                jsonReader.endArray();
            } else if (strNextName.equals("actions")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    jsonReader.beginObject();
                    String strNextString = null;
                    JSONObject jSONObjectM98954d = null;
                    while (jsonReader.hasNext()) {
                        String strNextName3 = jsonReader.nextName();
                        if ("name".equals(strNextName3)) {
                            strNextString = jsonReader.nextString();
                        } else if ("info".equals(strNextName3)) {
                            jSONObjectM98954d = C21195q0.m98954d(jsonReader);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    if (strNextString != null) {
                        arrayList2.add(new i53(strNextString, jSONObjectM98954d));
                    }
                    jsonReader.endObject();
                }
                jsonReader.endArray();
            }
        }
        this.f51172c = arrayList2;
        this.f51170a = arrayList;
        this.f51171b = c53Var == null ? new c53(new JsonReader(new StringReader("{}"))) : c53Var;
    }

    /* JADX INFO: renamed from: a */
    public static k53 m51662a(Reader reader, Bundle bundle) throws d53 {
        try {
            try {
                k53 k53Var = new k53(new JsonReader(reader), bundle);
                C18472k.m89649a(reader);
                return k53Var;
            } catch (Throwable th2) {
                C18472k.m89649a(reader);
                throw th2;
            }
        } catch (IOException | AssertionError | IllegalStateException | NumberFormatException | JSONException e10) {
            throw new d53("unable to parse ServerResponse", e10);
        }
    }
}
