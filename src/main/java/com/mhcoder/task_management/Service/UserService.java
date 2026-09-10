package com.mhcoder.task_management.Service;


import com.mhcoder.task_management.Dto.UserDto;
import com.mhcoder.task_management.entity.User;


import java.util.List;


public interface UserService {



    List<UserDto> getAllUser();
    User registerUser(User user);
    User getByIdUser(Long id);
    User updateById(Long id, User user);
    void deleteById(Long id);



//
//    public Map<String, Object> loginUser(String email, String password) {
//
//        Map<String, Object> map = new HashMap<>();
//
//        User user = userRepo.findByEmail(email);
//
//        if (user == null) {
//            map.put("login", false);
//            map.put("message", "Email id not found");
//
//        } else if (!user.getPassword().equals(password)) {
//            map.put("login", false);
//            map.put("message", "Invalid Password");
//
//        } else {
//            map.put("login", true);
//            map.put("name", user.getName());
//        }
//
//        return map;
//    }


}
