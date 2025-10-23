public class Proggrammer extends Person{
String companiName;
public String coding(String coding){
    return "KAKOKOGO TIPA ON PISHET COD" + coding;

}

    public Proggrammer(String companiName) {
        this.companiName = companiName;
    }

    public Proggrammer(String designaton, String name, String companiName) {
        super(designaton, name);
        this.companiName = companiName;
    }

    public String getCompaniName() {
        return companiName;
    }

    public void setCompaniName(String companiName) {
        this.companiName = companiName;
    }

    @Override
    public String toString() {
        return "Proggrammer{" +
                "companiName='" + companiName + '\'' +
                ", designaton='" + designaton + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
