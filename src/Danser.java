public class Danser extends Person {
String groupName;
public String dancing(String dancing){
    return "CHTOZA TANETS"+dancing;
}

    public Danser(String groupName) {
        this.groupName = groupName;
    }

    public Danser(String designaton, String name, String groupName) {
        super(designaton, name);
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    @Override
    public String toString() {
        return "Danser{" +
                "groupName='" + groupName + '\'' +
                ", designaton='" + designaton + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
