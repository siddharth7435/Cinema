package M4;
public final synthetic class d implements javax.net.ssl.HostnameVerifier {
    public final synthetic int a;

    public synthetic d(int p1)
    {
        this.a = p1;
        return;
    }

    public final boolean verify(String p1, javax.net.ssl.SSLSession p2)
    {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 1;
        }
    }
}
