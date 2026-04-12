package config;

public class session {
    private static session instance;

    private int userId;
    private String name;
    private String email;
    private String type;

    private session(){}

    public static synchronized session getInstance(){
        if(instance == null){
            instance = new session();
        }
        return instance;
    }

    public static boolean isInstanceEmpty(){
        return instance == null || instance.userId == 0;
    }

    public void setSession(int id, String n, String e, String t){
        this.userId = id;
        this.name = n;
        this.email = e;
        this.type = t;
    }

    public int getUserId(){ return userId; }
    public String getName(){ return name; }
    public String getEmail(){ return email; }
    public String getType(){ return type; }

    public void clearSession(){
        userId = 0;
        name = null;
        email = null;
        type = null;
    }
}