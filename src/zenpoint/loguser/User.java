package zenpoint.loguser;

public class User {

    private static String userName;
    private static int userId;
    private static int roleId;

    public static void setUser(String Name, int userId, int roleId) {

        if (userName == null && User.roleId == 0) {
            User.userName = Name;
            User.userId = userId;
            User.roleId = roleId;
        }
    }

    public static void ClearUser() {

        User.userName = null;
        User.userId = 0;
        User.roleId = 0;

    }

    public static String getName() {
        return User.userName;
    }

    public static int getUserId() {
        return User.userId;
    }

    public static int getRoleId() {
        return User.roleId;
    }
}
