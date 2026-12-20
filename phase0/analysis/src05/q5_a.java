package q5;
public final class a {
    public final android.content.Context a;
    public boolean b;

    public a(android.content.Context p2)
    {
        this.b = 0;
        this.a = p2;
        return;
    }

    public void setEnableLogging(boolean p1)
    {
        this.b = p1;
        return;
    }

    public java.io.File writeToFile(String p12)
    {
        String v5_0 = this.a;
        java.io.File v4_1 = new java.io.File(v5_0.getFilesDir(), "hopmnproxy.cfg");
        if (v4_1.exists()) {
            if (!v4_1.delete()) {
                Object[] v0_1 = new Object[0];
                s5.b.w("ConfigManager", "hopmnproxy config file cannot deleted", v0_1);
                return v4_1;
            } else {
            }
        }
        if (!v4_1.createNewFile()) {
            Object[] v0_2 = new Object[0];
            s5.b.w("ConfigManager", "opmnproxy config file creation failed", v0_2);
            return v4_1;
        } else {
            String v12_5 = p12.replace("config:", "proxy ").replaceFirst(",$", "").replaceAll(",", ":");
            java.io.BufferedWriter v8_3 = new Object[1];
            v8_3[0] = v12_5;
            s5.b.d("ConfigManager", "Write new directive \'%s\' to hopmnproxy configuration file", v8_3);
            java.io.FileOutputStream v6_8 = new java.io.FileOutputStream(v4_1);
            java.io.BufferedWriter v8_5 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(v6_8));
            if (this.b) {
                StringBuilder v9_4 = new java.io.File(v5_0.getFilesDir(), "log");
                Object[] v10_1 = new Object[1];
                v10_1[0] = v9_4;
                s5.b.d("ConfigManager", "Enable logging to file %s", v10_1);
                String v5_3 = v9_4.getAbsolutePath();
                StringBuilder v9_6 = new StringBuilder("log ");
                v9_6.append(v5_3);
                v9_6.append(" D");
                v8_5.append(v9_6.toString());
                v8_5.newLine();
            }
            v8_5.append(v12_5);
            v8_5.flush();
            v8_5.close();
            v6_8.flush();
            v6_8.close();
            String v3_3 = new Object[1];
            v3_3[0] = "hopmnproxy.cfg";
            s5.b.d("ConfigManager", "hopmnproxy config file wrote %s", v3_3);
            Object[] v0_3 = new Object[1];
            v0_3[0] = s5.a.toString(v4_1);
            s5.b.d("ConfigManager", "Config:\n%s\n=========", v0_3);
            return v4_1;
        }
    }
}
