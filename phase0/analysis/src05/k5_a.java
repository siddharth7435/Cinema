package k5;
public final class a {
    public static k5.a b;
    public final android.content.Context a;

    public a(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public static declared_synchronized k5.a getInstance(android.content.Context p2)
    {
        if (k5.a.b == null) {
            k5.a.b = new k5.a(p2);
        }
        return k5.a.b;
    }

    public final android.content.SharedPreferences a()
    {
        android.content.Context v1 = this.a;
        return v1.getSharedPreferences(v1.getString(io.hopmon.R$string.hopmon_preference_file_key), 0);
    }

    public String get(String p3)
    {
        return this.a().getString(p3, 0);
    }

    public String get(String p2, String p3)
    {
        return this.a().getString(p2, p3);
    }

    public int getInt(String p2, int p3)
    {
        return this.a().getInt(p2, p3);
    }

    public long getLong(String p2, long p3)
    {
        return this.a().getLong(p2, p3);
    }

    public boolean is(String p3)
    {
        return this.a().getBoolean(p3, 0);
    }

    public void set(String p2, int p3)
    {
        this.a().edit().putInt(p2, p3).apply();
        return;
    }

    public void set(String p2, long p3)
    {
        this.a().edit().putLong(p2, p3).apply();
        return;
    }

    public void set(String p2, String p3)
    {
        this.a().edit().putString(p2, p3).apply();
        return;
    }

    public void set(String p2, boolean p3)
    {
        this.a().edit().putBoolean(p2, p3).apply();
        return;
    }
}
