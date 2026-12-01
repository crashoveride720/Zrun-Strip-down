package p382i1;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: renamed from: i1.v */
/* JADX INFO: loaded from: classes.dex */
public class C14456v {

    /* JADX INFO: renamed from: a */
    public CharSequence f79389a;

    /* JADX INFO: renamed from: b */
    public IconCompat f79390b;

    /* JADX INFO: renamed from: c */
    public String f79391c;

    /* JADX INFO: renamed from: d */
    public String f79392d;

    /* JADX INFO: renamed from: e */
    public boolean f79393e;

    /* JADX INFO: renamed from: f */
    public boolean f79394f;

    /* JADX INFO: renamed from: i1.v$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Person m75560a(C14456v c14456v) {
            return new Person.Builder().setName(c14456v.m75553c()).setIcon(c14456v.m75551a() != null ? c14456v.m75551a().m3790n() : null).setUri(c14456v.m75554d()).setKey(c14456v.m75552b()).setBot(c14456v.m75555e()).setImportant(c14456v.m75556f()).build();
        }
    }

    /* JADX INFO: renamed from: a */
    public IconCompat m75551a() {
        return this.f79390b;
    }

    /* JADX INFO: renamed from: b */
    public String m75552b() {
        return this.f79392d;
    }

    /* JADX INFO: renamed from: c */
    public CharSequence m75553c() {
        return this.f79389a;
    }

    /* JADX INFO: renamed from: d */
    public String m75554d() {
        return this.f79391c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m75555e() {
        return this.f79393e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C14456v)) {
            return false;
        }
        C14456v c14456v = (C14456v) obj;
        String strM75552b = m75552b();
        String strM75552b2 = c14456v.m75552b();
        if (strM75552b == null && strM75552b2 == null) {
            return Objects.equals(Objects.toString(m75553c()), Objects.toString(c14456v.m75553c())) && Objects.equals(m75554d(), c14456v.m75554d()) && Boolean.valueOf(m75555e()).equals(Boolean.valueOf(c14456v.m75555e())) && Boolean.valueOf(m75556f()).equals(Boolean.valueOf(c14456v.m75556f()));
        }
        return Objects.equals(strM75552b, strM75552b2);
    }

    /* JADX INFO: renamed from: f */
    public boolean m75556f() {
        return this.f79394f;
    }

    /* JADX INFO: renamed from: g */
    public String m75557g() {
        String str = this.f79391c;
        if (str != null) {
            return str;
        }
        if (this.f79389a == null) {
            return "";
        }
        return "name:" + ((Object) this.f79389a);
    }

    /* JADX INFO: renamed from: h */
    public Person m75558h() {
        return a.m75560a(this);
    }

    public int hashCode() {
        String strM75552b = m75552b();
        return strM75552b != null ? strM75552b.hashCode() : Objects.hash(m75553c(), m75554d(), Boolean.valueOf(m75555e()), Boolean.valueOf(m75556f()));
    }

    /* JADX INFO: renamed from: i */
    public Bundle m75559i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f79389a);
        IconCompat iconCompat = this.f79390b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m3789m() : null);
        bundle.putString("uri", this.f79391c);
        bundle.putString("key", this.f79392d);
        bundle.putBoolean("isBot", this.f79393e);
        bundle.putBoolean("isImportant", this.f79394f);
        return bundle;
    }
}
