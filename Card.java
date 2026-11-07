public class Card{
    private String suite;
    private String name;
    private int id;

    public Card(String suite, String name, int id){
        this.suite = suite;
        this.name = name;
        this.id = id;
    }

    public String getSuite(){
        return this.suite;
    }

    public String getname(){
        return this.name;
    }

    public int getId(){
        return this.id;
    }

    public void setSuite(String suite){
        this.suite = suite;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setId(int id){
        this.id = id;
    }

    @Override
    public String toString(){
        return "Name: " + this.name + "\nSuite: " + this.suite + "\nId: " + this.id;
    }


}