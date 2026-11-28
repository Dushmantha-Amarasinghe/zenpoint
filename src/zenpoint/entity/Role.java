package zenpoint.entity;

public enum Role {
    CASHIER(1),MANAGER(2),PMANAGER(3);
    
    private final int id;
    
    private Role(int id){
        this.id = id;
    }

    public int getId() {
        return this.id;
    }
    
}
