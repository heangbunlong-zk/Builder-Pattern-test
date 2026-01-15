package co.mlbb.dragon.builder.pattern;

import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

// first @Data
@Setter
@ToString

class  Product{
    private Integer id;
    private String name;
    private String code;
    private String description;
    private LocalDate expireDate;
    private Boolean isDeleted;



}
//builder
interface Builder {
    void reset();
    void buildId(Integer id);
    void buildName(String name);
    void buildCode(String code);
    void buildDescription(String des);
    void buildExpireDate(LocalDate expireDate);
    void buildIsDeleted(Boolean isDeleted);
}

// concreteBuilder
class ConcreteBuilder implements Builder{
    private Product result;
    @Override
    public void reset() {
        result = new Product();
    }

    @Override
    public void buildId(Integer id) {
        result.setId(id);
    }

    @Override
    public void buildName(String name) {
        result.setName(name);
    }

    @Override
    public void buildCode(String code) {
        result.setCode(code);
    }

    @Override
    public void buildDescription(String description) {
        result.setDescription(description);
    }

    @Override
    public void buildExpireDate(LocalDate expireDate) {
        result.setExpireDate(expireDate);
    }

    @Override
    public void buildIsDeleted(Boolean isDeleted) {
        result.setIsDeleted(isDeleted);
    }
    public Product getResult(){
        return result;
    }
}


/*

}
// director
class Director{
    private final Builder builder;
    public Director(Builder builder){
        this.builder = builder;
    }
    public void make(String type){
        if(type.equals("basic")){
            builder.reset();
            builder.buildId();
            builder.buildCode();
        }else {
            builder.reset();
            builder.buildId();
            builder.buildCode();
            builder.buildName();
            builder.buildExpireDate();
            builder.buildDescription();
            builder.buildIsDeleted();
        }
    }
}
*/

public class BuilderPatternGOFVersion {
    public static void main ( String[] args){
       ConcreteBuilder builder = new ConcreteBuilder();
       builder.reset();
       builder.buildId(2);
       //Director director = new Director(builder);
       //director.make("advanced");
        builder.buildCode("123");
       builder.buildName("pepsi");
       Product product = builder.getResult();
       System.out.println(product);
    }
}
