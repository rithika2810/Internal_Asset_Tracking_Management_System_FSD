package com.example.asset.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("asset_requests")
public class AssetRequest {
 @Id private String id;
 private String assetId, assetName, requestedBy, requestedByName, adminId;
 private RequestStatus status=RequestStatus.PENDING;
 private Instant assignedAt, returnedAt, createdAt=Instant.now(), updatedAt=Instant.now();
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getAssetId(){return assetId;} public void setAssetId(String v){assetId=v;}
 public String getAssetName(){return assetName;} public void setAssetName(String v){assetName=v;}
 public String getRequestedBy(){return requestedBy;} public void setRequestedBy(String v){requestedBy=v;}
 public String getRequestedByName(){return requestedByName;} public void setRequestedByName(String v){requestedByName=v;}
 public String getAdminId(){return adminId;} public void setAdminId(String v){adminId=v;}
 public RequestStatus getStatus(){return status;} public void setStatus(RequestStatus v){status=v;}
 public Instant getAssignedAt(){return assignedAt;} public void setAssignedAt(Instant v){assignedAt=v;}
 public Instant getReturnedAt(){return returnedAt;} public void setReturnedAt(Instant v){returnedAt=v;}
 public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
 public void setUpdatedAt(Instant v){updatedAt=v;}
}
