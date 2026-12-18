package com.example.asset.repo;
import com.example.asset.model.Asset;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface AssetRepository extends MongoRepository<Asset,String> {}
