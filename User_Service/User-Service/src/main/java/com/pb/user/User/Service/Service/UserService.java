package com.pb.user.User.Service.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pb.user.User.Service.Client.RatingServiceClient;
import com.pb.user.User.Service.DTO.RatingDTO;
import com.pb.user.User.Service.Entity.User;
import com.pb.user.User.Service.Repository.UserRepository;


@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    
    @Autowired
    private RatingServiceClient ratingServiceClient;

    public User saveUser(User user) {
        return repository.save(user);
    }
    
    public RatingDTO saveRating(RatingDTO rating) {
    	return ratingServiceClient.saveRating(rating);
    }
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUser(Long id) {
        return repository.findById(id).orElse(null);
    }

    public User updateUser(Long id, User user) {

        User dbUser = repository.findById(id).orElse(null);

        if (dbUser != null) {
            dbUser.setName(user.getName());
            return repository.save(dbUser);
        }

        return null;
    }

    public String deleteUser(Long id) {

        repository.deleteById(id);

        return "User Deleted Successfully";
    }

}
