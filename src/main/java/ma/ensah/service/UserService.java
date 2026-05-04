package ma.ensah.service;

import ma.ensah.dao.IUser;
import ma.ensah.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    @Autowired
    private IUser userdao;
    
    public void register(User user) {
        userdao.save(user);
    }

    public User authenticate(String email, String password) {
        User user = userdao.findByEmail(email);
        if(user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}