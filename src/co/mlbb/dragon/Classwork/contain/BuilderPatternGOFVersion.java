package co.mlbb.dragon.Classwork.contain;

import lombok.Setter;
import lombok.ToString;

import java.util.List;

enum Role{
    ADMIN,
    USER,

}
@Setter
@ToString
class User{
    private Integer id;
    private String name;
    private String email;
    private String password;
    private String profile;
    private String cover;
    private String bio;
    private String phoneNumber;



    private List<String> socialUrls;
    private List<Role> roles;

}

interface UserBuilder{
    void reset();
     void buildId(Integer id);
     void buildName(String name);
     void buildEmail(String email);
     void buildPassword(String password);
     void buildProfile(String profile);
     void buildCover(String cover);
     void buildBio(String bio);
     void buildPhoneNumber(String phoneNumber);
     void buildFields(List<String> socialUrls);

    void buildSocialUrls(List<String> socialUrls);

    void buildRoles(List<Role> roles);
}

class ConcreteUserBuilder implements UserBuilder{

    private User user;

    @Override
    public void reset() {
        user = new User();
    }

    @Override
    public void buildId(Integer id) {
        user.setId(id);
    }

    @Override
    public void buildName(String name) {
        user.setName(name);
    }

    @Override
    public void buildEmail(String email) {
        user.setEmail(email);
    }

    @Override
    public void buildPassword(String password) {
        user.setPassword(password);
    }

    @Override
    public void buildProfile(String profile) {
        user.setProfile(profile);
    }

    @Override
    public void buildCover(String cover) {
        user.setCover(cover);
    }

    @Override
    public void buildBio(String bio) {
        user.setBio(bio);
    }

    @Override
    public void buildPhoneNumber(String phoneNumber) {
        user.setPhoneNumber(phoneNumber);
    }

    @Override
    public void buildFields(List<String> socialUrls) {

    }

    @Override
    public void buildSocialUrls(List<String> socialUrls) {
        user.setSocialUrls(socialUrls);
    }

    @Override
    public void buildRoles(List<Role> roles) {
        user.setRoles(roles);
    }
    //
    public User getUser(){
        return this.user;
    }
}


//client
public class BuilderPatternGOFVersion {
    public static void main(String[] args) {
        ConcreteUserBuilder concreteUserBuilder
                = new ConcreteUserBuilder();
        concreteUserBuilder.reset();
        concreteUserBuilder.buildId(12);
        concreteUserBuilder.buildName("Jame");
        concreteUserBuilder.buildRoles(
                List.of(Role.ADMIN, Role.USER)
        );
        Object user = concreteUserBuilder.getUser();
        System.out.println(user);
    }
}

