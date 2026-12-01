package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;
import p781zd.C21183m1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class x22 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f59500a;

    public x22(InterfaceC18466e interfaceC18466e) {
        this.f59500a = interfaceC18466e;
    }

    /* JADX INFO: renamed from: a */
    public final void m57689a(List list, String str, String str2, Object... objArr) {
        if (((Boolean) g60.f48162a.m53280e()).booleanValue()) {
            long jMo89628b = this.f59500a.mo89628b();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(jMo89628b);
                jsonWriter.name("source").value(str);
                jsonWriter.name("event").value(str2);
                jsonWriter.name("components").beginArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                int length = objArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    Object obj = objArr[i10];
                    jsonWriter.value(obj != null ? obj.toString() : null);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m905d("unable to log", e10);
            }
            String strValueOf = String.valueOf(stringWriter.toString());
            int i12 = C21183m1.f102850b;
            C0195o.m906e("AD-DBG ".concat(strValueOf));
        }
    }
}
