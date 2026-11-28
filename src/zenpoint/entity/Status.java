package zenpoint.entity;


public enum Status {
    ACTIVE(1),DEACTIVE(2);
    
    private final int id;
    
    private Status(int id){
        this.id = id;
    }

    public int getId() {
        return this.id;
    }
}
