public class Singer extends Person{
    String bandname;
    public String singing(String singing){
        return "CHTO ON POYOT: "+singing;
    }
    public String PlayGitar(String playGitar){
        return "CHTO ON POYOT NA GITARE: "+playGitar;
    }

    public Singer(String bandname) {
        this.bandname = bandname;
    }

    public Singer(String designaton, String name, String bandname) {
        super(designaton, name);
        this.bandname = bandname;
    }

    public String getBandname() {
        return bandname;
    }

    public void setBandname(String bandname) {
        this.bandname = bandname;
    }

    @Override
    public String toString() {
        return "Singer{" +
                "bandname='" + bandname + '\'' +
                ", designaton='" + designaton + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
