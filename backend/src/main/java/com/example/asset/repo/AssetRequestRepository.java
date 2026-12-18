package com.example.asset.repo;
import com.example.asset.model.AssetRequest;
import com.example.asset.model.RequestStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
public interface AssetRequestRepository extends MongoRepository<AssetRequest,String> {
 List<AssetRequest> findByRequestedByOrderByCreatedAtDesc(String userId);
 List<AssetRequest> findAllByOrderByCreatedAtDesc();
 boolean existsByAssetIdAndStatus(String assetId, RequestStatus status);
}
