package p624s8;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.t */
/* JADX INFO: loaded from: classes3.dex */
public class C18436t<Data> implements InterfaceC18431o<Integer, Data> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18431o<Uri, Data> f94043a;

    /* JADX INFO: renamed from: b */
    public final Resources f94044b;

    /* JADX INFO: renamed from: s8.t$a */
    public static final class a implements InterfaceC18432p<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Resources f94045a;

        public a(Resources resources) {
            this.f94045a = resources;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18436t(this.f94045a, c18435s.m89443d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: s8.t$b */
    public static class b implements InterfaceC18432p<Integer, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Resources f94046a;

        public b(Resources resources) {
            this.f94046a = resources;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, InputStream> mo89371d(C18435s c18435s) {
            return new C18436t(this.f94046a, c18435s.m89443d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: renamed from: s8.t$c */
    public static class c implements InterfaceC18432p<Integer, Uri> {

        /* JADX INFO: renamed from: a */
        public final Resources f94047a;

        public c(Resources resources) {
            this.f94047a = resources;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Integer, Uri> mo89371d(C18435s c18435s) {
            return new C18436t(this.f94047a, C18440x.m89463c());
        }
    }

    public C18436t(Resources resources, InterfaceC18431o<Uri, Data> interfaceC18431o) {
        this.f94044b = resources;
        this.f94043a = interfaceC18431o;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(Integer num, int i10, int i11, C15927i c15927i) {
        Uri uriM89450d = m89450d(num);
        if (uriM89450d == null) {
            return null;
        }
        return this.f94043a.mo89367b(uriM89450d, i10, i11, c15927i);
    }

    /* JADX INFO: renamed from: d */
    public final Uri m89450d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f94044b.getResourcePackageName(num.intValue()) + '/' + this.f94044b.getResourceTypeName(num.intValue()) + '/' + this.f94044b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Integer num) {
        return true;
    }
}
