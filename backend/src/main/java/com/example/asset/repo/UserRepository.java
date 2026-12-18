package com.example.asset.repo;
import com.example.asset.model.AppUser;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface UserRepository extends MongoRepository<AppUser,String> { Optional<AppUser> findByEmailIgnoreCase(String email); }
