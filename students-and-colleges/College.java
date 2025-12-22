public class College {
    private String name;
    public College() {
        this.name = "CS";
    }
    public College(College obj) {
        this.name = obj.name;
    }
    public String getName() {
        return name;
    }
}
