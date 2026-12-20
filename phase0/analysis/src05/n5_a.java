package n5;
public abstract class a {

    public static void reportOptIn(android.content.Context p7, String p8, String p9, String p10)
    {
        new Thread(new a3.a(p7.getApplicationContext(), A.y.B(p8, "/optin"), p10, p9, 4)).start();
        return;
    }

    public static void reportOptOut(android.content.Context p7, String p8, String p9, String p10)
    {
        new Thread(new a3.a(p7.getApplicationContext(), A.y.B(p8, "/optout"), p10, p9, 4)).start();
        return;
    }
}
