package com.example.asset.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;
@Document("assets")
public class Asset {
 @Id private String id;
 private String assetName;
 private String assetType;
 private AssetStatus status=AssetStatus.AVAILABLE;
 private Instant createdAt=Instant.now();
 private Instant updatedAt=Instant.now();
 public String getId(){return id;} public void setId(String v){id=v;}
 public String getAssetName(){return assetName;} public void setAssetName(String v){assetName=v;}
 public String getAssetType(){return assetType;} public void setAssetType(String v){assetType=v;}
 public AssetStatus getStatus(){return status;} public void setStatus(AssetStatus v){status=v;}
 public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
 public void setUpdatedAt(Instant v){updatedAt=v;}
}
