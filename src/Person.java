public class Person {
    String designaton;
    String name;
        public String learn(String learn){
            return "CHTO ON UCHIT"+ learn;
        }
     public String walk(String walk){
        return "Kuda On Hodit "+ walk;
    }
    public String eat(String eat){
        return "CHTO ON LUBIT EST"+ eat;
    }

    public Person() {

    }

    public Person(String designaton, String name) {
        this.designaton = designaton;
        this.name = name;
    }

    public String getDesignaton() {
        return designaton;
    }

    public String getName() {
        return name;
    }

    public void setDesignaton(String designaton) {
        this.designaton = designaton;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "designaton='" + designaton + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
